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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ax7, um3, hsa, pu5, fra, xq6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = nm.M(16.0f);
    public View A0;
    public boolean A1;
    public x29 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final gf5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public j19 B5;
    public ck7 B6;
    public final Paint C0;
    public boolean C1;
    public o29 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public ule D0;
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
    public au5 F0;
    public sp6 F1;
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
    public bxb I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public an J;
    public boolean J0;
    public boolean J1;
    public wsb J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public an K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public lc9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public j6d L2;
    public int L3;
    public int L4;
    public w61[] L5;
    public final int[] L6;
    public c63 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public c81 M5;
    public float M6;
    public c63 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public z3a O;
    public boolean O0;
    public boolean O1;
    public au5 O2;
    public int O3;
    public int O4;
    public w61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public a29 Q;
    public boolean Q0;
    public boolean Q1;
    public pie Q2;
    public int Q3;
    public int Q4;
    public final hj8 Q5;
    public float Q6;
    public e09 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public scb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public nva T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public gsa U;
    public nva U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public k29 U6;
    public boolean V;
    public nva V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public r29 V6;
    public h5b W;
    public nva W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public an5 W6;
    public vv8 X;
    public nva X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public nn0 X5;
    public int X6;
    public ic9 Y;
    public a8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final nk4 Y5;
    public Boolean Y6;
    public ic9 Z;
    public a8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public sn8[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public g09 a;
    public an5 a0;
    public a8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public u29 a6;
    public int a7;
    public ch9 b;
    public tx5 b0;
    public ImageView b1;
    public i64 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public j09 c;
    public p8a c0;
    public a8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public z19 d;
    public dz8 d0;
    public c90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public j29 e;
    public hk7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final fo0 e6;
    public int e7;
    public rt1 f;
    public e59 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public w09 f6;
    public final z65 f7;
    public n29 g0;
    public m29 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final kn0 g7;
    public String h;
    public lo h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public kf5 h5;
    public AnimatorSet h6;
    public ci0 h7;
    public p09 i0;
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
    public qi5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public bwa k5;
    public final t09 k6;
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
    public to2 m7;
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
    public yqe p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public a39 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final s09 q6;
    public q09 r;
    public af5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public lc9 s;
    public b29 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public sd0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public qu5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public an3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public p02 v5;
    public final float[] v6;
    public AnimatorSet w;
    public yqe w0;
    public boolean w1;
    public ps0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public s49 x0;
    public int x1;
    public qq0 x2;
    public int x3;
    public int x4;
    public r19 x5;
    public t19 x6;
    public Drawable y;
    public r09 y0;
    public boolean y1;
    public dxb y2;
    public int y3;
    public int y4;
    public final t09 y5;
    public float y6;
    public o49 z0;
    public boolean z1;
    public l2d z2;
    public int z3;
    public int z4;
    public final a19 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, gsa gsaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new gf5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new sp6();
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
        this.y5 = new t09(this, (byte) 0);
        this.z5 = new a19(this);
        this.P5 = apa.o() >= 2;
        this.Q5 = new hj8((Object) this, (byte) 3);
        this.Y5 = new nk4(this);
        this.d6 = 1.0f;
        this.e6 = new fo0(0, new ez8(this, (byte) 7), i63.h, 380L, true);
        this.k6 = new t09(this, (byte) 1);
        this.q6 = new s09(this, b);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        z65 z65Var = new z65();
        this.f7 = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.g7 = kn0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = gsaVar;
        kn0Var.g = new oi9(0, false);
    }

    public static float D2(bwa bwaVar) {
        return (bwaVar.getScaleY() * (bwaVar.getTextOffsetY() - bwaVar.getPivotY())) + bwaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ze zeVar = new ze(3, null, activity);
        zeVar.m0 = false;
        zeVar.show();
        Utilities.e.b(new kz6((Object) zeVar, z, (Object) activity, (byte) 17));
    }

    public static boolean L2(v92 v92Var) {
        return (v92Var.getSubtitleTextView() instanceof bwa) && O2((bwa) v92Var.getSubtitleTextView());
    }

    public static void M3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static boolean O2(bwa bwaVar) {
        CharSequence text = bwaVar.getText();
        return text != null && bwaVar.getMeasuredWidth() > 0 && bwaVar.getPaint().measureText(text.toString()) > ((float) ((bwaVar.getMaxTextWidth() - bwaVar.getPaddingLeft()) - bwaVar.getPaddingRight()));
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
        if (tjf.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            vm0.b(new cd0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void S3(nva nvaVar, boolean z, boolean z2) {
        if (nu8.B(nvaVar)) {
            nvaVar.Z(z, z2);
        } else if (nvaVar != null) {
            nvaVar.setVisibility(z ? 0 : 8);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, ule uleVar) {
        int u0 = yle.u0(i, uleVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        e19 e19Var = new e19(9);
        e19Var.w = str;
        if (e19Var.c != null) {
            e19Var.c = null;
            e19Var.a();
        }
        e19Var.f = u0;
        e19Var.n = false;
        spannableStringBuilder.setSpan(e19Var, 0, spannableStringBuilder.length(), 0);
        gk4[] gk4VarArr = (gk4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gk4.class);
        if (gk4VarArr != null) {
            for (gk4 gk4Var : gk4VarArr) {
                gk4Var.getClass();
                gk4Var.f = yle.u0(i, uleVar);
                gk4Var.r = i;
                gk4Var.s = uleVar;
                gk4Var.n = true;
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
        an3 an3Var = this.u5;
        return (an3Var == null || an3Var.getFragmentView() == null) ? this.v5.I() : this.u5.getFragmentView();
    }

    public final void A3(boolean z) {
        hub hubVar;
        l2d l2dVar = this.z2;
        if (l2dVar == null || (hubVar = l2dVar.business_location) == null) {
            return;
        }
        byte b = 0;
        if (hubVar.geo_point == null || z) {
            boolean z2 = z21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        d19 d19Var = new d19(3, b);
        d19Var.setResourceProvider(this.D0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().C1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        hub hubVar2 = this.z2.business_location;
        tL_messageMediaGeo.geo = hubVar2.geo_point;
        tL_messageMediaGeo.address = hubVar2.address;
        tL_message.media = tL_messageMediaGeo;
        d19Var.Y0 = false;
        d19Var.O0(new dc7(t9f.w0, tL_message, false, false));
        presentFragment(d19Var);
    }

    public final void A4() {
        CharSequence charSequence;
        q09 q09Var = this.r;
        if (q09Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (!q09Var.o(charSequence, !this.J1) || this.fragmentView == null) {
                return;
            }
            k3(false);
        }
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    public final float B2() {
        if (this.W == null) {
            return 0.0f;
        }
        return this.W.getVisibilityFactor() * nm.M(22.0f);
    }

    public final void B3(int i, k2d k2dVar, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        x09 x09Var = new x09(this, k2dVar.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, k2dVar);
        x09Var.b1 = new y09(this, i, chatParticipant, z, zArr);
        presentFragment(x09Var);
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
        tyb tybVar;
        boolean z3;
        CharSequence charSequence;
        boolean l;
        boolean z4;
        long f;
        long j;
        au5 m;
        au5 m2;
        au5 C;
        View m3;
        bxb bxbVar;
        au5 au5Var;
        int i;
        TLRPC.VideoSize videoSize;
        ncf ncfVar;
        k2d k2dVar;
        au5 au5Var2;
        au5 au5Var3;
        k2d k2dVar2;
        h3d h3dVar;
        boolean z5;
        gva gvaVar;
        k29 k29Var;
        Drawable drawable;
        boolean z6;
        boolean J2;
        boolean z7;
        boolean z8;
        p02 p02Var;
        String str2;
        gtc gtcVar;
        gtc gtcVar2;
        au5 au5Var4;
        an3 an3Var;
        ul3 ul3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var == null || lr5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof p02 ? obj2 : null;
            if (obj2 instanceof yq6) {
                obj2 = ((yq6) obj2).Q;
            }
            if ((obj2 instanceof an3) && (ul3Var = (an3Var = (an3) obj2).K3) != null) {
                bm3 bm3Var = ul3Var.a;
                if (nu8.B(bm3Var)) {
                    this.u5 = an3Var;
                    obj = bm3Var;
                }
            }
        }
        if (obj instanceof yv1) {
            yv1 yv1Var = (yv1) obj;
            if (yv1Var.t1 != null && yv1Var.k4 == 8) {
                z2 = true;
                this.E5 = false;
                this.F5 = false;
                str = "";
                if (this.h1 == 0) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b2 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.t0.p(b2);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().P2(b2.id) ? null : b2.emoji_status;
                    ck7 ck7Var = this.B6;
                    ck7 a = ck7.a(emojiStatus);
                    this.B6 = a;
                    if (a == null) {
                        int n = faf.n(b2);
                        l01 l01Var = mk7.w1(this.currentAccount).L3;
                        a = l01Var == null ? null : l01Var.g(n);
                        this.B6 = a;
                    }
                    if (ck7Var != a) {
                        J4();
                    }
                    m29 m29Var = this.g1;
                    if (m29Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        m29Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : faf.m(b2), z11);
                    }
                    h5b h5bVar = this.W;
                    if (h5bVar != null) {
                        h5bVar.b.a(this.B6);
                        h5bVar.invalidate();
                    }
                    P3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    au5 m4 = au5.m(t9f.w0, 0, b2);
                    au5 m5 = au5.m(t9f.w0, 1, b2);
                    au5 m6 = au5.m(t9f.w0, 4, b2);
                    l2d l2dVar = this.z2;
                    if (l2dVar != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = b2.photo;
                        videoSize = pg4.U((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? l2dVar.profile_photo : l2dVar.personal_photo);
                        if (videoSize != null) {
                            ncfVar = new ncf(videoSize, b2.premium, 2);
                            au5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(ncfVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (videoSize != null) {
                                    this.i0.setImageDrawable(ncfVar);
                                } else {
                                    if (m6 == null || b2.photo.personal) {
                                        k2dVar = b2;
                                        au5Var3 = m5;
                                        p09 p09Var = this.i0;
                                        p09Var.a.W(C2, "g", m4, "100_100", au5Var3, "50_50", this.t0, 0L, null, k2dVar, 1);
                                        au5Var2 = m4;
                                        p09Var.f();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        p09 p09Var2 = this.i0;
                                        k2dVar = b2;
                                        au5Var3 = m5;
                                        p09Var2.a.W(m6, "avatar", m4, "50_50", au5Var3, "50_50", this.t0, 0L, null, k2dVar, 1);
                                        p09Var2.f();
                                        au5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (au5Var3 == null ? i2 == -1 : i2 != -1) {
                                        w4(false, false);
                                        k3(true);
                                    }
                                    if (au5Var2 != null || ((au5Var4 = this.F0) != null && au5Var2.s == au5Var4.s)) {
                                        k2dVar2 = k2dVar;
                                    } else {
                                        this.F0 = au5Var2;
                                        k2d k2dVar3 = k2dVar;
                                        getFileLoader().Y(au5Var2, k2dVar3, null, 0, 1);
                                        k2dVar2 = k2dVar3;
                                    }
                                    CharSequence r = faf.r(k2dVar2);
                                    if (k2dVar2.id != getUserConfig().e()) {
                                        long j2 = k2dVar2.id;
                                        if (j2 == 489000) {
                                            str = fj6.M0(2131743031, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = fj6.M0(2131745084, null);
                                        } else if (mk7.O2(k2dVar2)) {
                                            str = fj6.M0(2131743740, null);
                                        } else if (this.v2) {
                                            int i3 = k2dVar2.bot_active_users;
                                            str = i3 != 0 ? fj6.H(',', "BotUsers", i3) : faf.e(k2dVar2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = fj6.d0(this.currentAccount, k2dVar2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (h3dVar = k2dVar2.status) == null || (!(h3dVar instanceof p3d) && !(h3dVar instanceof j3d) && !(h3dVar instanceof l3d)) || !h3dVar.by_me) ? false : true;
                                            q09 q09Var = this.r;
                                            z5 = z12;
                                            if (q09Var != null) {
                                                z5 = z12;
                                                if (!this.j6) {
                                                    int i4 = (zArr[0] && this.B6 == null) ? yle.ki : yle.v8;
                                                    q09Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(yle.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = k2dVar2.photo;
                                            this.F5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = oz3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((yv1) obj).t1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            gvaVar = this.simpleActionBar;
                                            if (gvaVar != null) {
                                                gvaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(nm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            q09 q09Var2 = this.r;
                                            if (z5) {
                                                k29Var = null;
                                            } else {
                                                if (this.U6 == null) {
                                                    k29 k29Var2 = new k29(fj6.M0(2131744310, null));
                                                    this.U6 = k29Var2;
                                                    k29Var2.setAlpha((int) (Math.min(1.0f, this.T1 / r2()) * 255.0f));
                                                    this.U6.a(so2.f(this.o2, yle.q1(0.5f, yle.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                k29Var = this.U6;
                                            }
                                            q09Var2.i(k29Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new jz8(this, (byte) 6) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = yle.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = k2dVar2.scam;
                                            if (!z6 || k2dVar2.fake) {
                                                rt1 rt1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    z3a z3aVar = new z3a(i5);
                                                    this.O = z3aVar;
                                                    z3aVar.b(yle.u0(yle.b8, this.D0));
                                                }
                                                rt1Var.j(this.O);
                                                this.n = fj6.M0(2131745391, null);
                                            } else {
                                                boolean z13 = k2dVar2.verified;
                                                rt1 rt1Var2 = this.f;
                                                if (z13) {
                                                    rt1Var2.j(G2());
                                                    this.n = fj6.M0(2131754734, null);
                                                } else {
                                                    rt1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!mk7.O2(k2dVar2) || gj3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                J2 = mk7.J2(k2dVar2);
                                                rt1 rt1Var3 = this.f;
                                                if (J2) {
                                                    rt1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    rt1Var3.i(o2(null, true));
                                                    this.h = fj6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(o2(emojiStatus, true));
                                                this.h = fj6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.H2 != null || k2dVar2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = m2(k2dVar2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (k2dVar2.self) {
                                                getMessagesController().getClass();
                                                if (mk7.J2(k2dVar2)) {
                                                    this.f.setRightDrawableOnClick(new jz8(this, (byte) 7));
                                                }
                                            }
                                            if (!k2dVar2.self) {
                                                getMessagesController().getClass();
                                                if (mk7.J2(k2dVar2)) {
                                                    rt1 rt1Var4 = this.f;
                                                    k2d k2dVar4 = k2dVar2;
                                                    k2dVar2 = k2dVar4;
                                                    rt1Var4.setRightDrawableOnClick(new th((Object) this, (Object) emojiStatus, (Object) k2dVar4, (Object) rt1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != t9f.h(this.currentAccount).n) {
                                                if (this.E5) {
                                                    l2d l2dVar2 = this.z2;
                                                    if (l2dVar2 == null || (gtcVar = l2dVar2.stars_rating) == null || gtcVar.stars >= 0) {
                                                        str2 = null;
                                                        str = fj6.M0(2131747358, null);
                                                    } else {
                                                        str2 = null;
                                                        str = fj6.M0(2131744593, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.O6 = fj6.M0(2131750765, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = k2dVar2.photo;
                                                spannableStringBuilder.append((CharSequence) fj6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751610 : 2131751611, null));
                                                spannableStringBuilder.setSpan(new dt3(), str.length() + 1, str.length() + 2, 0);
                                                this.O6 = spannableStringBuilder;
                                            }
                                            this.N6 = str;
                                            A4();
                                            p02Var = this.v5;
                                            if (p02Var != null) {
                                                p02Var.u();
                                            }
                                            this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (faf.s(this.z2)) {
                                        this.E5 = true;
                                        TLRPC.PhotoSize y = pg4.y(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (y != null) {
                                            this.G5.a0(au5.i(y, this.z2.fallback_photo), "50_50", null, 0L, null, t9f.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        l2d l2dVar3 = this.z2;
                                        str = (l2dVar3 == null || (gtcVar2 = l2dVar3.stars_rating) == null || gtcVar2.stars >= 0) ? fj6.M0(2131747358, null) : fj6.M0(2131744593, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = k2dVar2.photo;
                                    this.F5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = oz3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    gvaVar = this.simpleActionBar;
                                    if (gvaVar != null) {
                                    }
                                    this.r.setDrawablePadding(nm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    q09 q09Var22 = this.r;
                                    if (z5) {
                                    }
                                    q09Var22.i(k29Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new jz8(this, (byte) 6) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = k2dVar2.scam;
                                    if (z6) {
                                    }
                                    rt1 rt1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    rt1Var5.j(this.O);
                                    this.n = fj6.M0(2131745391, null);
                                    if (mk7.O2(k2dVar2)) {
                                    }
                                    getMessagesController().getClass();
                                    J2 = mk7.J2(k2dVar2);
                                    rt1 rt1Var32 = this.f;
                                    if (J2) {
                                    }
                                    if (drawable == null) {
                                    }
                                    this.f.setLeftDrawableOutside(false);
                                    this.f.setLeftDrawable(drawable);
                                    if (!z8) {
                                    }
                                    this.f.setRightDrawableOutside(true);
                                    if (k2dVar2.self) {
                                    }
                                    if (!k2dVar2.self) {
                                    }
                                    if (this.h1 != t9f.h(this.currentAccount).n) {
                                    }
                                    this.N6 = str;
                                    A4();
                                    p02Var = this.v5;
                                    if (p02Var != null) {
                                    }
                                    this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            k2dVar = b2;
                            au5Var2 = m4;
                            au5Var3 = m5;
                            int i22 = this.S2;
                            if (au5Var3 == null) {
                                w4(false, false);
                                k3(true);
                                if (au5Var2 != null) {
                                }
                                k2dVar2 = k2dVar;
                                CharSequence r2 = faf.r(k2dVar2);
                                if (k2dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = k2dVar2.photo;
                                this.F5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = oz3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                gvaVar = this.simpleActionBar;
                                if (gvaVar != null) {
                                }
                                this.r.setDrawablePadding(nm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                q09 q09Var222 = this.r;
                                if (z5) {
                                }
                                q09Var222.i(k29Var);
                                this.r.setRightDrawableOnClick(!z5 ? new jz8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = k2dVar2.scam;
                                if (z6) {
                                }
                                rt1 rt1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                rt1Var52.j(this.O);
                                this.n = fj6.M0(2131745391, null);
                                if (mk7.O2(k2dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = mk7.J2(k2dVar2);
                                rt1 rt1Var322 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (k2dVar2.self) {
                                }
                                if (!k2dVar2.self) {
                                }
                                if (this.h1 != t9f.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                p02Var = this.v5;
                                if (p02Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                w4(false, false);
                                k3(true);
                                if (au5Var2 != null) {
                                }
                                k2dVar2 = k2dVar;
                                CharSequence r22 = faf.r(k2dVar2);
                                if (k2dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = k2dVar2.photo;
                                this.F5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = oz3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                gvaVar = this.simpleActionBar;
                                if (gvaVar != null) {
                                }
                                this.r.setDrawablePadding(nm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                q09 q09Var2222 = this.r;
                                if (z5) {
                                }
                                q09Var2222.i(k29Var);
                                this.r.setRightDrawableOnClick(!z5 ? new jz8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = k2dVar2.scam;
                                if (z6) {
                                }
                                rt1 rt1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                rt1Var522.j(this.O);
                                this.n = fj6.M0(2131745391, null);
                                if (mk7.O2(k2dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = mk7.J2(k2dVar2);
                                rt1 rt1Var3222 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (k2dVar2.self) {
                                }
                                if (!k2dVar2.self) {
                                }
                                if (this.h1 != t9f.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                p02Var = this.v5;
                                if (p02Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    ncfVar = null;
                    au5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    k2dVar = b2;
                    au5Var2 = m4;
                    au5Var3 = m5;
                    int i222 = this.S2;
                    if (au5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (O0 != null) {
                        this.I2 = O0;
                    } else {
                        O0 = this.I2;
                    }
                    i64 i64Var = this.b2;
                    if (i64Var != null) {
                        i64Var.k();
                    }
                    ck7 ck7Var2 = this.B6;
                    ck7 a2 = ck7.a(O0.emoji_status);
                    this.B6 = a2;
                    if (a2 == null) {
                        int I = qe2.I(O0);
                        l01 l01Var2 = mk7.w1(this.currentAccount).L3;
                        a2 = l01Var2 == null ? null : l01Var2.g(I);
                        this.B6 = a2;
                    }
                    if (ck7Var2 != a2) {
                        J4();
                    }
                    m29 m29Var2 = this.g1;
                    if (m29Var2 != null) {
                        m29Var2.b(qe2.J(O0), O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                    P3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic g = this.t1 ? getMessagesController().m4.g(this.i1, this.j1) : null;
                    if (qe2.T(O0)) {
                        if (!this.t1) {
                            dxb dxbVar = this.y2;
                            if (dxbVar != null) {
                                bxb bxbVar2 = this.I2;
                                if (!bxbVar2.megagroup) {
                                    if (dxbVar.participants_count != 0) {
                                        if (!qe2.N(bxbVar2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? fj6.M0(2131748415, null).toLowerCase() : qe2.t0(O0) ? fj6.M0(2131752247, null).toLowerCase() : fj6.M0(2131752258, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = g != null ? g.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                fj6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                fj6.a0("TopicProfileStatus", null, 2131743427, O0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new to2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(O0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                yv1 yv1Var2 = (yv1) obj;
                                boolean z14 = yv1Var2.t1.getSubtitleTextView() instanceof bwa;
                                zr1 zr1Var = yv1Var2.t1;
                                if (z14) {
                                    ((bwa) zr1Var.getSubtitleTextView()).getText();
                                } else if (zr1Var.getSubtitleTextView() instanceof vo) {
                                    ((vo) yv1Var2.t1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(yv1Var2.t1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = g != null ? g.title : "";
                            } else if (qe2.p0(O0)) {
                                charSequence = fj6.M0(2131752143, null);
                            } else {
                                charSequence = O0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = oz3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                gva gvaVar2 = this.simpleActionBar;
                                if (gvaVar2 != null) {
                                    gvaVar2.setTitle(charSequence);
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
                                rt1 rt1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    z3a z3aVar2 = new z3a(i7);
                                    this.O = z3aVar2;
                                    z3aVar2.b(yle.u0(yle.b8, this.D0));
                                }
                                rt1Var6.j(this.O);
                                this.h = fj6.M0(2131745391, null);
                            } else {
                                boolean z15 = O0.verified;
                                rt1 rt1Var7 = this.f;
                                if (z15) {
                                    rt1Var7.j(G2());
                                    this.h = fj6.M0(2131754734, null);
                                } else {
                                    rt1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = gj3.f(O0.emoji_status);
                            rt1 rt1Var8 = this.f;
                            if (f == 0) {
                                rt1Var8.i(o2(O0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (qe2.w(1, O0)) {
                                    this.f.setRightDrawableOnClick(new jz8(this, (byte) 8));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().b1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = O0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new tz8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                rt1Var8.i(null);
                            }
                            j = O0.bot_verification_icon;
                            rt1 rt1Var9 = this.f;
                            if (j == 0) {
                                rt1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(m2(O0.bot_verification_icon));
                            } else {
                                rt1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (qe2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new to2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) fj6.M0(2131751849, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new dt3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.N6 = G;
                            this.O6 = null;
                            A4();
                            if (this.t1) {
                                q09 q09Var3 = this.r;
                                if (z3) {
                                    q09Var3.setOnClickListener(new jz8(this, (byte) 9));
                                } else {
                                    q09Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                k3(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.t1) ? null : chatPhoto.photo_big;
                            if (!this.t1) {
                                lt4.p(this.i0, g, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (qe2.p0(this.I2)) {
                                bxb y1 = getMessagesController().y1(this.I2.id);
                                this.t0.o(y1);
                                m = au5.m(this.currentAccount, 0, y1);
                                m2 = au5.m(this.currentAccount, 1, y1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.o(O0);
                                m = au5.m(this.currentAccount, 0, O0);
                                m2 = au5.m(this.currentAccount, 1, O0);
                                af5 af5Var = this.r0;
                                C = af5Var != null ? af5Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - r2(), i63.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                bxbVar = O0;
                            } else {
                                bxb bxbVar3 = O0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, bxbVar3);
                                bxbVar = bxbVar3;
                            }
                            if (m != null && ((au5Var = this.F0) == null || m.s != au5Var.s)) {
                                this.F0 = m;
                                getFileLoader().Y(m, bxbVar, null, 0, 1);
                            }
                            this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            fj6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            dxb dxbVar2 = this.y2;
                            if (z16) {
                                fj6.G(dxbVar2.participants_count, "Members", new Object[0]);
                                G = fj6.H(',', "Members", this.y2.participants_count);
                            } else {
                                fj6.G(dxbVar2.participants_count, "Subscribers", new Object[0]);
                                G = fj6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = O0.has_geo ? fj6.M0(2131748248, null).toLowerCase() : qe2.t0(O0) ? fj6.M0(2131748244, null).toLowerCase() : fj6.M0(2131748247, null).toLowerCase();
                            } else {
                                fj6.G(i8, "Members", new Object[0]);
                                G = fj6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            fj6.G(i, "Members", new Object[0]);
                            fj6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = zt6.o(fj6.H(',', "Members", this.y2.participants_count), ", ", fj6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (qe2.k0(O0)) {
                        G = fj6.M0(2131742140, null);
                    } else if (qe2.l0(O0)) {
                        G = fj6.M0(2131742146, null);
                    } else {
                        int i9 = O0.participants_count;
                        dxb dxbVar3 = this.y2;
                        if (dxbVar3 != null && (tybVar = dxbVar3.participants) != null) {
                            i9 = tybVar.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? fj6.G(i9, "Members", new Object[0]) : zt6.o(fj6.G(i9, "Members", new Object[0]), ", ", fj6.G(this.F2, "OnlineCount", new Object[0]));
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
                    rt1 rt1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    rt1Var62.j(this.O);
                    this.h = fj6.M0(2131745391, null);
                    f = gj3.f(O0.emoji_status);
                    rt1 rt1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = O0.bot_verification_icon;
                    rt1 rt1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (qe2.d0(this.currentAccount, this.l1)) {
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
                    this.a.C0(0, m3.getTop() - r2(), i63.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    bxbVar = O0;
                    if (m != null) {
                        this.F0 = m;
                        getFileLoader().Y(m, bxbVar, null, 0, 1);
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
        if (this.i1 == 0 || !qe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            return nm.M(50.0f);
        }
        return nm.M(j3() ? 24.0f : 38.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            an3 an3Var = new an3(null);
            an3Var.s2 = str;
            presentFragment(an3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof yv1) {
                finishFragment();
                ((yv1) eVar).e0.R1(null, str, false, false);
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
        dxb dxbVar;
        tyb tybVar;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        dxb dxbVar2;
        dxb dxbVar3;
        tyb tybVar2;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        dxb dxbVar4;
        int i3;
        int i4;
        g09 g09Var;
        dz8 dz8Var;
        e59 e59Var;
        int i5;
        int i6;
        l2d l2dVar;
        int i7;
        l2d l2dVar2;
        ctc ctcVar;
        x29 x29Var;
        l2d l2dVar3;
        dxb dxbVar5;
        l2d l2dVar4;
        dxb dxbVar6;
        l2d l2dVar5;
        wsb wsbVar;
        l2d l2dVar6;
        l2d l2dVar7;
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
        this.U4 = (this.h1 == 0 || (l2dVar7 = this.z2) == null || l2dVar7.wallet_card == null || (this.u0 != null && !this.v1)) ? false : true;
        this.W4 = -1;
        this.X4 = -1;
        this.Y4 = -1;
        ArrayList arrayList2 = this.c5;
        arrayList2.clear();
        ArrayList arrayList3 = this.d5;
        arrayList3.clear();
        gsa gsaVar = this.U;
        if (gsaVar != null) {
            int[] iArr = gsaVar.c;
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
            if (!z && (l2dVar6 = this.z2) != null) {
                z = l2dVar6.stories_pinned_available;
            }
            if (!z && (l2dVar5 = this.z2) != null && (wsbVar = l2dVar5.bot_info) != null) {
                z = wsbVar.has_preview_medias;
            }
            if (!z && (((l2dVar4 = this.z2) != null && l2dVar4.stargifts_count > 0) || ((dxbVar6 = this.y2) != null && dxbVar6.stargifts_count > 0))) {
                z = true;
            }
            if (!z && (dxbVar5 = this.y2) != null) {
                z = dxbVar5.stories_pinned_available;
            }
            if (!z) {
                long j = this.i1;
                if (j != 0) {
                    nj7 N0 = mk7.w1(this.currentAccount).N0(-j);
                    if (N0 != null) {
                    }
                }
                if (this.v2) {
                    long j2 = this.h1;
                    if (j2 != 0) {
                        nj7 N02 = mk7.w1(this.currentAccount).N0(j2);
                        if (N02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                l2d l2dVar8 = this.z2;
                if (l2dVar8 != null && l2dVar8.saved_music != null && (this.u0 == null || this.v1)) {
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
                if (!faf.D(b2) || this.v1) {
                    String p = faf.p(b2);
                    l2d l2dVar9 = this.z2;
                    Object[] objArr = ((l2dVar9 == null || TextUtils.isEmpty(l2dVar9.about)) && (b2 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (b2 == null || (TextUtils.isEmpty(b2.phone) && TextUtils.isEmpty(this.r5))) ? false : true;
                    if (!this.v2 && (l2dVar3 = this.z2) != null && l2dVar3.unofficial_security_risk) {
                        int i13 = this.R2;
                        this.u4 = i13;
                        this.R2 = i13 + 2;
                        this.v4 = i13 + 1;
                    }
                    l2d l2dVar10 = this.z2;
                    if (l2dVar10 == null || (l2dVar10.flags2 & 64) == 0 || ((x29Var = this.A2) != null && x29Var.c && x29Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        bxb O0 = getMessagesController().O0(Long.valueOf(this.z2.personal_channel_id));
                        if (O0 != null && (qe2.t0(O0) || !qe2.r0(O0))) {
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
                    l2d l2dVar11 = this.z2;
                    if (l2dVar11 != null && !TextUtils.isEmpty(l2dVar11.about)) {
                        int i16 = this.R2;
                        this.R2 = i16 + 1;
                        this.N3 = i16;
                    }
                    if (b2 != null && p != null) {
                        int i17 = this.R2;
                        this.R2 = i17 + 1;
                        this.P3 = i17;
                    }
                    l2d l2dVar12 = this.z2;
                    if (l2dVar12 != null) {
                        if (l2dVar12.birthday != null) {
                            int i18 = this.R2;
                            this.R2 = i18 + 1;
                            this.Y2 = i18;
                        }
                        if (l2dVar12.business_work_hours != null) {
                            int i19 = this.R2;
                            this.R2 = i19 + 1;
                            this.S3 = i19;
                        }
                        if (l2dVar12.business_location != null) {
                            int i20 = this.R2;
                            this.R2 = i20 + 1;
                            this.T3 = i20;
                        }
                        if (l2dVar12.note != null) {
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
                    y7d y7dVar = J2() ? getMessagesController().E0().d : null;
                    if (y7dVar != null && y7dVar.keys.isEmpty()) {
                        int i24 = this.R2;
                        this.R2 = i24 + 1;
                        this.p4 = i24;
                    }
                    int i25 = this.R2;
                    this.R2 = i25 + 1;
                    this.V3 = i25;
                    if (y7dVar != null && !y7dVar.keys.isEmpty()) {
                        int i26 = this.R2;
                        this.q4 = i26;
                        int size = y7dVar.keys.size() + i26;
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
                    if (this.v2 && (l2dVar2 = this.z2) != null && (ctcVar = l2dVar2.starref_program) != null && (ctcVar.flags & 2) == 0 && getMessagesController().r4.U2.f()) {
                        int i28 = this.R2;
                        this.W3 = i28;
                        this.R2 = i28 + 2;
                        this.X3 = i28 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = ps0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = qq0.b(getContext(), this.currentAccount, this.h1);
                        }
                        ps0 ps0Var = this.w2;
                        int i29 = (ps0Var == null || !ps0Var.d) ? i : 1;
                        qq0 qq0Var = this.x2;
                        int i30 = (qq0Var == null || !qq0Var.f) ? i : 1;
                        l2d l2dVar13 = this.z2;
                        if (l2dVar13 == null || !l2dVar13.bot_can_manage_emoji_status) {
                            if (!pma.d((Activity) getContext(), this.currentAccount, this.h1)) {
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
                        l2d l2dVar14 = this.z2;
                        if (l2dVar14 != null && l2dVar14.can_view_revenue && bv0.g(this.currentAccount).i(this.h1) > 0) {
                            int i39 = this.R2;
                            this.R2 = i39 + 1;
                            this.N4 = i39;
                        }
                        if (bv0.g(this.currentAccount).c(this.h1).amount > 0 || !bv0.g(this.currentAccount).k(this.h1).a[i].isEmpty()) {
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
                        if (!this.v1 && this.q5 && b2 != null && !b2.contact && !b2.bot && !faf.C(b2.id)) {
                            int i42 = this.R2;
                            this.R2 = i42 + 1;
                            this.d4 = i42;
                            i6 = 1;
                        }
                        if (!this.v1 && this.n5 != 0 && this.o5 < 0 && qe2.y(13, getMessagesController().O0(Long.valueOf(-this.o5)))) {
                            int i43 = this.R2;
                            this.R2 = i43 + 1;
                            this.a4 = i43;
                            i6 = 1;
                        }
                        if (!this.v1 || this.n5 == 0 || jx2.r(this.currentAccount).x(this.h1)) {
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
                        if (!z || ((b2 != null && b2.bot && b2.bot_can_edit && b2.bot_has_main_app) || (!((l2dVar = this.z2) == null || l2dVar.common_chats_count == 0) || this.v1))) {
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
                        af5 af5Var = this.r0;
                        if (af5Var == null || af5Var.getRealCount() == 0) {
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
                    h7b.v(this.currentAccount, true).m();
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
                    boolean z3 = z21.a;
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
                    dxb dxbVar7 = this.y2;
                    if ((dxbVar7 != null && (!TextUtils.isEmpty(dxbVar7.about) || (this.y2.location instanceof rwb))) || qe2.t0(this.I2)) {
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
                        dxb dxbVar8 = this.y2;
                        if (dxbVar8 != null) {
                            if (!TextUtils.isEmpty(dxbVar8.about)) {
                                int i74 = this.R2;
                                this.R2 = i74 + 1;
                                this.O3 = i74;
                            }
                            if (this.y2.location instanceof rwb) {
                                int i75 = this.R2;
                                this.R2 = i75 + 1;
                                this.M3 = i75;
                            }
                        }
                        if (qe2.t0(this.I2)) {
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
                    bxb bxbVar = this.I2;
                    if (bxbVar != null && bxbVar.linked_community_id != 0) {
                        this.w4 = i81;
                        this.R2 = i81 + 2;
                        this.x4 = i81 + 1;
                    }
                    if (qe2.T(bxbVar)) {
                        bxb bxbVar2 = this.I2;
                        if (!bxbVar2.megagroup) {
                            dxb dxbVar9 = this.y2;
                            if (dxbVar9 != null && (bxbVar2.creator || dxbVar9.can_view_participants)) {
                                if (this.d0 == null) {
                                    int i83 = this.R2;
                                    this.R2 = i83 + 1;
                                    this.E4 = i83;
                                }
                                int i84 = this.R2;
                                int i85 = i84 + 1;
                                this.R2 = i85;
                                this.I4 = i84;
                                if (dxbVar9.requests_pending > 0) {
                                    int i86 = i84 + 2;
                                    this.R2 = i86;
                                    this.J4 = i85;
                                    i85 = i86;
                                }
                                int i87 = i85 + 1;
                                this.R2 = i87;
                                this.K4 = i85;
                                if (dxbVar9.banned_count != 0 || dxbVar9.kicked_count != 0) {
                                    this.R2 = i85 + 2;
                                    this.R4 = i87;
                                }
                                if ((dxbVar9.can_view_stars_revenue && (bv0.g(this.currentAccount).c(-this.i1).amount > 0 || !bv0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((dxbVar4 = this.y2) != null && dxbVar4.can_view_revenue && bv0.g(this.currentAccount).i(-this.i1) > 0)) {
                                    int i88 = this.R2;
                                    this.R2 = i88 + 1;
                                    this.O4 = i88;
                                }
                                int i89 = this.R2;
                                this.L4 = i89;
                                this.R2 = i89 + 2;
                                this.P4 = i89 + 1;
                            }
                            if (qe2.T(this.I2)) {
                                dxb dxbVar10 = this.y2;
                                if (dxbVar10 != null) {
                                    if (this.t1 || (tybVar = dxbVar10.participants) == null || tybVar.participants == null || (tybVar instanceof vyb)) {
                                        if (!qe2.r0(this.I2) && qe2.w(3, this.I2) && this.y2.participants_hidden) {
                                            int i90 = this.R2;
                                            this.H4 = i90;
                                            this.R2 = i90 + 2;
                                            this.S4 = i90 + 1;
                                        }
                                        e09 e09Var = this.R;
                                        if (e09Var != null) {
                                            e09Var.H1();
                                        }
                                    } else {
                                        if (qe2.w(3, this.I2) || (tL_chatBannedRights = this.I2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                            e09 e09Var2 = this.R;
                                            if (e09Var2 != null) {
                                                e09Var2.o1(null, null);
                                            }
                                        } else {
                                            if (this.H4 != -1) {
                                                int i94 = this.R2;
                                                this.R2 = i94 + 1;
                                                this.S4 = i94;
                                            }
                                            e09 e09Var3 = this.R;
                                            if (e09Var3 != null) {
                                                e09Var3.o1(this.G2, this.y2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.t1 || (dxbVar3 = this.y2) == null || !this.I2.megagroup || (tybVar2 = dxbVar3.participants) == null || (arrayList = tybVar2.participants) == null || arrayList.isEmpty()) {
                                    if (!qe2.r0(this.I2) && qe2.w(3, this.I2) && (dxbVar2 = this.y2) != null && dxbVar2.participants_hidden) {
                                        int i95 = this.R2;
                                        this.H4 = i95;
                                        this.R2 = i95 + 2;
                                        this.S4 = i95 + 1;
                                    }
                                    e09 e09Var4 = this.R;
                                    if (e09Var4 != null) {
                                        e09Var4.H1();
                                    }
                                } else {
                                    if (!qe2.r0(this.I2) && qe2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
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
                                        e09 e09Var5 = this.R;
                                        if (e09Var5 != null) {
                                            e09Var5.o1(null, null);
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
                                    bxb bxbVar3 = this.I2;
                                    if (bxbVar3.left && !bxbVar3.kicked) {
                                        long j3 = mk7.A1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            dz8 dz8Var2 = this.d0;
                                            if (dz8Var2 == null || !dz8Var2.f()) {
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
                                                i3 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : i);
                                            } else {
                                                i3 = i;
                                            }
                                            if (this.a != null && i2 <= this.R2) {
                                                i5 = this.I0;
                                                if (i5 != 0) {
                                                }
                                                i4 = i;
                                                g09Var = this.a;
                                                if (g09Var != null) {
                                                    g09Var.setTranslateSelectorPosition(this.S3);
                                                }
                                                dz8Var = this.d0;
                                                if (dz8Var != null) {
                                                    dz8Var.o(7, z2);
                                                }
                                                e59Var = this.f0;
                                                if (e59Var != null) {
                                                    l2d l2dVar15 = this.z2;
                                                    if (l2dVar15 != null) {
                                                        e59Var.setMusicDocument(l2dVar15.saved_music);
                                                    }
                                                    this.f0.setVisibility(this.T4 ? i4 : 8);
                                                    if (this.U4) {
                                                        this.g0.setBalance(this.z2.wallet_card.totalBalance());
                                                    }
                                                    n29 n29Var = this.g0;
                                                    if (!this.U4) {
                                                        i4 = 8;
                                                    }
                                                    n29Var.setVisibility(i4);
                                                    this.f0.invalidate();
                                                    this.g0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.G0 = i4;
                                            g09Var = this.a;
                                            if (g09Var != null) {
                                            }
                                            dz8Var = this.d0;
                                            if (dz8Var != null) {
                                            }
                                            e59Var = this.f0;
                                            if (e59Var != null) {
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
                                g09Var = this.a;
                                if (g09Var != null) {
                                }
                                dz8Var = this.d0;
                                if (dz8Var != null) {
                                }
                                e59Var = this.f0;
                                if (e59Var != null) {
                                }
                            }
                            i4 = i;
                            this.G0 = i4;
                            g09Var = this.a;
                            if (g09Var != null) {
                            }
                            dz8Var = this.d0;
                            if (dz8Var != null) {
                            }
                            e59Var = this.f0;
                            if (e59Var != null) {
                            }
                        }
                    }
                    dxb dxbVar11 = this.y2;
                    if ((dxbVar11 != null && dxbVar11.can_view_stars_revenue && (bv0.g(this.currentAccount).c(-this.i1).amount > 0 || !bv0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((dxbVar = this.y2) != null && dxbVar.can_view_revenue && bv0.g(this.currentAccount).i(-this.i1) > 0)) {
                        int i104 = this.R2;
                        this.O4 = i104;
                        this.R2 = i104 + 2;
                        this.P4 = i104 + 1;
                    }
                    if (qe2.T(this.I2)) {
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
                    g09Var = this.a;
                    if (g09Var != null) {
                    }
                    dz8Var = this.d0;
                    if (dz8Var != null) {
                    }
                    e59Var = this.f0;
                    if (e59Var != null) {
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
            g09Var = this.a;
            if (g09Var != null) {
            }
            dz8Var = this.d0;
            if (dz8Var != null) {
            }
            e59Var = this.f0;
            if (e59Var != null) {
            }
        }
        z = false;
        if (!z) {
            z = l2dVar6.stories_pinned_available;
        }
        if (!z) {
            z = wsbVar.has_preview_medias;
        }
        if (!z) {
            z = true;
        }
        if (!z) {
            z = dxbVar5.stories_pinned_available;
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
        g09Var = this.a;
        if (g09Var != null) {
        }
        dz8Var = this.d0;
        if (dz8Var != null) {
        }
        e59Var = this.f0;
        if (e59Var != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D3(float f, float f2, int i, View view) {
        bxb O0;
        String K;
        a4d b;
        String sb;
        String str;
        l2d l2dVar;
        l2d l2dVar2;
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
                if (this.i1 != 0 && (O0 = getMessagesController().O0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || qe2.t0(O0))) {
                    K = qe2.K(O0, false);
                    b = gj3.b(K, O0.usernames);
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            k2d b22 = getMessagesController().b2(Long.valueOf(this.h1));
            K = faf.p(b22);
            if (b22 != null && K != null) {
                b = gj3.b(K, b22.usernames);
                if (this.h1 != 0) {
                    bxb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (qe2.t0(O02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(qe2.K(O02, false));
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
                    z09 z09Var = new z09(this, getParentActivity(), sb, sb);
                    showDialog(z09Var);
                    if (b != null && !b.editable) {
                        mxd mxdVar = new mxd();
                        s5c s5cVar = new s5c();
                        s5cVar.username = b.username;
                        mxdVar.collectible = s5cVar;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mxdVar, new pc8((Object) this, (Object) b, (Object) z09Var, (byte) 5)), getClassGuid());
                        return true;
                    }
                } else if (!f2(i, view3)) {
                    if (b != null && !b.editable) {
                        mxd mxdVar2 = new mxd();
                        s5c s5cVar2 = new s5c();
                        s5cVar2.username = b.username;
                        mxdVar2.collectible = s5cVar2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mxdVar2, new se7(this, b, (byte) 15)), getClassGuid());
                        return true;
                    }
                    try {
                        v41.b0(this).i(fj6.M0(2131743080, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        ug4.g(e, true);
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
                    k2d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b23 != null && (str = b23.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 6;
                        if (i == this.K3 && b23.phone.startsWith("888")) {
                            r5c r5cVar = new r5c();
                            String str5 = b23.phone;
                            r5cVar.phone = str5;
                            mxd mxdVar3 = new mxd();
                            mxdVar3.collectible = r5cVar;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(mxdVar3, new pc8(this, str5, b23, b4)), getClassGuid());
                            return true;
                        }
                        h16 K2 = h16.K(this, view3);
                        K2.Z(this.a.c1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            l2d l2dVar3 = this.z2;
                            if (l2dVar3 != null && l2dVar3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, fj6.M0(2131752543, null), new fz8(this, b23, b2), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, fj6.M0(2131743023, null), new fz8(this, b23, b3), false);
                                }
                            }
                            if (!this.p5) {
                                K2.b(R.drawable.msg_calls_regular, fj6.M0(2131752577, null), new fz8(this, b23, (byte) 3), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new fz8(this, b23, (byte) 4), false);
                        if (this.p5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.M0(2131754203, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new s6f(nm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new bt4(yle.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            K2.p(13, nm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = yle.C5;
                                ane.R(textView, yle.W(yle.u0(i3, this.D0), 0, 6), null, ane.M(i3), this.D0);
                                textView.setOnClickListener(new z20((byte) 14));
                            }
                        }
                        K2.c0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.O3 || i == this.N3 || i == this.M3 || i == this.a3) {
                if (i != this.a3 || ((l2dVar = this.z2) != null && !TextUtils.isEmpty(l2dVar.about))) {
                    if (!f2(i, view3)) {
                        if (view3 instanceof s1) {
                            s1 s1Var = (s1) view3;
                            if (s1Var.f0 && s1Var.c0 <= 0.0f) {
                                s1Var.h();
                                return false;
                            }
                        }
                        if (i == this.M3) {
                            dxb dxbVar = this.y2;
                            if (dxbVar != null) {
                                qwb qwbVar = dxbVar.location;
                                if (qwbVar instanceof rwb) {
                                    str4 = ((rwb) qwbVar).address;
                                }
                            }
                        } else if (i == this.O3) {
                            dxb dxbVar2 = this.y2;
                            if (dxbVar2 != null) {
                                str4 = dxbVar2.about;
                            }
                        } else {
                            l2d l2dVar4 = this.z2;
                            if (l2dVar4 != null) {
                                str4 = l2dVar4.about;
                            }
                        }
                        String str6 = str4;
                        if (!TextUtils.isEmpty(str6)) {
                            String[] strArr = {"und"};
                            boolean w = mk7.w1(this.currentAccount).o4.w();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String E0 = h2f.E0();
                            bv bvVar = new bv(this, view3, str6, i, zArr, strArr, E0);
                            if (zArr[0]) {
                                e66.b(str6, new mw1(this, strArr, zArr, E0, w, bvVar), new c18(bvVar, (byte) 26), false);
                                return true;
                            }
                            bvVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.S3 || i == this.T3) && getParentActivity() != null && (l2dVar2 = this.z2) != null) {
                if (i != this.S3) {
                    if (i == this.T3 && !f2(i, view3)) {
                        hub hubVar = this.z2.business_location;
                        if (hubVar != null) {
                            str2 = hubVar.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            z zVar = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                            zVar.a0 = new Path();
                            zVar.setFitItems(true);
                            r7.c(false, false, zVar, R.drawable.msg_copy, fj6.M0(2131751690, null), false, this.D0).setOnClickListener(new ah((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            m8 m8Var = new m8(zVar, -2, -2);
                            m8Var.e = true;
                            m8Var.c = (short) 220;
                            m8Var.setOutsideTouchable(true);
                            m8Var.setClippingEnabled(true);
                            m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            m8Var.setFocusable(true);
                            zVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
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
                            if (nm.S1()) {
                                f3 += view2.getX() + view2.getPaddingLeft();
                                f4 += view2.getY() + view2.getPaddingTop();
                            }
                            m8Var.showAtLocation(getFragmentView(), 0, (int) (f3 - (zVar.getMeasuredWidth() / 2.0f)), (int) f4);
                            m8Var.b();
                            return true;
                        }
                    }
                    return true;
                }
                kub kubVar = l2dVar2.business_work_hours;
                if (kubVar != null) {
                    str2 = h48.s0(this.currentAccount, l2dVar2.user, kubVar);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    z zVar2 = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    zVar2.a0 = new Path();
                    zVar2.setFitItems(true);
                    r7.c(false, false, zVar2, R.drawable.msg_copy, fj6.M0(2131751690, null), false, this.D0).setOnClickListener(new ah((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    m8 m8Var2 = new m8(zVar2, -2, -2);
                    m8Var2.e = true;
                    m8Var2.c = (short) 220;
                    m8Var2.setOutsideTouchable(true);
                    m8Var2.setClippingEnabled(true);
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    m8Var2.setFocusable(true);
                    zVar2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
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
                    if (nm.S1() && (view2 = this.parentLayout.getView()) != null) {
                        f3 += view2.getX() + view2.getPaddingLeft();
                        f4 += view2.getY() + view2.getPaddingTop();
                    }
                    m8Var2.showAtLocation(getFragmentView(), 0, (int) (f3 - (zVar2.getMeasuredWidth() / 2.0f)), (int) f4);
                    m8Var2.b();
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
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.setActive(!z);
        }
        this.actionBar.H(z);
        this.b0.setVisibility(i);
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            nvaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        r09 r09Var2 = this.y0;
        if (r09Var2 != null) {
            r09Var2.setAlpha(1.0f);
        }
        o49 o49Var2 = this.z0;
        if (o49Var2 != null) {
            o49Var2.setAlpha(1.0f);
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
            F3(Q1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0));
        } else {
            this.i2 = this.s6;
            this.k2 = this.t6;
        }
    }

    public final void E4() {
        ImageView imageView;
        bxb bxbVar;
        if (this.n0 == null || (imageView = this.o0) == null) {
            return;
        }
        if (!this.O1 || (bxbVar = this.I2) == null || (bxbVar.flags2 & 2048) == 0) {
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

    @Override // xq6
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    public final bwa F2() {
        p02 p02Var;
        bwa titleTextView;
        if (this.M1 == 2 || (p02Var = this.v5) == null || p02Var.s() == null || (titleTextView = this.v5.s().getTitleTextView()) == null) {
            return null;
        }
        if ((titleTextView.getRightDrawable2() == null || this.f.getRightDrawable2() != null) && !O2(titleTextView)) {
            return null;
        }
        return titleTextView;
    }

    public final void F3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        float O = ((nm.O(8.0f) + (nm.M(42.0f) * ((this.T1 >= ((float) r2()) || max >= 0.33f) ? nm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : h50.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (mob.g(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? nm.m : 0) - (nm.p * 21.0f))));
        this.i2 = (nm.M(7.0f) * f) + nm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(nm.p * 11.0f)) * f) + O + nm.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.y0 == null && this.z0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? nm.m : 0.0f;
        int M = nm.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        r09 r09Var = this.y0;
        if (r09Var != null) {
            float x = oq1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - r09Var.j0) > 0.1f || Math.abs(menuPillLeft - r09Var.k0) > 0.1f || Math.abs(x - r09Var.l0) > 0.1f;
            r09Var.j0 = right;
            r09Var.k0 = menuPillLeft;
            if (z) {
                r09Var.q0.f(true, menuPillLeft);
            }
            r09Var.l0 = x;
            if (z2) {
                r09Var.invalidate();
            }
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            float x2 = oq1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int s2 = s2();
            boolean z3 = Math.abs(right - o49Var.y) > 0.1f || Math.abs(menuPillLeft - o49Var.H) > 0.1f || Math.abs(x2 - o49Var.I) > 0.1f;
            o49Var.y = right;
            o49Var.H = menuPillLeft;
            if (z) {
                o49Var.L.f(true, menuPillLeft);
            }
            o49Var.I = x2;
            o49Var.K = s2 + x2;
            if (z3) {
                o49Var.invalidate();
            }
        }
    }

    public final c63 G2() {
        c63 c63Var = this.M;
        if (c63Var != null) {
            return c63Var;
        }
        this.y = yle.O1.getConstantState().newDrawable().mutate();
        this.L = yle.P1.getConstantState().newDrawable().mutate();
        ck7 ck7Var = this.B6;
        if (ck7Var != null) {
            boolean o = ck7Var.o(yle.I.o());
            ck7 ck7Var2 = this.B6;
            int a = yle.a(0.1f, yle.I.o() ? -0.1f : -0.08f, o ? ck7Var2.k() : ck7Var2.i());
            Drawable drawable = this.y;
            int U0 = nm.U0(this.i6, 1.0f, a, yle.u0(yle.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(U0, mode);
            this.L.setColorFilter(nm.U0(this.i6, 1.0f, -1, yle.u0(yle.X5, this.D0)), mode);
        }
        c63 c63Var2 = new c63(new wo2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = c63Var2;
        return c63Var2;
    }

    public final void G3() {
        g09 g09Var = this.a;
        if (g09Var == null || this.c == null || g09Var.getChildCount() <= 0 || this.H6) {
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
            vv8 vv8Var = this.X;
            if (vv8Var != null && (vv8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(so2.p(yle.u0(yle.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = nm.U0(f, 1.0f, yle.u0(yle.ii, this.D0), yle.u0(yle.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = yle.u0(yle.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = yle.u0(yle.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = yle.u0(yle.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            to2 to2Var = this.m7;
            if (to2Var != null) {
                to2Var.y = yle.u0(yle.fk, this.D0);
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
            ug4.g(e, true);
        }
    }

    public final boolean H2() {
        l2d l2dVar;
        wsb wsbVar;
        int i = 0;
        if (!this.v2 || (l2dVar = this.z2) == null || (wsbVar = l2dVar.bot_info) == null) {
            return false;
        }
        if (wsbVar.privacy_policy_url != null) {
            return true;
        }
        ArrayList<tsb> arrayList = wsbVar.commands;
        int size = arrayList.size();
        while (i < size) {
            tsb tsbVar = arrayList.get(i);
            i++;
            if ("privacy".equals(tsbVar.command)) {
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
            zb6 zb6Var = new zb6(getParentActivity(), 2, 0.6f);
            zb6Var.a = this.V4;
            zb6Var.p = -this.a.getPaddingTop();
            this.c.v0(zb6Var);
        }
    }

    public final void H4() {
        l2d l2dVar;
        if (this.b1 == null) {
            return;
        }
        nm.Y3(this.b1, this.H2 == null && (((l2dVar = this.z2) != null && l2dVar.ttl_period > 0) || (this.y2 != null && qe2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.A5);
    }

    public final void I2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.r2 = point.x > point.y;
    }

    public final ValueAnimator I3(final boolean z) {
        if (z) {
            nm.a3(getParentActivity(), this.classGuid);
            nm.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.setActive(!z);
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
        this.actionBar.H(this.Y1 > 0.5f);
        int i = this.Y1 > 0.5f ? 0 : 8;
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            nvaVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c09
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new c19(this, z, b));
        if (!z) {
            this.g5 = true;
            G3();
            nm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(i63.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        dxb dxbVar;
        float Q1 = Q1();
        this.p6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        lc9 lc9Var = this.s;
        if (lc9Var == null || lc9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) + this.T1) + this.X1) - nm.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!qe2.T(this.I2) || this.I2.megagroup || (dxbVar = this.y2) == null || dxbVar.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    lc9 lc9Var2 = this.s;
                    if (z2) {
                        lc9Var2.setTag(null);
                    } else {
                        lc9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new s09(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        r09 r09Var = this.y0;
        if (r09Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - nm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? nm.m : 0;
            r09Var.m0 = measuredWidth;
            r09Var.o0 = z2;
            r09Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            r09Var.invalidate();
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0) + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        return this.h1 != 0 && getMessagesController().E0().f(this.h1);
    }

    public final void J4() {
        eqa eqaVar;
        sqa sqaVar;
        od6 od6Var;
        int u0;
        this.C6.clear();
        m29 m29Var = this.g1;
        if (m29Var != null) {
            m29Var.a(this.B6, true);
        }
        q09 q09Var = this.r;
        if (q09Var != null) {
            this.r.setTextColor(so2.f(this.o2, N1(q09Var.getTag() instanceof Integer ? yle.u0(((Integer) this.r.getTag()).intValue(), this.D0) : yle.u0(yle.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        k29 k29Var = this.U6;
        if (k29Var != null) {
            k29Var.a(so2.f(this.o2, yle.q1(0.5f, yle.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(so2.f(this.i6, this.B6 != null ? -1 : yle.u0(yle.p8, this.D0), yle.u0(yle.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ck7 ck7Var = this.B6;
            aVar2.L(so2.f(this.i6, ck7Var != null ? 1090519039 : ck7Var != null ? 553648127 : yle.u0(yle.Z7, this.D0), yle.u0(yle.t8, this.D0)), false);
        }
        if (this.y != null) {
            ck7 ck7Var2 = this.B6;
            if (ck7Var2 != null) {
                int g = ck7Var2.g();
                boolean o = this.B6.o(yle.I.o());
                ck7 ck7Var3 = this.B6;
                u0 = yle.a(0.1f, yle.I.o() ? -0.1f : -0.08f, so2.f(0.4f, g, o ? ck7Var3.k() : ck7Var3.i()));
            } else {
                u0 = yle.u0(yle.ii, this.D0);
            }
            this.y.setColorFilter(nm.U0(this.i6, 1.0f, u0, yle.u0(yle.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(nm.U0(this.i6, 1.0f, this.B6 != null ? -1 : yle.u0(yle.ji, this.D0), yle.u0(yle.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            rt1Var.setTextColor(so2.f(this.o2, so2.f(this.i6, this.B6 != null ? -1 : yle.u0(yle.ei, this.D0), yle.u0(yle.xj, this.D0)), -1));
        }
        c90 c90Var = this.d1;
        if (c90Var != null && (od6Var = (od6) c90Var.e) != null) {
            od6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.B6 == null ? so2.f(this.W1, yle.u0(yle.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            e59Var.setColor(this.B6);
        }
        nm.e0(this.a, new hz8(this, (byte) 3));
        e09 e09Var = this.R;
        if (e09Var != null && (sqaVar = e09Var.z0) != null) {
            sqaVar.updateColors();
        }
        e09 e09Var2 = this.R;
        if (e09Var2 != null && (eqaVar = e09Var2.O) != null) {
            eqaVar.p();
        }
        K4();
        j4();
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.f(true, true);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        mk7 messagesController = getMessagesController();
        l2d l2dVar = this.z2;
        messagesController.getClass();
        return mk7.S2(l2dVar);
    }

    public final void K3() {
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            if (this.v1) {
                dz8Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                dz8Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                dz8Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                dz8Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (!qe2.T(O0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = qe2.n0(O0);
                dz8 dz8Var2 = this.d0;
                if (n0) {
                    dz8Var2.I = (byte) 3;
                } else if (qe2.c0(O0)) {
                    dz8Var2.I = (byte) 4;
                } else {
                    dz8Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = yle.u0(yle.gi, this.D0);
                int u02 = yle.u0(yle.hi, this.D0);
                int u03 = yle.u0(yle.fi, this.D0);
                if (this.B6 != null && yle.d1(u0)) {
                    u0 = yle.a(0.05f, -0.04f, this.B6.c(false));
                    ck7 ck7Var = this.B6;
                    if (ck7Var != null) {
                        int d = ck7Var.d(yle.I.o());
                        u02 = yle.z(yle.I.o(), yle.u0(yle.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                lc9 lc9Var = this.K6;
                lc9 lc9Var2 = this.s;
                int[] iArr = this.L6;
                if (lc9Var == lc9Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.K6 = lc9Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                wo2 wo2Var = new wo2(mutate, yle.g0(nm.M(56.0f), u0, u02), 0, 0);
                int M = nm.M(56.0f);
                int M2 = nm.M(56.0f);
                wo2Var.e = M;
                wo2Var.f = M2;
                this.s.setBackground(wo2Var);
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
        k29 k29Var;
        int i;
        int f2;
        o49 o49Var;
        m29 m29Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0);
            this.p2 = f;
            float W1 = nm.W1(f, this.q2);
            this.o2 = W1;
            V1();
            this.b0.setScaleX(this.f2);
            this.b0.setScaleY(this.f2);
            this.b0.setTranslationY(nm.V1((float) Math.ceil(this.e2), 0.0f, W1));
            this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, W1));
            p09 p09Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            p09Var.L = W1;
            p09Var.M = f3;
            p09Var.K = z2;
            r09 r09Var = this.y0;
            if (r09Var != null) {
                r09Var.setExpandProgress(W1);
            }
            o49 o49Var2 = this.z0;
            if (o49Var2 != null) {
                o49Var2.setExpandProgress(W1);
            }
            h5b h5bVar = this.W;
            if (h5bVar != null) {
                h5bVar.setParentExpanded(W1);
            }
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                dz8Var.setParentExpanded(W1);
            }
            N3(W1);
            e59 e59Var = this.f0;
            if (e59Var != null) {
                e59Var.setParentExpanded(W1);
            }
            nva nvaVar = this.X0;
            if (nvaVar != null) {
                float f4 = 1.0f - W1;
                nvaVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                nva nvaVar2 = this.X0;
                nvaVar2.setClickable(nvaVar2.getAlpha() > 0.5f);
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
            z3a z3aVar = this.O;
            if (z3aVar != null) {
                z3aVar.b(so2.f(W1, yle.u0(yle.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : so2.f(W1, yle.u0(yle.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            c63 c63Var = this.M;
            if (c63Var != null) {
                c63Var.a(W1);
            }
            c63 c63Var2 = this.N;
            if (c63Var2 != null) {
                c63Var2.a(W1);
            }
            k4(W1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = nm.O(8.0f);
            float O2 = nm.O(this.t2 ? 8.0f : -24.0f);
            float O3 = nm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float k2 = (((this.T1 + f7) - k2()) - nm.O(30.0f)) - this.f.getBottom();
            float x = oq1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - W1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * W1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = W1 * W1;
            float f14 = (O3 * f13) + f12;
            float x2 = (k2 * f13) + (oq1.x(k2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = nm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float k22 = (((this.T1 + f7) - k2()) - nm.O(10.0f)) - this.r.getBottom();
            float x3 = oq1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * k22) + (f11 * oq1.x(k22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - (nm.p * 21.0f)))) + nm.M(1.3f);
            float O5 = nm.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, x2));
            this.r.setTranslationX(u2(f16, Math.min(1.0f, Q1) * this.R6));
            this.r.setTranslationY(v2(Math.max(O5, x4)));
            e4();
            x4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = yle.u0(num.intValue(), this.D0);
                if (num.intValue() == yle.ki) {
                    z = true;
                    this.r.setTextColor(so2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > s2()) {
                        this.f.setPivotY(nm.Y1(W1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(nm.V1(f17, 1.38f, W1));
                        this.f.setScaleY(nm.V1(f17, 1.38f, W1));
                    }
                    l3(0, Math.min(1.0f, Q1), true);
                    k29Var = this.U6;
                    if (k29Var != null) {
                        k29Var.a(so2.f(this.o2, yle.q1(0.5f, yle.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    rt1 rt1Var = this.f;
                    if (this.B6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = so2.f(this.o2, yle.u0(yle.ei, this.D0), -1);
                    }
                    rt1Var.setTextColor(f2);
                    this.actionBar.M(this.B6 == null ? i : so2.f(W1, yle.u0(yle.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(W1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) nm.V1(nm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
                    layoutParams.height = (int) nm.V1(nm.O(100.0f), (this.T1 + f7) / this.f2, W1);
                    j2();
                    this.b0.requestLayout();
                    o49Var = this.z0;
                    if (o49Var != null) {
                        o49Var.setExpandProgress(W1);
                    }
                    h4();
                    m29Var = this.g1;
                    if (m29Var == null && m29Var.O) {
                        m29Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = yle.u0(yle.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(so2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > s2()) {
            }
            l3(0, Math.min(1.0f, Q1), true);
            k29Var = this.U6;
            if (k29Var != null) {
            }
            rt1 rt1Var2 = this.f;
            if (this.B6 == null) {
            }
            rt1Var2.setTextColor(f2);
            this.actionBar.M(this.B6 == null ? i : so2.f(W1, yle.u0(yle.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(W1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) nm.V1(nm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
            layoutParams2.height = (int) nm.V1(nm.O(100.0f), (this.T1 + f7) / this.f2, W1);
            j2();
            this.b0.requestLayout();
            o49Var = this.z0;
            if (o49Var != null) {
            }
            h4();
            m29Var = this.g1;
            if (m29Var == null) {
            }
        }
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? nm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = nsa.i2;
        int A = zt6.A(6.666f, di0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = di0.g(i) + currentActionBarHeight + A;
        this.m6 = g;
        this.R.p1(A, g, di0.g(this.e7), this.e7 + this.c7);
        if (!this.P5) {
            currentActionBarHeight += nm.M(44.0f);
        }
        this.n6 = currentActionBarHeight;
        r4();
        U1();
    }

    public final boolean M2(v92 v92Var) {
        p02 p02Var = this.v5;
        if (((p02Var instanceof yv1) && !((yv1) p02Var).B4) || !(v92Var.getSubtitleTextView() instanceof bwa)) {
            return false;
        }
        return !TextUtils.equals(((bwa) v92Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    @Override // pu5
    public final void N(float f) {
        qi5 qi5Var = this.k0;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final int N1(int i, Boolean bool) {
        if (this.B6 == null) {
            return i;
        }
        int u0 = yle.u0(yle.m8, this.D0);
        int f = so2.f(0.5f, this.B6.m(yle.I.o()), this.B6.n(yle.I.o()));
        if (yle.d1(u0)) {
            return yle.z(yle.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : yle.q1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : yle.a(-0.2f, 0.2f, yle.q1(0.7f, f));
    }

    public final boolean N2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void N3(float f) {
        this.b6 = f;
        u29 u29Var = this.a6;
        if (u29Var != null) {
            u29Var.c(f);
        }
        t4();
    }

    @Override // fra
    public final void O() {
        H3(false);
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.g1 == null || this.W0 == null || this.T0 == null || this.U0 == null || this.V0 == null || this.s0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.i6);
        t09 t09Var = this.k6;
        t09Var.getClass();
        t09Var.a(aVar, valueOf);
        if (this.i6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        rt1 rt1Var = this.f;
        int i = -1;
        if (this.B6 != null) {
            f = -1;
        } else {
            f = so2.f(this.o2, yle.u0(yle.ei, this.D0), -1);
        }
        rt1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.B6 == null) {
            i = so2.f(this.o2, yle.u0(yle.p8, this.D0), -1);
        }
        aVar2.M(i, false);
    }

    public final void O3(dxb dxbVar) {
        dxb dxbVar2;
        dxb dxbVar3;
        this.y2 = dxbVar;
        if (dxbVar != null) {
            long j = dxbVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.setChatInfo(this.y2);
        }
        af5 af5Var = this.r0;
        if (af5Var != null && !this.t1) {
            af5Var.setChatInfo(this.y2);
        }
        r09 r09Var = this.y0;
        if (r09Var != null && (dxbVar3 = this.y2) != null) {
            r09Var.setStories(dxbVar3.stories);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z = z21.a;
            boolean z2 = (getMessagesController().S3() || (dxbVar2 = this.y2) == null || !dxbVar2.stargifts_available) ? false : true;
            this.W0.R(38, z2);
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                dz8Var.o(3, z2);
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
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - nm.M(21.0f));
                this.f2 = nm.V1(0.42f, this.r6[0], l);
                this.d2 = nm.V1(this.y6, this.r6[1], l);
                this.e2 = nm.V1(translationY, this.r6[2], l);
                this.g2 = nm.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                h5b h5bVar = this.W;
                if (h5bVar != null) {
                    h5bVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                r09 r09Var = this.y0;
                if (r09Var != null) {
                    r09Var.invalidate();
                }
                o49 o49Var = this.z0;
                if (o49Var != null) {
                    o49Var.r = nm.V1(0.0f, this.r6[4], f);
                    this.z0.s = nm.V1(0.0f, this.r6[5], l);
                    o49 o49Var2 = this.z0;
                    o49Var2.w = true;
                    o49Var2.invalidate();
                }
                k29 k29Var = this.U6;
                if (k29Var != null) {
                    k29Var.setAlpha((int) nm.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * nm.M(42.0f)) - nm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                float V1 = nm.V1(y2(0), this.r6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - (nm.p * 21.0f)))) + nm.M(1.3f);
                float O = nm.O(22.7f) + floor;
                this.i2 = nm.V1(floor, this.r6[8], l);
                this.k2 = nm.V1(O, this.r6[9], l);
                float M2 = (this.y6 - nm.M(109.0f)) + nm.M(48.0f);
                float V12 = nm.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = nm.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = nm.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0));
                l3((int) this.r6[10], l, true);
                dz8 dz8Var = this.d0;
                if (dz8Var != null) {
                    dz8Var.setAlpha(nm.V1(0.0f, this.r6[3], f));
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
                hk7 hk7Var = new hk7(this.currentAccount, a());
                this.e0 = hk7Var;
                l2d l2dVar = this.z2;
                if (l2dVar != null && (document = l2dVar.saved_music) != null) {
                    ArrayList arrayList = hk7Var.c;
                    arrayList.clear();
                    hk7Var.b();
                    arrayList.add(0, hk7Var.d(document));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((dc7) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((dc7) this.e0.c.get(0));
        }
        showDialog(new j40(getParentActivity(), this.D0));
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 == null || (tL_emojiStatusCollectible2 = this.Z6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.Z6 = tL_emojiStatusCollectible;
            an5 an5Var = this.W6;
            byte b = 1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.Y6 = null;
            this.W6 = new an5(getParentActivity(), 3);
            this.X6 = yle.s(tL_emojiStatusCollectible.center_color | (-16777216), yle.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.W6.setPadding(nm.M(4.0f), 0, nm.M(4.0f), nm.M(2.0f));
            this.W6.k(yle.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.c0.addView(this.W6, euh.c(24.0f, -1));
            this.W6.x(9.33f);
            an5 an5Var2 = this.W6;
            Typeface o = nm.o();
            an5Var2.L.x(o);
            an5Var2.N.setTypeface(o);
            this.W6.v(tL_emojiStatusCollectible.title);
            an5 an5Var3 = this.W6;
            an5Var3.d = -1L;
            an5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            an5 an5Var4 = this.W6;
            an5Var4.getClass();
            an5Var4.H = nm.O(4.0f);
            an5Var4.I = nm.O(2.66f);
            this.W6.t();
            this.W6.s(16.0f);
            this.W6.y();
            this.W6.setOnClickListener(new tz8(this, tL_emojiStatusCollectible.slug, b));
            if (this.T1 < nm.M(82.0f)) {
                this.Y6 = Boolean.FALSE;
                this.W6.setAlpha(0.0f);
            }
            h4();
            an5 an5Var5 = this.W6;
            Objects.requireNonNull(an5Var5);
            nm.i3(new ni(an5Var5, (byte) 7), 6000L);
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
                            if (!qe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                                if (!i2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new yv1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new yv1(bundle2), false);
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
                ml9.B0(a(), this);
                break;
            case 9:
                h3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ze zeVar = new ze(3, this.D0, getParentActivity());
                zeVar.r(200L);
                mk7.w1(this.currentAccount).S1().j(a(), new ca5((Object) this, (Object) zeVar, (byte) 25), true, this.D0);
                break;
            case 13:
                n3(true);
                break;
            case 14:
                u3();
                break;
            case 15:
                k2d f3 = getUserConfig().f();
                if (f3 != null) {
                    h16 K = h16.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, fj6.M0(2131746031, null), new zc6(this, (byte) 28), false);
                    K.b(R.drawable.msg_copy, fj6.M0(2131746209, null), new b09(f3, b2), false);
                    K.b(R.drawable.msg_edit, fj6.M0(2131746151, null), new l6b(this, b), false);
                    K.o0 = true;
                    K.d0(f - nm.M(8.0f), this.d0.getMeasuredHeight() - nm.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new ula(null));
                break;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof ncf) {
            this.i0.w(null, null, s);
            return;
        }
        if (s instanceof rn) {
            rn rnVar = (rn) s;
            this.i0.w(null, null, rnVar);
            if (z) {
                rnVar.f(this.i0);
                return;
            }
            return;
        }
        au5 D = this.r0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.i0.w(D, str, s);
    }

    public final void R1() {
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - nm.M(21.0f));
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

    public final /* synthetic */ void R2(Context context, long j, yzb yzbVar) {
        int i = this.currentAccount;
        if (yzbVar == null) {
            bi1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            bi1.S0(context, i, yzbVar, j, this.D0);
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
            mk7.w1(i).U(this.o5, j3);
        } else {
            mk7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        v31 v31Var = new v31(getParentActivity(), this.D0);
        v31Var.h(R.raw.chats_infotip, new String[0]);
        v31Var.b.setText(fj6.M0(2131745935, null));
        v41.b0(this).b(v31Var, 1500).j();
    }

    public final void T1() {
        ci9 ci9Var;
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
                g09 g09Var = this.a;
                View I = g09Var.I(view);
                ci9Var = (mg9) (I != null ? g09Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (ci9Var != null ? ci9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : mvh.a((-top) / nm.M(12.0f), 0.0f, 1.0f);
            if (this.d6 != a) {
                this.d6 = a;
                s4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.V4;
            if (i3 != -1 && !z) {
                mg9 mg9Var = (mg9) this.a.N(i3);
                z = mg9Var != null && mg9Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new kz8(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.g6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.g6.setInterpolator(i63.f);
                this.g6.addListener(new s09(this, b));
                this.g6.setDuration(150L);
                this.g6.start();
                ex7.e().k(ex7.A4, Boolean.TRUE);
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

    public final void T2(oi2[] oi2VarArr) {
        v4e v4eVar = new v4e();
        v4eVar.peer = getMessagesController().n1(this.o5);
        v4eVar.id = this.n5;
        v4eVar.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(v4eVar, new bg1((byte) 6));
        oi2 oi2Var = oi2VarArr[0];
        if (oi2Var != null && oi2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        v41.b0(this).E(this.D0).j();
    }

    public final void T3(r19 r19Var) {
        if (this.x5 == r19Var) {
            return;
        }
        this.x5 = r19Var;
        nm.e0(this.a, new hz8(this, (byte) 1));
    }

    public final void U1() {
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.setPagesVisibleOverscanTop((this.j6 || this.i6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        k2d b2;
        z19 z19Var;
        if (getParentActivity() != null) {
            this.a.I0();
            byte b = 3;
            byte b3 = 0;
            if (i >= this.q4 && i < this.r4) {
                nc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                y7d y7dVar = E0.d;
                if (y7dVar == null || i2 >= y7dVar.keys.size()) {
                    return;
                }
                String str = E0.d.keys.get(i2).provider;
                if (TextUtils.equals(str, E0.d.active_provider)) {
                    return;
                }
                y7d y7dVar2 = E0.d;
                if (y7dVar2 != null) {
                    y7dVar2.active_provider = str;
                    E0.i();
                }
                tqd tqdVar = new tqd();
                tqdVar.provider = str;
                ConnectionsManager.getInstance(E0.a).sendRequestTyped(tqdVar, new lc(b3), new mc(E0, b));
                return;
            }
            if (i == this.s4) {
                w3();
                return;
            }
            if (i == this.W3) {
                k2d b22 = getMessagesController().b2(Long.valueOf(this.h1));
                l2d l2dVar = this.z2;
                if (l2dVar != null && l2dVar.starref_program != null) {
                    long e = getUserConfig().e();
                    bv0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new i3f((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (b22 == null || !b22.bot_can_edit) {
                        return;
                    }
                    presentFragment(new dc(this.h1));
                    return;
                }
            }
            if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                v41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 < 0 || (z19Var = this.d) == null) {
                    return;
                }
                z19Var.g(i3);
                return;
            }
            if (i == this.d4) {
                k2d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                cw2 cw2Var = new cw2(bundle, this.D0);
                cw2Var.S = new zz8(this, b23);
                presentFragment(cw2Var);
                return;
            }
            byte b4 = 2;
            if (i == this.a4) {
                TextView textView = (TextView) qk.f0(getParentActivity(), fj6.M0(2131751431, null), fj6.M0(2131751515, null), fj6.M0(2131751514, null), fj6.M0(2131751521, null), new hz8(this, b4), this.D0, false).d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    return;
                }
                return;
            }
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = fj6.M0(2131745740, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745761, null);
                bxb O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                oi2[] oi2VarArr = new oi2[1];
                if (O0 != null && qe2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    oi2 oi2Var = new oi2(1, this.D0, getParentActivity());
                    oi2VarArr[0] = oi2Var;
                    oi2Var.setBackgroundDrawable(yle.L0(false));
                    oi2VarArr[0].e(fj6.M0(2131753681, null), "", true, false, false);
                    oi2VarArr[0].setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                    linearLayout.addView(oi2VarArr[0], euh.o(-1, -2));
                    oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fj6.M0(2131745759, null), new ve8((Object) this, (Object) oi2VarArr, (byte) 18));
                alertDialog$Builder.g(fj6.M0(2131752532, null), new s98((byte) 14));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    ane.X(textView2, yle.k7, null);
                    return;
                }
                return;
            }
            if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ps5(bundle2));
                return;
            }
            if (i == this.B4) {
                showDialog(qk.S(getParentActivity(), this.H2, this.D0).a);
                return;
            }
            if (i == this.R3) {
                r3(view, f, f2, false);
                return;
            }
            if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (v41.a(this)) {
                    v41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                gs0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                u3();
                return;
            }
            if (i == this.Z3) {
                ml9.B0(a(), this);
                return;
            }
            if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                dxb dxbVar = this.y2;
                h(!isEmpty ? dxbVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue()) : dxbVar.participants.participants.get(i - this.F4), false, false, view);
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
                    showDialog(new uq2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new uq2(this, b2.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.M3) {
                if (this.y2.location instanceof rwb) {
                    lk6 lk6Var = new lk6(5);
                    long j2 = this.i1;
                    rwb rwbVar = (rwb) this.y2.location;
                    lk6Var.p0 = -j2;
                    lk6Var.K0 = rwbVar;
                    presentFragment(lk6Var);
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
                vh2 vh2Var = new vh2(bundle3);
                vh2Var.J0(this.y2);
                presentFragment(vh2Var);
                return;
            }
            if (i == this.J4) {
                presentFragment(new hw0(this.i1));
                return;
            }
            if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                vh2 vh2Var2 = new vh2(bundle4);
                vh2Var2.J0(this.y2);
                presentFragment(vh2Var2);
                return;
            }
            if (i == this.L4) {
                this.V0.performClick();
                return;
            }
            if (i == this.M4) {
                presentFragment(new ru0(0, this.h1));
                return;
            }
            if (i == this.N4) {
                presentFragment(new ru0(1, this.h1));
                return;
            }
            if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new sbb(bundle5));
                return;
            }
            if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                vh2 vh2Var3 = new vh2(bundle6);
                vh2Var3.J0(this.y2);
                presentFragment(vh2Var3);
                return;
            }
            if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
                return;
            }
            if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                j6d j6dVar = this.L2;
                privacySettingsActivity.d = j6dVar;
                if (j6dVar != null) {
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
                presentFragment(new of6());
                return;
            }
            if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.u3) {
                showDialog(qk.R(this, this.D0));
                return;
            }
            if (i == this.v3) {
                f21.u(getParentActivity(), fj6.M0(2131743655, null));
                return;
            }
            if (i == this.w3) {
                f21.u(getParentActivity(), fj6.M0(2131746314, null));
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
                ug4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = fj6.M0(2131754073, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    zeVar2.V = fj6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), new ez8(this, b4));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar2);
                    return;
                }
                return;
            }
            if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.Z2) {
                presentFragment(new ng1(null));
                return;
            }
            if (i == this.a3) {
                presentFragment(new UserInfoActivity());
                return;
            }
            if (i == this.X2) {
                presentFragment(new v8(3));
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
                presentFragment(new l9b());
                return;
            }
            if (i == this.k4) {
                presentFragment(new wfe());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                a45.c1(false, ml0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                ps0 ps0Var = this.w2;
                if (ps0Var != null) {
                    ps0Var.k(!ps0Var.f(), new zw8(this, view, (byte) 10));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                qq0 qq0Var = this.x2;
                if (qq0Var != null) {
                    boolean z2 = !qq0Var.e;
                    qq0Var.f = true;
                    qq0Var.e = z2;
                    qq0Var.i();
                    ((pie) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                pie pieVar = (pie) view;
                pieVar.setChecked(!pieVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                ssd ssdVar = new ssd();
                ssdVar.bot = getMessagesController().s1(this.h1);
                boolean d = pieVar.d();
                ssdVar.enabled = d;
                l2d l2dVar2 = this.z2;
                if (l2dVar2 != null) {
                    l2dVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(ssdVar, new se7(this, r1, (byte) 16));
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
                    presentFragment(new yv1(bundle7));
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
            r29 r29Var = this.V6;
            if ((r29Var == null || !r29Var.a()) && !f2(i, view)) {
                zie zieVar = (zie) view;
                if (zieVar.d.getDrawable() != null) {
                    t3(zieVar.getImageView());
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
            long j2 = t9f.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.C5;
            if (j == j2) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        } else {
            q09 q09Var = this.r;
            this.M6 = q09Var == null ? 0.0f : q09Var.getAlpha();
        }
        boolean z = this.h1 == t9f.h(this.currentAccount).n;
        if (z && this.E5) {
            this.D5 = nm.M(28.0f) * this.M6;
            q09 q09Var2 = this.r;
            if (q09Var2 != null) {
                q09Var2.setTranslationX(u2(this.Q6, this.S6));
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
        k29 k29Var = this.U6;
        if (k29Var != null) {
            k29Var.e = 1.0f - f;
            k29Var.invalidateSelf();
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
            j29 j29Var = this.e;
            if (j29Var.x) {
                int size = j29Var.r.size();
                j29 j29Var2 = this.e;
                if (i < size) {
                    valueOf = j29Var2.r.get(i);
                } else {
                    int l = eu2.l(1, i, j29Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!j29Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = eu2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof i29)) {
                            i29 i29Var = (i29) valueOf;
                            lr5 parentLayout = getParentLayout();
                            i29Var.b.run();
                            nm.k3(parentLayout, i29Var.c);
                        } else if (valueOf instanceof zj7) {
                            ex7.f(this.currentAccount).k(ex7.e1, this.e.I, ((zj7) valueOf).c);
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
            if (!(valueOf instanceof i29)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(int i) {
        SharedPreferences g1 = mk7.g1();
        if (nm.S1()) {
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

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        qi5 qi5Var = this.k0;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(0.0f);
    }

    public final void W1() {
        h5b h5bVar = this.W;
        if (h5bVar != null) {
            h5bVar.setVisibility(!this.j6 && this.p6);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        o41 h;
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
                if (j == 0 || (e = cn.e(this.currentAccount, j)) == null || (h = v41.b0(this).h(e, 1, new hz8(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void W3(l2d l2dVar, x29 x29Var, o29 o29Var) {
        this.z2 = l2dVar;
        h5b h5bVar = this.W;
        if (h5bVar != null) {
            h5bVar.set(l2dVar.stars_rating);
        }
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setStories(this.z2.stories);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setHasStories(j3());
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.setUserInfo(this.z2);
        }
        x29 x29Var2 = this.A2;
        if (x29Var2 == null) {
            this.A2 = x29Var;
        } else {
            x29Var = x29Var2;
        }
        if (x29Var == null) {
            x29Var = new x29(this.currentAccount);
            this.A2 = x29Var;
        }
        zc6 zc6Var = new zc6(this, (byte) 25);
        if (x29Var.c) {
            zc6Var.run();
        } else {
            x29Var.h.add(zc6Var);
        }
        this.A2.b(this.z2);
        o29 o29Var2 = this.C2;
        if (o29Var2 == null) {
            this.C2 = o29Var;
        } else {
            o29Var = o29Var2;
        }
        boolean z = true;
        if (o29Var == null) {
            o29Var = o29.c(this.currentAccount, this.z2, o29Var);
            this.C2 = o29Var;
            this.B2 = o29Var != null;
        }
        byte b = 20;
        if (o29Var != null) {
            zc6 zc6Var2 = new zc6(this, b);
            if (o29Var.b) {
                zc6Var2.run();
            } else {
                o29Var.h.add(zc6Var2);
            }
        }
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            koc R2 = getMessagesController().R2(this.h1);
            if (R2 != null && !(R2 instanceof loc)) {
                z = false;
            }
            nvaVar.R(20, z);
            boolean H2 = H2();
            nva nvaVar2 = this.W0;
            if (H2) {
                nvaVar2.T(44);
            } else {
                nvaVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean A0 = nsa.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            w61[] w61VarArr = this.L5;
            if (i > 0) {
                w61VarArr[0].i(fj6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                w61VarArr[0].i(this.K5, true, true);
                return;
            }
        }
        if (i > 0 || !mk7.w1(this.currentAccount).p5()) {
            this.L5[0].i(fj6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.L5[0].i(this.J5, true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            k2d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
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
            pjd pjdVar = (pjd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, ex7.f2, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = pjdVar.photo.video_sizes.isEmpty() ? null : pg4.z(1000, pjdVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = pjdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                pg4.I(this.currentAccount);
                File M = pg4.M(y, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String k = mob.k(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                zt5.z().P(k, mob.k(sb2, y.location.local_id, "@50_50"), au5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                pg4.I(this.currentAccount);
                new File(str).renameTo(pg4.M(z, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                pg4.I(this.currentAccount);
                File M2 = pg4.M(y2, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            l2d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = pjdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
        }
        this.s2 = (nm.S1() || this.r2 || !this.i0.getImageReceiver().D() || nm.E1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        af5 af5Var = this.r0;
        af5Var.L0 = true;
        af5Var.O0 = this.O2;
        af5Var.u1 = null;
        af5Var.v1 = null;
        af5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(mk7.A5));
        getNotificationCenter().k(ex7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0), i63.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - r2(), i63.h);
                return;
            }
        }
        boolean z = k2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), i63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, i63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, i63.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), i63.h);
        }
    }

    @Override // hsa
    public final void Y() {
        gsa gsaVar;
        e09 e09Var = this.R;
        if (e09Var != null && (gsaVar = this.U) != null) {
            e09Var.setNewMediaCounts(gsaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        d0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (qe2.q0(r1, mk7.w1(r1).m4.g(r2.id, r13)) != false) goto L166;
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
        dxb dxbVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z14;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        boolean z15;
        dxb dxbVar2;
        qu5 qu5Var;
        dz8 dz8Var;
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
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && qe2.w(1, O0)) {
                    Z1(context);
                }
                if (qe2.T(O0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!qe2.y(15, O0)) {
                            if (O0 != null && O0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (qe2.N(O0) || (O0.megagroup && qe2.w(1, O0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (qe2.w(14, O0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!O0.megagroup || O0.gigagroup) ? fj6.M0(2131744324, null) : fj6.M0(2131744322, null));
                            this.s1 = true;
                            if (!O0.megagroup || O0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                dxbVar2 = this.y2;
                                if ((!dxbVar2.can_view_stats || dxbVar2.can_view_revenue || dxbVar2.can_view_stars_revenue || getMessagesController().S1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, fj6.M0(2131744312, null));
                                }
                                oe2 i1 = getMessagesController().i1(this.i1, false, null);
                                this.P0 = i1 == null;
                                z11 = i1 == null || z15;
                            } else {
                                z15 = true;
                            }
                        } else {
                            z15 = false;
                        }
                        z12 = false;
                        dxbVar2 = this.y2;
                        if (!dxbVar2.can_view_stats) {
                        }
                        this.W0.e(19, R.drawable.msg_stats, fj6.M0(2131744312, null));
                        oe2 i12 = getMessagesController().i1(this.i1, false, null);
                        this.P0 = i12 == null;
                        if (i12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().S1();
                    if (O0 == null || !qe2.R(O0) || (!O0.creator && ((tL_chatAdminRights2 = O0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().S1();
                        if (O0 != null && qe2.R(O0) && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, fj6.M0(2131747342, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, fj6.M0(2131747342, null));
                        z13 = true;
                    }
                    if (!O0.megagroup) {
                        if (qe2.t0(O0)) {
                            this.W0.e(10, R.drawable.msg_share, fj6.M0(2131752925, null));
                            z3 = !O0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = z21.a;
                        if (getMessagesController().S3()) {
                            z14 = false;
                        } else {
                            h7b.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, fj6.M0(2131746167, null));
                            nva nvaVar = this.W0;
                            dxb dxbVar3 = this.y2;
                            nvaVar.R(38, dxbVar3 != null && dxbVar3.stargifts_available);
                            z14 = true;
                        }
                        dxb dxbVar4 = this.y2;
                        if (dxbVar4 == null || dxbVar4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, fj6.M0(2131742966, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                        }
                        bxb bxbVar = this.I2;
                        if (bxbVar.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131748640, null));
                            this.W0.e(45, R.drawable.msg_delete, fj6.M0(2131752355, null)).c(yle.k7, yle.j7);
                        } else if (bxbVar.left || bxbVar.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131748640, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        qu5Var = this.u0;
                        nva nvaVar2 = this.W0;
                        if (qu5Var == null) {
                        }
                        if (K2()) {
                        }
                        if (this.h1 != 0) {
                            a8 e = this.W0.e(24, R.drawable.msg_report, fj6.M0(2131745760, null));
                            int i2 = yle.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, fj6.M0(2131748349, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        dz8Var = this.d0;
                        if (dz8Var == null) {
                        }
                        u4(z);
                        F4(z16);
                    }
                    dxb dxbVar5 = this.y2;
                    if (dxbVar5 == null || !dxbVar5.participants_hidden || qe2.N(O0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, fj6.M0(2131745286, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && qe2.e(i3, O0, mk7.w1(i3).m4.g(O0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, fj6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                    }
                    if (O0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131748627, null));
                        this.W0.e(45, R.drawable.msg_delete, fj6.M0(2131751453, null)).c(yle.k7, yle.j7);
                    } else if (O0.left || O0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131748627, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    qu5Var = this.u0;
                    nva nvaVar22 = this.W0;
                    if (qu5Var == null) {
                        nvaVar22.e(33, R.drawable.msg_openprofile, fj6.M0(2131745065, null));
                        this.W0.e(21, R.drawable.msg_gallery, fj6.M0(2131745458, null));
                        this.W0.e(35, R.drawable.msg_delete, fj6.M0(2131751521, null));
                    } else {
                        nvaVar22.e(21, R.drawable.msg_gallery, fj6.M0(2131745458, null));
                    }
                    if (K2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        a8 e2 = this.W0.e(24, R.drawable.msg_report, fj6.M0(2131745760, null));
                        int i22 = yle.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, fj6.M0(2131748349, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.T(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    dz8Var = this.d0;
                    if (dz8Var == null) {
                        dz8Var.J = true;
                        dz8Var.o(4, z3);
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
                                    bxb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                                    if (qe2.c0(O02) || qe2.n0(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!qe2.T(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        dz8 dz8Var2 = this.d0;
                        if (dz8Var2.J) {
                            dz8Var2.J = z16;
                            dz8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    u4(z);
                    F4(z16);
                }
                if (this.y2 != null) {
                    if (qe2.w(14, O0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, fj6.M0(2131744322, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    oe2 i13 = getMessagesController().i1(this.i1, false, null);
                    this.P0 = i13 != null;
                    if (i13 != null || z10) {
                        z9 = true;
                        if (qe2.w(1, O0)) {
                            this.R0 = true;
                        }
                        if (!qe2.k0(O0) && !qe2.l0(O0) && ((dxbVar = this.y2) == null || !dxbVar.participants_hidden || qe2.N(O0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, fj6.M0(2131745286, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131751496, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (qe2.w(1, O0)) {
                }
                if (!qe2.k0(O0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, fj6.M0(2131745286, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, fj6.M0(2131751496, null));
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
            qu5Var = this.u0;
            nva nvaVar222 = this.W0;
            if (qu5Var == null) {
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
            dz8Var = this.d0;
            if (dz8Var == null) {
            }
            u4(z);
            F4(z16);
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
            return;
        }
        if (faf.D(b2)) {
            if (this.v1) {
                dz8 dz8Var3 = this.d0;
                if (dz8Var3 != null) {
                    this.R0 = !(dz8Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, fj6.M0(2131751201, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, fj6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, fj6.M0(2131746211, null));
            i4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, fj6.M0(2131746151, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, fj6.M0(2131746210, null));
                v4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (b2.bot && b2.bot_can_edit) {
                this.R0 = true;
            }
            l2d l2dVar = this.z2;
            if (l2dVar != null && l2dVar.phone_calls_available) {
                this.P0 = true;
                this.Q0 = l2dVar.video_calls_available;
            }
            if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                if (this.H2 == null) {
                    Z1(context);
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, fj6.M0(2131744984, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? fj6.M0(2131753647, null) : fj6.M0(2131743326, null));
                this.W0.e(4, R.drawable.msg_edit, fj6.M0(2131751205, null));
                this.W0.e(5, R.drawable.msg_delete, fj6.M0(2131751475, null));
            } else if (mk7.O2(b2)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, fj6.M0(2131743326, null));
                }
                this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                boolean z21 = this.v2;
                nva nvaVar3 = this.W0;
                if (z21) {
                    nvaVar3.e(10, R.drawable.msg_share, fj6.M0(2131752925, null));
                    z17 = true;
                } else {
                    nvaVar3.e(1, R.drawable.msg_addcontact, fj6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, fj6.M0(2131744984, null));
                }
                boolean z22 = this.v2;
                nva nvaVar4 = this.W0;
                if (z22) {
                    nvaVar4.e(44, R.drawable.menu_privacy_policy, fj6.M0(2131752956, null));
                    boolean H2 = H2();
                    nva nvaVar5 = this.W0;
                    if (H2) {
                        nvaVar5.T(44);
                    } else {
                        nvaVar5.u(44);
                    }
                    a8 e3 = this.W0.e(24, R.drawable.msg_report, fj6.M0(2131745760, null));
                    int i4 = yle.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    nva nvaVar6 = this.W0;
                    if (z23) {
                        nvaVar6.e(2, R.drawable.msg_retry, fj6.M0(2131752938, null));
                    } else {
                        nvaVar6.e(2, R.drawable.msg_block2, fj6.M0(2131751497, null)).c(i4, i4);
                    }
                } else {
                    nvaVar4.e(2, R.drawable.msg_block, !this.n1 ? fj6.M0(2131753647, null) : fj6.M0(2131743326, null));
                }
                if (!faf.z(b2) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = z21.a;
                        if (!b2.self || b2.bot || mk7.O2(b2) || getMessagesController().S3()) {
                            z18 = false;
                        } else {
                            h7b.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, fj6.M0(2131746168, null));
                            z18 = true;
                        }
                        if (getMessagesController().r4.D0.f && !mk7.O2(b2) && !faf.C(b2.id)) {
                            this.W0.e(48, R.drawable.ic_gram, fj6.M0(2131742404, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, fj6.M0(2131744332, null));
                        nva nvaVar7 = this.W0;
                        koc R2 = getMessagesController().R2(this.h1);
                        nvaVar7.R(20, R2 != null || (R2 instanceof loc));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, fj6.M0(2131751351, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, fj6.M0(2131751073, null));
                            l2d l2dVar2 = this.z2;
                            boolean z25 = (l2dVar2.noforwards_my_enabled || l2dVar2.noforwards_peer_enabled) ? false : true;
                            this.W0.R(46, z25);
                            this.W0.R(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, fj6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!faf.z(b2)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = z21.a;
                    if (b2.self) {
                    }
                    z18 = false;
                    if (getMessagesController().r4.D0.f) {
                        this.W0.e(48, R.drawable.ic_gram, fj6.M0(2131742404, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, fj6.M0(2131744332, null));
                    nva nvaVar72 = this.W0;
                    koc R22 = getMessagesController().R2(this.h1);
                    nvaVar72.R(20, R22 != null || (R22 instanceof loc));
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
        qu5Var = this.u0;
        nva nvaVar2222 = this.W0;
        if (qu5Var == null) {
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
        dz8Var = this.d0;
        if (dz8Var == null) {
        }
        u4(z);
        F4(z16);
    }

    public final void Y2(g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(au5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                z19 z19Var = this.d;
                if (z19Var != null) {
                    z19Var.f();
                }
                k3(true);
            }
            af5 af5Var = this.r0;
            au5 e = au5.e(this.N2);
            this.O2 = e;
            af5Var.A(e, au5.e(this.M2));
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
            bce bceVar = new bce();
            if (g6cVar != null) {
                bceVar.file = g6cVar;
                bceVar.flags |= 1;
            }
            if (g6cVar2 != null) {
                bceVar.video = g6cVar2;
                int i = bceVar.flags;
                bceVar.video_start_ts = d;
                bceVar.flags = i | 6;
            }
            if (videoSize != null) {
                bceVar.video_emoji_markup = videoSize;
                bceVar.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(bceVar, new se7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        View[] viewArr;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new u29(this.glassEngine, baseSimpleGlass);
        nn0 m = awg.m(this.D0);
        boolean z = this.P5;
        if (z) {
            e09 e09Var = this.R;
            kn0 kn0Var = this.a6.g;
            dn3 dn3Var = e09Var.G0;
            sqa sqaVar = e09Var.z0;
            if (sqaVar != null) {
                in0 c = kn0Var.c(sqaVar, m, false);
                c.s(nm.M(18.0f));
                c.r(nm.M(6.666f));
                sqaVar.setBlurredBackground(c);
                sqaVar.invalidate();
                if (dn3Var != null) {
                    in0 c2 = kn0Var.c(dn3Var, m, false);
                    c2.s(nm.M(24.0f));
                    c2.r(nm.M(7.0f));
                    dn3Var.setBlurredBackground(c2);
                    dn3Var.invalidate();
                }
                e09Var.P1 = kn0Var;
                e09Var.Q1 = m;
                eqa eqaVar = e09Var.O;
                if (eqaVar != null) {
                    eqaVar.k(kn0Var, m);
                }
            }
        }
        if (z && (viewArr = this.Z5) != null) {
            for (View view : viewArr) {
                in0 c3 = this.a6.g.c(view, m, false);
                c3.r(nm.M(8.0f));
                c3.s(nm.M(22.0f));
                view.setBackground(c3);
            }
        }
        m29 m29Var = this.g1;
        if (m29Var != null) {
            u29 u29Var = this.a6;
            int i = m29Var.L;
            boolean z2 = m29Var.c;
            if (u29Var.j != i || u29Var.k != z2) {
                u29Var.j = i;
                u29Var.k = z2;
                u29Var.b();
            }
        }
        this.a6.c(this.b6);
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            dz8Var.setGlassFactory(this.a6.c);
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            e59Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        gva gvaVar = this.simpleActionBar;
        u29 u29Var2 = this.a6;
        kn0 kn0Var2 = u29Var2.e;
        b75 b75Var = u29Var2.f;
        gvaVar.E0 = kn0Var2;
        gvaVar.F0 = b75Var;
        gvaVar.setBackground(null);
        this.X5 = awg.m(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.Y5);
        t4();
        baseSimpleGlass.p = this.h7;
        View view2 = new View(getParentActivity());
        this.l6 = view2;
        view2.setAlpha(0.0f);
        this.B5.getViewTreeObserver().addOnPreDrawListener(new ec(this, (byte) 9));
        this.R.f(this.l6);
        View view3 = this.l6;
        view3.setBackground(baseSimpleGlass.b(view3));
        View view4 = new View(getParentActivity());
        this.S5 = view4;
        view4.setBackground(baseSimpleGlass.b(view4));
        j19 j19Var = this.B5;
        j19Var.addView(this.S5, j19Var.indexOfChild(this.c0), euh.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new zc6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new c90(context, this.W0.getPopupLayout().getSwipeBack(), new f09(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = yle.u0(yle.h6, this.D0);
            c90 c90Var = this.d1;
            od6 od6Var = (od6) c90Var.e;
            if (od6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fj6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) nm.P2(fj6.M0(2131753801, null), u0, new qz(c90Var, (byte) 9)));
                od6Var.setText(spannableStringBuilder);
            }
        }
        l2d l2dVar = this.z2;
        if (l2dVar == null) {
            dxb dxbVar = this.y2;
            i = dxbVar != null ? dxbVar.ttl_period : 0;
        } else {
            i = l2dVar.ttl_period;
        }
        yqe a = yqe.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, fj6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, l2d l2dVar, osb osbVar, TLRPC.TL_error tL_error) {
        String str;
        if (mob.d(psb.b, tLObject)) {
            o41 Q = v41.b0(this).Q(R.raw.contact_check, 36, fj6.M0(2131746389, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = l2dVar.flags2;
        if (osbVar == null) {
            l2dVar.flags2 = i & (-33);
        } else {
            l2dVar.flags2 = i | 32;
        }
        l2dVar.birthday = osbVar;
        getMessagesStorage().r2(l2dVar, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            eu2.v(null, 2131743294, v41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fj6.M0(2131746385, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131746386, null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            showDialog(zeVar);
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
            qi5 qi5Var = this.k0;
            if (z) {
                qi5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                qi5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        qi5 qi5Var2 = this.k0;
        byte b = 1;
        if (z) {
            qi5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<qi5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qi5Var2, (Property<qi5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new c19(this, z, b));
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
        r29 r29Var = this.V6;
        if (r29Var != null) {
            r29Var.b(this.C2);
            this.V6.invalidate();
        } else {
            r29 r29Var2 = new r29(this, this.C2);
            this.V6 = r29Var2;
            ((FrameLayout) this.fragmentView).addView(r29Var2, euh.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        mk7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = qe2.T(this.I2) && !this.I2.megagroup;
        int i = h36.s1;
        h36.A0(parentActivity, this, v41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            z19 z19Var = this.d;
            if (z19Var != null) {
                z19Var.f();
            }
        }
        if (eVar instanceof yv1) {
            ((yv1) eVar).nc(false, true);
        }
        return false;
    }

    public final void a4() {
        dz0 dz0Var;
        qy0 qy0Var;
        int i;
        int i2;
        CharSequence charSequence;
        final byte b;
        Activity parentActivity = getParentActivity();
        final l2d l2dVar = this.z2;
        if (l2dVar == null || l2dVar.stars_rating == null) {
            return;
        }
        ule uleVar = null;
        dz0 j = nu8.j(getParentActivity(), false, 1, null);
        qy0 qy0Var2 = j.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != t9f.h(this.currentAccount).e());
        limitPreviewView.setStarRating(l2dVar.stars_rating);
        limitPreviewView.setTranslationY(-nm.M(14.0f));
        linearLayout.addView(limitPreviewView, euh.t(-1, -2, 17, 0, 20, 0, 10));
        byte b2 = 8;
        if (l2dVar.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, euh.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            TextView[] textViewArr = new od6[2];
            final byte b3 = 0;
            int i4 = b3;
            while (true) {
                i2 = i3;
                if (i4 >= i3) {
                    break;
                }
                ik ikVar = new ik(parentActivity, uleVar, b2);
                textViewArr[i4] = ikVar;
                ikVar.setGravity(17);
                textViewArr[i4].setTextSize(1, 12.0f);
                ane.X(textViewArr[i4], yle.s6, null);
                ane.G(textViewArr[i4], yle.Rc, null);
                frameLayout.addView(textViewArr[i4], euh.e(-1, -1, ex7.D1));
                textViewArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                textViewArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                textViewArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i3 = i2;
                b2 = 8;
                i4++;
            }
            final mc7 mc7Var = new mc7(textViewArr, (byte) 21);
            boolean z = a() == t9f.h(this.currentAccount).e();
            long j2 = l2dVar.stars_rating.stars;
            gtc gtcVar = l2dVar.stars_my_pending_rating;
            qy0Var = qy0Var2;
            long j3 = (-j2) - (gtcVar != null ? gtcVar.stars - j2 : 0L);
            int max = Math.max(1, (l2dVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j4 = l2dVar.stars_my_pending_rating.stars;
            long j5 = l2dVar.stars_rating.stars;
            long j6 = j4 - j5;
            if ((j5 >= 0 || z) && (!z || j3 <= 0)) {
                charSequence = " ";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = fj6.H(',', "StarRatingFuture", max);
                String H2 = fj6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[0] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i2] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append(charSequence);
                dz0Var = j;
                spannableStringBuilder.append((CharSequence) nm.I2(nm.S2(fj6.M0(2131744606, null), -1, i2, new Runnable() { // from class: vz8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        mc7 mc7Var2 = mc7Var;
                        l2d l2dVar2 = l2dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                mc7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                mc7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = 0;
                textViewArr[0].setOnClickListener(new View.OnClickListener() { // from class: wz8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        mc7 mc7Var2 = mc7Var;
                        l2d l2dVar2 = l2dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                mc7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                mc7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[0].setText(spannableStringBuilder);
            } else {
                boolean z2 = z;
                ane.X(textViewArr[0], yle.k7, null);
                if (z2) {
                    textViewArr[0].setText(nm.X2(fj6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    dz0Var = j;
                    charSequence = " ";
                } else {
                    charSequence = " ";
                    textViewArr[0].setText(nm.X2(fj6.a0(null, null, 2131744592, gj3.k(t9f.w0, a()))));
                    dz0Var = j;
                }
                b = 0;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = fj6.H(',', "StarRatingFuturePreview1", max);
            String H4 = fj6.H(',', "StarRatingFuturePreview2", (int) j6);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b4 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append(charSequence);
            spannableStringBuilder2.append((CharSequence) nm.I2(nm.S2(fj6.M0(2131744605, null), -1, 2, new Runnable() { // from class: vz8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    mc7 mc7Var2 = mc7Var;
                    l2d l2dVar2 = l2dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                            mc7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                            mc7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: wz8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    mc7 mc7Var2 = mc7Var;
                    l2d l2dVar2 = l2dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                            mc7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                            mc7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            dz0Var = j;
            qy0Var = qy0Var2;
        }
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(fj6.M0(2131744587, null));
        textView.setTextSize(1, 20.0f);
        int i5 = yle.A6;
        ane.X(textView, i5, this.D0);
        linearLayout.addView(textView, euh.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        if (l2dVar.id == t9f.h(this.currentAccount).e()) {
            textView2.setText(nm.X2(fj6.M0(2131744588, null)));
            i = 1;
        } else {
            i = 1;
            y69.q(null, null, 2131744618, new Object[]{gj3.k(t9f.w0, a())}, textView2);
        }
        textView2.setTextSize(i, 14.0f);
        ane.X(textView2, i5, this.D0);
        linearLayout.addView(textView2, euh.t(-1, -2, 17, 20, 0, 20, 12));
        ev8 ev8Var = new ev8(parentActivity, this.D0);
        ev8Var.a.l(fj6.M0(2131744586, null), false);
        String M0 = fj6.M0(2131744621, null);
        int i6 = yle.xi;
        ev8Var.b.setText(fj6.V(null, null, 2131744617, c2(M0, i6, this.D0)));
        ev8Var.d.setVisibility(8);
        ImageView imageView = ev8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        ule uleVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ane.s(imageView, i5, uleVar2, mode);
        linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        ev8 ev8Var2 = new ev8(parentActivity, this.D0);
        ev8Var2.a.l(fj6.M0(2131744585, null), false);
        ev8Var2.b.setText(fj6.V(null, null, 2131744616, c2(fj6.M0(2131744621, null), i6, this.D0)));
        ev8Var2.d.setVisibility(8);
        ImageView imageView2 = ev8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        ane.s(imageView2, i5, this.D0, mode);
        linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        ev8 ev8Var3 = new ev8(parentActivity, this.D0);
        ev8Var3.a.l(fj6.M0(2131744584, null), false);
        String M02 = fj6.M0(2131744619, null);
        int f = yle.I.o() ? so2.f(0.25f, yle.u0(yle.g6, this.D0), -16777216) : yle.u0(yle.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        e19 e19Var = new e19(9);
        e19Var.w = M02;
        if (e19Var.c != null) {
            e19Var.c = null;
            e19Var.a();
        }
        e19Var.f = f;
        e19Var.n = false;
        spannableStringBuilder3.setSpan(e19Var, 0, spannableStringBuilder3.length(), 0);
        ev8Var3.b.setText(fj6.V(null, null, 2131744615, spannableStringBuilder3));
        ev8Var3.d.setVisibility(8);
        ImageView imageView3 = ev8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        ane.s(imageView3, i5, this.D0, mode);
        linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        w61 w61Var = new w61(this.D0, parentActivity, true);
        w61Var.setOnClickListener(new w00(qy0Var, (byte) 1));
        w61Var.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
        linearLayout.addView(w61Var, euh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        dz0 dz0Var2 = dz0Var;
        dz0Var2.Q = linearLayout;
        dz0Var2.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.b8));
        hashSet.add(Integer.valueOf(yle.ki));
        hashSet.add(Integer.valueOf(yle.ei));
        hashSet.add(Integer.valueOf(yle.ad));
        hashSet.add(Integer.valueOf(yle.Z7));
    }

    public final void b2(Context context) {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            nm.F2(gvaVar);
        }
        b19 b19Var = new b19(this, context, this.D0);
        this.simpleActionBar = b19Var;
        b19Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wh0(this, (byte) 5));
        boolean z = this.M0;
        gva gvaVar2 = this.simpleActionBar;
        if (z) {
            gvaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(fj6.M0(2131746031, null));
        } else {
            gvaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 6));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3(k2d k2dVar, String str, boolean z, boolean z2) {
        phe.c(getParentActivity(), this.currentAccount, a(), k2dVar, str, z, z2, this.D0);
    }

    public final void b4() {
        Long l;
        if (this.f6 != null) {
            return;
        }
        hba[] hbaVarArr = new hba[1];
        Rect rect = nm.Q;
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            Drawable rightDrawable = rt1Var.getRightDrawable();
            rt1 rt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(rt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(rt1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.c0.getHeight() - rect.centerY())) - nm.M(i);
        float M2 = nm.M(324.0f);
        Point point = nm.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = mvh.b(centerX - (min / 2), 0, point.x - min);
        v09 v09Var = new v09(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, hbaVarArr);
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            v09Var.setExpireDateHint(gj3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            v09Var.setSelected(l2);
        } else {
            an anVar = this.J;
            if (anVar != null) {
                Drawable drawable = anVar.f[0];
                if (drawable instanceof cn) {
                    l = Long.valueOf(((cn) drawable).h());
                    v09Var.setSelected(l);
                }
            }
            l = null;
            v09Var.setSelected(l);
        }
        v09Var.setSaveState(3);
        v09Var.x(this.J, this.f);
        w09 w09Var = new w09(this, v09Var);
        this.f6 = w09Var;
        hbaVarArr[0] = w09Var;
        int[] iArr = new int[2];
        rt1 rt1Var3 = this.f;
        if (rt1Var3 != null) {
            rt1Var3.getLocationOnScreen(iArr);
        }
        hbaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        hbaVarArr[0].a();
    }

    public final /* synthetic */ void c3() {
        mk7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        e09 e09Var = this.R;
        sqa sqaVar = e09Var.z0;
        if (e09Var.k1 != null && sqaVar != null) {
            boolean q0 = e09Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = sqaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                pnc a0 = nsa.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(nm.M(69.0f)).setDuration(180L).setInterpolator(i63.h).withEndAction(new zc6(this, (byte) 18)).start();
        v41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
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
        lr5 lr5Var;
        lr5 lr5Var2;
        LaunchActivity launchActivity;
        wv1 wv1Var;
        y24 y24Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (y24Var = wv1Var.f) != null && (y24Var == null || y24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        y30 y30Var = new y30(this, context, this.D0, (byte) 6);
        boolean z = true;
        y30Var.setForceSkipTouches(true);
        y30Var.setBackgroundColor(0);
        y30Var.L(this.B6 != null ? 553648127 : yle.u0(yle.Z7, this.D0), false);
        int i = yle.p8;
        y30Var.M(yle.u0(i, this.D0), false);
        y30Var.M(yle.u0(i, this.D0), true);
        y30Var.setCastShadows(false);
        y30Var.setAddToContainer(false);
        y30Var.setClipContent(true);
        if (!this.M0 && (((lr5Var = this.parentLayout) == null || !((ActionBarLayout) lr5Var).b) && ((nm.S1() || this.inBubbleMode) && (!nm.S1() || this.inBubbleMode || (lr5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || lr5Var2 != launchActivity.u0)))) {
            z = false;
        }
        y30Var.setOccupyStatusBar(z);
        if (!this.M0) {
            y30Var.setBackButtonDrawable(new ff0(false));
            y30Var.getBackButton().setTranslationX(nm.M(2.0f));
            ImageView backButton = y30Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return y30Var;
        }
        y30Var.setBackButtonDrawable(new ff0(false));
        y30Var.getBackButton().setTranslationX(nm.M(2.0f));
        y30Var.e.setContentDescription(fj6.M0(2131746031, null));
        y30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        y30Var.e.setColorFilter(yle.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        y30Var.e.setOnClickListener(new jz8(this, (byte) 5));
        return y30Var;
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
        l2d l2dVar;
        dxb dxbVar;
        ?? r12;
        TLRPC.Document document;
        int i2;
        Object obj;
        ule uleVar;
        int i3;
        ?? r5;
        int i4;
        l2d l2dVar2;
        tyb tybVar;
        wv1 wv1Var;
        y24 y24Var;
        yle.V(context);
        ?? r0 = 0;
        yle.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (y24Var = wv1Var.f) != null && (y24Var == null || y24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new h19(this, context));
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new j19(this, context);
        tjf tjfVar = new tjf(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        kn0 kn0Var = this.g7;
        kn0Var.e(tjfVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new w61[2];
            this.Z5 = new sn8[2];
            int i5 = 0;
            for (int i6 = 2; i5 < i6; i6 = 2) {
                sn8[] sn8VarArr = this.Z5;
                sn8 sn8Var = new sn8(context);
                sn8VarArr[i5] = sn8Var;
                in0 b = getBaseSimpleGlass().c.b(sn8Var, new bn0(yle.X5, this.D0));
                b.r(nm.M(8.0f));
                b.s(nm.M(22.0f));
                sn8Var.setBackground(b);
                this.I5[i5] = new FrameLayout(context);
                this.L5[i5] = new w61(context, this.D0);
                this.L5[i5].setRoundRadius(nm.M(19.0f));
                this.L5[i5].setUseWrapContent(true);
                this.L5[i5].setPadding(nm.M(16.0f), r0, nm.M(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new to2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) fj6.L0(2131744229));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new to2(R.drawable.filled_add_album), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) fj6.L0(2131744224));
                    this.L5[i5].h(this.J5, r0);
                } else {
                    this.L5[i5].h(fj6.L0(2131743902), r0);
                }
                sn8Var.setOnClickListener(new v0(this, i5, (byte) 21));
                u0i.b(sn8Var, 0.02f, 1.2f);
                this.L5[i5].setStateListAnimator(null);
                sn8Var.addView(this.L5[i5], euh.e(-2, -1, 17));
                this.I5[i5].addView(sn8Var, euh.e(-2, 60, 1));
                this.H5.addView(this.I5[i5], euh.e(-1, -1, 87));
                if (i5 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i5], 1.0f);
                }
                i5++;
                r0 = 0;
            }
        }
        dxb dxbVar2 = this.y2;
        ArrayList arrayList = (dxbVar2 == null || (tybVar = dxbVar2.participants) == null || tybVar.participants.size() <= 5) ? null : this.G2;
        if (this.A1) {
            i = 6;
        } else if (!this.w1 || (((l2dVar = this.z2) == null || l2dVar.stargifts_count <= 0) && ((dxbVar = this.y2) == null || dxbVar.stargifts_count <= 0))) {
            i = this.u1 ? 10 : arrayList != null ? 7 : -1;
        } else {
            this.z1 = true;
            i = 14;
        }
        b2(context);
        long j2 = j;
        gsa gsaVar = this.U;
        l2d l2dVar3 = this.z2;
        e09 e09Var2 = new e09(this, context, j2, gsaVar, l2dVar3 != null ? l2dVar3.common_chats_count : 0, this.G2, this.y2, l2dVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = e09Var2;
        e09Var2.setLayoutParams(new oh9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new e59(context);
            n29 n29Var = new n29(context);
            this.g0 = n29Var;
            this.f0.setTrailingView(n29Var);
            u29 u29Var = this.a6;
            if (u29Var != null) {
                this.f0.setGlassFactory(u29Var.c);
            }
            this.g0.setOnClickListener(new jz8(this, b3));
            this.f0.setColor(this.B6);
            l2d l2dVar4 = this.z2;
            if (l2dVar4 != null && (document = l2dVar4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new jz8(this, b2));
            this.d0 = new dz8(context, nm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new ez8(this, b2));
        } else {
            r12 = 0;
        }
        mva E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && jx2.r(this.currentAccount).v(7) == null) {
            jx2.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.u0 != null && !this.v1) {
            nva a = E.a(32, R.drawable.outline_header_search);
            a.N();
            a.L(new s30(this, b4));
            this.X0 = a;
            a.setContentDescription(fj6.L0(2131745288));
            this.X0.setSearchFieldHint(fj6.L0(2131745288));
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
        nva a2 = E.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(fj6.L0(2131743026));
        if (this.i1 != 0) {
            this.T0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = qe2.W(this.I2);
            nva nvaVar = this.T0;
            if (W) {
                nvaVar.setContentDescription(fj6.L0(2131742857));
            } else {
                nvaVar.setContentDescription(fj6.L0(2131742716));
            }
        } else {
            nva a3 = E.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(fj6.L0(2131752577));
        }
        if (this.v1) {
            nva a4 = E.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(fj6.L0(2131751258));
        } else {
            nva a5 = E.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(fj6.L0(2131751258));
        }
        nva a6 = E.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new f09(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        ane.s(imageView, yle.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        nm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, euh.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(fj6.L0(2131754834));
        this.W0.M(kn0Var, awg.h(this.resourceProvider));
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
        this.d = new z19(this, context);
        this.e = new j29(this, context);
        sd0 sd0Var = new sd0();
        this.t0 = sd0Var;
        sd0Var.p = 2.3809524f;
        byte b5 = 1;
        sd0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        j19 j19Var = (j19) this.fragmentView;
        this.B5 = j19Var;
        j19Var.setClipChildren(r12);
        g09 g09Var = new g09(this, context, this.D0);
        this.a = g09Var;
        g09Var.setLegacySections(r12);
        this.a.z1();
        g09 g09Var2 = this.a;
        g09Var2.getClass();
        g09Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        fif fifVar = new fif(this.a, (ViewGroup) this.fragmentView, new cj5(this, (byte) 1));
        fifVar.h = true;
        i09 i09Var = new i09(this);
        this.a.setItemAnimator(i09Var);
        i09Var.e = (short) 320;
        i09Var.d = (short) 320;
        i09Var.c = (short) 320;
        i09Var.m = r12;
        i09Var.C = r12;
        i63 i63Var = i63.h;
        i09Var.o(i63Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        j09 j09Var = new j09(this);
        this.c = j09Var;
        j09Var.i1(1);
        j09 j09Var2 = this.c;
        j09Var2.r = r12;
        this.a.setLayoutManager(j09Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, euh.e(-1, -1, 51));
        this.a.setOnItemClickListener(new hu0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new m09(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            O();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            ch9 ch9Var = new ch9(context);
            this.b = ch9Var;
            ch9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new xb6(1, r12));
            ane.H(this.b, yle.Y7, this.D0);
            this.b.setAdapter(this.e);
            uleVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            ane.h(yle.X5, this.D0, this.b);
            frameLayout.addView(this.b, euh.e(-1, -1, 51));
            this.b.setOnItemClickListener(new el4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new ez8(this, (byte) 5));
            this.b.setOnScrollListener(new n09(this, r12));
            this.b.x1(1, true);
            scb scbVar = new scb(context);
            this.S = scbVar;
            scbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            uleVar = null;
        }
        if (this.H1 != 0) {
            i3 = i2;
            bxb O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                ttd ttdVar = new ttd();
                ttdVar.channel = mk7.k1(O0);
                ttdVar.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(ttdVar, new qz8(this, b2));
            }
            sn8 sn8Var2 = new sn8(context, (byte) 3);
            sn8Var2.setWillNotDraw(r12);
            sn8Var2.setPadding(r12, r12, r12, nm.n);
            frameLayout.addView(sn8Var2, euh.a(-1.0f, (nm.n / nm.p) + 51.0f, 83));
            sn8Var2.setOnClickListener(new rz8(this, O0, b5));
            TextView textView = new TextView(context);
            ane.X(textView, yle.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(nm.o());
            textView.setText(fj6.L0(2131753682));
            sn8Var2.addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, nm.M(48.0f));
            this.a.setBottomGlowOffset(nm.M(48.0f));
        } else {
            i3 = i2;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        m29 m29Var = new m29(this, context);
        this.g1 = m29Var;
        m29Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(yle.U6));
        frameLayout.addView(this.g1);
        lo loVar = new lo(context);
        this.h0 = loVar;
        loVar.setPivotX(nm.M(30.0f));
        this.h0.setPivotY(nm.M(30.0f));
        this.b0 = new tx5((byte) 19, context, this);
        this.c0 = new p8a((byte) 26, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(nm.M(11.0f));
        nm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, euh.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        s49 s49Var = new s49(context);
        this.x0 = s49Var;
        s49Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, euh.e(100, 100, 51));
        this.c0.addView(this.x0, euh.c(-1.0f, -1));
        p09 p09Var = new p09(context);
        this.i0 = p09Var;
        p09Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, euh.c(-1.0f, -1));
        this.i0.setOnClickListener(new jz8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new ku(this, (byte) 12));
        qi5 qi5Var = new qi5(this, context);
        this.k0 = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, euh.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(5.0f), nm.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        yqe yqeVar = new yqe(context, uleVar);
        this.p0 = yqeVar;
        imageView4.setImageDrawable(yqeVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, euh.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new um0());
        frameLayout.addView(this.m0, euh.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        ane.s(this.n0, yle.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, euh.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, euh.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        af5 af5Var = this.r0;
        if (af5Var != null) {
            af5Var.K();
        }
        a39 a39Var = this.q0;
        if (a39Var != null) {
            a39Var.c();
        }
        this.Q = new a29(this, context);
        a39 a39Var2 = new a39(context);
        this.q0 = a39Var2;
        a39Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        g09 g09Var3 = this.a;
        p09 p09Var2 = this.i0;
        getClassGuid();
        this.r0 = new af5(this, context, j4, aVar, g09Var3, p09Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (l2dVar2 = this.z2) != null) {
            this.C5 = l2dVar2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, euh.c(138.0f, -1));
        this.c0.addView(this.Q);
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            this.c0.addView(dz8Var, euh.c(-1.0f, -1));
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            this.c0.addView(e59Var, euh.c(-1.0f, -1));
            this.c0.addView(this.g0, euh.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        b29 b29Var = new b29(this, context);
        this.s0 = b29Var;
        this.c0.addView(b29Var, euh.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        rt1 rt1Var = new rt1((byte) 3, context, this);
        this.f = rt1Var;
        rt1Var.setTextColor(getThemedColor(yle.ei));
        this.f.setPadding(r12, nm.M(6.0f), r12, nm.M(4.0f));
        this.f.setTextSizePx(nm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(nm.o());
        this.f.setLeftDrawableTopPadding(-nm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, euh.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        q09 q09Var = new q09(this, context);
        this.r = q09Var;
        q09Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(yle.v8), null));
        this.r.setTextSizePx(nm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(nm.M(8.0f));
        this.r.setPivotY(nm.M(8.0f));
        this.r.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, euh.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        h5b h5bVar = new h5b(context);
        this.W = h5bVar;
        h5bVar.setLayoutParams(euh.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new ez8(this, (byte) 8));
        this.W.setOnClickListener(new jz8(this, (byte) 11));
        l2d l2dVar5 = this.z2;
        if (l2dVar5 != null) {
            this.W.set(l2dVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new r09(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        l2d l2dVar6 = this.z2;
        if (l2dVar6 != null) {
            this.y0.setStories(l2dVar6.stories);
        } else {
            dxb dxbVar3 = this.y2;
            if (dxbVar3 != null) {
                this.y0.setStories(dxbVar3.stories);
            }
        }
        p09 p09Var3 = this.i0;
        if (p09Var3 != null) {
            p09Var3.setHasStories(j3());
        }
        this.c0.addView(this.y0, euh.c(-1.0f, -1));
        o49 o49Var = new o49(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = o49Var;
        o49Var.setBubbles(this.P5);
        this.z0.setClubColor(new a09(this, r12));
        this.z0.setLensBackground(new ez8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, euh.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            p8a p8aVar = this.c0;
            r5 = 1;
            p8aVar.addView(frontLayer, p8aVar.indexOfChild(this.x0) + 1, euh.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        lc9 lc9Var = new lc9(context);
        this.s = lc9Var;
        if (this.d0 != null) {
            lc9Var.setVisibility(8);
        }
        K4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(fj6.L0(2131742966));
        } else if (this.u0 != null) {
            this.Y = new ic9(R.raw.camera_outline, nm.M(56.0f), nm.M(56.0f), false, null);
            this.Z = new ic9(R.raw.camera_outline, nm.M(42.0f), nm.M(42.0f), false, null);
            dz8 dz8Var2 = this.d0;
            if (dz8Var2 != null) {
                dz8Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                dz8 dz8Var3 = this.d0;
                if (dz8Var3.J) {
                    dz8Var3.J = r12;
                    dz8Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(fj6.L0(2131754901));
                this.s.setPadding(nm.M(2.0f), r12, r12, nm.M(2.0f));
            }
        } else {
            dz8 dz8Var4 = this.d0;
            if (dz8Var4 != 0) {
                dz8Var4.o(r12, r5);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(fj6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, euh.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new jz8(this, r12));
        k3(r12);
        if (i3 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new n09(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        byte b6 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new kz8(this, r12));
        this.n2.setInterpolator(i63Var);
        this.n2.addListener(new s09(this, r12));
        C4();
        d0();
        an5 an5Var = new an5(getContext(), 3);
        an5Var.r(r5);
        an5Var.h = nm.M(310.0f);
        an5Var.d = 2300L;
        an5Var.a0 = r5;
        an5Var.e = r5;
        an5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        an5Var.y0 = nm.M(4.0f);
        this.a0 = an5Var;
        an5Var.setPadding(nm.M(8.0f), r12, nm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, euh.e(-1, ex7.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        kf5 kf5Var = new kf5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = kf5Var;
        kf5Var.E = new u09(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(yle.c6));
        H4();
        vv8 vv8Var = new vv8(r5, context, this);
        this.X = vv8Var;
        int i7 = yle.X5;
        vv8Var.setForeground(new ColorDrawable(so2.p(getThemedColor(i7), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new jz8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, euh.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, euh.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        dz8 dz8Var5 = this.d0;
        if (dz8Var5 != null && dz8Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(R.drawable.call);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(nm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? nm.m : r12;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        ane.h(i7, this.D0, frameLayout2);
        View view = new View(context);
        ane.h(yle.X6, this.D0, view);
        this.N5.addView(view, euh.d(-1, 1.0f / nm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new w61(context, this.D0);
        this.O5.h(fj6.L0(2131745475), r12);
        this.N5.addView(this.O5, euh.d(-1, 48.0f, ex7.D1, 10.0f, (1.0f / nm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new jz8(this, b6));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(nm.M(69.0f));
        this.B5.addView(this.N5, euh.e(-1, -2, i4));
        this.h7 = new ci0(this, fifVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        ez8 ez8Var = new ez8(this, (byte) 3);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view2, ez8Var);
        return this.fragmentView;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // fra
    public final void d0() {
        int i;
        int i2;
        e09 e09Var = this.R;
        if (e09Var == null || this.r == null) {
            return;
        }
        int closestTab = e09Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    U3(fj6.M0(2131744932, null));
                    return;
                } else {
                    U3(fj6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                U3(fj6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                U3(fj6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            U3(fj6.G(i2, "Photos", new Object[0]) + ", " + fj6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                U3(fj6.M0(2131750749, null));
                return;
            } else {
                U3(fj6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                U3(fj6.M0(2131742934, null));
                return;
            } else {
                U3(fj6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                U3(fj6.M0(2131744934, null));
                return;
            } else {
                U3(fj6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                U3(fj6.M0(2131747920, null));
                return;
            } else {
                U3(fj6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                U3(fj6.M0(2131754875, null));
                return;
            } else {
                U3(fj6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            U3(fj6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            U3(this.r.getText());
            return;
        }
        if (closestTab == 8 || nsa.A0(closestTab)) {
            boolean z = this.v2;
            e09 e09Var2 = this.R;
            if (z) {
                U3(e09Var2.P(false));
                return;
            } else if (e09Var2.Y(closestTab) > 0) {
                U3(fj6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                U3(fj6.M0(2131746156, null));
                return;
            }
        }
        if (closestTab == 13) {
            U3(this.R.P(true));
            return;
        }
        if (closestTab == 9) {
            U3(fj6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            nj7 N0 = mk7.w1(this.currentAccount).N0(a());
            U3(fj6.G(N0 == null ? 0 : N0.b.size() + N0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                eqa eqaVar = this.R.O;
                U3(fj6.H(',', "ProfileGiftsCount", eqaVar != null ? eqaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        U3(fj6.M0(2131744926, null));
                        return;
                    } else {
                        U3(fj6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        n3a J1 = getMessagesController().J1();
        long a = a();
        ArrayList arrayList = J1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            m3a m3aVar = (m3a) arrayList.get(i10);
            if (m3aVar.a == a) {
                i = m3aVar.e;
                break;
            }
            i10++;
        }
        U3(fj6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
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
        ofFloat.addUpdateListener(new kz8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        this.E6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.E6.addListener(new s09(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(k2d k2dVar) {
        if (this.d4 >= 0) {
            if (this.V4 == -1) {
                C4();
                this.d.f();
            } else {
                w4(false, false);
            }
        }
        if (this.V4 == -1) {
            if (this.r2 || nm.S1()) {
                this.a.setPadding(0, r2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                L3(1.0f);
                this.T1 = r2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    z19 z19Var = this.d;
                    if (i >= z19Var.e.R2) {
                        break;
                    }
                    ci9 a = z19Var.a(null, z19Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i2) + currentActionBarHeight));
                g09 g09Var = this.a;
                g09Var.setPadding(0, g09Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, k2dVar, 8);
    }

    public final void d4() {
        if (!this.t2) {
            q09 q09Var = this.r;
            if (q09Var != null) {
                Object tag = q09Var.getTag();
                boolean z = tag instanceof Integer;
                q09 q09Var2 = this.r;
                if (z) {
                    q09Var2.setTextColor(N1(yle.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    q09Var2.setTextColor(N1(yle.u0(yle.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : yle.u0(yle.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            z3a z3aVar = this.O;
            if (z3aVar != null) {
                z3aVar.b(yle.u0(yle.b8, this.D0));
            }
            rt1 rt1Var = this.f;
            if (rt1Var != null) {
                rt1Var.setTextColor(yle.u0(yle.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.M(this.B6 == null ? yle.u0(yle.p8, this.D0) : -1, false);
                this.actionBar.L(this.B6 != null ? 553648127 : yle.u0(yle.Z7, this.D0), false);
            }
        }
        j4();
        J4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        z19 z19Var;
        lr5 lr5Var;
        dxb dxbVar;
        k2d b2;
        dxb dxbVar2;
        dxb dxbVar3;
        bxb bxbVar;
        g09 g09Var;
        g09 g09Var2;
        mg9 mg9Var;
        byte b = 22;
        if (i == ex7.K5 || i == ex7.v3) {
            if (qe2.R(mk7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
                getMessagesController().S1().j(a(), new ao0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = mk7.A5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    B4(true);
                }
                if ((intValue & 1024) == 0 || (g09Var2 = this.a) == null || (mg9Var = (mg9) g09Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(mg9Var, this.K3);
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
                if (!objArr2 == true || (g09Var = this.a) == null) {
                    return;
                }
                int childCount = g09Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof q9f) {
                        ((q9f) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ex7.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (bxbVar = this.I2) == null || bxbVar.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            z4(true);
            B4(false);
            return;
        }
        if (i == ex7.N || i == ex7.d1) {
            Y1(true);
            return;
        }
        if (i == ex7.c0) {
            if (this.m1) {
                nm.h3(new zw8(this, objArr, (byte) 15));
                return;
            }
            return;
        }
        if (i == ex7.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.H2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.H2 = encryptedChat;
            w4(false, false);
            i64 i64Var = this.b2;
            if (i64Var != null) {
                i64Var.k();
                return;
            }
            return;
        }
        if (i == ex7.i0) {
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
        if (i == ex7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                bxb bxbVar2 = this.I2;
                if (longValue == bxbVar2.id && qe2.w(14, bxbVar2)) {
                    dxb P0 = mk7.w1(this.currentAccount).P0(l2.longValue());
                    if (P0 != null) {
                        dxb dxbVar4 = this.y2;
                        if (dxbVar4 != null) {
                            P0.participants = dxbVar4.participants;
                        }
                        this.y2 = P0;
                    }
                    e09 e09Var = this.R;
                    if (e09Var != null) {
                        e09Var.setChatInfo(this.y2);
                    }
                    dxb dxbVar5 = this.y2;
                    if (dxbVar5 != null) {
                        y6c y6cVar = dxbVar5.call;
                        boolean z4 = this.s1;
                        if (y6cVar != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    r09 r09Var = this.y0;
                    if (r09Var != null && (dxbVar3 = this.y2) != null) {
                        r09Var.setStories(dxbVar3.stories);
                    }
                    o49 o49Var = this.z0;
                    if (o49Var != null) {
                        o49Var.c();
                    }
                    p09 p09Var = this.i0;
                    if (p09Var != null) {
                        p09Var.setHasStories(j3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = z21.a;
                        r7 = (getMessagesController().S3() || (dxbVar2 = this.y2) == null || !dxbVar2.stargifts_available) ? false : true;
                        this.W0.R(38, r7);
                        dz8 dz8Var = this.d0;
                        if (dz8Var != null) {
                            dz8Var.o(3, r7);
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
        if (i == ex7.V) {
            dxb dxbVar6 = (dxb) objArr[0];
            if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && dxbVar6.id == b2.linked_community_id) {
                w4(true, false);
            }
            bxb bxbVar3 = this.I2;
            if (bxbVar3 != null && dxbVar6.id == bxbVar3.linked_community_id) {
                w4(true, false);
            }
            if (dxbVar6.id == this.i1) {
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                dxb dxbVar7 = this.y2;
                if ((dxbVar7 instanceof exb) && dxbVar6.participants == null) {
                    dxbVar6.participants = dxbVar7.participants;
                }
                Object[] objArr3 = dxbVar7 == null && (dxbVar6 instanceof exb);
                this.y2 = dxbVar6;
                if (this.p1 == 0) {
                    long j = dxbVar6.migrated_from_chat_id;
                    if (j != 0) {
                        this.p1 = -j;
                        getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                    }
                }
                h2();
                af5 af5Var = this.r0;
                if (af5Var != null && !this.t1) {
                    af5Var.setChatInfo(this.y2);
                }
                w4(true, false);
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    this.I2 = O0;
                    Y1(true);
                }
                i64 i64Var2 = this.b2;
                if (i64Var2 != null) {
                    i64Var2.k();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    n2(true);
                }
                f4();
                H4();
                r09 r09Var2 = this.y0;
                if (r09Var2 != null && (dxbVar = this.y2) != null) {
                    r09Var2.setStories(dxbVar.stories);
                }
                o49 o49Var2 = this.z0;
                if (o49Var2 != null) {
                    o49Var2.c();
                }
                p09 p09Var2 = this.i0;
                if (p09Var2 != null) {
                    p09Var2.setHasStories(j3());
                }
                e09 e09Var2 = this.R;
                if (e09Var2 != null) {
                    e09Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ex7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (lr5Var = this.parentLayout) != null && lr5Var.getFragmentStack().contains(this)) {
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
        if (i == ex7.F0) {
            wsb wsbVar = (wsb) objArr[0];
            if (wsbVar.user_id == this.h1) {
                this.J2 = wsbVar;
                w4(false, false);
                return;
            }
            return;
        }
        byte b3 = 20;
        if (i == ex7.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                l2d l2dVar = (l2d) objArr[1];
                this.z2 = l2dVar;
                h5b h5bVar = this.W;
                if (h5bVar != null) {
                    h5bVar.set(l2dVar.stars_rating);
                }
                r09 r09Var3 = this.y0;
                if (r09Var3 != null) {
                    r09Var3.setStories(this.z2.stories);
                }
                o49 o49Var3 = this.z0;
                if (o49Var3 != null) {
                    o49Var3.c();
                }
                p09 p09Var3 = this.i0;
                if (p09Var3 != null) {
                    p09Var3.setHasStories(j3());
                }
                e09 e09Var3 = this.R;
                if (e09Var3 != null) {
                    e09Var3.setUserInfo(this.z2);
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
                    e09 e09Var4 = this.R;
                    if (e09Var4 != null) {
                        e09Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        d0();
                        gsa gsaVar = this.U;
                        if (gsaVar == null || gsaVar.H) {
                            resumeDelayedFragmentAnimation();
                            k3(true);
                        }
                    }
                }
                f4();
                H4();
                if (this.A2 == null && !N2()) {
                    x29 x29Var = new x29(this.currentAccount);
                    this.A2 = x29Var;
                    zc6 zc6Var = new zc6(this, (byte) 19);
                    if (x29Var.c) {
                        zc6Var.run();
                    } else {
                        x29Var.h.add(zc6Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!N2()) {
                    o29 o29Var = this.C2;
                    o29 c = o29.c(this.currentAccount, this.z2, o29Var);
                    this.C2 = c;
                    this.B2 = c != o29Var;
                    if (c != null) {
                        zc6 zc6Var2 = new zc6(this, b3);
                        if (c.b) {
                            zc6Var2.run();
                        } else {
                            c.h.add(zc6Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean H2 = H2();
                    nva nvaVar = this.W0;
                    if (H2) {
                        nvaVar.T(44);
                    } else {
                        nvaVar.u(44);
                    }
                    l2d l2dVar2 = this.z2;
                    if (!l2dVar2.noforwards_my_enabled && !l2dVar2.noforwards_peer_enabled) {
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
        if (i == ex7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                dc7 dc7Var = (dc7) arrayList.get(i7);
                if (this.H2 != null) {
                    aec aecVar = dc7Var.k.action;
                    if ((aecVar instanceof TLRPC.TL_messageEncryptedAction) && (aecVar.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (z19Var = this.d) != null) {
                        z19Var.f();
                    }
                }
            }
            return;
        }
        if (i == ex7.r4) {
            g09 g09Var3 = this.a;
            if (g09Var3 != null) {
                g09Var3.n1();
                return;
            }
            return;
        }
        if (i == ex7.G4) {
            w4(false, false);
            return;
        }
        if (i == ex7.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            C4();
            z19 z19Var2 = this.d;
            if (z19Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                z19Var2.f();
                return;
            }
            return;
        }
        if (i == ex7.z5) {
            if (this.t1) {
                B4(false);
                return;
            }
            return;
        }
        if (i == ex7.F1) {
            j29 j29Var = this.e;
            if (j29Var != null) {
                j29Var.c = j29.I(this);
                this.e.w.clear();
                this.e.K();
                j29 j29Var2 = this.e;
                j29Var2.J(j29Var2.H);
                return;
            }
            return;
        }
        if (i == ex7.e0) {
            B4(false);
            return;
        }
        if (i == ex7.E5 || i == ex7.O5) {
            p09 p09Var4 = this.i0;
            if (p09Var4 != null) {
                p09Var4.setHasStories(j3());
                this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, this.o2));
            }
            r09 r09Var4 = this.y0;
            if (r09Var4 != null) {
                l2d l2dVar3 = this.z2;
                if (l2dVar3 != null) {
                    r09Var4.setStories(l2dVar3.stories);
                    return;
                }
                dxb dxbVar8 = this.y2;
                if (dxbVar8 != null) {
                    r09Var4.setStories(dxbVar8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.o3) {
            nva nvaVar2 = this.W0;
            if (nvaVar2 != null) {
                koc R2 = getMessagesController().R2(this.h1);
                if (R2 != null && !(R2 instanceof loc)) {
                    r7 = false;
                }
                nvaVar2.R(20, r7);
            }
            i4();
            return;
        }
        if (i == ex7.o5) {
            i4();
            return;
        }
        if (i == ex7.E3) {
            w4(false, false);
            return;
        }
        if (i == ex7.I3) {
            w4(false, false);
            return;
        }
        if (i == ex7.g4) {
            if (J2()) {
                w4(false, false);
                return;
            }
            return;
        }
        if (i == ex7.J3) {
            w4(false, false);
            return;
        }
        if (i == ex7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                lr5 lr5Var2 = this.parentLayout;
                if (lr5Var2 == null || lr5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == ex7.l3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.V4 >= 0 || longValue3 != a()) {
                return;
            }
            C4();
            d0();
            z19 z19Var3 = this.d;
            if (z19Var3 != null) {
                z19Var3.f();
                return;
            }
            return;
        }
        if (i == ex7.M3) {
            if (((Long) objArr[0]).longValue() != a() || N2()) {
                return;
            }
            if (this.V4 >= 0) {
                e09 e09Var5 = this.R;
                if (e09Var5 != null) {
                    e09Var5.T1(true);
                    return;
                }
                return;
            }
            C4();
            d0();
            z19 z19Var4 = this.d;
            if (z19Var4 != null) {
                z19Var4.f();
            }
            nm.h3(new zc6(this, (byte) 21));
            return;
        }
        if (i == ex7.c4) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            l2d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                this.z2 = c2;
            }
            C4();
            d0();
            g09 g09Var4 = this.a;
            if (g09Var4 != null && g09Var4.g0()) {
                this.a.post(new zc6(this, b));
                return;
            }
            z19 z19Var5 = this.d;
            if (z19Var5 != null) {
                z19Var5.f();
                return;
            }
            return;
        }
        if (i != ex7.d4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        bxb bxbVar4 = this.I2;
        if (bxbVar4 == null || bxbVar4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        sp6 sp6Var = this.F1;
        if (sp6Var != null && (chatParticipant = (TLRPC.ChatParticipant) sp6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.K2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.c5;
            if (i3 >= arrayList2.size()) {
                nm.a4(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        qu5 qu5Var = this.u0;
        if (qu5Var == null || !qu5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        qu5 qu5Var = this.u0;
        return (qu5Var == null || dialog != qu5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // fra
    public final bxb e() {
        return this.I2;
    }

    public final void e2(int i, View view) {
        h16 K = h16.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, fj6.M0(2131751690, null), new zc6(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, fj6.M0(2131751258, null), new zc6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, fj6.M0(2131745852, null), new yl7((Object) this, i, (byte) 11), true);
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
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.j6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            nva nvaVar = this.X0;
            if (nvaVar.J.getWidth() != 0 && !nvaVar.e.isFocused()) {
                nvaVar.e.requestFocus();
                nm.J3(nvaVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        nva nvaVar2 = this.W0;
        if (nvaVar2 != null) {
            nvaVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.H(this.Y1 < 0.5f);
        nva nvaVar3 = this.W0;
        if (nvaVar3 != null) {
            nvaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        tx5 tx5Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0);
        dz8 dz8Var = this.d0;
        boolean z = this.J1;
        dz8Var.e = z;
        if (z && this.M1 == 2 && (tx5Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * tx5Var.getHeight());
            this.d0.setAlpha(this.W1);
            dz8 dz8Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            dz8Var2.x = nm.M(74.0f);
            dz8Var2.setTranslationY(measuredWidth);
            dz8Var2.invalidate();
        } else {
            dz8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - nm.M((this.T4 || this.U4) ? 25.0f : 0.0f);
            float min = Math.min(nm.M(74.0f), M - f);
            dz8 dz8Var3 = this.d0;
            dz8Var3.x = min;
            dz8Var3.setTranslationY(M - min);
            dz8Var3.invalidate();
        }
        ImageView imageView = this.S0;
        if (imageView == null || imageView.getTag() == null) {
            return;
        }
        this.d0.getClass();
        if (this.S0.getVisibility() == 0) {
            this.S0.setVisibility(8);
        }
        if (this.S0.getTag() instanceof r7) {
            ((r7) this.S0.getTag()).setAlpha(1.0f);
        }
    }

    @Override // fra
    public final ch9 f() {
        return this.a;
    }

    @Override // fra
    public final boolean f0() {
        return this.D1;
    }

    public final boolean f2(final int i, View view) {
        k2d f;
        String str;
        hub hubVar;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final l2d l2dVar = this.z2;
            if (l2dVar == null) {
                l2dVar = getMessagesController().c2(f.id);
            }
            if (l2dVar != null) {
                String M0 = fj6.M0(2131751690, null);
                String M02 = fj6.M0(2131743609, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = l2dVar.about;
                    if (i == this.a3) {
                        M02 = fj6.M0(2131753675, null);
                    }
                } else if (i == this.S3) {
                    str = h48.s0(this.currentAccount, f, l2dVar.business_work_hours);
                    M0 = fj6.M0(2131746196, null);
                    M02 = fj6.M0(2131752704, null);
                } else if (i == this.T3) {
                    str = l2dVar.business_location.address;
                    M0 = fj6.M0(2131746191, null);
                    M02 = fj6.M0(2131752636, null);
                } else if (i == this.P3) {
                    str = faf.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = fj6.M0(2131746209, null);
                    M02 = fj6.M0(2131743080, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = fj6.M0(2131746827, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.l0(this.z2.birthday);
                    M02 = fj6.M0(2131753670, null);
                } else {
                    str = null;
                }
                h16 K = h16.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (hubVar = l2dVar.business_location) != null) {
                    if (hubVar.geo_point != null) {
                        K.b(R.drawable.msg_view_file, fj6.M0(2131746187, null), new zc6(this, (byte) 8), false);
                    }
                    K.b(R.drawable.msg_map, fj6.M0(2131746189, null), new zc6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new s28((Object) this, (Object) str, (Object) M02, (byte) 26), false);
                }
                byte b2 = 11;
                final byte b3 = 1;
                if (i == this.S3) {
                    K.b(R.drawable.msg_edit, fj6.M0(2131746195, null), new zc6(this, b2), false);
                    K.b(R.drawable.msg_delete, fj6.M0(2131746194, null), new Runnable(this) { // from class: mz8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final int i2 = i;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() { // from class: nz8
                                        @Override // re
                                        public final void u(ze zeVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    ypd ypdVar = new ypd();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(ypdVar, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    xpd xpdVar = new xpd();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(xpdVar, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() { // from class: nz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    ypd ypdVar = new ypd();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(ypdVar, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    xpd xpdVar = new xpd();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(xpdVar, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(R.drawable.msg_edit, fj6.M0(2131746190, null), new zc6(this, (byte) 12), false);
                    K.b(R.drawable.msg_delete, fj6.M0(2131746188, null), new Runnable(this) { // from class: mz8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final int i2 = i;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() { // from class: nz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    ypd ypdVar = new ypd();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(ypdVar, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    xpd xpdVar = new xpd();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(xpdVar, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() { // from class: nz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    ypd ypdVar = new ypd();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(ypdVar, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    xpd xpdVar = new xpd();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(xpdVar, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(R.drawable.msg_edit, fj6.M0(2131746151, null), new zc6(this, (byte) 13), false);
                } else if (i == this.O3 || i == this.N3 || i == this.a3) {
                    K.b(R.drawable.msg_edit, fj6.M0(2131746208, null), new zc6(this, (byte) 14), false);
                } else if (i == this.K3) {
                    K.b(R.drawable.menu_storage_path, fj6.M0(2131746177, null), new zc6(this, (byte) 15), false);
                } else if (i == this.Y2) {
                    K.b(R.drawable.msg_edit, fj6.M0(2131746256, null), new Runnable(this) { // from class: lz8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131753671, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar2, int i2) {
                                            byte b6 = b5;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131746213, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i2) {
                                            byte b62 = b6;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, fj6.M0(2131745852, null), new Runnable(this) { // from class: lz8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131753671, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i2) {
                                            byte b62 = b5;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131746213, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i2) {
                                            byte b62 = b6;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.U2) {
                    bxb O0 = getMessagesController().O0(Long.valueOf(l2dVar.personal_channel_id));
                    if (O0 != null && qe2.K(O0, false) != null) {
                        K.b(R.drawable.msg_copy, fj6.M0(2131746212, null), new zw8(this, O0, b2), false);
                    }
                    K.b(R.drawable.msg_edit, fj6.M0(2131746215, null), new zc6(this, (byte) 9), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, fj6.M0(2131745852, null), new Runnable(this) { // from class: lz8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b42) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131753671, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i2) {
                                            byte b62 = b5;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131746213, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() { // from class: oz8
                                        @Override // re
                                        public final void u(ze zeVar22, int i2) {
                                            byte b62 = b6;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    eqd eqdVar = new eqd();
                                                    eqdVar.channel = new a5c();
                                                    l2dVar3.personal_channel_id = 0L;
                                                    l2dVar3.personal_channel_message = 0;
                                                    l2dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(eqdVar, new qz8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    tpd tpdVar = new tpd();
                                                    l2dVar3.birthday = null;
                                                    l2dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tpdVar, new qz8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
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
        ed7.b(getParentActivity(), this.currentAccount, a(), true, null, new zc6(this, (byte) 23), this.D0);
    }

    public final void f4() {
        if (this.c1 == null || this.d1 == null) {
            return;
        }
        l2d l2dVar = this.z2;
        int i = (l2dVar == null && this.y2 == null) ? 0 : l2dVar != null ? l2dVar.ttl_period : this.y2.ttl_period;
        this.w0.b(i);
        this.d1.F(i);
    }

    public final boolean g2() {
        View view;
        if ((this.M0 || (!nm.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !nm.E1()) {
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
                g09 g09Var = this.a;
                View I = g09Var.I(view);
                ci9 W = I != null ? g09Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), i63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, k2d k2dVar, rt1 rt1Var) {
        au5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            f21.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        pv8 pv8Var = new pv8(this, this.currentAccount, k2dVar, null, null, this.D0);
        rt1Var.getLocationOnScreen(new int[2]);
        pv8Var.p2 = rt1Var.m0;
        pv8Var.q2 = rt1Var.n0;
        pv8Var.t2 = rt1Var.getScaleX();
        pv8Var.r2 = rt1Var.getLeft();
        pv8Var.s2 = rt1Var.getTop();
        pv8Var.u2 = rt1Var;
        Drawable rightDrawable = rt1Var.getRightDrawable();
        an anVar = this.J;
        if (rightDrawable == anVar && anVar != null) {
            Drawable drawable = anVar.f[0];
            if (drawable instanceof cn) {
                pv8Var.t2 *= 0.98f;
                TLRPC.Document document = ((cn) drawable).e;
                if (document != null) {
                    cg0 cg0Var = new cg0(getParentActivity());
                    tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                    TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = au5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && dc7.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = au5.b(document);
                        str = "160_160";
                    }
                    au5 au5Var = b;
                    String str2 = str;
                    cg0Var.setLayerNum(7);
                    cg0Var.setRoundRadius(nm.M(4.0f));
                    cg0Var.k(au5Var, str2, au5.c(y, document), "140_140", d, document);
                    if (((cn) this.J.f[0]).c()) {
                        cg0Var.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        pv8Var.w2 = dc7.n1(document);
                    } else {
                        pv8Var.w2 = dc7.n1(document);
                    }
                    pv8Var.v2 = cg0Var;
                    pv8Var.y2 = true;
                }
            }
        }
        showDialog(pv8Var);
    }

    public final void g4() {
        if (this.H5 != null) {
            e09 e09Var = this.R;
            boolean z = ((e09Var == null || !e09Var.isAttachedToWindow()) ? (float) nm.M(72.0f) : ((float) nm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            fo0 fo0Var = this.e6;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            this.H5.setTranslationY(nm.Y1(f, nm.M(60.0f), 0));
            this.H5.setAlpha(f);
            this.H5.setVisibility(f <= 0.0f ? 4 : 0);
            o41 o41Var = o41.x;
            if (o41Var != null) {
                o41Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final an0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        v20 v20Var = new v20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        e09 e09Var = this.R;
        if (e09Var != null) {
            arrayList.addAll(e09Var.getThemeDescriptions());
        }
        arrayList.add(new cne(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        arrayList.add(new cne(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (bne) null, yle.X7));
        arrayList.add(new cne(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.fi));
        arrayList.add(new cne(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.gi));
        arrayList.add(new cne(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.hi));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.r6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.i6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"detailTextView"}, (Drawable[]) null, (bne) null, yle.t6));
        int i = yle.Bi;
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.xi;
        arrayList.add(new cne(this.a, 131072, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.zi;
        arrayList.add(new cne(this.a, 196608, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 131072, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 196608, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, yle.h6));
        boolean z = this.j6;
        rt1 rt1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new cne(rt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bne) null, yle.xj));
            arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bne) null, yle.X5));
            return arrayList;
        }
        arrayList.add(new cne(rt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bne) null, yle.ji));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bne) null, yle.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return yle.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        ule uleVar = this.D0;
        Drawable drawable = uleVar != null ? uleVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    @Override // fra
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
        bxb bxbVar;
        boolean z11;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z12;
        byte b = 0;
        if (getParentActivity() != null) {
            if (!z) {
                if (chatParticipant.user_id == getUserConfig().e()) {
                    return false;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", chatParticipant.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
            k2d b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
            if (b2 != null) {
                long j = chatParticipant.user_id;
                this.E2 = j;
                boolean z13 = j == getUserConfig().e();
                if (qe2.T(this.I2)) {
                    channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    str = channelParticipant.rank;
                    z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                    z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                    z3 = z13;
                    getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                    z9 = qe2.w(4, this.I2);
                    z10 = qe2.w(25, this.I2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                    if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                        z9 = false;
                        z10 = false;
                    }
                    if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && qe2.h(this.I2)) {
                        z10 = true;
                    }
                    z8 = qe2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                    bxbVar = this.I2;
                    z4 = true;
                    z11 = bxbVar.gigagroup ? false : z8;
                    z5 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                } else {
                    z3 = z13;
                    z4 = true;
                    str = chatParticipant.rank;
                    z5 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                    z6 = z5 || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator);
                    z7 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                    bxb bxbVar2 = this.I2;
                    z8 = bxbVar2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (qe2.w(2, bxbVar2) || chatParticipant.inviter_id == getUserConfig().e()));
                    bxb bxbVar3 = this.I2;
                    z9 = bxbVar3.creator;
                    z10 = (qe2.w(25, bxbVar3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && qe2.h(this.I2));
                    bxbVar = this.I2;
                    z11 = bxbVar.creator;
                    channelParticipant = null;
                }
                if (!z3) {
                    z12 = z8;
                } else if (qe2.h(bxbVar) || (z6 && qe2.w(25, this.I2))) {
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
                d09 d09Var = new d09(this, channelParticipant2, b2, chatParticipant, z15, str);
                String str2 = str;
                Drawable c1 = view.getParent() instanceof ch9 ? ((ch9) view.getParent()).c1(view, false) : null;
                h16 K = h16.K(this, view);
                K.Z(c1);
                K.w = false;
                K.l(R.drawable.msg_discussion, fj6.M0(2131745124, null), new fz8(this, b2, b), !z3);
                if (!z3 && (z9 || z10 || z11 || z12)) {
                    K.k();
                }
                K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, fj6.M0(z6 ? 2131751225 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751198, null), new a67(this, b2, str2, z6, z7), z10);
                K.l(R.drawable.msg_admins, fj6.M0(z15 ? 2131751227 : 2131745070, null), new gz8(d09Var, (byte) 0), z9);
                K.l(R.drawable.msg_permissions, fj6.M0(2131752483, null), new rm7(this, channelParticipant2, chatParticipant, b2, d09Var, (byte) 12), z11);
                K.m(R.drawable.msg_remove, new zw8(this, chatParticipant, (byte) 8), fj6.M0(2131748697, null), z12, true);
                K.j0 = ex7.T2;
                K.c0();
                return z4;
            }
        }
        return false;
    }

    public final void h2() {
        bxb bxbVar = this.I2;
        if (bxbVar == null || !bxbVar.megagroup) {
            return;
        }
        dxb dxbVar = this.y2;
        if (!(dxbVar instanceof exb) || dxbVar.participants == null) {
            return;
        }
        for (int i = 0; i < this.y2.participants.participants.size(); i++) {
            TLRPC.ChatParticipant chatParticipant = this.y2.participants.participants.get(i);
            this.F1.k(chatParticipant.user_id, chatParticipant);
        }
    }

    public final void h3(boolean z) {
        boolean c0 = qe2.c0(this.I2);
        bxb bxbVar = this.I2;
        qk.r(this, false, bxbVar, null, false, c0 || z || (bxbVar != null && bxbVar.creator), z, !c0, new ez8(this, (byte) 11));
    }

    public final void h4() {
        an5 an5Var = this.W6;
        if (an5Var != null) {
            an5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-an5Var.getPaddingLeft()));
            float W1 = nm.W1(this.p2, this.q2);
            this.W6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - nm.M(24.0f)) + nm.Y1(W1, nm.M(6.0f), -nm.M(12.0f)));
            this.W6.i(so2.f(W1, this.X6, 1342177280));
            boolean z = this.T1 >= ((float) nm.M(82.0f));
            Boolean bool = this.Y6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.W6.animate();
                this.Y6 = Boolean.valueOf(z);
                nu8.u(animate.alpha(z ? 1.0f : 0.0f), i63.g, 200L);
            }
        }
    }

    public final boolean i2() {
        lr5 lr5Var;
        if (this.M1 == 0 || (lr5Var = this.parentLayout) == null || lr5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof yv1)) {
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
        drawable.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.l7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new jf8(drawable, drawable2, nm.M(1.0f), -nm.M(1.0f)));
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
            u0 = yle.u0(yle.q8, this.D0);
        } else if (this.j6 || this.R5 > 0.5f) {
            u0 = yle.u0(yle.X5, this.D0);
        } else {
            ck7 ck7Var = this.B6;
            u0 = ck7Var != null ? ck7Var.d(yle.I.o()) : yle.u0(yle.m8, this.D0);
        }
        return so2.h(u0) > 0.699999988079071d;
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
        e09 e09Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.u6;
            p2(fArr);
        }
        af5 af5Var = this.r0;
        Rect rect = this.P2;
        if (af5Var != null && af5Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.V4 != -1 && (e09Var = this.R) != null) {
            if (e09Var.B0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    e09 e09Var2 = this.R;
                    return e09Var2.getSelectedTab() == e09Var2.z0.getFirstTabId();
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
        float f = oq1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = nm.V1(this.y6, f, this.W1);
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

    @Override // xq6
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return nm.M(74 + ((this.T4 || this.U4) ? 25 : 0));
        }
        return 0;
    }

    public final void k3(boolean z) {
        float f;
        float f2;
        cg0 currentItemView;
        float f3;
        float f4;
        dxb dxbVar;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0);
        float Q1 = Q1();
        p4();
        g09 g09Var = this.a;
        if (g09Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g09Var.getLayoutParams();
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
                this.d0.o(2, (!qe2.T(this.I2) || this.I2.megagroup || (dxbVar = this.y2) == null || dxbVar.linked_chat_id == 0) ? false : true);
            }
            I4(z);
            float translationY = this.actionBar.getTranslationY() + (mob.g(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? nm.m : 0) - nm.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                s49 s49Var = this.x0;
                if (s49Var != null) {
                    f4 = -nm.M(29.0f);
                    ow7 ow7Var = s49Var.n;
                    if (ow7Var != null && ow7Var.c) {
                        f4 = ow7Var.e.centerY();
                    }
                } else {
                    f4 = -nm.M(29.0f);
                }
                this.e2 = nm.V1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - nm.M(21.0f)), Q1);
            }
            float f5 = this.J1 ? this.V1 : this.T1;
            float f6 = r2;
            if (f5 > f6 || this.t2) {
                f = 2.0f;
                float z2 = zt6.z(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = z2;
                f2 = 18.0f;
                this.f2 = (nm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, z2 * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                r09 r09Var = this.y0;
                if (r09Var != null) {
                    r09Var.invalidate();
                }
                o49 o49Var = this.z0;
                if (o49Var != null) {
                    o49Var.invalidate();
                }
                float min = Math.min(nm.O(2000.0f), Math.max(nm.O(1100.0f), Math.abs(this.m2))) / nm.O(1100.0f);
                k2();
                boolean z3 = this.s2;
                int i = ex7.A4;
                float[] fArr = this.q2;
                if (!z3 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        ex7.e().k(i, Boolean.TRUE);
                        u4(true);
                        nva nvaVar = this.W0;
                        if (nvaVar != null) {
                            nvaVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.T(36);
                                this.W0.T(31);
                            }
                        }
                        nva nvaVar2 = this.X0;
                        if (nvaVar2 != null) {
                            nvaVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        float W1 = nm.W1(this.p2, fArr);
                        fArr[0] = W1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(i63.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z4) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((W1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(yle.u0(yle.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof ncf;
                            p09 p09Var = this.i0;
                            if (z5) {
                                p09Var.e0 = false;
                            } else {
                                p09Var.e0 = true;
                                p09Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new s09(this, (byte) 5));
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
                            nva nvaVar3 = this.W0;
                            if (K2) {
                                nvaVar3.u(21);
                            } else {
                                nvaVar3.T(21);
                            }
                            if (this.u0 != null) {
                                this.W0.T(36);
                                this.W0.T(34);
                                this.W0.T(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        nva nvaVar4 = this.X0;
                        if (nvaVar4 != null) {
                            nvaVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        ex7.e().k(i, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float W12 = nm.W1(this.p2, fArr);
                        fArr[0] = W12;
                        fArr[1] = 1.0f;
                        r09 r09Var2 = this.y0;
                        if (r09Var2 == null || r09Var2.x.isEmpty()) {
                            this.n2.setInterpolator(i63.j);
                            this.n2.setDuration((long) (((1.0f - W12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new qc4((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - W12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new s09(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0), (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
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
                        float M = (this.J1 && this.M1 == 2) ? (-(1.0f - this.W1)) * nm.M(50.0f) : 0.0f;
                        this.f.setTranslationX(nm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - k2()) - nm.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(u2(nm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f7 - k2()) - nm.O(10.0f)) - this.r.getBottom()) + M));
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
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? nm.m : 0)) - (nm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = nm.Y1(this.W1, 42, ex7.T1) / 100.0f;
                this.g2 = 0.0f;
                r09 r09Var3 = this.y0;
                if (r09Var3 != null) {
                    r09Var3.setExpandProgress(1.0f);
                }
                o49 o49Var2 = this.z0;
                if (o49Var2 != null) {
                    o49Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(nm.V1(f8, 0.0f, this.W1));
                this.b0.setTranslationY(nm.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - nm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                p09 p09Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                p09Var2.L = f9;
                p09Var2.M = f10;
                p09Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.M(so2.f(this.W1, this.B6 != null ? -1 : yle.u0(yle.p8, this.D0), -1), false);
                z3a z3aVar = this.O;
                if (z3aVar != null) {
                    z3aVar.b(so2.f(this.W1, yle.u0(yle.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.B6 == null ? so2.f(this.W1, yle.u0(yle.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                c63 c63Var = this.M;
                if (c63Var != null) {
                    c63Var.a(this.W1);
                    this.f.invalidate();
                }
                c63 c63Var2 = this.N;
                if (c63Var2 != null) {
                    c63Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) nm.V1(nm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) nm.V1(nm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f5 <= f6) {
                if (z6) {
                    this.f2 = nm.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    s49 s49Var2 = this.x0;
                    this.f2 = nm.V1(s49Var2 != null ? s49Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                dz8 dz8Var = this.d0;
                if (dz8Var != null) {
                    if (this.J1) {
                        dz8Var.setAlpha(this.W1);
                    } else {
                        dz8Var.setAlpha(f3);
                    }
                }
                r09 r09Var4 = this.y0;
                if (r09Var4 != null) {
                    r09Var4.invalidate();
                }
                o49 o49Var3 = this.z0;
                if (o49Var3 != null) {
                    o49Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (o49Var3.s != l) {
                        o49Var3.s = l;
                        o49Var3.invalidate();
                    }
                }
                float V1 = this.J1 ? nm.V1(y2(0), 1.12f, Q1) : (0.12f * Q1) + 1.0f;
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M2 = (((this.f2 * 100.0f) / 42.0f) * nm.M(42.0f)) - nm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + M2);
                    this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + M2);
                    this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M2);
                    this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + M2);
                    this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M2);
                    this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M2);
                    this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M2);
                    this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.n2;
                    s09 s09Var = this.q6;
                    valueAnimator4.removeListener(s09Var);
                    this.n2.addListener(s09Var);
                }
                float O = ((nm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = sh4.z(1.0f, this.W1, 0.0f, (nm.M(7.0f) * Q1) + nm.M(1.3f) + O);
                this.k2 = (((float) Math.floor(nm.p * 11.0f)) * Q1) + O + nm.M(24.0f);
                float M3 = this.J1 ? (this.y6 - nm.M(109.0f)) + nm.M(48.0f) : -nm.O(46.0f);
                k29 k29Var = this.U6;
                if (k29Var != null) {
                    k29Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V12 = this.J1 ? nm.V1(y2(1), 1.0f, Q1) : 1.0f;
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
                    min2 = nm.V1(z2(M3, 0, this.f), min2, Q1);
                    min3 = nm.V1(z2(M3, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        q09 q09Var = this.r;
                        q09Var.setTranslationY(((1.0f - Q1) * x2()) + q09Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((nm.S1() ? nm.M(490.0f) : nm.q.x) - nm.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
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
        ck7 ck7Var = this.B6;
        if (ck7Var != null) {
            U0 = so2.f(0.25f, ck7Var.m(yle.I.o()), -1);
        } else {
            U0 = nm.U0(this.i6, 1.0f, yle.u0(yle.ii, this.D0), yle.u0(yle.xj, this.D0));
        }
        int f2 = so2.f(f, U0, -1);
        int i = yle.xj;
        int f3 = so2.f(Math.max(this.i6, this.R5), f2, yle.u0(i, this.D0));
        an anVar = this.J;
        if (anVar != null) {
            anVar.k(Integer.valueOf(f3));
        }
        an anVar2 = this.K;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(so2.f(this.i6, so2.f(f, U0, -1711276033), yle.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof ncf ? ((ncf) imageReceiver.s()).a.a() : nm.p(this.i0.getImageReceiver().m());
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
                int M = !nm.S1() ? nm.M(490.0f) : nm.q.x;
                gva gvaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(nm.M(64.0f), (gvaVar == null ? gvaVar.E().getTargetPillWidth() : nm.M(46.0f)) + nm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (nm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                i63 i63Var = i63.i;
                int Y1 = nm.Y1(i63Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(Y1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - nm.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int Y12 = nm.Y1(i63Var.getInterpolation(f), max, i2);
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
        if (!nm.S1()) {
        }
        gva gvaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(nm.M(64.0f), (gvaVar2 == null ? gvaVar2.E().getTargetPillWidth() : nm.M(46.0f)) + nm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        i63 i63Var2 = i63.i;
        int Y13 = nm.Y1(i63Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(Y13);
        if (z) {
        }
        int Y122 = nm.Y1(i63Var2.getInterpolation(f), max2, i2);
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

    public final an m2(long j) {
        if (this.K == null) {
            an anVar = new an(nm.M(17.0f), 2, this.f, false);
            this.K = anVar;
            int M = nm.M(1.0f);
            anVar.M = 0;
            anVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        an anVar2 = this.K;
        if (j != 0) {
            anVar2.j(j, false);
        } else {
            anVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (this.t1 || !qe2.c0(this.I2)) {
            return;
        }
        dz7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new og2((Object) notificationsController, -this.i1, (Object) new xz8(this, (byte) 0), (byte) 6));
    }

    public final void n2(boolean z) {
        sp6 sp6Var;
        if (this.E1 || (sp6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (sp6Var.m() == 0 || !z) ? 0 : ex7.W4;
        final utd utdVar = new utd();
        utdVar.channel = getMessagesController().j1(this.i1);
        utdVar.filter = new wwb((byte) 3);
        utdVar.offset = z ? 0 : this.F1.m();
        utdVar.limit = ex7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(utdVar, new RequestDelegate() { // from class: yz8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.o7;
                nm.i3(new iz8(ProfileActivity.this, tL_error, tLObject, utdVar, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void n3(boolean z) {
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !mk7.O2(b2)) {
                if (!this.n1 || z) {
                    qk.r(this, false, this.I2, b2, this.H2 != null, true, false, true, new zz8(this, b2));
                    return;
                } else {
                    getMessagesController().y5(new zc6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (v41.a(this)) {
                    v41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                qk.g0(this, this.h1, b2, null, this.H2, false, null, new rg1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = fj6.M0(2131753646, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0("AreYouSureBlockContact2", null, 2131754072, jx2.m(0, b2.first_name, b2.last_name)));
            alertDialog$Builder.j(fj6.M0(2131753647, null), new ez8(this, (byte) 10));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, this.D0);
            }
        }
    }

    public final void n4(float f) {
        a29 a29Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((a29Var = this.Q) != null && (valueAnimator = a29Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        m29 m29Var = this.g1;
        if (m29Var != null) {
            m29Var.I.setTranslate(0.0f, this.e2 - m29Var.y);
            m29 m29Var2 = this.g1;
            RadialGradient radialGradient = m29Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(m29Var2.I);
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

    public final an o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            an anVar = new an(nm.M(24.0f), 2, this.f, false);
            this.J = anVar;
            if (this.K0) {
                anVar.a();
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
            k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                l2d l2dVar = this.z2;
                if (l2dVar != null && l2dVar.video_calls_available) {
                    z2 = true;
                }
                ulf.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            oe2 i1 = getMessagesController().i1(this.i1, false, null);
            bxb bxbVar = this.I2;
            if (i1 != null) {
                ulf.l(bxbVar, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            j5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                z26.z0(getParentActivity(), -bxbVar.id, accountInstance, new ue8((Object) bxbVar, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        s49 s49Var = this.x0;
        if (z) {
            s49Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            s49Var.setHideProgress(this.g2);
        }
        r09 r09Var = this.y0;
        if (r09Var != null && this.M1 != 2) {
            float f = this.g2;
            r09Var.setAlpha(f > 0.0f ? nm.V1(1.0f, 0.0f, nm.B1(f, 0.0f, 0.5f)) : 1.0f);
        }
        q4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        e09 e09Var;
        sqa sqaVar;
        if (super.onBackPressed(z)) {
            e09 e09Var2 = this.R;
            if (e09Var2 == null || (sqaVar = e09Var2.z0) == null || !sqaVar.s0) {
                if (e09Var2 == null || !e09Var2.v0()) {
                    if (this.V4 == -1 || (e09Var = this.R) == null || !e09Var.r1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        e09Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.j0()) {
                        this.R.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = fj6.M0(2131745807, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131745808, null);
                        alertDialog$Builder.j(fj6.M0(2131751329, null), new ez8(this, (byte) 6));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, this.D0);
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
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.onConfigurationChanged(configuration);
        }
        I2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - r2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0540, code lost:
    
        if (((bwa) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L190;
     */
    /* JADX WARN: Removed duplicated region for block: B:277:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0889  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        r7 r7Var;
        r29 r29Var;
        r7 r7Var2;
        Object obj;
        r6 r6Var;
        r7 i;
        String str;
        long j;
        float f;
        float f2;
        float f3;
        boolean z2;
        bxb bxbVar;
        an3 an3Var;
        ul3 ul3Var;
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
                lr5 lr5Var = this.parentLayout;
                if (lr5Var != null && lr5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof p02) {
                        this.v5 = (p02) obj2;
                    }
                    if (obj2 instanceof yq6) {
                        obj2 = ((yq6) obj2).Q;
                    }
                    if ((obj2 instanceof an3) && (ul3Var = (an3Var = (an3) obj2).K3) != null) {
                        bm3 bm3Var = ul3Var.a;
                        if (nu8.B(bm3Var)) {
                            this.u5 = an3Var;
                            this.v5 = bm3Var;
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
                p02 p02Var = this.v5;
                boolean z3 = (p02Var instanceof yv1) && ((yv1) p02Var).e != null;
                if (p02Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(p02Var instanceof yv1) || (bxbVar = ((yv1) p02Var).e) == null || bxbVar.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        p02 p02Var2 = this.v5;
                        if ((p02Var2 instanceof yv1) && qe2.p0(((yv1) p02Var2).e)) {
                            this.l0.setTag(null);
                            this.l0.setVisibility(8);
                        } else {
                            TLRPC.EncryptedChat encryptedChat = this.H2;
                            if (encryptedChat != null) {
                                this.p0.b(encryptedChat.ttl);
                                this.l0.setTag(1);
                                this.l0.setVisibility(0);
                            } else {
                                l2d l2dVar = this.z2;
                                if (l2dVar != null) {
                                    this.p0.b(l2dVar.ttl_period);
                                    if (!this.N1 || this.z2.ttl_period == 0) {
                                        this.l0.setTag(null);
                                        this.l0.setVisibility(8);
                                    } else {
                                        this.l0.setTag(1);
                                        this.l0.setVisibility(0);
                                    }
                                } else {
                                    dxb dxbVar = this.y2;
                                    if (dxbVar != null) {
                                        this.p0.b(dxbVar.ttl_period);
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
                    r7Var = null;
                    layoutParams.rightMargin = (int) ((nm.p * (-21.0f)) + nm.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.M1 != 2) {
                        j = 0;
                        int ceil = (int) Math.ceil((nm.p * 21.0f) + (nm.q.x - nm.M(117.0f)));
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
                        layoutParams3.width = (int) ((nm.q.x - nm.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    lc9 lc9Var = this.s;
                    if (lc9Var != null && lc9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.ALPHA, f));
                    }
                    r09 r09Var = this.y0;
                    if (r09Var != null && this.M1 == 2) {
                        r09Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<r09, Float>) View.ALPHA, f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = l2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.L(1090519039, false);
                        k29 k29Var = this.U6;
                        if (k29Var != null) {
                            k29Var.a(603979775);
                        }
                        a29 a29Var = this.Q;
                        a29Var.I = true;
                        a29Var.setVisibility(0);
                    }
                    byte b2 = this.M1;
                    rt1 rt1Var = this.f;
                    if (b2 == 2) {
                        rt1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<rt1, Float>) View.ALPHA, f));
                    } else {
                        rt1Var.setAlpha(f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        r09 r09Var2 = this.y0;
                        if (a > j) {
                            r09Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<r09, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            r09Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    o49 o49Var = this.z0;
                    if (o49Var != null) {
                        o49Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<o49, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<nva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<nva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<nva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    p09 p09Var = this.i0;
                    if (p09Var != null) {
                        p09Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, k19.k0, 0.0f));
                    }
                    bwa F2 = F2();
                    this.k5 = F2;
                    if (F2 != null) {
                        this.f.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<rt1, Float>) View.ALPHA, 1.0f));
                    }
                    p02 p02Var3 = this.v5;
                    if (p02Var3 != null) {
                        v92 s = p02Var3.s();
                        if (s != null) {
                            s92 s92Var = s.e;
                            View A2 = A2();
                            RectF rectF = this.z6;
                            this.y6 = tjf.c(s92Var, A2, rectF) ? rectF.left : 0.0f;
                            if (s.getSubtitleTextView() instanceof bwa) {
                            }
                        }
                        if (!s.W[0] && !M2(s) && !L2(s)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        this.i5 = s.getSubtitleTextView();
                        this.j5 = E2();
                        this.c0.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q09, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.M1;
                        q09 q09Var = this.r;
                        if (b3 == 2) {
                            q09Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q09, Float>) View.ALPHA, 1.0f));
                        } else {
                            q09Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    r7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    lc9 lc9Var2 = this.s;
                    if (lc9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(lc9Var2, (Property<lc9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<lc9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<rt1, Float>) View.ALPHA, 0.0f));
                    }
                    r09 r09Var3 = this.y0;
                    if (r09Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(r09Var3, (Property<r09, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(r09Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    o49 o49Var2 = this.z0;
                    if (o49Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(o49Var2, (Property<o49, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<nva, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<nva, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<nva, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    p09 p09Var2 = this.i0;
                    if (p09Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(p09Var2, k19.k0, 1.0f));
                    }
                    bwa F22 = F2();
                    this.k5 = F22;
                    if (F22 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<rt1, Float>) View.ALPHA, 0.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof yv1) {
                        yv1 yv1Var = (yv1) eVar;
                        zr1 zr1Var = yv1Var.t1;
                        nm.L(zr1Var, new s28((Object) this, (Object) zr1Var, (Object) yv1Var, (byte) 27));
                        View subtitleTextView = zr1Var.getSubtitleTextView();
                        if (((subtitleTextView instanceof bwa) && ((bwa) subtitleTextView).getLeftDrawable() != null) || zr1Var.W[0] || M2(zr1Var) || L2(zr1Var)) {
                            this.i5 = zr1Var.getSubtitleTextView();
                            this.j5 = E2();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q09, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            r29Var = this.V6;
                            if (r29Var != null) {
                                r29Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(i63.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q09, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        r29Var = this.V6;
                        if (r29Var != null) {
                        }
                    } else {
                        p02 p02Var4 = this.v5;
                        if (p02Var4 != null && p02Var4.s() != null) {
                            v92 s2 = this.v5.s();
                            nm.L(s2, new zw8(this, s2, (byte) 13));
                            if (M2(s2) || L2(s2)) {
                                this.i5 = s2.getSubtitleTextView();
                                this.j5 = E2();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q09, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                r29Var = this.V6;
                                if (r29Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        r29Var = this.V6;
                        if (r29Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new kz8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.S0 == null || (obj = this.v5) == null || (r6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().I) == null || (i = r6Var.i(32)) == null || i.getVisibility() != 0) {
                    r7Var2 = r7Var;
                } else {
                    i.setAlpha(0.0f);
                    if (z) {
                        this.S0.setVisibility(0);
                    }
                    this.S0.setTag(i);
                    r7Var2 = i;
                }
                animatorSet.addListener(new d22(this, aVar, r7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? i63.f : new DecelerateInterpolator());
                nm.i3(new lu(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        g09 g09Var = this.a;
        if (g09Var != null) {
            g09Var.n1();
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
        gsa gsaVar;
        z19 z19Var;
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
        this.r5 = kh8.i(this.arguments.getString("vcard_phone"), false);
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
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.I2 = O0;
                if (O0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new zw8(this, countDownLatch, (byte) 14));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().f4(this.I2, true);
                    }
                }
                i64 i64Var = this.b2;
                if (i64Var != null) {
                    i64Var.k();
                }
                if (this.I2.megagroup) {
                    n2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, ex7.V);
                getNotificationCenter().b(this, ex7.i1);
                getNotificationCenter().b(this, ex7.x2);
                getNotificationCenter().b(this, ex7.d1);
                getNotificationCenter().b(this, ex7.v3);
                ex7.e().b(this, ex7.K5);
                this.G2 = new ArrayList();
                z4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().P0(this.i1);
                }
                if (qe2.T(this.I2)) {
                    getMessagesController().h3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().J0(this.i1, false, null, false, false, 0);
                }
                m4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                gsaVar = this.U;
                if (gsaVar != null) {
                    gsaVar.b(this);
                    this.U = null;
                    gsaVar = null;
                }
                if (gsaVar == null) {
                }
                gsaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, ex7.s);
                getNotificationCenter().b(this, ex7.u);
                getNotificationCenter().b(this, ex7.z5);
                getNotificationCenter().b(this, ex7.F1);
                getNotificationCenter().b(this, ex7.e0);
                getNotificationCenter().b(this, ex7.E5);
                getNotificationCenter().b(this, ex7.O5);
                getNotificationCenter().b(this, ex7.o3);
                getNotificationCenter().b(this, ex7.o5);
                getNotificationCenter().b(this, ex7.E3);
                getNotificationCenter().b(this, ex7.I3);
                getNotificationCenter().b(this, ex7.g4);
                if (J2()) {
                }
                getNotificationCenter().b(this, ex7.J3);
                getNotificationCenter().b(this, ex7.A1);
                getNotificationCenter().b(this, ex7.l3);
                getNotificationCenter().b(this, ex7.M3);
                getNotificationCenter().b(this, ex7.c4);
                getNotificationCenter().b(this, ex7.d4);
                ex7.e().b(this, ex7.r4);
                C4();
                z19Var = this.d;
                if (z19Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new rnd(), new qz8(this, (byte) 5));
                }
                setBulletinDelegate(new tz(this, (byte) 19));
                if (this.h1 != 0) {
                    getMessagesController().T0(null);
                }
                K3();
                this.c7 = !this.M0 ? nm.M(72.0f) : 0;
                this.d7 = this.M0 ? nm.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.l1 = j;
        if (j != 0) {
            this.H2 = getMessagesController().c1(Integer.valueOf((int) (this.l1 & 4294967295L)));
        }
        i64 i64Var2 = this.b2;
        if (i64Var2 != null) {
            i64Var2.k();
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            getNotificationCenter().b(this, ex7.N);
            getNotificationCenter().b(this, ex7.u1);
            getNotificationCenter().b(this, ex7.c0);
            getNotificationCenter().b(this, ex7.a0);
            getNotificationCenter().b(this, ex7.i0);
            getNotificationCenter().b(this, ex7.F0);
            getNotificationCenter().b(this, ex7.G0);
            getNotificationCenter().b(this, ex7.m0);
            ex7.e().b(this, ex7.G4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (b2.bot) {
                this.v2 = true;
                zz6 mediaDataController = getMediaDataController();
                long j2 = b2.id;
                mediaDataController.K0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().c2(this.h1);
            getMessagesController().i3(getMessagesController().b2(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (faf.D(b2)) {
                qu5 qu5Var = new qu5(0, true, true);
                this.u0 = qu5Var;
                qu5Var.L = true;
                qu5Var.a = this;
                qu5Var.b = this;
                getMediaDataController().A();
                getMessagesController().o3();
                getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
            }
            this.l5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            gsaVar = this.U;
            if (gsaVar != null && gsaVar.s != this.j1) {
                gsaVar.b(this);
                this.U = null;
                gsaVar = null;
            }
            if (gsaVar == null) {
                gsaVar = new gsa(this);
                this.U = gsaVar;
            }
            gsaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ex7.s);
            getNotificationCenter().b(this, ex7.u);
            getNotificationCenter().b(this, ex7.z5);
            getNotificationCenter().b(this, ex7.F1);
            getNotificationCenter().b(this, ex7.e0);
            getNotificationCenter().b(this, ex7.E5);
            getNotificationCenter().b(this, ex7.O5);
            getNotificationCenter().b(this, ex7.o3);
            getNotificationCenter().b(this, ex7.o5);
            getNotificationCenter().b(this, ex7.E3);
            getNotificationCenter().b(this, ex7.I3);
            getNotificationCenter().b(this, ex7.g4);
            if (J2()) {
                nc E0 = getMessagesController().E0();
                E0.g();
                E0.h();
            }
            getNotificationCenter().b(this, ex7.J3);
            getNotificationCenter().b(this, ex7.A1);
            getNotificationCenter().b(this, ex7.l3);
            getNotificationCenter().b(this, ex7.M3);
            getNotificationCenter().b(this, ex7.c4);
            getNotificationCenter().b(this, ex7.d4);
            ex7.e().b(this, ex7.r4);
            C4();
            z19Var = this.d;
            if (z19Var != null) {
                z19Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().s0(this.h1, 0, null);
            }
            if (this.h1 != 0 && faf.D(getMessagesController().b2(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new rnd(), new qz8(this, (byte) 5));
            }
            setBulletinDelegate(new tz(this, (byte) 19));
            if (this.h1 != 0 && faf.D(getMessagesController().b2(Long.valueOf(this.h1))) && !this.v1) {
                getMessagesController().T0(null);
            }
            K3();
            this.c7 = !this.M0 ? nm.M(72.0f) : 0;
            this.d7 = this.M0 ? nm.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.S0();
        }
        gsa gsaVar = this.U;
        if (gsaVar != null) {
            gsaVar.b(this);
        }
        gsa gsaVar2 = this.U;
        if (gsaVar2 != null) {
            gsaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.s);
        getNotificationCenter().n(this, ex7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.z5);
        getNotificationCenter().n(this, ex7.F1);
        getNotificationCenter().n(this, ex7.e0);
        getNotificationCenter().n(this, ex7.E5);
        getNotificationCenter().n(this, ex7.O5);
        getNotificationCenter().n(this, ex7.o3);
        getNotificationCenter().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.E3);
        getNotificationCenter().n(this, ex7.I3);
        getNotificationCenter().n(this, ex7.g4);
        getNotificationCenter().n(this, ex7.J3);
        getNotificationCenter().n(this, ex7.A1);
        getNotificationCenter().n(this, ex7.l3);
        getNotificationCenter().n(this, ex7.M3);
        getNotificationCenter().n(this, ex7.c4);
        getNotificationCenter().n(this, ex7.d4);
        ex7.e().n(this, ex7.r4);
        af5 af5Var = this.r0;
        if (af5Var != null) {
            af5Var.K();
        }
        a39 a39Var = this.q0;
        if (a39Var != null) {
            a39Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, ex7.u1);
            getNotificationCenter().n(this, ex7.N);
            getNotificationCenter().n(this, ex7.c0);
            getNotificationCenter().n(this, ex7.a0);
            getNotificationCenter().n(this, ex7.i0);
            getNotificationCenter().n(this, ex7.F0);
            getNotificationCenter().n(this, ex7.G0);
            getNotificationCenter().n(this, ex7.m0);
            ex7.e().n(this, ex7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            ex7.e().n(this, ex7.K5);
            getNotificationCenter().n(this, ex7.v3);
            getNotificationCenter().n(this, ex7.V);
            getNotificationCenter().n(this, ex7.i1);
            getNotificationCenter().n(this, ex7.x2);
            getNotificationCenter().n(this, ex7.d1);
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setImageDrawable(null);
        }
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.c();
        }
        kf5 kf5Var = this.h5;
        if (kf5Var != null) {
            kf5Var.c();
        }
        o29 o29Var = this.C2;
        if (o29Var != null && this.B2) {
            o29Var.b(true);
            this.C2 = null;
        }
        c81 c81Var = this.M5;
        if (c81Var != null) {
            this.M5 = null;
            nm.h3(c81Var);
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
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.i();
        }
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.g();
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.w();
            zqa zqaVar = e09Var.M;
            if (zqaVar != null) {
                zqaVar.e = false;
                if (zqaVar.c != null) {
                    zqaVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.j(i, strArr, iArr);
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
                ulf.h(getParentActivity(), null, i);
                return;
            } else {
                ulf.l(this.I2, null, getMessagesController().i1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            ulf.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        l2d l2dVar = this.z2;
        ulf.m(b2, z3, l2dVar != null && l2dVar.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        k2d b2;
        vv8 vv8Var;
        super.onResume();
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.U0 = true;
            isa isaVar = e09Var.n;
            if (isaVar != null) {
                isaVar.f();
            }
            bsa bsaVar = e09Var.s;
            if (bsaVar != null) {
                bsaVar.f();
            }
            csa csaVar = e09Var.r;
            if (csaVar != null) {
                csaVar.X(false);
            }
            for (int i = 0; i < e09Var.b0.length; i++) {
                e09Var.O(i);
            }
            zqa zqaVar = e09Var.M;
            if (zqaVar != null) {
                zqaVar.e = true;
                if (zqaVar.c != null) {
                    zqaVar.a.onResume();
                }
            }
        }
        I2();
        z19 z19Var = this.d;
        if (z19Var != null) {
            this.f5 = true;
            z19Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (vv8Var = this.X) != null && vv8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.k();
            setParentActivityTitle(fj6.M0(2131745018, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 9));
        }
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            setParentActivityTitle(rt1Var.getText());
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
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.a();
        }
        v4();
        k3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(yle.u0(yle.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        gva gvaVar;
        if (z && (gvaVar = this.simpleActionBar) != null) {
            gvaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        h5b h5bVar = this.W;
                        if (h5bVar != null) {
                            h5bVar.setParentExpanded(0.0f);
                        }
                        dz8 dz8Var = this.d0;
                        if (dz8Var != null) {
                            dz8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        e59 e59Var = this.f0;
                        if (e59Var != null) {
                            e59Var.setParentExpanded(0.0f);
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
            vv8 vv8Var = this.X;
            if (vv8Var != null && vv8Var.getVisibility() == 0) {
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
        vv8 vv8Var = this.X;
        if (vv8Var == null || vv8Var.getVisibility() != 0) {
            return;
        }
        vv8 vv8Var2 = this.X;
        if (z) {
            vv8Var2.setAlpha(1.0f - f);
        } else {
            vv8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        dz8 dz8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (dz8Var = this.d0) != null) {
            ArrayList arrayList = dz8Var.a;
            if (dz8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    az8 az8Var = (az8) arrayList.get(i);
                    ic9 ic9Var = az8Var.k;
                    if (ic9Var != null) {
                        if (az8Var.a == 15) {
                            ic9Var.I(14);
                        } else {
                            ic9Var.I(0);
                        }
                        az8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.S0) != null && imageView.getTag() != null && (this.S0.getTag() instanceof r7)) {
            ((r7) this.S0.getTag()).setAlpha(1.0f);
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
                    dz8 dz8Var2 = this.d0;
                    if (dz8Var2 != null) {
                        this.r6[3] = dz8Var2.getAlpha();
                    }
                    o49 o49Var = this.z0;
                    if (o49Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = o49Var.r;
                        fArr2[5] = o49Var.s;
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
                    an5 an5Var = this.W6;
                    if (an5Var != null) {
                        an5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{ex7.r, ex7.s, ex7.Y, ex7.Z, ex7.G0, ex7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{ex7.r, ex7.s, ex7.Y, ex7.Z, ex7.A4}, this.b5, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.m5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    @Override // pu5
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1((org.telegram.ui.ActionBar.e) this, g6cVar, g6cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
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
        l2d l2dVar = this.z2;
        if (l2dVar == null || !faf.c(l2dVar)) {
            if (this.I2 != null) {
                cn5.h.a();
            }
            showDialog(new x45(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                h50.w(fj6.a0(null, null, 2131743157, gj3.s(a())), v41.b0(T), R.raw.error, 36);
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
            p8a p8aVar = this.c0;
            if (p8aVar == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            p8aVar.invalidate();
        }
    }

    public final int q2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : nm.m);
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new kz6((Object) this, z, (Object) zArr, (byte) 16), new rh((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        ex7.e().k(ex7.R4, new Object[0]);
    }

    public final void q4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            f = k2 > 0 ? mvh.a(1.0f - (this.T1 / k2), 0.0f, 1.0f) : mvh.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.R5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.R5 = f;
            rt1 rt1Var = this.f;
            if (rt1Var != null) {
                rt1Var.setTextColor(this.U5);
            }
            q09 q09Var = this.r;
            if (q09Var != null) {
                q09Var.setTextColor(this.V5);
            }
            j4();
            if (z) {
                ex7.e().k(ex7.A4, Boolean.TRUE);
            }
            m29 m29Var = this.g1;
            if (m29Var != null) {
                m29Var.invalidate();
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
    
        if (r18 <= nm.M(76.0f)) goto L23;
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
                v41.A(this, z2, null).j();
                m4();
                this.d0.setNotifications(t2);
                return;
            }
        } else if (fj6.a0) {
        }
        if (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f)) {
            ie2 ie2Var = new ie2(getParentActivity(), this.currentAccount, null, true, new ui2((Object) this, j3, (byte) 6), this.D0);
            ie2Var.e(j3, this.j1, this.w5);
            if (nm.S1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.d0.getHeight() - nm.M(12.0f);
            }
            ie2Var.d(this, view, f3, f4, z);
            return;
        }
        qy7 qy7Var = (qy7) view;
        boolean z3 = qy7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = dz7.p(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = mk7.w1(i).c4.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, j);
                g0c g0cVar = (g0c) getMessagesController().W.f(j3);
                if (g0cVar != null) {
                    alc alcVar = new alc();
                    g0cVar.notify_settings = alcVar;
                    if (x) {
                        alcVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
        } else {
            SharedPreferences.Editor edit2 = mk7.w1(i).c4.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, 0L);
                g0c g0cVar2 = (g0c) getMessagesController().W.f(j3);
                if (g0cVar2 != null) {
                    g0cVar2.notify_settings = new alc();
                }
            }
            edit2.apply();
        }
        m4();
        getNotificationsController().c0(j3, this.j1, true);
        qy7Var.setChecked(z4);
        y4(true);
    }

    public final void r4() {
        e09 e09Var = this.R;
        if (e09Var == null || this.n6 == 0) {
            return;
        }
        int i = 0;
        if (e09Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.P5 ? nm.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.n6 + i;
        R3(i2, this.S5);
        R3(i2, this.l6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        return k2() == 0 ? nm.M(168.0f) : nm.M(152.0f);
    }

    public final void s3() {
        String str;
        l2d l2dVar;
        try {
            if (this.h1 != 0) {
                k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 == null) {
                    return;
                }
                if (this.J2 == null || (l2dVar = this.z2) == null || TextUtils.isEmpty(l2dVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", faf.p(b2));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, faf.p(b2));
                }
            } else if (this.i1 != 0) {
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 == null) {
                    return;
                }
                dxb dxbVar = this.y2;
                if (dxbVar == null || TextUtils.isEmpty(dxbVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", qe2.K(O0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, qe2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, fj6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void s4() {
        if (this.S5 == null || this.l6 == null) {
            return;
        }
        e09 e09Var = this.R;
        boolean z = e09Var != null && e09Var.getParent() == this.a && this.R.isAttachedToWindow();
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
        qu5 qu5Var = this.u0;
        if (qu5Var == null || (str = qu5Var.f) == null) {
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
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(nm.V1(z2(nm.M(2.0f), 2, this.actionBar.getBackButton()), nm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                dz8Var.setParentExpanded(f);
            }
            N3(f);
            e59 e59Var = this.f0;
            if (e59Var != null) {
                e59Var.setParentExpanded(f);
            }
            h5b h5bVar = this.W;
            if (h5bVar != null) {
                h5bVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(nm.M(48.0f) - (nm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            ule uleVar = this.D0;
            int[][] iArr = sd0.L;
            u0 = yle.u0(yle.U6, uleVar);
        }
        int i = this.l5;
        if (i == 0) {
            i = yle.u0(yle.m8, this.D0);
        }
        this.g1.setBackgroundColor(so2.f(f, so2.p(i, 0), u0));
        yqe yqeVar = this.p0;
        int f2 = so2.f(f, i, u0);
        yqeVar.k = true;
        yqeVar.b.setColor(f2);
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            ule uleVar2 = this.D0;
            int[][] iArr2 = sd0.L;
            u02 = yle.u0(yle.a8, uleVar2);
        }
        this.actionBar.M(so2.f(this.W1, yle.u0(yle.p8, this.D0), u02), false);
        int u04 = this.B6 == null ? yle.u0(yle.ei, this.D0) : -1;
        int u05 = yle.u0(yle.u8, this.D0);
        rt1 rt1Var = this.f;
        if (rt1Var != null && this.M1 != 2) {
            rt1Var.setTextColor(so2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = yle.u0(yle.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            ule uleVar3 = this.D0;
            int[][] iArr3 = sd0.L;
            u03 = yle.u0(yle.b8, uleVar3);
        }
        int u06 = yle.u0(zArr[0] ? yle.ja : yle.v8, this.D0);
        q09 q09Var = this.r;
        if (q09Var != null && this.M1 != 2) {
            q09Var.setTextColor(so2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        ule uleVar4 = this.D0;
        int[][] iArr4 = sd0.L;
        int u07 = yle.u0(yle.j8[sd0.d(j)], uleVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = sd0.c(j2);
        if (u07 != c) {
            this.t0.g(so2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.m5;
        if (i2 != 0) {
            setNavigationBarColor(so2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        t19 t19Var = this.x6;
        if (t19Var != null) {
            t19Var.invalidate();
        }
        if (a() > 0) {
            p09 p09Var = this.i0;
            if (p09Var != null) {
                p09Var.setProgressToStoriesInsets(this.W1);
            }
            r09 r09Var = this.y0;
            if (r09Var != null) {
                r09Var.setProgressToStoriesInsets(this.W1);
            }
            o49 o49Var = this.z0;
            if (o49Var != null) {
                o49Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(lr5 lr5Var) {
        super.setParentLayout(lr5Var);
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.g();
            this.b2 = null;
        }
        if (lr5Var == null || lr5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new i64(lr5Var.getParentActivity().getWindow(), new ez8(this, (byte) 0));
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        long j = ((bn7) arrayList.get(0)).a;
        Bundle m = eu2.m("scrollToTopOnResume", true);
        if (gj3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (gj3.D(j)) {
            m.putLong("user_id", j);
        } else if (gj3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, an3Var, null, null)) {
            return false;
        }
        ex7 notificationCenter = getNotificationCenter();
        int i3 = ex7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new yv1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(mha.b(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            oha.Z(j5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new ba9(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (faf.c(this.z2)) {
            h50.w(fj6.a0(null, null, 2131743157, gj3.s(this.h1)), v41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new x45(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void t4() {
        if (this.simpleActionBar == null || this.X5 == null) {
            return;
        }
        u29 u29Var = this.a6;
        if (u29Var != null) {
            float t2 = t2();
            if (u29Var.m != t2) {
                u29Var.m = t2;
                u29Var.b();
            }
        }
        int f = so2.f(t2(), this.T5, yle.u0(yle.A6, this.D0));
        if (this.W5 != f) {
            this.W5 = f;
            this.simpleActionBar.e0(f, false);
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
        h5b h5bVar = this.W;
        return Math.max(0.0f, (B2() + this.D5) * l) + sh4.z(1.0f, l, f2 * (h5bVar != null ? h5bVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void u3() {
        ic9 ic9Var;
        if (this.h1 == 0) {
            z3();
            return;
        }
        if (this.u0 == null) {
            y3();
            return;
        }
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        if (b2 != null) {
            qu5 qu5Var = this.u0;
            TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
            qu5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new zc6(this, (byte) 26), new jk8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                az8 i = dz8.i(14, dz8Var.a);
                if (i != null && (ic9Var = i.k) != null) {
                    ic9Var.start();
                }
            } else {
                this.s.d();
            }
            pie pieVar = this.Q2;
            if (pieVar != null) {
                pieVar.getImageView().d();
            }
        }
    }

    public final void u4(boolean z) {
        e09 e09Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.j6 && ((e09Var = this.R) == null || !e09Var.v0());
            boolean z4 = this.t2;
            S3(this.T0, z3 && !z4 && this.P0, z);
            S3(this.U0, z3 && !z4 && this.Q0, z);
            S3(this.V0, z3 && this.R0, z);
            e09 e09Var2 = this.R;
            boolean z5 = (e09Var2 == null || e09Var2.h == null || !e09Var2.i0(e09Var2.getClosestTab()) || this.R.v0()) ? false : true;
            S3(this.W0, z3, z && !z5);
            e09 e09Var3 = this.R;
            if (e09Var3 != null) {
                boolean z6 = this.j6;
                if (z && !z5) {
                    z2 = true;
                }
                if (e09Var3.f2 != z6) {
                    e09Var3.f2 = z6;
                    e09Var3.B(z, z2);
                }
            }
        }
    }

    public final float v2(float f) {
        this.T6 = f;
        byte b = this.M1;
        return sh4.z(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * nm.M(3.0f) : 0.0f, f);
    }

    public final void v3() {
        Bundle m = eu2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        lj5 lj5Var = new lj5(m);
        dxb dxbVar = this.y2;
        lj5Var.M = dxbVar;
        if (dxbVar != null && dxbVar.participants != null) {
            sp6 sp6Var = new sp6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                sp6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            lj5Var.N = sp6Var;
        }
        lj5Var.y = new ez8(this, (byte) 9);
        presentFragment(lj5Var);
    }

    public final void v4() {
        k2d b2;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = faf.p(b2) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(fj6.M0(z ? 2131746151 : 2131746150, null));
        this.Z0.setVisibility(faf.p(b2) == null ? 8 : 0);
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    public final c63 w2() {
        c63 c63Var = this.N;
        if (c63Var != null) {
            return c63Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(yle.u0(yle.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        c63 c63Var2 = new c63(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = c63Var2;
        return c63Var2;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new kc(getParentActivity(), this.currentAccount, new hz8(this, (byte) 0), this.D0).show();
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
            g09 g09Var = this.a;
            if (g09Var.K) {
                g09Var.post(new f18((Object) this, z, (byte) 4));
                return;
            }
            return;
        }
        l19 l19Var = new l19(this);
        l19Var.a = this.R2;
        l19Var.e(l19Var.b);
        ArrayList arrayList = l19Var.d;
        arrayList.clear();
        ArrayList arrayList2 = l19Var.e;
        arrayList2.clear();
        arrayList.addAll(this.c5);
        arrayList2.addAll(this.d5);
        l19Var.f = this.F4;
        l19Var.g = this.G4;
        if (z) {
            z4(false);
        }
        G3();
        C4();
        l19Var.e(l19Var.c);
        try {
            p88.a(l19Var, true).c(this.d);
        } catch (Exception e) {
            ug4.g(e, true);
            this.d.f();
        }
        int i = this.F6;
        if (i >= 0) {
            this.c.g1(i, this.G6 - this.a.getPaddingTop());
        }
        nm.a4(this.a);
    }

    @Override // fra
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        v92 s;
        bwa titleTextView;
        p02 p02Var = this.v5;
        if (p02Var == null || p02Var.s() == null || this.f == null || this.r == null || (titleTextView = (s = this.v5.s()).getTitleTextView()) == null || !(s.getSubtitleTextView() instanceof bwa)) {
            return 0.0f;
        }
        bwa bwaVar = (bwa) s.getSubtitleTextView();
        View A2 = A2();
        RectF rectF = this.z6;
        if (!tjf.c(titleTextView, A2, rectF)) {
            return 0.0f;
        }
        float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
        if (tjf.c(bwaVar, A2, rectF)) {
            return ((rectF.top + bwaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        bxb O0;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize z2;
        dxb dxbVar;
        TLRPC.FileLocation fileLocation2;
        TLRPC.VideoSize z3;
        l2d l2dVar;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            af5 af5Var = this.r0;
            int realPosition = af5Var != null ? af5Var.getRealPosition() : 0;
            af5 af5Var2 = this.r0;
            au5 au5Var = null;
            au5 G = af5Var2 != null ? af5Var2.G(realPosition) : null;
            af5 af5Var3 = this.r0;
            TLRPC.Photo F = af5Var3 != null ? af5Var3.F(realPosition) : null;
            long j = this.h1;
            a19 a19Var = this.z5;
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
                if (F == null && (dxbVar = this.y2) != null) {
                    TLRPC.Photo photo2 = dxbVar.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (z2 = pg4.z(1000, F.video_sizes)) != null) {
                    au5Var = au5.j(z2, F);
                }
                PhotoViewer.s0().n1(null, fileLocation3, G, au5Var, null, null, null, 0, a19Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            if (F == null && (l2dVar = this.z2) != null) {
                if (userProfilePhoto2.personal) {
                    photo = l2dVar.personal_photo;
                }
                photo = l2dVar.profile_photo;
                boolean z4 = photo instanceof TLRPC.TL_photo;
                if (!z4 || photo.id != userProfilePhoto2.photo_id) {
                    TLRPC.Photo photo3 = l2dVar.fallback_photo;
                    if ((photo3 instanceof TLRPC.TL_photo) && photo3.id == userProfilePhoto2.photo_id) {
                        F = photo3;
                    }
                }
                F = photo;
            }
            if (F != null && !F.video_sizes.isEmpty() && (z3 = pg4.z(1000, F.video_sizes)) != null) {
                au5Var = au5.j(z3, F);
            }
            PhotoViewer.s0().n1(null, fileLocation4, G, au5Var, null, null, null, 0, a19Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void x4() {
        if (this.f0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? nm.m : 0);
        boolean z = this.J1;
        if (z && this.M1 == 2 && this.b0 != null) {
            this.f0.setAlpha(this.W1);
            this.f0.f(nm.M(74.0f) + this.a.getMeasuredWidth(), k2() - nm.M(74.0f));
            return;
        }
        if (z) {
            this.f0.setAlpha(this.W1);
        }
        float f = currentActionBarHeight;
        float M = this.T1 + f + nm.M(74.0f);
        float min = Math.min(k2(), M - f);
        this.f0.f(M - min, min - nm.M(74.0f));
    }

    @Override // xq6
    public final void y() {
        this.a.E0(0);
    }

    public final float y2(int i) {
        View subtitleTextView;
        bwa bwaVar;
        p02 p02Var = this.v5;
        if (p02Var == null || (p02Var instanceof yv1) || p02Var.s() == null) {
            return 1.0f;
        }
        v92 s = this.v5.s();
        if (i == 0) {
            subtitleTextView = s.getTitleTextView();
            bwaVar = this.f;
        } else {
            subtitleTextView = s.getSubtitleTextView();
            bwaVar = this.r;
        }
        float textSize = bwaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof bwa) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((bwa) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void y3() {
        k2d b2;
        if (this.h1 == 0 || i2() || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null || (b2 instanceof t3d)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!nm.S1() && z) {
                ex7 notificationCenter = getNotificationCenter();
                int i = ex7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            yv1 yv1Var = new yv1(bundle);
            zz6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.C0;
            mediaDataController.q1();
            yv1Var.ka = document;
            yv1Var.la = false;
            presentFragment(yv1Var, z);
            if (!nm.S1() || this.M0) {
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
        z19 z19Var;
        if (z && (i = this.R3) >= 0 && (z19Var = this.d) != null) {
            z19Var.g(i);
        }
        dz8 dz8Var = this.d0;
        if (dz8Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = dz7.p(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int h = zt6.h("notify2_", p, sharedPreferences, 0);
        int h2 = zt6.h("notifyuntil_", p, sharedPreferences, 0);
        if (h != 3 || h2 == Integer.MAX_VALUE) {
            if (h == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        dz8Var.setNotifications(z2);
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        p02 p02Var = this.v5;
        if (p02Var != null && ((!(p02Var instanceof yv1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            v92 s = this.v5.s();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.v5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (s != null) {
                    view2 = s.getTitleTextView();
                }
            } else if (i == 1) {
                if (s != null) {
                    view2 = s.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                View A2 = A2();
                RectF rectF = this.z6;
                if (tjf.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (tjf.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        dxb dxbVar = this.y2;
        if (dxbVar == null || dxbVar.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.y2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yv1(bundle));
        }
    }

    public final void z4(boolean z) {
        byte b;
        int i;
        h3d h3dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        dxb dxbVar = this.y2;
        if (!(dxbVar instanceof yxb) && (!((z2 = dxbVar instanceof exb)) || dxbVar.participants_count > 200 || dxbVar.participants == null)) {
            if (!z2 || dxbVar.participants_count <= 200) {
                return;
            }
            this.F2 = dxbVar.online_count;
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            b = 1;
            if (i2 < this.y2.participants.participants.size()) {
                k2d b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (b2 != null && (h3dVar = b2.status) != null && ((h3dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
                if (b2 != null) {
                    if (b2.bot) {
                        i = -110;
                    } else if (b2.self) {
                        i = 50000 + currentTime;
                    } else {
                        h3d h3dVar2 = b2.status;
                        if (h3dVar2 != null) {
                            i = h3dVar2.expires;
                        }
                    }
                    i2 = zt6.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = zt6.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new bp1(arrayList, b))));
        if (z && this.d != null && this.F4 > 0) {
            nm.a4(this.a);
        }
        if (this.R == null || this.V4 == -1) {
            return;
        }
        if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
            this.R.o1(this.G2, this.y2);
        }
    }

    @Override // xq6
    public final void L() {
    }

    @Override // pu5
    public final void c0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

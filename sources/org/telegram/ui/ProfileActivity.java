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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements hq7, ak3, rma, bq5, nla, nl6 {
    public static final RectF Z6 = new RectF();
    public static final int a7 = hl.M(16.0f);
    public trb A0;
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
    public mp5 C0;
    public ik6 C1;
    public int C2;
    public int C3;
    public int C4;
    public d51[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public k61 D5;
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
    public d51 F5;
    public vv8 F6;
    public ul G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public cw8 G6;
    public ul H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public ni5 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public int I6;
    public p43 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public Boolean J6;
    public p43 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public TLRPC.TL_emojiStatusCollectible K6;
    public px9 L;
    public boolean L0;
    public boolean L1;
    public mp5 L2;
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
    public ol0 M5;
    public boolean M6;
    public mv8 N;
    public boolean N0;
    public boolean N1;
    public pob N2;
    public int N3;
    public int N4;
    public final es8 N5;
    public int N6;
    public vu8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public fw8 O5;
    public int O6;
    public u6b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public kpa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public final f15 Q6;
    public qma R;
    public kpa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final ll0 R6;
    public boolean S;
    public kpa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final fm0 S5;
    public dg0 S6;
    public eza T;
    public kpa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public gu8 T5;
    public final Paint T6;
    public eu8 U;
    public kpa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public Drawable U6;
    public p59 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public p59 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public ni5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public gn2 X6;
    public i46 Y;
    public ImageView Y0;
    public o34 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final cu8 Y5;
    public final int[] Y6;
    public st Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public bu8 Z4;
    public View Z5;
    public nt8 a;
    public ps8 a0;
    public a70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public ra9 b;
    public ze7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public pt8 c;
    public iy8 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public lv8 d;
    public yv8 d0;
    public xv8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public uv8 e;
    public zm e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final au8 e6;
    public ps1 f;
    public wt8 f0;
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
    public xd5 h0;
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
    public fv8 j6;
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
    public gk3 l5;
    public final RectF l6;
    public owb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public nz1 m5;
    public float m6;
    public String n;
    public lw8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public ue7 n6;
    public xt8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public dv8 o5;
    public final SparseIntArray o6;
    public nv8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final cu8 p5;
    public int p6;
    public rb0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final ku8 q5;
    public AnimatorSet q6;
    public yt8 r;
    public cq5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public s59 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public tu8 s5;
    public int s6;
    public owb t0;
    public boolean t1;
    public tq0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public zx8 u0;
    public int u1;
    public uo0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public zt8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public s59 v6;
    public AnimatorSet w;
    public vx8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public final int[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public iw8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final vt8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public CharSequence y6;
    public final Paint z0;
    public boolean z1;
    public zv8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, qma qmaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new vt8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new ik6();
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
        this.p5 = new cu8(this, (byte) 0);
        this.q5 = new ku8(this);
        this.N5 = new es8(this, (byte) 1);
        this.R5 = 1.0f;
        this.S5 = new fm0(0, new qs8(this, (byte) 6), v43.h, 380L, true);
        this.Y5 = new cu8(this, (byte) 1);
        this.e6 = new au8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.w6 = new int[3];
        this.x6 = -1.0f;
        f15 f15Var = new f15();
        this.Q6 = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.R6 = ll0Var;
        this.T6 = new Paint();
        this.Y6 = new int[7];
        this.R = qmaVar;
        ll0Var.g = new gc9(0, false);
    }

    public static void E1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = Z6;
        if (xmc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            uk0.b(new mr0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void L2(String str, StringBuilder sb) {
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

    public static SpannableStringBuilder O1(String str, int i, trb trbVar) {
        int v0 = xrb.v0(i, trbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ou8 ou8Var = new ou8(9);
        ou8Var.w = str;
        if (ou8Var.c != null) {
            ou8Var.c = null;
            ou8Var.a();
        }
        ou8Var.f = v0;
        ou8Var.n = false;
        spannableStringBuilder.setSpan(ou8Var, 0, spannableStringBuilder.length(), 0);
        og4[] og4VarArr = (og4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), og4.class);
        if (og4VarArr != null) {
            for (og4 og4Var : og4VarArr) {
                og4Var.getClass();
                og4Var.f = xrb.v0(i, trbVar);
                og4Var.r = i;
                og4Var.s = trbVar;
                og4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static ProfileActivity P2(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void l3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        id idVar = new id(3, null, activity);
        idVar.j0 = false;
        idVar.show();
        Utilities.e.c(new bu6((Object) idVar, z, (Object) activity, (byte) 16));
    }

    public static void o3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(a7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static void t3(int i, View view) {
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

    public static void u3(kpa kpaVar, boolean z, boolean z2) {
        if (tn8.A(kpaVar)) {
            kpaVar.Y(z, z2);
        } else if (kpaVar != null) {
            kpaVar.setVisibility(z ? 0 : 8);
        }
    }

    public final void A1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        float f2 = this.W5;
        cu8 cu8Var = this.Y5;
        cu8Var.getClass();
        cu8Var.b(aVar, f2);
        if (this.W5 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        ps1 ps1Var = this.f;
        int i = -1;
        if (this.n6 != null) {
            f = -1;
        } else {
            f = fn2.f(this.l2, xrb.v0(xrb.mi, this.A0), -1);
        }
        ps1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.n6 == null) {
            i = fn2.f(this.l2, xrb.v0(xrb.v8, this.A0), -1);
        }
        aVar2.H(i, false);
    }

    public final void A2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                } else {
                    getMessagesController().i4(X1, false, false);
                }
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = zc4.x(arrayList, lq7.f2, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : zc4.y(1000, tL_photos_photo.photo.video_sizes);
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
                zc4.H(this.currentAccount);
                File K = zc4.K(x, null, true, true);
                zc4.H(this.currentAccount);
                zc4.K(this.J2, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = jl9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                lp5.z().O(k, jl9.k(sb2, x.location.local_id, "@50_50"), mp5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                zc4.H(this.currentAccount);
                new File(str).renameTo(zc4.K(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                zc4.H(this.currentAccount);
                File K2 = zc4.K(x2, null, true, true);
                zc4.H(this.currentAccount);
                zc4.K(this.K2, null, true, true).renameTo(K2);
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
        this.p2 = (hl.P1() || this.o2 || !this.f0.getImageReceiver().E() || hl.B1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        xt8 xt8Var = this.o0;
        xt8Var.I0 = true;
        xt8Var.L0 = this.L2;
        xt8Var.r1 = null;
        xt8Var.s1 = null;
        xt8Var.setCreateThumbFromParent(false);
        d4(true);
        B3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ef7.s5));
        getNotificationCenter().k(lq7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void A3() {
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        fw8 fw8Var = new fw8(this.glassEngine, baseSimpleGlass);
        this.O5 = fw8Var;
        xv8 xv8Var = this.d1;
        if (xv8Var != null) {
            int i = xv8Var.I;
            boolean z = xv8Var.c;
            if (fw8Var.i != i || fw8Var.j != z) {
                fw8Var.i = i;
                fw8Var.j = z;
                fw8Var.a();
            }
        }
        this.O5.b(this.P5);
        ps8 ps8Var = this.a0;
        if (ps8Var != null) {
            ps8Var.setGlassFactory(this.O5.c);
        }
        iy8 iy8Var = this.c0;
        if (iy8Var != null) {
            iy8Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.i(this.s5, this.simpleActionBar, this.A0);
        cpa cpaVar = this.simpleActionBar;
        fw8 fw8Var2 = this.O5;
        ll0 ll0Var = fw8Var2.e;
        h15 h15Var = fw8Var2.f;
        cpaVar.v0 = ll0Var;
        cpaVar.w0 = h15Var;
        cpaVar.setBackground(null);
        this.M5 = cyd.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        V3();
        baseSimpleGlass.o = this.S6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new gs1(this, (byte) 4));
        this.O.e(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.a(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.a(view3));
        tu8 tu8Var = this.s5;
        tu8Var.addView(this.H5, tu8Var.indexOfChild(this.Z), rwe.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new f86(this, (byte) 21));
        y1();
        S3();
    }

    public final void B1() {
        if (this.f6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - hl.M(21.0f));
                this.c2 = hl.S1(0.42f, this.f6[0], l);
                this.a2 = hl.S1(this.k6, this.f6[1], l);
                this.b2 = hl.S1(translationY, this.f6[2], l);
                this.d2 = hl.S1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                eza ezaVar = this.T;
                if (ezaVar != null) {
                    ezaVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                zt8 zt8Var = this.v0;
                if (zt8Var != null) {
                    zt8Var.invalidate();
                }
                vx8 vx8Var = this.w0;
                if (vx8Var != null) {
                    vx8Var.e = hl.S1(0.0f, this.f6[4], f);
                    this.w0.f = hl.S1(0.0f, this.f6[5], l);
                    vx8 vx8Var2 = this.w0;
                    vx8Var2.h = true;
                    vx8Var2.invalidate();
                }
                vv8 vv8Var = this.F6;
                if (vv8Var != null) {
                    vv8Var.setAlpha((int) hl.S1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * hl.M(42.0f)) - hl.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + hl.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + hl.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + hl.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + hl.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + hl.M(24.0f) + M);
                float S1 = hl.S1(i2(0), this.f6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - (hl.p * 21.0f)))) + hl.M(1.3f);
                float O = hl.O(22.7f) + floor;
                this.f2 = hl.S1(floor, this.f6[8], l);
                this.h2 = hl.S1(O, this.f6[9], l);
                float M2 = (this.k6 - hl.M(109.0f)) + hl.M(48.0f);
                float S12 = hl.S1(j2(M2, 0, this.f), this.f6[12], l);
                float S13 = hl.S1(j2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(S12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + S13);
                this.r.setTranslationY(this.h2);
                this.e2 = S12;
                this.g2 = S13;
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S14 = hl.S1(i2(1), 1.0f, l);
                this.r.setScaleX(S14);
                this.r.setScaleY(S14);
                J3();
                P3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0));
                O2((int) this.f6[10], l, true);
                ps8 ps8Var = this.a0;
                if (ps8Var != null) {
                    ps8Var.setAlpha(hl.S1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final /* synthetic */ void B2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(mp5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                e4();
                lv8 lv8Var = this.d;
                if (lv8Var != null) {
                    lv8Var.f();
                }
                N2(true);
            }
            xt8 xt8Var = this.o0;
            mp5 e = mp5.e(this.K2);
            this.L2 = e;
            xt8Var.A(e, mp5.e(this.J2));
            B3(true, false);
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new bo7(this, str, (byte) 14));
        }
        this.actionBar.t().requestLayout();
    }

    public final void B3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (!z2) {
            xd5 xd5Var = this.h0;
            if (z) {
                xd5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                xd5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        xd5 xd5Var2 = this.h0;
        byte b = 1;
        if (z) {
            xd5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<xd5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(xd5Var2, (Property<xd5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new mu8(this, z, b));
        this.g0.start();
    }

    public final float C1() {
        return Utilities.l((this.Q1 - W1()) / d2());
    }

    public final void C2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w21 Q = e31.b0(this).Q(R.raw.contact_check, 36, xd6.M0(2131746577, null));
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
            ls2.u(null, 2131743526, e31.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xd6.M0(2131746573, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131746574, null);
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            showDialog(idVar);
        }
    }

    public final void C3() {
        nx0 nx0Var;
        ax0 ax0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        trb trbVar = null;
        nx0 i2 = tn8.i(getParentActivity(), false, 1, null);
        ax0 ax0Var2 = i2.y0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != wec.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-hl.M(14.0f));
        linearLayout.addView(limitPreviewView, rwe.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, rwe.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            v86[] v86VarArr = new v86[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                c21 c21Var = new c21(parentActivity, trbVar, (byte) 6);
                v86VarArr[i4] = c21Var;
                c21Var.setGravity(17);
                v86VarArr[i4].setTextSize(1, 12.0f);
                vsb.X(v86VarArr[i4], xrb.y6, null);
                vsb.G(v86VarArr[i4], xrb.Xc, null);
                frameLayout.addView(v86VarArr[i4], rwe.e(-1, -1, lq7.D1));
                v86VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                v86VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                v86VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final uk7 uk7Var = new uk7(v86VarArr, (byte) 20);
            byte b5 = a() == wec.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                nx0Var = i2;
                textViewArr = v86VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = xd6.H(',', "StarRatingFuture", max);
                String H2 = xd6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                ax0Var = ax0Var2;
                spannableStringBuilder.append((CharSequence) hl.E2(hl.O2(xd6.M0(2131744835, null), -1, i6, new Runnable() { // from class: gt8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        uk7 uk7Var2 = uk7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                uk7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                uk7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: ht8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        uk7 uk7Var2 = uk7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                uk7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                uk7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = v86VarArr;
                nx0Var = i2;
                vsb.X(v86VarArr[b4], xrb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(hl.T2(xd6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = ig3.k(wec.t0, a());
                    textView.setText(hl.T2(xd6.a0(null, null, 2131744821, objArr)));
                }
                ax0Var = ax0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = xd6.H(',', "StarRatingFuturePreview1", max);
            String H4 = xd6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) hl.E2(hl.O2(xd6.M0(2131744834, null), -1, 2, new Runnable() { // from class: gt8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    uk7 uk7Var2 = uk7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            uk7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            uk7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: ht8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    uk7 uk7Var2 = uk7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            uk7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            uk7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            nx0Var = i2;
            ax0Var = ax0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(hl.o());
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131744816, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = xrb.G6;
        vsb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, rwe.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == wec.h(this.currentAccount).e()) {
            textView3.setText(hl.T2(xd6.M0(2131744817, null)));
            i = 1;
        } else {
            i = 1;
            jl9.q(null, null, 2131744847, new Object[]{ig3.k(wec.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        vsb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, rwe.t(-1, -2, 17, 20, 0, 20, 12));
        jo8 jo8Var = new jo8(parentActivity, this.A0);
        jo8Var.a.l(xd6.M0(2131744815, null), false);
        String M0 = xd6.M0(2131744850, null);
        int i8 = xrb.Fi;
        jo8Var.b.setText(xd6.V(null, null, 2131744846, O1(M0, i8, this.A0)));
        jo8Var.d.setVisibility(8);
        ImageView imageView = jo8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        trb trbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        vsb.s(imageView, i7, trbVar2, mode);
        linearLayout.addView(jo8Var, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        jo8 jo8Var2 = new jo8(parentActivity, this.A0);
        jo8Var2.a.l(xd6.M0(2131744814, null), false);
        jo8Var2.b.setText(xd6.V(null, null, 2131744845, O1(xd6.M0(2131744850, null), i8, this.A0)));
        jo8Var2.d.setVisibility(8);
        ImageView imageView2 = jo8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        vsb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(jo8Var2, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        jo8 jo8Var3 = new jo8(parentActivity, this.A0);
        jo8Var3.a.l(xd6.M0(2131744813, null), false);
        String M02 = xd6.M0(2131744848, null);
        int f = xrb.I.o() ? fn2.f(0.25f, xrb.v0(xrb.m6, this.A0), -16777216) : xrb.v0(xrb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        ou8 ou8Var = new ou8(9);
        ou8Var.w = M02;
        if (ou8Var.c != null) {
            ou8Var.c = null;
            ou8Var.a();
        }
        ou8Var.f = f;
        ou8Var.n = false;
        spannableStringBuilder3.setSpan(ou8Var, 0, spannableStringBuilder3.length(), 0);
        jo8Var3.b.setText(xd6.V(null, null, 2131744844, spannableStringBuilder3));
        jo8Var3.d.setVisibility(8);
        ImageView imageView3 = jo8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        vsb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(jo8Var3, rwe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        d51 d51Var = new d51(this.A0, parentActivity, true);
        d51Var.setOnClickListener(new wy(ax0Var, (byte) 1));
        d51Var.i(sya.l2(xd6.M0(2131743535, null)), false, true);
        linearLayout.addView(d51Var, rwe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = linearLayout;
        nx0Var2.show();
    }

    public final void D1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - hl.M(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        V1();
        g3();
        O2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.g2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.v5 ? 0 : this.r.getPaddingLeft())));
        this.C6 = this.v5 ? 0.0f : this.r.getPaddingLeft();
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final boolean D2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ef7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = gd2.T(this.F2) && !this.F2.megagroup;
        int i = ny5.t1;
        ny5.F0(parentActivity, this, e31.b0(this), z2);
        if (!z || this.P4 != -1) {
            e4();
            lv8 lv8Var = this.d;
            if (lv8Var != null) {
                lv8Var.f();
            }
        }
        if (eVar instanceof cv1) {
            ((cv1) eVar).Vb(false, true);
        }
        return false;
    }

    public final void D3() {
        Long l;
        if (this.T5 != null) {
            return;
        }
        v4a[] v4aVarArr = new v4a[1];
        Rect rect = hl.Q;
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            Drawable rightDrawable = ps1Var.getRightDrawable();
            ps1 ps1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ps1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ps1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.Z.getHeight() - rect.centerY())) - hl.M(i);
        float M2 = hl.M(324.0f);
        Point point = hl.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = xxe.b(centerX - (min / 2), 0, point.x - min);
        fu8 fu8Var = new fu8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, v4aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            fu8Var.setExpireDateHint(ig3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            fu8Var.setSelected(l2);
        } else {
            ul ulVar = this.G;
            if (ulVar != null) {
                Drawable drawable = ulVar.f[0];
                if (drawable instanceof wl) {
                    l = Long.valueOf(((wl) drawable).h());
                    fu8Var.setSelected(l);
                }
            }
            l = null;
            fu8Var.setSelected(l);
        }
        fu8Var.setSaveState(3);
        fu8Var.y(this.G, this.f);
        gu8 gu8Var = new gu8(this, fu8Var);
        this.T5 = gu8Var;
        v4aVarArr[0] = gu8Var;
        int[] iArr = new int[2];
        ps1 ps1Var3 = this.f;
        if (ps1Var3 != null) {
            ps1Var3.getLocationOnScreen(iArr);
        }
        v4aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        v4aVarArr[0].a();
    }

    @Override // ak3
    public final boolean E() {
        return false;
    }

    public final void E2(TLRPC.User user, String str, boolean z, boolean z2) {
        pnb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void E3() {
        int i = 0;
        this.O.L0.setReordering(false);
        vu8 vu8Var = this.O;
        vka vkaVar = vu8Var.L0;
        if (vu8Var.y1 != null && vkaVar != null) {
            boolean m0 = vu8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = vkaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = yma.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.E5.animate().translationY(hl.M(69.0f)).setDuration(180L).setInterpolator(v43.h).withEndAction(new f86(this, (byte) 16)).start();
        e31.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    public final void F1() {
        ub9 ub9Var;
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
                nt8 nt8Var = this.a;
                View G = nt8Var.G(view);
                ub9Var = (ba9) (G != null ? nt8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (ub9Var != null ? ub9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : xxe.a((-top) / hl.M(12.0f), 0.0f, 1.0f);
            if (this.R5 != a) {
                this.R5 = a;
                U3();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                ba9 ba9Var = (ba9) this.a.L(i3);
                z = ba9Var != null && ba9Var.a.getTop() <= 0;
            }
            if (this.X5 != z) {
                this.X5 = z;
                G1();
                AnimatorSet animatorSet = this.U5;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.V5;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                W3(true);
                c4();
                h4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.Y5, z ? 1.0f : 0.0f));
                this.O.L0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                }
                if (this.v0 != null || this.w0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new dt8(this, b));
                    arrayList.add(ofFloat);
                }
                I1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.U5 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.U5.setInterpolator(v43.f);
                this.U5.addListener(new au8(this, b));
                this.U5.setDuration(150L);
                this.U5.start();
                lq7.e().k(lq7.u4, Boolean.TRUE);
            }
            float f = i2;
            if (this.Q1 == f || this.H1) {
                return;
            }
            this.Q1 = f;
            this.d1.invalidate();
            if (this.J1 != 0) {
                this.M1 = this.Q1 > ((float) W1());
            }
            N2(true);
        }
    }

    public final /* synthetic */ void F2() {
        ef7.s1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void F3() {
        if (!this.q2) {
            yt8 yt8Var = this.r;
            if (yt8Var != null) {
                Object tag = yt8Var.getTag();
                boolean z = tag instanceof Integer;
                yt8 yt8Var2 = this.r;
                if (z) {
                    yt8Var2.setTextColor(z1(xrb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    yt8Var2.setTextColor(z1(xrb.v0(xrb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : xrb.v0(xrb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            px9 px9Var = this.L;
            if (px9Var != null) {
                px9Var.b(xrb.v0(xrb.h8, this.A0));
            }
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(xrb.v0(xrb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.H(this.n6 == null ? xrb.v0(xrb.v8, this.A0) : -1, false);
                this.actionBar.G(this.n6 != null ? 553648127 : xrb.v0(xrb.f8, this.A0), false);
            }
        }
        L3();
        l4();
    }

    @Override // bq5
    public final void G(float f) {
        xd5 xd5Var = this.h0;
        if (xd5Var == null) {
            return;
        }
        xd5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void G1() {
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.setPagesVisibleOverscanTop((this.X5 || this.W5 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void G2(TLRPC.User user) {
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                e4();
                this.d.f();
            } else {
                Y3(false, false);
            }
        }
        if (this.N4 == -1) {
            if (this.o2 || hl.P1()) {
                this.a.setPadding(0, c2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                n3(1.0f);
                this.Q1 = c2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    lv8 lv8Var = this.d;
                    if (i >= lv8Var.e.O2) {
                        break;
                    }
                    ub9 a = lv8Var.a(null, lv8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((c2() + i2) + currentActionBarHeight));
                nt8 nt8Var = this.a;
                nt8Var.setPadding(0, nt8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void G3() {
        i46 i46Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
        ps8 ps8Var = this.a0;
        boolean z = this.G1;
        ps8Var.e = z;
        if (z && this.J1 == 2 && (i46Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * i46Var.getHeight());
            this.a0.setAlpha(this.T1);
            ps8 ps8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            ps8Var2.x = hl.M(74.0f);
            ps8Var2.setTranslationY(measuredWidth);
            ps8Var2.invalidate();
        } else {
            ps8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - hl.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(hl.M(74.0f), M - f);
            ps8 ps8Var3 = this.a0;
            ps8Var3.x = min;
            ps8Var3.setTranslationY(M - min);
            ps8Var3.invalidate();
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

    @Override // nla
    public final void H() {
        j3(false);
    }

    public final void H1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.x6 = 0.0f;
        } else if (b != 2 || (this.r5 && !this.G1)) {
            long j = this.e1;
            long j2 = wec.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.x6 = (1.0f - f3) * f2;
            } else {
                this.x6 = f2 * f3;
            }
        } else {
            yt8 yt8Var = this.r;
            this.x6 = yt8Var == null ? 0.0f : yt8Var.getAlpha();
        }
        boolean z = this.e1 == wec.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = hl.M(28.0f) * this.x6;
            yt8 yt8Var2 = this.r;
            if (yt8Var2 != null) {
                yt8Var2.setTranslationX(f2(this.B6, this.D6));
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
        vv8 vv8Var = this.F6;
        if (vv8Var != null) {
            vv8Var.e = 1.0f - f;
            vv8Var.invalidateSelf();
        }
        this.A6 = f > 0.5f;
        c4();
    }

    public final void H2(ValueAnimator valueAnimator, float f, boolean z) {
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
        N2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            zt8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.X5 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            kpa kpaVar = this.U0;
            if (kpaVar.G.getWidth() != 0 && !kpaVar.e.isFocused()) {
                kpaVar.e.requestFocus();
                hl.F3(kpaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        kpa kpaVar2 = this.T0;
        if (kpaVar2 != null) {
            kpaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.C(this.V1 < 0.5f);
        kpa kpaVar3 = this.T0;
        if (kpaVar3 != null) {
            kpaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void H3() {
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.w2;
        int i = (userFull == null && this.v2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.v2.ttl_period;
        this.t0.b(i);
        this.a1.u(i);
    }

    public final void I1() {
        eza ezaVar = this.T;
        if (ezaVar != null) {
            ezaVar.setVisibility(!this.X5 && this.d6);
        }
    }

    public final void I2() {
        d87.b(getParentActivity(), this.currentAccount, a(), true, null, new f86(this, (byte) 23), this.A0);
    }

    public final void I3() {
        if (this.y5 != null) {
            vu8 vu8Var = this.O;
            boolean z = ((vu8Var == null || !vu8Var.isAttachedToWindow()) ? (float) hl.M(72.0f) : ((float) hl.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            fm0 fm0Var = this.S5;
            fm0Var.a(z, true);
            float f = fm0Var.e;
            this.y5.setTranslationY(hl.V1(f, hl.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            w21 w21Var = w21.x;
            if (w21Var != null) {
                w21Var.l();
            }
        }
    }

    public final void J1(int i) {
        boolean t0 = yma.t0(this.O.getClosestTab());
        if (i == this.L6 && t0 == this.M6) {
            return;
        }
        this.L6 = i;
        this.M6 = t0;
        if (t0) {
            d51[] d51VarArr = this.C5;
            if (i > 0) {
                d51VarArr[0].i(xd6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                d51VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !ef7.s1(this.currentAccount).k5()) {
            this.C5[0].i(xd6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void J2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ps1 ps1Var) {
        mp5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            n01.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        wo8 wo8Var = new wo8(this, this.currentAccount, user, null, null, this.A0);
        ps1Var.getLocationOnScreen(new int[2]);
        wo8Var.q2 = ps1Var.i0;
        wo8Var.r2 = ps1Var.j0;
        wo8Var.u2 = ps1Var.getScaleX();
        wo8Var.s2 = ps1Var.getLeft();
        wo8Var.t2 = ps1Var.getTop();
        wo8Var.v2 = ps1Var;
        Drawable rightDrawable = ps1Var.getRightDrawable();
        ul ulVar = this.G;
        if (rightDrawable == ulVar && ulVar != null) {
            Drawable drawable = ulVar.f[0];
            if (drawable instanceof wl) {
                wo8Var.u2 *= 0.98f;
                TLRPC.Document document = ((wl) drawable).e;
                if (document != null) {
                    de0 de0Var = new de0(getParentActivity());
                    dkb d = yp3.d(document.thumbs, xrb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = mp5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && a77.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = mp5.b(document);
                        str = "160_160";
                    }
                    mp5 mp5Var = b;
                    String str2 = str;
                    de0Var.setLayerNum(7);
                    de0Var.setRoundRadius(hl.M(4.0f));
                    de0Var.k(mp5Var, str2, mp5.c(x, document), "140_140", d, document);
                    if (((wl) this.G.f[0]).c()) {
                        de0Var.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        wo8Var.x2 = a77.i1(document);
                    } else {
                        wo8Var.x2 = a77.i1(document);
                    }
                    wo8Var.w2 = de0Var;
                    wo8Var.z2 = true;
                }
            }
        }
        showDialog(wo8Var);
    }

    public final void J3() {
        ni5 ni5Var = this.H6;
        if (ni5Var != null) {
            ni5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ni5Var.getPaddingLeft()));
            float T1 = hl.T1(this.m2, this.n2);
            this.H6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - hl.M(24.0f)) + hl.V1(T1, hl.M(6.0f), -hl.M(12.0f)));
            this.H6.i(fn2.f(T1, this.I6, 1342177280));
            boolean z = this.Q1 >= ((float) hl.M(82.0f));
            Boolean bool = this.J6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.H6.animate();
                this.J6 = Boolean.valueOf(z);
                tn8.t(animate.alpha(z ? 1.0f : 0.0f), v43.g, 200L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (gd2.q0(r1, ef7.s1(r1).h4.f(r2.id, r13)) != false) goto L166;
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
    public final void K1(boolean z) {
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
        cq5 cq5Var;
        ps8 ps8Var;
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
                if (this.g1 == 0 && gd2.w(1, M0)) {
                    L1(context);
                }
                if (gd2.T(M0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!gd2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (gd2.N(M0) || (M0.megagroup && gd2.w(1, M0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (gd2.w(14, M0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? xd6.M0(2131744553, null) : xd6.M0(2131744551, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, xd6.M0(2131744541, null));
                                }
                                ed2 g1 = getMessagesController().g1(this.f1, false, null);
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
                        this.T0.e(19, R.drawable.msg_stats, xd6.M0(2131744541, null));
                        ed2 g12 = getMessagesController().g1(this.f1, false, null);
                        this.M0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !gd2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && gd2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, xd6.M0(2131747529, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, xd6.M0(2131747529, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (gd2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, xd6.M0(2131752955, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = g11.a;
                        if (getMessagesController().N3()) {
                            z14 = false;
                        } else {
                            e1b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, xd6.M0(2131746355, null));
                            kpa kpaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            kpaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, xd6.M0(2131743199, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131748750, null));
                            this.T0.e(45, R.drawable.msg_delete, xd6.M0(2131752388, null)).c(xrb.q7, xrb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131748750, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        cq5Var = this.r0;
                        kpa kpaVar2 = this.T0;
                        if (cq5Var == null) {
                        }
                        if (p2()) {
                        }
                        if (this.e1 != 0) {
                            a8 e = this.T0.e(24, R.drawable.msg_report, xd6.M0(2131745950, null));
                            int i2 = xrb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, xd6.M0(2131748489, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        ps8Var = this.a0;
                        if (ps8Var == null) {
                        }
                        W3(z);
                        h4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || gd2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, xd6.M0(2131745477, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && gd2.e(i3, M0, ef7.s1(i3).h4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, xd6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131748737, null));
                        this.T0.e(45, R.drawable.msg_delete, xd6.M0(2131751487, null)).c(xrb.q7, xrb.p7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131748737, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    cq5Var = this.r0;
                    kpa kpaVar22 = this.T0;
                    if (cq5Var == null) {
                        kpaVar22.e(33, R.drawable.msg_openprofile, xd6.M0(2131745262, null));
                        this.T0.e(21, R.drawable.msg_gallery, xd6.M0(2131745649, null));
                        this.T0.e(35, R.drawable.msg_delete, xd6.M0(2131751555, null));
                    } else {
                        kpaVar22.e(21, R.drawable.msg_gallery, xd6.M0(2131745649, null));
                    }
                    if (p2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        a8 e2 = this.T0.e(24, R.drawable.msg_report, xd6.M0(2131745950, null));
                        int i22 = xrb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, xd6.M0(2131748489, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    ps8Var = this.a0;
                    if (ps8Var == null) {
                        ps8Var.G = true;
                        ps8Var.o(4, z3);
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
                                    if (gd2.c0(M02) || gd2.n0(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!gd2.T(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        ps8 ps8Var2 = this.a0;
                        if (ps8Var2.G) {
                            ps8Var2.G = z16;
                            ps8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    W3(z);
                    h4(z16);
                }
                if (this.v2 != null) {
                    if (gd2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, xd6.M0(2131744551, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ed2 g13 = getMessagesController().g1(this.f1, false, null);
                    this.M0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (gd2.w(1, M0)) {
                            this.O0 = true;
                        }
                        if (!gd2.k0(M0) && !gd2.l0(M0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || gd2.N(M0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, xd6.M0(2131745477, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131751530, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (gd2.w(1, M0)) {
                }
                if (!gd2.k0(M0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, xd6.M0(2131745477, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, xd6.M0(2131751530, null));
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
            cq5Var = this.r0;
            kpa kpaVar222 = this.T0;
            if (cq5Var == null) {
            }
            if (p2()) {
            }
            if (this.e1 != 0) {
            }
            if (z19) {
            }
            if (!this.q2) {
            }
            this.L0 = this.M0;
            ps8Var = this.a0;
            if (ps8Var == null) {
            }
            W3(z);
            h4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (jfc.D(X1)) {
            if (this.s1) {
                ps8 ps8Var3 = this.a0;
                if (ps8Var3 != null) {
                    this.O0 = !(ps8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, xd6.M0(2131751235, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, xd6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, xd6.M0(2131746399, null));
            K3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, xd6.M0(2131746339, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, xd6.M0(2131746398, null));
                X3();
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
                    L1(context);
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, xd6.M0(2131745181, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? xd6.M0(2131753678, null) : xd6.M0(2131743558, null));
                this.T0.e(4, R.drawable.msg_edit, xd6.M0(2131751239, null));
                this.T0.e(5, R.drawable.msg_delete, xd6.M0(2131751509, null));
            } else if (ef7.K2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, xd6.M0(2131743558, null));
                }
                this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    L1(context);
                }
                this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                boolean z21 = this.s2;
                kpa kpaVar3 = this.T0;
                if (z21) {
                    kpaVar3.e(10, R.drawable.msg_share, xd6.M0(2131752955, null));
                    z17 = true;
                } else {
                    kpaVar3.e(1, R.drawable.msg_addcontact, xd6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, xd6.M0(2131745181, null));
                }
                boolean z22 = this.s2;
                kpa kpaVar4 = this.T0;
                if (z22) {
                    kpaVar4.e(44, R.drawable.menu_privacy_policy, xd6.M0(2131752986, null));
                    boolean n2 = n2();
                    kpa kpaVar5 = this.T0;
                    if (n2) {
                        kpaVar5.S(44);
                    } else {
                        kpaVar5.u(44);
                    }
                    a8 e3 = this.T0.e(24, R.drawable.msg_report, xd6.M0(2131745950, null));
                    int i4 = xrb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    kpa kpaVar6 = this.T0;
                    if (z23) {
                        kpaVar6.e(2, R.drawable.msg_retry, xd6.M0(2131752968, null));
                    } else {
                        kpaVar6.e(2, R.drawable.msg_block2, xd6.M0(2131751531, null)).c(i4, i4);
                    }
                } else {
                    kpaVar4.e(2, R.drawable.msg_block, !this.k1 ? xd6.M0(2131753678, null) : xd6.M0(2131743558, null));
                }
                if (!jfc.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = g11.a;
                        if (!X1.self || X1.bot || ef7.K2(X1) || getMessagesController().N3()) {
                            z18 = false;
                        } else {
                            e1b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, xd6.M0(2131746356, null));
                            z18 = true;
                        }
                        if (getMessagesController().l4.v0.f && !ef7.K2(X1) && !jfc.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, xd6.M0(2131742640, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, xd6.M0(2131744561, null));
                        kpa kpaVar7 = this.T0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                        kpaVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, xd6.M0(2131751385, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, xd6.M0(2131751107, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, xd6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!jfc.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = g11.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().l4.v0.f) {
                        this.T0.e(48, R.drawable.ic_gram, xd6.M0(2131742640, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, xd6.M0(2131744561, null));
                    kpa kpaVar72 = this.T0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.e1);
                    kpaVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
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
        cq5Var = this.r0;
        kpa kpaVar2222 = this.T0;
        if (cq5Var == null) {
        }
        if (p2()) {
        }
        if (this.e1 != 0) {
        }
        if (z19) {
        }
        if (!this.q2) {
        }
        this.L0 = this.M0;
        ps8Var = this.a0;
        if (ps8Var == null) {
        }
        W3(z);
        h4(z16);
    }

    public final void K2(boolean z) {
        boolean c0 = gd2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        jj.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new qs8(this, (byte) 10));
    }

    public final void K3() {
        if (getParentActivity() == null || this.V0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.V0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.W6 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new i88(drawable, drawable2, hl.M(1.0f), -hl.M(1.0f)));
    }

    public final void L1(Context context) {
        int i;
        this.a1 = new a70(context, this.T0.getPopupLayout().getSwipeBack(), new h44((Object) this, (byte) 26), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = xrb.v0(xrb.n6, this.A0);
            a70 a70Var = this.a1;
            v86 v86Var = (v86) a70Var.e;
            if (v86Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xd6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) hl.L2(xd6.M0(2131753832, null), v0, new oz(a70Var, (byte) 4)));
                v86Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        owb a = owb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, xd6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        H3();
    }

    public final void L3() {
        M3(this.m6);
    }

    public final void M1() {
        if (this.fragmentView == null || !this.u6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        cw8 cw8Var = this.G6;
        if (cw8Var != null) {
            cw8Var.b(this.z2);
            this.G6.invalidate();
        } else {
            cw8 cw8Var2 = new cw8(this, this.z2);
            this.G6 = cw8Var2;
            ((FrameLayout) this.fragmentView).addView(cw8Var2, rwe.e(-1, -1, 55));
        }
    }

    public final boolean M2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void M3(float f) {
        int S0;
        ue7 ue7Var = this.n6;
        if (ue7Var != null) {
            S0 = fn2.f(0.25f, ue7Var.m(xrb.I.o()), -1);
        } else {
            S0 = hl.S0(this.W5, 1.0f, xrb.v0(xrb.qi, this.A0), xrb.v0(xrb.Fj, this.A0));
        }
        int f2 = fn2.f(f, S0, -1);
        int i = xrb.Fj;
        int f3 = fn2.f(Math.max(this.W5, this.G5), f2, xrb.v0(i, this.A0));
        ul ulVar = this.G;
        if (ulVar != null) {
            ulVar.k(Integer.valueOf(f3));
        }
        ul ulVar2 = this.H;
        if (ulVar2 != null) {
            ulVar2.k(Integer.valueOf(fn2.f(this.W5, fn2.f(f, S0, -1711276033), xrb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
        xd5 xd5Var = this.h0;
        if (xd5Var == null) {
            return;
        }
        xd5Var.setProgress(0.0f);
    }

    public final void N1(Context context) {
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            hl.C2(cpaVar);
        }
        lu8 lu8Var = new lu8(this, context, this.A0);
        this.simpleActionBar = lu8Var;
        lu8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        byte b = 4;
        this.simpleActionBar.setMenuOverlayProvider(new yf0(this, b));
        boolean z = this.J0;
        cpa cpaVar2 = this.simpleActionBar;
        if (z) {
            cpaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(xd6.M0(2131746219, null));
        } else {
            cpaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, b));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
    }

    public final void N2(boolean z) {
        float f;
        float f2;
        de0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
        float C1 = C1();
        R3();
        nt8 nt8Var = this.a;
        if (nt8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nt8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        k4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            this.a.setOverScrollMode((this.Q1 <= ((float) c2()) || this.Q1 >= ((float) ((W1() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            B1();
            return;
        }
        int c2 = c2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                this.a0.o(2, (!gd2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            k4(z);
            float translationY = this.actionBar.getTranslationY() + (jl9.u(C1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? hl.m : 0) - hl.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                zx8 zx8Var = this.u0;
                if (zx8Var != null) {
                    f4 = -hl.M(29.0f);
                    wp7 wp7Var = zx8Var.n;
                    if (wp7Var != null && wp7Var.c) {
                        f4 = wp7Var.e.centerY();
                    }
                } else {
                    f4 = -hl.M(29.0f);
                }
                this.b2 = hl.S1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - hl.M(21.0f)), C1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = c2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float x = uv6.x(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - d2(), 1.0f, 0.0f);
                this.i2 = x;
                f2 = 18.0f;
                this.c2 = (hl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                zt8 zt8Var = this.v0;
                if (zt8Var != null) {
                    zt8Var.invalidate();
                }
                vx8 vx8Var = this.w0;
                if (vx8Var != null) {
                    vx8Var.invalidate();
                }
                float min = Math.min(hl.O(2000.0f), Math.max(hl.O(1100.0f), Math.abs(this.j2))) / hl.O(1100.0f);
                W1();
                boolean z2 = this.p2;
                int i = lq7.u4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        lq7.e().k(i, Boolean.TRUE);
                        kpa kpaVar = this.T0;
                        if (kpaVar != null) {
                            kpaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        kpa kpaVar2 = this.U0;
                        if (kpaVar2 != null) {
                            kpaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float T1 = hl.T1(this.m2, fArr);
                        fArr[0] = T1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(v43.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((T1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(xrb.v0(xrb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof hhc;
                            wt8 wt8Var = this.f0;
                            if (z4) {
                                wt8Var.b0 = false;
                            } else {
                                wt8Var.b0 = true;
                                wt8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new au8(this, (byte) 5));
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
                    V1();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        g3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(f2(this.g2, this.C6));
                        this.r.setTranslationY(g2(this.h2));
                        J3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean p2 = p2();
                            kpa kpaVar3 = this.T0;
                            if (p2) {
                                kpaVar3.u(21);
                            } else {
                                kpaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        kpa kpaVar4 = this.U0;
                        if (kpaVar4 != null) {
                            kpaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        lq7.e().k(i, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float T12 = hl.T1(this.m2, fArr);
                        fArr[0] = T12;
                        fArr[1] = 1.0f;
                        zt8 zt8Var2 = this.v0;
                        if (zt8Var2 == null || zt8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(v43.j);
                            this.k2.setDuration((long) (((1.0f - T12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new i94());
                            this.k2.setDuration((long) ((((1.0f - T12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new au8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.A0(((m.getTop() - this.a.getMeasuredWidth()) - W1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        float M = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * hl.M(50.0f) : 0.0f;
                        this.f.setTranslationX(hl.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - W1()) - hl.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(f2(hl.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(g2((((f7 - W1()) - hl.O(10.0f)) - this.r.getBottom()) + M));
                        J3();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.G1;
            if (z5 && this.J1 == 2) {
                float f8 = this.k6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - (hl.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = hl.V1(this.T1, 42, lq7.T1) / 100.0f;
                this.d2 = 0.0f;
                zt8 zt8Var3 = this.v0;
                if (zt8Var3 != null) {
                    zt8Var3.setExpandProgress(1.0f);
                }
                vx8 vx8Var2 = this.w0;
                if (vx8Var2 != null) {
                    vx8Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) hl.S1(l2(), 0.0f, this.T1));
                this.Y.setTranslationX(hl.S1(f8, 0.0f, this.T1));
                this.Y.setTranslationY(hl.S1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - hl.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + hl.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + hl.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + hl.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + hl.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + hl.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + hl.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + hl.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + hl.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                wt8 wt8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                wt8Var2.I = f9;
                wt8Var2.J = f10;
                wt8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.H(fn2.f(this.T1, this.n6 != null ? -1 : xrb.v0(xrb.v8, this.A0), -1), false);
                px9 px9Var = this.L;
                if (px9Var != null) {
                    px9Var.b(fn2.f(this.T1, xrb.v0(xrb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.n6 == null ? fn2.f(this.T1, xrb.v0(xrb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                p43 p43Var = this.J;
                if (p43Var != null) {
                    p43Var.a(this.T1);
                    this.f.invalidate();
                }
                p43 p43Var2 = this.K;
                if (p43Var2 != null) {
                    p43Var2.a(this.T1);
                    this.f.invalidate();
                }
                M3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) hl.S1(hl.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) hl.S1(hl.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                J3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = hl.V1(C1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    zx8 zx8Var2 = this.u0;
                    this.c2 = hl.S1(zx8Var2 != null ? zx8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, C1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - C1;
                }
                ps8 ps8Var = this.a0;
                if (ps8Var != null) {
                    if (this.G1) {
                        ps8Var.setAlpha(this.T1);
                    } else {
                        ps8Var.setAlpha(f3);
                    }
                }
                zt8 zt8Var4 = this.v0;
                if (zt8Var4 != null) {
                    zt8Var4.invalidate();
                }
                vx8 vx8Var3 = this.w0;
                if (vx8Var3 != null) {
                    vx8Var3.h = this.G1;
                    float l = Utilities.l((C1 - 0.3f) / 0.7f);
                    if (vx8Var3.f != l) {
                        vx8Var3.f = l;
                        vx8Var3.invalidate();
                    }
                }
                float S1 = this.G1 ? hl.S1(i2(0), 1.12f, C1) : (0.12f * C1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    V1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M2 = (((this.c2 * 100.0f) / 42.0f) * hl.M(42.0f)) - hl.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + hl.M(16.0f) + M2);
                    this.i0.setTranslationY(this.Y.getY() + hl.M(-10.0f) + M2);
                    this.j0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M2);
                    this.j0.setTranslationY(this.Y.getY() + hl.M(26.5f) + M2);
                    this.k0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M2);
                    this.k0.setTranslationY(this.Y.getY() + hl.M(24.0f) + M2);
                    this.l0.setTranslationX(this.Y.getX() + hl.M(28.0f) + M2);
                    this.l0.setTranslationY(this.Y.getY() + hl.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    au8 au8Var = this.e6;
                    valueAnimator4.removeListener(au8Var);
                    this.k2.addListener(au8Var);
                }
                float O = ((hl.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : C1)) + ((float) Math.floor(translationY));
                this.f2 = se4.A(1.0f, this.T1, 0.0f, (hl.M(7.0f) * C1) + hl.M(1.3f) + O);
                this.h2 = (((float) Math.floor(hl.p * 11.0f)) * C1) + O + hl.M(24.0f);
                float M3 = this.G1 ? (this.k6 - hl.M(109.0f)) + hl.M(48.0f) : -hl.O(46.0f);
                vv8 vv8Var = this.F6;
                if (vv8Var != null) {
                    vv8Var.setAlpha((int) (255.0f * C1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S12 = this.G1 ? hl.S1(i2(1), 1.0f, C1) : 1.0f;
                this.r.setScaleX(S12);
                this.r.setScaleY(S12);
                O2(0, C1, false);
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
                    min2 = hl.S1(j2(M3, 0, this.f), min2, C1);
                    min3 = hl.S1(j2(M3, 1, this.r), min3, C1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(f2(min3, this.C6 * C1));
                    this.r.setTranslationY(g2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((hl.P1() ? hl.M(490.0f) : hl.q.x) - hl.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                J3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                O2(0, C1, true);
            }
        }
        P3(currentActionBarHeight);
        if (C1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void N3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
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
    public final void O2(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.Q1 > c2() || ((valueAnimator = this.k2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !hl.P1() ? hl.M(490.0f) : hl.q.x;
                cpa cpaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(hl.M(64.0f), (cpaVar == null ? cpaVar.u().getTargetPillWidth() : hl.M(46.0f)) + hl.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (hl.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                v43 v43Var = v43.i;
                int V1 = hl.V1(v43Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(V1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - hl.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int V12 = hl.V1(v43Var.getInterpolation(f), max, i2);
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
        if (!hl.P1()) {
        }
        cpa cpaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(hl.M(64.0f), (cpaVar2 == null ? cpaVar2.u().getTargetPillWidth() : hl.M(46.0f)) + hl.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        v43 v43Var2 = v43.i;
        int V13 = hl.V1(v43Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(V13);
        if (z) {
        }
        int V122 = hl.V1(v43Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(V122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void O3() {
        if (this.q1 || !gd2.c0(this.F2)) {
            return;
        }
        ls7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.c(new ef2((Object) notificationsController, -this.f1, (Object) new it8(this, (byte) 0), (byte) 6));
    }

    @Override // rma
    public final void P() {
        qma qmaVar;
        vu8 vu8Var = this.O;
        if (vu8Var != null && (qmaVar = this.R) != null) {
            vu8Var.setNewMediaCounts(qmaVar.c);
        }
        if (this.d != null) {
            Y3(false, false);
        }
        U();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void P1(float f) {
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
        ofFloat.addUpdateListener(new dt8(this, b));
        this.q6.playTogether(arrayList);
        this.q6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.q6.addListener(new au8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void P3(float f) {
        mv8 mv8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((mv8Var = this.N) != null && (valueAnimator = mv8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        xv8 xv8Var = this.d1;
        if (xv8Var != null) {
            xv8Var.F.setTranslate(0.0f, this.b2 - xv8Var.y);
            xv8 xv8Var2 = this.d1;
            RadialGradient radialGradient = xv8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(xv8Var2.F);
            }
            this.d1.invalidate();
        }
        N3();
        G3();
        Z3();
    }

    public final void Q1(int i, View view) {
        jw5 K = jw5.K(this, view);
        K.Z(this.a.Y0(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, xd6.M0(2131751724, null), new f86(this, (byte) 4), this.w2 != null);
        K.b(R.drawable.msg_edit, xd6.M0(2131751292, null), new f86(this, (byte) 5), false);
        K.b(R.drawable.msg_delete, xd6.M0(2131746040, null), new yg7((Object) this, i, (byte) 8), true);
        K.c0();
    }

    public final void Q2(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !ef7.K2(X1)) {
                if (!this.k1 || z) {
                    jj.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new kt8(this, X1));
                    return;
                } else {
                    getMessagesController().t5(new f86(this, (byte) 25), this.e1);
                    finishFragment();
                    return;
                }
            }
            if (this.k1) {
                getMessagesController().t5(null, this.e1);
                if (e31.a(this)) {
                    e31.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.l1) {
                jj.g0(this, this.e1, X1, null, this.E2, false, null, new bf1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = xd6.M0(2131753677, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = hl.T2(xd6.a0("AreYouSureBlockContact2", null, 2131754104, wv2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(xd6.M0(2131753678, null), new qs8(this, (byte) 9));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, this.A0);
            }
        }
    }

    public final void Q3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        zx8 zx8Var = this.u0;
        if (z) {
            zx8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            zx8Var.setHideProgress(this.d2);
        }
        zt8 zt8Var = this.v0;
        if (zt8Var != null && this.J1 != 2) {
            float f = this.d2;
            zt8Var.setAlpha(f > 0.0f ? hl.S1(1.0f, 0.0f, hl.y1(f, 0.0f, 0.5f)) : 1.0f);
        }
        S3();
    }

    public final boolean R1(final int i, View view) {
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
                String M0 = xd6.M0(2131751724, null);
                String M02 = xd6.M0(2131743839, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = xd6.M0(2131753706, null);
                    }
                } else if (i == this.P3) {
                    str = yw7.j0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = xd6.M0(2131746384, null);
                    M02 = xd6.M0(2131752734, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = xd6.M0(2131746379, null);
                    M02 = xd6.M0(2131752666, null);
                } else if (i == this.M3) {
                    str = jfc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = xd6.M0(2131746397, null);
                    M02 = xd6.M0(2131743312, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = xd6.M0(2131747014, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.c0(this.w2.birthday);
                    M02 = xd6.M0(2131753701, null);
                } else {
                    str = null;
                }
                jw5 K = jw5.K(this, view);
                K.Z(this.a.Y0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, xd6.M0(2131746375, null), new f86(this, (byte) 6), false);
                    }
                    K.b(R.drawable.msg_map, xd6.M0(2131746377, null), new f86(this, (byte) 8), false);
                }
                byte b2 = 11;
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new h98(this, str, M02, b2), false);
                }
                final byte b3 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, xd6.M0(2131746383, null), new f86(this, (byte) 9), false);
                    K.b(R.drawable.msg_delete, xd6.M0(2131746382, null), new Runnable(this) { // from class: xs8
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
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xd6.M0(2131752735, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M03;
                                    idVar.U = xd6.M0(2131752736, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() { // from class: zs8
                                        @Override // fd
                                        public final void u(id idVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bt8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bt8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xd6.M0(2131752667, null);
                                    id idVar2 = alertDialog$Builder2.a;
                                    idVar2.S = M04;
                                    idVar2.U = xd6.M0(2131752668, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(xd6.M0(2131746040, null), new fd() { // from class: zs8
                                        @Override // fd
                                        public final void u(id idVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bt8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bt8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, xd6.M0(2131746378, null), new f86(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, xd6.M0(2131746376, null), new Runnable(this) { // from class: xs8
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
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xd6.M0(2131752735, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M03;
                                    idVar.U = xd6.M0(2131752736, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() { // from class: zs8
                                        @Override // fd
                                        public final void u(id idVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bt8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bt8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xd6.M0(2131752667, null);
                                    id idVar2 = alertDialog$Builder2.a;
                                    idVar2.S = M04;
                                    idVar2.U = xd6.M0(2131752668, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(xd6.M0(2131746040, null), new fd() { // from class: zs8
                                        @Override // fd
                                        public final void u(id idVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bt8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bt8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, xd6.M0(2131746339, null), new f86(this, b2), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, xd6.M0(2131746396, null), new f86(this, (byte) 12), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, xd6.M0(2131746365, null), new f86(this, (byte) 13), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, xd6.M0(2131746444, null), new Runnable(this) { // from class: ws8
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
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((nx0) jj.l(profileActivity.getParentActivity(), xd6.M0(2131751195, null), xd6.M0(2131751200, null), userFull2.birthday, new c55(profileActivity, userFull2, (byte) 21), new f86(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xd6.M0(2131753702, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M03;
                                    idVar.U = xd6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar2, int i2) {
                                            byte b6 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xd6.M0(2131746401, null);
                                    id idVar2 = alertDialog$Builder2.a;
                                    idVar2.S = M04;
                                    idVar2.U = xd6.M0(2131746402, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, xd6.M0(2131746040, null), new Runnable(this) { // from class: ws8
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
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((nx0) jj.l(profileActivity.getParentActivity(), xd6.M0(2131751195, null), xd6.M0(2131751200, null), userFull2.birthday, new c55(profileActivity, userFull2, (byte) 21), new f86(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xd6.M0(2131753702, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M03;
                                    idVar.U = xd6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xd6.M0(2131746401, null);
                                    id idVar2 = alertDialog$Builder2.a;
                                    idVar2.S = M04;
                                    idVar2.U = xd6.M0(2131746402, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    byte b4 = 7;
                    if (M03 != null && gd2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, xd6.M0(2131746400, null), new er8(this, M03, b4), false);
                    }
                    K.b(R.drawable.msg_edit, xd6.M0(2131746403, null), new f86(this, b4), false);
                    final byte b5 = 2;
                    K.b(R.drawable.msg_delete, xd6.M0(2131746040, null), new Runnable(this) { // from class: ws8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b5;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b42) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((nx0) jj.l(profileActivity.getParentActivity(), xd6.M0(2131751195, null), xd6.M0(2131751200, null), userFull2.birthday, new c55(profileActivity, userFull2, (byte) 21), new f86(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = xd6.M0(2131753702, null);
                                    id idVar = alertDialog$Builder.a;
                                    idVar.S = M032;
                                    idVar.U = xd6.M0(2131753703, null);
                                    final byte b52 = 1;
                                    alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar22, int i2) {
                                            byte b62 = b52;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xd6.M0(2131746401, null);
                                    id idVar2 = alertDialog$Builder2.a;
                                    idVar2.S = M04;
                                    idVar2.U = xd6.M0(2131746402, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(xd6.M0(2131746040, null), new fd() { // from class: ys8
                                        @Override // fd
                                        public final void u(id idVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bt8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bt8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    profileActivity.showDialog(idVar2);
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

    public final void R2(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                yoc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            ed2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                yoc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                fy5.E0(getParentActivity(), -chat.id, accountInstance, new u78((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void R3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float C1 = 1.0f - ((1.0f - C1()) * this.simpleActionBar.getActionModeFactor());
            st stVar = this.Z;
            if (stVar == null || this.R1 == C1) {
                return;
            }
            this.R1 = C1;
            stVar.invalidate();
        }
    }

    public final boolean S1() {
        View view;
        if ((this.J0 || (!hl.P1() && !this.o2)) && this.f0.getImageReceiver().E() && !hl.B1()) {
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
                nt8 nt8Var = this.a;
                View G = nt8Var.G(view);
                ub9 U = G != null ? nt8Var.U(G) : null;
                if (U != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(U.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.z0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), v43.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void S2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !jfc.c(userFull)) {
            if (this.F2 != null) {
                pi5.h.a();
            }
            showDialog(new qz4(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                b00.v(xd6.a0(null, null, 2131743389, ig3.s(a())), e31.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void S3() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int W1 = W1();
            f = W1 > 0 ? xxe.a(1.0f - (this.Q1 / W1), 0.0f, 1.0f) : xxe.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.G5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.G5 = f;
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(this.J5);
            }
            yt8 yt8Var = this.r;
            if (yt8Var != null) {
                yt8Var.setTextColor(this.K5);
            }
            L3();
            if (z) {
                lq7.e().k(lq7.u4, Boolean.TRUE);
            }
            xv8 xv8Var = this.d1;
            if (xv8Var != null) {
                xv8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        V3();
        U3();
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1((bq5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final void T1() {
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

    public final void T2(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new bu6((Object) this, z, (Object) zArr, (byte) 15), new ag((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        lq7.e().k(lq7.L4, new Object[0]);
    }

    public final void T3() {
        vu8 vu8Var = this.O;
        if (vu8Var == null || this.b6 == 0) {
            return;
        }
        int topPanelShift = vu8Var.getTopPanelShift();
        int i = 0;
        if (topPanelShift > 0 && this.O.isAttachedToWindow()) {
            if (this.O.getParent() == this.a) {
                topPanelShift = Math.max(0, topPanelShift - Math.max(0, (int) this.O.getY()));
            }
            i = topPanelShift;
        }
        int i2 = this.b6 + i;
        t3(i2, this.H5);
        t3(i2, this.Z5);
    }

    @Override // nla
    public final void U() {
        int i;
        int i2;
        vu8 vu8Var = this.O;
        if (vu8Var == null || this.r == null) {
            return;
        }
        int closestTab = vu8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    w3(xd6.M0(2131745129, null));
                    return;
                } else {
                    w3(xd6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                w3(xd6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                w3(xd6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            w3(xd6.G(i2, "Photos", new Object[0]) + ", " + xd6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                w3(xd6.M0(2131750783, null));
                return;
            } else {
                w3(xd6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                w3(xd6.M0(2131743167, null));
                return;
            } else {
                w3(xd6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                w3(xd6.M0(2131745131, null));
                return;
            } else {
                w3(xd6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                w3(xd6.M0(2131748065, null));
                return;
            } else {
                w3(xd6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                w3(xd6.M0(2131754875, null));
                return;
            } else {
                w3(xd6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            w3(xd6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            w3(this.r.getText());
            return;
        }
        if (closestTab == 8 || yma.t0(closestTab)) {
            boolean z = this.s2;
            vu8 vu8Var2 = this.O;
            if (z) {
                w3(vu8Var2.O(false));
                return;
            } else if (vu8Var2.W(closestTab) > 0) {
                w3(xd6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                w3(xd6.M0(2131746344, null));
                return;
            }
        }
        if (closestTab == 13) {
            w3(this.O.O(true));
            return;
        }
        if (closestTab == 9) {
            w3(xd6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            ge7 L0 = ef7.s1(this.currentAccount).L0(a());
            w3(xd6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                wja wjaVar = this.O.b0;
                w3(xd6.H(',', "ProfileGiftsCount", wjaVar != null ? wjaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        w3(xd6.M0(2131745123, null));
                        return;
                    } else {
                        w3(xd6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        ex9 F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            dx9 dx9Var = (dx9) arrayList.get(i10);
            if (dx9Var.a == a) {
                i = dx9Var.e;
                break;
            }
            i10++;
        }
        w3(xd6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final boolean U1() {
        zm5 zm5Var;
        if (this.J1 == 0 || (zm5Var = this.parentLayout) == null || zm5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof cv1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= hl.M(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U2(View view, float f, float f2, boolean z) {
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
                e31.A(this, z2, null).j();
                O3();
                this.a0.setNotifications(p2);
                return;
            }
        } else if (xd6.a0) {
        }
        if (xd6.a0 || f < view.getMeasuredWidth() - hl.M(76.0f)) {
            xc2 xc2Var = new xc2(getParentActivity(), this.currentAccount, null, true, new ih2((Object) this, j3, (byte) 4), this.A0);
            xc2Var.e(j3, this.g1, this.n5);
            if (hl.P1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - hl.M(12.0f);
            }
            xc2Var.d(this, view, f3, f4, z);
            return;
        }
        wr7 wr7Var = (wr7) view;
        boolean z3 = wr7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = ls7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = ef7.s1(i).X3.edit();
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
            SharedPreferences.Editor edit2 = ef7.s1(i).X3.edit();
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
        O3();
        getNotificationsController().c0(j3, this.g1, true);
        wr7Var.setChecked(z4);
        a4(true);
    }

    public final void U3() {
        if (this.H5 == null || this.Z5 == null) {
            return;
        }
        vu8 vu8Var = this.O;
        boolean z = vu8Var != null && vu8Var.getParent() == this.a && this.O.isAttachedToWindow();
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

    public final void V1() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float v = dp1.v(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = v;
        if (this.G1) {
            v = hl.S1(this.k6, v, this.T1);
            this.a2 = v;
        }
        this.Y.setTranslationX(v);
    }

    public final void V2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 == null) {
                    return;
                }
                if (this.G2 == null || (userFull = this.w2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", jfc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, jfc.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", gd2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, gd2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, xd6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void V3() {
        if (this.simpleActionBar == null || this.M5 == null) {
            return;
        }
        fw8 fw8Var = this.O5;
        if (fw8Var != null) {
            float e2 = e2();
            if (fw8Var.l != e2) {
                fw8Var.l = e2;
                fw8Var.a();
            }
        }
        int f = fn2.f(e2(), this.I5, xrb.v0(xrb.G6, this.A0));
        if (this.L5 != f) {
            this.L5 = f;
            cpa cpaVar = this.simpleActionBar;
            cpaVar.s0 = true;
            cpaVar.m0 = f;
            cpaVar.updateColors();
        }
        int Q1 = this.N5.Q1();
        if (this.Q5 != Q1) {
            this.Q5 = Q1;
            this.simpleActionBar.M();
        }
    }

    @Override // nla
    public final boolean W() {
        return this.A1;
    }

    public final int W1() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return hl.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void W2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new h39(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (jfc.c(this.w2)) {
            b00.v(xd6.a0(null, null, 2131743389, ig3.s(this.e1)), e31.b0(this), R.raw.error, 36);
        } else {
            showDialog(new qz4(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void W3(boolean z) {
        vu8 vu8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.X5 && ((vu8Var = this.O) == null || !vu8Var.o0());
            boolean z4 = this.q2;
            u3(this.Q0, z3 && !z4 && this.M0, z);
            u3(this.R0, z3 && !z4 && this.N0, z);
            u3(this.S0, z3 && this.O0, z);
            vu8 vu8Var2 = this.O;
            boolean z5 = (vu8Var2 == null || vu8Var2.J == null || !vu8Var2.f0(vu8Var2.getClosestTab()) || this.O.o0()) ? false : true;
            u3(this.T0, z3, z && !z5);
            vu8 vu8Var3 = this.O;
            if (vu8Var3 != null) {
                boolean z6 = this.X5;
                if (z && !z5) {
                    z2 = true;
                }
                if (vu8Var3.q2 != z6) {
                    vu8Var3.q2 = z6;
                    vu8Var3.B(z, z2);
                }
            }
        }
    }

    public final int X1(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof hhc ? ((hhc) imageReceiver.t()).a.a() : hl.p(this.f0.getImageReceiver().n());
    }

    public final void X2() {
        p59 p59Var;
        if (this.e1 == 0) {
            b3();
            return;
        }
        if (this.r0 == null) {
            a3();
            return;
        }
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(wec.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wec.h(this.currentAccount).f();
        }
        if (X1 != null) {
            cq5 cq5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            cq5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new f86(this, (byte) 24), new oo8(this, (byte) 2), 0);
            this.V.H(0);
            this.V.K(43);
            this.W.H(0);
            this.W.K(43);
            ps8 ps8Var = this.a0;
            if (ps8Var != null) {
                ms8 i = ps8.i(14, ps8Var.a);
                if (i != null && (p59Var = i.k) != null) {
                    p59Var.start();
                }
            } else {
                this.s.d();
            }
            pob pobVar = this.N2;
            if (pobVar != null) {
                pobVar.getImageView().d();
            }
        }
    }

    public final void X3() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = jfc.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(xd6.M0(z ? 2131746339 : 2131746338, null));
        this.W0.setVisibility(jfc.p(X1) == null ? 8 : 0);
    }

    public final ul Y1(long j) {
        if (this.H == null) {
            ul ulVar = new ul(hl.M(17.0f), 2, this.f, false);
            this.H = ulVar;
            int M = hl.M(1.0f);
            ulVar.J = 0;
            ulVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        ul ulVar2 = this.H;
        if (j != 0) {
            ulVar2.j(j, false);
        } else {
            ulVar2.g(null, false);
        }
        L3();
        return this.H;
    }

    public final void Y2() {
        Bundle l = ls2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        te5 te5Var = new te5(l);
        TLRPC.ChatFull chatFull = this.v2;
        te5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            ik6 ik6Var = new ik6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                ik6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            te5Var.K = ik6Var;
        }
        te5Var.y = new qs8(this, (byte) 8);
        presentFragment(te5Var);
    }

    public final void Y3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                b4(false);
            }
            e4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            nt8 nt8Var = this.a;
            if (nt8Var.H) {
                nt8Var.post(new x68((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        yu8 yu8Var = new yu8(this);
        yu8Var.a = this.O2;
        yu8Var.e(yu8Var.b);
        ArrayList arrayList = yu8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = yu8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        yu8Var.f = this.x4;
        yu8Var.g = this.y4;
        if (z) {
            b4(false);
        }
        i3();
        e4();
        yu8Var.e(yu8Var.c);
        try {
            g18.a(yu8Var, true).c(this.d);
        } catch (Exception e) {
            ed4.g(e, true);
            this.d.f();
        }
        int i = this.r6;
        if (i >= 0) {
            this.c.g1(i, this.s6 - this.a.getPaddingTop());
        }
        hl.W3(this.a);
    }

    public final void Z1(boolean z) {
        ik6 ik6Var;
        if (this.B1 || (ik6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (ik6Var.m() == 0 || !z) ? 0 : lq7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = lq7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: jt8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.Z6;
                hl.e3(new ts8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
    public final void Z2(boolean z) {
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
            xt8 xt8Var = this.o0;
            int realPosition = xt8Var != null ? xt8Var.getRealPosition() : 0;
            xt8 xt8Var2 = this.o0;
            mp5 mp5Var = null;
            mp5 G = xt8Var2 != null ? xt8Var2.G(realPosition) : null;
            xt8 xt8Var3 = this.o0;
            TLRPC.Photo F = xt8Var3 != null ? xt8Var3.F(realPosition) : null;
            long j = this.e1;
            ku8 ku8Var = this.q5;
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
                if (F != null && !F.video_sizes.isEmpty() && (y = zc4.y(1000, F.video_sizes)) != null) {
                    mp5Var = mp5.j(y, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, mp5Var, null, null, null, 0, ku8Var, null, 0L, 0L, 0L, true, null, null);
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = zc4.y(1000, F.video_sizes)) != null) {
                mp5Var = mp5.j(y2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, mp5Var, null, null, null, 0, ku8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void Z3() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(hl.M(74.0f) + this.a.getMeasuredWidth(), W1() - hl.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + hl.M(74.0f);
        float min = Math.min(W1(), M - f);
        this.c0.f(M - min, min - hl.M(74.0f));
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final ul a2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            ul ulVar = new ul(hl.M(24.0f), 2, this.f, false);
            this.G = ulVar;
            if (this.H0) {
                ulVar.a();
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
                this.G.g(h2(), z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            } else {
                this.G.g(h2(), z);
                this.G.m(false, z);
            }
        } else {
            this.G.g(h2(), z);
            this.G.m(false, z);
        }
        L3();
        return this.G;
    }

    public final void a3() {
        TLRPC.User X1;
        if (this.e1 == 0 || U1() || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null || (X1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.e1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!hl.P1() && z) {
                lq7 notificationCenter = getNotificationCenter();
                int i = lq7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            cv1 cv1Var = new cv1(bundle);
            qu6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            cv1Var.aa = document;
            cv1Var.ba = false;
            presentFragment(cv1Var, z);
            if (!hl.P1() || this.J0) {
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
    public final void a4(boolean z) {
        int i;
        lv8 lv8Var;
        if (z && (i = this.O3) >= 0 && (lv8Var = this.d) != null) {
            lv8Var.g(i);
        }
        ps8 ps8Var = this.a0;
        if (ps8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = ls7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = uv6.g("notify2_", p, sharedPreferences, 0);
        int g2 = uv6.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        ps8Var.setNotifications(z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.K6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.li));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.h8));
        hashSet.add(Integer.valueOf(xrb.si));
        hashSet.add(Integer.valueOf(xrb.mi));
        hashSet.add(Integer.valueOf(xrb.gd));
        hashSet.add(Integer.valueOf(xrb.f8));
    }

    public final int b2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : hl.m);
    }

    public final void b3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.v2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new cv1(bundle));
        }
    }

    public final void b4(boolean z) {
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
                    i2 = se4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = se4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new mn1(arrayList, b))));
        if (z && this.d != null && this.x4 > 0) {
            hl.W3(this.a);
        }
        if (this.O == null || this.N4 == -1) {
            return;
        }
        if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
            this.O.h1(this.D2, this.v2);
        }
    }

    public final int c2() {
        return W1() + d2();
    }

    public final void c3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = g11.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        nu8 nu8Var = new nu8(3, b);
        nu8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        nu8Var.V0 = false;
        nu8Var.F0(new a77(wec.t0, tL_message, false, false));
        presentFragment(nu8Var);
    }

    public final void c4() {
        CharSequence charSequence;
        yt8 yt8Var = this.r;
        if (yt8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.A6 || (charSequence = this.z6) == null)) {
                charSequence = this.y6;
            }
            if (!yt8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            N2(false);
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
        zm5 zm5Var;
        zm5 zm5Var2;
        LaunchActivity launchActivity;
        av1 av1Var;
        qz3 qz3Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof cv1) && (av1Var = ((cv1) lastFragment).Da) != null && (qz3Var = av1Var.f) != null) {
            if (qz3Var != null) {
                TLRPC.ChatTheme chatTheme = qz3Var.d;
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
        byte b = 6;
        x10 x10Var = new x10(this, context, this.A0, b);
        boolean z = true;
        x10Var.setForceSkipTouches(true);
        x10Var.setBackgroundColor(0);
        x10Var.G(this.n6 != null ? 553648127 : xrb.v0(xrb.f8, this.A0), false);
        int i = xrb.v8;
        x10Var.H(xrb.v0(i, this.A0), false);
        x10Var.H(xrb.v0(i, this.A0), true);
        x10Var.setCastShadows(false);
        x10Var.setAddToContainer(false);
        x10Var.setClipContent(true);
        if (!this.J0 && (((zm5Var = this.parentLayout) == null || !((ActionBarLayout) zm5Var).b) && ((hl.P1() || this.inBubbleMode) && (!hl.P1() || this.inBubbleMode || (zm5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || zm5Var2 != launchActivity.r0)))) {
            z = false;
        }
        x10Var.setOccupyStatusBar(z);
        if (!this.J0) {
            x10Var.setBackButtonDrawable(new gd0(false));
            x10Var.getBackButton().setTranslationX(hl.M(2.0f));
            ImageView backButton = x10Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, b));
            return x10Var;
        }
        x10Var.setBackButtonDrawable(new gd0(false));
        x10Var.getBackButton().setTranslationX(hl.M(2.0f));
        x10Var.e.setContentDescription(xd6.M0(2131746219, null));
        x10Var.e.setImageResource(R.drawable.outline_header_qr_24);
        x10Var.e.setColorFilter(xrb.v0(i, this.A0), PorterDuff.Mode.SRC_IN);
        x10Var.e.setOnClickListener(new us8(this, (byte) 4));
        return x10Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v283, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v290 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ll0 ll0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        trb trbVar;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        av1 av1Var;
        qz3 qz3Var;
        xrb.X(context);
        ?? r0 = 0;
        xrb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof cv1) && (av1Var = ((cv1) lastFragment).Da) != null && (qz3Var = av1Var.f) != null) {
            if (qz3Var != null) {
                TLRPC.ChatTheme chatTheme = qz3Var.d;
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
        this.Q1 = c2();
        this.actionBar.setActionBarMenuOnItemClick(new ru8(this, context));
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.L0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new tu8(this, context);
        xmc xmcVar = new xmc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ll0 ll0Var2 = this.R6;
        ll0Var2.e(xmcVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        byte b = 19;
        int i4 = 2;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new d51[2];
            int i5 = 0;
            while (i5 < i4) {
                xu8 xu8Var = new xu8(context);
                jl0 b2 = getBaseSimpleGlass().c.b(xu8Var, new cl0(xrb.d6, this.A0));
                b2.r(hl.M(8.0f));
                b2.s(hl.M(22.0f));
                xu8Var.setBackground(b2);
                this.z5[i5] = new FrameLayout(context);
                this.C5[i5] = new d51(context, this.A0);
                this.C5[i5].setRoundRadius(hl.M(19.0f));
                this.C5[i5].setUseWrapContent(true);
                this.C5[i5].setPadding(hl.M(16.0f), r0, hl.M(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new gn2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) xd6.L0(2131744458));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new gn2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) xd6.L0(2131744453));
                    this.C5[i5].h(this.A5, r0);
                } else {
                    this.C5[i5].h(xd6.L0(2131744132), r0);
                }
                xu8Var.setOnClickListener(new w0(this, i5, b));
                c3f.b(xu8Var, 0.02f, 1.2f);
                this.C5[i5].setStateListAnimator(null);
                xu8Var.addView(this.C5[i5], rwe.e(-2, -1, 17));
                this.z5[i5].addView(xu8Var, rwe.e(-2, 60, 1));
                this.y5.addView(this.z5[i5], rwe.e(-1, -1, 87));
                if (i5 == 1 || !getMessagesController().k5()) {
                    o3(this.z5[i5], 1.0f);
                }
                i5++;
                r0 = 0;
                i4 = 2;
                b = 19;
            }
        }
        TLRPC.ChatFull chatFull2 = this.v2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.D2;
        if (this.x1) {
            ll0Var = ll0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            ll0Var = ll0Var2;
            i = 14;
        } else if (this.r1) {
            ll0Var = ll0Var2;
            i = 10;
        } else {
            ll0Var = ll0Var2;
            i = arrayList != null ? 7 : -1;
        }
        N1(context);
        ll0 ll0Var3 = ll0Var;
        qma qmaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        vu8 vu8Var2 = new vu8(this, context, j2, qmaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.A0, getBaseSimpleGlass().c);
        this.O = vu8Var2;
        vu8Var2.setLayoutParams(new gb9(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new iy8(context);
            yv8 yv8Var = new yv8(context);
            this.d0 = yv8Var;
            this.c0.setTrailingView(yv8Var);
            fw8 fw8Var = this.O5;
            if (fw8Var != null) {
                this.c0.setGlassFactory(fw8Var.c);
            }
            this.d0.setOnClickListener(new us8(this, (byte) 2));
            this.c0.setColor(this.n6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new us8(this, b4));
            this.a0 = new ps8(context, hl.M(74.0f));
            m3();
            r13 = 0;
            a4(false);
            this.a0.setOnActionClickListener(new qs8(this, b3));
        } else {
            r13 = 0;
        }
        jpa u = this.simpleActionBar.u();
        if (this.e1 == getUserConfig().n && !this.s1 && wv2.r(this.currentAccount).v(7) == null) {
            wv2.r(this.currentAccount).C();
        }
        if (this.r0 != null && !this.s1) {
            kpa a = u.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new q10(this, (byte) 19));
            this.U0 = a;
            a.setContentDescription(xd6.L0(2131745479));
            this.U0.setSearchFieldHint(xd6.L0(2131745479));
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
        kpa a2 = u.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(xd6.L0(2131743258));
        if (this.f1 != 0) {
            this.Q0 = u.a(15, R.drawable.msg_voicechat2);
            boolean W = gd2.W(this.F2);
            kpa kpaVar = this.Q0;
            if (W) {
                kpaVar.setContentDescription(xd6.L0(2131743091));
            } else {
                kpaVar.setContentDescription(xd6.L0(2131742950));
            }
        } else {
            kpa a3 = u.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(xd6.L0(2131752607));
        }
        if (this.s1) {
            kpa a4 = u.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(xd6.L0(2131751292));
        } else {
            kpa a5 = u.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(xd6.L0(2131751292));
        }
        kpa a6 = u.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new zh4((Object) this, (byte) 28));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        vsb.s(imageView, xrb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        hl.R3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, rwe.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(xd6.L0(2131754834));
        this.T0.L(ll0Var3, cyd.h(this.resourceProvider));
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
        K1(r13);
        this.d = new lv8(this, context);
        this.e = new uv8(this, context);
        rb0 rb0Var = new rb0();
        this.q0 = rb0Var;
        rb0Var.p = 2.3809524f;
        rb0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        tu8 tu8Var = (tu8) this.fragmentView;
        this.s5 = tu8Var;
        tu8Var.setClipChildren(r13);
        nt8 nt8Var = new nt8(this, context, this.A0);
        this.a = nt8Var;
        nt8Var.setLegacySections(r13);
        this.a.u1();
        nt8 nt8Var2 = this.a;
        nt8Var2.getClass();
        nt8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.m);
        nt8 nt8Var3 = this.a;
        int i6 = xrb.a7;
        vsb.h(i6, this.A0, nt8Var3);
        this.a.setVerticalScrollBarEnabled(r13);
        klc klcVar = new klc(this.a, (ViewGroup) this.fragmentView, new je5(this, (byte) 1));
        klcVar.h = true;
        ot8 ot8Var = new ot8(this);
        this.a.setItemAnimator(ot8Var);
        ot8Var.e = (short) 320;
        ot8Var.d = (short) 320;
        ot8Var.c = (short) 320;
        ot8Var.m = r13;
        ot8Var.C = r13;
        v43 v43Var = v43.h;
        ot8Var.o(v43Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        pt8 pt8Var = new pt8(this);
        this.c = pt8Var;
        pt8Var.i1(1);
        pt8 pt8Var2 = this.c;
        pt8Var2.r = r13;
        this.a.setLayoutManager(pt8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, rwe.e(-1, -1, 51));
        this.a.setOnItemClickListener(new ps0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new st8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            e4();
            H();
            this.t6 = true;
            this.r6 = this.N4;
            this.s6 = r13;
        }
        if (this.U0 != null) {
            ra9 ra9Var = new ra9(context);
            this.b = ra9Var;
            ra9Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new e76(1, r13));
            vsb.H(this.b, xrb.e8, this.A0);
            this.b.setAdapter(this.e);
            trbVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            vsb.h(xrb.d6, this.A0, this.b);
            frameLayout.addView(this.b, rwe.e(-1, -1, 51));
            this.b.setOnItemClickListener(new di4(this, (byte) 26));
            this.b.setOnItemLongClickListener(new qs8(this, (byte) 5));
            this.b.setOnScrollListener(new tt8(this, r13));
            this.b.s1(1, true);
            u6b u6bVar = new u6b(context);
            this.P = u6bVar;
            u6bVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.G();
        } else {
            trbVar = null;
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ef7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new bt8(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, hl.n);
            frameLayout.addView(b6Var, rwe.a(-1.0f, (hl.n / hl.p) + 51.0f, 83));
            b6Var.setOnClickListener(new yx5(this, M0, (byte) 28));
            TextView textView = new TextView(context);
            vsb.X(textView, xrb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(hl.o());
            textView.setText(xd6.L0(2131753713));
            b6Var.addView(textView, rwe.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, c2(), r13, hl.M(48.0f));
            this.a.setBottomGlowOffset(hl.M(48.0f));
        } else {
            this.a.setPadding(r13, c2(), r13, r13);
        }
        xv8 xv8Var = new xv8(this, context);
        this.d1 = xv8Var;
        xv8Var.a(this.n6, r13);
        this.d1.setBackgroundColor(getThemedColor(i6));
        frameLayout.addView(this.d1);
        zm zmVar = new zm(context);
        this.e0 = zmVar;
        zmVar.setPivotX(hl.M(30.0f));
        this.e0.setPivotY(hl.M(30.0f));
        this.Y = new i46((byte) 16, context, this);
        this.Z = new st((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(hl.M(11.0f));
        hl.R3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, rwe.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        zx8 zx8Var = new zx8(context);
        this.u0 = zx8Var;
        zx8Var.addView(this.Y, rwe.e(100, 100, 51));
        this.Z.addView(this.u0, rwe.c(-1.0f, -1));
        wt8 wt8Var = new wt8(context);
        this.f0 = wt8Var;
        wt8Var.v(W1());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(l2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, rwe.c(-1.0f, -1));
        this.f0.setOnClickListener(new us8(this, (byte) 9));
        this.f0.setHasStories(M2());
        this.f0.setOnLongClickListener(new ys(this, (byte) 11));
        xd5 xd5Var = new xd5(this, context);
        this.h0 = xd5Var;
        xd5Var.setSize(hl.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, rwe.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(5.0f), hl.M(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        owb owbVar = new owb(context, trbVar);
        this.m0 = owbVar;
        imageView4.setImageDrawable(owbVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, rwe.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new tk0());
        frameLayout.addView(this.j0, rwe.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        vsb.s(this.k0, xrb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, rwe.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, rwe.e(20, 20, 51));
        g4();
        B3(r13, r13);
        xt8 xt8Var = this.o0;
        if (xt8Var != null) {
            xt8Var.K();
        }
        lw8 lw8Var = this.n0;
        if (lw8Var != null) {
            lw8Var.c();
        }
        this.N = new mv8(this, context);
        lw8 lw8Var2 = new lw8(context);
        this.n0 = lw8Var2;
        lw8Var2.setSize(W1());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        nt8 nt8Var4 = this.a;
        wt8 wt8Var2 = this.f0;
        getClassGuid();
        int i7 = i2;
        this.o0 = new xt8(this, context, j3, aVar, nt8Var4, wt8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, rwe.c(138.0f, -1));
        this.Z.addView(this.N);
        ps8 ps8Var = this.a0;
        if (ps8Var != null) {
            this.Z.addView(ps8Var, rwe.c(-1.0f, -1));
        }
        iy8 iy8Var = this.c0;
        if (iy8Var != null) {
            this.Z.addView(iy8Var, rwe.c(-1.0f, -1));
            this.Z.addView(this.d0, rwe.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        nv8 nv8Var = new nv8(this, context);
        this.p0 = nv8Var;
        this.Z.addView(nv8Var, rwe.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ps1 ps1Var = new ps1((byte) 3, context, this);
        this.f = ps1Var;
        ps1Var.setTextColor(getThemedColor(xrb.mi));
        this.f.setPadding(r13, hl.M(6.0f), r13, hl.M(4.0f));
        this.f.setTextSizePx(hl.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(hl.o());
        this.f.setLeftDrawableTopPadding(-hl.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, rwe.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        yt8 yt8Var = new yt8(this, context);
        this.r = yt8Var;
        yt8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(z1(getThemedColor(xrb.B8), null));
        this.r.setTextSizePx(hl.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(hl.M(8.0f));
        this.r.setPivotY(hl.M(8.0f));
        this.r.setPadding(hl.M(4.0f), hl.M(2.0f), hl.M(4.0f), hl.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, rwe.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        H1();
        this.Z.addView(this.e0);
        eza ezaVar = new eza(context);
        this.T = ezaVar;
        ezaVar.setLayoutParams(rwe.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        I1();
        this.T.setDelegate(new qs8(this, (byte) 7));
        this.T.setOnClickListener(new us8(this, (byte) 10));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        this.v0 = new zt8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        h4(r13);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        wt8 wt8Var3 = this.f0;
        if (wt8Var3 != null) {
            wt8Var3.setHasStories(M2());
        }
        this.Z.addView(this.v0, rwe.c(-1.0f, -1));
        vx8 vx8Var = new vx8(context, this.currentAccount, a(), this.Y);
        this.w0 = vx8Var;
        this.Z.addView(vx8Var, (int) r13, rwe.c(-1.0f, -1));
        d4(true);
        s59 s59Var = new s59(context);
        this.s = s59Var;
        if (this.a0 != null) {
            s59Var.setVisibility(8);
        }
        m4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(xd6.L0(2131743199));
        } else if (this.r0 != null) {
            this.V = new p59(R.raw.camera_outline, hl.M(56.0f), hl.M(56.0f), false, null);
            this.W = new p59(R.raw.camera_outline, hl.M(42.0f), hl.M(42.0f), false, null);
            ps8 ps8Var2 = this.a0;
            if (ps8Var2 != null) {
                ps8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                ps8 ps8Var3 = this.a0;
                if (ps8Var3.G) {
                    ps8Var3.G = r13;
                    ps8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(xd6.L0(2131754901));
                this.s.setPadding(hl.M(2.0f), r13, r13, hl.M(2.0f));
            }
        } else {
            ps8 ps8Var4 = this.a0;
            if (ps8Var4 != 0) {
                ps8Var4.o(r13, true);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(xd6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, rwe.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new us8(this, (byte) 11));
        N2(r13);
        if (i7 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r13));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new tt8(this, (byte) 1));
        UndoView undoView = new UndoView(context, null, r13, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new dt8(this, (byte) 3));
        this.k2.setInterpolator(v43Var);
        this.k2.addListener(new au8(this, r13));
        e4();
        U();
        ni5 ni5Var = new ni5(getContext(), 3);
        ni5Var.q(true);
        ni5Var.h = hl.M(310.0f);
        ni5Var.d = 2300L;
        ni5Var.U = true;
        ni5Var.e = true;
        ni5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ni5Var.v0 = hl.M(4.0f);
        this.X = ni5Var;
        ni5Var.setPadding(hl.M(8.0f), r13, hl.M(8.0f), r13);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, rwe.e(-1, lq7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        bu8 bu8Var = new bu8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = bu8Var;
        bu8Var.E = new du8(this, (byte) r13);
        this.o0.setPinchToZoomHelper(bu8Var);
        this.y0.setAlpha(r13);
        this.z0.setColor(getThemedColor(xrb.i6));
        j4();
        eu8 eu8Var = new eu8(r13, context, this);
        this.U = eu8Var;
        int i8 = xrb.d6;
        eu8Var.setForeground(new ColorDrawable(fn2.o(getThemedColor(i8), 100)));
        this.U.setFocusable((boolean) r13);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new us8(this, r13));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(true);
        this.s5.addView(this.U, rwe.c(-1.0f, -1));
        M1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, rwe.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        ps8 ps8Var5 = this.a0;
        if (ps8Var5 != null && ps8Var5.k()) {
            ImageView imageView8 = new ImageView(context);
            this.P0 = imageView8;
            imageView8.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(hl.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? hl.m : r13;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E5 = frameLayout2;
        vsb.h(i8, this.A0, frameLayout2);
        View view = new View(context);
        vsb.h(xrb.d7, this.A0, view);
        this.E5.addView(view, rwe.d(-1, 1.0f / hl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new d51(context, this.A0);
        this.F5.h(xd6.L0(2131745666), r13);
        this.E5.addView(this.F5, rwe.d(-1, 48.0f, lq7.D1, 10.0f, (1.0f / hl.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new us8(this, (byte) 1));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(hl.M(69.0f));
        this.s5.addView(this.E5, rwe.e(-1, -2, i3));
        this.S6 = new dg0(this, klcVar, (byte) 8);
        A3();
        View view2 = this.fragmentView;
        qs8 qs8Var = new qs8(this, (byte) 3);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view2, qs8Var);
        return this.fragmentView;
    }

    @Override // nla
    public final ra9 d() {
        return this.a;
    }

    public final int d2() {
        return W1() == 0 ? hl.M(168.0f) : hl.M(152.0f);
    }

    public final void d3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        hu8 hu8Var = new hu8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        hu8Var.Y0 = new iu8(this, i, chatParticipant, z, zArr);
        presentFragment(hu8Var);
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
    public final void d4(boolean z) {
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
        mp5 m;
        mp5 m2;
        mp5 C;
        View m3;
        TLRPC.Chat chat;
        mp5 mp5Var;
        int i;
        TLRPC.VideoSize videoSize;
        hhc hhcVar;
        TLRPC.User user;
        mp5 mp5Var2;
        mp5 mp5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        cpa cpaVar;
        vv8 vv8Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        nz1 nz1Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        mp5 mp5Var4;
        gk3 gk3Var;
        xi3 xi3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        zm5 zm5Var = this.parentLayout;
        if (zm5Var == null || zm5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof nz1 ? obj2 : null;
            if (obj2 instanceof ol6) {
                obj2 = ((ol6) obj2).N;
            }
            if ((obj2 instanceof gk3) && (xi3Var = (gk3Var = (gk3) obj2).H3) != null) {
                ej3 ej3Var = xi3Var.a;
                if (tn8.A(ej3Var)) {
                    this.l5 = gk3Var;
                    obj = ej3Var;
                }
            }
        }
        if (obj instanceof cv1) {
            cv1 cv1Var = (cv1) obj;
            if (cv1Var.p1 != null && cv1Var.g4 == 8) {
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
                    ue7 ue7Var = this.n6;
                    ue7 a = ue7.a(emojiStatus);
                    this.n6 = a;
                    if (a == null) {
                        int n = jfc.n(X1);
                        ve7 ve7Var = ef7.s1(this.currentAccount).G3;
                        a = ve7Var == null ? null : ve7Var.d(n);
                        this.n6 = a;
                    }
                    if (ue7Var != a) {
                        l4();
                    }
                    xv8 xv8Var = this.d1;
                    if (xv8Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        xv8Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : jfc.m(X1), z11);
                    }
                    eza ezaVar = this.T;
                    if (ezaVar != null) {
                        ezaVar.b.a(this.n6);
                        ezaVar.invalidate();
                    }
                    r3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    mp5 m4 = mp5.m(wec.t0, 0, X1);
                    mp5 m5 = mp5.m(wec.t0, 1, X1);
                    mp5 m6 = mp5.m(wec.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = zc4.S((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            hhcVar = new hhc(videoSize, X1.premium, 2);
                            mp5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(hhcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(hhcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        mp5Var3 = m5;
                                        wt8 wt8Var = this.f0;
                                        wt8Var.a.Y(C2, "g", m4, "100_100", mp5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        mp5Var2 = m4;
                                        wt8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        wt8 wt8Var2 = this.f0;
                                        user = X1;
                                        mp5Var3 = m5;
                                        wt8Var2.a.Y(m6, "avatar", m4, "50_50", mp5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        wt8Var2.f();
                                        mp5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (mp5Var3 == null ? i2 == -1 : i2 != -1) {
                                        Y3(false, false);
                                        N2(true);
                                    }
                                    if (mp5Var2 != null || ((mp5Var4 = this.C0) != null && mp5Var2.s == mp5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = mp5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().W(mp5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = jfc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = xd6.M0(2131743263, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = xd6.M0(2131745281, null);
                                        } else if (ef7.K2(user2)) {
                                            str = xd6.M0(2131743970, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? xd6.H(',', "BotUsers", i3) : jfc.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = xd6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            yt8 yt8Var = this.r;
                                            z5 = z12;
                                            if (yt8Var != null) {
                                                z5 = z12;
                                                if (!this.X5) {
                                                    int i4 = (zArr[0] && this.n6 == null) ? xrb.si : xrb.B8;
                                                    yt8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(z1(xrb.v0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = bw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((cv1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            cpaVar = this.simpleActionBar;
                                            if (cpaVar != null) {
                                                cpaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(hl.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            yt8 yt8Var2 = this.r;
                                            if (z5) {
                                                vv8Var = null;
                                            } else {
                                                if (this.F6 == null) {
                                                    vv8 vv8Var2 = new vv8(xd6.M0(2131744539, null));
                                                    this.F6 = vv8Var2;
                                                    vv8Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / c2()) * 255.0f));
                                                    this.F6.a(fn2.f(this.l2, xrb.p1(0.5f, xrb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                vv8Var = this.F6;
                                            }
                                            yt8Var2.i(vv8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new us8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = xrb.l4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                ps1 ps1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.L == null) {
                                                    px9 px9Var = new px9(i5);
                                                    this.L = px9Var;
                                                    px9Var.b(xrb.v0(xrb.h8, this.A0));
                                                }
                                                ps1Var.j(this.L);
                                                this.n = xd6.M0(2131745582, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                ps1 ps1Var2 = this.f;
                                                if (z13) {
                                                    ps1Var2.j(m2());
                                                    this.n = xd6.M0(2131754734, null);
                                                } else {
                                                    ps1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!ef7.K2(user2) || ig3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = ef7.F2(user2);
                                                ps1 ps1Var3 = this.f;
                                                if (F2) {
                                                    ps1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ps1Var3.i(a2(null, true));
                                                    this.h = xd6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(a2(emojiStatus, true));
                                                this.h = xd6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.E2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = Y1(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (ef7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new us8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (ef7.F2(user2)) {
                                                    ps1 ps1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    ps1Var4.setRightDrawableOnClick(new cg((Object) this, (Object) emojiStatus, (Object) user4, (Object) ps1Var4, (byte) 14));
                                                }
                                            }
                                            if (this.e1 != wec.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = xd6.M0(2131747545, null);
                                                    } else {
                                                        str2 = null;
                                                        str = xd6.M0(2131744822, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.z6 = xd6.M0(2131750799, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) xd6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751644 : 2131751645, null));
                                                spannableStringBuilder.setSpan(new aq3(), str.length() + 1, str.length() + 2, 0);
                                                this.z6 = spannableStringBuilder;
                                            }
                                            this.y6 = str;
                                            c4();
                                            nz1Var = this.m5;
                                            if (nz1Var != null) {
                                                nz1Var.r();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (jfc.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = zc4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(mp5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, wec.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? xd6.M0(2131747545, null) : xd6.M0(2131744822, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = bw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    cpaVar = this.simpleActionBar;
                                    if (cpaVar != null) {
                                    }
                                    this.r.setDrawablePadding(hl.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    yt8 yt8Var22 = this.r;
                                    if (z5) {
                                    }
                                    yt8Var22.i(vv8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new us8(this, (byte) 5) : null);
                                    if (this.E2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    ps1 ps1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.L == null) {
                                    }
                                    ps1Var5.j(this.L);
                                    this.n = xd6.M0(2131745582, null);
                                    if (ef7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = ef7.F2(user2);
                                    ps1 ps1Var32 = this.f;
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
                                    if (this.e1 != wec.h(this.currentAccount).n) {
                                    }
                                    this.y6 = str;
                                    c4();
                                    nz1Var = this.m5;
                                    if (nz1Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = X1;
                            mp5Var2 = m4;
                            mp5Var3 = m5;
                            int i22 = this.P2;
                            if (mp5Var3 == null) {
                                Y3(false, false);
                                N2(true);
                                if (mp5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = jfc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = bw3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                cpaVar = this.simpleActionBar;
                                if (cpaVar != null) {
                                }
                                this.r.setDrawablePadding(hl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                yt8 yt8Var222 = this.r;
                                if (z5) {
                                }
                                yt8Var222.i(vv8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new us8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ps1 ps1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ps1Var52.j(this.L);
                                this.n = xd6.M0(2131745582, null);
                                if (ef7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ef7.F2(user2);
                                ps1 ps1Var322 = this.f;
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
                                if (this.e1 != wec.h(this.currentAccount).n) {
                                }
                                this.y6 = str;
                                c4();
                                nz1Var = this.m5;
                                if (nz1Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                Y3(false, false);
                                N2(true);
                                if (mp5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = jfc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = bw3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                cpaVar = this.simpleActionBar;
                                if (cpaVar != null) {
                                }
                                this.r.setDrawablePadding(hl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                yt8 yt8Var2222 = this.r;
                                if (z5) {
                                }
                                yt8Var2222.i(vv8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new us8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ps1 ps1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ps1Var522.j(this.L);
                                this.n = xd6.M0(2131745582, null);
                                if (ef7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ef7.F2(user2);
                                ps1 ps1Var3222 = this.f;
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
                                if (this.e1 != wec.h(this.currentAccount).n) {
                                }
                                this.y6 = str;
                                c4();
                                nz1Var = this.m5;
                                if (nz1Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    hhcVar = null;
                    mp5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    mp5Var2 = m4;
                    mp5Var3 = m5;
                    int i222 = this.P2;
                    if (mp5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    o34 o34Var = this.Y1;
                    if (o34Var != null) {
                        o34Var.i();
                    }
                    ue7 ue7Var2 = this.n6;
                    ue7 a2 = ue7.a(M0.emoji_status);
                    this.n6 = a2;
                    if (a2 == null) {
                        int I = gd2.I(M0);
                        ve7 ve7Var2 = ef7.s1(this.currentAccount).G3;
                        a2 = ve7Var2 == null ? null : ve7Var2.d(I);
                        this.n6 = a2;
                    }
                    if (ue7Var2 != a2) {
                        l4();
                    }
                    xv8 xv8Var2 = this.d1;
                    if (xv8Var2 != null) {
                        xv8Var2.b(gd2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    r3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().h4.f(this.f1, this.g1) : null;
                    if (gd2.T(M0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!gd2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? xd6.M0(2131748525, null).toLowerCase() : gd2.t0(M0) ? xd6.M0(2131752280, null).toLowerCase() : xd6.M0(2131752291, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                xd6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                xd6.a0("TopicProfileStatus", null, 2131743659, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new gn2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                cv1 cv1Var2 = (cv1) obj;
                                boolean z14 = cv1Var2.p1.getSubtitleTextView() instanceof xpa;
                                sq1 sq1Var = cv1Var2.p1;
                                if (z14) {
                                    ((xpa) sq1Var.getSubtitleTextView()).getText();
                                } else if (sq1Var.getSubtitleTextView() instanceof in) {
                                    ((in) cv1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(cv1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (gd2.p0(M0)) {
                                charSequence = xd6.M0(2131752176, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = bw3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                cpa cpaVar2 = this.simpleActionBar;
                                if (cpaVar2 != null) {
                                    cpaVar2.setTitle(charSequence);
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
                                ps1 ps1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.L == null) {
                                    px9 px9Var2 = new px9(i7);
                                    this.L = px9Var2;
                                    px9Var2.b(xrb.v0(xrb.h8, this.A0));
                                }
                                ps1Var6.j(this.L);
                                this.h = xd6.M0(2131745582, null);
                            } else {
                                boolean z15 = M0.verified;
                                ps1 ps1Var7 = this.f;
                                if (z15) {
                                    ps1Var7.j(m2());
                                    this.h = xd6.M0(2131754734, null);
                                } else {
                                    ps1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = ig3.f(M0.emoji_status);
                            ps1 ps1Var8 = this.f;
                            if (f == 0) {
                                ps1Var8.i(a2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (gd2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new us8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new et8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                ps1Var8.i(null);
                            }
                            j = M0.bot_verification_icon;
                            ps1 ps1Var9 = this.f;
                            if (j == 0) {
                                ps1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(Y1(M0.bot_verification_icon));
                            } else {
                                ps1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (gd2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new gn2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) xd6.M0(2131751883, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new aq3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.y6 = G;
                            this.z6 = null;
                            c4();
                            if (this.q1) {
                                yt8 yt8Var3 = this.r;
                                if (z3) {
                                    yt8Var3.setOnClickListener(new us8(this, (byte) 8));
                                } else {
                                    yt8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                N2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                up4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (gd2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = mp5.m(this.currentAccount, 0, u1);
                                m2 = mp5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = mp5.m(this.currentAccount, 0, M0);
                                m2 = mp5.m(this.currentAccount, 1, M0);
                                xt8 xt8Var = this.o0;
                                C = xt8Var != null ? xt8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.z0(0, m3.getTop() - c2(), v43.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((mp5Var = this.C0) == null || m.s != mp5Var.s)) {
                                this.C0 = m;
                                getFileLoader().W(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            xd6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                xd6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = xd6.H(',', "Members", this.v2.participants_count);
                            } else {
                                xd6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = xd6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? xd6.M0(2131748388, null).toLowerCase() : gd2.t0(M0) ? xd6.M0(2131748384, null).toLowerCase() : xd6.M0(2131748387, null).toLowerCase();
                            } else {
                                xd6.G(i8, "Members", new Object[0]);
                                G = xd6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            xd6.G(i, "Members", new Object[0]);
                            xd6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = uv6.o(xd6.H(',', "Members", this.v2.participants_count), ", ", xd6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (gd2.k0(M0)) {
                        G = xd6.M0(2131742379, null);
                    } else if (gd2.l0(M0)) {
                        G = xd6.M0(2131742385, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? xd6.G(i9, "Members", new Object[0]) : uv6.o(xd6.G(i9, "Members", new Object[0]), ", ", xd6.G(this.C2, "OnlineCount", new Object[0]));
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
                    ps1 ps1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.L == null) {
                    }
                    ps1Var62.j(this.L);
                    this.h = xd6.M0(2131745582, null);
                    f = ig3.f(M0.emoji_status);
                    ps1 ps1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    ps1 ps1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (gd2.d0(this.currentAccount, this.i1)) {
                    }
                    this.y6 = G;
                    this.z6 = null;
                    c4();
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
                    this.a.z0(0, m3.getTop() - c2(), v43.h);
                    if (C == null) {
                    }
                    if (this.K2 == null) {
                    }
                    chat = M0;
                    if (m != null) {
                        this.C0 = m;
                        getFileLoader().W(m, chat, null, 0, 1);
                    }
                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                }
                N2(true);
            }
        }
        z2 = false;
        this.v5 = false;
        this.w5 = false;
        str = "";
        if (this.e1 == 0) {
        }
        N2(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        lv8 lv8Var;
        zm5 zm5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        nt8 nt8Var;
        nt8 nt8Var2;
        ba9 ba9Var;
        if (i == lq7.E5 || i == lq7.q3) {
            if (gd2.R(ef7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
                getMessagesController().O1().j(a(), new bm0((byte) 22), false, this.A0);
                return;
            }
            return;
        }
        int i3 = 0;
        r3 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ef7.s5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    d4(true);
                }
                if ((intValue & 1024) == 0 || (nt8Var2 = this.a) == null || (ba9Var = (ba9) nt8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(ba9Var, this.H3);
                return;
            }
            if (this.f1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        Y3(true, false);
                    } else {
                        b4(true);
                    }
                    d4(true);
                }
                if (!objArr2 == true || (nt8Var = this.a) == null) {
                    return;
                }
                int childCount = nt8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof tec) {
                        ((tec) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == lq7.g1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            b4(true);
            d4(false);
            return;
        }
        if (i == lq7.N || i == lq7.b1) {
            K1(true);
            return;
        }
        if (i == lq7.a0) {
            if (this.j1) {
                hl.d3(new er8(this, objArr, (byte) 11));
                return;
            }
            return;
        }
        if (i == lq7.Y) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            Y3(false, false);
            o34 o34Var = this.Y1;
            if (o34Var != null) {
                o34Var.i();
                return;
            }
            return;
        }
        if (i == lq7.g0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                K1(true);
                Y3(false, false);
                return;
            }
            return;
        }
        if (i == lq7.v2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && gd2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = ef7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    vu8 vu8Var = this.O;
                    if (vu8Var != null) {
                        vu8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            K1(false);
                        }
                    }
                    zt8 zt8Var = this.v0;
                    if (zt8Var != null && (chatFull3 = this.v2) != null) {
                        zt8Var.setStories(chatFull3.stories);
                    }
                    vx8 vx8Var = this.w0;
                    if (vx8Var != null) {
                        vx8Var.a();
                    }
                    wt8 wt8Var = this.f0;
                    if (wt8Var != null) {
                        wt8Var.setHasStories(M2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = g11.a;
                        r2 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r2);
                        ps8 ps8Var = this.a0;
                        if (ps8Var != null) {
                            ps8Var.o(3, r2);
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
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                Y3(true, false);
            }
            TLRPC.Chat chat3 = this.F2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                Y3(true, false);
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
                T1();
                xt8 xt8Var = this.o0;
                if (xt8Var != null && !this.q1) {
                    xt8Var.setChatInfo(this.v2);
                }
                Y3(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    K1(true);
                }
                o34 o34Var2 = this.Y1;
                if (o34Var2 != null) {
                    o34Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    Z1(true);
                }
                H3();
                j4();
                zt8 zt8Var2 = this.v0;
                if (zt8Var2 != null && (chatFull = this.v2) != null) {
                    zt8Var2.setStories(chatFull.stories);
                }
                vx8 vx8Var2 = this.w0;
                if (vx8Var2 != null) {
                    vx8Var2.a();
                }
                wt8 wt8Var2 = this.f0;
                if (wt8Var2 != null) {
                    wt8Var2.setHasStories(M2());
                }
                vu8 vu8Var2 = this.O;
                if (vu8Var2 != null) {
                    vu8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == lq7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (zm5Var = this.parentLayout) != null && zm5Var.getFragmentStack().contains(this)) {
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
        if (i == lq7.D0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                Y3(false, false);
                return;
            }
            return;
        }
        if (i == lq7.E0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                eza ezaVar = this.T;
                if (ezaVar != null) {
                    ezaVar.set(userFull.stars_rating);
                }
                zt8 zt8Var3 = this.v0;
                if (zt8Var3 != null) {
                    zt8Var3.setStories(this.w2.stories);
                }
                vx8 vx8Var3 = this.w0;
                if (vx8Var3 != null) {
                    vx8Var3.a();
                }
                wt8 wt8Var3 = this.f0;
                if (wt8Var3 != null) {
                    wt8Var3.setHasStories(M2());
                }
                vu8 vu8Var3 = this.O;
                if (vu8Var3 != null) {
                    vu8Var3.setUserInfo(this.w2);
                }
                if (this.r0 != null) {
                    if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                        this.d.g(this.X2);
                    }
                    if (this.s1) {
                        Y3(false, false);
                    }
                } else {
                    if (this.G1 || this.L0) {
                        this.I1 = true;
                    } else {
                        K1(true);
                    }
                    Y3(false, false);
                    vu8 vu8Var4 = this.O;
                    if (vu8Var4 != null) {
                        vu8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        U();
                        qma qmaVar = this.R;
                        if (qmaVar == null || qmaVar.E) {
                            resumeDelayedFragmentAnimation();
                            N2(true);
                        }
                    }
                }
                H3();
                j4();
                if (this.x2 == null && !r2()) {
                    iw8 iw8Var = new iw8(this.currentAccount);
                    this.x2 = iw8Var;
                    f86 f86Var = new f86(this, (byte) 17);
                    if (iw8Var.c) {
                        f86Var.run();
                    } else {
                        iw8Var.h.add(f86Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!r2()) {
                    zv8 zv8Var = this.z2;
                    zv8 c = zv8.c(this.currentAccount, this.w2, zv8Var);
                    this.z2 = c;
                    this.y2 = c != zv8Var;
                    if (c != null) {
                        f86 f86Var2 = new f86(this, (byte) 18);
                        if (c.b) {
                            f86Var2.run();
                        } else {
                            c.h.add(f86Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean n2 = n2();
                    kpa kpaVar = this.T0;
                    if (n2) {
                        kpaVar.S(44);
                    } else {
                        kpaVar.u(44);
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
        if (i == lq7.k0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                a77 a77Var = (a77) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = a77Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (lv8Var = this.d) != null) {
                        lv8Var.f();
                    }
                }
            }
            return;
        }
        if (i == lq7.l4) {
            nt8 nt8Var3 = this.a;
            if (nt8Var3 != null) {
                nt8Var3.k1();
                return;
            }
            return;
        }
        if (i == lq7.A4) {
            Y3(false, false);
            return;
        }
        if (i == lq7.s1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            e4();
            lv8 lv8Var2 = this.d;
            if (lv8Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                lv8Var2.f();
                return;
            }
            return;
        }
        if (i == lq7.t5) {
            if (this.q1) {
                d4(false);
                return;
            }
            return;
        }
        if (i == lq7.D1) {
            uv8 uv8Var = this.e;
            if (uv8Var != null) {
                uv8Var.c = uv8.H(this);
                this.e.w.clear();
                this.e.J();
                uv8 uv8Var2 = this.e;
                uv8Var2.I(uv8Var2.E);
                return;
            }
            return;
        }
        if (i == lq7.c0) {
            d4(false);
            return;
        }
        if (i == lq7.y5 || i == lq7.I5) {
            wt8 wt8Var4 = this.f0;
            if (wt8Var4 != null) {
                wt8Var4.setHasStories(M2());
                this.f0.setRoundRadiusForExpand((int) hl.S1(l2(), 0.0f, this.l2));
            }
            zt8 zt8Var4 = this.v0;
            if (zt8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    zt8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    zt8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        byte b = 20;
        if (i == lq7.j3) {
            kpa kpaVar2 = this.T0;
            if (kpaVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r2 = false;
                }
                kpaVar2.Q(20, r2);
            }
            K3();
            return;
        }
        if (i == lq7.i5) {
            K3();
            return;
        }
        if (i == lq7.z3) {
            Y3(false, false);
            return;
        }
        if (i == lq7.D3) {
            Y3(false, false);
            return;
        }
        if (i == lq7.E3) {
            Y3(false, false);
            return;
        }
        if (i == lq7.y1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                zm5 zm5Var2 = this.parentLayout;
                if (zm5Var2 == null || zm5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == lq7.g3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            e4();
            U();
            lv8 lv8Var3 = this.d;
            if (lv8Var3 != null) {
                lv8Var3.f();
                return;
            }
            return;
        }
        if (i == lq7.H3) {
            if (((Long) objArr[0]).longValue() != a() || r2()) {
                return;
            }
            if (this.N4 >= 0) {
                vu8 vu8Var5 = this.O;
                if (vu8Var5 != null) {
                    vu8Var5.N1(true);
                    return;
                }
                return;
            }
            e4();
            U();
            lv8 lv8Var4 = this.d;
            if (lv8Var4 != null) {
                lv8Var4.f();
            }
            hl.d3(new f86(this, (byte) 19));
            return;
        }
        if (i == lq7.X3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            e4();
            U();
            nt8 nt8Var4 = this.a;
            if (nt8Var4 != null && nt8Var4.e0()) {
                this.a.post(new f86(this, b));
                return;
            }
            lv8 lv8Var5 = this.d;
            if (lv8Var5 != null) {
                lv8Var5.f();
                return;
            }
            return;
        }
        if (i != lq7.Y3) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        ik6 ik6Var = this.C1;
        if (ik6Var != null && (chatParticipant = (TLRPC.ChatParticipant) ik6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.U4;
            if (i3 >= arrayList2.size()) {
                hl.W3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        cq5 cq5Var = this.r0;
        if (cq5Var == null || !cq5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        cq5 cq5Var = this.r0;
        return (cq5Var == null || dialog != cq5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // nla
    public final TLRPC.Chat e() {
        return this.F2;
    }

    public final float e2() {
        return Math.max(this.G5, this.W5);
    }

    public final void e3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().H3(str.substring(1), this, 0, q1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            gk3 gk3Var = new gk3(null);
            gk3Var.p2 = str;
            presentFragment(gk3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof cv1) {
                finishFragment();
                ((cv1) eVar).a0.L1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0b4e, code lost:
    
        if ((c2() + (r2 + r3)) < r18.a.getMeasuredHeight()) goto L670;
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
    public final void e4() {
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
        nt8 nt8Var;
        ps8 ps8Var;
        iy8 iy8Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        iw8 iw8Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        a4(false);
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
        qma qmaVar = this.R;
        if (qmaVar != null) {
            int[] iArr = qmaVar.c;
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
                    ge7 L0 = ef7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        ge7 L02 = ef7.s1(this.currentAccount).L0(j3);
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
                if (!jfc.D(X1) || this.s1) {
                    String p = jfc.p(X1);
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
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((iw8Var = this.x2) != null && iw8Var.c && iw8Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w2.personal_channel_id));
                        if (M0 != null && (gd2.t0(M0) || !gd2.r0(M0))) {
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
                            this.t2 = tq0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = uo0.b(getContext(), this.currentAccount, this.e1);
                        }
                        tq0 tq0Var = this.t2;
                        boolean z8 = tq0Var != null && tq0Var.d;
                        uo0 uo0Var = this.u2;
                        boolean z9 = uo0Var != null && uo0Var.f;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!hga.d((Activity) getContext(), this.currentAccount, this.e1)) {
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
                        if (userFull14 != null && userFull14.can_view_revenue && kt0.g(this.currentAccount).i(this.e1) > j) {
                            int i29 = this.O2;
                            this.O2 = i29 + 1;
                            this.F4 = i29;
                        }
                        if (kt0.g(this.currentAccount).c(this.e1).amount > j || !kt0.g(this.currentAccount).k(this.e1).a[0].isEmpty()) {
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
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !jfc.C(X1.id)) {
                            int i32 = this.O2;
                            this.O2 = i32 + 1;
                            this.a4 = i32;
                            z2 = true;
                        }
                        if (!this.s1 && this.e5 != 0 && this.f5 < j && gd2.y(13, getMessagesController().M0(Long.valueOf(-this.f5)))) {
                            int i33 = this.O2;
                            this.O2 = i33 + 1;
                            this.X3 = i33;
                            z2 = true;
                        }
                        if (!this.s1 || this.e5 == 0 || wv2.r(this.currentAccount).x(this.e1)) {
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
                        xt8 xt8Var = this.o0;
                        if (xt8Var == null || xt8Var.getRealCount() == 0) {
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
                    if (!getMessagesController().M3()) {
                        int i46 = this.O2;
                        this.O2 = i46 + 1;
                        this.f4 = i46;
                    }
                    if (getMessagesController().i5()) {
                        int i47 = this.O2;
                        this.O2 = i47 + 1;
                        this.g4 = i47;
                    }
                    e1b.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i48 = this.O2;
                    this.O2 = i48 + 1;
                    this.h4 = i48;
                    if (!getMessagesController().M3()) {
                        int i49 = this.O2;
                        this.O2 = i49 + 1;
                        this.i4 = i49;
                    }
                    if (!getMessagesController().N3()) {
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
                    boolean z10 = g11.a;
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
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || gd2.t0(this.F2)) {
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
                    if (gd2.t0(this.F2)) {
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
                if (gd2.T(chat)) {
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
                            if ((chatFull9.can_view_stars_revenue && (kt0.g(this.currentAccount).c(-this.f1).amount > 0 || !kt0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull4 = this.v2) != null && chatFull4.can_view_revenue && kt0.g(this.currentAccount).i(-this.f1) > 0)) {
                                int i78 = this.O2;
                                this.O2 = i78 + 1;
                                this.G4 = i78;
                            }
                            int i79 = this.O2;
                            this.D4 = i79;
                            this.O2 = i79 + 2;
                            this.H4 = i79 + 1;
                        }
                        if (gd2.T(this.F2)) {
                            TLRPC.ChatFull chatFull10 = this.v2;
                            if (chatFull10 != null) {
                                if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!gd2.r0(this.F2) && gd2.w(3, this.F2) && this.v2.participants_hidden) {
                                        int i80 = this.O2;
                                        this.z4 = i80;
                                        this.O2 = i80 + 2;
                                        this.K4 = i80 + 1;
                                    }
                                    vu8 vu8Var = this.O;
                                    if (vu8Var != null) {
                                        vu8Var.C1();
                                    }
                                } else {
                                    if (gd2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                        vu8 vu8Var2 = this.O;
                                        if (vu8Var2 != null) {
                                            vu8Var2.h1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        vu8 vu8Var3 = this.O;
                                        if (vu8Var3 != null) {
                                            vu8Var3.h1(this.D2, this.v2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!gd2.r0(this.F2) && gd2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.O2;
                                    this.z4 = i85;
                                    this.O2 = i85 + 2;
                                    this.K4 = i85 + 1;
                                }
                                vu8 vu8Var4 = this.O;
                                if (vu8Var4 != null) {
                                    vu8Var4.C1();
                                }
                            } else {
                                if (!gd2.r0(this.F2) && gd2.w(3, this.F2) && this.v2.participants_count < getMessagesController().Q2) {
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
                                    vu8 vu8Var5 = this.O;
                                    if (vu8Var5 != null) {
                                        vu8Var5.h1(null, null);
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
                                    long j4 = ef7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        ps8 ps8Var2 = this.a0;
                                        if (ps8Var2 == null || !ps8Var2.f()) {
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
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.O2) {
                                            i2 = this.F0;
                                            if (i2 != 0) {
                                            }
                                            nt8Var = this.a;
                                            if (nt8Var != null) {
                                                nt8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            ps8Var = this.a0;
                                            if (ps8Var != null) {
                                                ps8Var.o(7, z4);
                                            }
                                            iy8Var = this.c0;
                                            if (iy8Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    iy8Var.setMusicDocument(userFull15.saved_music);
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
                                        nt8Var = this.a;
                                        if (nt8Var != null) {
                                        }
                                        ps8Var = this.a0;
                                        if (ps8Var != null) {
                                        }
                                        iy8Var = this.c0;
                                        if (iy8Var != null) {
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
                            nt8Var = this.a;
                            if (nt8Var != null) {
                            }
                            ps8Var = this.a0;
                            if (ps8Var != null) {
                            }
                            iy8Var = this.c0;
                            if (iy8Var != null) {
                            }
                        }
                        this.D0 = 0;
                        nt8Var = this.a;
                        if (nt8Var != null) {
                        }
                        ps8Var = this.a0;
                        if (ps8Var != null) {
                        }
                        iy8Var = this.c0;
                        if (iy8Var != null) {
                        }
                    }
                }
                TLRPC.ChatFull chatFull11 = this.v2;
                if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (kt0.g(this.currentAccount).c(-this.f1).amount > 0 || !kt0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull = this.v2) != null && chatFull.can_view_revenue && kt0.g(this.currentAccount).i(-this.f1) > 0)) {
                    int i94 = this.O2;
                    this.G4 = i94;
                    this.O2 = i94 + 2;
                    this.H4 = i94 + 1;
                }
                if (gd2.T(this.F2)) {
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
                nt8Var = this.a;
                if (nt8Var != null) {
                }
                ps8Var = this.a0;
                if (ps8Var != null) {
                }
                iy8Var = this.c0;
                if (iy8Var != null) {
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
            nt8Var = this.a;
            if (nt8Var != null) {
            }
            ps8Var = this.a0;
            if (ps8Var != null) {
            }
            iy8Var = this.c0;
            if (iy8Var != null) {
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
        nt8Var = this.a;
        if (nt8Var != null) {
        }
        ps8Var = this.a0;
        if (ps8Var != null) {
        }
        iy8Var = this.c0;
        if (iy8Var != null) {
        }
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    public final float f2(float f, float f2) {
        this.B6 = f;
        this.D6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        eza ezaVar = this.T;
        return Math.max(0.0f, (k2() + this.u5) * l) + se4.A(1.0f, l, f2 * (ezaVar != null ? ezaVar.getVisibilityFactor() : 0.0f), f);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f3(float f, float f2, int i, View view) {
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
                if (this.f1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || gd2.t0(M0))) {
                    K = gd2.K(M0, false);
                    b = ig3.b(K, M0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            K = jfc.p(X1);
            if (X1 != null && K != null) {
                b = ig3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (gd2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().N2);
                        sb2.append("/");
                        sb2.append(gd2.K(M02, false));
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
                    ju8 ju8Var = new ju8(this, getParentActivity(), sb, sb);
                    showDialog(ju8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new yq8(this, b, ju8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!R1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new bo7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        e31.b0(this).i(xd6.M0(2131743312, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.I3) {
            if (i == this.H3 || i == this.U2) {
                if (!R1(i, view3)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                    if (X12 != null && (str = X12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 3;
                        if (i == this.H3 && X12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = X12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new yq8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        jw5 K2 = jw5.K(this, view3);
                        K2.Z(this.a.Y0(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, xd6.M0(2131752573, null), new ss8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, xd6.M0(2131743255, null), new ss8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, xd6.M0(2131752607, null), new ss8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, xd6.M0(2131751724, null), new ss8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new xbc(hl.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new kp4(xrb.I6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, hl.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = xrb.I5;
                                vsb.R(textView, xrb.Y(xrb.v0(i3, this.A0), 0, 6), null, vsb.M(i3), this.A0);
                                textView.setOnClickListener(new x00(b5));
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
                    if (!R1(i, view3)) {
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
                            boolean r = ef7.s1(this.currentAccount).j4.r();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String H0 = p7c.H0();
                            rt rtVar = new rt(this, view3, str6, i, zArr, strArr, H0);
                            if (zArr[0]) {
                                uve.b(str6, new pw1(this, strArr, zArr, H0, r, rtVar), new o28((Object) rtVar, (byte) 17), false);
                                return true;
                            }
                            rtVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.P3 || i == this.Q3) && getParentActivity() != null && (userFull2 = this.w2) != null) {
                if (i != this.P3) {
                    if (i == this.Q3 && !R1(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.w2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                            c0Var.U = new Path();
                            c0Var.setFitItems(true);
                            r7.c(false, false, c0Var, R.drawable.msg_copy, xd6.M0(2131751724, null), false, this.A0).setOnClickListener(new jf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            m8 m8Var = new m8(c0Var, -2, -2);
                            m8Var.e = true;
                            m8Var.c = (short) 220;
                            m8Var.setOutsideTouchable(true);
                            m8Var.setClippingEnabled(true);
                            m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            m8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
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
                            if (hl.P1()) {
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
                    str2 = yw7.j0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    r7.c(false, false, c0Var2, R.drawable.msg_copy, xd6.M0(2131751724, null), false, this.A0).setOnClickListener(new jf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    m8 m8Var2 = new m8(c0Var2, -2, -2);
                    m8Var2.e = true;
                    m8Var2.c = (short) 220;
                    m8Var2.setOutsideTouchable(true);
                    m8Var2.setClippingEnabled(true);
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    m8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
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
                    if (hl.P1() && (view2 = this.parentLayout.getView()) != null) {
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

    public final void f4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.U0.getSearchContainer().setVisibility(z ? 0 : 8);
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.setActive(!z);
        }
        this.actionBar.C(z);
        this.Y.setVisibility(i);
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            zt8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        kpa kpaVar = this.T0;
        if (kpaVar != null) {
            kpaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        zt8 zt8Var2 = this.v0;
        if (zt8Var2 != null) {
            zt8Var2.setAlpha(1.0f);
        }
        vx8 vx8Var2 = this.w0;
        if (vx8Var2 != null) {
            vx8Var2.setAlpha(1.0f);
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

    @Override // nla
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
                    if (gd2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = gd2.w(4, this.F2);
                        z10 = gd2.w(25, this.F2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && gd2.h(this.F2)) {
                            z10 = true;
                        }
                        z8 = gd2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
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
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (gd2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.F2;
                        z9 = chat3.creator;
                        z10 = (gd2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && gd2.h(this.F2));
                        chat = this.F2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (gd2.h(chat) || (z6 && gd2.w(25, this.F2))) {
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
                    rs8 rs8Var = new rs8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable Y0 = view.getParent() instanceof ra9 ? ((ra9) view.getParent()).Y0(view, false) : null;
                    jw5 K = jw5.K(this, view);
                    K.Z(Y0);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, xd6.M0(2131745321, null), new ss8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, xd6.M0(z6 ? 2131751259 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751232, null), new r07(this, X1, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, xd6.M0(z15 ? 2131751261 : 2131745267, null), new hk8(rs8Var, (byte) 6), z9);
                    K.l(R.drawable.msg_permissions, xd6.M0(2131752513, null), new fs7(this, channelParticipant2, chatParticipant, X1, rs8Var, (byte) 10), z11);
                    K.m(R.drawable.msg_remove, new er8(this, chatParticipant, (byte) 5), xd6.M0(2131748801, null), z12, true);
                    K.d0 = lq7.T2;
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

    public final float g2(float f) {
        this.E6 = f;
        byte b = this.J1;
        return se4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * hl.M(3.0f) : 0.0f, f);
    }

    public final void g3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            h3(C1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0));
        } else {
            this.f2 = this.g6;
            this.h2 = this.h6;
        }
    }

    public final void g4() {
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

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        t00 t00Var = new t00(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            arrayList.addAll(vu8Var.getThemeDescriptions());
        }
        arrayList.add(new xsb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        arrayList.add(new xsb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (wsb) null, xrb.d8));
        arrayList.add(new xsb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ni));
        arrayList.add(new xsb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.oi));
        arrayList.add(new xsb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pi));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.x6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.o6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.u6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.v6));
        arrayList.add(new xsb(this.a, 0, new Class[]{zfa.class}, new String[]{"detailTextView"}, (Drawable[]) null, (wsb) null, xrb.z6));
        int i = xrb.Ji;
        arrayList.add(new xsb(this.a, 0, new Class[]{zfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.Fi;
        arrayList.add(new xsb(this.a, 131072, new Class[]{zfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.Hi;
        arrayList.add(new xsb(this.a, 196608, new Class[]{zfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.a, 0, new Class[]{zfa.class}, new String[]{"noButton"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.a, 131072, new Class[]{zfa.class}, new String[]{"noButton"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.a, 196608, new Class[]{zfa.class}, new String[]{"noButton"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.a, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t00Var, xrb.n6));
        boolean z = this.X5;
        ps1 ps1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new xsb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (wsb) null, xrb.Fj));
            arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (wsb) null, xrb.d6));
            return arrayList;
        }
        arrayList.add(new xsb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (wsb) null, xrb.ri));
        arrayList.add(new xsb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (wsb) null, xrb.qi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return xrb.v0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        trb trbVar = this.A0;
        Drawable drawable = trbVar != null ? trbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final p43 h2() {
        p43 p43Var = this.K;
        if (p43Var != null) {
            return p43Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(xrb.v0(xrb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
        p43 p43Var2 = new p43(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = p43Var2;
        return p43Var2;
    }

    public final void h3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - c2()) / ((this.a.getMeasuredWidth() - f2) - d2())));
        float O = ((hl.O(8.0f) + (hl.M(42.0f) * ((this.Q1 >= ((float) c2()) || max >= 0.33f) ? hl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : b00.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (jl9.u(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? hl.m : 0) - (hl.p * 21.0f))));
        this.f2 = (hl.M(7.0f) * f) + hl.M(1.3f) + O;
        this.h2 = (((float) Math.floor(hl.p * 11.0f)) * f) + O + hl.M(24.0f);
    }

    public final void h4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? hl.m : 0.0f;
        int M = hl.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            float z2 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z3 = Math.abs(right - zt8Var.g0) > 0.1f || Math.abs(menuPillLeft - zt8Var.h0) > 0.1f || Math.abs(z2 - zt8Var.i0) > 0.1f;
            zt8Var.g0 = right;
            zt8Var.h0 = menuPillLeft;
            if (z) {
                zt8Var.n0.e(true, menuPillLeft);
            }
            zt8Var.i0 = z2;
            if (z3) {
                zt8Var.invalidate();
            }
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            float z4 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
            int d2 = d2();
            boolean z5 = Math.abs(right - vx8Var.r) > 0.1f || Math.abs(menuPillLeft - vx8Var.s) > 0.1f || Math.abs(z4 - vx8Var.w) > 0.1f;
            vx8Var.r = right;
            vx8Var.s = menuPillLeft;
            if (z) {
                vx8Var.E.e(true, menuPillLeft);
            }
            vx8Var.w = z4;
            vx8Var.y = d2 + z4;
            if (z5) {
                vx8Var.invalidate();
            }
        }
    }

    public final float i2(int i) {
        View subtitleTextView;
        xpa xpaVar;
        nz1 nz1Var = this.m5;
        if (nz1Var == null || (nz1Var instanceof cv1) || nz1Var.p() == null) {
            return 1.0f;
        }
        m82 p = this.m5.p();
        if (i == 0) {
            subtitleTextView = p.getTitleTextView();
            xpaVar = this.f;
        } else {
            subtitleTextView = p.getSubtitleTextView();
            xpaVar = this.r;
        }
        float textSize = xpaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof xpa) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((xpa) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void i3() {
        nt8 nt8Var = this.a;
        if (nt8Var == null || this.c == null || nt8Var.getChildCount() <= 0 || this.t6) {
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
            if (this.r6 == 0 && !this.p2 && top > c2()) {
                this.s6 = c2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void i4() {
        try {
            eu8 eu8Var = this.U;
            if (eu8Var != null && (eu8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(fn2.o(xrb.v0(xrb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Y6;
            if (drawable != null) {
                int S0 = hl.S0(f, 1.0f, xrb.v0(xrb.qi, this.A0), xrb.v0(xrb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.U6;
            if (drawable2 != null) {
                int v0 = xrb.v0(xrb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.V6;
            if (drawable3 != null) {
                int v02 = xrb.v0(xrb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.W6;
            if (drawable4 != null) {
                int v03 = xrb.v0(xrb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            gn2 gn2Var = this.X6;
            if (gn2Var != null) {
                gn2Var.y = xrb.v0(xrb.nk, this.A0);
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
            ed4.g(e, true);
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
        if (aVar != null && aVar.y()) {
            v0 = xrb.v0(xrb.w8, this.A0);
        } else if (this.X5 || this.G5 > 0.5f) {
            v0 = xrb.v0(xrb.d6, this.A0);
        } else {
            ue7 ue7Var = this.n6;
            v0 = ue7Var != null ? ue7Var.d(xrb.I.o()) : xrb.v0(xrb.s8, this.A0);
        }
        return fn2.h(v0) > 0.699999988079071d;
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
        vu8 vu8Var;
        xt8 xt8Var = this.o0;
        Rect rect = this.M2;
        if (xt8Var != null && xt8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (vu8Var = this.O) != null) {
            if (vu8Var.u0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    vu8 vu8Var2 = this.O;
                    return vu8Var2.getSelectedTab() == vu8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final float j2(float f, int i, View view) {
        float left;
        int paddingLeft;
        nz1 nz1Var = this.m5;
        if (nz1Var != null && !(nz1Var instanceof cv1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            m82 p = this.m5.p();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (p != null) {
                    view2 = p.getTitleTextView();
                }
            } else if (i == 1) {
                if (p != null) {
                    view2 = p.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                gk3 gk3Var = this.l5;
                View C = (gk3Var == null || gk3Var.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                RectF rectF = this.l6;
                if (xmc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (xmc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void j3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            g76 g76Var = new g76(getParentActivity(), 2, 0.6f);
            g76Var.a = this.N4;
            g76Var.p = -this.a.getPaddingTop();
            this.c.v0(g76Var);
        }
    }

    public final void j4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        hl.U3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && gd2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    public final float k2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * hl.M(22.0f);
    }

    public final ValueAnimator k3(final boolean z) {
        if (z) {
            hl.W2(getParentActivity(), this.classGuid);
            hl.h3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V1, z ? 0.0f : 1.0f);
        final float f = this.Q1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        N2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.C(this.V1 > 0.5f);
        int i = this.V1 > 0.5f ? 0 : 8;
        kpa kpaVar = this.T0;
        if (kpaVar != null) {
            kpaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mt8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.Z6;
                ProfileActivity.this.H2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new mu8(this, z, b));
        if (!z) {
            this.Y4 = true;
            i3();
            hl.V2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(v43.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void k4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float C1 = C1();
        this.d6 = C1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        I1();
        s59 s59Var = this.s;
        if (s59Var == null || s59Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) + this.Q1) + this.U1) - hl.M(29.5f));
            z2 = C1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!gd2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    s59 s59Var2 = this.s;
                    if (z2) {
                        s59Var2.setTag(null);
                    } else {
                        s59Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new au8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - hl.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? hl.m : 0;
            zt8Var.j0 = measuredWidth;
            zt8Var.l0 = z2;
            zt8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            zt8Var.invalidate();
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0) + this.Q1 + this.U1);
        }
    }

    public final int l2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !gd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return hl.M(50.0f);
        }
        return hl.M(M2() ? 24.0f : 38.0f);
    }

    public final void l4() {
        wja wjaVar;
        vka vkaVar;
        v86 v86Var;
        int v0;
        this.o6.clear();
        xv8 xv8Var = this.d1;
        if (xv8Var != null) {
            xv8Var.a(this.n6, true);
        }
        yt8 yt8Var = this.r;
        if (yt8Var != null) {
            this.r.setTextColor(fn2.f(this.l2, z1(yt8Var.getTag() instanceof Integer ? xrb.v0(((Integer) this.r.getTag()).intValue(), this.A0) : xrb.v0(xrb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        vv8 vv8Var = this.F6;
        if (vv8Var != null) {
            vv8Var.a(fn2.f(this.l2, xrb.p1(0.5f, xrb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H(fn2.f(this.W5, this.n6 != null ? -1 : xrb.v0(xrb.v8, this.A0), xrb.v0(xrb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ue7 ue7Var = this.n6;
            aVar2.G(fn2.f(this.W5, ue7Var != null ? 1090519039 : ue7Var != null ? 553648127 : xrb.v0(xrb.f8, this.A0), xrb.v0(xrb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ue7 ue7Var2 = this.n6;
            if (ue7Var2 != null) {
                int g = ue7Var2.g();
                boolean o = this.n6.o(xrb.I.o());
                ue7 ue7Var3 = this.n6;
                v0 = xrb.a(0.1f, xrb.I.o() ? -0.1f : -0.08f, fn2.f(0.4f, g, o ? ue7Var3.k() : ue7Var3.i()));
            } else {
                v0 = xrb.v0(xrb.qi, this.A0);
            }
            this.y.setColorFilter(hl.S0(this.W5, 1.0f, v0, xrb.v0(xrb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(hl.S0(this.W5, 1.0f, this.n6 != null ? -1 : xrb.v0(xrb.ri, this.A0), xrb.v0(xrb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            ps1Var.setTextColor(fn2.f(this.l2, fn2.f(this.W5, this.n6 != null ? -1 : xrb.v0(xrb.mi, this.A0), xrb.v0(xrb.Fj, this.A0)), -1));
        }
        a70 a70Var = this.a1;
        if (a70Var != null && (v86Var = (v86) a70Var.e) != null) {
            v86Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.n6 == null ? fn2.f(this.T1, xrb.v0(xrb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        iy8 iy8Var = this.c0;
        if (iy8Var != null) {
            iy8Var.setColor(this.n6);
        }
        hl.e0(this.a, new vs8(this, (byte) 2));
        vu8 vu8Var = this.O;
        if (vu8Var != null && (vkaVar = vu8Var.L0) != null) {
            vkaVar.updateColors();
        }
        vu8 vu8Var2 = this.O;
        if (vu8Var2 != null && (wjaVar = vu8Var2.b0) != null) {
            wjaVar.m();
        }
        m4();
        L3();
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            zt8Var.f(true, true);
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.a();
        }
    }

    public final p43 m2() {
        p43 p43Var = this.J;
        if (p43Var != null) {
            return p43Var;
        }
        this.y = xrb.Q1.getConstantState().newDrawable().mutate();
        this.I = xrb.R1.getConstantState().newDrawable().mutate();
        ue7 ue7Var = this.n6;
        if (ue7Var != null) {
            boolean o = ue7Var.o(xrb.I.o());
            ue7 ue7Var2 = this.n6;
            int a = xrb.a(0.1f, xrb.I.o() ? -0.1f : -0.08f, o ? ue7Var2.k() : ue7Var2.i());
            Drawable drawable = this.y;
            int S0 = hl.S0(this.W5, 1.0f, a, xrb.v0(xrb.Fj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(S0, mode);
            this.I.setColorFilter(hl.S0(this.W5, 1.0f, -1, xrb.v0(xrb.d6, this.A0)), mode);
        }
        p43 p43Var2 = new p43(new jn2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = p43Var2;
        return p43Var2;
    }

    public final void m3() {
        ps8 ps8Var = this.a0;
        if (ps8Var != null) {
            if (this.s1) {
                ps8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                ps8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                ps8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                ps8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!gd2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = gd2.n0(M0);
                ps8 ps8Var2 = this.a0;
                if (n0) {
                    ps8Var2.F = (byte) 3;
                } else if (gd2.c0(M0)) {
                    ps8Var2.F = (byte) 4;
                } else {
                    ps8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void m4() {
        if (this.s != null) {
            try {
                int v0 = xrb.v0(xrb.oi, this.A0);
                int v02 = xrb.v0(xrb.pi, this.A0);
                int v03 = xrb.v0(xrb.ni, this.A0);
                if (this.n6 != null && xrb.c1(v0)) {
                    v0 = xrb.a(0.05f, -0.04f, this.n6.c(false));
                    ue7 ue7Var = this.n6;
                    if (ue7Var != null) {
                        int d = ue7Var.d(xrb.I.o());
                        v02 = xrb.C(xrb.I.o(), xrb.v0(xrb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                s59 s59Var = this.v6;
                s59 s59Var2 = this.s;
                int[] iArr = this.w6;
                if (s59Var == s59Var2 && iArr[0] == v0 && iArr[1] == v02 && iArr[2] == v03) {
                    return;
                }
                this.v6 = s59Var2;
                iArr[0] = v0;
                iArr[1] = v02;
                iArr[2] = v03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                jn2 jn2Var = new jn2(mutate, xrb.h0(hl.M(56.0f), v0, v02), 0, 0);
                int M = hl.M(56.0f);
                int M2 = hl.M(56.0f);
                jn2Var.e = M;
                jn2Var.f = M2;
                this.s.setBackground(jn2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(v03, mode));
            } catch (Exception unused) {
            }
        }
    }

    public final boolean n2() {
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
    public final void n3(float f) {
        int v0;
        boolean z;
        vv8 vv8Var;
        int i;
        int f2;
        vx8 vx8Var;
        xv8 xv8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0);
            this.m2 = f;
            float T1 = hl.T1(f, this.n2);
            this.l2 = T1;
            H1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(hl.S1((float) Math.ceil(this.b2), 0.0f, T1));
            this.f0.setRoundRadiusForExpand((int) hl.S1(l2(), 0.0f, T1));
            wt8 wt8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            wt8Var.I = T1;
            wt8Var.J = f3;
            wt8Var.H = z2;
            zt8 zt8Var = this.v0;
            if (zt8Var != null) {
                zt8Var.setExpandProgress(T1);
            }
            vx8 vx8Var2 = this.w0;
            if (vx8Var2 != null) {
                vx8Var2.setExpandProgress(T1);
            }
            eza ezaVar = this.T;
            if (ezaVar != null) {
                ezaVar.setParentExpanded(T1);
            }
            ps8 ps8Var = this.a0;
            if (ps8Var != null) {
                ps8Var.setParentExpanded(T1);
            }
            p3(T1);
            iy8 iy8Var = this.c0;
            if (iy8Var != null) {
                iy8Var.setParentExpanded(T1);
            }
            kpa kpaVar = this.U0;
            if (kpaVar != null) {
                float f4 = 1.0f - T1;
                kpaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                kpa kpaVar2 = this.U0;
                kpaVar2.setClickable(kpaVar2.getAlpha() > 0.5f);
            }
            float C1 = C1();
            if (C1 >= 1.0f) {
                this.f0.setAlpha(1.0f);
            }
            if (!this.q2) {
                h3(C1, currentActionBarHeight);
            } else if (this.Q1 >= d2() && this.i2 < 0.33f) {
                g3();
            }
            px9 px9Var = this.L;
            if (px9Var != null) {
                px9Var.b(fn2.f(T1, xrb.v0(xrb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : fn2.f(T1, xrb.v0(xrb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            p43 p43Var = this.J;
            if (p43Var != null) {
                p43Var.a(T1);
            }
            p43 p43Var2 = this.K;
            if (p43Var2 != null) {
                p43Var2.a(T1);
            }
            M3(T1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = hl.O(8.0f);
            float O2 = hl.O(this.q2 ? 8.0f : -24.0f);
            float O3 = hl.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float W1 = (((this.Q1 + f7) - W1()) - hl.O(30.0f)) - this.f.getBottom();
            float z3 = dp1.z(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - T1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * T1;
            float f12 = (z3 * f11) + (f5 * f10);
            float f13 = T1 * T1;
            float f14 = (O3 * f13) + f12;
            float z4 = (W1 * f13) + (dp1.z(W1, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = hl.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float W12 = (((this.Q1 + f7) - W1()) - hl.O(10.0f)) - this.r.getBottom();
            float z5 = dp1.z(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (z5 * f11) + (f6 * f10);
            float z6 = (f13 * W12) + (f11 * dp1.z(W12, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hl.m : 0)) - (hl.p * 21.0f)))) + hl.M(1.3f);
            float O5 = hl.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, z4));
            this.r.setTranslationX(f2(f16, Math.min(1.0f, C1) * this.C6));
            this.r.setTranslationY(g2(Math.max(O5, z6)));
            G3();
            Z3();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                v0 = xrb.v0(num.intValue(), this.A0);
                if (num.intValue() == xrb.si) {
                    z = true;
                    this.r.setTextColor(fn2.f(T1, z1(v0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > d2()) {
                        this.f.setPivotY(hl.V1(T1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * C1) + 1.0f;
                        this.f.setScaleX(hl.S1(f17, 1.38f, T1));
                        this.f.setScaleY(hl.S1(f17, 1.38f, T1));
                    }
                    O2(0, Math.min(1.0f, C1), true);
                    vv8Var = this.F6;
                    if (vv8Var != null) {
                        vv8Var.a(fn2.f(this.l2, xrb.p1(0.5f, xrb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    ps1 ps1Var = this.f;
                    if (this.n6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = fn2.f(this.l2, xrb.v0(xrb.mi, this.A0), -1);
                    }
                    ps1Var.setTextColor(f2);
                    this.actionBar.H(this.n6 == null ? i : fn2.f(T1, xrb.v0(xrb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(T1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) hl.S1(hl.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
                    layoutParams.height = (int) hl.S1(hl.O(100.0f), (this.Q1 + f7) / this.c2, T1);
                    V1();
                    this.Y.requestLayout();
                    vx8Var = this.w0;
                    if (vx8Var != null) {
                        vx8Var.setExpandProgress(T1);
                    }
                    J3();
                    xv8Var = this.d1;
                    if (xv8Var == null && xv8Var.L) {
                        xv8Var.invalidate();
                        return;
                    }
                }
            } else {
                v0 = xrb.v0(xrb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(fn2.f(T1, z1(v0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > d2()) {
            }
            O2(0, Math.min(1.0f, C1), true);
            vv8Var = this.F6;
            if (vv8Var != null) {
            }
            ps1 ps1Var2 = this.f;
            if (this.n6 == null) {
            }
            ps1Var2.setTextColor(f2);
            this.actionBar.H(this.n6 == null ? i : fn2.f(T1, xrb.v0(xrb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(T1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) hl.S1(hl.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
            layoutParams2.height = (int) hl.S1(hl.O(100.0f), (this.Q1 + f7) / this.c2, T1);
            V1();
            this.Y.requestLayout();
            vx8Var = this.w0;
            if (vx8Var != null) {
            }
            J3();
            xv8Var = this.d1;
            if (xv8Var == null) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.J1 == 0;
    }

    public final void o2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.o2 = point.x > point.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vka vkaVar;
        if (super.onBackPressed(z)) {
            vu8 vu8Var = this.O;
            if (vu8Var == null || (vkaVar = vu8Var.L0) == null || !vkaVar.o0) {
                if (this.N4 == -1 || vu8Var == null || !vu8Var.F1) {
                    return this.actionBar.isEnabled();
                }
                if (z) {
                    vu8Var.E(true);
                }
            } else if (z) {
                E3();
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
        m4();
        this.u6 = true;
        M1();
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
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.onConfigurationChanged(configuration);
        }
        o2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - c2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((xpa) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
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
        cw8 cw8Var;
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
        gk3 gk3Var;
        xi3 xi3Var;
        if (!this.J0) {
            e4();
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
                zm5 zm5Var = this.parentLayout;
                if (zm5Var != null && zm5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof nz1) {
                        this.m5 = (nz1) obj2;
                    }
                    if (obj2 instanceof ol6) {
                        obj2 = ((ol6) obj2).N;
                    }
                    if ((obj2 instanceof gk3) && (xi3Var = (gk3Var = (gk3) obj2).H3) != null) {
                        ej3 ej3Var = xi3Var.a;
                        if (tn8.A(ej3Var)) {
                            this.l5 = gk3Var;
                            this.m5 = ej3Var;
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
                nz1 nz1Var = this.m5;
                byte b = 0;
                boolean z3 = (nz1Var instanceof cv1) && ((cv1) nz1Var).e != null;
                if (nz1Var != null) {
                    ImageView imageView5 = this.j0;
                    if (imageView5 != null) {
                        if (!(nz1Var instanceof cv1) || (chat = ((cv1) nz1Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.j0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.j0.setVisibility(0);
                        }
                    }
                    if (this.m0 != null) {
                        nz1 nz1Var2 = this.m5;
                        if ((nz1Var2 instanceof cv1) && gd2.p0(((cv1) nz1Var2).e)) {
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
                    g4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.J1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.k6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    r7Var = null;
                    layoutParams.rightMargin = (int) ((hl.p * (-21.0f)) + hl.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((hl.p * 21.0f) + (hl.q.x - hl.M(117.0f)));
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
                        this.S1 = c2();
                    } else {
                        str = "avatarAnimationProgress";
                        j2 = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((hl.q.x - hl.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    s59 s59Var = this.s;
                    if (s59Var != null && s59Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.ALPHA, f));
                    }
                    zt8 zt8Var = this.v0;
                    if (zt8Var != null && this.J1 == 2) {
                        zt8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<zt8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = X1(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.G(1090519039, false);
                        vv8 vv8Var = this.F6;
                        if (vv8Var != null) {
                            vv8Var.a(603979775);
                        }
                        mv8 mv8Var = this.N;
                        mv8Var.F = true;
                        mv8Var.setVisibility(0);
                    }
                    byte b2 = this.J1;
                    ps1 ps1Var = this.f;
                    if (b2 == 2) {
                        ps1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ps1, Float>) View.ALPHA, f));
                    } else {
                        ps1Var.setAlpha(f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        zt8 zt8Var2 = this.v0;
                        if (a > j2) {
                            zt8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<zt8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            zt8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    vx8 vx8Var = this.w0;
                    if (vx8Var != null) {
                        vx8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<vx8, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<kpa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<kpa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<kpa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    wt8 wt8Var = this.f0;
                    if (wt8Var != null) {
                        wt8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, wu8.h0, 0.0f));
                    }
                    nz1 nz1Var3 = this.m5;
                    if (nz1Var3 != null) {
                        m82 p = nz1Var3.p();
                        if (p != null) {
                            i82 i82Var = p.e;
                            gk3 gk3Var2 = this.l5;
                            View C = (gk3Var2 == null || gk3Var2.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                            RectF rectF = this.l6;
                            this.k6 = xmc.c(i82Var, C, rectF) ? rectF.left : 0.0f;
                            if (p.getSubtitleTextView() instanceof xpa) {
                            }
                        }
                        if (!p.T[0] && !q2(p)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = p.getSubtitleTextView();
                        this.a5 = subtitleTextView;
                        this.b5 = ((this.m5 instanceof cv1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                        this.Z.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<yt8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        yt8 yt8Var = this.r;
                        if (b3 == 2) {
                            yt8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<yt8, Float>) View.ALPHA, 1.0f));
                        } else {
                            yt8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    r7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    s59 s59Var2 = this.s;
                    if (s59Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(s59Var2, (Property<s59, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<s59, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ps1, Float>) View.ALPHA, 0.0f));
                    }
                    zt8 zt8Var3 = this.v0;
                    if (zt8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(zt8Var3, (Property<zt8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(zt8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    vx8 vx8Var2 = this.w0;
                    if (vx8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(vx8Var2, (Property<vx8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<kpa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<kpa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<kpa, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    wt8 wt8Var2 = this.f0;
                    if (wt8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(wt8Var2, wu8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof cv1) {
                        cv1 cv1Var = (cv1) eVar;
                        sq1 sq1Var = cv1Var.p1;
                        hl.L(sq1Var, new h98((Object) this, (Object) sq1Var, (Object) cv1Var, (byte) 12));
                        View subtitleTextView2 = sq1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof xpa) && ((xpa) subtitleTextView2).getLeftDrawable() != null) || sq1Var.T[0] || q2(sq1Var)) {
                            this.a5 = sq1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<yt8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            cw8Var = this.G6;
                            if (cw8Var != null) {
                                cw8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(v43.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<yt8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        cw8Var = this.G6;
                        if (cw8Var != null) {
                        }
                    } else {
                        nz1 nz1Var4 = this.m5;
                        if (nz1Var4 != null && nz1Var4.p() != null) {
                            m82 p2 = this.m5.p();
                            hl.L(p2, new er8(this, p2, (byte) 9));
                            if (q2(p2)) {
                                View subtitleTextView3 = p2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof cv1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<yt8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                cw8Var = this.G6;
                                if (cw8Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        cw8Var = this.G6;
                        if (cw8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dt8(this, b));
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
                animatorSet.addListener(new eb2((Object) this, (Object) aVar, (View) r7Var2, (Object) runnable, (byte) 3));
                animatorSet.setInterpolator(this.J1 == 2 ? v43.f : new DecelerateInterpolator());
                hl.e3(new zs(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        nt8 nt8Var = this.a;
        if (nt8Var != null) {
            nt8Var.k1();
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
        qma qmaVar;
        lv8 lv8Var;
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
        this.i5 = ka8.h(this.arguments.getString("vcard_phone"), false);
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
                    getMessagesStorage().a.c(new er8(this, countDownLatch, (byte) 10));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().a4(this.F2, true);
                    }
                }
                o34 o34Var = this.Y1;
                if (o34Var != null) {
                    o34Var.i();
                }
                if (this.F2.megagroup) {
                    Z1(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, lq7.T);
                getNotificationCenter().b(this, lq7.g1);
                getNotificationCenter().b(this, lq7.v2);
                getNotificationCenter().b(this, lq7.b1);
                getNotificationCenter().b(this, lq7.q3);
                lq7.e().b(this, lq7.E5);
                this.D2 = new ArrayList();
                b4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (gd2.T(this.F2)) {
                    getMessagesController().e3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                O3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                qmaVar = this.R;
                if (qmaVar != null) {
                    qmaVar.b(this);
                    this.R = null;
                    qmaVar = null;
                }
                if (qmaVar == null) {
                }
                qmaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, lq7.s);
                getNotificationCenter().b(this, lq7.u);
                getNotificationCenter().b(this, lq7.t5);
                getNotificationCenter().b(this, lq7.D1);
                getNotificationCenter().b(this, lq7.c0);
                getNotificationCenter().b(this, lq7.y5);
                getNotificationCenter().b(this, lq7.I5);
                getNotificationCenter().b(this, lq7.j3);
                getNotificationCenter().b(this, lq7.i5);
                getNotificationCenter().b(this, lq7.z3);
                getNotificationCenter().b(this, lq7.D3);
                getNotificationCenter().b(this, lq7.E3);
                getNotificationCenter().b(this, lq7.y1);
                getNotificationCenter().b(this, lq7.g3);
                getNotificationCenter().b(this, lq7.H3);
                getNotificationCenter().b(this, lq7.X3);
                getNotificationCenter().b(this, lq7.Y3);
                lq7.e().b(this, lq7.l4);
                e4();
                lv8Var = this.d;
                if (lv8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new bt8(this, (byte) 5));
                }
                setBulletinDelegate(new s10(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                m3();
                this.N6 = !this.J0 ? hl.M(72.0f) : 0;
                this.O6 = this.J0 ? hl.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().a1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        o34 o34Var2 = this.Y1;
        if (o34Var2 != null) {
            o34Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, lq7.N);
            getNotificationCenter().b(this, lq7.s1);
            getNotificationCenter().b(this, lq7.a0);
            getNotificationCenter().b(this, lq7.Y);
            getNotificationCenter().b(this, lq7.g0);
            getNotificationCenter().b(this, lq7.D0);
            getNotificationCenter().b(this, lq7.E0);
            getNotificationCenter().b(this, lq7.k0);
            lq7.e().b(this, lq7.A4);
            this.k1 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                qu6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (jfc.D(X1)) {
                cq5 cq5Var = new cq5(0, true, true);
                this.r0 = cq5Var;
                cq5Var.I = true;
                cq5Var.a = this;
                cq5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            qmaVar = this.R;
            if (qmaVar != null && qmaVar.s != this.g1) {
                qmaVar.b(this);
                this.R = null;
                qmaVar = null;
            }
            if (qmaVar == null) {
                qmaVar = new qma(this);
                this.R = qmaVar;
            }
            qmaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, lq7.s);
            getNotificationCenter().b(this, lq7.u);
            getNotificationCenter().b(this, lq7.t5);
            getNotificationCenter().b(this, lq7.D1);
            getNotificationCenter().b(this, lq7.c0);
            getNotificationCenter().b(this, lq7.y5);
            getNotificationCenter().b(this, lq7.I5);
            getNotificationCenter().b(this, lq7.j3);
            getNotificationCenter().b(this, lq7.i5);
            getNotificationCenter().b(this, lq7.z3);
            getNotificationCenter().b(this, lq7.D3);
            getNotificationCenter().b(this, lq7.E3);
            getNotificationCenter().b(this, lq7.y1);
            getNotificationCenter().b(this, lq7.g3);
            getNotificationCenter().b(this, lq7.H3);
            getNotificationCenter().b(this, lq7.X3);
            getNotificationCenter().b(this, lq7.Y3);
            lq7.e().b(this, lq7.l4);
            e4();
            lv8Var = this.d;
            if (lv8Var != null) {
                lv8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && jfc.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new bt8(this, (byte) 5));
            }
            setBulletinDelegate(new s10(this, (byte) 17));
            if (this.e1 != 0 && jfc.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            m3();
            this.N6 = !this.J0 ? hl.M(72.0f) : 0;
            this.O6 = this.J0 ? hl.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.L0();
        }
        qma qmaVar = this.R;
        if (qmaVar != null) {
            qmaVar.b(this);
        }
        qma qmaVar2 = this.R;
        if (qmaVar2 != null) {
            qmaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.s);
        getNotificationCenter().n(this, lq7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, lq7.t5);
        getNotificationCenter().n(this, lq7.D1);
        getNotificationCenter().n(this, lq7.c0);
        getNotificationCenter().n(this, lq7.y5);
        getNotificationCenter().n(this, lq7.I5);
        getNotificationCenter().n(this, lq7.j3);
        getNotificationCenter().n(this, lq7.i5);
        getNotificationCenter().n(this, lq7.z3);
        getNotificationCenter().n(this, lq7.D3);
        getNotificationCenter().n(this, lq7.E3);
        getNotificationCenter().n(this, lq7.y1);
        getNotificationCenter().n(this, lq7.g3);
        getNotificationCenter().n(this, lq7.H3);
        getNotificationCenter().n(this, lq7.X3);
        getNotificationCenter().n(this, lq7.Y3);
        lq7.e().n(this, lq7.l4);
        xt8 xt8Var = this.o0;
        if (xt8Var != null) {
            xt8Var.K();
        }
        lw8 lw8Var = this.n0;
        if (lw8Var != null) {
            lw8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, lq7.s1);
            getNotificationCenter().n(this, lq7.N);
            getNotificationCenter().n(this, lq7.a0);
            getNotificationCenter().n(this, lq7.Y);
            getNotificationCenter().n(this, lq7.g0);
            getNotificationCenter().n(this, lq7.D0);
            getNotificationCenter().n(this, lq7.E0);
            getNotificationCenter().n(this, lq7.k0);
            lq7.e().n(this, lq7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            lq7.e().n(this, lq7.E5);
            getNotificationCenter().n(this, lq7.q3);
            getNotificationCenter().n(this, lq7.T);
            getNotificationCenter().n(this, lq7.g1);
            getNotificationCenter().n(this, lq7.v2);
            getNotificationCenter().n(this, lq7.b1);
        }
        wt8 wt8Var = this.f0;
        if (wt8Var != null) {
            wt8Var.setImageDrawable(null);
        }
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.c();
        }
        bu8 bu8Var = this.Z4;
        if (bu8Var != null) {
            bu8Var.c();
        }
        zv8 zv8Var = this.z2;
        if (zv8Var != null && this.y2) {
            zv8Var.b(true);
            this.z2 = null;
        }
        k61 k61Var = this.D5;
        if (k61Var != null) {
            this.D5 = null;
            hl.d3(k61Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        gla glaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.i();
        }
        o34 o34Var = this.Y1;
        if (o34Var != null) {
            o34Var.g();
        }
        vu8 vu8Var = this.O;
        if (vu8Var == null || (glaVar = vu8Var.W) == null) {
            return;
        }
        glaVar.e = false;
        if (glaVar.c != null) {
            glaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.j(i, strArr, iArr);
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
                yoc.h(getParentActivity(), null, i);
                return;
            } else {
                yoc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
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
            yoc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        yoc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        eu8 eu8Var;
        super.onResume();
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.e1 = true;
            fla flaVar = vu8Var.K;
            if (flaVar != null) {
                flaVar.f();
            }
            lma lmaVar = vu8Var.N;
            if (lmaVar != null) {
                lmaVar.f();
            }
            mma mmaVar = vu8Var.M;
            if (mmaVar != null) {
                mmaVar.X(false);
            }
            for (int i = 0; i < vu8Var.n0.length; i++) {
                vu8Var.N(i);
            }
            gla glaVar = vu8Var.W;
            if (glaVar != null) {
                glaVar.e = true;
                if (glaVar.c != null) {
                    glaVar.a.onResume();
                }
            }
        }
        o2();
        lv8 lv8Var = this.d;
        if (lv8Var != null) {
            this.X4 = true;
            lv8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (eu8Var = this.U) != null && eu8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.k();
            setParentActivityTitle(xd6.M0(2131745215, null));
        }
        d4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
        }
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            setParentActivityTitle(ps1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= c2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            n3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = c2();
            this.p2 = false;
            this.c.g1(0, c2() - this.a.getPaddingTop());
        }
        o34 o34Var = this.Y1;
        if (o34Var != null) {
            o34Var.a();
        }
        X3();
        N2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(xrb.v0(xrb.i6, this.A0));
            F3();
            i4();
            A1();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        cpa cpaVar;
        if (z && (cpaVar = this.simpleActionBar) != null) {
            cpaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        eza ezaVar = this.T;
                        if (ezaVar != null) {
                            ezaVar.setParentExpanded(0.0f);
                        }
                        ps8 ps8Var = this.a0;
                        if (ps8Var != null) {
                            ps8Var.setParentExpanded(0.0f);
                        }
                        p3(0.0f);
                        iy8 iy8Var = this.c0;
                        if (iy8Var != null) {
                            iy8Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    F1();
                    if (this.I1) {
                        K1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            eu8 eu8Var = this.U;
            if (eu8Var != null && eu8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        H1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        eu8 eu8Var = this.U;
        if (eu8Var == null || eu8Var.getVisibility() != 0) {
            return;
        }
        eu8 eu8Var2 = this.U;
        if (z) {
            eu8Var2.setAlpha(1.0f - f);
        } else {
            eu8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        ps8 ps8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (ps8Var = this.a0) != null) {
            ArrayList arrayList = ps8Var.a;
            if (ps8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ms8 ms8Var = (ms8) arrayList.get(i);
                    p59 p59Var = ms8Var.k;
                    if (p59Var != null) {
                        if (ms8Var.a == 15) {
                            p59Var.H(14);
                        } else {
                            p59Var.H(0);
                        }
                        ms8Var.k.start();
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
                    ps8 ps8Var2 = this.a0;
                    if (ps8Var2 != null) {
                        this.f6[3] = ps8Var2.getAlpha();
                    }
                    vx8 vx8Var = this.w0;
                    if (vx8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = vx8Var.e;
                        fArr2[5] = vx8Var.f;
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
                    ni5 ni5Var = this.H6;
                    if (ni5Var != null) {
                        ni5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{lq7.r, lq7.s, lq7.W, lq7.X, lq7.E0, lq7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{lq7.r, lq7.s, lq7.W, lq7.X, lq7.u4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        H1();
    }

    public final boolean p2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        ef7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ef7.Q2(userFull);
    }

    public final void p3(float f) {
        this.P5 = f;
        fw8 fw8Var = this.O5;
        if (fw8Var != null) {
            fw8Var.b(f);
        }
        V3();
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        long j = ((th7) arrayList.get(0)).a;
        Bundle l = ls2.l("scrollToTopOnResume", true);
        if (ig3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (ig3.D(j)) {
            l.putLong("user_id", j);
        } else if (ig3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, gk3Var, null, null)) {
            return false;
        }
        lq7 notificationCenter = getNotificationCenter();
        int i3 = lq7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new cv1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(iba.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            kba.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean q2(m82 m82Var) {
        nz1 nz1Var = this.m5;
        if (((nz1Var instanceof cv1) && !((cv1) nz1Var).x4) || !(m82Var.getSubtitleTextView() instanceof xpa)) {
            return false;
        }
        return !TextUtils.equals(((xpa) m82Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void q3(TLRPC.ChatFull chatFull) {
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
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.setChatInfo(this.v2);
        }
        xt8 xt8Var = this.o0;
        if (xt8Var != null && !this.q1) {
            xt8Var.setChatInfo(this.v2);
        }
        zt8 zt8Var = this.v0;
        if (zt8Var != null && (chatFull3 = this.v2) != null) {
            zt8Var.setStories(chatFull3.stories);
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.a();
        }
        wt8 wt8Var = this.f0;
        if (wt8Var != null) {
            wt8Var.setHasStories(M2());
        }
        T1();
        if (this.f1 != 0) {
            boolean z = g11.a;
            boolean z2 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            ps8 ps8Var = this.a0;
            if (ps8Var != null) {
                ps8Var.o(3, z2);
            }
        }
    }

    public final boolean r2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void r3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.K6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.K6 = tL_emojiStatusCollectible;
            ni5 ni5Var = this.H6;
            byte b = 1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.J6 = null;
            this.H6 = new ni5(getParentActivity(), 3);
            this.I6 = xrb.v(tL_emojiStatusCollectible.center_color | (-16777216), xrb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.H6.setPadding(hl.M(4.0f), 0, hl.M(4.0f), hl.M(2.0f));
            this.H6.k(xrb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.H6, rwe.c(24.0f, -1));
            this.H6.v(9.33f);
            ni5 ni5Var2 = this.H6;
            Typeface o = hl.o();
            ni5Var2.I.x(o);
            ni5Var2.K.setTypeface(o);
            this.H6.u(tL_emojiStatusCollectible.title);
            ni5 ni5Var3 = this.H6;
            ni5Var3.d = -1L;
            ni5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            ni5 ni5Var4 = this.H6;
            ni5Var4.getClass();
            ni5Var4.E = hl.O(4.0f);
            ni5Var4.F = hl.O(2.66f);
            this.H6.s();
            this.H6.r(16.0f);
            this.H6.w();
            this.H6.setOnClickListener(new et8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < hl.M(82.0f)) {
                this.J6 = Boolean.FALSE;
                this.H6.setAlpha(0.0f);
            }
            J3();
            ni5 ni5Var5 = this.H6;
            Objects.requireNonNull(ni5Var5);
            hl.e3(new ug(ni5Var5, (byte) 7), 6000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        cq5 cq5Var = this.r0;
        if (cq5Var != null) {
            cq5Var.f = bundle.getString("path");
        }
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    public final void s2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                ze7 ze7Var = new ze7(this.currentAccount, a());
                this.b0 = ze7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = ze7Var.c;
                    arrayList.clear();
                    ze7Var.b();
                    arrayList.add(0, ze7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.z().R0 == this.b0 && MediaController.z().H((a77) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.z().k();
            z = false;
        }
        MediaController.z().R0 = this.b0;
        MediaController.z().S0.clear();
        MediaController.z().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.z().V((a77) this.b0.c.get(0));
        }
        showDialog(new i20(getParentActivity(), this.A0));
    }

    public final void s3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof hhc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof lm) {
            lm lmVar = (lm) t;
            this.f0.w(null, null, lmVar);
            if (z) {
                lmVar.f(this.f0);
                return;
            }
            return;
        }
        mp5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        cq5 cq5Var = this.r0;
        if (cq5Var == null || (str = cq5Var.f) == null) {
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
        H1();
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(hl.S1(j2(hl.M(2.0f), 2, this.actionBar.getBackButton()), hl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            ps8 ps8Var = this.a0;
            if (ps8Var != null) {
                ps8Var.setParentExpanded(f);
            }
            p3(f);
            iy8 iy8Var = this.c0;
            if (iy8Var != null) {
                iy8Var.setParentExpanded(f);
            }
            eza ezaVar = this.T;
            if (ezaVar != null) {
                ezaVar.setParentExpanded(f);
            }
            G3();
            Z3();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(hl.M(48.0f) - (hl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (gd2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            trb trbVar = this.A0;
            int[][] iArr = rb0.L;
            v0 = xrb.v0(xrb.a7, trbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = xrb.v0(xrb.s8, this.A0);
        }
        this.d1.setBackgroundColor(fn2.f(f, fn2.o(i, 0), v0));
        owb owbVar = this.m0;
        int f2 = fn2.f(f, i, v0);
        owbVar.k = true;
        owbVar.b.setColor(f2);
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (gd2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            trb trbVar2 = this.A0;
            int[][] iArr2 = rb0.L;
            v02 = xrb.v0(xrb.g8, trbVar2);
        }
        this.actionBar.H(fn2.f(this.T1, xrb.v0(xrb.v8, this.A0), v02), false);
        int v04 = this.n6 == null ? xrb.v0(xrb.mi, this.A0) : -1;
        int v05 = xrb.v0(xrb.A8, this.A0);
        ps1 ps1Var = this.f;
        if (ps1Var != null && this.J1 != 2) {
            ps1Var.setTextColor(fn2.f(f, v05, v04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = xrb.v0(xrb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (gd2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            trb trbVar3 = this.A0;
            int[][] iArr3 = rb0.L;
            v03 = xrb.v0(xrb.h8, trbVar3);
        }
        int v06 = xrb.v0(zArr[0] ? xrb.pa : xrb.B8, this.A0);
        yt8 yt8Var = this.r;
        if (yt8Var != null && this.J1 != 2) {
            yt8Var.setTextColor(fn2.f(f, v06, z1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        trb trbVar4 = this.A0;
        int[][] iArr4 = rb0.L;
        int v07 = xrb.v0(xrb.p8[rb0.d(j)], trbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = rb0.c(j2);
        if (v07 != c) {
            this.q0.g(fn2.f(f, c, v07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(fn2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        N2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        fv8 fv8Var = this.j6;
        if (fv8Var != null) {
            fv8Var.invalidate();
        }
        if (a() > 0) {
            wt8 wt8Var = this.f0;
            if (wt8Var != null) {
                wt8Var.setProgressToStoriesInsets(this.T1);
            }
            zt8 zt8Var = this.v0;
            if (zt8Var != null) {
                zt8Var.setProgressToStoriesInsets(this.T1);
            }
            vx8 vx8Var = this.w0;
            if (vx8Var != null) {
                vx8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(zm5 zm5Var) {
        super.setParentLayout(zm5Var);
        o34 o34Var = this.Y1;
        if (o34Var != null) {
            o34Var.g();
            this.Y1 = null;
        }
        if (zm5Var == null || zm5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new o34(zm5Var.getParentActivity().getWindow(), new qs8(this, (byte) 0));
    }

    @Override // nla
    public final boolean t() {
        return this.i6;
    }

    public final void t2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!gd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                                if (!U1()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.f1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new cv1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.f1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new cv1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        a3();
                        break;
                    }
                } else if (z) {
                    U1();
                    break;
                }
                break;
            case 1:
                U2(this.a0, f, f2, true);
                break;
            case 2:
                b3();
                break;
            case 3:
                S2();
                break;
            case 4:
                V2();
                break;
            case 5:
            case 10:
            case 11:
                R2(false);
                break;
            case 6:
                R2(true);
                break;
            case 7:
                T2(true);
                break;
            case 8:
                ef9.G0(a(), this);
                break;
            case 9:
                K2(false);
                break;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                id idVar = new id(3, this.A0, getParentActivity());
                idVar.q(200L);
                ef7.s1(this.currentAccount).O1().j(a(), new c55(this, idVar, (byte) 22), true, this.A0);
                break;
            case 13:
                Q2(true);
                break;
            case 14:
                X2();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    jw5 K = jw5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, xd6.M0(2131746219, null), new f86(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, xd6.M0(2131746397, null), new lt8(f3, b), false);
                    K.b(R.drawable.msg_edit, xd6.M0(2131746339, null), new f86(this, (byte) 27), false);
                    K.h0 = true;
                    K.d0(f - hl.M(8.0f), this.a0.getMeasuredHeight() - hl.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new mfa(null));
                break;
        }
    }

    @Override // nl6
    public final void u() {
        this.a.B0(0);
    }

    public final /* synthetic */ void u2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            pg1.I0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            pg1.J0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void v2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            j = j2 != 0 ? -j2 : this.i1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            ef7.s1(i).U(this.f5, j3);
        } else {
            ef7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Y3(false, false);
        d21 d21Var = new d21(getParentActivity(), this.A0);
        d21Var.h(R.raw.chats_infotip, new String[0]);
        d21Var.b.setText(xd6.M0(2131746123, null));
        e31.b0(this).b(d21Var, 1500).j();
    }

    public final void v3(dv8 dv8Var) {
        if (this.o5 == dv8Var) {
            return;
        }
        this.o5 = dv8Var;
        hl.e0(this.a, new vs8(this, (byte) 0));
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    public final void w2(ch2[] ch2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new hf2((byte) 4));
        ch2 ch2Var = ch2VarArr[0];
        if (ch2Var != null && ch2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        Y3(false, false);
        e31.b0(this).E(this.A0).j();
    }

    public final void w3(CharSequence charSequence) {
        this.c6 = charSequence;
        c4();
    }

    public final void x2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        lv8 lv8Var;
        if (getParentActivity() != null) {
            this.a.F0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    kt0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new n8c((Object) this, (Object) context, e, (byte) 7));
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
                e31.A(this, z, null).j();
                O3();
                int i2 = this.R3;
                if (i2 < 0 || (lv8Var = this.d) == null) {
                    return;
                }
                lv8Var.g(i2);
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
                mu2 mu2Var = new mu2(bundle, this.A0);
                mu2Var.P = new kt8(this, X13);
                presentFragment(mu2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) jj.f0(getParentActivity(), xd6.M0(2131751465, null), xd6.M0(2131751549, null), xd6.M0(2131751548, null), xd6.M0(2131751555, null), new vs8(this, b), this.A0, false).c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                    return;
                }
                return;
            }
            byte b2 = 5;
            byte b3 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = xd6.M0(2131745930, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745951, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ch2[] ch2VarArr = new ch2[1];
                if (M02 != null && gd2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ch2 ch2Var = new ch2(1, this.A0, getParentActivity());
                    ch2VarArr[0] = ch2Var;
                    ch2Var.setBackgroundDrawable(xrb.L0(false));
                    ch2VarArr[0].e(xd6.M0(2131753712, null), "", true, false, false);
                    ch2VarArr[0].setPadding(xd6.a0 ? hl.M(16.0f) : hl.M(8.0f), 0, xd6.a0 ? hl.M(8.0f) : hl.M(16.0f), 0);
                    linearLayout.addView(ch2VarArr[0], rwe.o(-1, -2));
                    ch2VarArr[0].setOnClickListener(new je(ch2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(xd6.M0(2131745949, null), new rb8((Object) this, (Object) ch2VarArr, (byte) 12));
                alertDialog$Builder.g(xd6.M0(2131752562, null), new vd8(b2));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    vsb.X(textView2, xrb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new do5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(jj.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                U2(view, f, f2, false);
                return;
            }
            if (i == this.O4) {
                getMessagesController().t5(null, this.e1);
                if (e31.a(this)) {
                    e31.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.b4) {
                kq0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                X2();
                return;
            }
            if (i == this.W3) {
                ef9.G0(a(), this);
                return;
            }
            if (i >= this.x4 && i < this.y4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                g(!isEmpty ? chatFull.participants.participants.get(((Integer) this.D2.get(i - this.x4)).intValue()) : chatFull.participants.participants.get(i - this.x4), false, false, view);
                return;
            }
            if (i == this.z4) {
                Y2();
                return;
            }
            if (i == this.M3) {
                f3(f, f2, i, view);
                return;
            }
            if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new hp2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new hp2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    df6 df6Var = new df6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    df6Var.m0 = -j2;
                    df6Var.H0 = tL_channelLocation;
                    presentFragment(df6Var);
                    return;
                }
                return;
            }
            if (i == this.P4) {
                T2(false);
                return;
            }
            if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                lg2 lg2Var = new lg2(bundle3);
                lg2Var.A0(this.v2);
                presentFragment(lg2Var);
                return;
            }
            if (i == this.B4) {
                presentFragment(new qu0(this.f1));
                return;
            }
            if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                lg2 lg2Var2 = new lg2(bundle4);
                lg2Var2.A0(this.v2);
                presentFragment(lg2Var2);
                return;
            }
            if (i == this.D4) {
                this.S0.performClick();
                return;
            }
            if (i == this.E4) {
                presentFragment(new at0(0, this.e1));
                return;
            }
            if (i == this.F4) {
                presentFragment(new at0(1, this.e1));
                return;
            }
            if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new q5b(bundle5));
                return;
            }
            if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                lg2 lg2Var3 = new lg2(bundle6);
                lg2Var3.A0(this.v2);
                presentFragment(lg2Var3);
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
                    privacySettingsActivity.A0();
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
                presentFragment(new wa6());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(jj.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                n01.u(getParentActivity(), xd6.M0(2131743885, null));
                return;
            }
            if (i == this.t3) {
                n01.u(getParentActivity(), xd6.M0(2131746502, null));
                return;
            }
            if (i == this.w3) {
                l3(getParentActivity(), false);
                return;
            }
            if (i == this.x3) {
                l3(getParentActivity(), true);
                return;
            }
            if (i == this.y3) {
                ed4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = xd6.M0(2131754105, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.U = M03;
                    idVar2.S = xd6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(xd6.M0(2131747550, null), new qs8(this, b3));
                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                    showDialog(idVar2);
                    return;
                }
                return;
            }
            if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.W2) {
                presentFragment(new xe1(null));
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
                X2();
                return;
            }
            if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.g4) {
                presentFragment(new h3b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new qlb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                ty4.g1(false, pj0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                tq0 tq0Var = this.t2;
                if (tq0Var != null) {
                    tq0Var.k(!tq0Var.f(), new er8(this, view, (byte) 6));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                uo0 uo0Var = this.u2;
                if (uo0Var != null) {
                    boolean z2 = !uo0Var.e;
                    uo0Var.f = true;
                    uo0Var.e = z2;
                    uo0Var.i();
                    ((pob) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                pob pobVar = (pob) view;
                pobVar.setChecked(!pobVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = pobVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new bo7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.P3) {
                this.R4 = !this.R4;
                i3();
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
                c3(false);
                return;
            }
            if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new cv1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.V2) {
                if (i == this.I3) {
                    Q1(i, view);
                    return;
                } else {
                    f3(f, f2, i, view);
                    return;
                }
            }
            cw8 cw8Var = this.G6;
            if ((cw8Var == null || !cw8Var.a()) && !R1(i, view)) {
                zob zobVar = (zob) view;
                if (zobVar.d.getDrawable() != null) {
                    W2(zobVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x3(int i) {
        SharedPreferences e1 = ef7.e1();
        if (hl.P1()) {
            return;
        }
        this.K1 = i != 0;
        this.L1 = i != 0;
        g4();
        if (e1.getBoolean("view_animations", true)) {
            this.J1 = i;
        } else if (i == 2) {
            this.n1 = true;
        }
    }

    public final void y1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.O == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? hl.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = yma.t2;
        int y = uv6.y(6.666f, eg0.f(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int e = eg0.e(i) + currentActionBarHeight + y;
        this.a6 = e;
        this.O.i1(y, e, eg0.e(this.P6), this.P6 + this.N6);
        this.b6 = hl.M(44.0f) + currentActionBarHeight;
        T3();
        G1();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.U2);
            uv8 uv8Var = this.e;
            if (uv8Var.x) {
                int size = uv8Var.r.size();
                uv8 uv8Var2 = this.e;
                if (i < size) {
                    valueOf = uv8Var2.r.get(i);
                } else {
                    int k = ls2.k(1, i, uv8Var2.r);
                    if (k >= 0 && k < this.e.s.size()) {
                        valueOf = this.e.s.get(k);
                    }
                }
            } else {
                if (!uv8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int k2 = ls2.k(1, i, this.e.w);
                    if (k2 >= 0 && k2 < this.e.d.size()) {
                        valueOf = this.e.d.get(k2);
                        z = false;
                        if (!(valueOf instanceof tv8)) {
                            tv8 tv8Var = (tv8) valueOf;
                            zm5 parentLayout = getParentLayout();
                            tv8Var.b.run();
                            hl.g3(parentLayout, tv8Var.c);
                        } else if (valueOf instanceof re7) {
                            lq7.f(this.currentAccount).k(lq7.c1, this.e.F, ((re7) valueOf).c);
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
            if (!(valueOf instanceof tv8)) {
            }
            if (z) {
            }
        }
    }

    public final void y3(TLRPC.UserFull userFull, iw8 iw8Var, zv8 zv8Var) {
        this.w2 = userFull;
        eza ezaVar = this.T;
        if (ezaVar != null) {
            ezaVar.set(userFull.stars_rating);
        }
        zt8 zt8Var = this.v0;
        if (zt8Var != null) {
            zt8Var.setStories(this.w2.stories);
        }
        vx8 vx8Var = this.w0;
        if (vx8Var != null) {
            vx8Var.a();
        }
        wt8 wt8Var = this.f0;
        if (wt8Var != null) {
            wt8Var.setHasStories(M2());
        }
        vu8 vu8Var = this.O;
        if (vu8Var != null) {
            vu8Var.setUserInfo(this.w2);
        }
        iw8 iw8Var2 = this.x2;
        if (iw8Var2 == null) {
            this.x2 = iw8Var;
        } else {
            iw8Var = iw8Var2;
        }
        if (iw8Var == null) {
            iw8Var = new iw8(this.currentAccount);
            this.x2 = iw8Var;
        }
        f86 f86Var = new f86(this, (byte) 22);
        if (iw8Var.c) {
            f86Var.run();
        } else {
            iw8Var.h.add(f86Var);
        }
        this.x2.b(this.w2);
        zv8 zv8Var2 = this.z2;
        if (zv8Var2 == null) {
            this.z2 = zv8Var;
        } else {
            zv8Var = zv8Var2;
        }
        boolean z = true;
        if (zv8Var == null) {
            zv8Var = zv8.c(this.currentAccount, this.w2, zv8Var);
            this.z2 = zv8Var;
            this.y2 = zv8Var != null;
        }
        if (zv8Var != null) {
            f86 f86Var2 = new f86(this, (byte) 18);
            if (zv8Var.b) {
                f86Var2.run();
            } else {
                zv8Var.h.add(f86Var2);
            }
        }
        kpa kpaVar = this.T0;
        if (kpaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            kpaVar.Q(20, z);
            boolean n2 = n2();
            kpa kpaVar2 = this.T0;
            if (n2) {
                kpaVar2.S(44);
            } else {
                kpaVar2.u(44);
            }
        }
    }

    @Override // nl6
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    public final int z1(int i, Boolean bool) {
        if (this.n6 == null) {
            return i;
        }
        int v0 = xrb.v0(xrb.s8, this.A0);
        int f = fn2.f(0.5f, this.n6.m(xrb.I.o()), this.n6.n(xrb.I.o()));
        if (xrb.c1(v0)) {
            return xrb.C(xrb.I.o(), v0, f, i, (bool == null || bool.booleanValue()) ? f : xrb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : xrb.a(-0.2f, 0.2f, xrb.p1(0.7f, f));
    }

    public final void z2() {
        TLRPC.Document e;
        w21 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().M3()) {
                if (S1()) {
                    return;
                }
                Z2(false);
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
                if (j == 0 || (e = wl.e(this.currentAccount, j)) == null || (h = e31.b0(this).h(e, 1, new vs8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void z3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.z0(0, ((view.getTop() - this.a.getMeasuredWidth()) - W1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hl.m : 0), v43.h);
                return;
            } else {
                this.a.z0(0, view.getTop() - c2(), v43.h);
                return;
            }
        }
        boolean z = W1() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < c2() * 0.6f || f < -1000.0f) && this.Q1 > W1() * 0.6f)) {
                this.a.z0(0, (int) (this.Q1 - W1()), v43.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < W1() * 0.6f) {
                this.a.z0(0, (int) this.Q1, v43.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.z0(0, (int) f4, v43.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.z0(0, view.getTop() - c2(), v43.h);
        }
    }

    @Override // bq5
    public final void S() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

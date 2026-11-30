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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ap7, xj3, lla, xo5, hka, jk6 {
    public static final RectF Z6 = new RectF();
    public static final int a7 = gl.M(16.0f);
    public kqb A0;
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
    public io5 C0;
    public ej6 C1;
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
    public mu8 F6;
    public tl G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public tu8 G6;
    public tl H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public jh5 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public int I6;
    public n43 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public Boolean J6;
    public n43 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public TLRPC.TL_emojiStatusCollectible K6;
    public hw9 L;
    public boolean L0;
    public boolean L1;
    public io5 L2;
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
    public du8 N;
    public boolean N0;
    public boolean N1;
    public hnb N2;
    public int N3;
    public int N4;
    public final ui4 N5;
    public int N6;
    public mt8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public wu8 O5;
    public int O6;
    public o5b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public doa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public final k05 Q6;
    public kla R;
    public doa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final ll0 R6;
    public boolean S;
    public doa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final fm0 S5;
    public dg0 S6;
    public xxa T;
    public doa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public xs8 T5;
    public final Paint T6;
    public vs8 U;
    public doa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public Drawable U6;
    public j49 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public j49 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public jh5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public fn2 X6;
    public f36 Y;
    public ImageView Y0;
    public l34 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final ts8 Y5;
    public final int[] Y6;
    public st Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public ss8 Z4;
    public View Z5;
    public es8 a;
    public gr8 a0;
    public a70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public l99 b;
    public xd7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public gs8 c;
    public zw8 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public cu8 d;
    public pu8 d0;
    public ou8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public lu8 e;
    public ym e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final rs8 e6;
    public ps1 f;
    public ns8 f0;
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
    public tc5 h0;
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
    public wt8 j6;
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
    public dk3 l5;
    public final RectF l6;
    public hvb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public nz1 m5;
    public float m6;
    public String n;
    public cv8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public sd7 n6;
    public os8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public ut8 o5;
    public final SparseIntArray o6;
    public eu8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final ts8 p5;
    public int p6;
    public rb0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final bt8 q5;
    public AnimatorSet q6;
    public ps8 r;
    public yo5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public m49 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public kt8 s5;
    public int s6;
    public hvb t0;
    public boolean t1;
    public tq0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public qw8 u0;
    public int u1;
    public uo0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public qs8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public m49 v6;
    public AnimatorSet w;
    public mw8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public final int[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public zu8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final ms8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public CharSequence y6;
    public final Paint z0;
    public boolean z1;
    public qu8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, kla klaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ms8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new ej6();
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
        this.p5 = new ts8(this, (byte) 0);
        this.q5 = new bt8(this);
        this.N5 = new ui4((Object) this, (byte) 24);
        this.R5 = 1.0f;
        this.S5 = new fm0(0, new hr8(this, (byte) 6), t43.h, 380L, true);
        this.Y5 = new ts8(this, (byte) 1);
        this.e6 = new rs8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.w6 = new int[3];
        this.x6 = -1.0f;
        k05 k05Var = new k05();
        this.Q6 = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.R6 = ll0Var;
        this.T6 = new Paint();
        this.Y6 = new int[7];
        this.R = klaVar;
        ll0Var.g = new za9(0, false);
    }

    public static void E1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = Z6;
        if (plc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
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

    public static SpannableStringBuilder O1(String str, int i, kqb kqbVar) {
        int v0 = pqb.v0(i, kqbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ft8 ft8Var = new ft8(9);
        ft8Var.w = str;
        if (ft8Var.c != null) {
            ft8Var.c = null;
            ft8Var.a();
        }
        ft8Var.f = v0;
        ft8Var.n = false;
        spannableStringBuilder.setSpan(ft8Var, 0, spannableStringBuilder.length(), 0);
        ig4[] ig4VarArr = (ig4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ig4.class);
        if (ig4VarArr != null) {
            for (ig4 ig4Var : ig4VarArr) {
                ig4Var.getClass();
                ig4Var.f = pqb.v0(i, kqbVar);
                ig4Var.r = i;
                ig4Var.s = kqbVar;
                ig4Var.n = true;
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
        hd hdVar = new hd(3, null, activity);
        hdVar.j0 = false;
        hdVar.show();
        Utilities.e.c(new zs6((Object) hdVar, z, (Object) activity, (byte) 16));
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

    public static void u3(doa doaVar, boolean z, boolean z2) {
        if (km8.A(doaVar)) {
            doaVar.Y(z, z2);
        } else if (doaVar != null) {
            doaVar.setVisibility(z ? 0 : 8);
        }
    }

    @Override // jk6
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    public final void A1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.W5);
        ts8 ts8Var = this.Y5;
        ts8Var.getClass();
        ts8Var.a(aVar, valueOf);
        if (this.W5 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        ps1 ps1Var = this.f;
        int i = -1;
        if (this.n6 != null) {
            f = -1;
        } else {
            f = en2.f(this.l2, pqb.v0(pqb.mi, this.A0), -1);
        }
        ps1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.n6 == null) {
            i = en2.f(this.l2, pqb.v0(pqb.v8, this.A0), -1);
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
            TLRPC.PhotoSize x = tc4.x(arrayList, ep7.f2, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tc4.y(1000, tL_photos_photo.photo.video_sizes);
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
                tc4.H(this.currentAccount);
                File K = tc4.K(x, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.J2, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = ck9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                ho5.z().O(l, ck9.l(sb2, x.location.local_id, "@50_50"), io5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                tc4.H(this.currentAccount);
                new File(str).renameTo(tc4.K(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                tc4.H(this.currentAccount);
                File K2 = tc4.K(x2, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.K2, null, true, true).renameTo(K2);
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
        this.p2 = (gl.P1() || this.o2 || !this.f0.getImageReceiver().E() || gl.B1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        os8 os8Var = this.o0;
        os8Var.I0 = true;
        os8Var.L0 = this.L2;
        os8Var.r1 = null;
        os8Var.s1 = null;
        os8Var.setCreateThumbFromParent(false);
        d4(true);
        B3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ce7.s5));
        getNotificationCenter().k(ep7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void A3() {
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        wu8 wu8Var = new wu8(this.glassEngine, baseSimpleGlass);
        this.O5 = wu8Var;
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            int i = ou8Var.I;
            boolean z = ou8Var.c;
            if (wu8Var.i != i || wu8Var.j != z) {
                wu8Var.i = i;
                wu8Var.j = z;
                wu8Var.a();
            }
        }
        this.O5.b(this.P5);
        gr8 gr8Var = this.a0;
        if (gr8Var != null) {
            gr8Var.setGlassFactory(this.O5.c);
        }
        zw8 zw8Var = this.c0;
        if (zw8Var != null) {
            zw8Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.i(this.s5, this.simpleActionBar, this.A0);
        vna vnaVar = this.simpleActionBar;
        wu8 wu8Var2 = this.O5;
        ll0 ll0Var = wu8Var2.e;
        m05 m05Var = wu8Var2.f;
        vnaVar.v0 = ll0Var;
        vnaVar.w0 = m05Var;
        vnaVar.setBackground(null);
        this.M5 = awd.l(this.A0);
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
        kt8 kt8Var = this.s5;
        kt8Var.addView(this.H5, kt8Var.indexOfChild(this.Z), que.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new b76(this, (byte) 21));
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
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - gl.M(21.0f));
                this.c2 = gl.S1(0.42f, this.f6[0], l);
                this.a2 = gl.S1(this.k6, this.f6[1], l);
                this.b2 = gl.S1(translationY, this.f6[2], l);
                this.d2 = gl.S1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                xxa xxaVar = this.T;
                if (xxaVar != null) {
                    xxaVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                qs8 qs8Var = this.v0;
                if (qs8Var != null) {
                    qs8Var.invalidate();
                }
                mw8 mw8Var = this.w0;
                if (mw8Var != null) {
                    mw8Var.e = gl.S1(0.0f, this.f6[4], f);
                    this.w0.f = gl.S1(0.0f, this.f6[5], l);
                    mw8 mw8Var2 = this.w0;
                    mw8Var2.h = true;
                    mw8Var2.invalidate();
                }
                mu8 mu8Var = this.F6;
                if (mu8Var != null) {
                    mu8Var.setAlpha((int) gl.S1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * gl.M(42.0f)) - gl.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                float S1 = gl.S1(i2(0), this.f6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - (gl.p * 21.0f)))) + gl.M(1.3f);
                float O = gl.O(22.7f) + floor;
                this.f2 = gl.S1(floor, this.f6[8], l);
                this.h2 = gl.S1(O, this.f6[9], l);
                float M2 = (this.k6 - gl.M(109.0f)) + gl.M(48.0f);
                float S12 = gl.S1(j2(M2, 0, this.f), this.f6[12], l);
                float S13 = gl.S1(j2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(S12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + S13);
                this.r.setTranslationY(this.h2);
                this.e2 = S12;
                this.g2 = S13;
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S14 = gl.S1(i2(1), 1.0f, l);
                this.r.setScaleX(S14);
                this.r.setScaleY(S14);
                J3();
                P3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0));
                O2((int) this.f6[10], l, true);
                gr8 gr8Var = this.a0;
                if (gr8Var != null) {
                    gr8Var.setAlpha(gl.S1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final /* synthetic */ void B2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(io5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                e4();
                cu8 cu8Var = this.d;
                if (cu8Var != null) {
                    cu8Var.f();
                }
                N2(true);
            }
            os8 os8Var = this.o0;
            io5 e = io5.e(this.K2);
            this.L2 = e;
            os8Var.A(e, io5.e(this.J2));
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new zm7(this, str, (byte) 14));
        }
        this.actionBar.u().requestLayout();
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
            tc5 tc5Var = this.h0;
            if (z) {
                tc5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                tc5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        tc5 tc5Var2 = this.h0;
        byte b = 1;
        if (z) {
            tc5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<tc5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(tc5Var2, (Property<tc5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new dt8(this, z, b));
        this.g0.start();
    }

    public final float C1() {
        return Utilities.l((this.Q1 - W1()) / d2());
    }

    public final void C2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w21 Q = e31.b0(this).Q(R.raw.contact_check, 36, sc6.M0(2131746577, null));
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
            ks2.v(null, 2131743526, e31.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = sc6.M0(2131746573, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131746574, null);
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            showDialog(hdVar);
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
        kqb kqbVar = null;
        nx0 i2 = km8.i(getParentActivity(), false, 1, null);
        ax0 ax0Var2 = i2.y0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != pdc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-gl.M(14.0f));
        linearLayout.addView(limitPreviewView, que.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, que.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            s76[] s76VarArr = new s76[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                c21 c21Var = new c21(parentActivity, kqbVar, (byte) 6);
                s76VarArr[i4] = c21Var;
                c21Var.setGravity(17);
                s76VarArr[i4].setTextSize(1, 12.0f);
                nrb.X(s76VarArr[i4], pqb.y6, null);
                nrb.G(s76VarArr[i4], pqb.Xc, null);
                frameLayout.addView(s76VarArr[i4], que.e(-1, -1, ep7.D1));
                s76VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                s76VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                s76VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final sj7 sj7Var = new sj7(s76VarArr, (byte) 20);
            byte b5 = a() == pdc.h(this.currentAccount).e() ? (byte) 1 : b4;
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
                textViewArr = s76VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = sc6.H(',', "StarRatingFuture", max);
                String H2 = sc6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                ax0Var = ax0Var2;
                spannableStringBuilder.append((CharSequence) gl.E2(gl.O2(sc6.M0(2131744835, null), -1, i6, new Runnable() { // from class: xr8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: yr8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = s76VarArr;
                nx0Var = i2;
                nrb.X(s76VarArr[b4], pqb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(gl.T2(sc6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = fg3.k(pdc.t0, a());
                    textView.setText(gl.T2(sc6.a0(null, null, 2131744821, objArr)));
                }
                ax0Var = ax0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = sc6.H(',', "StarRatingFuturePreview1", max);
            String H4 = sc6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) gl.E2(gl.O2(sc6.M0(2131744834, null), -1, 2, new Runnable() { // from class: xr8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    sj7 sj7Var2 = sj7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sj7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sj7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: yr8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    sj7 sj7Var2 = sj7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sj7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sj7Var2.a(Boolean.FALSE);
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
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131744816, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = pqb.G6;
        nrb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, que.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == pdc.h(this.currentAccount).e()) {
            textView3.setText(gl.T2(sc6.M0(2131744817, null)));
            i = 1;
        } else {
            i = 1;
            ck9.r(null, null, 2131744847, new Object[]{fg3.k(pdc.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        nrb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, que.t(-1, -2, 17, 20, 0, 20, 12));
        bn8 bn8Var = new bn8(parentActivity, this.A0);
        bn8Var.a.l(sc6.M0(2131744815, null), false);
        String M0 = sc6.M0(2131744850, null);
        int i8 = pqb.Fi;
        bn8Var.b.setText(sc6.V(null, null, 2131744846, O1(M0, i8, this.A0)));
        bn8Var.d.setVisibility(8);
        ImageView imageView = bn8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        kqb kqbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        nrb.s(imageView, i7, kqbVar2, mode);
        linearLayout.addView(bn8Var, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        bn8 bn8Var2 = new bn8(parentActivity, this.A0);
        bn8Var2.a.l(sc6.M0(2131744814, null), false);
        bn8Var2.b.setText(sc6.V(null, null, 2131744845, O1(sc6.M0(2131744850, null), i8, this.A0)));
        bn8Var2.d.setVisibility(8);
        ImageView imageView2 = bn8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        nrb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(bn8Var2, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        bn8 bn8Var3 = new bn8(parentActivity, this.A0);
        bn8Var3.a.l(sc6.M0(2131744813, null), false);
        String M02 = sc6.M0(2131744848, null);
        int f = pqb.I.o() ? en2.f(0.25f, pqb.v0(pqb.m6, this.A0), -16777216) : pqb.v0(pqb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        ft8 ft8Var = new ft8(9);
        ft8Var.w = M02;
        if (ft8Var.c != null) {
            ft8Var.c = null;
            ft8Var.a();
        }
        ft8Var.f = f;
        ft8Var.n = false;
        spannableStringBuilder3.setSpan(ft8Var, 0, spannableStringBuilder3.length(), 0);
        bn8Var3.b.setText(sc6.V(null, null, 2131744844, spannableStringBuilder3));
        bn8Var3.d.setVisibility(8);
        ImageView imageView3 = bn8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        nrb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(bn8Var3, que.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        d51 d51Var = new d51(this.A0, parentActivity, true);
        d51Var.setOnClickListener(new wy(ax0Var, (byte) 1));
        d51Var.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
        linearLayout.addView(d51Var, que.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        nx0 nx0Var2 = nx0Var;
        nx0Var2.O = linearLayout;
        nx0Var2.show();
    }

    public final void D1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - gl.M(21.0f));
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
        ce7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = fd2.T(this.F2) && !this.F2.megagroup;
        int i = kx5.t1;
        kx5.F0(parentActivity, this, e31.b0(this), z2);
        if (!z || this.P4 != -1) {
            e4();
            cu8 cu8Var = this.d;
            if (cu8Var != null) {
                cu8Var.f();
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
        o3a[] o3aVarArr = new o3a[1];
        Rect rect = gl.Q;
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - gl.M(i);
        float M2 = gl.M(324.0f);
        Point point = gl.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = bwe.b(centerX - (min / 2), 0, point.x - min);
        ws8 ws8Var = new ws8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, o3aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            ws8Var.setExpireDateHint(fg3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            ws8Var.setSelected(l2);
        } else {
            tl tlVar = this.G;
            if (tlVar != null) {
                Drawable drawable = tlVar.f[0];
                if (drawable instanceof vl) {
                    l = Long.valueOf(((vl) drawable).h());
                    ws8Var.setSelected(l);
                }
            }
            l = null;
            ws8Var.setSelected(l);
        }
        ws8Var.setSaveState(3);
        ws8Var.y(this.G, this.f);
        xs8 xs8Var = new xs8(this, ws8Var);
        this.T5 = xs8Var;
        o3aVarArr[0] = xs8Var;
        int[] iArr = new int[2];
        ps1 ps1Var3 = this.f;
        if (ps1Var3 != null) {
            ps1Var3.getLocationOnScreen(iArr);
        }
        o3aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        o3aVarArr[0].a();
    }

    @Override // xj3
    public final boolean E() {
        return false;
    }

    public final void E2(TLRPC.User user, String str, boolean z, boolean z2) {
        hmb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void E3() {
        int i = 0;
        this.O.L0.setReordering(false);
        mt8 mt8Var = this.O;
        pja pjaVar = mt8Var.L0;
        if (mt8Var.y1 != null && pjaVar != null) {
            boolean m0 = mt8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = pjaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = sla.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.E5.animate().translationY(gl.M(69.0f)).setDuration(180L).setInterpolator(t43.h).withEndAction(new b76(this, (byte) 16)).start();
        e31.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    public final void F1() {
        na9 na9Var;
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
                es8 es8Var = this.a;
                View G = es8Var.G(view);
                na9Var = (v89) (G != null ? es8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (na9Var != null ? na9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : bwe.a((-top) / gl.M(12.0f), 0.0f, 1.0f);
            if (this.R5 != a) {
                this.R5 = a;
                U3();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                v89 v89Var = (v89) this.a.L(i3);
                z = v89Var != null && v89Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new ur8(this, b));
                    arrayList.add(ofFloat);
                }
                I1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.U5 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.U5.setInterpolator(t43.f);
                this.U5.addListener(new rs8(this, b));
                this.U5.setDuration(150L);
                this.U5.start();
                ep7.e().k(ep7.u4, Boolean.TRUE);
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
        ce7.s1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void F3() {
        if (!this.q2) {
            ps8 ps8Var = this.r;
            if (ps8Var != null) {
                Object tag = ps8Var.getTag();
                boolean z = tag instanceof Integer;
                ps8 ps8Var2 = this.r;
                if (z) {
                    ps8Var2.setTextColor(z1(pqb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    ps8Var2.setTextColor(z1(pqb.v0(pqb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : pqb.v0(pqb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            hw9 hw9Var = this.L;
            if (hw9Var != null) {
                hw9Var.b(pqb.v0(pqb.h8, this.A0));
            }
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(pqb.v0(pqb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.H(this.n6 == null ? pqb.v0(pqb.v8, this.A0) : -1, false);
                this.actionBar.G(this.n6 != null ? 553648127 : pqb.v0(pqb.f8, this.A0), false);
            }
        }
        L3();
        l4();
    }

    @Override // xo5
    public final void G(float f) {
        tc5 tc5Var = this.h0;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void G1() {
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.setPagesVisibleOverscanTop((this.X5 || this.W5 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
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
            if (this.o2 || gl.P1()) {
                this.a.setPadding(0, c2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                n3(1.0f);
                this.Q1 = c2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    cu8 cu8Var = this.d;
                    if (i >= cu8Var.e.O2) {
                        break;
                    }
                    na9 a = cu8Var.a(null, cu8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((c2() + i2) + currentActionBarHeight));
                es8 es8Var = this.a;
                es8Var.setPadding(0, es8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void G3() {
        f36 f36Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
        gr8 gr8Var = this.a0;
        boolean z = this.G1;
        gr8Var.e = z;
        if (z && this.J1 == 2 && (f36Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * f36Var.getHeight());
            this.a0.setAlpha(this.T1);
            gr8 gr8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            gr8Var2.x = gl.M(74.0f);
            gr8Var2.setTranslationY(measuredWidth);
            gr8Var2.invalidate();
        } else {
            gr8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - gl.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(gl.M(74.0f), M - f);
            gr8 gr8Var3 = this.a0;
            gr8Var3.x = min;
            gr8Var3.setTranslationY(M - min);
            gr8Var3.invalidate();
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

    @Override // hka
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
            long j2 = pdc.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.x6 = (1.0f - f3) * f2;
            } else {
                this.x6 = f2 * f3;
            }
        } else {
            ps8 ps8Var = this.r;
            this.x6 = ps8Var == null ? 0.0f : ps8Var.getAlpha();
        }
        boolean z = this.e1 == pdc.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = gl.M(28.0f) * this.x6;
            ps8 ps8Var2 = this.r;
            if (ps8Var2 != null) {
                ps8Var2.setTranslationX(f2(this.B6, this.D6));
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
        mu8 mu8Var = this.F6;
        if (mu8Var != null) {
            mu8Var.e = 1.0f - f;
            mu8Var.invalidateSelf();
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
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.X5 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            doa doaVar = this.U0;
            if (doaVar.G.getWidth() != 0 && !doaVar.e.isFocused()) {
                doaVar.e.requestFocus();
                gl.F3(doaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        doa doaVar2 = this.T0;
        if (doaVar2 != null) {
            doaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.C(this.V1 < 0.5f);
        doa doaVar3 = this.T0;
        if (doaVar3 != null) {
            doaVar3.setAlpha(f2);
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
        xxa xxaVar = this.T;
        if (xxaVar != null) {
            xxaVar.setVisibility(!this.X5 && this.d6);
        }
    }

    public final void I2() {
        b77.b(getParentActivity(), this.currentAccount, a(), true, null, new b76(this, (byte) 23), this.A0);
    }

    public final void I3() {
        if (this.y5 != null) {
            mt8 mt8Var = this.O;
            boolean z = ((mt8Var == null || !mt8Var.isAttachedToWindow()) ? (float) gl.M(72.0f) : ((float) gl.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            fm0 fm0Var = this.S5;
            fm0Var.a(z, true);
            float f = fm0Var.e;
            this.y5.setTranslationY(gl.V1(f, gl.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            w21 w21Var = w21.x;
            if (w21Var != null) {
                w21Var.l();
            }
        }
    }

    public final void J1(int i) {
        boolean t0 = sla.t0(this.O.getClosestTab());
        if (i == this.L6 && t0 == this.M6) {
            return;
        }
        this.L6 = i;
        this.M6 = t0;
        if (t0) {
            d51[] d51VarArr = this.C5;
            if (i > 0) {
                d51VarArr[0].i(sc6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                d51VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !ce7.s1(this.currentAccount).k5()) {
            this.C5[0].i(sc6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void J2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ps1 ps1Var) {
        io5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            n01.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        on8 on8Var = new on8(this, this.currentAccount, user, null, null, this.A0);
        ps1Var.getLocationOnScreen(new int[2]);
        on8Var.q2 = ps1Var.i0;
        on8Var.r2 = ps1Var.j0;
        on8Var.u2 = ps1Var.getScaleX();
        on8Var.s2 = ps1Var.getLeft();
        on8Var.t2 = ps1Var.getTop();
        on8Var.v2 = ps1Var;
        Drawable rightDrawable = ps1Var.getRightDrawable();
        tl tlVar = this.G;
        if (rightDrawable == tlVar && tlVar != null) {
            Drawable drawable = tlVar.f[0];
            if (drawable instanceof vl) {
                on8Var.u2 *= 0.98f;
                TLRPC.Document document = ((vl) drawable).e;
                if (document != null) {
                    de0 de0Var = new de0(getParentActivity());
                    wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = io5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && y57.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = io5.b(document);
                        str = "160_160";
                    }
                    io5 io5Var = b;
                    String str2 = str;
                    de0Var.setLayerNum(7);
                    de0Var.setRoundRadius(gl.M(4.0f));
                    de0Var.k(io5Var, str2, io5.c(x, document), "140_140", d, document);
                    if (((vl) this.G.f[0]).c()) {
                        de0Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        on8Var.x2 = y57.i1(document);
                    } else {
                        on8Var.x2 = y57.i1(document);
                    }
                    on8Var.w2 = de0Var;
                    on8Var.z2 = true;
                }
            }
        }
        showDialog(on8Var);
    }

    public final void J3() {
        jh5 jh5Var = this.H6;
        if (jh5Var != null) {
            jh5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-jh5Var.getPaddingLeft()));
            float T1 = gl.T1(this.m2, this.n2);
            this.H6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - gl.M(24.0f)) + gl.V1(T1, gl.M(6.0f), -gl.M(12.0f)));
            this.H6.i(en2.f(T1, this.I6, 1342177280));
            boolean z = this.Q1 >= ((float) gl.M(82.0f));
            Boolean bool = this.J6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.H6.animate();
                this.J6 = Boolean.valueOf(z);
                km8.t(animate.alpha(z ? 1.0f : 0.0f), t43.g, 200L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (fd2.q0(r1, ce7.s1(r1).h4.f(r2.id, r13)) != false) goto L166;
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
        yo5 yo5Var;
        gr8 gr8Var;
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
                if (this.g1 == 0 && fd2.w(1, M0)) {
                    L1(context);
                }
                if (fd2.T(M0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!fd2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (fd2.N(M0) || (M0.megagroup && fd2.w(1, M0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (fd2.w(14, M0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? sc6.M0(2131744553, null) : sc6.M0(2131744551, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, sc6.M0(2131744541, null));
                                }
                                dd2 g1 = getMessagesController().g1(this.f1, false, null);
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
                        this.T0.e(19, R.drawable.msg_stats, sc6.M0(2131744541, null));
                        dd2 g12 = getMessagesController().g1(this.f1, false, null);
                        this.M0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !fd2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && fd2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, sc6.M0(2131747529, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, sc6.M0(2131747529, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (fd2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, sc6.M0(2131752955, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = g11.a;
                        if (getMessagesController().N3()) {
                            z14 = false;
                        } else {
                            wza.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, sc6.M0(2131746355, null));
                            doa doaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            doaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, sc6.M0(2131743199, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131748750, null));
                            this.T0.e(45, R.drawable.msg_delete, sc6.M0(2131752388, null)).c(pqb.q7, pqb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131748750, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        yo5Var = this.r0;
                        doa doaVar2 = this.T0;
                        if (yo5Var == null) {
                        }
                        if (p2()) {
                        }
                        if (this.e1 != 0) {
                            a8 e = this.T0.e(24, R.drawable.msg_report, sc6.M0(2131745950, null));
                            int i2 = pqb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, sc6.M0(2131748489, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        gr8Var = this.a0;
                        if (gr8Var == null) {
                        }
                        W3(z);
                        h4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || fd2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, sc6.M0(2131745477, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && fd2.e(i3, M0, ce7.s1(i3).h4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, sc6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131748737, null));
                        this.T0.e(45, R.drawable.msg_delete, sc6.M0(2131751487, null)).c(pqb.q7, pqb.p7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131748737, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    yo5Var = this.r0;
                    doa doaVar22 = this.T0;
                    if (yo5Var == null) {
                        doaVar22.e(33, R.drawable.msg_openprofile, sc6.M0(2131745262, null));
                        this.T0.e(21, R.drawable.msg_gallery, sc6.M0(2131745649, null));
                        this.T0.e(35, R.drawable.msg_delete, sc6.M0(2131751555, null));
                    } else {
                        doaVar22.e(21, R.drawable.msg_gallery, sc6.M0(2131745649, null));
                    }
                    if (p2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        a8 e2 = this.T0.e(24, R.drawable.msg_report, sc6.M0(2131745950, null));
                        int i22 = pqb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, sc6.M0(2131748489, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    gr8Var = this.a0;
                    if (gr8Var == null) {
                        gr8Var.G = true;
                        gr8Var.o(4, z3);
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
                                    if (fd2.c0(M02) || fd2.n0(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!fd2.T(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        gr8 gr8Var2 = this.a0;
                        if (gr8Var2.G) {
                            gr8Var2.G = z16;
                            gr8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    W3(z);
                    h4(z16);
                }
                if (this.v2 != null) {
                    if (fd2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, sc6.M0(2131744551, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    dd2 g13 = getMessagesController().g1(this.f1, false, null);
                    this.M0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (fd2.w(1, M0)) {
                            this.O0 = true;
                        }
                        if (!fd2.k0(M0) && !fd2.l0(M0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || fd2.N(M0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, sc6.M0(2131745477, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131751530, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (fd2.w(1, M0)) {
                }
                if (!fd2.k0(M0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, sc6.M0(2131745477, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, sc6.M0(2131751530, null));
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
            yo5Var = this.r0;
            doa doaVar222 = this.T0;
            if (yo5Var == null) {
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
            gr8Var = this.a0;
            if (gr8Var == null) {
            }
            W3(z);
            h4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (cec.D(X1)) {
            if (this.s1) {
                gr8 gr8Var3 = this.a0;
                if (gr8Var3 != null) {
                    this.O0 = !(gr8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, sc6.M0(2131751235, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, sc6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, sc6.M0(2131746399, null));
            K3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, sc6.M0(2131746339, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, sc6.M0(2131746398, null));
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
                    this.T0.e(3, R.drawable.msg_share, sc6.M0(2131745181, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? sc6.M0(2131753678, null) : sc6.M0(2131743558, null));
                this.T0.e(4, R.drawable.msg_edit, sc6.M0(2131751239, null));
                this.T0.e(5, R.drawable.msg_delete, sc6.M0(2131751509, null));
            } else if (ce7.K2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, sc6.M0(2131743558, null));
                }
                this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    L1(context);
                }
                this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                boolean z21 = this.s2;
                doa doaVar3 = this.T0;
                if (z21) {
                    doaVar3.e(10, R.drawable.msg_share, sc6.M0(2131752955, null));
                    z17 = true;
                } else {
                    doaVar3.e(1, R.drawable.msg_addcontact, sc6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, sc6.M0(2131745181, null));
                }
                boolean z22 = this.s2;
                doa doaVar4 = this.T0;
                if (z22) {
                    doaVar4.e(44, R.drawable.menu_privacy_policy, sc6.M0(2131752986, null));
                    boolean n2 = n2();
                    doa doaVar5 = this.T0;
                    if (n2) {
                        doaVar5.S(44);
                    } else {
                        doaVar5.u(44);
                    }
                    a8 e3 = this.T0.e(24, R.drawable.msg_report, sc6.M0(2131745950, null));
                    int i4 = pqb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    doa doaVar6 = this.T0;
                    if (z23) {
                        doaVar6.e(2, R.drawable.msg_retry, sc6.M0(2131752968, null));
                    } else {
                        doaVar6.e(2, R.drawable.msg_block2, sc6.M0(2131751531, null)).c(i4, i4);
                    }
                } else {
                    doaVar4.e(2, R.drawable.msg_block, !this.k1 ? sc6.M0(2131753678, null) : sc6.M0(2131743558, null));
                }
                if (!cec.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = g11.a;
                        if (!X1.self || X1.bot || ce7.K2(X1) || getMessagesController().N3()) {
                            z18 = false;
                        } else {
                            wza.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, sc6.M0(2131746356, null));
                            z18 = true;
                        }
                        if (getMessagesController().l4.v0.f && !ce7.K2(X1) && !cec.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, sc6.M0(2131742640, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, sc6.M0(2131744561, null));
                        doa doaVar7 = this.T0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                        doaVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, sc6.M0(2131751385, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, sc6.M0(2131751107, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, sc6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!cec.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = g11.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().l4.v0.f) {
                        this.T0.e(48, R.drawable.ic_gram, sc6.M0(2131742640, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, sc6.M0(2131744561, null));
                    doa doaVar72 = this.T0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.e1);
                    doaVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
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
        yo5Var = this.r0;
        doa doaVar2222 = this.T0;
        if (yo5Var == null) {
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
        gr8Var = this.a0;
        if (gr8Var == null) {
        }
        W3(z);
        h4(z16);
    }

    public final void K2(boolean z) {
        boolean c0 = fd2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        ij.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new hr8(this, (byte) 10));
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
        drawable.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.W6 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new b78(drawable, drawable2, gl.M(1.0f), -gl.M(1.0f)));
    }

    public final void L1(Context context) {
        int i;
        this.a1 = new a70(context, this.T0.getPopupLayout().getSwipeBack(), new jj3((Object) this, (byte) 28), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = pqb.v0(pqb.n6, this.A0);
            a70 a70Var = this.a1;
            s76 s76Var = (s76) a70Var.e;
            if (s76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) sc6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) gl.L2(sc6.M0(2131753832, null), v0, new oz(a70Var, (byte) 4)));
                s76Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        hvb a = hvb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, sc6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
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
        tu8 tu8Var = this.G6;
        if (tu8Var != null) {
            tu8Var.b(this.z2);
            this.G6.invalidate();
        } else {
            tu8 tu8Var2 = new tu8(this, this.z2);
            this.G6 = tu8Var2;
            ((FrameLayout) this.fragmentView).addView(tu8Var2, que.e(-1, -1, 55));
        }
    }

    public final boolean M2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void M3(float f) {
        int S0;
        sd7 sd7Var = this.n6;
        if (sd7Var != null) {
            S0 = en2.f(0.25f, sd7Var.m(pqb.I.o()), -1);
        } else {
            S0 = gl.S0(this.W5, 1.0f, pqb.v0(pqb.qi, this.A0), pqb.v0(pqb.Fj, this.A0));
        }
        int f2 = en2.f(f, S0, -1);
        int i = pqb.Fj;
        int f3 = en2.f(Math.max(this.W5, this.G5), f2, pqb.v0(i, this.A0));
        tl tlVar = this.G;
        if (tlVar != null) {
            tlVar.k(Integer.valueOf(f3));
        }
        tl tlVar2 = this.H;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(en2.f(this.W5, en2.f(f, S0, -1711276033), pqb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        tc5 tc5Var = this.h0;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(0.0f);
    }

    public final void N1(Context context) {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            gl.C2(vnaVar);
        }
        ct8 ct8Var = new ct8(this, context, this.A0);
        this.simpleActionBar = ct8Var;
        ct8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        byte b = 4;
        this.simpleActionBar.setMenuOverlayProvider(new yf0(this, b));
        boolean z = this.J0;
        vna vnaVar2 = this.simpleActionBar;
        if (z) {
            vnaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(sc6.M0(2131746219, null));
        } else {
            vnaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, b));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 6));
    }

    public final void N2(boolean z) {
        float f;
        float f2;
        de0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
        float C1 = C1();
        R3();
        es8 es8Var = this.a;
        if (es8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) es8Var.getLayoutParams();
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
                this.a0.o(2, (!fd2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            k4(z);
            float translationY = this.actionBar.getTranslationY() + (ck9.v(C1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? gl.m : 0) - gl.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                qw8 qw8Var = this.u0;
                if (qw8Var != null) {
                    f4 = -gl.M(29.0f);
                    po7 po7Var = qw8Var.n;
                    if (po7Var != null && po7Var.c) {
                        f4 = po7Var.e.centerY();
                    }
                } else {
                    f4 = -gl.M(29.0f);
                }
                this.b2 = gl.S1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - gl.M(21.0f)), C1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = c2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float w = uv6.w(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - d2(), 1.0f, 0.0f);
                this.i2 = w;
                f2 = 18.0f;
                this.c2 = (gl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                qs8 qs8Var = this.v0;
                if (qs8Var != null) {
                    qs8Var.invalidate();
                }
                mw8 mw8Var = this.w0;
                if (mw8Var != null) {
                    mw8Var.invalidate();
                }
                float min = Math.min(gl.O(2000.0f), Math.max(gl.O(1100.0f), Math.abs(this.j2))) / gl.O(1100.0f);
                W1();
                boolean z2 = this.p2;
                int i = ep7.u4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        ep7.e().k(i, Boolean.TRUE);
                        doa doaVar = this.T0;
                        if (doaVar != null) {
                            doaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        doa doaVar2 = this.U0;
                        if (doaVar2 != null) {
                            doaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float T1 = gl.T1(this.m2, fArr);
                        fArr[0] = T1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(t43.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((T1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(pqb.v0(pqb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof zfc;
                            ns8 ns8Var = this.f0;
                            if (z4) {
                                ns8Var.b0 = false;
                            } else {
                                ns8Var.b0 = true;
                                ns8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new rs8(this, (byte) 5));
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
                            doa doaVar3 = this.T0;
                            if (p2) {
                                doaVar3.u(21);
                            } else {
                                doaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        doa doaVar4 = this.U0;
                        if (doaVar4 != null) {
                            doaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        ep7.e().k(i, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float T12 = gl.T1(this.m2, fArr);
                        fArr[0] = T12;
                        fArr[1] = 1.0f;
                        qs8 qs8Var2 = this.v0;
                        if (qs8Var2 == null || qs8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(t43.j);
                            this.k2.setDuration((long) (((1.0f - T12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new g94());
                            this.k2.setDuration((long) ((((1.0f - T12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new rs8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.A0(((m.getTop() - this.a.getMeasuredWidth()) - W1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        float M = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * gl.M(50.0f) : 0.0f;
                        this.f.setTranslationX(gl.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - W1()) - gl.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(f2(gl.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(g2((((f7 - W1()) - gl.O(10.0f)) - this.r.getBottom()) + M));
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
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - (gl.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = gl.V1(this.T1, 42, ep7.T1) / 100.0f;
                this.d2 = 0.0f;
                qs8 qs8Var3 = this.v0;
                if (qs8Var3 != null) {
                    qs8Var3.setExpandProgress(1.0f);
                }
                mw8 mw8Var2 = this.w0;
                if (mw8Var2 != null) {
                    mw8Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, this.T1));
                this.Y.setTranslationX(gl.S1(f8, 0.0f, this.T1));
                this.Y.setTranslationY(gl.S1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - gl.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                ns8 ns8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                ns8Var2.I = f9;
                ns8Var2.J = f10;
                ns8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.H(en2.f(this.T1, this.n6 != null ? -1 : pqb.v0(pqb.v8, this.A0), -1), false);
                hw9 hw9Var = this.L;
                if (hw9Var != null) {
                    hw9Var.b(en2.f(this.T1, pqb.v0(pqb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.n6 == null ? en2.f(this.T1, pqb.v0(pqb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                n43 n43Var = this.J;
                if (n43Var != null) {
                    n43Var.a(this.T1);
                    this.f.invalidate();
                }
                n43 n43Var2 = this.K;
                if (n43Var2 != null) {
                    n43Var2.a(this.T1);
                    this.f.invalidate();
                }
                M3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) gl.S1(gl.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) gl.S1(gl.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                J3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = gl.V1(C1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    qw8 qw8Var2 = this.u0;
                    this.c2 = gl.S1(qw8Var2 != null ? qw8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, C1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - C1;
                }
                gr8 gr8Var = this.a0;
                if (gr8Var != null) {
                    if (this.G1) {
                        gr8Var.setAlpha(this.T1);
                    } else {
                        gr8Var.setAlpha(f3);
                    }
                }
                qs8 qs8Var4 = this.v0;
                if (qs8Var4 != null) {
                    qs8Var4.invalidate();
                }
                mw8 mw8Var3 = this.w0;
                if (mw8Var3 != null) {
                    mw8Var3.h = this.G1;
                    float l = Utilities.l((C1 - 0.3f) / 0.7f);
                    if (mw8Var3.f != l) {
                        mw8Var3.f = l;
                        mw8Var3.invalidate();
                    }
                }
                float S1 = this.G1 ? gl.S1(i2(0), 1.12f, C1) : (0.12f * C1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    V1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M2 = (((this.c2 * 100.0f) / 42.0f) * gl.M(42.0f)) - gl.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + M2);
                    this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + M2);
                    this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M2);
                    this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + M2);
                    this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M2);
                    this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M2);
                    this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M2);
                    this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    rs8 rs8Var = this.e6;
                    valueAnimator4.removeListener(rs8Var);
                    this.k2.addListener(rs8Var);
                }
                float O = ((gl.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : C1)) + ((float) Math.floor(translationY));
                this.f2 = me4.A(1.0f, this.T1, 0.0f, (gl.M(7.0f) * C1) + gl.M(1.3f) + O);
                this.h2 = (((float) Math.floor(gl.p * 11.0f)) * C1) + O + gl.M(24.0f);
                float M3 = this.G1 ? (this.k6 - gl.M(109.0f)) + gl.M(48.0f) : -gl.O(46.0f);
                mu8 mu8Var = this.F6;
                if (mu8Var != null) {
                    mu8Var.setAlpha((int) (255.0f * C1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S12 = this.G1 ? gl.S1(i2(1), 1.0f, C1) : 1.0f;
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
                    min2 = gl.S1(j2(M3, 0, this.f), min2, C1);
                    min3 = gl.S1(j2(M3, 1, this.r), min3, C1);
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
                int min4 = Math.min(layoutParams5.width, (int) ((((gl.P1() ? gl.M(490.0f) : gl.q.x) - gl.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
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
                int M = !gl.P1() ? gl.M(490.0f) : gl.q.x;
                vna vnaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(gl.M(64.0f), (vnaVar == null ? vnaVar.v().getTargetPillWidth() : gl.M(46.0f)) + gl.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (gl.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                t43 t43Var = t43.i;
                int V1 = gl.V1(t43Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(V1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - gl.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int V12 = gl.V1(t43Var.getInterpolation(f), max, i2);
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
        if (!gl.P1()) {
        }
        vna vnaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(gl.M(64.0f), (vnaVar2 == null ? vnaVar2.v().getTargetPillWidth() : gl.M(46.0f)) + gl.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        t43 t43Var2 = t43.i;
        int V13 = gl.V1(t43Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(V13);
        if (z) {
        }
        int V122 = gl.V1(t43Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(V122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void O3() {
        if (this.q1 || !fd2.c0(this.F2)) {
            return;
        }
        dr7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.c(new df2((Object) notificationsController, -this.f1, (Object) new zr8(this, (byte) 0), (byte) 6));
    }

    @Override // lla
    public final void P() {
        kla klaVar;
        mt8 mt8Var = this.O;
        if (mt8Var != null && (klaVar = this.R) != null) {
            mt8Var.setNewMediaCounts(klaVar.c);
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
        ofFloat.addUpdateListener(new ur8(this, b));
        this.q6.playTogether(arrayList);
        this.q6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.q6.addListener(new rs8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void P3(float f) {
        du8 du8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((du8Var = this.N) != null && (valueAnimator = du8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            ou8Var.F.setTranslate(0.0f, this.b2 - ou8Var.y);
            ou8 ou8Var2 = this.d1;
            RadialGradient radialGradient = ou8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(ou8Var2.F);
            }
            this.d1.invalidate();
        }
        N3();
        G3();
        Z3();
    }

    public final void Q1(int i, View view) {
        gv5 K = gv5.K(this, view);
        K.Z(this.a.Y0(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, sc6.M0(2131751724, null), new b76(this, (byte) 4), this.w2 != null);
        K.b(R.drawable.msg_edit, sc6.M0(2131751292, null), new b76(this, (byte) 5), false);
        K.b(R.drawable.msg_delete, sc6.M0(2131746040, null), new vf7((Object) this, i, (byte) 9), true);
        K.c0();
    }

    public final void Q2(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !ce7.K2(X1)) {
                if (!this.k1 || z) {
                    ij.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new bs8(this, X1));
                    return;
                } else {
                    getMessagesController().t5(new b76(this, (byte) 25), this.e1);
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
                ij.g0(this, this.e1, X1, null, this.E2, false, null, new bf1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = sc6.M0(2131753677, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(sc6.a0("AreYouSureBlockContact2", null, 2131754104, uv2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(sc6.M0(2131753678, null), new hr8(this, (byte) 9));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, this.A0);
            }
        }
    }

    public final void Q3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        qw8 qw8Var = this.u0;
        if (z) {
            qw8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            qw8Var.setHideProgress(this.d2);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null && this.J1 != 2) {
            float f = this.d2;
            qs8Var.setAlpha(f > 0.0f ? gl.S1(1.0f, 0.0f, gl.y1(f, 0.0f, 0.5f)) : 1.0f);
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
                String M0 = sc6.M0(2131751724, null);
                String M02 = sc6.M0(2131743839, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = sc6.M0(2131753706, null);
                    }
                } else if (i == this.P3) {
                    str = rv7.i0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = sc6.M0(2131746384, null);
                    M02 = sc6.M0(2131752734, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = sc6.M0(2131746379, null);
                    M02 = sc6.M0(2131752666, null);
                } else if (i == this.M3) {
                    str = cec.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = sc6.M0(2131746397, null);
                    M02 = sc6.M0(2131743312, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = sc6.M0(2131747014, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.b0(this.w2.birthday);
                    M02 = sc6.M0(2131753701, null);
                } else {
                    str = null;
                }
                gv5 K = gv5.K(this, view);
                K.Z(this.a.Y0(view, false));
                K.w = false;
                K.i = (byte) 3;
                byte b2 = 6;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, sc6.M0(2131746375, null), new b76(this, b2), false);
                    }
                    K.b(R.drawable.msg_map, sc6.M0(2131746377, null), new b76(this, (byte) 8), false);
                }
                byte b3 = 11;
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new a88(this, str, M02, b3), false);
                }
                final byte b4 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, sc6.M0(2131746383, null), new b76(this, (byte) 9), false);
                    K.b(R.drawable.msg_delete, sc6.M0(2131746382, null), new Runnable(this) { // from class: or8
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
                                    String M03 = sc6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131752736, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() { // from class: qr8
                                        @Override // ed
                                        public final void w(hd hdVar2, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131752668, null);
                                    final byte b7 = 1;
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() { // from class: qr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, sc6.M0(2131746378, null), new b76(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, sc6.M0(2131746376, null), new Runnable(this) { // from class: or8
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
                                    String M03 = sc6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131752736, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() { // from class: qr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131752668, null);
                                    final byte b7 = 1;
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() { // from class: qr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, sc6.M0(2131746339, null), new b76(this, b3), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, sc6.M0(2131746396, null), new b76(this, (byte) 12), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, sc6.M0(2131746365, null), new b76(this, (byte) 13), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, sc6.M0(2131746444, null), new Runnable(this) { // from class: nr8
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
                                    profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = sc6.M0(2131753702, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar2, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131746401, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131746402, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, sc6.M0(2131746040, null), new Runnable(this) { // from class: nr8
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
                                    profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = sc6.M0(2131753702, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131746401, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131746402, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    if (M03 != null && fd2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, sc6.M0(2131746400, null), new wp8(this, M03, b2), false);
                    }
                    K.b(R.drawable.msg_edit, sc6.M0(2131746403, null), new b76(this, (byte) 7), false);
                    final byte b5 = 2;
                    K.b(R.drawable.msg_delete, sc6.M0(2131746040, null), new Runnable(this) { // from class: nr8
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
                                    profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = sc6.M0(2131753702, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M032;
                                    hdVar.U = sc6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131746401, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131746402, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() { // from class: pr8
                                        @Override // ed
                                        public final void w(hd hdVar22, int i2) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                    profileActivity2.Y3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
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
                pnc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            dd2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                pnc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                cx5.E0(getParentActivity(), -chat.id, accountInstance, new n68((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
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
        if ((this.J0 || (!gl.P1() && !this.o2)) && this.f0.getImageReceiver().E() && !gl.B1()) {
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
                es8 es8Var = this.a;
                View G = es8Var.G(view);
                na9 U = G != null ? es8Var.U(G) : null;
                if (U != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(U.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.z0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t43.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void S2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !cec.c(userFull)) {
            if (this.F2 != null) {
                lh5.h.a();
            }
            showDialog(new vy4(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                b00.v(sc6.a0(null, null, 2131743389, fg3.s(a())), e31.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void S3() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int W1 = W1();
            f = W1 > 0 ? bwe.a(1.0f - (this.Q1 / W1), 0.0f, 1.0f) : bwe.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.G5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.G5 = f;
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(this.J5);
            }
            ps8 ps8Var = this.r;
            if (ps8Var != null) {
                ps8Var.setTextColor(this.K5);
            }
            L3();
            if (z) {
                ep7.e().k(ep7.u4, Boolean.TRUE);
            }
            ou8 ou8Var = this.d1;
            if (ou8Var != null) {
                ou8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        V3();
        U3();
    }

    @Override // xo5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1((xo5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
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
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new zs6((Object) this, z, (Object) zArr, (byte) 15), new zf((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        ep7.e().k(ep7.L4, new Object[0]);
    }

    public final void T3() {
        mt8 mt8Var = this.O;
        if (mt8Var == null || this.b6 == 0) {
            return;
        }
        int topPanelShift = mt8Var.getTopPanelShift();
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

    @Override // hka
    public final void U() {
        int i;
        int i2;
        mt8 mt8Var = this.O;
        if (mt8Var == null || this.r == null) {
            return;
        }
        int closestTab = mt8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    w3(sc6.M0(2131745129, null));
                    return;
                } else {
                    w3(sc6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                w3(sc6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                w3(sc6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            w3(sc6.G(i2, "Photos", new Object[0]) + ", " + sc6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                w3(sc6.M0(2131750783, null));
                return;
            } else {
                w3(sc6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                w3(sc6.M0(2131743167, null));
                return;
            } else {
                w3(sc6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                w3(sc6.M0(2131745131, null));
                return;
            } else {
                w3(sc6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                w3(sc6.M0(2131748065, null));
                return;
            } else {
                w3(sc6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                w3(sc6.M0(2131754875, null));
                return;
            } else {
                w3(sc6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            w3(sc6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            w3(this.r.getText());
            return;
        }
        if (closestTab == 8 || sla.t0(closestTab)) {
            boolean z = this.s2;
            mt8 mt8Var2 = this.O;
            if (z) {
                w3(mt8Var2.O(false));
                return;
            } else if (mt8Var2.W(closestTab) > 0) {
                w3(sc6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                w3(sc6.M0(2131746344, null));
                return;
            }
        }
        if (closestTab == 13) {
            w3(this.O.O(true));
            return;
        }
        if (closestTab == 9) {
            w3(sc6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            ed7 L0 = ce7.s1(this.currentAccount).L0(a());
            w3(sc6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                pia piaVar = this.O.b0;
                w3(sc6.H(',', "ProfileGiftsCount", piaVar != null ? piaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        w3(sc6.M0(2131745123, null));
                        return;
                    } else {
                        w3(sc6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        wv9 F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            vv9 vv9Var = (vv9) arrayList.get(i10);
            if (vv9Var.a == a) {
                i = vv9Var.e;
                break;
            }
            i10++;
        }
        w3(sc6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final boolean U1() {
        vl5 vl5Var;
        if (this.J1 == 0 || (vl5Var = this.parentLayout) == null || vl5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof cv1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= gl.M(76.0f)) goto L23;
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
        } else if (sc6.a0) {
        }
        if (sc6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f)) {
            wc2 wc2Var = new wc2(getParentActivity(), this.currentAccount, null, true, new hh2((Object) this, j3, (byte) 5), this.A0);
            wc2Var.e(j3, this.g1, this.n5);
            if (gl.P1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - gl.M(12.0f);
            }
            wc2Var.d(this, view, f3, f4, z);
            return;
        }
        pq7 pq7Var = (pq7) view;
        boolean z3 = pq7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = dr7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = ce7.s1(i).X3.edit();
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
            SharedPreferences.Editor edit2 = ce7.s1(i).X3.edit();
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
        pq7Var.setChecked(z4);
        a4(true);
    }

    public final void U3() {
        if (this.H5 == null || this.Z5 == null) {
            return;
        }
        mt8 mt8Var = this.O;
        boolean z = mt8Var != null && mt8Var.getParent() == this.a && this.O.isAttachedToWindow();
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
            v = gl.S1(this.k6, v, this.T1);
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
                    str = String.format("https://" + getMessagesController().N2 + "/%s", cec.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, cec.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", fd2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, fd2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, sc6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void V3() {
        if (this.simpleActionBar == null || this.M5 == null) {
            return;
        }
        wu8 wu8Var = this.O5;
        if (wu8Var != null) {
            float e2 = e2();
            if (wu8Var.l != e2) {
                wu8Var.l = e2;
                wu8Var.a();
            }
        }
        int f = en2.f(e2(), this.I5, pqb.v0(pqb.G6, this.A0));
        if (this.L5 != f) {
            this.L5 = f;
            vna vnaVar = this.simpleActionBar;
            vnaVar.s0 = true;
            vnaVar.m0 = f;
            vnaVar.updateColors();
        }
        int Q1 = this.N5.Q1();
        if (this.Q5 != Q1) {
            this.Q5 = Q1;
            this.simpleActionBar.M();
        }
    }

    @Override // hka
    public final boolean W() {
        return this.A1;
    }

    public final int W1() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return gl.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void W2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new z19(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (cec.c(this.w2)) {
            b00.v(sc6.a0(null, null, 2131743389, fg3.s(this.e1)), e31.b0(this), R.raw.error, 36);
        } else {
            showDialog(new vy4(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void W3(boolean z) {
        mt8 mt8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.X5 && ((mt8Var = this.O) == null || !mt8Var.o0());
            boolean z4 = this.q2;
            u3(this.Q0, z3 && !z4 && this.M0, z);
            u3(this.R0, z3 && !z4 && this.N0, z);
            u3(this.S0, z3 && this.O0, z);
            mt8 mt8Var2 = this.O;
            boolean z5 = (mt8Var2 == null || mt8Var2.J == null || !mt8Var2.f0(mt8Var2.getClosestTab()) || this.O.o0()) ? false : true;
            u3(this.T0, z3, z && !z5);
            mt8 mt8Var3 = this.O;
            if (mt8Var3 != null) {
                boolean z6 = this.X5;
                if (z && !z5) {
                    z2 = true;
                }
                if (mt8Var3.q2 != z6) {
                    mt8Var3.q2 = z6;
                    mt8Var3.B(z, z2);
                }
            }
        }
    }

    public final int X1(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof zfc ? ((zfc) imageReceiver.t()).a.a() : gl.p(this.f0.getImageReceiver().n());
    }

    public final void X2() {
        j49 j49Var;
        if (this.e1 == 0) {
            b3();
            return;
        }
        if (this.r0 == null) {
            a3();
            return;
        }
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        if (X1 != null) {
            yo5 yo5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            yo5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new b76(this, (byte) 24), new gn8(this, (byte) 2), 0);
            this.V.H(0);
            this.V.K(43);
            this.W.H(0);
            this.W.K(43);
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                dr8 i = gr8.i(14, gr8Var.a);
                if (i != null && (j49Var = i.k) != null) {
                    j49Var.start();
                }
            } else {
                this.s.d();
            }
            hnb hnbVar = this.N2;
            if (hnbVar != null) {
                hnbVar.getImageView().d();
            }
        }
    }

    public final void X3() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = cec.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(sc6.M0(z ? 2131746339 : 2131746338, null));
        this.W0.setVisibility(cec.p(X1) == null ? 8 : 0);
    }

    public final tl Y1(long j) {
        if (this.H == null) {
            tl tlVar = new tl(gl.M(17.0f), 2, this.f, false);
            this.H = tlVar;
            int M = gl.M(1.0f);
            tlVar.J = 0;
            tlVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        tl tlVar2 = this.H;
        if (j != 0) {
            tlVar2.j(j, false);
        } else {
            tlVar2.g(null, false);
        }
        L3();
        return this.H;
    }

    public final void Y2() {
        Bundle l = ks2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        pd5 pd5Var = new pd5(l);
        TLRPC.ChatFull chatFull = this.v2;
        pd5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            ej6 ej6Var = new ej6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                ej6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            pd5Var.K = ej6Var;
        }
        pd5Var.y = new hr8(this, (byte) 8);
        presentFragment(pd5Var);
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
            es8 es8Var = this.a;
            if (es8Var.H) {
                es8Var.post(new q58((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        pt8 pt8Var = new pt8(this);
        pt8Var.a = this.O2;
        pt8Var.e(pt8Var.b);
        ArrayList arrayList = pt8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = pt8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        pt8Var.f = this.x4;
        pt8Var.g = this.y4;
        if (z) {
            b4(false);
        }
        i3();
        e4();
        pt8Var.e(pt8Var.c);
        try {
            zz7.a(pt8Var, true).c(this.d);
        } catch (Exception e) {
            yc4.g(e, true);
            this.d.f();
        }
        int i = this.r6;
        if (i >= 0) {
            this.c.g1(i, this.s6 - this.a.getPaddingTop());
        }
        gl.W3(this.a);
    }

    public final void Z1(boolean z) {
        ej6 ej6Var;
        if (this.B1 || (ej6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (ej6Var.m() == 0 || !z) ? 0 : ep7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = ep7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: as8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.Z6;
                gl.e3(new kr8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
            os8 os8Var = this.o0;
            int realPosition = os8Var != null ? os8Var.getRealPosition() : 0;
            os8 os8Var2 = this.o0;
            io5 io5Var = null;
            io5 G = os8Var2 != null ? os8Var2.G(realPosition) : null;
            os8 os8Var3 = this.o0;
            TLRPC.Photo F = os8Var3 != null ? os8Var3.F(realPosition) : null;
            long j = this.e1;
            bt8 bt8Var = this.q5;
            if (j == 0) {
                if (this.f1 == 0 || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.f1))).photo) == null || chatPhoto.photo_big == null) {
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
                if (F == null && (chatFull = this.v2) != null) {
                    TLRPC.Photo photo2 = chatFull.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (y = tc4.y(1000, F.video_sizes)) != null) {
                    io5Var = io5.j(y, F);
                }
                PhotoViewer.q0().m1(null, fileLocation3, G, io5Var, null, null, null, 0, bt8Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = tc4.y(1000, F.video_sizes)) != null) {
                io5Var = io5.j(y2, F);
            }
            PhotoViewer.q0().m1(null, fileLocation4, G, io5Var, null, null, null, 0, bt8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void Z3() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(gl.M(74.0f) + this.a.getMeasuredWidth(), W1() - gl.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + gl.M(74.0f);
        float min = Math.min(W1(), M - f);
        this.c0.f(M - min, min - gl.M(74.0f));
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final tl a2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            tl tlVar = new tl(gl.M(24.0f), 2, this.f, false);
            this.G = tlVar;
            if (this.H0) {
                tlVar.a();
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
            if (!gl.P1() && z) {
                ep7 notificationCenter = getNotificationCenter();
                int i = ep7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            cv1 cv1Var = new cv1(bundle);
            ot6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            cv1Var.Z9 = document;
            cv1Var.aa = false;
            presentFragment(cv1Var, z);
            if (!gl.P1() || this.J0) {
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
        cu8 cu8Var;
        if (z && (i = this.O3) >= 0 && (cu8Var = this.d) != null) {
            cu8Var.g(i);
        }
        gr8 gr8Var = this.a0;
        if (gr8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = dr7.p(j2, this.g1, false);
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
        gr8Var.setNotifications(z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.li));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.h8));
        hashSet.add(Integer.valueOf(pqb.si));
        hashSet.add(Integer.valueOf(pqb.mi));
        hashSet.add(Integer.valueOf(pqb.gd));
        hashSet.add(Integer.valueOf(pqb.f8));
    }

    public final int b2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : gl.m);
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
                    i2 = me4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = me4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new mn1(arrayList, b))));
        if (z && this.d != null && this.x4 > 0) {
            gl.W3(this.a);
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
                yc4.g(e, true);
                return;
            }
        }
        et8 et8Var = new et8(3, b);
        et8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        et8Var.V0 = false;
        et8Var.F0(new y57(pdc.t0, tL_message, false, false));
        presentFragment(et8Var);
    }

    public final void c4() {
        CharSequence charSequence;
        ps8 ps8Var = this.r;
        if (ps8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.A6 || (charSequence = this.z6) == null)) {
                charSequence = this.y6;
            }
            if (!ps8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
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
        vl5 vl5Var;
        vl5 vl5Var2;
        LaunchActivity launchActivity;
        av1 av1Var;
        nz3 nz3Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof cv1) && (av1Var = ((cv1) lastFragment).Ca) != null && (nz3Var = av1Var.f) != null) {
            if (nz3Var != null) {
                TLRPC.ChatTheme chatTheme = nz3Var.d;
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
        x10 x10Var = new x10(this, context, this.A0, (byte) 6);
        boolean z = true;
        x10Var.setForceSkipTouches(true);
        x10Var.setBackgroundColor(0);
        x10Var.G(this.n6 != null ? 553648127 : pqb.v0(pqb.f8, this.A0), false);
        int i = pqb.v8;
        x10Var.H(pqb.v0(i, this.A0), false);
        x10Var.H(pqb.v0(i, this.A0), true);
        x10Var.setCastShadows(false);
        x10Var.setAddToContainer(false);
        x10Var.setClipContent(true);
        if (!this.J0 && (((vl5Var = this.parentLayout) == null || !((ActionBarLayout) vl5Var).b) && ((gl.P1() || this.inBubbleMode) && (!gl.P1() || this.inBubbleMode || (vl5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || vl5Var2 != launchActivity.r0)))) {
            z = false;
        }
        x10Var.setOccupyStatusBar(z);
        if (!this.J0) {
            x10Var.setBackButtonDrawable(new gd0(false));
            x10Var.getBackButton().setTranslationX(gl.M(2.0f));
            ImageView backButton = x10Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 5));
            return x10Var;
        }
        x10Var.setBackButtonDrawable(new gd0(false));
        x10Var.getBackButton().setTranslationX(gl.M(2.0f));
        x10Var.e.setContentDescription(sc6.M0(2131746219, null));
        x10Var.e.setImageResource(R.drawable.outline_header_qr_24);
        x10Var.e.setColorFilter(pqb.v0(i, this.A0), PorterDuff.Mode.SRC_IN);
        x10Var.e.setOnClickListener(new lr8(this, (byte) 4));
        return x10Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v282, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v289 */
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
        kqb kqbVar;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        av1 av1Var;
        nz3 nz3Var;
        pqb.X(context);
        ?? r0 = 0;
        pqb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof cv1) && (av1Var = ((cv1) lastFragment).Ca) != null && (nz3Var = av1Var.f) != null) {
            if (nz3Var != null) {
                TLRPC.ChatTheme chatTheme = nz3Var.d;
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
        this.actionBar.setActionBarMenuOnItemClick(new it8(this, context));
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.L0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new kt8(this, context);
        plc plcVar = new plc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ll0 ll0Var2 = this.R6;
        ll0Var2.e(plcVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        byte b = 19;
        int i4 = 2;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new d51[2];
            int i5 = 0;
            while (i5 < i4) {
                ot8 ot8Var = new ot8(context);
                jl0 b2 = getBaseSimpleGlass().c.b(ot8Var, new cl0(pqb.d6, this.A0));
                b2.r(gl.M(8.0f));
                b2.s(gl.M(22.0f));
                ot8Var.setBackground(b2);
                this.z5[i5] = new FrameLayout(context);
                this.C5[i5] = new d51(context, this.A0);
                this.C5[i5].setRoundRadius(gl.M(19.0f));
                this.C5[i5].setUseWrapContent(true);
                this.C5[i5].setPadding(gl.M(16.0f), r0, gl.M(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new fn2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) sc6.L0(2131744458));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) sc6.L0(2131744453));
                    this.C5[i5].h(this.A5, r0);
                } else {
                    this.C5[i5].h(sc6.L0(2131744132), r0);
                }
                ot8Var.setOnClickListener(new w0(this, i5, b));
                g1f.b(ot8Var, 0.02f, 1.2f);
                this.C5[i5].setStateListAnimator(null);
                ot8Var.addView(this.C5[i5], que.e(-2, -1, 17));
                this.z5[i5].addView(ot8Var, que.e(-2, 60, 1));
                this.y5.addView(this.z5[i5], que.e(-1, -1, 87));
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
        kla klaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        mt8 mt8Var2 = new mt8(this, context, j2, klaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.A0, getBaseSimpleGlass().c);
        this.O = mt8Var2;
        mt8Var2.setLayoutParams(new z99(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new zw8(context);
            pu8 pu8Var = new pu8(context);
            this.d0 = pu8Var;
            this.c0.setTrailingView(pu8Var);
            wu8 wu8Var = this.O5;
            if (wu8Var != null) {
                this.c0.setGlassFactory(wu8Var.c);
            }
            this.d0.setOnClickListener(new lr8(this, (byte) 2));
            this.c0.setColor(this.n6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new lr8(this, b4));
            this.a0 = new gr8(context, gl.M(74.0f));
            m3();
            r13 = 0;
            a4(false);
            this.a0.setOnActionClickListener(new hr8(this, b3));
        } else {
            r13 = 0;
        }
        coa v = this.simpleActionBar.v();
        if (this.e1 == getUserConfig().n && !this.s1 && uv2.r(this.currentAccount).v(7) == null) {
            uv2.r(this.currentAccount).C();
        }
        if (this.r0 != null && !this.s1) {
            doa a = v.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new q10(this, (byte) 19));
            this.U0 = a;
            a.setContentDescription(sc6.L0(2131745479));
            this.U0.setSearchFieldHint(sc6.L0(2131745479));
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
        doa a2 = v.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(sc6.L0(2131743258));
        if (this.f1 != 0) {
            this.Q0 = v.a(15, R.drawable.msg_voicechat2);
            boolean W = fd2.W(this.F2);
            doa doaVar = this.Q0;
            if (W) {
                doaVar.setContentDescription(sc6.L0(2131743091));
            } else {
                doaVar.setContentDescription(sc6.L0(2131742950));
            }
        } else {
            doa a3 = v.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(sc6.L0(2131752607));
        }
        if (this.s1) {
            doa a4 = v.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(sc6.L0(2131751292));
        } else {
            doa a5 = v.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(sc6.L0(2131751292));
        }
        doa a6 = v.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new e44(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        nrb.s(imageView, pqb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        gl.R3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, que.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(sc6.L0(2131754834));
        this.T0.L(ll0Var3, awd.h(this.resourceProvider));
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
        this.d = new cu8(this, context);
        this.e = new lu8(this, context);
        rb0 rb0Var = new rb0();
        this.q0 = rb0Var;
        rb0Var.p = 2.3809524f;
        rb0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        kt8 kt8Var = (kt8) this.fragmentView;
        this.s5 = kt8Var;
        kt8Var.setClipChildren(r13);
        es8 es8Var = new es8(this, context, this.A0);
        this.a = es8Var;
        es8Var.setLegacySections(r13);
        this.a.u1();
        es8 es8Var2 = this.a;
        es8Var2.getClass();
        es8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m);
        es8 es8Var3 = this.a;
        int i6 = pqb.a7;
        nrb.h(i6, this.A0, es8Var3);
        this.a.setVerticalScrollBarEnabled(r13);
        ckc ckcVar = new ckc(this.a, (ViewGroup) this.fragmentView, new fd5(this, (byte) 1));
        ckcVar.h = true;
        fs8 fs8Var = new fs8(this);
        this.a.setItemAnimator(fs8Var);
        fs8Var.e = (short) 320;
        fs8Var.d = (short) 320;
        fs8Var.c = (short) 320;
        fs8Var.m = r13;
        fs8Var.C = r13;
        t43 t43Var = t43.h;
        fs8Var.o(t43Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        gs8 gs8Var = new gs8(this);
        this.c = gs8Var;
        gs8Var.i1(1);
        gs8 gs8Var2 = this.c;
        gs8Var2.r = r13;
        this.a.setLayoutManager(gs8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, que.e(-1, -1, 51));
        this.a.setOnItemClickListener(new ps0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new js8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            e4();
            H();
            this.t6 = true;
            this.r6 = this.N4;
            this.s6 = r13;
        }
        if (this.U0 != null) {
            l99 l99Var = new l99(context);
            this.b = l99Var;
            l99Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new a66(1, r13));
            nrb.H(this.b, pqb.e8, this.A0);
            this.b.setAdapter(this.e);
            kqbVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            nrb.h(pqb.d6, this.A0, this.b);
            frameLayout.addView(this.b, que.e(-1, -1, 51));
            this.b.setOnItemClickListener(new wh4(this, (byte) 26));
            this.b.setOnItemLongClickListener(new hr8(this, (byte) 5));
            this.b.setOnScrollListener(new ks8(this, r13));
            this.b.s1(1, true);
            o5b o5bVar = new o5b(context);
            this.P = o5bVar;
            o5bVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.G();
        } else {
            kqbVar = null;
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ce7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new sr8(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, gl.n);
            frameLayout.addView(b6Var, que.a(-1.0f, (gl.n / gl.p) + 51.0f, 83));
            b6Var.setOnClickListener(new vw5(this, M0, (byte) 28));
            TextView textView = new TextView(context);
            nrb.X(textView, pqb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(gl.o());
            textView.setText(sc6.L0(2131753713));
            b6Var.addView(textView, que.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, c2(), r13, gl.M(48.0f));
            this.a.setBottomGlowOffset(gl.M(48.0f));
        } else {
            this.a.setPadding(r13, c2(), r13, r13);
        }
        ou8 ou8Var = new ou8(this, context);
        this.d1 = ou8Var;
        ou8Var.a(this.n6, r13);
        this.d1.setBackgroundColor(getThemedColor(i6));
        frameLayout.addView(this.d1);
        ym ymVar = new ym(context);
        this.e0 = ymVar;
        ymVar.setPivotX(gl.M(30.0f));
        this.e0.setPivotY(gl.M(30.0f));
        this.Y = new f36((byte) 16, context, this);
        this.Z = new st((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(gl.M(11.0f));
        gl.R3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, que.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        qw8 qw8Var = new qw8(context);
        this.u0 = qw8Var;
        qw8Var.addView(this.Y, que.e(100, 100, 51));
        this.Z.addView(this.u0, que.c(-1.0f, -1));
        ns8 ns8Var = new ns8(context);
        this.f0 = ns8Var;
        ns8Var.v(W1());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(l2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, que.c(-1.0f, -1));
        this.f0.setOnClickListener(new lr8(this, (byte) 9));
        this.f0.setHasStories(M2());
        this.f0.setOnLongClickListener(new ys(this, (byte) 11));
        tc5 tc5Var = new tc5(this, context);
        this.h0 = tc5Var;
        tc5Var.setSize(gl.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, que.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(5.0f), gl.M(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        hvb hvbVar = new hvb(context, kqbVar);
        this.m0 = hvbVar;
        imageView4.setImageDrawable(hvbVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, que.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new tk0());
        frameLayout.addView(this.j0, que.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        nrb.s(this.k0, pqb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, que.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, que.e(20, 20, 51));
        g4();
        B3(r13, r13);
        os8 os8Var = this.o0;
        if (os8Var != null) {
            os8Var.K();
        }
        cv8 cv8Var = this.n0;
        if (cv8Var != null) {
            cv8Var.c();
        }
        this.N = new du8(this, context);
        cv8 cv8Var2 = new cv8(context);
        this.n0 = cv8Var2;
        cv8Var2.setSize(W1());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        es8 es8Var4 = this.a;
        ns8 ns8Var2 = this.f0;
        getClassGuid();
        int i7 = i2;
        this.o0 = new os8(this, context, j3, aVar, es8Var4, ns8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, que.c(138.0f, -1));
        this.Z.addView(this.N);
        gr8 gr8Var = this.a0;
        if (gr8Var != null) {
            this.Z.addView(gr8Var, que.c(-1.0f, -1));
        }
        zw8 zw8Var = this.c0;
        if (zw8Var != null) {
            this.Z.addView(zw8Var, que.c(-1.0f, -1));
            this.Z.addView(this.d0, que.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        eu8 eu8Var = new eu8(this, context);
        this.p0 = eu8Var;
        this.Z.addView(eu8Var, que.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ps1 ps1Var = new ps1((byte) 3, context, this);
        this.f = ps1Var;
        ps1Var.setTextColor(getThemedColor(pqb.mi));
        this.f.setPadding(r13, gl.M(6.0f), r13, gl.M(4.0f));
        this.f.setTextSizePx(gl.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(gl.o());
        this.f.setLeftDrawableTopPadding(-gl.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, que.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        ps8 ps8Var = new ps8(this, context);
        this.r = ps8Var;
        ps8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(z1(getThemedColor(pqb.B8), null));
        this.r.setTextSizePx(gl.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(gl.M(8.0f));
        this.r.setPivotY(gl.M(8.0f));
        this.r.setPadding(gl.M(4.0f), gl.M(2.0f), gl.M(4.0f), gl.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, que.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        H1();
        this.Z.addView(this.e0);
        xxa xxaVar = new xxa(context);
        this.T = xxaVar;
        xxaVar.setLayoutParams(que.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        I1();
        this.T.setDelegate(new hr8(this, (byte) 7));
        this.T.setOnClickListener(new lr8(this, (byte) 10));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        this.v0 = new qs8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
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
        ns8 ns8Var3 = this.f0;
        if (ns8Var3 != null) {
            ns8Var3.setHasStories(M2());
        }
        this.Z.addView(this.v0, que.c(-1.0f, -1));
        mw8 mw8Var = new mw8(context, this.currentAccount, a(), this.Y);
        this.w0 = mw8Var;
        this.Z.addView(mw8Var, (int) r13, que.c(-1.0f, -1));
        byte b5 = 1;
        d4(true);
        m49 m49Var = new m49(context);
        this.s = m49Var;
        if (this.a0 != null) {
            m49Var.setVisibility(8);
        }
        m4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(sc6.L0(2131743199));
        } else if (this.r0 != null) {
            this.V = new j49(R.raw.camera_outline, gl.M(56.0f), gl.M(56.0f), false, null);
            this.W = new j49(R.raw.camera_outline, gl.M(42.0f), gl.M(42.0f), false, null);
            gr8 gr8Var2 = this.a0;
            if (gr8Var2 != null) {
                gr8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                gr8 gr8Var3 = this.a0;
                if (gr8Var3.G) {
                    gr8Var3.G = r13;
                    gr8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(sc6.L0(2131754901));
                this.s.setPadding(gl.M(2.0f), r13, r13, gl.M(2.0f));
            }
        } else {
            gr8 gr8Var4 = this.a0;
            if (gr8Var4 != 0) {
                gr8Var4.o(r13, true);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(sc6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, que.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new lr8(this, (byte) 11));
        N2(r13);
        if (i7 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r13));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new ks8(this, b5));
        UndoView undoView = new UndoView(context, null, r13, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new ur8(this, (byte) 3));
        this.k2.setInterpolator(t43Var);
        this.k2.addListener(new rs8(this, r13));
        e4();
        U();
        jh5 jh5Var = new jh5(getContext(), 3);
        jh5Var.q(true);
        jh5Var.h = gl.M(310.0f);
        jh5Var.d = 2300L;
        jh5Var.U = true;
        jh5Var.e = true;
        jh5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        jh5Var.v0 = gl.M(4.0f);
        this.X = jh5Var;
        jh5Var.setPadding(gl.M(8.0f), r13, gl.M(8.0f), r13);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, que.e(-1, ep7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        ss8 ss8Var = new ss8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = ss8Var;
        ss8Var.E = new us8(this, (byte) r13);
        this.o0.setPinchToZoomHelper(ss8Var);
        this.y0.setAlpha(r13);
        this.z0.setColor(getThemedColor(pqb.i6));
        j4();
        vs8 vs8Var = new vs8(r13, context, this);
        this.U = vs8Var;
        int i8 = pqb.d6;
        vs8Var.setForeground(new ColorDrawable(en2.o(getThemedColor(i8), 100)));
        this.U.setFocusable((boolean) r13);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new lr8(this, r13));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(true);
        this.s5.addView(this.U, que.c(-1.0f, -1));
        M1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, que.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        gr8 gr8Var5 = this.a0;
        if (gr8Var5 != null && gr8Var5.k()) {
            ImageView imageView8 = new ImageView(context);
            this.P0 = imageView8;
            imageView8.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(gl.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? gl.m : r13;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E5 = frameLayout2;
        nrb.h(i8, this.A0, frameLayout2);
        View view = new View(context);
        nrb.h(pqb.d7, this.A0, view);
        this.E5.addView(view, que.d(-1, 1.0f / gl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new d51(context, this.A0);
        this.F5.h(sc6.L0(2131745666), r13);
        this.E5.addView(this.F5, que.d(-1, 48.0f, ep7.D1, 10.0f, (1.0f / gl.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new lr8(this, b5));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(gl.M(69.0f));
        this.s5.addView(this.E5, que.e(-1, -2, i3));
        this.S6 = new dg0(this, ckcVar, (byte) 8);
        A3();
        View view2 = this.fragmentView;
        hr8 hr8Var = new hr8(this, (byte) 3);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view2, hr8Var);
        return this.fragmentView;
    }

    @Override // hka
    public final l99 d() {
        return this.a;
    }

    public final int d2() {
        return W1() == 0 ? gl.M(168.0f) : gl.M(152.0f);
    }

    public final void d3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        ys8 ys8Var = new ys8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        ys8Var.Y0 = new zs8(this, i, chatParticipant, z, zArr);
        presentFragment(ys8Var);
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
        io5 m;
        io5 m2;
        io5 C;
        View m3;
        TLRPC.Chat chat;
        io5 io5Var;
        int i;
        TLRPC.VideoSize videoSize;
        zfc zfcVar;
        TLRPC.User user;
        io5 io5Var2;
        io5 io5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        vna vnaVar;
        mu8 mu8Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        nz1 nz1Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        io5 io5Var4;
        dk3 dk3Var;
        ui3 ui3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        vl5 vl5Var = this.parentLayout;
        if (vl5Var == null || vl5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof nz1 ? obj2 : null;
            if (obj2 instanceof kk6) {
                obj2 = ((kk6) obj2).N;
            }
            if ((obj2 instanceof dk3) && (ui3Var = (dk3Var = (dk3) obj2).H3) != null) {
                bj3 bj3Var = ui3Var.a;
                if (km8.A(bj3Var)) {
                    this.l5 = dk3Var;
                    obj = bj3Var;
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
                    sd7 sd7Var = this.n6;
                    sd7 a = sd7.a(emojiStatus);
                    this.n6 = a;
                    if (a == null) {
                        int n = cec.n(X1);
                        td7 td7Var = ce7.s1(this.currentAccount).G3;
                        a = td7Var == null ? null : td7Var.d(n);
                        this.n6 = a;
                    }
                    if (sd7Var != a) {
                        l4();
                    }
                    ou8 ou8Var = this.d1;
                    if (ou8Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        ou8Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : cec.m(X1), z11);
                    }
                    xxa xxaVar = this.T;
                    if (xxaVar != null) {
                        xxaVar.b.a(this.n6);
                        xxaVar.invalidate();
                    }
                    r3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    io5 m4 = io5.m(pdc.t0, 0, X1);
                    io5 m5 = io5.m(pdc.t0, 1, X1);
                    io5 m6 = io5.m(pdc.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = tc4.S((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            zfcVar = new zfc(videoSize, X1.premium, 2);
                            io5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(zfcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(zfcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        io5Var3 = m5;
                                        ns8 ns8Var = this.f0;
                                        ns8Var.a.Y(C2, "g", m4, "100_100", io5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        io5Var2 = m4;
                                        ns8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        ns8 ns8Var2 = this.f0;
                                        user = X1;
                                        io5Var3 = m5;
                                        ns8Var2.a.Y(m6, "avatar", m4, "50_50", io5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        ns8Var2.f();
                                        io5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (io5Var3 == null ? i2 == -1 : i2 != -1) {
                                        Y3(false, false);
                                        N2(true);
                                    }
                                    if (io5Var2 != null || ((io5Var4 = this.C0) != null && io5Var2.s == io5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = io5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().W(io5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = cec.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = sc6.M0(2131743263, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = sc6.M0(2131745281, null);
                                        } else if (ce7.K2(user2)) {
                                            str = sc6.M0(2131743970, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? sc6.H(',', "BotUsers", i3) : cec.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = sc6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            ps8 ps8Var = this.r;
                                            z5 = z12;
                                            if (ps8Var != null) {
                                                z5 = z12;
                                                if (!this.X5) {
                                                    int i4 = (zArr[0] && this.n6 == null) ? pqb.si : pqb.B8;
                                                    ps8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(z1(pqb.v0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = yv3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((cv1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            vnaVar = this.simpleActionBar;
                                            if (vnaVar != null) {
                                                vnaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(gl.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            ps8 ps8Var2 = this.r;
                                            if (z5) {
                                                mu8Var = null;
                                            } else {
                                                if (this.F6 == null) {
                                                    mu8 mu8Var2 = new mu8(sc6.M0(2131744539, null));
                                                    this.F6 = mu8Var2;
                                                    mu8Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / c2()) * 255.0f));
                                                    this.F6.a(en2.f(this.l2, pqb.p1(0.5f, pqb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                mu8Var = this.F6;
                                            }
                                            ps8Var2.i(mu8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new lr8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = pqb.l4.getConstantState().newDrawable().mutate();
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
                                                    hw9 hw9Var = new hw9(i5);
                                                    this.L = hw9Var;
                                                    hw9Var.b(pqb.v0(pqb.h8, this.A0));
                                                }
                                                ps1Var.j(this.L);
                                                this.n = sc6.M0(2131745582, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                ps1 ps1Var2 = this.f;
                                                if (z13) {
                                                    ps1Var2.j(m2());
                                                    this.n = sc6.M0(2131754734, null);
                                                } else {
                                                    ps1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!ce7.K2(user2) || fg3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = ce7.F2(user2);
                                                ps1 ps1Var3 = this.f;
                                                if (F2) {
                                                    ps1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ps1Var3.i(a2(null, true));
                                                    this.h = sc6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(a2(emojiStatus, true));
                                                this.h = sc6.M0(2131754797, null);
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
                                                if (ce7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new lr8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (ce7.F2(user2)) {
                                                    ps1 ps1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    ps1Var4.setRightDrawableOnClick(new bg((Object) this, (Object) emojiStatus, (Object) user4, (Object) ps1Var4, (byte) 14));
                                                }
                                            }
                                            if (this.e1 != pdc.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = sc6.M0(2131747545, null);
                                                    } else {
                                                        str2 = null;
                                                        str = sc6.M0(2131744822, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.z6 = sc6.M0(2131750799, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) sc6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751644 : 2131751645, null));
                                                spannableStringBuilder.setSpan(new xp3(), str.length() + 1, str.length() + 2, 0);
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
                                    } else if (cec.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = tc4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(io5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, pdc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? sc6.M0(2131747545, null) : sc6.M0(2131744822, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = yv3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    vnaVar = this.simpleActionBar;
                                    if (vnaVar != null) {
                                    }
                                    this.r.setDrawablePadding(gl.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    ps8 ps8Var22 = this.r;
                                    if (z5) {
                                    }
                                    ps8Var22.i(mu8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new lr8(this, (byte) 5) : null);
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
                                    this.n = sc6.M0(2131745582, null);
                                    if (ce7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = ce7.F2(user2);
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
                                    if (this.e1 != pdc.h(this.currentAccount).n) {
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
                            io5Var2 = m4;
                            io5Var3 = m5;
                            int i22 = this.P2;
                            if (io5Var3 == null) {
                                Y3(false, false);
                                N2(true);
                                if (io5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = cec.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = yv3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                vnaVar = this.simpleActionBar;
                                if (vnaVar != null) {
                                }
                                this.r.setDrawablePadding(gl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ps8 ps8Var222 = this.r;
                                if (z5) {
                                }
                                ps8Var222.i(mu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new lr8(this, (byte) 5) : null);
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
                                this.n = sc6.M0(2131745582, null);
                                if (ce7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ce7.F2(user2);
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
                                if (this.e1 != pdc.h(this.currentAccount).n) {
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
                                if (io5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = cec.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = yv3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                vnaVar = this.simpleActionBar;
                                if (vnaVar != null) {
                                }
                                this.r.setDrawablePadding(gl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ps8 ps8Var2222 = this.r;
                                if (z5) {
                                }
                                ps8Var2222.i(mu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new lr8(this, (byte) 5) : null);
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
                                this.n = sc6.M0(2131745582, null);
                                if (ce7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ce7.F2(user2);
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
                                if (this.e1 != pdc.h(this.currentAccount).n) {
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
                    zfcVar = null;
                    io5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    io5Var2 = m4;
                    io5Var3 = m5;
                    int i222 = this.P2;
                    if (io5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    l34 l34Var = this.Y1;
                    if (l34Var != null) {
                        l34Var.i();
                    }
                    sd7 sd7Var2 = this.n6;
                    sd7 a2 = sd7.a(M0.emoji_status);
                    this.n6 = a2;
                    if (a2 == null) {
                        int I = fd2.I(M0);
                        td7 td7Var2 = ce7.s1(this.currentAccount).G3;
                        a2 = td7Var2 == null ? null : td7Var2.d(I);
                        this.n6 = a2;
                    }
                    if (sd7Var2 != a2) {
                        l4();
                    }
                    ou8 ou8Var2 = this.d1;
                    if (ou8Var2 != null) {
                        ou8Var2.b(fd2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    r3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().h4.f(this.f1, this.g1) : null;
                    if (fd2.T(M0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!fd2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? sc6.M0(2131748525, null).toLowerCase() : fd2.t0(M0) ? sc6.M0(2131752280, null).toLowerCase() : sc6.M0(2131752291, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                sc6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                sc6.a0("TopicProfileStatus", null, 2131743659, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new fn2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                cv1 cv1Var2 = (cv1) obj;
                                boolean z14 = cv1Var2.p1.getSubtitleTextView() instanceof qoa;
                                sq1 sq1Var = cv1Var2.p1;
                                if (z14) {
                                    ((qoa) sq1Var.getSubtitleTextView()).getText();
                                } else if (sq1Var.getSubtitleTextView() instanceof hn) {
                                    ((hn) cv1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(cv1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (fd2.p0(M0)) {
                                charSequence = sc6.M0(2131752176, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = yv3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                vna vnaVar2 = this.simpleActionBar;
                                if (vnaVar2 != null) {
                                    vnaVar2.setTitle(charSequence);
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
                                    hw9 hw9Var2 = new hw9(i7);
                                    this.L = hw9Var2;
                                    hw9Var2.b(pqb.v0(pqb.h8, this.A0));
                                }
                                ps1Var6.j(this.L);
                                this.h = sc6.M0(2131745582, null);
                            } else {
                                boolean z15 = M0.verified;
                                ps1 ps1Var7 = this.f;
                                if (z15) {
                                    ps1Var7.j(m2());
                                    this.h = sc6.M0(2131754734, null);
                                } else {
                                    ps1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = fg3.f(M0.emoji_status);
                            ps1 ps1Var8 = this.f;
                            if (f == 0) {
                                ps1Var8.i(a2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (fd2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new lr8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new vr8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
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
                            if (fd2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new fn2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) sc6.M0(2131751883, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new xp3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.y6 = G;
                            this.z6 = null;
                            c4();
                            if (this.q1) {
                                ps8 ps8Var3 = this.r;
                                if (z3) {
                                    ps8Var3.setOnClickListener(new lr8(this, (byte) 8));
                                } else {
                                    ps8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                N2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                pp4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (fd2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = io5.m(this.currentAccount, 0, u1);
                                m2 = io5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = io5.m(this.currentAccount, 0, M0);
                                m2 = io5.m(this.currentAccount, 1, M0);
                                os8 os8Var = this.o0;
                                C = os8Var != null ? os8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.z0(0, m3.getTop() - c2(), t43.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((io5Var = this.C0) == null || m.s != io5Var.s)) {
                                this.C0 = m;
                                getFileLoader().W(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            sc6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                sc6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = sc6.H(',', "Members", this.v2.participants_count);
                            } else {
                                sc6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = sc6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? sc6.M0(2131748388, null).toLowerCase() : fd2.t0(M0) ? sc6.M0(2131748384, null).toLowerCase() : sc6.M0(2131748387, null).toLowerCase();
                            } else {
                                sc6.G(i8, "Members", new Object[0]);
                                G = sc6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            sc6.G(i, "Members", new Object[0]);
                            sc6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = me4.y(sc6.H(',', "Members", this.v2.participants_count), ", ", sc6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (fd2.k0(M0)) {
                        G = sc6.M0(2131742452, null);
                    } else if (fd2.l0(M0)) {
                        G = sc6.M0(2131742458, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? sc6.G(i9, "Members", new Object[0]) : me4.y(sc6.G(i9, "Members", new Object[0]), ", ", sc6.G(this.C2, "OnlineCount", new Object[0]));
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
                    this.h = sc6.M0(2131745582, null);
                    f = fg3.f(M0.emoji_status);
                    ps1 ps1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    ps1 ps1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (fd2.d0(this.currentAccount, this.i1)) {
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
                    this.a.z0(0, m3.getTop() - c2(), t43.h);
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
    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        cu8 cu8Var;
        vl5 vl5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        es8 es8Var;
        es8 es8Var2;
        v89 v89Var;
        if (i == ep7.E5 || i == ep7.r3) {
            if (fd2.R(ce7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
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
            int i4 = ce7.s5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    d4(true);
                }
                if ((intValue & 1024) == 0 || (es8Var2 = this.a) == null || (v89Var = (v89) es8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(v89Var, this.H3);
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
                if (!objArr2 == true || (es8Var = this.a) == null) {
                    return;
                }
                int childCount = es8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof mdc) {
                        ((mdc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ep7.g1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            b4(true);
            d4(false);
            return;
        }
        if (i == ep7.N || i == ep7.b1) {
            K1(true);
            return;
        }
        if (i == ep7.a0) {
            if (this.j1) {
                gl.d3(new wp8(this, objArr, (byte) 10));
                return;
            }
            return;
        }
        if (i == ep7.Y) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            Y3(false, false);
            l34 l34Var = this.Y1;
            if (l34Var != null) {
                l34Var.i();
                return;
            }
            return;
        }
        if (i == ep7.g0) {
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
        if (i == ep7.w2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && fd2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = ce7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    mt8 mt8Var = this.O;
                    if (mt8Var != null) {
                        mt8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            K1(false);
                        }
                    }
                    qs8 qs8Var = this.v0;
                    if (qs8Var != null && (chatFull3 = this.v2) != null) {
                        qs8Var.setStories(chatFull3.stories);
                    }
                    mw8 mw8Var = this.w0;
                    if (mw8Var != null) {
                        mw8Var.a();
                    }
                    ns8 ns8Var = this.f0;
                    if (ns8Var != null) {
                        ns8Var.setHasStories(M2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = g11.a;
                        r2 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r2);
                        gr8 gr8Var = this.a0;
                        if (gr8Var != null) {
                            gr8Var.o(3, r2);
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
        if (i == ep7.T) {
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
                os8 os8Var = this.o0;
                if (os8Var != null && !this.q1) {
                    os8Var.setChatInfo(this.v2);
                }
                Y3(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    K1(true);
                }
                l34 l34Var2 = this.Y1;
                if (l34Var2 != null) {
                    l34Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    Z1(true);
                }
                H3();
                j4();
                qs8 qs8Var2 = this.v0;
                if (qs8Var2 != null && (chatFull = this.v2) != null) {
                    qs8Var2.setStories(chatFull.stories);
                }
                mw8 mw8Var2 = this.w0;
                if (mw8Var2 != null) {
                    mw8Var2.a();
                }
                ns8 ns8Var2 = this.f0;
                if (ns8Var2 != null) {
                    ns8Var2.setHasStories(M2());
                }
                mt8 mt8Var2 = this.O;
                if (mt8Var2 != null) {
                    mt8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ep7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (vl5Var = this.parentLayout) != null && vl5Var.getFragmentStack().contains(this)) {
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
        if (i == ep7.D0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                Y3(false, false);
                return;
            }
            return;
        }
        if (i == ep7.E0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                xxa xxaVar = this.T;
                if (xxaVar != null) {
                    xxaVar.set(userFull.stars_rating);
                }
                qs8 qs8Var3 = this.v0;
                if (qs8Var3 != null) {
                    qs8Var3.setStories(this.w2.stories);
                }
                mw8 mw8Var3 = this.w0;
                if (mw8Var3 != null) {
                    mw8Var3.a();
                }
                ns8 ns8Var3 = this.f0;
                if (ns8Var3 != null) {
                    ns8Var3.setHasStories(M2());
                }
                mt8 mt8Var3 = this.O;
                if (mt8Var3 != null) {
                    mt8Var3.setUserInfo(this.w2);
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
                    mt8 mt8Var4 = this.O;
                    if (mt8Var4 != null) {
                        mt8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        U();
                        kla klaVar = this.R;
                        if (klaVar == null || klaVar.E) {
                            resumeDelayedFragmentAnimation();
                            N2(true);
                        }
                    }
                }
                H3();
                j4();
                if (this.x2 == null && !r2()) {
                    zu8 zu8Var = new zu8(this.currentAccount);
                    this.x2 = zu8Var;
                    b76 b76Var = new b76(this, (byte) 17);
                    if (zu8Var.c) {
                        b76Var.run();
                    } else {
                        zu8Var.h.add(b76Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!r2()) {
                    qu8 qu8Var = this.z2;
                    qu8 c = qu8.c(this.currentAccount, this.w2, qu8Var);
                    this.z2 = c;
                    this.y2 = c != qu8Var;
                    if (c != null) {
                        b76 b76Var2 = new b76(this, (byte) 18);
                        if (c.b) {
                            b76Var2.run();
                        } else {
                            c.h.add(b76Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean n2 = n2();
                    doa doaVar = this.T0;
                    if (n2) {
                        doaVar.S(44);
                    } else {
                        doaVar.u(44);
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
        if (i == ep7.k0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                y57 y57Var = (y57) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = y57Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (cu8Var = this.d) != null) {
                        cu8Var.f();
                    }
                }
            }
            return;
        }
        if (i == ep7.l4) {
            es8 es8Var3 = this.a;
            if (es8Var3 != null) {
                es8Var3.k1();
                return;
            }
            return;
        }
        if (i == ep7.A4) {
            Y3(false, false);
            return;
        }
        if (i == ep7.s1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            e4();
            cu8 cu8Var2 = this.d;
            if (cu8Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                cu8Var2.f();
                return;
            }
            return;
        }
        if (i == ep7.t5) {
            if (this.q1) {
                d4(false);
                return;
            }
            return;
        }
        if (i == ep7.D1) {
            lu8 lu8Var = this.e;
            if (lu8Var != null) {
                lu8Var.c = lu8.H(this);
                this.e.w.clear();
                this.e.J();
                lu8 lu8Var2 = this.e;
                lu8Var2.I(lu8Var2.E);
                return;
            }
            return;
        }
        if (i == ep7.c0) {
            d4(false);
            return;
        }
        if (i == ep7.y5 || i == ep7.I5) {
            ns8 ns8Var4 = this.f0;
            if (ns8Var4 != null) {
                ns8Var4.setHasStories(M2());
                this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, this.l2));
            }
            qs8 qs8Var4 = this.v0;
            if (qs8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    qs8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    qs8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        byte b = 20;
        if (i == ep7.k3) {
            doa doaVar2 = this.T0;
            if (doaVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r2 = false;
                }
                doaVar2.Q(20, r2);
            }
            K3();
            return;
        }
        if (i == ep7.i5) {
            K3();
            return;
        }
        if (i == ep7.A3) {
            Y3(false, false);
            return;
        }
        if (i == ep7.E3) {
            Y3(false, false);
            return;
        }
        if (i == ep7.F3) {
            Y3(false, false);
            return;
        }
        if (i == ep7.y1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                vl5 vl5Var2 = this.parentLayout;
                if (vl5Var2 == null || vl5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == ep7.h3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            e4();
            U();
            cu8 cu8Var3 = this.d;
            if (cu8Var3 != null) {
                cu8Var3.f();
                return;
            }
            return;
        }
        if (i == ep7.I3) {
            if (((Long) objArr[0]).longValue() != a() || r2()) {
                return;
            }
            if (this.N4 >= 0) {
                mt8 mt8Var5 = this.O;
                if (mt8Var5 != null) {
                    mt8Var5.N1(true);
                    return;
                }
                return;
            }
            e4();
            U();
            cu8 cu8Var4 = this.d;
            if (cu8Var4 != null) {
                cu8Var4.f();
            }
            gl.d3(new b76(this, (byte) 19));
            return;
        }
        if (i == ep7.Y3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            e4();
            U();
            es8 es8Var4 = this.a;
            if (es8Var4 != null && es8Var4.e0()) {
                this.a.post(new b76(this, b));
                return;
            }
            cu8 cu8Var5 = this.d;
            if (cu8Var5 != null) {
                cu8Var5.f();
                return;
            }
            return;
        }
        if (i != ep7.Z3) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        ej6 ej6Var = this.C1;
        if (ej6Var != null && (chatParticipant = (TLRPC.ChatParticipant) ej6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.U4;
            if (i3 >= arrayList2.size()) {
                gl.W3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        yo5 yo5Var = this.r0;
        if (yo5Var == null || !yo5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        yo5 yo5Var = this.r0;
        return (yo5Var == null || dialog != yo5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // hka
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
            dk3 dk3Var = new dk3(null);
            dk3Var.p2 = str;
            presentFragment(dk3Var);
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
        es8 es8Var;
        gr8 gr8Var;
        zw8 zw8Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        zu8 zu8Var;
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
        kla klaVar = this.R;
        if (klaVar != null) {
            int[] iArr = klaVar.c;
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
                    ed7 L0 = ce7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        ed7 L02 = ce7.s1(this.currentAccount).L0(j3);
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
                if (!cec.D(X1) || this.s1) {
                    String p = cec.p(X1);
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
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((zu8Var = this.x2) != null && zu8Var.c && zu8Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w2.personal_channel_id));
                        if (M0 != null && (fd2.t0(M0) || !fd2.r0(M0))) {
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
                    if (z7 && (userFull2 = this.w2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().l4.K2.f()) {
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
                            if (!bfa.d((Activity) getContext(), this.currentAccount, this.e1)) {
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
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !cec.C(X1.id)) {
                            int i32 = this.O2;
                            this.O2 = i32 + 1;
                            this.a4 = i32;
                            z2 = true;
                        }
                        if (!this.s1 && this.e5 != 0 && this.f5 < j && fd2.y(13, getMessagesController().M0(Long.valueOf(-this.f5)))) {
                            int i33 = this.O2;
                            this.O2 = i33 + 1;
                            this.X3 = i33;
                            z2 = true;
                        }
                        if (!this.s1 || this.e5 == 0 || uv2.r(this.currentAccount).x(this.e1)) {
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
                        os8 os8Var = this.o0;
                        if (os8Var == null || os8Var.getRealCount() == 0) {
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
                    if (getMessagesController().l4.P0.f() || !getMessagesController().G0.isEmpty()) {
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
                    wza.v(this.currentAccount, true).m();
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
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || fd2.t0(this.F2)) {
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
                    if (fd2.t0(this.F2)) {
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
                if (fd2.T(chat)) {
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
                        if (fd2.T(this.F2)) {
                            TLRPC.ChatFull chatFull10 = this.v2;
                            if (chatFull10 != null) {
                                if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!fd2.r0(this.F2) && fd2.w(3, this.F2) && this.v2.participants_hidden) {
                                        int i80 = this.O2;
                                        this.z4 = i80;
                                        this.O2 = i80 + 2;
                                        this.K4 = i80 + 1;
                                    }
                                    mt8 mt8Var = this.O;
                                    if (mt8Var != null) {
                                        mt8Var.C1();
                                    }
                                } else {
                                    if (fd2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                        mt8 mt8Var2 = this.O;
                                        if (mt8Var2 != null) {
                                            mt8Var2.h1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        mt8 mt8Var3 = this.O;
                                        if (mt8Var3 != null) {
                                            mt8Var3.h1(this.D2, this.v2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!fd2.r0(this.F2) && fd2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.O2;
                                    this.z4 = i85;
                                    this.O2 = i85 + 2;
                                    this.K4 = i85 + 1;
                                }
                                mt8 mt8Var4 = this.O;
                                if (mt8Var4 != null) {
                                    mt8Var4.C1();
                                }
                            } else {
                                if (!fd2.r0(this.F2) && fd2.w(3, this.F2) && this.v2.participants_count < getMessagesController().Q2) {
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
                                    mt8 mt8Var5 = this.O;
                                    if (mt8Var5 != null) {
                                        mt8Var5.h1(null, null);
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
                                    long j4 = ce7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        gr8 gr8Var2 = this.a0;
                                        if (gr8Var2 == null || !gr8Var2.f()) {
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
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.O2) {
                                            i2 = this.F0;
                                            if (i2 != 0) {
                                            }
                                            es8Var = this.a;
                                            if (es8Var != null) {
                                                es8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            gr8Var = this.a0;
                                            if (gr8Var != null) {
                                                gr8Var.o(7, z4);
                                            }
                                            zw8Var = this.c0;
                                            if (zw8Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    zw8Var.setMusicDocument(userFull15.saved_music);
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
                                        es8Var = this.a;
                                        if (es8Var != null) {
                                        }
                                        gr8Var = this.a0;
                                        if (gr8Var != null) {
                                        }
                                        zw8Var = this.c0;
                                        if (zw8Var != null) {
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
                            es8Var = this.a;
                            if (es8Var != null) {
                            }
                            gr8Var = this.a0;
                            if (gr8Var != null) {
                            }
                            zw8Var = this.c0;
                            if (zw8Var != null) {
                            }
                        }
                        this.D0 = 0;
                        es8Var = this.a;
                        if (es8Var != null) {
                        }
                        gr8Var = this.a0;
                        if (gr8Var != null) {
                        }
                        zw8Var = this.c0;
                        if (zw8Var != null) {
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
                if (fd2.T(this.F2)) {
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
                es8Var = this.a;
                if (es8Var != null) {
                }
                gr8Var = this.a0;
                if (gr8Var != null) {
                }
                zw8Var = this.c0;
                if (zw8Var != null) {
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
            es8Var = this.a;
            if (es8Var != null) {
            }
            gr8Var = this.a0;
            if (gr8Var != null) {
            }
            zw8Var = this.c0;
            if (zw8Var != null) {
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
        es8Var = this.a;
        if (es8Var != null) {
        }
        gr8Var = this.a0;
        if (gr8Var != null) {
        }
        zw8Var = this.c0;
        if (zw8Var != null) {
        }
    }

    @Override // xo5
    public final boolean f() {
        return true;
    }

    public final float f2(float f, float f2) {
        this.B6 = f;
        this.D6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        xxa xxaVar = this.T;
        return Math.max(0.0f, (k2() + this.u5) * l) + me4.A(1.0f, l, f2 * (xxaVar != null ? xxaVar.getVisibilityFactor() : 0.0f), f);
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
                if (this.f1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || fd2.t0(M0))) {
                    K = fd2.K(M0, false);
                    b = fg3.b(K, M0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            K = cec.p(X1);
            if (X1 != null && K != null) {
                b = fg3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (fd2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().N2);
                        sb2.append("/");
                        sb2.append(fd2.K(M02, false));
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
                    at8 at8Var = new at8(this, getParentActivity(), sb, sb);
                    showDialog(at8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new qp8(this, b, at8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!R1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new zm7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        e31.b0(this).i(sc6.M0(2131743312, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        yc4.g(e, true);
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
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new qp8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        gv5 K2 = gv5.K(this, view3);
                        K2.Z(this.a.Y0(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, sc6.M0(2131752573, null), new jr8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, sc6.M0(2131743255, null), new jr8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, sc6.M0(2131752607, null), new jr8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, sc6.M0(2131751724, null), new jr8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new qac(gl.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new fp4(pqb.I6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, gl.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = pqb.I5;
                                nrb.R(textView, pqb.Y(pqb.v0(i3, this.A0), 0, 6), null, nrb.M(i3), this.A0);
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
                            boolean r = ce7.s1(this.currentAccount).j4.r();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String H0 = i6c.H0();
                            rt rtVar = new rt(this, view3, str6, i, zArr, strArr, H0);
                            if (zArr[0]) {
                                ute.b(str6, new pw1(this, strArr, zArr, H0, r, rtVar), new t08((Object) rtVar, (byte) 18), false);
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
                            r7.c(false, false, c0Var, R.drawable.msg_copy, sc6.M0(2131751724, null), false, this.A0).setOnClickListener(new hf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            m8 m8Var = new m8(c0Var, -2, -2);
                            m8Var.e = true;
                            m8Var.c = (short) 220;
                            m8Var.setOutsideTouchable(true);
                            m8Var.setClippingEnabled(true);
                            m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            m8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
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
                            if (gl.P1()) {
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
                    str2 = rv7.i0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    r7.c(false, false, c0Var2, R.drawable.msg_copy, sc6.M0(2131751724, null), false, this.A0).setOnClickListener(new hf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    m8 m8Var2 = new m8(c0Var2, -2, -2);
                    m8Var2.e = true;
                    m8Var2.c = (short) 220;
                    m8Var2.setOutsideTouchable(true);
                    m8Var2.setClippingEnabled(true);
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    m8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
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
                    if (gl.P1() && (view2 = this.parentLayout.getView()) != null) {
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
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.setActive(!z);
        }
        this.actionBar.C(z);
        this.Y.setVisibility(i);
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        doa doaVar = this.T0;
        if (doaVar != null) {
            doaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        qs8 qs8Var2 = this.v0;
        if (qs8Var2 != null) {
            qs8Var2.setAlpha(1.0f);
        }
        mw8 mw8Var2 = this.w0;
        if (mw8Var2 != null) {
            mw8Var2.setAlpha(1.0f);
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

    @Override // hka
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
                    if (fd2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        z4 = true;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = fd2.w(4, this.F2);
                        z10 = fd2.w(25, this.F2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && fd2.h(this.F2)) {
                            z10 = true;
                        }
                        z8 = fd2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                        chat = this.F2;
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
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (fd2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.F2;
                        z9 = chat3.creator;
                        z10 = (fd2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && fd2.h(this.F2));
                        chat = this.F2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (fd2.h(chat) || (z6 && fd2.w(25, this.F2))) {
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
                    ir8 ir8Var = new ir8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable Y0 = view.getParent() instanceof l99 ? ((l99) view.getParent()).Y0(view, false) : null;
                    gv5 K = gv5.K(this, view);
                    K.Z(Y0);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, sc6.M0(2131745321, null), new jr8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, sc6.M0(z6 ? 2131751259 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751232, null), new qz6(this, X1, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, sc6.M0(z15 ? 2131751261 : 2131745267, null), new om8(ir8Var, (byte) 6), z9);
                    K.l(R.drawable.msg_permissions, sc6.M0(2131752513, null), new xq7((Object) this, (Object) channelParticipant2, (Object) chatParticipant, (Object) X1, (Object) ir8Var, (byte) 10), z11);
                    K.m(R.drawable.msg_remove, new wp8(this, chatParticipant, (byte) 4), sc6.M0(2131748801, null), z12, true);
                    K.d0 = ep7.T2;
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
        return me4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * gl.M(3.0f) : 0.0f, f);
    }

    public final void g3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            h3(C1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0));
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

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        t00 t00Var = new t00(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            arrayList.addAll(mt8Var.getThemeDescriptions());
        }
        arrayList.add(new prb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (orb) null, pqb.d8));
        arrayList.add(new prb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ni));
        arrayList.add(new prb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.oi));
        arrayList.add(new prb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.pi));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.x6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.o6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.u6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.v6));
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"detailTextView"}, (Drawable[]) null, (orb) null, pqb.z6));
        int i = pqb.Ji;
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.Fi;
        arrayList.add(new prb(this.a, 131072, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i2));
        int i3 = pqb.Hi;
        arrayList.add(new prb(this.a, 196608, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.a, 131072, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.a, 196608, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.a, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t00Var, pqb.n6));
        boolean z = this.X5;
        ps1 ps1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new prb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (orb) null, pqb.Fj));
            arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (orb) null, pqb.d6));
            return arrayList;
        }
        arrayList.add(new prb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (orb) null, pqb.ri));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (orb) null, pqb.qi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return pqb.v0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        kqb kqbVar = this.A0;
        Drawable drawable = kqbVar != null ? kqbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final n43 h2() {
        n43 n43Var = this.K;
        if (n43Var != null) {
            return n43Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(pqb.v0(pqb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
        n43 n43Var2 = new n43(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = n43Var2;
        return n43Var2;
    }

    public final void h3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - c2()) / ((this.a.getMeasuredWidth() - f2) - d2())));
        float O = ((gl.O(8.0f) + (gl.M(42.0f) * ((this.Q1 >= ((float) c2()) || max >= 0.33f) ? gl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : b00.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (ck9.v(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? gl.m : 0) - (gl.p * 21.0f))));
        this.f2 = (gl.M(7.0f) * f) + gl.M(1.3f) + O;
        this.h2 = (((float) Math.floor(gl.p * 11.0f)) * f) + O + gl.M(24.0f);
    }

    public final void h4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? gl.m : 0.0f;
        int M = gl.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            float z2 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z3 = Math.abs(right - qs8Var.g0) > 0.1f || Math.abs(menuPillLeft - qs8Var.h0) > 0.1f || Math.abs(z2 - qs8Var.i0) > 0.1f;
            qs8Var.g0 = right;
            qs8Var.h0 = menuPillLeft;
            if (z) {
                qs8Var.n0.e(true, menuPillLeft);
            }
            qs8Var.i0 = z2;
            if (z3) {
                qs8Var.invalidate();
            }
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            float z4 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
            int d2 = d2();
            boolean z5 = Math.abs(right - mw8Var.r) > 0.1f || Math.abs(menuPillLeft - mw8Var.s) > 0.1f || Math.abs(z4 - mw8Var.w) > 0.1f;
            mw8Var.r = right;
            mw8Var.s = menuPillLeft;
            if (z) {
                mw8Var.E.e(true, menuPillLeft);
            }
            mw8Var.w = z4;
            mw8Var.y = d2 + z4;
            if (z5) {
                mw8Var.invalidate();
            }
        }
    }

    public final float i2(int i) {
        View subtitleTextView;
        qoa qoaVar;
        nz1 nz1Var = this.m5;
        if (nz1Var == null || (nz1Var instanceof cv1) || nz1Var.p() == null) {
            return 1.0f;
        }
        l82 p = this.m5.p();
        if (i == 0) {
            subtitleTextView = p.getTitleTextView();
            qoaVar = this.f;
        } else {
            subtitleTextView = p.getSubtitleTextView();
            qoaVar = this.r;
        }
        float textSize = qoaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof qoa) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((qoa) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void i3() {
        es8 es8Var = this.a;
        if (es8Var == null || this.c == null || es8Var.getChildCount() <= 0 || this.t6) {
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
            vs8 vs8Var = this.U;
            if (vs8Var != null && (vs8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(en2.o(pqb.v0(pqb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Y6;
            if (drawable != null) {
                int S0 = gl.S0(f, 1.0f, pqb.v0(pqb.qi, this.A0), pqb.v0(pqb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.U6;
            if (drawable2 != null) {
                int v0 = pqb.v0(pqb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.V6;
            if (drawable3 != null) {
                int v02 = pqb.v0(pqb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.W6;
            if (drawable4 != null) {
                int v03 = pqb.v0(pqb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            fn2 fn2Var = this.X6;
            if (fn2Var != null) {
                fn2Var.y = pqb.v0(pqb.nk, this.A0);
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
            yc4.g(e, true);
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
        if (aVar != null && aVar.z()) {
            v0 = pqb.v0(pqb.w8, this.A0);
        } else if (this.X5 || this.G5 > 0.5f) {
            v0 = pqb.v0(pqb.d6, this.A0);
        } else {
            sd7 sd7Var = this.n6;
            v0 = sd7Var != null ? sd7Var.d(pqb.I.o()) : pqb.v0(pqb.s8, this.A0);
        }
        return en2.h(v0) > 0.699999988079071d;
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
        mt8 mt8Var;
        os8 os8Var = this.o0;
        Rect rect = this.M2;
        if (os8Var != null && os8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (mt8Var = this.O) != null) {
            if (mt8Var.u0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    mt8 mt8Var2 = this.O;
                    return mt8Var2.getSelectedTab() == mt8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // jk6
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final float j2(float f, int i, View view) {
        float left;
        int paddingLeft;
        nz1 nz1Var = this.m5;
        if (nz1Var != null && !(nz1Var instanceof cv1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            l82 p = this.m5.p();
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
                dk3 dk3Var = this.l5;
                View C = (dk3Var == null || dk3Var.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                RectF rectF = this.l6;
                if (plc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (plc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
            c66 c66Var = new c66(getParentActivity(), 2, 0.6f);
            c66Var.a = this.N4;
            c66Var.p = -this.a.getPaddingTop();
            this.c.v0(c66Var);
        }
    }

    public final void j4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        gl.U3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && fd2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    public final float k2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * gl.M(22.0f);
    }

    public final ValueAnimator k3(final boolean z) {
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.setActive(!z);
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
        doa doaVar = this.T0;
        if (doaVar != null) {
            doaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ds8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.Z6;
                ProfileActivity.this.H2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new dt8(this, z, b));
        if (!z) {
            this.Y4 = true;
            i3();
            gl.V2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t43.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void k4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float C1 = C1();
        this.d6 = C1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        I1();
        m49 m49Var = this.s;
        if (m49Var == null || m49Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) + this.Q1) + this.U1) - gl.M(29.5f));
            z2 = C1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!fd2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    m49 m49Var2 = this.s;
                    if (z2) {
                        m49Var2.setTag(null);
                    } else {
                        m49Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new rs8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - gl.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? gl.m : 0;
            qs8Var.j0 = measuredWidth;
            qs8Var.l0 = z2;
            qs8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            qs8Var.invalidate();
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0) + this.Q1 + this.U1);
        }
    }

    public final int l2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !fd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return gl.M(50.0f);
        }
        return gl.M(M2() ? 24.0f : 38.0f);
    }

    public final void l4() {
        pia piaVar;
        pja pjaVar;
        s76 s76Var;
        int v0;
        this.o6.clear();
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            ou8Var.a(this.n6, true);
        }
        ps8 ps8Var = this.r;
        if (ps8Var != null) {
            this.r.setTextColor(en2.f(this.l2, z1(ps8Var.getTag() instanceof Integer ? pqb.v0(((Integer) this.r.getTag()).intValue(), this.A0) : pqb.v0(pqb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        mu8 mu8Var = this.F6;
        if (mu8Var != null) {
            mu8Var.a(en2.f(this.l2, pqb.p1(0.5f, pqb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H(en2.f(this.W5, this.n6 != null ? -1 : pqb.v0(pqb.v8, this.A0), pqb.v0(pqb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            sd7 sd7Var = this.n6;
            aVar2.G(en2.f(this.W5, sd7Var != null ? 1090519039 : sd7Var != null ? 553648127 : pqb.v0(pqb.f8, this.A0), pqb.v0(pqb.z8, this.A0)), false);
        }
        if (this.y != null) {
            sd7 sd7Var2 = this.n6;
            if (sd7Var2 != null) {
                int g = sd7Var2.g();
                boolean o = this.n6.o(pqb.I.o());
                sd7 sd7Var3 = this.n6;
                v0 = pqb.a(0.1f, pqb.I.o() ? -0.1f : -0.08f, en2.f(0.4f, g, o ? sd7Var3.k() : sd7Var3.i()));
            } else {
                v0 = pqb.v0(pqb.qi, this.A0);
            }
            this.y.setColorFilter(gl.S0(this.W5, 1.0f, v0, pqb.v0(pqb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(gl.S0(this.W5, 1.0f, this.n6 != null ? -1 : pqb.v0(pqb.ri, this.A0), pqb.v0(pqb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            ps1Var.setTextColor(en2.f(this.l2, en2.f(this.W5, this.n6 != null ? -1 : pqb.v0(pqb.mi, this.A0), pqb.v0(pqb.Fj, this.A0)), -1));
        }
        a70 a70Var = this.a1;
        if (a70Var != null && (s76Var = (s76) a70Var.e) != null) {
            s76Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.n6 == null ? en2.f(this.T1, pqb.v0(pqb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        zw8 zw8Var = this.c0;
        if (zw8Var != null) {
            zw8Var.setColor(this.n6);
        }
        gl.e0(this.a, new mr8(this, (byte) 2));
        mt8 mt8Var = this.O;
        if (mt8Var != null && (pjaVar = mt8Var.L0) != null) {
            pjaVar.updateColors();
        }
        mt8 mt8Var2 = this.O;
        if (mt8Var2 != null && (piaVar = mt8Var2.b0) != null) {
            piaVar.m();
        }
        m4();
        L3();
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.f(true, true);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
    }

    public final n43 m2() {
        n43 n43Var = this.J;
        if (n43Var != null) {
            return n43Var;
        }
        this.y = pqb.Q1.getConstantState().newDrawable().mutate();
        this.I = pqb.R1.getConstantState().newDrawable().mutate();
        sd7 sd7Var = this.n6;
        if (sd7Var != null) {
            boolean o = sd7Var.o(pqb.I.o());
            sd7 sd7Var2 = this.n6;
            int a = pqb.a(0.1f, pqb.I.o() ? -0.1f : -0.08f, o ? sd7Var2.k() : sd7Var2.i());
            Drawable drawable = this.y;
            int S0 = gl.S0(this.W5, 1.0f, a, pqb.v0(pqb.Fj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(S0, mode);
            this.I.setColorFilter(gl.S0(this.W5, 1.0f, -1, pqb.v0(pqb.d6, this.A0)), mode);
        }
        n43 n43Var2 = new n43(new in2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = n43Var2;
        return n43Var2;
    }

    public final void m3() {
        gr8 gr8Var = this.a0;
        if (gr8Var != null) {
            if (this.s1) {
                gr8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                gr8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                gr8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                gr8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!fd2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = fd2.n0(M0);
                gr8 gr8Var2 = this.a0;
                if (n0) {
                    gr8Var2.F = (byte) 3;
                } else if (fd2.c0(M0)) {
                    gr8Var2.F = (byte) 4;
                } else {
                    gr8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void m4() {
        if (this.s != null) {
            try {
                int v0 = pqb.v0(pqb.oi, this.A0);
                int v02 = pqb.v0(pqb.pi, this.A0);
                int v03 = pqb.v0(pqb.ni, this.A0);
                if (this.n6 != null && pqb.c1(v0)) {
                    v0 = pqb.a(0.05f, -0.04f, this.n6.c(false));
                    sd7 sd7Var = this.n6;
                    if (sd7Var != null) {
                        int d = sd7Var.d(pqb.I.o());
                        v02 = pqb.C(pqb.I.o(), pqb.v0(pqb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                m49 m49Var = this.v6;
                m49 m49Var2 = this.s;
                int[] iArr = this.w6;
                if (m49Var == m49Var2 && iArr[0] == v0 && iArr[1] == v02 && iArr[2] == v03) {
                    return;
                }
                this.v6 = m49Var2;
                iArr[0] = v0;
                iArr[1] = v02;
                iArr[2] = v03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                in2 in2Var = new in2(mutate, pqb.h0(gl.M(56.0f), v0, v02), 0, 0);
                int M = gl.M(56.0f);
                int M2 = gl.M(56.0f);
                in2Var.e = M;
                in2Var.f = M2;
                this.s.setBackground(in2Var);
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
        mu8 mu8Var;
        int i;
        int f2;
        mw8 mw8Var;
        ou8 ou8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0);
            this.m2 = f;
            float T1 = gl.T1(f, this.n2);
            this.l2 = T1;
            H1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(gl.S1((float) Math.ceil(this.b2), 0.0f, T1));
            this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, T1));
            ns8 ns8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            ns8Var.I = T1;
            ns8Var.J = f3;
            ns8Var.H = z2;
            qs8 qs8Var = this.v0;
            if (qs8Var != null) {
                qs8Var.setExpandProgress(T1);
            }
            mw8 mw8Var2 = this.w0;
            if (mw8Var2 != null) {
                mw8Var2.setExpandProgress(T1);
            }
            xxa xxaVar = this.T;
            if (xxaVar != null) {
                xxaVar.setParentExpanded(T1);
            }
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                gr8Var.setParentExpanded(T1);
            }
            p3(T1);
            zw8 zw8Var = this.c0;
            if (zw8Var != null) {
                zw8Var.setParentExpanded(T1);
            }
            doa doaVar = this.U0;
            if (doaVar != null) {
                float f4 = 1.0f - T1;
                doaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                doa doaVar2 = this.U0;
                doaVar2.setClickable(doaVar2.getAlpha() > 0.5f);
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
            hw9 hw9Var = this.L;
            if (hw9Var != null) {
                hw9Var.b(en2.f(T1, pqb.v0(pqb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : en2.f(T1, pqb.v0(pqb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            n43 n43Var = this.J;
            if (n43Var != null) {
                n43Var.a(T1);
            }
            n43 n43Var2 = this.K;
            if (n43Var2 != null) {
                n43Var2.a(T1);
            }
            M3(T1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = gl.O(8.0f);
            float O2 = gl.O(this.q2 ? 8.0f : -24.0f);
            float O3 = gl.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float W1 = (((this.Q1 + f7) - W1()) - gl.O(30.0f)) - this.f.getBottom();
            float z3 = dp1.z(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - T1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * T1;
            float f12 = (z3 * f11) + (f5 * f10);
            float f13 = T1 * T1;
            float f14 = (O3 * f13) + f12;
            float z4 = (W1 * f13) + (dp1.z(W1, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = gl.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float W12 = (((this.Q1 + f7) - W1()) - gl.O(10.0f)) - this.r.getBottom();
            float z5 = dp1.z(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (z5 * f11) + (f6 * f10);
            float z6 = (f13 * W12) + (f11 * dp1.z(W12, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? gl.m : 0)) - (gl.p * 21.0f)))) + gl.M(1.3f);
            float O5 = gl.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, z4));
            this.r.setTranslationX(f2(f16, Math.min(1.0f, C1) * this.C6));
            this.r.setTranslationY(g2(Math.max(O5, z6)));
            G3();
            Z3();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                v0 = pqb.v0(num.intValue(), this.A0);
                if (num.intValue() == pqb.si) {
                    z = true;
                    this.r.setTextColor(en2.f(T1, z1(v0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > d2()) {
                        this.f.setPivotY(gl.V1(T1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * C1) + 1.0f;
                        this.f.setScaleX(gl.S1(f17, 1.38f, T1));
                        this.f.setScaleY(gl.S1(f17, 1.38f, T1));
                    }
                    O2(0, Math.min(1.0f, C1), true);
                    mu8Var = this.F6;
                    if (mu8Var != null) {
                        mu8Var.a(en2.f(this.l2, pqb.p1(0.5f, pqb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    ps1 ps1Var = this.f;
                    if (this.n6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = en2.f(this.l2, pqb.v0(pqb.mi, this.A0), -1);
                    }
                    ps1Var.setTextColor(f2);
                    this.actionBar.H(this.n6 == null ? i : en2.f(T1, pqb.v0(pqb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(T1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) gl.S1(gl.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
                    layoutParams.height = (int) gl.S1(gl.O(100.0f), (this.Q1 + f7) / this.c2, T1);
                    V1();
                    this.Y.requestLayout();
                    mw8Var = this.w0;
                    if (mw8Var != null) {
                        mw8Var.setExpandProgress(T1);
                    }
                    J3();
                    ou8Var = this.d1;
                    if (ou8Var == null && ou8Var.L) {
                        ou8Var.invalidate();
                        return;
                    }
                }
            } else {
                v0 = pqb.v0(pqb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(en2.f(T1, z1(v0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > d2()) {
            }
            O2(0, Math.min(1.0f, C1), true);
            mu8Var = this.F6;
            if (mu8Var != null) {
            }
            ps1 ps1Var2 = this.f;
            if (this.n6 == null) {
            }
            ps1Var2.setTextColor(f2);
            this.actionBar.H(this.n6 == null ? i : en2.f(T1, pqb.v0(pqb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(T1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) gl.S1(gl.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
            layoutParams2.height = (int) gl.S1(gl.O(100.0f), (this.Q1 + f7) / this.c2, T1);
            V1();
            this.Y.requestLayout();
            mw8Var = this.w0;
            if (mw8Var != null) {
            }
            J3();
            ou8Var = this.d1;
            if (ou8Var == null) {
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
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        pja pjaVar;
        if (super.onBackPressed(z)) {
            mt8 mt8Var = this.O;
            if (mt8Var == null || (pjaVar = mt8Var.L0) == null || !pjaVar.o0) {
                if (this.N4 == -1 || mt8Var == null || !mt8Var.F1) {
                    return this.actionBar.isEnabled();
                }
                if (z) {
                    mt8Var.E(true);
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
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.onConfigurationChanged(configuration);
        }
        o2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - c2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0517, code lost:
    
        if (((qoa) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L189;
     */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x084a  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        r7 r7Var;
        tu8 tu8Var;
        r7 r7Var2;
        Object obj;
        r6 r6Var;
        r7 j;
        long j2;
        boolean z2;
        TLRPC.Chat chat;
        dk3 dk3Var;
        ui3 ui3Var;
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
                vl5 vl5Var = this.parentLayout;
                if (vl5Var != null && vl5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof nz1) {
                        this.m5 = (nz1) obj2;
                    }
                    if (obj2 instanceof kk6) {
                        obj2 = ((kk6) obj2).N;
                    }
                    if ((obj2 instanceof dk3) && (ui3Var = (dk3Var = (dk3) obj2).H3) != null) {
                        bj3 bj3Var = ui3Var.a;
                        if (km8.A(bj3Var)) {
                            this.l5 = dk3Var;
                            this.m5 = bj3Var;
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
                byte b2 = 8;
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
                        if ((nz1Var2 instanceof cv1) && fd2.p0(((cv1) nz1Var2).e)) {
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
                    layoutParams.rightMargin = (int) ((gl.p * (-21.0f)) + gl.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((gl.p * 21.0f) + (gl.q.x - gl.M(117.0f)));
                        float measureText = (this.f.getPaint().measureText(this.f.getText().toString()) * 1.12f) + this.f.getSideDrawablesSize();
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        if (ceil < measureText) {
                            layoutParams2.width = (int) Math.ceil(r3 / 1.12f);
                        } else {
                            layoutParams2.width = -2;
                        }
                        this.f.setLayoutParams(layoutParams2);
                        this.S1 = c2();
                    } else {
                        j2 = 0;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((gl.q.x - gl.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 0.0f, 1.0f));
                    m49 m49Var = this.s;
                    if (m49Var != null && m49Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_X, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_Y, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.ALPHA, 1.0f));
                    }
                    qs8 qs8Var = this.v0;
                    if (qs8Var != null && this.J1 == 2) {
                        qs8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<qs8, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = X1(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.G(1090519039, false);
                        mu8 mu8Var = this.F6;
                        if (mu8Var != null) {
                            mu8Var.a(603979775);
                        }
                        du8 du8Var = this.N;
                        du8Var.F = true;
                        du8Var.setVisibility(0);
                    }
                    byte b3 = this.J1;
                    ps1 ps1Var = this.f;
                    if (b3 == 2) {
                        ps1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ps1, Float>) View.ALPHA, 1.0f));
                    } else {
                        ps1Var.setAlpha(1.0f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        qs8 qs8Var2 = this.v0;
                        if (a > j2) {
                            qs8Var2.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<qs8, Float>) View.ALPHA, 1.0f));
                        } else {
                            qs8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    }
                    mw8 mw8Var = this.w0;
                    if (mw8Var != null) {
                        mw8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<mw8, Float>) View.ALPHA, 1.0f));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<doa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<doa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<doa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    }
                    ns8 ns8Var = this.f0;
                    if (ns8Var != null) {
                        ns8Var.setCrossfadeProgress(1.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, nt8.h0, 0.0f));
                    }
                    nz1 nz1Var3 = this.m5;
                    if (nz1Var3 != null) {
                        l82 p = nz1Var3.p();
                        if (p != null) {
                            h82 h82Var = p.e;
                            dk3 dk3Var2 = this.l5;
                            View C = (dk3Var2 == null || dk3Var2.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                            RectF rectF = this.l6;
                            this.k6 = plc.c(h82Var, C, rectF) ? rectF.left : 0.0f;
                            if (p.getSubtitleTextView() instanceof qoa) {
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
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ps8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b4 = this.J1;
                        ps8 ps8Var = this.r;
                        if (b4 == 2) {
                            ps8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ps8, Float>) View.ALPHA, 1.0f));
                        } else {
                            ps8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    r7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    m49 m49Var2 = this.s;
                    if (m49Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(m49Var2, (Property<m49, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<m49, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ps1, Float>) View.ALPHA, 0.0f));
                    }
                    qs8 qs8Var3 = this.v0;
                    if (qs8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(qs8Var3, (Property<qs8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(qs8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    mw8 mw8Var2 = this.w0;
                    if (mw8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(mw8Var2, (Property<mw8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<doa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<doa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<doa, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    ns8 ns8Var2 = this.f0;
                    if (ns8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ns8Var2, nt8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof cv1) {
                        cv1 cv1Var = (cv1) eVar;
                        sq1 sq1Var = cv1Var.p1;
                        gl.L(sq1Var, new a88((Object) this, (Object) sq1Var, (Object) cv1Var, (byte) 12));
                        View subtitleTextView2 = sq1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof qoa) && ((qoa) subtitleTextView2).getLeftDrawable() != null) || sq1Var.T[0] || q2(sq1Var)) {
                            this.a5 = sq1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ps8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            tu8Var = this.G6;
                            if (tu8Var != null) {
                                tu8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(t43.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ps8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        tu8Var = this.G6;
                        if (tu8Var != null) {
                        }
                    } else {
                        nz1 nz1Var4 = this.m5;
                        if (nz1Var4 != null && nz1Var4.p() != null) {
                            l82 p2 = this.m5.p();
                            gl.L(p2, new wp8(this, p2, b2));
                            if (q2(p2)) {
                                View subtitleTextView3 = p2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof cv1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ps8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                tu8Var = this.G6;
                                if (tu8Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        tu8Var = this.G6;
                        if (tu8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ur8(this, b));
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
                animatorSet.addListener(new db2((Object) this, (Object) aVar, (View) r7Var2, (Object) runnable, (byte) 3));
                animatorSet.setInterpolator(this.J1 == 2 ? t43.f : new DecelerateInterpolator());
                gl.e3(new zs(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        es8 es8Var = this.a;
        if (es8Var != null) {
            es8Var.k1();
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
        kla klaVar;
        cu8 cu8Var;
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
        this.i5 = d98.h(this.arguments.getString("vcard_phone"), false);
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
                    getMessagesStorage().a.c(new wp8(this, countDownLatch, (byte) 9));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().a4(this.F2, true);
                    }
                }
                l34 l34Var = this.Y1;
                if (l34Var != null) {
                    l34Var.i();
                }
                if (this.F2.megagroup) {
                    Z1(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, ep7.T);
                getNotificationCenter().b(this, ep7.g1);
                getNotificationCenter().b(this, ep7.w2);
                getNotificationCenter().b(this, ep7.b1);
                getNotificationCenter().b(this, ep7.r3);
                ep7.e().b(this, ep7.E5);
                this.D2 = new ArrayList();
                b4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (fd2.T(this.F2)) {
                    getMessagesController().e3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                O3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                klaVar = this.R;
                if (klaVar != null) {
                    klaVar.b(this);
                    this.R = null;
                    klaVar = null;
                }
                if (klaVar == null) {
                }
                klaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, ep7.s);
                getNotificationCenter().b(this, ep7.u);
                getNotificationCenter().b(this, ep7.t5);
                getNotificationCenter().b(this, ep7.D1);
                getNotificationCenter().b(this, ep7.c0);
                getNotificationCenter().b(this, ep7.y5);
                getNotificationCenter().b(this, ep7.I5);
                getNotificationCenter().b(this, ep7.k3);
                getNotificationCenter().b(this, ep7.i5);
                getNotificationCenter().b(this, ep7.A3);
                getNotificationCenter().b(this, ep7.E3);
                getNotificationCenter().b(this, ep7.F3);
                getNotificationCenter().b(this, ep7.y1);
                getNotificationCenter().b(this, ep7.h3);
                getNotificationCenter().b(this, ep7.I3);
                getNotificationCenter().b(this, ep7.Y3);
                getNotificationCenter().b(this, ep7.Z3);
                ep7.e().b(this, ep7.l4);
                e4();
                cu8Var = this.d;
                if (cu8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new sr8(this, (byte) 5));
                }
                setBulletinDelegate(new s10(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                m3();
                this.N6 = !this.J0 ? gl.M(72.0f) : 0;
                this.O6 = this.J0 ? gl.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().a1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        l34 l34Var2 = this.Y1;
        if (l34Var2 != null) {
            l34Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, ep7.N);
            getNotificationCenter().b(this, ep7.s1);
            getNotificationCenter().b(this, ep7.a0);
            getNotificationCenter().b(this, ep7.Y);
            getNotificationCenter().b(this, ep7.g0);
            getNotificationCenter().b(this, ep7.D0);
            getNotificationCenter().b(this, ep7.E0);
            getNotificationCenter().b(this, ep7.k0);
            ep7.e().b(this, ep7.A4);
            this.k1 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                ot6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (cec.D(X1)) {
                yo5 yo5Var = new yo5(0, true, true);
                this.r0 = yo5Var;
                yo5Var.I = true;
                yo5Var.a = this;
                yo5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            klaVar = this.R;
            if (klaVar != null && klaVar.s != this.g1) {
                klaVar.b(this);
                this.R = null;
                klaVar = null;
            }
            if (klaVar == null) {
                klaVar = new kla(this);
                this.R = klaVar;
            }
            klaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ep7.s);
            getNotificationCenter().b(this, ep7.u);
            getNotificationCenter().b(this, ep7.t5);
            getNotificationCenter().b(this, ep7.D1);
            getNotificationCenter().b(this, ep7.c0);
            getNotificationCenter().b(this, ep7.y5);
            getNotificationCenter().b(this, ep7.I5);
            getNotificationCenter().b(this, ep7.k3);
            getNotificationCenter().b(this, ep7.i5);
            getNotificationCenter().b(this, ep7.A3);
            getNotificationCenter().b(this, ep7.E3);
            getNotificationCenter().b(this, ep7.F3);
            getNotificationCenter().b(this, ep7.y1);
            getNotificationCenter().b(this, ep7.h3);
            getNotificationCenter().b(this, ep7.I3);
            getNotificationCenter().b(this, ep7.Y3);
            getNotificationCenter().b(this, ep7.Z3);
            ep7.e().b(this, ep7.l4);
            e4();
            cu8Var = this.d;
            if (cu8Var != null) {
                cu8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && cec.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new sr8(this, (byte) 5));
            }
            setBulletinDelegate(new s10(this, (byte) 17));
            if (this.e1 != 0 && cec.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            m3();
            this.N6 = !this.J0 ? gl.M(72.0f) : 0;
            this.O6 = this.J0 ? gl.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.L0();
        }
        kla klaVar = this.R;
        if (klaVar != null) {
            klaVar.b(this);
        }
        kla klaVar2 = this.R;
        if (klaVar2 != null) {
            klaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.s);
        getNotificationCenter().n(this, ep7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ep7.t5);
        getNotificationCenter().n(this, ep7.D1);
        getNotificationCenter().n(this, ep7.c0);
        getNotificationCenter().n(this, ep7.y5);
        getNotificationCenter().n(this, ep7.I5);
        getNotificationCenter().n(this, ep7.k3);
        getNotificationCenter().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.A3);
        getNotificationCenter().n(this, ep7.E3);
        getNotificationCenter().n(this, ep7.F3);
        getNotificationCenter().n(this, ep7.y1);
        getNotificationCenter().n(this, ep7.h3);
        getNotificationCenter().n(this, ep7.I3);
        getNotificationCenter().n(this, ep7.Y3);
        getNotificationCenter().n(this, ep7.Z3);
        ep7.e().n(this, ep7.l4);
        os8 os8Var = this.o0;
        if (os8Var != null) {
            os8Var.K();
        }
        cv8 cv8Var = this.n0;
        if (cv8Var != null) {
            cv8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, ep7.s1);
            getNotificationCenter().n(this, ep7.N);
            getNotificationCenter().n(this, ep7.a0);
            getNotificationCenter().n(this, ep7.Y);
            getNotificationCenter().n(this, ep7.g0);
            getNotificationCenter().n(this, ep7.D0);
            getNotificationCenter().n(this, ep7.E0);
            getNotificationCenter().n(this, ep7.k0);
            ep7.e().n(this, ep7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            ep7.e().n(this, ep7.E5);
            getNotificationCenter().n(this, ep7.r3);
            getNotificationCenter().n(this, ep7.T);
            getNotificationCenter().n(this, ep7.g1);
            getNotificationCenter().n(this, ep7.w2);
            getNotificationCenter().n(this, ep7.b1);
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setImageDrawable(null);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.c();
        }
        ss8 ss8Var = this.Z4;
        if (ss8Var != null) {
            ss8Var.c();
        }
        qu8 qu8Var = this.z2;
        if (qu8Var != null && this.y2) {
            qu8Var.b(true);
            this.z2 = null;
        }
        k61 k61Var = this.D5;
        if (k61Var != null) {
            this.D5 = null;
            gl.d3(k61Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        aka akaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.i();
        }
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.g();
        }
        mt8 mt8Var = this.O;
        if (mt8Var == null || (akaVar = mt8Var.W) == null) {
            return;
        }
        akaVar.e = false;
        if (akaVar.c != null) {
            akaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.j(i, strArr, iArr);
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
                pnc.h(getParentActivity(), null, i);
                return;
            } else {
                pnc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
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
            pnc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        pnc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        vs8 vs8Var;
        super.onResume();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.e1 = true;
            zja zjaVar = mt8Var.K;
            if (zjaVar != null) {
                zjaVar.f();
            }
            fla flaVar = mt8Var.N;
            if (flaVar != null) {
                flaVar.f();
            }
            gla glaVar = mt8Var.M;
            if (glaVar != null) {
                glaVar.X(false);
            }
            for (int i = 0; i < mt8Var.n0.length; i++) {
                mt8Var.N(i);
            }
            aka akaVar = mt8Var.W;
            if (akaVar != null) {
                akaVar.e = true;
                if (akaVar.c != null) {
                    akaVar.a.onResume();
                }
            }
        }
        o2();
        cu8 cu8Var = this.d;
        if (cu8Var != null) {
            this.X4 = true;
            cu8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (vs8Var = this.U) != null && vs8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.k();
            setParentActivityTitle(sc6.M0(2131745215, null));
        }
        d4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 10));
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
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.a();
        }
        X3();
        N2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(pqb.v0(pqb.i6, this.A0));
            F3();
            i4();
            A1();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vna vnaVar;
        if (z && (vnaVar = this.simpleActionBar) != null) {
            vnaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        xxa xxaVar = this.T;
                        if (xxaVar != null) {
                            xxaVar.setParentExpanded(0.0f);
                        }
                        gr8 gr8Var = this.a0;
                        if (gr8Var != null) {
                            gr8Var.setParentExpanded(0.0f);
                        }
                        p3(0.0f);
                        zw8 zw8Var = this.c0;
                        if (zw8Var != null) {
                            zw8Var.setParentExpanded(0.0f);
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
            vs8 vs8Var = this.U;
            if (vs8Var != null && vs8Var.getVisibility() == 0) {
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
        vs8 vs8Var = this.U;
        if (vs8Var == null || vs8Var.getVisibility() != 0) {
            return;
        }
        vs8 vs8Var2 = this.U;
        if (z) {
            vs8Var2.setAlpha(1.0f - f);
        } else {
            vs8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        gr8 gr8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (gr8Var = this.a0) != null) {
            ArrayList arrayList = gr8Var.a;
            if (gr8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dr8 dr8Var = (dr8) arrayList.get(i);
                    j49 j49Var = dr8Var.k;
                    if (j49Var != null) {
                        if (dr8Var.a == 15) {
                            j49Var.H(14);
                        } else {
                            j49Var.H(0);
                        }
                        dr8Var.k.start();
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
                    gr8 gr8Var2 = this.a0;
                    if (gr8Var2 != null) {
                        this.f6[3] = gr8Var2.getAlpha();
                    }
                    mw8 mw8Var = this.w0;
                    if (mw8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = mw8Var.e;
                        fArr2[5] = mw8Var.f;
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
                    jh5 jh5Var = this.H6;
                    if (jh5Var != null) {
                        jh5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{ep7.r, ep7.s, ep7.W, ep7.X, ep7.E0, ep7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{ep7.r, ep7.s, ep7.W, ep7.X, ep7.u4}, this.T4, true);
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
        ce7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ce7.Q2(userFull);
    }

    public final void p3(float f) {
        this.P5 = f;
        wu8 wu8Var = this.O5;
        if (wu8Var != null) {
            wu8Var.b(f);
        }
        V3();
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        long j = ((qg7) arrayList.get(0)).a;
        Bundle l = ks2.l("scrollToTopOnResume", true);
        if (fg3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (fg3.D(j)) {
            l.putLong("user_id", j);
        } else if (fg3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, dk3Var, null, null)) {
            return false;
        }
        ep7 notificationCenter = getNotificationCenter();
        int i3 = ep7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new cv1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(caa.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            eaa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean q2(l82 l82Var) {
        nz1 nz1Var = this.m5;
        if (((nz1Var instanceof cv1) && !((cv1) nz1Var).x4) || !(l82Var.getSubtitleTextView() instanceof qoa)) {
            return false;
        }
        return !TextUtils.equals(((qoa) l82Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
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
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.setChatInfo(this.v2);
        }
        os8 os8Var = this.o0;
        if (os8Var != null && !this.q1) {
            os8Var.setChatInfo(this.v2);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null && (chatFull3 = this.v2) != null) {
            qs8Var.setStories(chatFull3.stories);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setHasStories(M2());
        }
        T1();
        if (this.f1 != 0) {
            boolean z = g11.a;
            boolean z2 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                gr8Var.o(3, z2);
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
            jh5 jh5Var = this.H6;
            byte b = 1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.J6 = null;
            this.H6 = new jh5(getParentActivity(), 3);
            this.I6 = pqb.v(tL_emojiStatusCollectible.center_color | (-16777216), pqb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.H6.setPadding(gl.M(4.0f), 0, gl.M(4.0f), gl.M(2.0f));
            this.H6.k(pqb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.H6, que.c(24.0f, -1));
            this.H6.v(9.33f);
            jh5 jh5Var2 = this.H6;
            Typeface o = gl.o();
            jh5Var2.I.x(o);
            jh5Var2.K.setTypeface(o);
            this.H6.u(tL_emojiStatusCollectible.title);
            jh5 jh5Var3 = this.H6;
            jh5Var3.d = -1L;
            jh5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            jh5 jh5Var4 = this.H6;
            jh5Var4.getClass();
            jh5Var4.E = gl.O(4.0f);
            jh5Var4.F = gl.O(2.66f);
            this.H6.s();
            this.H6.r(16.0f);
            this.H6.w();
            this.H6.setOnClickListener(new vr8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < gl.M(82.0f)) {
                this.J6 = Boolean.FALSE;
                this.H6.setAlpha(0.0f);
            }
            J3();
            jh5 jh5Var5 = this.H6;
            Objects.requireNonNull(jh5Var5);
            gl.e3(new tg(jh5Var5, (byte) 7), 6000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    public final void s2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                xd7 xd7Var = new xd7(this.currentAccount, a());
                this.b0 = xd7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = xd7Var.c;
                    arrayList.clear();
                    xd7Var.b();
                    arrayList.add(0, xd7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.z().R0 == this.b0 && MediaController.z().H((y57) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.z().k();
            z = false;
        }
        MediaController.z().R0 = this.b0;
        MediaController.z().S0.clear();
        MediaController.z().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.z().W((y57) this.b0.c.get(0));
        }
        showDialog(new i20(getParentActivity(), this.A0));
    }

    public final void s3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof zfc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof km) {
            km kmVar = (km) t;
            this.f0.w(null, null, kmVar);
            if (z) {
                kmVar.f(this.f0);
                return;
            }
            return;
        }
        io5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.r0;
        if (yo5Var == null || (str = yo5Var.f) == null) {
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
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(gl.S1(j2(gl.M(2.0f), 2, this.actionBar.getBackButton()), gl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                gr8Var.setParentExpanded(f);
            }
            p3(f);
            zw8 zw8Var = this.c0;
            if (zw8Var != null) {
                zw8Var.setParentExpanded(f);
            }
            xxa xxaVar = this.T;
            if (xxaVar != null) {
                xxaVar.setParentExpanded(f);
            }
            G3();
            Z3();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(gl.M(48.0f) - (gl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            kqb kqbVar = this.A0;
            int[][] iArr = rb0.L;
            v0 = pqb.v0(pqb.a7, kqbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = pqb.v0(pqb.s8, this.A0);
        }
        this.d1.setBackgroundColor(en2.f(f, en2.o(i, 0), v0));
        hvb hvbVar = this.m0;
        int f2 = en2.f(f, i, v0);
        hvbVar.k = true;
        hvbVar.b.setColor(f2);
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            kqb kqbVar2 = this.A0;
            int[][] iArr2 = rb0.L;
            v02 = pqb.v0(pqb.g8, kqbVar2);
        }
        this.actionBar.H(en2.f(this.T1, pqb.v0(pqb.v8, this.A0), v02), false);
        int v04 = this.n6 == null ? pqb.v0(pqb.mi, this.A0) : -1;
        int v05 = pqb.v0(pqb.A8, this.A0);
        ps1 ps1Var = this.f;
        if (ps1Var != null && this.J1 != 2) {
            ps1Var.setTextColor(en2.f(f, v05, v04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = pqb.v0(pqb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            kqb kqbVar3 = this.A0;
            int[][] iArr3 = rb0.L;
            v03 = pqb.v0(pqb.h8, kqbVar3);
        }
        int v06 = pqb.v0(zArr[0] ? pqb.pa : pqb.B8, this.A0);
        ps8 ps8Var = this.r;
        if (ps8Var != null && this.J1 != 2) {
            ps8Var.setTextColor(en2.f(f, v06, z1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        kqb kqbVar4 = this.A0;
        int[][] iArr4 = rb0.L;
        int v07 = pqb.v0(pqb.p8[rb0.d(j)], kqbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = rb0.c(j2);
        if (v07 != c) {
            this.q0.g(en2.f(f, c, v07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(en2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        N2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        wt8 wt8Var = this.j6;
        if (wt8Var != null) {
            wt8Var.invalidate();
        }
        if (a() > 0) {
            ns8 ns8Var = this.f0;
            if (ns8Var != null) {
                ns8Var.setProgressToStoriesInsets(this.T1);
            }
            qs8 qs8Var = this.v0;
            if (qs8Var != null) {
                qs8Var.setProgressToStoriesInsets(this.T1);
            }
            mw8 mw8Var = this.w0;
            if (mw8Var != null) {
                mw8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(vl5 vl5Var) {
        super.setParentLayout(vl5Var);
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.g();
            this.Y1 = null;
        }
        if (vl5Var == null || vl5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new l34(vl5Var.getParentActivity().getWindow(), new hr8(this, (byte) 0));
    }

    public final void t2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!fd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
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
                xd9.G0(a(), this);
                break;
            case 9:
                K2(false);
                break;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                hd hdVar = new hd(3, this.A0, getParentActivity());
                hdVar.q(200L);
                ce7.s1(this.currentAccount).O1().j(a(), new s45(this, hdVar, (byte) 21), true, this.A0);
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
                    gv5 K = gv5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, sc6.M0(2131746219, null), new b76(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, sc6.M0(2131746397, null), new cs8(f3, b), false);
                    K.b(R.drawable.msg_edit, sc6.M0(2131746339, null), new b76(this, (byte) 27), false);
                    K.h0 = true;
                    K.d0(f - gl.M(8.0f), this.a0.getMeasuredHeight() - gl.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new gea(null));
                break;
        }
    }

    @Override // hka
    public final boolean u() {
        return this.i6;
    }

    public final /* synthetic */ void u2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            pg1.I0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            pg1.J0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    @Override // jk6
    public final void v() {
        this.a.B0(0);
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
            ce7.s1(i).U(this.f5, j3);
        } else {
            ce7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Y3(false, false);
        d21 d21Var = new d21(getParentActivity(), this.A0);
        d21Var.h(R.raw.chats_infotip, new String[0]);
        d21Var.b.setText(sc6.M0(2131746123, null));
        e31.b0(this).b(d21Var, 1500).j();
    }

    public final void v3(ut8 ut8Var) {
        if (this.o5 == ut8Var) {
            return;
        }
        this.o5 = ut8Var;
        gl.e0(this.a, new mr8(this, (byte) 0));
    }

    public final void w2(bh2[] bh2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new gf2((byte) 4));
        bh2 bh2Var = bh2VarArr[0];
        if (bh2Var != null && bh2Var.b()) {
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

    @Override // xo5
    public final boolean x() {
        return false;
    }

    public final void x2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        cu8 cu8Var;
        if (getParentActivity() != null) {
            this.a.F0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    kt0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new g7c((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (X12 == null || !X12.bot_can_edit) {
                        return;
                    }
                    presentFragment(new bc(this.e1));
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
                if (i2 < 0 || (cu8Var = this.d) == null) {
                    return;
                }
                cu8Var.g(i2);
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
                lu2 lu2Var = new lu2(bundle, this.A0);
                lu2Var.P = new bs8(this, X13);
                presentFragment(lu2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) ij.f0(getParentActivity(), sc6.M0(2131751465, null), sc6.M0(2131751549, null), sc6.M0(2131751548, null), sc6.M0(2131751555, null), new mr8(this, b), this.A0, false).c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = sc6.M0(2131745930, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745951, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                bh2[] bh2VarArr = new bh2[1];
                if (M02 != null && fd2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    bh2 bh2Var = new bh2(1, this.A0, getParentActivity());
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackgroundDrawable(pqb.L0(false));
                    bh2VarArr[0].e(sc6.M0(2131753712, null), "", true, false, false);
                    bh2VarArr[0].setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                    linearLayout.addView(bh2VarArr[0], que.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(sc6.M0(2131745949, null), new ka8((Object) this, (Object) bh2VarArr, (byte) 12));
                alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 24));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    nrb.X(textView2, pqb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new zm5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(ij.S(getParentActivity(), this.E2, this.A0).a);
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
                    yc4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                X2();
                return;
            }
            if (i == this.W3) {
                xd9.G0(a(), this);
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
                    showDialog(new gp2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new gp2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            byte b3 = 5;
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    yd6 yd6Var = new yd6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    yd6Var.m0 = -j2;
                    yd6Var.H0 = tL_channelLocation;
                    presentFragment(yd6Var);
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
                kg2 kg2Var = new kg2(bundle3);
                kg2Var.A0(this.v2);
                presentFragment(kg2Var);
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
                kg2 kg2Var2 = new kg2(bundle4);
                kg2Var2.A0(this.v2);
                presentFragment(kg2Var2);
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
                presentFragment(new k4b(bundle5));
                return;
            }
            if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                kg2 kg2Var3 = new kg2(bundle6);
                kg2Var3.A0(this.v2);
                presentFragment(kg2Var3);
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
                presentFragment(new t96());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(ij.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                n01.u(getParentActivity(), sc6.M0(2131743885, null));
                return;
            }
            if (i == this.t3) {
                n01.u(getParentActivity(), sc6.M0(2131746502, null));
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
                yc4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = sc6.M0(2131754105, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.U = M03;
                    hdVar2.S = sc6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), new hr8(this, b2));
                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar2);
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
                presentFragment(new b2b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new ikb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                yx4.g1(false, pj0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                tq0 tq0Var = this.t2;
                if (tq0Var != null) {
                    tq0Var.k(!tq0Var.f(), new wp8(this, view, b3));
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
                    ((hnb) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                hnb hnbVar = (hnb) view;
                hnbVar.setChecked(!hnbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = hnbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new zm7(this, r0, (byte) 13));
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
            tu8 tu8Var = this.G6;
            if ((tu8Var == null || !tu8Var.a()) && !R1(i, view)) {
                rnb rnbVar = (rnb) view;
                if (rnbVar.d.getDrawable() != null) {
                    W2(rnbVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x3(int i) {
        SharedPreferences e1 = ce7.e1();
        if (gl.P1()) {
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
        int i = aVar.getOccupyStatusBar() ? gl.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = sla.t2;
        int x = uv6.x(6.666f, eg0.f(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int e = eg0.e(i) + currentActionBarHeight + x;
        this.a6 = e;
        this.O.i1(x, e, eg0.e(this.P6), this.P6 + this.N6);
        this.b6 = gl.M(44.0f) + currentActionBarHeight;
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
            lu8 lu8Var = this.e;
            if (lu8Var.x) {
                int size = lu8Var.r.size();
                lu8 lu8Var2 = this.e;
                if (i < size) {
                    valueOf = lu8Var2.r.get(i);
                } else {
                    int k = ks2.k(1, i, lu8Var2.r);
                    if (k >= 0 && k < this.e.s.size()) {
                        valueOf = this.e.s.get(k);
                    }
                }
            } else {
                if (!lu8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int k2 = ks2.k(1, i, this.e.w);
                    if (k2 >= 0 && k2 < this.e.d.size()) {
                        valueOf = this.e.d.get(k2);
                        z = false;
                        if (!(valueOf instanceof ku8)) {
                            ku8 ku8Var = (ku8) valueOf;
                            vl5 parentLayout = getParentLayout();
                            ku8Var.b.run();
                            gl.g3(parentLayout, ku8Var.c);
                        } else if (valueOf instanceof pd7) {
                            ep7.f(this.currentAccount).k(ep7.c1, this.e.F, ((pd7) valueOf).c);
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
            if (!(valueOf instanceof ku8)) {
            }
            if (z) {
            }
        }
    }

    public final void y3(TLRPC.UserFull userFull, zu8 zu8Var, qu8 qu8Var) {
        this.w2 = userFull;
        xxa xxaVar = this.T;
        if (xxaVar != null) {
            xxaVar.set(userFull.stars_rating);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setStories(this.w2.stories);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setHasStories(M2());
        }
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.setUserInfo(this.w2);
        }
        zu8 zu8Var2 = this.x2;
        if (zu8Var2 == null) {
            this.x2 = zu8Var;
        } else {
            zu8Var = zu8Var2;
        }
        if (zu8Var == null) {
            zu8Var = new zu8(this.currentAccount);
            this.x2 = zu8Var;
        }
        b76 b76Var = new b76(this, (byte) 22);
        if (zu8Var.c) {
            b76Var.run();
        } else {
            zu8Var.h.add(b76Var);
        }
        this.x2.b(this.w2);
        qu8 qu8Var2 = this.z2;
        if (qu8Var2 == null) {
            this.z2 = qu8Var;
        } else {
            qu8Var = qu8Var2;
        }
        boolean z = true;
        if (qu8Var == null) {
            qu8Var = qu8.c(this.currentAccount, this.w2, qu8Var);
            this.z2 = qu8Var;
            this.y2 = qu8Var != null;
        }
        if (qu8Var != null) {
            b76 b76Var2 = new b76(this, (byte) 18);
            if (qu8Var.b) {
                b76Var2.run();
            } else {
                qu8Var.h.add(b76Var2);
            }
        }
        doa doaVar = this.T0;
        if (doaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            doaVar.Q(20, z);
            boolean n2 = n2();
            doa doaVar2 = this.T0;
            if (n2) {
                doaVar2.S(44);
            } else {
                doaVar2.u(44);
            }
        }
    }

    public final int z1(int i, Boolean bool) {
        if (this.n6 == null) {
            return i;
        }
        int v0 = pqb.v0(pqb.s8, this.A0);
        int f = en2.f(0.5f, this.n6.m(pqb.I.o()), this.n6.n(pqb.I.o()));
        if (pqb.c1(v0)) {
            return pqb.C(pqb.I.o(), v0, f, i, (bool == null || bool.booleanValue()) ? f : pqb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : pqb.a(-0.2f, 0.2f, pqb.p1(0.7f, f));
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
                if (j == 0 || (e = vl.e(this.currentAccount, j)) == null || (h = e31.b0(this).h(e, 1, new mr8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void z3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.z0(0, ((view.getTop() - this.a.getMeasuredWidth()) - W1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? gl.m : 0), t43.h);
                return;
            } else {
                this.a.z0(0, view.getTop() - c2(), t43.h);
                return;
            }
        }
        boolean z = W1() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < c2() * 0.6f || f < -1000.0f) && this.Q1 > W1() * 0.6f)) {
                this.a.z0(0, (int) (this.Q1 - W1()), t43.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < W1() * 0.6f) {
                this.a.z0(0, (int) this.Q1, t43.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.z0(0, (int) f4, t43.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.z0(0, view.getTop() - c2(), t43.h);
        }
    }

    @Override // xo5
    public final void S() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

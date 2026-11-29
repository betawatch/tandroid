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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements kp7, vk3, sla, tp5, oka, el6 {
    public static final RectF e7 = new RectF();
    public static final int f7 = hm.L(16.0f);
    public wqb A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public boolean A5;
    public t49 A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public boolean B5;
    public final int[] B6;
    public ep5 C0;
    public zj6 C1;
    public int C2;
    public int C3;
    public int C4;
    public ImageReceiver C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public FrameLayout D5;
    public CharSequence D6;
    public Drawable E;
    public int E0;
    public long E1;
    public TLRPC.EncryptedChat E2;
    public int E3;
    public int E4;
    public FrameLayout[] E5;
    public CharSequence E6;
    public Long F;
    public int F0;
    public float F1;
    public TLRPC.Chat F2;
    public int F3;
    public int F4;
    public SpannableStringBuilder F5;
    public boolean F6;
    public um G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public SpannableStringBuilder G5;
    public float G6;
    public um H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public c61[] H5;
    public float H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public j71 I5;
    public float I6;
    public l53 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public FrameLayout J5;
    public float J6;
    public l53 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public c61 K5;
    public vu8 K6;
    public rw9 L;
    public boolean L0;
    public boolean L1;
    public ep5 L2;
    public int L3;
    public int L4;
    public float L5;
    public cv8 L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public int M4;
    public View M5;
    public ei5 M6;
    public mu8 N;
    public boolean N0;
    public boolean N1;
    public tnb N2;
    public int N3;
    public int N4;
    public int N5;
    public int N6;
    public vt8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public int O5;
    public Boolean O6;
    public v5b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public int P5;
    public TLRPC.TL_emojiStatusCollectible P6;
    public boolean Q;
    public moa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public boolean Q4;
    public int Q5;
    public int Q6;
    public rla R;
    public moa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public om0 R5;
    public boolean R6;
    public boolean S;
    public moa S0;
    public float S1;
    public int S2;
    public int S3;
    public int S4;
    public final dr8 S5;
    public int S6;
    public eya T;
    public moa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public fv8 T5;
    public int T6;
    public tb U;
    public moa U0;
    public int U1;
    public int U2;
    public int U3;
    public int U4;
    public float U5;
    public int U6;
    public q49 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public final g15 V6;
    public q49 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public boolean W4;
    public float W5;
    public final lm0 W6;
    public ei5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public final fn0 X5;
    public eh0 X6;
    public a46 Y;
    public ImageView Y0;
    public h44 Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public gt8 Y5;
    public final Paint Y6;
    public su Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public final ArrayList Z4;
    public AnimatorSet Z5;
    public Drawable Z6;
    public os8 a;
    public pr8 a0;
    public a80 a1;
    public float a2;
    public int a3;
    public int a4;
    public final ArrayList a5;
    public AnimatorSet a6;
    public Drawable a7;
    public u99 b;
    public te7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public byte b5;
    public float b6;
    public Drawable b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public qs8 c;
    public jx8 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public boolean c5;
    public boolean c6;
    public do2 c7;
    public lu8 d;
    public yu8 d0;
    public xu8 d1;
    public float d2;
    public int d3;
    public int d4;
    public boolean d5;
    public final dt8 d6;
    public final int[] d7;
    public uu8 e;
    public zn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public ct8 e5;
    public View e6;
    public nt1 f;
    public xs8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public View f5;
    public int f6;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public float g5;
    public int g6;
    public String h;
    public pd5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public int h5;
    public CharSequence h6;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public int i5;
    public boolean i6;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public int j5;
    public final bt8 j6;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public long k5;
    public float[] k6;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public boolean l5;
    public float l6;
    public tvb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public boolean m5;
    public float m6;
    public String n;
    public lv8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public String n5;
    public boolean n6;
    public ys8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public String o5;
    public fu8 o6;
    public nu8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public String p5;
    public float p6;
    public rc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public bl3 q5;
    public final RectF q6;
    public zs8 r;
    public up5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public j02 r5;
    public float r6;
    public t49 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public final HashSet s5;
    public oe7 s6;
    public tvb t0;
    public boolean t1;
    public tr0 t2;
    public int t3;
    public int t4;
    public du8 t5;
    public final SparseIntArray t6;
    public ax8 u0;
    public int u1;
    public up0 u2;
    public int u3;
    public int u4;
    public final dt8 u5;
    public int u6;
    public at8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public final kt8 v5;
    public AnimatorSet v6;
    public AnimatorSet w;
    public ww8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public int w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public iv8 x2;
    public int x3;
    public int x4;
    public tt8 x5;
    public int x6;
    public Drawable y;
    public final ws8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public float y5;
    public boolean y6;
    public final Paint z0;
    public boolean z1;
    public zu8 z2;
    public int z3;
    public int z4;
    public float z5;
    public boolean z6;

    public ProfileActivity(Bundle bundle, rla rlaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ws8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new zj6();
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
        this.Z4 = new ArrayList();
        this.a5 = new ArrayList();
        this.b5 = (byte) 0;
        this.c5 = true;
        this.d5 = true;
        this.h5 = 0;
        this.i5 = 0;
        this.j5 = 0;
        this.k5 = 0L;
        this.s5 = new HashSet();
        this.u5 = new dt8(this, (byte) 0);
        this.v5 = new kt8(this);
        this.S5 = new dr8(this, (byte) 1);
        this.W5 = 1.0f;
        this.X5 = new fn0(0, new qr8(this, (byte) 6), r53.h, 380L, true);
        this.d6 = new dt8(this, (byte) 1);
        this.j6 = new bt8(this, (byte) 2);
        this.k6 = null;
        this.q6 = new RectF();
        this.t6 = new SparseIntArray();
        this.v6 = null;
        this.w6 = -1;
        this.B6 = new int[3];
        this.C6 = -1.0f;
        g15 g15Var = new g15();
        this.V6 = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.W6 = lm0Var;
        this.Y6 = new Paint();
        this.d7 = new int[7];
        this.R = rlaVar;
        lm0Var.g = new jb9(0, false);
    }

    public static void G1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = e7;
        if (amc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            ul0.b(new ms0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void O2(String str, StringBuilder sb) {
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

    public static SpannableStringBuilder Q1(String str, int i, wqb wqbVar) {
        int v0 = brb.v0(i, wqbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ot8 ot8Var = new ot8(9);
        ot8Var.w = str;
        if (ot8Var.c != null) {
            ot8Var.c = null;
            ot8Var.a();
        }
        ot8Var.f = v0;
        ot8Var.n = false;
        spannableStringBuilder.setSpan(ot8Var, 0, spannableStringBuilder.length(), 0);
        pg4[] pg4VarArr = (pg4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pg4.class);
        if (pg4VarArr != null) {
            for (pg4 pg4Var : pg4VarArr) {
                pg4Var.getClass();
                pg4Var.f = brb.v0(i, wqbVar);
                pg4Var.r = i;
                pg4Var.s = wqbVar;
                pg4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static ProfileActivity S2(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void p3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ie ieVar = new ie(3, null, activity);
        ieVar.j0 = false;
        ieVar.show();
        Utilities.e.c(new tt6((Object) ieVar, z, (Object) activity, (byte) 16));
    }

    public static void s3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(f7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static void x3(int i, View view) {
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

    public static void y3(moa moaVar, boolean z, boolean z2) {
        if (um8.A(moaVar)) {
            moaVar.Y(z, z2);
        } else if (moaVar != null) {
            moaVar.setVisibility(z ? 0 : 8);
        }
    }

    public final void A1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.O == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? hm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = zla.t2;
        int x = ow6.x(6.666f, fh0.f(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int e = fh0.e(i) + currentActionBarHeight + x;
        this.f6 = e;
        this.O.i1(x, e, fh0.e(this.U6), this.U6 + this.S6);
        this.g6 = hm.L(44.0f) + currentActionBarHeight;
        X3();
        I1();
    }

    public final void A2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User Y1;
        lu8 lu8Var;
        if (getParentActivity() != null) {
            this.a.E0();
            byte b = 2;
            byte b2 = 0;
            if (i >= this.n4 && i < this.o4) {
                nc D0 = getMessagesController().D0();
                int i2 = i - this.n4;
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
                TL_agent.setActiveProvider setactiveprovider = new TL_agent.setActiveProvider();
                setactiveprovider.provider = str;
                ConnectionsManager.getInstance(D0.a).sendRequestTyped(setactiveprovider, new lc(b2), new mc(D0, b));
                return;
            }
            if (i == this.p4) {
                c3();
                return;
            }
            if (i == this.T3) {
                TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    ku0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new q7c((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (Y12 == null || !Y12.bot_can_edit) {
                        return;
                    }
                    presentFragment(new cc(this.e1));
                    return;
                }
            }
            if (i == this.R3) {
                boolean z = !getMessagesController().q2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                d41.A(this, z, null).j();
                S3();
                int i3 = this.R3;
                if (i3 < 0 || (lu8Var = this.d) == null) {
                    return;
                }
                lu8Var.g(i3);
                return;
            }
            if (i == this.a4) {
                TLRPC.User Y13 = getMessagesController().Y1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Y13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.n5);
                bundle.putString("first_name_card", this.o5);
                bundle.putString("last_name_card", this.p5);
                hv2 hv2Var = new hv2(bundle, this.A0);
                hv2Var.P = new ls8(this, Y13);
                presentFragment(hv2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) jk.f0(getParentActivity(), nd6.M0(2131751441, null), nd6.M0(2131751525, null), nd6.M0(2131751524, null), nd6.M0(2131751531, null), new tr8(this, b), this.A0, false).c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = nd6.M0(2131745906, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745927, null);
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.k5));
                ai2[] ai2VarArr = new ai2[1];
                if (N0 != null && de2.w(2, N0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ai2 ai2Var = new ai2(1, this.A0, getParentActivity());
                    ai2VarArr[0] = ai2Var;
                    ai2Var.setBackgroundDrawable(brb.L0(false));
                    ai2VarArr[0].e(nd6.M0(2131753688, null), "", true, false, false);
                    ai2VarArr[0].setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                    linearLayout.addView(ai2VarArr[0], dve.o(-1, -2));
                    ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(nd6.M0(2131745925, null), new va8((Object) this, (Object) ai2VarArr, (byte) 12));
                alertDialog$Builder.g(nd6.M0(2131752538, null), new vr8(b2));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    asb.X(textView2, brb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.z4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new un5(bundle2));
                return;
            }
            if (i == this.y4) {
                showDialog(jk.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                X2(view, f, f2, false);
                return;
            }
            if (i == this.T4) {
                getMessagesController().u5(null, this.e1);
                if (d41.a(this)) {
                    d41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.b4) {
                kr0.a(this, this.currentAccount, getMessagesController().Y1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                a3();
                return;
            }
            if (i == this.W3) {
                he9.G0(a(), this);
                return;
            }
            if (i >= this.C4 && i < this.D4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                g(!isEmpty ? chatFull.participants.participants.get(((Integer) this.D2.get(i - this.C4)).intValue()) : chatFull.participants.participants.get(i - this.C4), false, false, view);
                return;
            }
            if (i == this.E4) {
                b3();
                return;
            }
            if (i == this.M3) {
                j3(f, f2, i, view);
                return;
            }
            if (i == this.t4) {
                if (this.F2 != null) {
                    showDialog(new dq2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (Y1 = getMessagesController().Y1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new dq2(this, Y1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    te6 te6Var = new te6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    te6Var.m0 = -j2;
                    te6Var.H0 = tL_channelLocation;
                    presentFragment(te6Var);
                    return;
                }
                return;
            }
            if (i == this.U4) {
                W2(false);
                return;
            }
            if (i == this.F4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                hh2 hh2Var = new hh2(bundle3);
                hh2Var.B0(this.v2);
                presentFragment(hh2Var);
                return;
            }
            if (i == this.G4) {
                presentFragment(new qv0(this.f1));
                return;
            }
            if (i == this.H4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                hh2 hh2Var2 = new hh2(bundle4);
                hh2Var2.B0(this.v2);
                presentFragment(hh2Var2);
                return;
            }
            if (i == this.I4) {
                this.S0.performClick();
                return;
            }
            if (i == this.J4) {
                presentFragment(new au0(0, this.e1));
                return;
            }
            if (i == this.K4) {
                presentFragment(new au0(1, this.e1));
                return;
            }
            if (i == this.L4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new q4b(bundle5));
                return;
            }
            if (i == this.O4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                hh2 hh2Var3 = new hh2(bundle6);
                hh2Var3.B0(this.v2);
                presentFragment(hh2Var3);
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
                presentFragment(new oa6());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(jk.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                m11.u(getParentActivity(), nd6.M0(2131743861, null));
                return;
            }
            if (i == this.t3) {
                m11.u(getParentActivity(), nd6.M0(2131746478, null));
                return;
            }
            if (i == this.w3) {
                p3(getParentActivity(), false);
                return;
            }
            if (i == this.x3) {
                p3(getParentActivity(), true);
                return;
            }
            if (i == this.y3) {
                fd4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M02 = nd6.M0(2131754081, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.U = M02;
                    ieVar2.S = nd6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(nd6.M0(2131747526, null), new qr8(this, b));
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                    showDialog(ieVar2);
                    return;
                }
                return;
            }
            if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.W2) {
                presentFragment(new vf1(null));
                return;
            }
            if (i == this.X2) {
                presentFragment(new UserInfoActivity());
                return;
            }
            byte b3 = 3;
            if (i == this.U2) {
                presentFragment(new u8(3));
                return;
            }
            if (i == this.P2) {
                a3();
                return;
            }
            if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.g4) {
                presentFragment(new h2b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new tkb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                uy4.g1(false, pk0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                tr0 tr0Var = this.t2;
                if (tr0Var != null) {
                    tr0Var.k(!tr0Var.f(), new lr8(this, view, b3));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                up0 up0Var = this.u2;
                if (up0Var != null) {
                    boolean z2 = !up0Var.e;
                    up0Var.f = true;
                    up0Var.e = z2;
                    up0Var.i();
                    ((tnb) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                tnb tnbVar = (tnb) view;
                tnbVar.setChecked(!tnbVar.d());
                if (this.w4 > 0) {
                    getConnectionsManager().cancelRequest(this.w4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().p1(this.e1);
                boolean d = tnbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new un7(this, r1, (byte) 13));
                this.w4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.P3) {
                this.W4 = !this.W4;
                m3();
                view.requestLayout();
                this.d.g(this.P3);
                int i4 = this.w6;
                if (i4 >= 0) {
                    this.c.g1(i4, this.x6 - this.a.getPaddingTop());
                    return;
                }
                return;
            }
            if (i == this.Q3) {
                g3(false);
                return;
            }
            if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new zv1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.V2) {
                if (i == this.I3) {
                    S1(i, view);
                    return;
                } else {
                    j3(f, f2, i, view);
                    return;
                }
            }
            cv8 cv8Var = this.L6;
            if ((cv8Var == null || !cv8Var.a()) && !T1(i, view)) {
                dob dobVar = (dob) view;
                if (dobVar.d.getDrawable() != null) {
                    Z2(dobVar.getImageView());
                }
            }
        }
    }

    public final void A3(CharSequence charSequence) {
        this.h6 = charSequence;
        g4();
    }

    public final int B1(int i, Boolean bool) {
        if (this.s6 == null) {
            return i;
        }
        int v0 = brb.v0(brb.s8, this.A0);
        int f = co2.f(0.5f, this.s6.m(brb.I.o()), this.s6.n(brb.I.o()));
        if (brb.c1(v0)) {
            return brb.C(brb.I.o(), v0, f, i, (bool == null || bool.booleanValue()) ? f : brb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : brb.a(-0.2f, 0.2f, brb.p1(0.7f, f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.U2);
            uu8 uu8Var = this.e;
            if (uu8Var.x) {
                int size = uu8Var.r.size();
                uu8 uu8Var2 = this.e;
                if (i < size) {
                    valueOf = uu8Var2.r.get(i);
                } else {
                    int k = ht2.k(1, i, uu8Var2.r);
                    if (k >= 0 && k < this.e.s.size()) {
                        valueOf = this.e.s.get(k);
                    }
                }
            } else {
                if (!uu8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int k2 = ht2.k(1, i, this.e.w);
                    if (k2 >= 0 && k2 < this.e.d.size()) {
                        valueOf = this.e.d.get(k2);
                        z = false;
                        if (!(valueOf instanceof tu8)) {
                            tu8 tu8Var = (tu8) valueOf;
                            qm5 parentLayout = getParentLayout();
                            tu8Var.b.run();
                            hm.f3(parentLayout, tu8Var.c);
                        } else if (valueOf instanceof le7) {
                            op7.f(this.currentAccount).k(op7.c1, this.e.F, ((le7) valueOf).c);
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
            if (!(valueOf instanceof tu8)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B3(int i) {
        SharedPreferences f1 = ye7.f1();
        if (hm.O1()) {
            return;
        }
        this.K1 = i != 0;
        this.L1 = i != 0;
        k4();
        if (f1.getBoolean("view_animations", true)) {
            this.J1 = i;
        } else if (i == 2) {
            this.n1 = true;
        }
    }

    public final void C1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.b6);
        dt8 dt8Var = this.d6;
        dt8Var.getClass();
        dt8Var.a(aVar, valueOf);
        if (this.b6 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        nt1 nt1Var = this.f;
        int i = -1;
        if (this.s6 != null) {
            f = -1;
        } else {
            f = co2.f(this.l2, brb.v0(brb.mi, this.A0), -1);
        }
        nt1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.s6 == null) {
            i = co2.f(this.l2, brb.v0(brb.v8, this.A0), -1);
        }
        aVar2.I(i, false);
    }

    public final void C2() {
        TLRPC.Document e;
        v31 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().N3()) {
                if (U1()) {
                    return;
                }
                d3(false);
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
                if (j == 0 || (e = wm.e(this.currentAccount, j)) == null || (h = d41.b0(this).h(e, 1, new tr8(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void C3(TLRPC.UserFull userFull, iv8 iv8Var, zu8 zu8Var) {
        this.w2 = userFull;
        eya eyaVar = this.T;
        if (eyaVar != null) {
            eyaVar.set(userFull.stars_rating);
        }
        at8 at8Var = this.v0;
        if (at8Var != null) {
            at8Var.setStories(this.w2.stories);
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.a();
        }
        xs8 xs8Var = this.f0;
        if (xs8Var != null) {
            xs8Var.setHasStories(P2());
        }
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.setUserInfo(this.w2);
        }
        iv8 iv8Var2 = this.x2;
        if (iv8Var2 == null) {
            this.x2 = iv8Var;
        } else {
            iv8Var = iv8Var2;
        }
        if (iv8Var == null) {
            iv8Var = new iv8(this.currentAccount);
            this.x2 = iv8Var;
        }
        w76 w76Var = new w76(this, (byte) 24);
        if (iv8Var.c) {
            w76Var.run();
        } else {
            iv8Var.h.add(w76Var);
        }
        this.x2.b(this.w2);
        zu8 zu8Var2 = this.z2;
        if (zu8Var2 == null) {
            this.z2 = zu8Var;
        } else {
            zu8Var = zu8Var2;
        }
        boolean z = true;
        if (zu8Var == null) {
            zu8Var = zu8.c(this.currentAccount, this.w2, zu8Var);
            this.z2 = zu8Var;
            this.y2 = zu8Var != null;
        }
        byte b = 20;
        if (zu8Var != null) {
            w76 w76Var2 = new w76(this, b);
            if (zu8Var.b) {
                w76Var2.run();
            } else {
                zu8Var.h.add(w76Var2);
            }
        }
        moa moaVar = this.T0;
        if (moaVar != null) {
            TL_account.RequirementToContact Q2 = getMessagesController().Q2(this.e1);
            if (Q2 != null && !(Q2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            moaVar.Q(20, z);
            boolean p2 = p2();
            moa moaVar2 = this.T0;
            if (p2) {
                moaVar2.S(44);
            } else {
                moaVar2.u(44);
            }
        }
    }

    public final void D1() {
        if (this.k6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - hm.L(21.0f));
                this.c2 = hm.R1(0.42f, this.k6[0], l);
                this.a2 = hm.R1(this.p6, this.k6[1], l);
                this.b2 = hm.R1(translationY, this.k6[2], l);
                this.d2 = hm.R1(this.k6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                eya eyaVar = this.T;
                if (eyaVar != null) {
                    eyaVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                at8 at8Var = this.v0;
                if (at8Var != null) {
                    at8Var.invalidate();
                }
                ww8 ww8Var = this.w0;
                if (ww8Var != null) {
                    ww8Var.e = hm.R1(0.0f, this.k6[4], f);
                    this.w0.f = hm.R1(0.0f, this.k6[5], l);
                    ww8 ww8Var2 = this.w0;
                    ww8Var2.h = true;
                    ww8Var2.invalidate();
                }
                vu8 vu8Var = this.K6;
                if (vu8Var != null) {
                    vu8Var.setAlpha((int) hm.R1(0.0f, this.k6[6], l));
                }
                float L = (((this.c2 * 100.0f) / 42.0f) * hm.L(42.0f)) - hm.L(42.0f);
                this.i0.setTranslationX(this.Y.getX() + hm.L(16.0f) + L);
                this.i0.setTranslationY(this.Y.getY() + hm.L(-10.0f) + L);
                this.j0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L);
                this.j0.setTranslationY(this.Y.getY() + hm.L(26.5f) + L);
                this.k0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L);
                this.k0.setTranslationY(this.Y.getY() + hm.L(24.0f) + L);
                this.l0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L);
                this.l0.setTranslationY(this.Y.getY() + hm.L(24.0f) + L);
                float R1 = hm.R1(k2(0), this.k6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - (hm.p * 21.0f)))) + hm.L(1.3f);
                float N = hm.N(22.7f) + floor;
                this.f2 = hm.R1(floor, this.k6[8], l);
                this.h2 = hm.R1(N, this.k6[9], l);
                float L2 = (this.p6 - hm.L(109.0f)) + hm.L(48.0f);
                float R12 = hm.R1(l2(L2, 0, this.f), this.k6[12], l);
                float R13 = hm.R1(l2(L2 + this.z5, 1, this.r) - this.z5, this.k6[13], l);
                this.f.setTranslationX(R12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.z5 + R13);
                this.r.setTranslationY(this.h2);
                this.e2 = R12;
                this.g2 = R13;
                this.f.setScaleX(R1);
                this.f.setScaleY(R1);
                float R14 = hm.R1(k2(1), 1.0f, l);
                this.r.setScaleX(R14);
                this.r.setScaleY(R14);
                N3();
                T3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0));
                R2((int) this.k6[10], l, true);
                pr8 pr8Var = this.a0;
                if (pr8Var != null) {
                    pr8Var.setAlpha(hm.R1(0.0f, this.k6[3], f));
                }
            }
        }
    }

    public final void D2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(getUserConfig().e()));
            if (Y1 == null) {
                Y1 = getUserConfig().f();
                if (Y1 == null) {
                    return;
                } else {
                    getMessagesController().j4(Y1, false, false);
                }
            } else {
                getUserConfig().v(Y1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize w = ad4.w(arrayList, op7.f2, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(arrayList, 800, false, null, false);
            TLRPC.VideoSize x = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ad4.x(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Y1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (w != null) {
                tL_userProfilePhoto.photo_small = w.location;
            }
            if (w2 != null) {
                tL_userProfilePhoto.photo_big = w2.location;
            }
            if (w != null && this.J2 != null) {
                ad4.G(this.currentAccount);
                File J = ad4.J(w, null, true, true);
                ad4.G(this.currentAccount);
                ad4.J(this.J2, null, true, true).renameTo(J);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = mk9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(w.location.volume_id);
                sb2.append("_");
                dp5.z().O(l, mk9.l(sb2, w.location.local_id, "@50_50"), ep5.m(this.currentAccount, 1, Y1));
            }
            if (x != null && str != null) {
                ad4.G(this.currentAccount);
                new File(str).renameTo(ad4.J(x, "mp4", true, true));
            } else if (w2 != null && this.K2 != null) {
                ad4.G(this.currentAccount);
                File J2 = ad4.J(w2, null, true, true);
                ad4.G(this.currentAccount);
                ad4.J(this.K2, null, true, true).renameTo(J2);
            }
            getMessagesController().V0(Y1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Y1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Z1 = getMessagesController().Z1(this.e1);
            if (Z1 != null) {
                Z1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Z1, false);
            }
        }
        this.p2 = (hm.O1() || this.o2 || !this.f0.getImageReceiver().E() || hm.A1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        ys8 ys8Var = this.o0;
        ys8Var.I0 = true;
        ys8Var.L0 = this.L2;
        ys8Var.r1 = null;
        ys8Var.s1 = null;
        ys8Var.setCreateThumbFromParent(false);
        h4(true);
        F3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ye7.t5));
        getNotificationCenter().k(op7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void D3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.y0(0, ((view.getTop() - this.a.getMeasuredWidth()) - Y1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0), r53.h);
                return;
            } else {
                this.a.y0(0, view.getTop() - e2(), r53.h);
                return;
            }
        }
        boolean z = Y1() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < e2() * 0.6f || f < -1000.0f) && this.Q1 > Y1() * 0.6f)) {
                this.a.y0(0, (int) (this.Q1 - Y1()), r53.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < Y1() * 0.6f) {
                this.a.y0(0, (int) this.Q1, r53.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.y0(0, (int) f4, r53.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.y0(0, view.getTop() - e2(), r53.h);
        }
    }

    @Override // vk3
    public final boolean E() {
        return false;
    }

    public final float E1() {
        return Utilities.l((this.Q1 - Y1()) / f2());
    }

    public final /* synthetic */ void E2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(ep5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                i4();
                lu8 lu8Var = this.d;
                if (lu8Var != null) {
                    lu8Var.f();
                }
                Q2(true);
            }
            ys8 ys8Var = this.o0;
            ep5 e = ep5.e(this.K2);
            this.L2 = e;
            ys8Var.A(e, ep5.e(this.J2));
            F3(true, false);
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
            this.u6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new un7(this, str, (byte) 14));
        }
        this.actionBar.u().requestLayout();
    }

    public final void E3() {
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        fv8 fv8Var = new fv8(this.glassEngine, baseSimpleGlass);
        this.T5 = fv8Var;
        xu8 xu8Var = this.d1;
        if (xu8Var != null) {
            int i = xu8Var.I;
            boolean z = xu8Var.c;
            if (fv8Var.i != i || fv8Var.j != z) {
                fv8Var.i = i;
                fv8Var.j = z;
                fv8Var.a();
            }
        }
        this.T5.b(this.U5);
        pr8 pr8Var = this.a0;
        if (pr8Var != null) {
            pr8Var.setGlassFactory(this.T5.c);
        }
        jx8 jx8Var = this.c0;
        if (jx8Var != null) {
            jx8Var.setGlassFactory(this.T5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.T5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.i(this.x5, this.simpleActionBar, this.A0);
        eoa eoaVar = this.simpleActionBar;
        fv8 fv8Var2 = this.T5;
        lm0 lm0Var = fv8Var2.e;
        i15 i15Var = fv8Var2.f;
        eoaVar.v0 = lm0Var;
        eoaVar.w0 = i15Var;
        eoaVar.setBackground(null);
        this.R5 = swd.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.S5);
        Z3();
        baseSimpleGlass.o = this.X6;
        View view = new View(getParentActivity());
        this.e6 = view;
        view.setAlpha(0.0f);
        this.x5.getViewTreeObserver().addOnPreDrawListener(new dc(this, (byte) 6));
        this.O.e(this.e6);
        View view2 = this.e6;
        view2.setBackground(baseSimpleGlass.a(view2));
        View view3 = new View(getParentActivity());
        this.M5 = view3;
        view3.setBackground(baseSimpleGlass.a(view3));
        tt8 tt8Var = this.x5;
        tt8Var.addView(this.M5, tt8Var.indexOfChild(this.Z), dve.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new w76(this, (byte) 23));
        A1();
        W3();
    }

    public final void F1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - hm.L(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        X1();
        k3();
        R2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.g2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.A5 ? 0 : this.r.getPaddingLeft())));
        this.H6 = this.A5 ? 0.0f : this.r.getPaddingLeft();
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final void F2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            v31 Q = d41.b0(this).Q(R.raw.contact_check, 36, nd6.M0(2131746553, null));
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
            ht2.v(null, 2131743502, d41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = nd6.M0(2131746549, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746550, null);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            showDialog(ieVar);
        }
    }

    public final void F3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (!z2) {
            pd5 pd5Var = this.h0;
            if (z) {
                pd5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                pd5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        pd5 pd5Var2 = this.h0;
        byte b = 1;
        if (z) {
            pd5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<pd5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(pd5Var2, (Property<pd5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new mt8(this, z, b));
        this.g0.start();
    }

    public final boolean G2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ye7.t1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = de2.T(this.F2) && !this.F2.megagroup;
        int i = fy5.t1;
        fy5.F0(parentActivity, this, d41.b0(this), z2);
        if (!z || this.U4 != -1) {
            i4();
            lu8 lu8Var = this.d;
            if (lu8Var != null) {
                lu8Var.f();
            }
        }
        if (eVar instanceof zv1) {
            ((zv1) eVar).Xb(false, true);
        }
        return false;
    }

    public final void G3() {
        my0 my0Var;
        zx0 zx0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        wqb wqbVar = null;
        my0 i2 = um8.i(getParentActivity(), false, 1, null);
        zx0 zx0Var2 = i2.y0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != aec.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-hm.L(14.0f));
        linearLayout.addView(limitPreviewView, dve.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, dve.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            n86[] n86VarArr = new n86[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                b31 b31Var = new b31(parentActivity, wqbVar, (byte) 7);
                n86VarArr[i4] = b31Var;
                b31Var.setGravity(17);
                n86VarArr[i4].setTextSize(1, 12.0f);
                asb.X(n86VarArr[i4], brb.y6, null);
                asb.G(n86VarArr[i4], brb.Xc, null);
                frameLayout.addView(n86VarArr[i4], dve.e(-1, -1, op7.D1));
                n86VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                n86VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                n86VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final nk7 nk7Var = new nk7(n86VarArr, (byte) 20);
            byte b5 = a() == aec.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                my0Var = i2;
                textViewArr = n86VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = nd6.H(',', "StarRatingFuture", max);
                String H2 = nd6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                zx0Var = zx0Var2;
                spannableStringBuilder.append((CharSequence) hm.D2(hm.N2(nd6.M0(2131744811, null), -1, i6, new Runnable() { // from class: gs8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        nk7 nk7Var2 = nk7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.e7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                nk7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.e7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                nk7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: hs8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        nk7 nk7Var2 = nk7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.e7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                nk7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.e7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                nk7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = n86VarArr;
                my0Var = i2;
                asb.X(n86VarArr[b4], brb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(hm.S2(nd6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = fh3.k(aec.t0, a());
                    textView.setText(hm.S2(nd6.a0(null, null, 2131744797, objArr)));
                }
                zx0Var = zx0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = nd6.H(',', "StarRatingFuturePreview1", max);
            String H4 = nd6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) hm.D2(hm.N2(nd6.M0(2131744810, null), -1, 2, new Runnable() { // from class: gs8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    nk7 nk7Var2 = nk7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.e7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            nk7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.e7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            nk7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: hs8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    nk7 nk7Var2 = nk7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.e7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            nk7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.e7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            nk7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            my0Var = i2;
            zx0Var = zx0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(hm.o());
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131744792, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = brb.G6;
        asb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, dve.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == aec.h(this.currentAccount).e()) {
            textView3.setText(hm.S2(nd6.M0(2131744793, null)));
            i = 1;
        } else {
            i = 1;
            mk9.r(null, null, 2131744823, new Object[]{fh3.k(aec.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        asb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, dve.t(-1, -2, 17, 20, 0, 20, 12));
        kn8 kn8Var = new kn8(parentActivity, this.A0);
        kn8Var.a.l(nd6.M0(2131744791, null), false);
        String M0 = nd6.M0(2131744826, null);
        int i8 = brb.Fi;
        kn8Var.b.setText(nd6.V(null, null, 2131744822, Q1(M0, i8, this.A0)));
        kn8Var.d.setVisibility(8);
        ImageView imageView = kn8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        wqb wqbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        asb.s(imageView, i7, wqbVar2, mode);
        linearLayout.addView(kn8Var, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        kn8 kn8Var2 = new kn8(parentActivity, this.A0);
        kn8Var2.a.l(nd6.M0(2131744790, null), false);
        kn8Var2.b.setText(nd6.V(null, null, 2131744821, Q1(nd6.M0(2131744826, null), i8, this.A0)));
        kn8Var2.d.setVisibility(8);
        ImageView imageView2 = kn8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        asb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(kn8Var2, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        kn8 kn8Var3 = new kn8(parentActivity, this.A0);
        kn8Var3.a.l(nd6.M0(2131744789, null), false);
        String M02 = nd6.M0(2131744824, null);
        int f = brb.I.o() ? co2.f(0.25f, brb.v0(brb.m6, this.A0), -16777216) : brb.v0(brb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        ot8 ot8Var = new ot8(9);
        ot8Var.w = M02;
        if (ot8Var.c != null) {
            ot8Var.c = null;
            ot8Var.a();
        }
        ot8Var.f = f;
        ot8Var.n = false;
        spannableStringBuilder3.setSpan(ot8Var, 0, spannableStringBuilder3.length(), 0);
        kn8Var3.b.setText(nd6.V(null, null, 2131744820, spannableStringBuilder3));
        kn8Var3.d.setVisibility(8);
        ImageView imageView3 = kn8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        asb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(kn8Var3, dve.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        c61 c61Var = new c61(this.A0, parentActivity, true);
        c61Var.setOnClickListener(new wz(zx0Var, (byte) 1));
        c61Var.i(sxa.l2(nd6.M0(2131743511, null)), false, true);
        linearLayout.addView(c61Var, dve.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        my0 my0Var2 = my0Var;
        my0Var2.O = linearLayout;
        my0Var2.show();
    }

    @Override // tp5
    public final void H(float f) {
        pd5 pd5Var = this.h0;
        if (pd5Var == null) {
            return;
        }
        pd5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void H1() {
        xa9 xa9Var;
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
                os8 os8Var = this.a;
                View G = os8Var.G(view);
                xa9Var = (e99) (G != null ? os8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (xa9Var != null ? xa9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : owe.a((-top) / hm.L(12.0f), 0.0f, 1.0f);
            if (this.W5 != a) {
                this.W5 = a;
                Y3();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.S4;
            if (i3 != -1 && !z) {
                e99 e99Var = (e99) this.a.L(i3);
                z = e99Var != null && e99Var.a.getTop() <= 0;
            }
            if (this.c6 != z) {
                this.c6 = z;
                I1();
                AnimatorSet animatorSet = this.Z5;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.a6;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                a4(true);
                g4();
                l4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.d6, z ? 1.0f : 0.0f));
                this.O.L0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.u5, 0.0f));
                }
                if (this.v0 != null || this.w0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ds8(this, b));
                    arrayList.add(ofFloat);
                }
                K1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.Z5 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.Z5.setInterpolator(r53.f);
                this.Z5.addListener(new bt8(this, b));
                this.Z5.setDuration(150L);
                this.Z5.start();
                op7.e().k(op7.u4, Boolean.TRUE);
            }
            float f = i2;
            if (this.Q1 == f || this.H1) {
                return;
            }
            this.Q1 = f;
            this.d1.invalidate();
            if (this.J1 != 0) {
                this.M1 = this.Q1 > ((float) Y1());
            }
            Q2(true);
        }
    }

    public final void H2(TLRPC.User user, String str, boolean z, boolean z2) {
        tmb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void H3() {
        Long l;
        if (this.Y5 != null) {
            return;
        }
        w3a[] w3aVarArr = new w3a[1];
        Rect rect = hm.Q;
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            Drawable rightDrawable = nt1Var.getRightDrawable();
            nt1 nt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(nt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(nt1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int L = (-(this.Z.getHeight() - rect.centerY())) - hm.L(i);
        float L2 = hm.L(324.0f);
        Point point = hm.q;
        int min = (int) Math.min(L2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = owe.b(centerX - (min / 2), 0, point.x - min);
        ft8 ft8Var = new ft8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, w3aVarArr);
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
        if (Y1 != null) {
            ft8Var.setExpireDateHint(fh3.g(Y1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            ft8Var.setSelected(l2);
        } else {
            um umVar = this.G;
            if (umVar != null) {
                Drawable drawable = umVar.f[0];
                if (drawable instanceof wm) {
                    l = Long.valueOf(((wm) drawable).h());
                    ft8Var.setSelected(l);
                }
            }
            l = null;
            ft8Var.setSelected(l);
        }
        ft8Var.setSaveState(3);
        ft8Var.y(this.G, this.f);
        gt8 gt8Var = new gt8(this, ft8Var);
        this.Y5 = gt8Var;
        w3aVarArr[0] = gt8Var;
        int[] iArr = new int[2];
        nt1 nt1Var3 = this.f;
        if (nt1Var3 != null) {
            nt1Var3.getLocationOnScreen(iArr);
        }
        w3aVarArr[0].showAsDropDown(this.fragmentView, b, L, 51);
        w3aVarArr[0].a();
    }

    @Override // oka
    public final void I() {
        n3(false);
    }

    public final void I1() {
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.setPagesVisibleOverscanTop((this.c6 || this.b6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final /* synthetic */ void I2() {
        ye7.t1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void I3() {
        int i = 0;
        this.O.L0.setReordering(false);
        vt8 vt8Var = this.O;
        wja wjaVar = vt8Var.L0;
        if (vt8Var.y1 != null && wjaVar != null) {
            boolean m0 = vt8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = wjaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = zla.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.J5.animate().translationY(hm.L(69.0f)).setDuration(180L).setInterpolator(r53.h).withEndAction(new w76(this, (byte) 17)).start();
        d41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    public final void J1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.w5 || this.G1)) {
            this.C6 = 0.0f;
        } else if (b != 2 || (this.w5 && !this.G1)) {
            long j = this.e1;
            long j2 = aec.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.y5;
            if (j == j2) {
                this.C6 = (1.0f - f3) * f2;
            } else {
                this.C6 = f2 * f3;
            }
        } else {
            zs8 zs8Var = this.r;
            this.C6 = zs8Var == null ? 0.0f : zs8Var.getAlpha();
        }
        boolean z = this.e1 == aec.h(this.currentAccount).n;
        if (z && this.A5) {
            this.z5 = hm.L(28.0f) * this.C6;
            zs8 zs8Var2 = this.r;
            if (zs8Var2 != null) {
                zs8Var2.setTranslationX(h2(this.G6, this.I6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.A5) {
                f = this.l2;
            }
        } else if (this.B5) {
            f = this.C6;
        }
        vu8 vu8Var = this.K6;
        if (vu8Var != null) {
            vu8Var.e = 1.0f - f;
            vu8Var.invalidateSelf();
        }
        this.F6 = f > 0.5f;
        g4();
    }

    public final void J2(TLRPC.User user) {
        if (this.a4 >= 0) {
            if (this.S4 == -1) {
                i4();
                this.d.f();
            } else {
                c4(false, false);
            }
        }
        if (this.S4 == -1) {
            if (this.o2 || hm.O1()) {
                this.a.setPadding(0, e2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                r3(1.0f);
                this.Q1 = e2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    lu8 lu8Var = this.d;
                    if (i >= lu8Var.e.O2) {
                        break;
                    }
                    xa9 a = lu8Var.a(null, lu8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((e2() + i2) + currentActionBarHeight));
                os8 os8Var = this.a;
                os8Var.setPadding(0, os8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void J3() {
        if (!this.q2) {
            zs8 zs8Var = this.r;
            if (zs8Var != null) {
                Object tag = zs8Var.getTag();
                boolean z = tag instanceof Integer;
                zs8 zs8Var2 = this.r;
                if (z) {
                    zs8Var2.setTextColor(B1(brb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    zs8Var2.setTextColor(B1(brb.v0(brb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.s6 != null ? -1 : brb.v0(brb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            rw9 rw9Var = this.L;
            if (rw9Var != null) {
                rw9Var.b(brb.v0(brb.h8, this.A0));
            }
            nt1 nt1Var = this.f;
            if (nt1Var != null) {
                nt1Var.setTextColor(brb.v0(brb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.I(this.s6 == null ? brb.v0(brb.v8, this.A0) : -1, false);
                this.actionBar.H(this.s6 != null ? 553648127 : brb.v0(brb.f8, this.A0), false);
            }
        }
        P3();
        p4();
    }

    public final void K1() {
        eya eyaVar = this.T;
        if (eyaVar != null) {
            eyaVar.setVisibility(!this.c6 && this.i6);
        }
    }

    public final void K2(ValueAnimator valueAnimator, float f, boolean z) {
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
        Q2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        at8 at8Var = this.v0;
        if (at8Var != null) {
            at8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.c6 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            moa moaVar = this.U0;
            if (moaVar.G.getWidth() != 0 && !moaVar.e.isFocused()) {
                moaVar.e.requestFocus();
                hm.E3(moaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        moa moaVar2 = this.T0;
        if (moaVar2 != null) {
            moaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.D(this.V1 < 0.5f);
        moa moaVar3 = this.T0;
        if (moaVar3 != null) {
            moaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void K3() {
        a46 a46Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0);
        pr8 pr8Var = this.a0;
        boolean z = this.G1;
        pr8Var.e = z;
        if (z && this.J1 == 2 && (a46Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * a46Var.getHeight());
            this.a0.setAlpha(this.T1);
            pr8 pr8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            pr8Var2.x = hm.L(74.0f);
            pr8Var2.setTranslationY(measuredWidth);
            pr8Var2.invalidate();
        } else {
            pr8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float L = (this.Q1 + f) - hm.L((this.Q4 || this.R4) ? 25.0f : 0.0f);
            float min = Math.min(hm.L(74.0f), L - f);
            pr8 pr8Var3 = this.a0;
            pr8Var3.x = min;
            pr8Var3.setTranslationY(L - min);
            pr8Var3.invalidate();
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

    public final void L1(int i) {
        boolean t0 = zla.t0(this.O.getClosestTab());
        if (i == this.Q6 && t0 == this.R6) {
            return;
        }
        this.Q6 = i;
        this.R6 = t0;
        if (t0) {
            c61[] c61VarArr = this.H5;
            if (i > 0) {
                c61VarArr[0].i(nd6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                c61VarArr[0].i(this.G5, true, true);
                return;
            }
        }
        if (i > 0 || !ye7.t1(this.currentAccount).l5()) {
            this.H5[0].i(nd6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.H5[0].i(this.F5, true, true);
        }
    }

    public final void L2() {
        v77.b(getParentActivity(), this.currentAccount, a(), true, null, new w76(this, (byte) 18), this.A0);
    }

    public final void L3() {
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.w2;
        int i = (userFull == null && this.v2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.v2.ttl_period;
        this.t0.b(i);
        this.a1.u(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (de2.q0(r1, ye7.t1(r1).h4.f(r2.id, r13)) != false) goto L166;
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
    public final void M1(boolean z) {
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
        up5 up5Var;
        pr8 pr8Var;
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
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                this.p1 = false;
                if (this.g1 == 0 && de2.w(1, N0)) {
                    N1(context);
                }
                if (de2.T(N0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!de2.y(15, N0)) {
                            if (N0 != null && N0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (de2.N(N0) || (N0.megagroup && de2.w(1, N0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (de2.w(14, N0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!N0.megagroup || N0.gigagroup) ? nd6.M0(2131744529, null) : nd6.M0(2131744527, null));
                            this.p1 = true;
                            if (!N0.megagroup || N0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().P1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, nd6.M0(2131744517, null));
                                }
                                be2 h1 = getMessagesController().h1(this.f1, false, null);
                                this.M0 = h1 == null;
                                z11 = h1 == null || z15;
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
                        this.T0.e(19, R.drawable.msg_stats, nd6.M0(2131744517, null));
                        be2 h12 = getMessagesController().h1(this.f1, false, null);
                        this.M0 = h12 == null;
                        if (h12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().P1();
                    if (N0 == null || !de2.R(N0) || (!N0.creator && ((tL_chatAdminRights2 = N0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().P1();
                        if (N0 != null && de2.R(N0) && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, nd6.M0(2131747505, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, nd6.M0(2131747505, null));
                        z13 = true;
                    }
                    if (!N0.megagroup) {
                        if (de2.t0(N0)) {
                            this.T0.e(10, R.drawable.msg_share, nd6.M0(2131752931, null));
                            z3 = !N0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = f21.a;
                        if (getMessagesController().O3()) {
                            z14 = false;
                        } else {
                            e0b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, nd6.M0(2131746331, null));
                            moa moaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            moaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, nd6.M0(2131743175, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131748726, null));
                            this.T0.e(45, R.drawable.msg_delete, nd6.M0(2131752364, null)).c(brb.q7, brb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131748726, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        up5Var = this.r0;
                        moa moaVar2 = this.T0;
                        if (up5Var == null) {
                        }
                        if (s2()) {
                        }
                        if (this.e1 != 0) {
                            a8 e = this.T0.e(24, R.drawable.msg_report, nd6.M0(2131745926, null));
                            int i2 = brb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, nd6.M0(2131748465, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        pr8Var = this.a0;
                        if (pr8Var == null) {
                        }
                        a4(z);
                        l4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || de2.N(N0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, nd6.M0(2131745453, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && de2.e(i3, N0, ye7.t1(i3).h4.f(N0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, nd6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                    }
                    if (N0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131748713, null));
                        this.T0.e(45, R.drawable.msg_delete, nd6.M0(2131751463, null)).c(brb.q7, brb.p7);
                    } else if (N0.left || N0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131748713, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    up5Var = this.r0;
                    moa moaVar22 = this.T0;
                    if (up5Var == null) {
                        moaVar22.e(33, R.drawable.msg_openprofile, nd6.M0(2131745238, null));
                        this.T0.e(21, R.drawable.msg_gallery, nd6.M0(2131745625, null));
                        this.T0.e(35, R.drawable.msg_delete, nd6.M0(2131751531, null));
                    } else {
                        moaVar22.e(21, R.drawable.msg_gallery, nd6.M0(2131745625, null));
                    }
                    if (s2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        a8 e2 = this.T0.e(24, R.drawable.msg_report, nd6.M0(2131745926, null));
                        int i22 = brb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, nd6.M0(2131748465, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    pr8Var = this.a0;
                    if (pr8Var == null) {
                        pr8Var.G = true;
                        pr8Var.o(4, z3);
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
                                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.f1));
                                    if (de2.c0(N02) || de2.n0(N02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!de2.T(N02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        pr8 pr8Var2 = this.a0;
                        if (pr8Var2.G) {
                            pr8Var2.G = z16;
                            pr8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    a4(z);
                    l4(z16);
                }
                if (this.v2 != null) {
                    if (de2.w(14, N0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, nd6.M0(2131744527, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    be2 h13 = getMessagesController().h1(this.f1, false, null);
                    this.M0 = h13 != null;
                    if (h13 != null || z10) {
                        z9 = true;
                        if (de2.w(1, N0)) {
                            this.O0 = true;
                        }
                        if (!de2.k0(N0) && !de2.l0(N0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || de2.N(N0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, nd6.M0(2131745453, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131751506, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (de2.w(1, N0)) {
                }
                if (!de2.k0(N0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, nd6.M0(2131745453, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, nd6.M0(2131751506, null));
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
            up5Var = this.r0;
            moa moaVar222 = this.T0;
            if (up5Var == null) {
            }
            if (s2()) {
            }
            if (this.e1 != 0) {
            }
            if (z19) {
            }
            if (!this.q2) {
            }
            this.L0 = this.M0;
            pr8Var = this.a0;
            if (pr8Var == null) {
            }
            a4(z);
            l4(z16);
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
        if (Y1 == null) {
            return;
        }
        if (nec.D(Y1)) {
            if (this.s1) {
                pr8 pr8Var3 = this.a0;
                if (pr8Var3 != null) {
                    this.O0 = !(pr8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, nd6.M0(2131751211, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, nd6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, nd6.M0(2131746375, null));
            O3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, nd6.M0(2131746315, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, nd6.M0(2131746374, null));
                b4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (Y1.bot && Y1.bot_can_edit) {
                this.O0 = true;
            }
            TLRPC.UserFull userFull = this.w2;
            if (userFull != null && userFull.phone_calls_available) {
                this.M0 = true;
                this.N0 = userFull.video_calls_available;
            }
            if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                if (this.E2 == null) {
                    N1(context);
                }
                if (!TextUtils.isEmpty(Y1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, nd6.M0(2131745157, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? nd6.M0(2131753654, null) : nd6.M0(2131743534, null));
                this.T0.e(4, R.drawable.msg_edit, nd6.M0(2131751215, null));
                this.T0.e(5, R.drawable.msg_delete, nd6.M0(2131751485, null));
            } else if (ye7.L2(Y1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, nd6.M0(2131743534, null));
                }
                this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    N1(context);
                }
                this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                boolean z21 = this.s2;
                moa moaVar3 = this.T0;
                if (z21) {
                    moaVar3.e(10, R.drawable.msg_share, nd6.M0(2131752931, null));
                    z17 = true;
                } else {
                    moaVar3.e(1, R.drawable.msg_addcontact, nd6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(Y1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, nd6.M0(2131745157, null));
                }
                boolean z22 = this.s2;
                moa moaVar4 = this.T0;
                if (z22) {
                    moaVar4.e(44, R.drawable.menu_privacy_policy, nd6.M0(2131752962, null));
                    boolean p2 = p2();
                    moa moaVar5 = this.T0;
                    if (p2) {
                        moaVar5.S(44);
                    } else {
                        moaVar5.u(44);
                    }
                    a8 e3 = this.T0.e(24, R.drawable.msg_report, nd6.M0(2131745926, null));
                    int i4 = brb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    moa moaVar6 = this.T0;
                    if (z23) {
                        moaVar6.e(2, R.drawable.msg_retry, nd6.M0(2131752944, null));
                    } else {
                        moaVar6.e(2, R.drawable.msg_block2, nd6.M0(2131751507, null)).c(i4, i4);
                    }
                } else {
                    moaVar4.e(2, R.drawable.msg_block, !this.k1 ? nd6.M0(2131753654, null) : nd6.M0(2131743534, null));
                }
                if (!nec.z(Y1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = f21.a;
                        if (!Y1.self || Y1.bot || ye7.L2(Y1) || getMessagesController().O3()) {
                            z18 = false;
                        } else {
                            e0b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, nd6.M0(2131746332, null));
                            z18 = true;
                        }
                        if (getMessagesController().m4.v0.f && !ye7.L2(Y1) && !nec.C(Y1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, nd6.M0(2131742616, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, nd6.M0(2131744537, null));
                        moa moaVar7 = this.T0;
                        TL_account.RequirementToContact Q2 = getMessagesController().Q2(this.e1);
                        moaVar7.Q(20, Q2 != null || (Q2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, nd6.M0(2131751361, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, nd6.M0(2131751083, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, nd6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!nec.z(Y1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = f21.a;
                    if (Y1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().m4.v0.f) {
                        this.T0.e(48, R.drawable.ic_gram, nd6.M0(2131742616, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, nd6.M0(2131744537, null));
                    moa moaVar72 = this.T0;
                    TL_account.RequirementToContact Q22 = getMessagesController().Q2(this.e1);
                    moaVar72.Q(20, Q22 != null || (Q22 instanceof TL_account.requirementToContactEmpty));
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
        up5Var = this.r0;
        moa moaVar2222 = this.T0;
        if (up5Var == null) {
        }
        if (s2()) {
        }
        if (this.e1 != 0) {
        }
        if (z19) {
        }
        if (!this.q2) {
        }
        this.L0 = this.M0;
        pr8Var = this.a0;
        if (pr8Var == null) {
        }
        a4(z);
        l4(z16);
    }

    public final void M2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, nt1 nt1Var) {
        ep5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            m11.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        wn8 wn8Var = new wn8(this, this.currentAccount, user, null, null, this.A0);
        nt1Var.getLocationOnScreen(new int[2]);
        wn8Var.q2 = nt1Var.i0;
        wn8Var.r2 = nt1Var.j0;
        wn8Var.u2 = nt1Var.getScaleX();
        wn8Var.s2 = nt1Var.getLeft();
        wn8Var.t2 = nt1Var.getTop();
        wn8Var.v2 = nt1Var;
        Drawable rightDrawable = nt1Var.getRightDrawable();
        um umVar = this.G;
        if (rightDrawable == umVar && umVar != null) {
            Drawable drawable = umVar.f[0];
            if (drawable instanceof wm) {
                wn8Var.u2 *= 0.98f;
                TLRPC.Document document = ((wm) drawable).e;
                if (document != null) {
                    df0 df0Var = new df0(getParentActivity());
                    gjb d = sq3.d(document.thumbs, brb.m6, 0.2f, false);
                    TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = ep5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && s67.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = ep5.b(document);
                        str = "160_160";
                    }
                    ep5 ep5Var = b;
                    String str2 = str;
                    df0Var.setLayerNum(7);
                    df0Var.setRoundRadius(hm.L(4.0f));
                    df0Var.k(ep5Var, str2, ep5.c(w, document), "140_140", d, document);
                    if (((wm) this.G.f[0]).c()) {
                        df0Var.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        wn8Var.x2 = s67.i1(document);
                    } else {
                        wn8Var.x2 = s67.i1(document);
                    }
                    wn8Var.w2 = df0Var;
                    wn8Var.z2 = true;
                }
            }
        }
        showDialog(wn8Var);
    }

    public final void M3() {
        if (this.D5 != null) {
            vt8 vt8Var = this.O;
            boolean z = ((vt8Var == null || !vt8Var.isAttachedToWindow()) ? (float) hm.L(72.0f) : ((float) hm.L(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            fn0 fn0Var = this.X5;
            fn0Var.a(z, true);
            float f = fn0Var.e;
            this.D5.setTranslationY(hm.U1(f, hm.L(60.0f), 0));
            this.D5.setAlpha(f);
            this.D5.setVisibility(f <= 0.0f ? 4 : 0);
            v31 v31Var = v31.x;
            if (v31Var != null) {
                v31Var.l();
            }
        }
    }

    public final void N1(Context context) {
        int i;
        this.a1 = new a80(context, this.T0.getPopupLayout().getSwipeBack(), new a54((Object) this, (byte) 26), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = brb.v0(brb.n6, this.A0);
            a80 a80Var = this.a1;
            n86 n86Var = (n86) a80Var.e;
            if (n86Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) nd6.M0(2131753809, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) hm.K2(nd6.M0(2131753808, null), v0, new f00(a80Var, (byte) 6)));
                n86Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        tvb a = tvb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, nd6.M0(2131753807, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        L3();
    }

    public final void N2(boolean z) {
        boolean c0 = de2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        jk.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new qr8(this, (byte) 10));
    }

    public final void N3() {
        ei5 ei5Var = this.M6;
        if (ei5Var != null) {
            ei5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ei5Var.getPaddingLeft()));
            float S1 = hm.S1(this.m2, this.n2);
            this.M6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - hm.L(24.0f)) + hm.U1(S1, hm.L(6.0f), -hm.L(12.0f)));
            this.M6.i(co2.f(S1, this.N6, 1342177280));
            boolean z = this.Q1 >= ((float) hm.L(82.0f));
            Boolean bool = this.O6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.M6.animate();
                this.O6 = Boolean.valueOf(z);
                um8.t(animate.alpha(z ? 1.0f : 0.0f), r53.g, 200L);
            }
        }
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
        pd5 pd5Var = this.h0;
        if (pd5Var == null) {
            return;
        }
        pd5Var.setProgress(0.0f);
    }

    public final void O1() {
        if (this.fragmentView == null || !this.z6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        cv8 cv8Var = this.L6;
        if (cv8Var != null) {
            cv8Var.b(this.z2);
            this.L6.invalidate();
        } else {
            cv8 cv8Var2 = new cv8(this, this.z2);
            this.L6 = cv8Var2;
            ((FrameLayout) this.fragmentView).addView(cv8Var2, dve.e(-1, -1, 55));
        }
    }

    public final void O3() {
        if (getParentActivity() == null || this.V0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.V0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.b7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new l78(drawable, drawable2, hm.L(1.0f), -hm.L(1.0f)));
    }

    public final void P1(Context context) {
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            hm.B2(eoaVar);
        }
        lt8 lt8Var = new lt8(this, context, this.A0);
        this.simpleActionBar = lt8Var;
        lt8Var.setTitlesAlpha(0.0f);
        if (!this.w5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        byte b = 4;
        this.simpleActionBar.setMenuOverlayProvider(new yg0(this, b));
        boolean z = this.J0;
        eoa eoaVar2 = this.simpleActionBar;
        if (z) {
            eoaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(nd6.M0(2131746195, null));
        } else {
            eoaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, b));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 6));
    }

    public final boolean P2() {
        return getMessagesController().P1().J(a()) && !this.q1;
    }

    public final void P3() {
        Q3(this.r6);
    }

    @Override // sla
    public final void Q() {
        rla rlaVar;
        vt8 vt8Var = this.O;
        if (vt8Var != null && (rlaVar = this.R) != null) {
            vt8Var.setNewMediaCounts(rlaVar.c);
        }
        if (this.d != null) {
            c4(false, false);
        }
        V();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void Q2(boolean z) {
        float f;
        float f2;
        df0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0);
        float E1 = E1();
        V3();
        os8 os8Var = this.a;
        if (os8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) os8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        o4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            this.a.setOverScrollMode((this.Q1 <= ((float) e2()) || this.Q1 >= ((float) ((Y1() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.Y != null && !this.n6 && this.G1) {
            D1();
            return;
        }
        int e2 = e2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                this.a0.o(2, (!de2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            o4(z);
            float translationY = this.actionBar.getTranslationY() + (mk9.v(E1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? hm.m : 0) - hm.L(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                ax8 ax8Var = this.u0;
                if (ax8Var != null) {
                    f4 = -hm.L(29.0f);
                    zo7 zo7Var = ax8Var.n;
                    if (zo7Var != null && zo7Var.c) {
                        f4 = zo7Var.e.centerY();
                    }
                } else {
                    f4 = -hm.L(29.0f);
                }
                this.b2 = hm.R1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - hm.L(21.0f)), E1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = e2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float w = ow6.w(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - f2(), 1.0f, 0.0f);
                this.i2 = w;
                f2 = 18.0f;
                this.c2 = (hm.R1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                at8 at8Var = this.v0;
                if (at8Var != null) {
                    at8Var.invalidate();
                }
                ww8 ww8Var = this.w0;
                if (ww8Var != null) {
                    ww8Var.invalidate();
                }
                float min = Math.min(hm.N(2000.0f), Math.max(hm.N(1100.0f), Math.abs(this.j2))) / hm.N(1100.0f);
                Y1();
                boolean z2 = this.p2;
                int i = op7.u4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        op7.e().k(i, Boolean.TRUE);
                        moa moaVar = this.T0;
                        if (moaVar != null) {
                            moaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        moa moaVar2 = this.U0;
                        if (moaVar2 != null) {
                            moaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float S1 = hm.S1(this.m2, fArr);
                        fArr[0] = S1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(r53.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((S1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(brb.v0(brb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof kgc;
                            xs8 xs8Var = this.f0;
                            if (z4) {
                                xs8Var.b0 = false;
                            } else {
                                xs8Var.b0 = true;
                                xs8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new bt8(this, (byte) 5));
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
                    X1();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        k3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(h2(this.g2, this.H6));
                        this.r.setTranslationY(i2(this.h2));
                        N3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean s2 = s2();
                            moa moaVar3 = this.T0;
                            if (s2) {
                                moaVar3.u(21);
                            } else {
                                moaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        moa moaVar4 = this.U0;
                        if (moaVar4 != null) {
                            moaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        op7.e().k(i, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float S12 = hm.S1(this.m2, fArr);
                        fArr[0] = S12;
                        fArr[1] = 1.0f;
                        at8 at8Var2 = this.v0;
                        if (at8Var2 == null || at8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(r53.j);
                            this.k2.setDuration((long) (((1.0f - S12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new aa4());
                            this.k2.setDuration((long) ((((1.0f - S12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new bt8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.z0(((m.getTop() - this.a.getMeasuredWidth()) - Y1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.l6 = this.f.getTranslationY();
                        this.m6 = this.r.getTranslationY();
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
                    float f8 = currentActionBarHeight + f5;
                    int i3 = (int) f8;
                    layoutParams2.height = i3;
                    if (i2 != i3) {
                        this.o0.requestLayout();
                    }
                    if (!this.k2.isRunning()) {
                        float L = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * hm.L(50.0f) : 0.0f;
                        this.f.setTranslationX(hm.N(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f8 - Y1()) - hm.N(30.0f)) - this.f.getBottom()) + L);
                        this.r.setTranslationX(h2(hm.N(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(i2((((f8 - Y1()) - hm.N(10.0f)) - this.r.getBottom()) + L));
                        N3();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.G1;
            if (z5 && this.J1 == 2) {
                float f9 = this.p6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - (hm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = hm.U1(this.T1, 42, op7.T1) / 100.0f;
                this.d2 = 0.0f;
                at8 at8Var3 = this.v0;
                if (at8Var3 != null) {
                    at8Var3.setExpandProgress(1.0f);
                }
                ww8 ww8Var2 = this.w0;
                if (ww8Var2 != null) {
                    ww8Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) hm.R1(n2(), 0.0f, this.T1));
                this.Y.setTranslationX(hm.R1(f9, 0.0f, this.T1));
                this.Y.setTranslationY(hm.R1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - hm.L(42.0f));
                this.i0.setTranslationX(this.Y.getX() + hm.L(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + hm.L(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + hm.L(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + hm.L(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + hm.L(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + hm.L(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + hm.L(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + hm.L(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                xs8 xs8Var2 = this.f0;
                float f10 = this.T1;
                float f11 = this.c2;
                xs8Var2.I = f10;
                xs8Var2.J = f11;
                xs8Var2.H = true;
                this.N.e(false, f10);
                this.actionBar.I(co2.f(this.T1, this.s6 != null ? -1 : brb.v0(brb.v8, this.A0), -1), false);
                rw9 rw9Var = this.L;
                if (rw9Var != null) {
                    rw9Var.b(co2.f(this.T1, brb.v0(brb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.s6 == null ? co2.f(this.T1, brb.v0(brb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                l53 l53Var = this.J;
                if (l53Var != null) {
                    l53Var.a(this.T1);
                    this.f.invalidate();
                }
                l53 l53Var2 = this.K;
                if (l53Var2 != null) {
                    l53Var2.a(this.T1);
                    this.f.invalidate();
                }
                Q3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) hm.R1(hm.N(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) hm.R1(hm.N(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                N3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = hm.U1(E1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    ax8 ax8Var2 = this.u0;
                    this.c2 = hm.R1(ax8Var2 != null ? ax8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, E1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - E1;
                }
                pr8 pr8Var = this.a0;
                if (pr8Var != null) {
                    if (this.G1) {
                        pr8Var.setAlpha(this.T1);
                    } else {
                        pr8Var.setAlpha(f3);
                    }
                }
                at8 at8Var4 = this.v0;
                if (at8Var4 != null) {
                    at8Var4.invalidate();
                }
                ww8 ww8Var3 = this.w0;
                if (ww8Var3 != null) {
                    ww8Var3.h = this.G1;
                    float l = Utilities.l((E1 - 0.3f) / 0.7f);
                    if (ww8Var3.f != l) {
                        ww8Var3.f = l;
                        ww8Var3.invalidate();
                    }
                }
                float R1 = this.G1 ? hm.R1(k2(0), 1.12f, E1) : (0.12f * E1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    X1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float L2 = (((this.c2 * 100.0f) / 42.0f) * hm.L(42.0f)) - hm.L(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + hm.L(16.0f) + L2);
                    this.i0.setTranslationY(this.Y.getY() + hm.L(-10.0f) + L2);
                    this.j0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L2);
                    this.j0.setTranslationY(this.Y.getY() + hm.L(26.5f) + L2);
                    this.k0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L2);
                    this.k0.setTranslationY(this.Y.getY() + hm.L(24.0f) + L2);
                    this.l0.setTranslationX(this.Y.getX() + hm.L(28.0f) + L2);
                    this.l0.setTranslationY(this.Y.getY() + hm.L(24.0f) + L2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    bt8 bt8Var = this.j6;
                    valueAnimator4.removeListener(bt8Var);
                    this.k2.addListener(bt8Var);
                }
                float N = ((hm.N(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : E1)) + ((float) Math.floor(translationY));
                this.f2 = te4.A(1.0f, this.T1, 0.0f, (hm.L(7.0f) * E1) + hm.L(1.3f) + N);
                this.h2 = (((float) Math.floor(hm.p * 11.0f)) * E1) + N + hm.L(24.0f);
                float L3 = this.G1 ? (this.p6 - hm.L(109.0f)) + hm.L(48.0f) : -hm.N(46.0f);
                vu8 vu8Var = this.K6;
                if (vu8Var != null) {
                    vu8Var.setAlpha((int) (255.0f * E1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(R1);
                this.f.setScaleY(R1);
                float R12 = this.G1 ? hm.R1(k2(1), 1.0f, E1) : 1.0f;
                this.r.setScaleX(R12);
                this.r.setScaleY(R12);
                R2(0, E1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f12 = measuredWidth2 / f;
                float min2 = f12 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * R1) * 0.5f) + layoutParams4.leftMargin);
                float f13 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.A5 || this.r.getExactWidth() > (f13 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f12 - ((Math.min(this.r.getExactWidth(), f13) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.e2 = min2;
                this.g2 = min3;
                this.H6 = paddingLeft;
                if (this.G1) {
                    min2 = hm.R1(l2(L3, 0, this.f), min2, E1);
                    min3 = hm.R1(l2(L3, 1, this.r), min3, E1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(h2(min3, this.H6 * E1));
                    this.r.setTranslationY(i2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((hm.O1() ? hm.L(490.0f) : hm.q.x) - hm.L(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                N3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                R2(0, E1, true);
            }
        }
        T3(currentActionBarHeight);
        if (E1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void Q3(float f) {
        int R0;
        oe7 oe7Var = this.s6;
        if (oe7Var != null) {
            R0 = co2.f(0.25f, oe7Var.m(brb.I.o()), -1);
        } else {
            R0 = hm.R0(this.b6, 1.0f, brb.v0(brb.qi, this.A0), brb.v0(brb.Fj, this.A0));
        }
        int f2 = co2.f(f, R0, -1);
        int i = brb.Fj;
        int f3 = co2.f(Math.max(this.b6, this.L5), f2, brb.v0(i, this.A0));
        um umVar = this.G;
        if (umVar != null) {
            umVar.k(Integer.valueOf(f3));
        }
        um umVar2 = this.H;
        if (umVar2 != null) {
            umVar2.k(Integer.valueOf(co2.f(this.b6, co2.f(f, R0, -1711276033), brb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.r6 = f;
    }

    public final void R1(float f) {
        ValueAnimator ofFloat;
        boolean z = f > 0.0f;
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.v6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.v6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        byte b = 2;
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new ds8(this, b));
        this.v6.playTogether(arrayList);
        this.v6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.v6.addListener(new bt8(this, (byte) 6));
        }
        this.v6.start();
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
    public final void R2(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.Q1 > e2() || ((valueAnimator = this.k2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int L = !hm.O1() ? hm.L(490.0f) : hm.q.x;
                eoa eoaVar = this.simpleActionBar;
                int max = L - (((int) Math.max(hm.L(64.0f), (eoaVar == null ? eoaVar.v().getTargetPillWidth() : hm.L(46.0f)) + hm.L(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int L2 = L - (hm.L(18.0f) << 1);
                    int i5 = (int) (L2 / f2);
                    i2 = L2;
                    i = i5;
                }
                r53 r53Var = r53.i;
                int U1 = hm.U1(r53Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(U1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((L - hm.L(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int U12 = hm.U1(r53Var.getInterpolation(f), max, i2);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                i3 = layoutParams2.width;
                ceil = (int) Math.ceil(U12);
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
        if (!hm.O1()) {
        }
        eoa eoaVar2 = this.simpleActionBar;
        int max2 = L - (((int) Math.max(hm.L(64.0f), (eoaVar2 == null ? eoaVar2.v().getTargetPillWidth() : hm.L(46.0f)) + hm.L(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        r53 r53Var2 = r53.i;
        int U13 = hm.U1(r53Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(U13);
        if (z) {
        }
        int U122 = hm.U1(r53Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(U122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void R3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final void S1(int i, View view) {
        bw5 I = bw5.I(this, view);
        I.X(this.a.X0(view, false));
        I.w = false;
        I.k(R.drawable.msg_copy, nd6.M0(2131751700, null), new w76(this, (byte) 4), this.w2 != null);
        I.b(R.drawable.msg_edit, nd6.M0(2131751268, null), new w76(this, (byte) 5), false);
        I.b(R.drawable.msg_delete, nd6.M0(2131746016, null), new rg7((Object) this, i, (byte) 8), true);
        I.a0();
    }

    public final void S3() {
        if (this.q1 || !de2.c0(this.F2)) {
            return;
        }
        nr7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.c(new ag2((Object) notificationsController, -this.f1, (Object) new is8(this, (byte) 0), (byte) 6));
    }

    public final boolean T1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        final byte b = 0;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Z1(f.id);
            }
            if (userFull != null) {
                String M0 = nd6.M0(2131751700, null);
                String M02 = nd6.M0(2131743815, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = nd6.M0(2131753682, null);
                    }
                } else if (i == this.P3) {
                    str = aw7.k0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = nd6.M0(2131746360, null);
                    M02 = nd6.M0(2131752710, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = nd6.M0(2131746355, null);
                    M02 = nd6.M0(2131752642, null);
                } else if (i == this.M3) {
                    str = nec.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = nd6.M0(2131746373, null);
                    M02 = nd6.M0(2131743288, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = nd6.M0(2131746990, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.d0(this.w2.birthday);
                    M02 = nd6.M0(2131753677, null);
                } else {
                    str = null;
                }
                bw5 I = bw5.I(this, view);
                I.X(this.a.X0(view, false));
                I.w = false;
                I.i = (byte) 3;
                byte b2 = 6;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        I.b(R.drawable.msg_view_file, nd6.M0(2131746351, null), new w76(this, b2), false);
                    }
                    I.b(R.drawable.msg_map, nd6.M0(2131746353, null), new w76(this, (byte) 8), false);
                }
                if (str != null) {
                    I.b(R.drawable.msg_copy, M0, new bd8(this, str, M02, b2), false);
                }
                final byte b3 = 1;
                if (i == this.P3) {
                    I.b(R.drawable.msg_edit, nd6.M0(2131746359, null), new w76(this, (byte) 9), false);
                    I.b(R.drawable.msg_delete, nd6.M0(2131746358, null), new Runnable(this) { // from class: xr8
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
                                    RectF rectF = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = nd6.M0(2131752711, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M03;
                                    ieVar.U = nd6.M0(2131752712, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() { // from class: yr8
                                        @Override // fe
                                        public final void v(ie ieVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.e7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bs8(profileActivity2, (byte) 3));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.e7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bs8(profileActivity2, (byte) 2));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = nd6.M0(2131752643, null);
                                    ie ieVar2 = alertDialog$Builder2.a;
                                    ieVar2.S = M04;
                                    ieVar2.U = nd6.M0(2131752644, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(nd6.M0(2131746016, null), new fe() { // from class: yr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.e7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bs8(profileActivity2, (byte) 3));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.e7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bs8(profileActivity2, (byte) 2));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    I.b(R.drawable.msg_edit, nd6.M0(2131746354, null), new w76(this, (byte) 10), false);
                    I.b(R.drawable.msg_delete, nd6.M0(2131746352, null), new Runnable(this) { // from class: xr8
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
                                    RectF rectF = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = nd6.M0(2131752711, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M03;
                                    ieVar.U = nd6.M0(2131752712, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() { // from class: yr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.e7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bs8(profileActivity2, (byte) 3));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.e7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bs8(profileActivity2, (byte) 2));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = nd6.M0(2131752643, null);
                                    ie ieVar2 = alertDialog$Builder2.a;
                                    ieVar2.S = M04;
                                    ieVar2.U = nd6.M0(2131752644, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(nd6.M0(2131746016, null), new fe() { // from class: yr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.e7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new bs8(profileActivity2, (byte) 3));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.e7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new bs8(profileActivity2, (byte) 2));
                                                    profileActivity2.i4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    I.b(R.drawable.msg_edit, nd6.M0(2131746315, null), new w76(this, (byte) 11), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    I.b(R.drawable.msg_edit, nd6.M0(2131746372, null), new w76(this, (byte) 12), false);
                } else if (i == this.H3) {
                    I.b(R.drawable.menu_storage_path, nd6.M0(2131746341, null), new w76(this, (byte) 13), false);
                } else if (i == this.V2) {
                    I.b(R.drawable.msg_edit, nd6.M0(2131746420, null), new Runnable(this) { // from class: wr8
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
                                    RectF rectF = ProfileActivity.e7;
                                    profileActivity.showDialog((my0) jk.l(profileActivity.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), userFull2.birthday, new i45(profileActivity, userFull2, (byte) 21), new w76(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = nd6.M0(2131753678, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M03;
                                    ieVar.U = nd6.M0(2131753679, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar2, int i2) {
                                            byte b6 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = nd6.M0(2131746377, null);
                                    ie ieVar2 = alertDialog$Builder2.a;
                                    ieVar2.S = M04;
                                    ieVar2.U = nd6.M0(2131746378, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar2);
                                    break;
                            }
                        }
                    }, false);
                    I.b(R.drawable.msg_delete, nd6.M0(2131746016, null), new Runnable(this) { // from class: wr8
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
                                    RectF rectF = ProfileActivity.e7;
                                    profileActivity.showDialog((my0) jk.l(profileActivity.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), userFull2.birthday, new i45(profileActivity, userFull2, (byte) 21), new w76(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = nd6.M0(2131753678, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M03;
                                    ieVar.U = nd6.M0(2131753679, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = nd6.M0(2131746377, null);
                                    ie ieVar2 = alertDialog$Builder2.a;
                                    ieVar2.S = M04;
                                    ieVar2.U = nd6.M0(2131746378, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(userFull.personal_channel_id));
                    if (N0 != null && de2.K(N0, false) != null) {
                        I.b(R.drawable.msg_copy, nd6.M0(2131746376, null), new lr8(this, N0, (byte) 4), false);
                    }
                    I.b(R.drawable.msg_edit, nd6.M0(2131746379, null), new w76(this, (byte) 7), false);
                    final byte b4 = 2;
                    I.b(R.drawable.msg_delete, nd6.M0(2131746016, null), new Runnable(this) { // from class: wr8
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
                                    RectF rectF = ProfileActivity.e7;
                                    profileActivity.showDialog((my0) jk.l(profileActivity.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), userFull2.birthday, new i45(profileActivity, userFull2, (byte) 21), new w76(profileActivity, (byte) 15), false, false, profileActivity.A0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = nd6.M0(2131753678, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M03;
                                    ieVar.U = nd6.M0(2131753679, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.e7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = nd6.M0(2131746377, null);
                                    ie ieVar2 = alertDialog$Builder2.a;
                                    ieVar2.S = M04;
                                    ieVar2.U = nd6.M0(2131746378, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(nd6.M0(2131746016, null), new fe() { // from class: zr8
                                        @Override // fe
                                        public final void v(ie ieVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.e7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new bs8(profileActivity2, (byte) 0));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.e7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().k2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new bs8(profileActivity2, (byte) 1));
                                                    profileActivity2.c4(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    profileActivity.showDialog(ieVar2);
                                    break;
                            }
                        }
                    }, true);
                }
                if (I.y() > 0) {
                    I.a0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void T2(boolean z) {
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
        if (Y1 != null) {
            if (this.s2 && !ye7.L2(Y1)) {
                if (!this.k1 || z) {
                    jk.r(this, false, this.F2, Y1, this.E2 != null, true, false, true, new ls8(this, Y1));
                    return;
                } else {
                    getMessagesController().u5(new w76(this, (byte) 26), this.e1);
                    finishFragment();
                    return;
                }
            }
            if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (d41.a(this)) {
                    d41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.l1) {
                jk.g0(this, this.e1, Y1, null, this.E2, false, null, new zf1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = nd6.M0(2131753653, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = hm.S2(nd6.a0("AreYouSureBlockContact2", null, 2131754080, rw2.m(0, Y1.first_name, Y1.last_name)));
            alertDialog$Builder.j(nd6.M0(2131753654, null), new qr8(this, (byte) 9));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, this.A0);
            }
        }
    }

    public final void T3(float f) {
        mu8 mu8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((mu8Var = this.N) != null && (valueAnimator = mu8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        xu8 xu8Var = this.d1;
        if (xu8Var != null) {
            xu8Var.F.setTranslate(0.0f, this.b2 - xu8Var.y);
            xu8 xu8Var2 = this.d1;
            RadialGradient radialGradient = xu8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(xu8Var2.F);
            }
            this.d1.invalidate();
        }
        R3();
        K3();
        d4();
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1((tp5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean U1() {
        View view;
        if ((this.J0 || (!hm.O1() && !this.o2)) && this.f0.getImageReceiver().E() && !hm.A1()) {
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
                os8 os8Var = this.a;
                View G = os8Var.G(view);
                xa9 U = G != null ? os8Var.U(G) : null;
                if (U != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(U.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.y0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), r53.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void U2(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
            if (Y1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                aoc.m(Y1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            be2 h1 = getMessagesController().h1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (h1 != null) {
                aoc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                xx5.E0(getParentActivity(), -chat.id, accountInstance, new w68((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void U3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        ax8 ax8Var = this.u0;
        if (z) {
            ax8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            ax8Var.setHideProgress(this.d2);
        }
        at8 at8Var = this.v0;
        if (at8Var != null && this.J1 != 2) {
            float f = this.d2;
            at8Var.setAlpha(f > 0.0f ? hm.R1(1.0f, 0.0f, hm.x1(f, 0.0f, 0.5f)) : 1.0f);
        }
        W3();
    }

    @Override // oka
    public final void V() {
        int i;
        int i2;
        vt8 vt8Var = this.O;
        if (vt8Var == null || this.r == null) {
            return;
        }
        int closestTab = vt8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    A3(nd6.M0(2131745105, null));
                    return;
                } else {
                    A3(nd6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                A3(nd6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                A3(nd6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            A3(nd6.G(i2, "Photos", new Object[0]) + ", " + nd6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                A3(nd6.M0(2131750759, null));
                return;
            } else {
                A3(nd6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                A3(nd6.M0(2131743143, null));
                return;
            } else {
                A3(nd6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                A3(nd6.M0(2131745107, null));
                return;
            } else {
                A3(nd6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                A3(nd6.M0(2131748041, null));
                return;
            } else {
                A3(nd6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                A3(nd6.M0(2131754875, null));
                return;
            } else {
                A3(nd6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            A3(nd6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            A3(this.r.getText());
            return;
        }
        if (closestTab == 8 || zla.t0(closestTab)) {
            boolean z = this.s2;
            vt8 vt8Var2 = this.O;
            if (z) {
                A3(vt8Var2.O(false));
                return;
            } else if (vt8Var2.W(closestTab) > 0) {
                A3(nd6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                A3(nd6.M0(2131746320, null));
                return;
            }
        }
        if (closestTab == 13) {
            A3(this.O.O(true));
            return;
        }
        if (closestTab == 9) {
            A3(nd6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            ae7 M0 = ye7.t1(this.currentAccount).M0(a());
            A3(nd6.G(M0 == null ? 0 : M0.b.size() + M0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                xia xiaVar = this.O.b0;
                A3(nd6.H(',', "ProfileGiftsCount", xiaVar != null ? xiaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        A3(nd6.M0(2131745099, null));
                        return;
                    } else {
                        A3(nd6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        gw9 G1 = getMessagesController().G1();
        long a = a();
        ArrayList arrayList = G1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            fw9 fw9Var = (fw9) arrayList.get(i10);
            if (fw9Var.a == a) {
                i = fw9Var.e;
                break;
            }
            i10++;
        }
        A3(nd6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void V1() {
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

    public final void V2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !nec.c(userFull)) {
            if (this.F2 != null) {
                gi5.h.a();
            }
            showDialog(new rz4(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                b10.v(nd6.a0(null, null, 2131743365, fh3.s(a())), d41.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void V3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float E1 = 1.0f - ((1.0f - E1()) * this.simpleActionBar.getActionModeFactor());
            su suVar = this.Z;
            if (suVar == null || this.R1 == E1) {
                return;
            }
            this.R1 = E1;
            suVar.invalidate();
        }
    }

    public final boolean W1() {
        qm5 qm5Var;
        if (this.J1 == 0 || (qm5Var = this.parentLayout) == null || qm5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof zv1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    public final void W2(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new tt6((Object) this, z, (Object) zArr, (byte) 15), new ah((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        op7.e().k(op7.L4, new Object[0]);
    }

    public final void W3() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int Y1 = Y1();
            f = Y1 > 0 ? owe.a(1.0f - (this.Q1 / Y1), 0.0f, 1.0f) : owe.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.L5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.L5 = f;
            nt1 nt1Var = this.f;
            if (nt1Var != null) {
                nt1Var.setTextColor(this.O5);
            }
            zs8 zs8Var = this.r;
            if (zs8Var != null) {
                zs8Var.setTextColor(this.P5);
            }
            P3();
            if (z) {
                op7.e().k(op7.u4, Boolean.TRUE);
            }
            xu8 xu8Var = this.d1;
            if (xu8Var != null) {
                xu8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        Z3();
        Y3();
    }

    public final void X1() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float v = bq1.v(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = v;
        if (this.G1) {
            v = hm.R1(this.p6, v, this.T1);
            this.a2 = v;
        }
        this.Y.setTranslationX(v);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= hm.L(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X2(View view, float f, float f2, boolean z) {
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
        boolean q2 = getMessagesController().q2(j3, this.g1, null);
        if (z) {
            if (this.q1 || q2) {
                boolean z2 = !q2;
                getNotificationsController().G(j3, this.g1, z2);
                d41.A(this, z2, null).j();
                S3();
                this.a0.setNotifications(q2);
                return;
            }
        } else if (nd6.a0) {
        }
        if (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f)) {
            ud2 ud2Var = new ud2(getParentActivity(), this.currentAccount, null, true, new gi2((Object) this, j3, (byte) 4), this.A0);
            ud2Var.e(j3, this.g1, this.s5);
            if (hm.O1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - hm.L(12.0f);
            }
            ud2Var.d(this, view, f3, f4, z);
            return;
        }
        zq7 zq7Var = (zq7) view;
        boolean z3 = zq7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = nr7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = ye7.t1(i).X3.edit();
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
            SharedPreferences.Editor edit2 = ye7.t1(i).X3.edit();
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
        S3();
        getNotificationsController().c0(j3, this.g1, true);
        zq7Var.setChecked(z4);
        e4(true);
    }

    public final void X3() {
        vt8 vt8Var = this.O;
        if (vt8Var == null || this.g6 == 0) {
            return;
        }
        int topPanelShift = vt8Var.getTopPanelShift();
        int i = 0;
        if (topPanelShift > 0 && this.O.isAttachedToWindow()) {
            if (this.O.getParent() == this.a) {
                topPanelShift = Math.max(0, topPanelShift - Math.max(0, (int) this.O.getY()));
            }
            i = topPanelShift;
        }
        int i2 = this.g6 + i;
        x3(i2, this.M5);
        x3(i2, this.e6);
    }

    @Override // oka
    public final boolean Y() {
        return this.A1;
    }

    public final int Y1() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return hm.L(74 + ((this.Q4 || this.R4) ? 25 : 0));
        }
        return 0;
    }

    public final void Y2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
                if (Y1 == null) {
                    return;
                }
                if (this.G2 == null || (userFull = this.w2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", nec.p(Y1));
                } else {
                    str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, nec.p(Y1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                if (N0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", de2.K(N0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, de2.K(N0, false));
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
            startActivityForResult(Intent.createChooser(intent, nd6.M0(2131752931, null)), 500);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void Y3() {
        if (this.M5 == null || this.e6 == null) {
            return;
        }
        vt8 vt8Var = this.O;
        boolean z = vt8Var != null && vt8Var.getParent() == this.a && this.O.isAttachedToWindow();
        float max = Math.max(Math.min(this.L5, this.W5), this.b6);
        this.M5.setAlpha(z ? 0.0f : max);
        this.M5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        View view = this.e6;
        if (!z) {
            max = 0.0f;
        }
        view.setAlpha(max);
        if (z) {
            this.e6.setTranslationY(-(this.O.getY() + this.a.getY()));
        }
    }

    public final int Z1(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof kgc ? ((kgc) imageReceiver.t()).a.a() : hm.p(this.f0.getImageReceiver().n());
    }

    public final void Z2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new i29(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (nec.c(this.w2)) {
            b10.v(nd6.a0(null, null, 2131743365, fh3.s(this.e1)), d41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new rz4(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void Z3() {
        if (this.simpleActionBar == null || this.R5 == null) {
            return;
        }
        fv8 fv8Var = this.T5;
        if (fv8Var != null) {
            float g2 = g2();
            if (fv8Var.l != g2) {
                fv8Var.l = g2;
                fv8Var.a();
            }
        }
        int f = co2.f(g2(), this.N5, brb.v0(brb.G6, this.A0));
        if (this.Q5 != f) {
            this.Q5 = f;
            eoa eoaVar = this.simpleActionBar;
            eoaVar.s0 = true;
            eoaVar.m0 = f;
            eoaVar.updateColors();
        }
        int Q1 = this.S5.Q1();
        if (this.V5 != Q1) {
            this.V5 = Q1;
            this.simpleActionBar.N();
        }
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final um a2(long j) {
        if (this.H == null) {
            um umVar = new um(hm.L(17.0f), 2, this.f, false);
            this.H = umVar;
            int L = hm.L(1.0f);
            umVar.J = 0;
            umVar.K = L;
            if (this.H0) {
                this.H.a();
            }
        }
        um umVar2 = this.H;
        if (j != 0) {
            umVar2.j(j, false);
        } else {
            umVar2.g(null, false);
        }
        P3();
        return this.H;
    }

    public final void a3() {
        q49 q49Var;
        if (this.e1 == 0) {
            f3();
            return;
        }
        if (this.r0 == null) {
            e3();
            return;
        }
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
        if (Y1 == null) {
            Y1 = aec.h(this.currentAccount).f();
        }
        if (Y1 != null) {
            up5 up5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
            up5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new w76(this, (byte) 25), new pn8(this, (byte) 2), 0);
            this.V.H(0);
            this.V.K(43);
            this.W.H(0);
            this.W.K(43);
            pr8 pr8Var = this.a0;
            if (pr8Var != null) {
                mr8 i = pr8.i(14, pr8Var.a);
                if (i != null && (q49Var = i.k) != null) {
                    q49Var.start();
                }
            } else {
                this.s.d();
            }
            tnb tnbVar = this.N2;
            if (tnbVar != null) {
                tnbVar.getImageView().d();
            }
        }
    }

    public final void a4(boolean z) {
        vt8 vt8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.c6 && ((vt8Var = this.O) == null || !vt8Var.o0());
            boolean z4 = this.q2;
            y3(this.Q0, z3 && !z4 && this.M0, z);
            y3(this.R0, z3 && !z4 && this.N0, z);
            y3(this.S0, z3 && this.O0, z);
            vt8 vt8Var2 = this.O;
            boolean z5 = (vt8Var2 == null || vt8Var2.J == null || !vt8Var2.f0(vt8Var2.getClosestTab()) || this.O.o0()) ? false : true;
            y3(this.T0, z3, z && !z5);
            vt8 vt8Var3 = this.O;
            if (vt8Var3 != null) {
                boolean z6 = this.c6;
                if (z && !z5) {
                    z2 = true;
                }
                if (vt8Var3.q2 != z6) {
                    vt8Var3.q2 = z6;
                    vt8Var3.B(z, z2);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.K6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.li));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.h8));
        hashSet.add(Integer.valueOf(brb.si));
        hashSet.add(Integer.valueOf(brb.mi));
        hashSet.add(Integer.valueOf(brb.gd));
        hashSet.add(Integer.valueOf(brb.f8));
    }

    public final void b2(boolean z) {
        zj6 zj6Var;
        if (this.B1 || (zj6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (zj6Var.m() == 0 || !z) ? 0 : op7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().i1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = op7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: js8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.e7;
                hm.d3(new ks8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 0), i);
            }
        }), this.classGuid);
    }

    public final void b3() {
        Bundle l = ht2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        le5 le5Var = new le5(l);
        TLRPC.ChatFull chatFull = this.v2;
        le5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            zj6 zj6Var = new zj6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                zj6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            le5Var.K = zj6Var;
        }
        le5Var.y = new qr8(this, (byte) 8);
        presentFragment(le5Var);
    }

    public final void b4() {
        TLRPC.User Y1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (Y1 = getMessagesController().Y1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = nec.p(Y1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(nd6.M0(z ? 2131746315 : 2131746314, null));
        this.W0.setVisibility(nec.p(Y1) == null ? 8 : 0);
    }

    public final um c2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            um umVar = new um(hm.L(24.0f), 2, this.f, false);
            this.G = umVar;
            if (this.H0) {
                umVar.a();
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
                this.G.g(j2(), z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            } else {
                this.G.g(j2(), z);
                this.G.m(false, z);
            }
        } else {
            this.G.g(j2(), z);
            this.G.m(false, z);
        }
        P3();
        return this.G;
    }

    public final void c3() {
        if (getParentActivity() == null) {
            return;
        }
        new kc(getParentActivity(), this.currentAccount, new tr8(this, (byte) 0), this.A0).show();
    }

    public final void c4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                f4(false);
            }
            i4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            os8 os8Var = this.a;
            if (os8Var.H) {
                os8Var.post(new z58((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        yt8 yt8Var = new yt8(this);
        yt8Var.a = this.O2;
        yt8Var.e(yt8Var.b);
        ArrayList arrayList = yt8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = yt8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.Z4);
        arrayList2.addAll(this.a5);
        yt8Var.f = this.C4;
        yt8Var.g = this.D4;
        if (z) {
            f4(false);
        }
        m3();
        i4();
        yt8Var.e(yt8Var.c);
        try {
            l08.a(yt8Var, true).c(this.d);
        } catch (Exception e) {
            fd4.g(e, true);
            this.d.f();
        }
        int i = this.w6;
        if (i >= 0) {
            this.c.g1(i, this.x6 - this.a.getPaddingTop());
        }
        hm.V3(this.a);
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
        this.s6 = null;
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
        qm5 qm5Var;
        qm5 qm5Var2;
        LaunchActivity launchActivity;
        xv1 xv1Var;
        j04 j04Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof zv1) && (xv1Var = ((zv1) lastFragment).Ca) != null && (j04Var = xv1Var.f) != null) {
            if (j04Var != null) {
                TLRPC.ChatTheme chatTheme = j04Var.d;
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
        x20 x20Var = new x20(this, context, this.A0, (byte) 6);
        boolean z = true;
        x20Var.setForceSkipTouches(true);
        x20Var.setBackgroundColor(0);
        x20Var.H(this.s6 != null ? 553648127 : brb.v0(brb.f8, this.A0), false);
        int i = brb.v8;
        x20Var.I(brb.v0(i, this.A0), false);
        x20Var.I(brb.v0(i, this.A0), true);
        x20Var.setCastShadows(false);
        x20Var.setAddToContainer(false);
        x20Var.setClipContent(true);
        if (!this.J0 && (((qm5Var = this.parentLayout) == null || !((ActionBarLayout) qm5Var).b) && ((hm.O1() || this.inBubbleMode) && (!hm.O1() || this.inBubbleMode || (qm5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || qm5Var2 != launchActivity.r0)))) {
            z = false;
        }
        x20Var.setOccupyStatusBar(z);
        if (!this.J0) {
            x20Var.setBackButtonDrawable(new ge0(false));
            x20Var.getBackButton().setTranslationX(hm.L(2.0f));
            ImageView backButton = x20Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 5));
            return x20Var;
        }
        x20Var.setBackButtonDrawable(new ge0(false));
        x20Var.getBackButton().setTranslationX(hm.L(2.0f));
        x20Var.e.setContentDescription(nd6.M0(2131746195, null));
        x20Var.e.setImageResource(R.drawable.outline_header_qr_24);
        x20Var.e.setColorFilter(brb.v0(i, this.A0), PorterDuff.Mode.SRC_IN);
        x20Var.e.setOnClickListener(new ur8(this, (byte) 4));
        return x20Var;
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
        lm0 lm0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        r53 r53Var;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        xv1 xv1Var;
        j04 j04Var;
        brb.X(context);
        ?? r0 = 0;
        brb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof zv1) && (xv1Var = ((zv1) lastFragment).Ca) != null && (j04Var = xv1Var.f) != null) {
            if (j04Var != null) {
                TLRPC.ChatTheme chatTheme = j04Var.d;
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
        this.Q1 = e2();
        this.actionBar.setActionBarMenuOnItemClick(new rt8(this, context));
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.L0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new tt8(this, context);
        amc amcVar = new amc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        lm0 lm0Var2 = this.W6;
        lm0Var2.e(amcVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        byte b = 19;
        int i4 = 2;
        if (this.s1) {
            this.D5 = new FrameLayout(context);
            this.E5 = new FrameLayout[2];
            this.H5 = new c61[2];
            int i5 = 0;
            while (i5 < i4) {
                xt8 xt8Var = new xt8(context);
                jm0 b2 = getBaseSimpleGlass().c.b(xt8Var, new cm0(brb.d6, this.A0));
                b2.r(hm.L(8.0f));
                b2.s(hm.L(22.0f));
                xt8Var.setBackground(b2);
                this.E5[i5] = new FrameLayout(context);
                this.H5[i5] = new c61(context, this.A0);
                this.H5[i5].setRoundRadius(hm.L(19.0f));
                this.H5[i5].setUseWrapContent(true);
                this.H5[i5].setPadding(hm.L(16.0f), r0, hm.L(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.F5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new do2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.F5.append((CharSequence) "  ").append((CharSequence) nd6.L0(2131744434));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.G5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new do2(R.drawable.filled_add_album), r0, 1, 33);
                    this.G5.append((CharSequence) "  ").append((CharSequence) nd6.L0(2131744429));
                    this.H5[i5].h(this.F5, r0);
                } else {
                    this.H5[i5].h(nd6.L0(2131744108), r0);
                }
                xt8Var.setOnClickListener(new w0(this, i5, b));
                s1f.b(xt8Var, 0.02f, 1.2f);
                this.H5[i5].setStateListAnimator(null);
                xt8Var.addView(this.H5[i5], dve.e(-2, -1, 17));
                this.E5[i5].addView(xt8Var, dve.e(-2, 60, 1));
                this.D5.addView(this.E5[i5], dve.e(-1, -1, 87));
                if (i5 == 1 || !getMessagesController().l5()) {
                    s3(this.E5[i5], 1.0f);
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
            lm0Var = lm0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            lm0Var = lm0Var2;
            i = 14;
        } else if (this.r1) {
            lm0Var = lm0Var2;
            i = 10;
        } else {
            lm0Var = lm0Var2;
            i = arrayList != null ? 7 : -1;
        }
        P1(context);
        lm0 lm0Var3 = lm0Var;
        rla rlaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        vt8 vt8Var2 = new vt8(this, context, j2, rlaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.A0, getBaseSimpleGlass().c);
        this.O = vt8Var2;
        vt8Var2.setLayoutParams(new ja9(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new jx8(context);
            yu8 yu8Var = new yu8(context);
            this.d0 = yu8Var;
            this.c0.setTrailingView(yu8Var);
            fv8 fv8Var = this.T5;
            if (fv8Var != null) {
                this.c0.setGlassFactory(fv8Var.c);
            }
            this.d0.setOnClickListener(new ur8(this, (byte) 2));
            this.c0.setColor(this.s6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new ur8(this, b4));
            this.a0 = new pr8(context, hm.L(74.0f));
            q3();
            r13 = 0;
            e4(false);
            this.a0.setOnActionClickListener(new qr8(this, b3));
        } else {
            r13 = 0;
        }
        loa v = this.simpleActionBar.v();
        if (this.e1 == getUserConfig().n && !this.s1 && rw2.r(this.currentAccount).v(7) == null) {
            rw2.r(this.currentAccount).C();
        }
        if (this.r0 != null && !this.s1) {
            moa a = v.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new q20(this, (byte) 19));
            this.U0 = a;
            a.setContentDescription(nd6.L0(2131745455));
            this.U0.setSearchFieldHint(nd6.L0(2131745455));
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
        moa a2 = v.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(nd6.L0(2131743234));
        if (this.f1 != 0) {
            this.Q0 = v.a(15, R.drawable.msg_voicechat2);
            boolean W = de2.W(this.F2);
            moa moaVar = this.Q0;
            if (W) {
                moaVar.setContentDescription(nd6.L0(2131743067));
            } else {
                moaVar.setContentDescription(nd6.L0(2131742926));
            }
        } else {
            moa a3 = v.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(nd6.L0(2131752583));
        }
        if (this.s1) {
            moa a4 = v.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(nd6.L0(2131751268));
        } else {
            moa a5 = v.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(nd6.L0(2131751268));
        }
        moa a6 = v.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new ci4((Object) this, (byte) 28));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        asb.s(imageView, brb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        hm.Q3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, dve.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(nd6.L0(2131754834));
        this.T0.L(lm0Var3, swd.h(this.resourceProvider));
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
        M1(r13);
        this.d = new lu8(this, context);
        this.e = new uu8(this, context);
        rc0 rc0Var = new rc0();
        this.q0 = rc0Var;
        rc0Var.p = 2.3809524f;
        rc0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        tt8 tt8Var = (tt8) this.fragmentView;
        this.x5 = tt8Var;
        tt8Var.setClipChildren(r13);
        os8 os8Var = new os8(this, context, this.A0);
        this.a = os8Var;
        os8Var.setLegacySections(r13);
        this.a.t1();
        os8 os8Var2 = this.a;
        os8Var2.getClass();
        os8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.m);
        os8 os8Var3 = this.a;
        int i6 = brb.a7;
        asb.h(i6, this.A0, os8Var3);
        this.a.setVerticalScrollBarEnabled(r13);
        okc okcVar = new okc(this.a, (ViewGroup) this.fragmentView, new be5(this, (byte) 1));
        okcVar.h = true;
        ps8 ps8Var = new ps8(this);
        this.a.setItemAnimator(ps8Var);
        ps8Var.e = (short) 320;
        ps8Var.d = (short) 320;
        ps8Var.c = (short) 320;
        ps8Var.m = r13;
        ps8Var.C = r13;
        r53 r53Var2 = r53.h;
        ps8Var.o(r53Var2);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        qs8 qs8Var = new qs8(this);
        this.c = qs8Var;
        qs8Var.i1(1);
        qs8 qs8Var2 = this.c;
        qs8Var2.r = r13;
        this.a.setLayoutManager(qs8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, dve.e(-1, -1, 51));
        this.a.setOnItemClickListener(new qt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new ts8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            i4();
            I();
            this.y6 = true;
            this.w6 = this.S4;
            this.x6 = r13;
        }
        byte b5 = 27;
        if (this.U0 != null) {
            u99 u99Var = new u99(context);
            this.b = u99Var;
            u99Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new v66(1, r13));
            asb.H(this.b, brb.e8, this.A0);
            this.b.setAdapter(this.e);
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            asb.h(brb.d6, this.A0, this.b);
            frameLayout.addView(this.b, dve.e(-1, -1, 51));
            this.b.setOnItemClickListener(new mh4(this, b5));
            this.b.setOnItemLongClickListener(new qr8(this, (byte) 5));
            this.b.setOnScrollListener(new us8(this, r13));
            this.b.r1(1, true);
            v5b v5bVar = new v5b(context);
            this.P = v5bVar;
            v5bVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.G();
        }
        byte b6 = 29;
        if (this.E1 != 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ye7.j1(N0);
                r53Var = r53Var2;
                tL_channels_getParticipant.participant = getMessagesController().k1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new bs8(this, (byte) 4));
            } else {
                r53Var = r53Var2;
            }
            b6 b6Var = new b6(context, b6);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, hm.n);
            frameLayout.addView(b6Var, dve.a(-1.0f, (hm.n / hm.p) + 51.0f, 83));
            b6Var.setOnClickListener(new qx5(this, N0, b5));
            TextView textView = new TextView(context);
            asb.X(textView, brb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(hm.o());
            textView.setText(nd6.L0(2131753689));
            b6Var.addView(textView, dve.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, e2(), r13, hm.L(48.0f));
            this.a.setBottomGlowOffset(hm.L(48.0f));
        } else {
            r53Var = r53Var2;
            this.a.setPadding(r13, e2(), r13, r13);
        }
        xu8 xu8Var = new xu8(this, context);
        this.d1 = xu8Var;
        xu8Var.a(this.s6, r13);
        this.d1.setBackgroundColor(getThemedColor(i6));
        frameLayout.addView(this.d1);
        zn znVar = new zn(context);
        this.e0 = znVar;
        znVar.setPivotX(hm.L(30.0f));
        this.e0.setPivotY(hm.L(30.0f));
        this.Y = new a46((byte) 16, context, this);
        this.Z = new su((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.C5 = imageReceiver;
        imageReceiver.q0(hm.L(11.0f));
        hm.Q3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, dve.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        ax8 ax8Var = new ax8(context);
        this.u0 = ax8Var;
        ax8Var.addView(this.Y, dve.e(100, 100, 51));
        this.Z.addView(this.u0, dve.c(-1.0f, -1));
        xs8 xs8Var = new xs8(context);
        this.f0 = xs8Var;
        xs8Var.v(Y1());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(n2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, dve.c(-1.0f, -1));
        this.f0.setOnClickListener(new ur8(this, (byte) 9));
        this.f0.setHasStories(P2());
        this.f0.setOnLongClickListener(new zt(this, (byte) 11));
        pd5 pd5Var = new pd5(this, context);
        this.h0 = pd5Var;
        pd5Var.setSize(hm.L(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, dve.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(5.0f), hm.L(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        tvb tvbVar = new tvb(context, null);
        this.m0 = tvbVar;
        imageView4.setImageDrawable(tvbVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, dve.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new tl0());
        frameLayout.addView(this.j0, dve.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        asb.s(this.k0, brb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, dve.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, dve.e(20, 20, 51));
        k4();
        F3(r13, r13);
        ys8 ys8Var = this.o0;
        if (ys8Var != null) {
            ys8Var.K();
        }
        lv8 lv8Var = this.n0;
        if (lv8Var != null) {
            lv8Var.c();
        }
        this.N = new mu8(this, context);
        lv8 lv8Var2 = new lv8(context);
        this.n0 = lv8Var2;
        lv8Var2.setSize(Y1());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        os8 os8Var4 = this.a;
        xs8 xs8Var2 = this.f0;
        getClassGuid();
        int i7 = i2;
        this.o0 = new ys8(this, context, j3, aVar, os8Var4, xs8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.y5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, dve.c(138.0f, -1));
        this.Z.addView(this.N);
        pr8 pr8Var = this.a0;
        if (pr8Var != null) {
            this.Z.addView(pr8Var, dve.c(-1.0f, -1));
        }
        jx8 jx8Var = this.c0;
        if (jx8Var != null) {
            this.Z.addView(jx8Var, dve.c(-1.0f, -1));
            this.Z.addView(this.d0, dve.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        nu8 nu8Var = new nu8(this, context);
        this.p0 = nu8Var;
        this.Z.addView(nu8Var, dve.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        nt1 nt1Var = new nt1((byte) 3, context, this);
        this.f = nt1Var;
        nt1Var.setTextColor(getThemedColor(brb.mi));
        this.f.setPadding(r13, hm.L(6.0f), r13, hm.L(4.0f));
        this.f.setTextSizePx(hm.L(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(hm.o());
        this.f.setLeftDrawableTopPadding(-hm.L(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, dve.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        zs8 zs8Var = new zs8(this, context);
        this.r = zs8Var;
        zs8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(B1(getThemedColor(brb.B8), null));
        this.r.setTextSizePx(hm.L(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(hm.L(8.0f));
        this.r.setPivotY(hm.L(8.0f));
        this.r.setPadding(hm.L(4.0f), hm.L(2.0f), hm.L(4.0f), hm.L(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, dve.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        J1();
        this.Z.addView(this.e0);
        eya eyaVar = new eya(context);
        this.T = eyaVar;
        eyaVar.setLayoutParams(dve.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        K1();
        this.T.setDelegate(new qr8(this, (byte) 7));
        this.T.setOnClickListener(new ur8(this, (byte) 10));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        this.v0 = new at8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        l4(r13);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        xs8 xs8Var3 = this.f0;
        if (xs8Var3 != null) {
            xs8Var3.setHasStories(P2());
        }
        this.Z.addView(this.v0, dve.c(-1.0f, -1));
        ww8 ww8Var = new ww8(context, this.currentAccount, a(), this.Y);
        this.w0 = ww8Var;
        this.Z.addView(ww8Var, (int) r13, dve.c(-1.0f, -1));
        byte b7 = 1;
        h4(true);
        t49 t49Var = new t49(context);
        this.s = t49Var;
        if (this.a0 != null) {
            t49Var.setVisibility(8);
        }
        q4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(nd6.L0(2131743175));
        } else if (this.r0 != null) {
            this.V = new q49(R.raw.camera_outline, hm.L(56.0f), hm.L(56.0f), false, null);
            this.W = new q49(R.raw.camera_outline, hm.L(42.0f), hm.L(42.0f), false, null);
            pr8 pr8Var2 = this.a0;
            if (pr8Var2 != null) {
                pr8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                pr8 pr8Var3 = this.a0;
                if (pr8Var3.G) {
                    pr8Var3.G = r13;
                    pr8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(nd6.L0(2131754901));
                this.s.setPadding(hm.L(2.0f), r13, r13, hm.L(2.0f));
            }
        } else {
            pr8 pr8Var4 = this.a0;
            if (pr8Var4 != 0) {
                pr8Var4.o(r13, true);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(nd6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, dve.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new ur8(this, (byte) 11));
        Q2(r13);
        if (i7 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r13));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new us8(this, b7));
        UndoView undoView = new UndoView(context, null, r13, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new ds8(this, (byte) 3));
        this.k2.setInterpolator(r53Var);
        this.k2.addListener(new bt8(this, r13));
        i4();
        V();
        ei5 ei5Var = new ei5(getContext(), 3);
        ei5Var.q(true);
        ei5Var.h = hm.L(310.0f);
        ei5Var.d = 2300L;
        ei5Var.U = true;
        ei5Var.e = true;
        ei5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ei5Var.v0 = hm.L(4.0f);
        this.X = ei5Var;
        ei5Var.setPadding(hm.L(8.0f), r13, hm.L(8.0f), r13);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, dve.e(-1, op7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        ct8 ct8Var = new ct8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.e5 = ct8Var;
        ct8Var.E = new et8(this, (byte) r13);
        this.o0.setPinchToZoomHelper(ct8Var);
        this.y0.setAlpha(r13);
        this.z0.setColor(getThemedColor(brb.i6));
        n4();
        tb tbVar = new tb((byte) 29, context, this);
        this.U = tbVar;
        int i8 = brb.d6;
        tbVar.setForeground(new ColorDrawable(co2.p(getThemedColor(i8), 100)));
        this.U.setFocusable((boolean) r13);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new ur8(this, r13));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(true);
        this.x5.addView(this.U, dve.c(-1.0f, -1));
        O1();
        if (this.s1) {
            i3 = 87;
            this.x5.addView(this.D5, dve.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        pr8 pr8Var5 = this.a0;
        if (pr8Var5 != null && pr8Var5.k()) {
            ImageView imageView8 = new ImageView(context);
            this.P0 = imageView8;
            imageView8.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(hm.L(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? hm.m : r13;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.J5 = frameLayout2;
        asb.h(i8, this.A0, frameLayout2);
        View view = new View(context);
        asb.h(brb.d7, this.A0, view);
        this.J5.addView(view, dve.d(-1, 1.0f / hm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.K5 = new c61(context, this.A0);
        this.K5.h(nd6.L0(2131745642), r13);
        this.J5.addView(this.K5, dve.d(-1, 48.0f, op7.D1, 10.0f, (1.0f / hm.p) + 10.0f, 10.0f, 10.0f));
        this.K5.setOnClickListener(new ur8(this, b7));
        this.J5.setVisibility(8);
        this.J5.setTranslationY(hm.L(69.0f));
        this.x5.addView(this.J5, dve.e(-1, -2, i3));
        this.X6 = new eh0(this, okcVar, (byte) 8);
        E3();
        View view2 = this.fragmentView;
        qr8 qr8Var = new qr8(this, (byte) 3);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view2, qr8Var);
        return this.fragmentView;
    }

    @Override // oka
    public final u99 d() {
        return this.a;
    }

    public final int d2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : hm.m);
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
    public final void d3(boolean z) {
        TLRPC.Chat N0;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize x;
        TLRPC.ChatFull chatFull;
        TLRPC.FileLocation fileLocation2;
        TLRPC.VideoSize x2;
        TLRPC.UserFull userFull;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            ys8 ys8Var = this.o0;
            int realPosition = ys8Var != null ? ys8Var.getRealPosition() : 0;
            ys8 ys8Var2 = this.o0;
            ep5 ep5Var = null;
            ep5 G = ys8Var2 != null ? ys8Var2.G(realPosition) : null;
            ys8 ys8Var3 = this.o0;
            TLRPC.Photo F = ys8Var3 != null ? ys8Var3.F(realPosition) : null;
            long j = this.e1;
            kt8 kt8Var = this.v5;
            if (j == 0) {
                if (this.f1 == 0 || (chatPhoto = (N0 = getMessagesController().N0(Long.valueOf(this.f1))).photo) == null || chatPhoto.photo_big == null) {
                    return;
                }
                PhotoViewer.r0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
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
                if (F != null && !F.video_sizes.isEmpty() && (x = ad4.x(1000, F.video_sizes)) != null) {
                    ep5Var = ep5.j(x, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, ep5Var, null, null, null, 0, kt8Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
            if (userProfilePhoto == null || userProfilePhoto.photo_big == null) {
                return;
            }
            PhotoViewer.r0().T1(null, this, null);
            TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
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
            if (F != null && !F.video_sizes.isEmpty() && (x2 = ad4.x(1000, F.video_sizes)) != null) {
                ep5Var = ep5.j(x2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, ep5Var, null, null, null, 0, kt8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void d4() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(hm.L(74.0f) + this.a.getMeasuredWidth(), Y1() - hm.L(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float L = this.Q1 + f + hm.L(74.0f);
        float min = Math.min(Y1(), L - f);
        this.c0.f(L - min, min - hm.L(74.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        lu8 lu8Var;
        qm5 qm5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User Y1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        os8 os8Var;
        os8 os8Var2;
        e99 e99Var;
        byte b = 22;
        if (i == op7.E5 || i == op7.q3) {
            if (de2.R(ye7.t1(this.currentAccount).N0(Long.valueOf(this.f1)))) {
                getMessagesController().P1().j(a(), new bn0(b), false, this.A0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ye7.t5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    h4(true);
                }
                if ((intValue & 1024) == 0 || (os8Var2 = this.a) == null || (e99Var = (e99) os8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(e99Var, this.H3);
                return;
            }
            if (this.f1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        c4(true, false);
                    } else {
                        f4(true);
                    }
                    h4(true);
                }
                if (!objArr2 == true || (os8Var = this.a) == null) {
                    return;
                }
                int childCount = os8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof xdc) {
                        ((xdc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == op7.g1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            f4(true);
            h4(false);
            return;
        }
        if (i == op7.N || i == op7.b1) {
            M1(true);
            return;
        }
        if (i == op7.a0) {
            if (this.j1) {
                hm.c3(new lr8(this, objArr, (byte) 8));
                return;
            }
            return;
        }
        if (i == op7.Y) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            c4(false, false);
            h44 h44Var = this.Y1;
            if (h44Var != null) {
                h44Var.i();
                return;
            }
            return;
        }
        if (i == op7.g0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                M1(true);
                c4(false, false);
                return;
            }
            return;
        }
        if (i == op7.v2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && de2.w(14, chat2)) {
                    TLRPC.ChatFull O0 = ye7.t1(this.currentAccount).O0(l2.longValue());
                    if (O0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            O0.participants = chatFull4.participants;
                        }
                        this.v2 = O0;
                    }
                    vt8 vt8Var = this.O;
                    if (vt8Var != null) {
                        vt8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            M1(false);
                        }
                    }
                    at8 at8Var = this.v0;
                    if (at8Var != null && (chatFull3 = this.v2) != null) {
                        at8Var.setStories(chatFull3.stories);
                    }
                    ww8 ww8Var = this.w0;
                    if (ww8Var != null) {
                        ww8Var.a();
                    }
                    xs8 xs8Var = this.f0;
                    if (xs8Var != null) {
                        xs8Var.setHasStories(P2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = f21.a;
                        r7 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r7);
                        pr8 pr8Var = this.a0;
                        if (pr8Var != null) {
                            pr8Var.o(3, r7);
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
        if (i == op7.T) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.e1 != 0 && (Y1 = getMessagesController().Y1(Long.valueOf(this.e1))) != null && chatFull6.id == Y1.linked_community_id) {
                c4(true, false);
            }
            TLRPC.Chat chat3 = this.F2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                c4(true, false);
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
                V1();
                ys8 ys8Var = this.o0;
                if (ys8Var != null && !this.q1) {
                    ys8Var.setChatInfo(this.v2);
                }
                c4(true, false);
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                if (N0 != null) {
                    this.F2 = N0;
                    M1(true);
                }
                h44 h44Var2 = this.Y1;
                if (h44Var2 != null) {
                    h44Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    b2(true);
                }
                L3();
                n4();
                at8 at8Var2 = this.v0;
                if (at8Var2 != null && (chatFull = this.v2) != null) {
                    at8Var2.setStories(chatFull.stories);
                }
                ww8 ww8Var2 = this.w0;
                if (ww8Var2 != null) {
                    ww8Var2.a();
                }
                xs8 xs8Var2 = this.f0;
                if (xs8Var2 != null) {
                    xs8Var2.setHasStories(P2());
                }
                vt8 vt8Var2 = this.O;
                if (vt8Var2 != null) {
                    vt8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == op7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (qm5Var = this.parentLayout) != null && qm5Var.getFragmentStack().contains(this)) {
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
        if (i == op7.D0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                c4(false, false);
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == op7.E0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                eya eyaVar = this.T;
                if (eyaVar != null) {
                    eyaVar.set(userFull.stars_rating);
                }
                at8 at8Var3 = this.v0;
                if (at8Var3 != null) {
                    at8Var3.setStories(this.w2.stories);
                }
                ww8 ww8Var3 = this.w0;
                if (ww8Var3 != null) {
                    ww8Var3.a();
                }
                xs8 xs8Var3 = this.f0;
                if (xs8Var3 != null) {
                    xs8Var3.setHasStories(P2());
                }
                vt8 vt8Var3 = this.O;
                if (vt8Var3 != null) {
                    vt8Var3.setUserInfo(this.w2);
                }
                if (this.r0 != null) {
                    if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                        this.d.g(this.X2);
                    }
                    if (this.s1) {
                        c4(false, false);
                    }
                } else {
                    if (this.G1 || this.L0) {
                        this.I1 = true;
                    } else {
                        M1(true);
                    }
                    c4(false, false);
                    vt8 vt8Var4 = this.O;
                    if (vt8Var4 != null) {
                        vt8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        V();
                        rla rlaVar = this.R;
                        if (rlaVar == null || rlaVar.E) {
                            resumeDelayedFragmentAnimation();
                            Q2(true);
                        }
                    }
                }
                L3();
                n4();
                if (this.x2 == null && !u2()) {
                    iv8 iv8Var = new iv8(this.currentAccount);
                    this.x2 = iv8Var;
                    w76 w76Var = new w76(this, (byte) 19);
                    if (iv8Var.c) {
                        w76Var.run();
                    } else {
                        iv8Var.h.add(w76Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!u2()) {
                    zu8 zu8Var = this.z2;
                    zu8 c = zu8.c(this.currentAccount, this.w2, zu8Var);
                    this.z2 = c;
                    this.y2 = c != zu8Var;
                    if (c != null) {
                        w76 w76Var2 = new w76(this, b2);
                        if (c.b) {
                            w76Var2.run();
                        } else {
                            c.h.add(w76Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean p2 = p2();
                    moa moaVar = this.T0;
                    if (p2) {
                        moaVar.S(44);
                    } else {
                        moaVar.u(44);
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
        if (i == op7.k0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                s67 s67Var = (s67) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = s67Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (lu8Var = this.d) != null) {
                        lu8Var.f();
                    }
                }
            }
            return;
        }
        if (i == op7.l4) {
            os8 os8Var3 = this.a;
            if (os8Var3 != null) {
                os8Var3.j1();
                return;
            }
            return;
        }
        if (i == op7.A4) {
            c4(false, false);
            return;
        }
        if (i == op7.s1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            i4();
            lu8 lu8Var2 = this.d;
            if (lu8Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                lu8Var2.f();
                return;
            }
            return;
        }
        if (i == op7.t5) {
            if (this.q1) {
                h4(false);
                return;
            }
            return;
        }
        if (i == op7.D1) {
            uu8 uu8Var = this.e;
            if (uu8Var != null) {
                uu8Var.c = uu8.H(this);
                this.e.w.clear();
                this.e.J();
                uu8 uu8Var2 = this.e;
                uu8Var2.I(uu8Var2.E);
                return;
            }
            return;
        }
        if (i == op7.c0) {
            h4(false);
            return;
        }
        if (i == op7.y5 || i == op7.I5) {
            xs8 xs8Var4 = this.f0;
            if (xs8Var4 != null) {
                xs8Var4.setHasStories(P2());
                this.f0.setRoundRadiusForExpand((int) hm.R1(n2(), 0.0f, this.l2));
            }
            at8 at8Var4 = this.v0;
            if (at8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    at8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    at8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.j3) {
            moa moaVar2 = this.T0;
            if (moaVar2 != null) {
                TL_account.RequirementToContact Q2 = getMessagesController().Q2(this.e1);
                if (Q2 != null && !(Q2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                moaVar2.Q(20, r7);
            }
            O3();
            return;
        }
        if (i == op7.i5) {
            O3();
            return;
        }
        if (i == op7.z3) {
            c4(false, false);
            return;
        }
        if (i == op7.D3) {
            c4(false, false);
            return;
        }
        if (i == op7.b4) {
            if (r2()) {
                c4(false, false);
                return;
            }
            return;
        }
        if (i == op7.E3) {
            c4(false, false);
            return;
        }
        if (i == op7.y1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                qm5 qm5Var2 = this.parentLayout;
                if (qm5Var2 == null || qm5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == op7.g3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.S4 >= 0 || longValue3 != a()) {
                return;
            }
            i4();
            V();
            lu8 lu8Var3 = this.d;
            if (lu8Var3 != null) {
                lu8Var3.f();
                return;
            }
            return;
        }
        if (i == op7.H3) {
            if (((Long) objArr[0]).longValue() != a() || u2()) {
                return;
            }
            if (this.S4 >= 0) {
                vt8 vt8Var5 = this.O;
                if (vt8Var5 != null) {
                    vt8Var5.N1(true);
                    return;
                }
                return;
            }
            i4();
            V();
            lu8 lu8Var4 = this.d;
            if (lu8Var4 != null) {
                lu8Var4.f();
            }
            hm.c3(new w76(this, (byte) 21));
            return;
        }
        if (i == op7.X3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Z1 = getMessagesController().Z1(this.e1);
            if (Z1 != null) {
                this.w2 = Z1;
            }
            i4();
            V();
            os8 os8Var4 = this.a;
            if (os8Var4 != null && os8Var4.e0()) {
                this.a.post(new w76(this, b));
                return;
            }
            lu8 lu8Var5 = this.d;
            if (lu8Var5 != null) {
                lu8Var5.f();
                return;
            }
            return;
        }
        if (i != op7.Y3) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        zj6 zj6Var = this.C1;
        if (zj6Var != null && (chatParticipant = (TLRPC.ChatParticipant) zj6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.Z4;
            if (i3 >= arrayList2.size()) {
                hm.V3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        up5 up5Var = this.r0;
        if (up5Var == null || !up5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        up5 up5Var = this.r0;
        return (up5Var == null || dialog != up5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // oka
    public final TLRPC.Chat e() {
        return this.F2;
    }

    public final int e2() {
        return Y1() + f2();
    }

    public final void e3() {
        TLRPC.User Y1;
        if (this.e1 == 0 || W1() || (Y1 = getMessagesController().Y1(Long.valueOf(this.e1))) == null || (Y1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.e1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!hm.O1() && z) {
                op7 notificationCenter = getNotificationCenter();
                int i = op7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            zv1 zv1Var = new zv1(bundle);
            iu6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            zv1Var.Z9 = document;
            zv1Var.aa = false;
            presentFragment(zv1Var, z);
            if (!hm.O1() || this.J0) {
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
    public final void e4(boolean z) {
        int i;
        lu8 lu8Var;
        if (z && (i = this.O3) >= 0 && (lu8Var = this.d) != null) {
            lu8Var.g(i);
        }
        pr8 pr8Var = this.a0;
        if (pr8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = nr7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = ow6.g("notify2_", p, sharedPreferences, 0);
        int g2 = ow6.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        pr8Var.setNotifications(z2);
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    public final int f2() {
        return Y1() == 0 ? hm.L(168.0f) : hm.L(152.0f);
    }

    public final void f3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.v2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zv1(bundle));
        }
    }

    public final void f4(boolean z) {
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
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.v2.participants.participants.get(i2).user_id));
                if (Y1 != null && (userStatus = Y1.status) != null && ((userStatus.expires > currentTime || Y1.id == getUserConfig().e()) && Y1.status.expires > 10000)) {
                    this.C2++;
                }
                this.D2.add(Integer.valueOf(i2));
                if (Y1 != null) {
                    if (Y1.bot) {
                        i = -110;
                    } else if (Y1.self) {
                        i = 50000 + currentTime;
                    } else {
                        TLRPC.UserStatus userStatus2 = Y1.status;
                        if (userStatus2 != null) {
                            i = userStatus2.expires;
                        }
                    }
                    i2 = te4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = te4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new ko1(arrayList, b))));
        if (z && this.d != null && this.C4 > 0) {
            hm.V3(this.a);
        }
        if (this.O == null || this.S4 == -1) {
            return;
        }
        if ((this.D2.size() > 5 || this.b5 == 2) && this.b5 != 1) {
            this.O.h1(this.D2, this.v2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0104, code lost:
    
        if (r24.inviter_id != getUserConfig().e()) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0106, code lost:
    
        if (r25 == false) goto L80;
     */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, byte] */
    @Override // oka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        boolean z3;
        String str;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.Chat chat;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z13;
        ?? r11;
        Drawable drawable;
        if (getParentActivity() == null) {
            return false;
        }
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
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(chatParticipant.user_id));
        if (Y1 == null) {
            return false;
        }
        long j = chatParticipant.user_id;
        this.B2 = j;
        boolean z14 = j == getUserConfig().e();
        if (de2.T(this.F2)) {
            channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
            str = channelParticipant.rank;
            z5 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
            z4 = z5 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
            z3 = z14;
            getMessagesController().Y1(Long.valueOf(chatParticipant.user_id));
            z6 = de2.w(4, this.F2);
            boolean z15 = de2.w(25, this.F2) && (!z4 || ((!z5 && channelParticipant.can_edit) || z3));
            if (z5 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                z6 = false;
                z15 = false;
            }
            if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && de2.h(this.F2)) {
                z15 = true;
            }
            z10 = de2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z5) || channelParticipant.can_edit);
            chat = this.F2;
            z11 = chat.gigagroup ? false : z10;
            z12 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
            z9 = z15;
        } else {
            z3 = z14;
            str = chatParticipant.rank;
            boolean z16 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
            z4 = z16 || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator);
            z5 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
            TLRPC.Chat chat2 = this.F2;
            boolean z17 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (de2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
            TLRPC.Chat chat3 = this.F2;
            z6 = chat3.creator;
            if (de2.w(25, chat3)) {
                z7 = z16;
                if (z4) {
                    if (!z5) {
                    }
                }
                z8 = true;
                chat = this.F2;
                z9 = z8;
                z10 = z17;
                z11 = chat.creator;
                z12 = z7;
                channelParticipant = null;
            } else {
                z7 = z16;
            }
            if (!z3 || !de2.h(this.F2)) {
                z8 = false;
                chat = this.F2;
                z9 = z8;
                z10 = z17;
                z11 = chat.creator;
                z12 = z7;
                channelParticipant = null;
            }
            z8 = true;
            chat = this.F2;
            z9 = z8;
            z10 = z17;
            z11 = chat.creator;
            z12 = z7;
            channelParticipant = null;
        }
        if (z3) {
            if (de2.h(chat) || (z4 && de2.w(25, this.F2))) {
                z9 = true;
            }
            z6 = false;
            z11 = false;
            z13 = false;
        } else {
            z13 = z10;
        }
        boolean z18 = z6 || z9 || z11 || z13;
        if (z2 || !z18) {
            return z18;
        }
        TLRPC.ChannelParticipant channelParticipant2 = channelParticipant;
        boolean z19 = z12;
        rr8 rr8Var = new rr8(this, channelParticipant2, Y1, chatParticipant, z19, str);
        String str2 = str;
        if (view.getParent() instanceof u99) {
            r11 = 0;
            drawable = ((u99) view.getParent()).X0(view, false);
        } else {
            r11 = 0;
            drawable = null;
        }
        bw5 I = bw5.I(this, view);
        I.X(drawable);
        I.w = r11;
        I.k(R.drawable.msg_discussion, nd6.M0(2131745297, null), new sr8(this, Y1, r11), !z3);
        if (!z3 && (z6 || z9 || z11 || z13)) {
            I.j();
        }
        I.k((z4 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, nd6.M0(z4 ? 2131751235 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751208, null), new j07(this, Y1, str2, z4, z5), z9);
        I.k(R.drawable.msg_admins, nd6.M0(z19 ? 2131751237 : 2131745243, null), new aj8(rr8Var, (byte) 7), z6);
        I.k(R.drawable.msg_permissions, nd6.M0(2131752489, null), new hr7(this, channelParticipant2, chatParticipant, Y1, rr8Var, (byte) 10), z11);
        I.l(R.drawable.msg_remove, new lr8(this, chatParticipant, (byte) 1), nd6.M0(2131748777, null), z13, true);
        I.Y = op7.T2;
        I.a0();
        return true;
    }

    public final float g2() {
        return Math.max(this.L5, this.b6);
    }

    public final void g3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = f21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        nt8 nt8Var = new nt8(3, b);
        nt8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().z1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        nt8Var.V0 = false;
        nt8Var.G0(new s67(aec.t0, tL_message, false, false));
        presentFragment(nt8Var);
    }

    public final void g4() {
        CharSequence charSequence;
        zs8 zs8Var = this.r;
        if (zs8Var != null) {
            if ((!this.c6 || (charSequence = this.h6) == null) && (!this.F6 || (charSequence = this.E6) == null)) {
                charSequence = this.D6;
            }
            if (!zs8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            Q2(false);
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        t10 t10Var = new t10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            arrayList.addAll(vt8Var.getThemeDescriptions());
        }
        arrayList.add(new csb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        arrayList.add(new csb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (bsb) null, brb.d8));
        arrayList.add(new csb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ni));
        arrayList.add(new csb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.oi));
        arrayList.add(new csb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.pi));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.x6));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.o6));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.u6));
        arrayList.add(new csb(this.a, 262144, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.v6));
        arrayList.add(new csb(this.a, 0, new Class[]{zea.class}, new String[]{"detailTextView"}, (Drawable[]) null, (bsb) null, brb.z6));
        int i = brb.Ji;
        arrayList.add(new csb(this.a, 0, new Class[]{zea.class}, new String[]{"yesButton"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.Fi;
        arrayList.add(new csb(this.a, 131072, new Class[]{zea.class}, new String[]{"yesButton"}, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.Hi;
        arrayList.add(new csb(this.a, 196608, new Class[]{zea.class}, new String[]{"yesButton"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.a, 0, new Class[]{zea.class}, new String[]{"noButton"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.a, 131072, new Class[]{zea.class}, new String[]{"noButton"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.a, 196608, new Class[]{zea.class}, new String[]{"noButton"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.a, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.a, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.a, 0, new Class[]{xdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t10Var, brb.n6));
        boolean z = this.c6;
        nt1 nt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new csb(nt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bsb) null, brb.Fj));
            arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bsb) null, brb.d6));
            return arrayList;
        }
        arrayList.add(new csb(nt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bsb) null, brb.ri));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bsb) null, brb.qi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return brb.v0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        wqb wqbVar = this.A0;
        Drawable drawable = wqbVar != null ? wqbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final float h2(float f, float f2) {
        this.G6 = f;
        this.I6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        eya eyaVar = this.T;
        return Math.max(0.0f, (m2() + this.z5) * l) + te4.A(1.0f, l, f2 * (eyaVar != null ? eyaVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void h3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        ht8 ht8Var = new ht8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        ht8Var.Y0 = new it8(this, i, chatParticipant, z, zArr);
        presentFragment(ht8Var);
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
    public final void h4(boolean z) {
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
        ep5 m;
        ep5 m2;
        ep5 C;
        View m3;
        TLRPC.Chat chat;
        ep5 ep5Var;
        int i;
        TLRPC.VideoSize videoSize;
        kgc kgcVar;
        TLRPC.User user;
        ep5 ep5Var2;
        ep5 ep5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        eoa eoaVar;
        vu8 vu8Var;
        Drawable drawable;
        boolean z6;
        boolean G2;
        boolean z7;
        boolean z8;
        j02 j02Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        ep5 ep5Var4;
        bl3 bl3Var;
        sj3 sj3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        qm5 qm5Var = this.parentLayout;
        if (qm5Var == null || qm5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof j02 ? obj2 : null;
            if (obj2 instanceof fl6) {
                obj2 = ((fl6) obj2).M;
            }
            if ((obj2 instanceof bl3) && (sj3Var = (bl3Var = (bl3) obj2).H3) != null) {
                zj3 zj3Var = sj3Var.a;
                if (um8.A(zj3Var)) {
                    this.q5 = bl3Var;
                    obj = zj3Var;
                }
            }
        }
        if (obj instanceof zv1) {
            zv1 zv1Var = (zv1) obj;
            if (zv1Var.p1 != null && zv1Var.g4 == 8) {
                z2 = true;
                this.A5 = false;
                this.B5 = false;
                str = "";
                if (this.e1 == 0) {
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
                    if (Y1 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.q0.q(Y1);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().M2(Y1.id) ? null : Y1.emoji_status;
                    oe7 oe7Var = this.s6;
                    oe7 a = oe7.a(emojiStatus);
                    this.s6 = a;
                    if (a == null) {
                        int n = nec.n(Y1);
                        pe7 pe7Var = ye7.t1(this.currentAccount).G3;
                        a = pe7Var == null ? null : pe7Var.d(n);
                        this.s6 = a;
                    }
                    if (oe7Var != a) {
                        p4();
                    }
                    xu8 xu8Var = this.d1;
                    if (xu8Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        xu8Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : nec.m(Y1), z11);
                    }
                    eya eyaVar = this.T;
                    if (eyaVar != null) {
                        eyaVar.b.a(this.s6);
                        eyaVar.invalidate();
                    }
                    v3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    ep5 m4 = ep5.m(aec.t0, 0, Y1);
                    ep5 m5 = ep5.m(aec.t0, 1, Y1);
                    ep5 m6 = ep5.m(aec.t0, 4, Y1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = Y1.photo;
                        videoSize = ad4.R((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            kgcVar = new kgc(videoSize, Y1.premium, 2);
                            ep5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(kgcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(kgcVar);
                                } else {
                                    if (m6 == null || Y1.photo.personal) {
                                        user = Y1;
                                        ep5Var3 = m5;
                                        xs8 xs8Var = this.f0;
                                        xs8Var.a.Y(C2, "g", m4, "100_100", ep5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        ep5Var2 = m4;
                                        xs8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        xs8 xs8Var2 = this.f0;
                                        user = Y1;
                                        ep5Var3 = m5;
                                        xs8Var2.a.Y(m6, "avatar", m4, "50_50", ep5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        xs8Var2.f();
                                        ep5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (ep5Var3 == null ? i2 == -1 : i2 != -1) {
                                        c4(false, false);
                                        Q2(true);
                                    }
                                    if (ep5Var2 != null || ((ep5Var4 = this.C0) != null && ep5Var2.s == ep5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = ep5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().V(ep5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = nec.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = nd6.M0(2131743239, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = nd6.M0(2131745257, null);
                                        } else if (ye7.L2(user2)) {
                                            str = nd6.M0(2131743946, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? nd6.H(',', "BotUsers", i3) : nec.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = nd6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            zs8 zs8Var = this.r;
                                            z5 = z12;
                                            if (zs8Var != null) {
                                                z5 = z12;
                                                if (!this.c6) {
                                                    int i4 = (zArr[0] && this.s6 == null) ? brb.si : brb.B8;
                                                    zs8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(B1(brb.v0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.B5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = uw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((zv1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            eoaVar = this.simpleActionBar;
                                            if (eoaVar != null) {
                                                eoaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(hm.L(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            zs8 zs8Var2 = this.r;
                                            if (z5) {
                                                vu8Var = null;
                                            } else {
                                                if (this.K6 == null) {
                                                    vu8 vu8Var2 = new vu8(nd6.M0(2131744515, null));
                                                    this.K6 = vu8Var2;
                                                    vu8Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / e2()) * 255.0f));
                                                    this.K6.a(co2.f(this.l2, brb.p1(0.5f, brb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                vu8Var = this.K6;
                                            }
                                            zs8Var2.i(vu8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new ur8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = brb.l4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                nt1 nt1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.L == null) {
                                                    rw9 rw9Var = new rw9(i5);
                                                    this.L = rw9Var;
                                                    rw9Var.b(brb.v0(brb.h8, this.A0));
                                                }
                                                nt1Var.j(this.L);
                                                this.n = nd6.M0(2131745558, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                nt1 nt1Var2 = this.f;
                                                if (z13) {
                                                    nt1Var2.j(o2());
                                                    this.n = nd6.M0(2131754734, null);
                                                } else {
                                                    nt1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!ye7.L2(user2) || fh3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                G2 = ye7.G2(user2);
                                                nt1 nt1Var3 = this.f;
                                                if (G2) {
                                                    nt1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    nt1Var3.i(c2(null, true));
                                                    this.h = nd6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(c2(emojiStatus, true));
                                                this.h = nd6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.E2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = a2(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (ye7.G2(user2)) {
                                                    this.f.setRightDrawableOnClick(new ur8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (ye7.G2(user2)) {
                                                    nt1 nt1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    nt1Var4.setRightDrawableOnClick(new ch((Object) this, (Object) emojiStatus, (Object) user4, (Object) nt1Var4, (byte) 14));
                                                }
                                            }
                                            if (this.e1 != aec.h(this.currentAccount).n) {
                                                if (this.A5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = nd6.M0(2131747521, null);
                                                    } else {
                                                        str2 = null;
                                                        str = nd6.M0(2131744798, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.E6 = nd6.M0(2131750775, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) nd6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751620 : 2131751621, null));
                                                spannableStringBuilder.setSpan(new uq3(), str.length() + 1, str.length() + 2, 0);
                                                this.E6 = spannableStringBuilder;
                                            }
                                            this.D6 = str;
                                            g4();
                                            j02Var = this.r5;
                                            if (j02Var != null) {
                                                j02Var.r();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (nec.s(this.w2)) {
                                        this.A5 = true;
                                        TLRPC.PhotoSize w = ad4.w(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (w != null) {
                                            this.C5.c0(ep5.i(w, this.w2.fallback_photo), "50_50", null, 0L, null, aec.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? nd6.M0(2131747521, null) : nd6.M0(2131744798, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.B5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = uw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    eoaVar = this.simpleActionBar;
                                    if (eoaVar != null) {
                                    }
                                    this.r.setDrawablePadding(hm.L(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    zs8 zs8Var22 = this.r;
                                    if (z5) {
                                    }
                                    zs8Var22.i(vu8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new ur8(this, (byte) 5) : null);
                                    if (this.E2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    nt1 nt1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.L == null) {
                                    }
                                    nt1Var5.j(this.L);
                                    this.n = nd6.M0(2131745558, null);
                                    if (ye7.L2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    G2 = ye7.G2(user2);
                                    nt1 nt1Var32 = this.f;
                                    if (G2) {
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
                                    if (this.e1 != aec.h(this.currentAccount).n) {
                                    }
                                    this.D6 = str;
                                    g4();
                                    j02Var = this.r5;
                                    if (j02Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = Y1;
                            ep5Var2 = m4;
                            ep5Var3 = m5;
                            int i22 = this.P2;
                            if (ep5Var3 == null) {
                                c4(false, false);
                                Q2(true);
                                if (ep5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = nec.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.B5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = uw3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                eoaVar = this.simpleActionBar;
                                if (eoaVar != null) {
                                }
                                this.r.setDrawablePadding(hm.L(9.0f));
                                this.r.setRightDrawableInside(true);
                                zs8 zs8Var222 = this.r;
                                if (z5) {
                                }
                                zs8Var222.i(vu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ur8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                nt1 nt1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                nt1Var52.j(this.L);
                                this.n = nd6.M0(2131745558, null);
                                if (ye7.L2(user2)) {
                                }
                                getMessagesController().getClass();
                                G2 = ye7.G2(user2);
                                nt1 nt1Var322 = this.f;
                                if (G2) {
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
                                if (this.e1 != aec.h(this.currentAccount).n) {
                                }
                                this.D6 = str;
                                g4();
                                j02Var = this.r5;
                                if (j02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                c4(false, false);
                                Q2(true);
                                if (ep5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = nec.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.B5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = uw3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                eoaVar = this.simpleActionBar;
                                if (eoaVar != null) {
                                }
                                this.r.setDrawablePadding(hm.L(9.0f));
                                this.r.setRightDrawableInside(true);
                                zs8 zs8Var2222 = this.r;
                                if (z5) {
                                }
                                zs8Var2222.i(vu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ur8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                nt1 nt1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                nt1Var522.j(this.L);
                                this.n = nd6.M0(2131745558, null);
                                if (ye7.L2(user2)) {
                                }
                                getMessagesController().getClass();
                                G2 = ye7.G2(user2);
                                nt1 nt1Var3222 = this.f;
                                if (G2) {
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
                                if (this.e1 != aec.h(this.currentAccount).n) {
                                }
                                this.D6 = str;
                                g4();
                                j02Var = this.r5;
                                if (j02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    kgcVar = null;
                    ep5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = Y1;
                    ep5Var2 = m4;
                    ep5Var3 = m5;
                    int i222 = this.P2;
                    if (ep5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                    if (N0 != null) {
                        this.F2 = N0;
                    } else {
                        N0 = this.F2;
                    }
                    h44 h44Var = this.Y1;
                    if (h44Var != null) {
                        h44Var.i();
                    }
                    oe7 oe7Var2 = this.s6;
                    oe7 a2 = oe7.a(N0.emoji_status);
                    this.s6 = a2;
                    if (a2 == null) {
                        int I = de2.I(N0);
                        pe7 pe7Var2 = ye7.t1(this.currentAccount).G3;
                        a2 = pe7Var2 == null ? null : pe7Var2.d(I);
                        this.s6 = a2;
                    }
                    if (oe7Var2 != a2) {
                        p4();
                    }
                    xu8 xu8Var2 = this.d1;
                    if (xu8Var2 != null) {
                        xu8Var2.b(de2.J(N0), N0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                    v3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().h4.f(this.f1, this.g1) : null;
                    if (de2.T(N0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!de2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? nd6.M0(2131748501, null).toLowerCase() : de2.t0(N0) ? nd6.M0(2131752256, null).toLowerCase() : nd6.M0(2131752267, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                nd6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                nd6.a0("TopicProfileStatus", null, 2131743635, N0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new do2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(N0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                zv1 zv1Var2 = (zv1) obj;
                                boolean z14 = zv1Var2.p1.getSubtitleTextView() instanceof yoa;
                                qr1 qr1Var = zv1Var2.p1;
                                if (z14) {
                                    ((yoa) qr1Var.getSubtitleTextView()).getText();
                                } else if (qr1Var.getSubtitleTextView() instanceof jo) {
                                    ((jo) zv1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(zv1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (de2.p0(N0)) {
                                charSequence = nd6.M0(2131752152, null);
                            } else {
                                charSequence = N0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = uw3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                eoa eoaVar2 = this.simpleActionBar;
                                if (eoaVar2 != null) {
                                    eoaVar2.setTitle(charSequence);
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
                                nt1 nt1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.L == null) {
                                    rw9 rw9Var2 = new rw9(i7);
                                    this.L = rw9Var2;
                                    rw9Var2.b(brb.v0(brb.h8, this.A0));
                                }
                                nt1Var6.j(this.L);
                                this.h = nd6.M0(2131745558, null);
                            } else {
                                boolean z15 = N0.verified;
                                nt1 nt1Var7 = this.f;
                                if (z15) {
                                    nt1Var7.j(o2());
                                    this.h = nd6.M0(2131754734, null);
                                } else {
                                    nt1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = fh3.f(N0.emoji_status);
                            nt1 nt1Var8 = this.f;
                            if (f == 0) {
                                nt1Var8.i(c2(N0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (de2.w(1, N0)) {
                                    this.f.setRightDrawableOnClick(new ur8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = N0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new es8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                nt1Var8.i(null);
                            }
                            j = N0.bot_verification_icon;
                            nt1 nt1Var9 = this.f;
                            if (j == 0) {
                                nt1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(a2(N0.bot_verification_icon));
                            } else {
                                nt1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (de2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new do2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) nd6.M0(2131751859, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new uq3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.D6 = G;
                            this.E6 = null;
                            g4();
                            if (this.q1) {
                                zs8 zs8Var3 = this.r;
                                if (z3) {
                                    zs8Var3.setOnClickListener(new ur8(this, (byte) 8));
                                } else {
                                    zs8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                Q2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                up4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (de2.p0(this.F2)) {
                                TLRPC.Chat v1 = getMessagesController().v1(this.F2.id);
                                this.q0.p(v1);
                                m = ep5.m(this.currentAccount, 0, v1);
                                m2 = ep5.m(this.currentAccount, 1, v1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(N0);
                                m = ep5.m(this.currentAccount, 0, N0);
                                m2 = ep5.m(this.currentAccount, 1, N0);
                                ys8 ys8Var = this.o0;
                                C = ys8Var != null ? ys8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.y0(0, m3.getTop() - e2(), r53.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = N0;
                            } else {
                                TLRPC.Chat chat3 = N0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((ep5Var = this.C0) == null || m.s != ep5Var.s)) {
                                this.C0 = m;
                                getFileLoader().V(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            nd6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                nd6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = nd6.H(',', "Members", this.v2.participants_count);
                            } else {
                                nd6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = nd6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = N0.has_geo ? nd6.M0(2131748364, null).toLowerCase() : de2.t0(N0) ? nd6.M0(2131748360, null).toLowerCase() : nd6.M0(2131748363, null).toLowerCase();
                            } else {
                                nd6.G(i8, "Members", new Object[0]);
                                G = nd6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            nd6.G(i, "Members", new Object[0]);
                            nd6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = te4.y(nd6.H(',', "Members", this.v2.participants_count), ", ", nd6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (de2.k0(N0)) {
                        G = nd6.M0(2131742428, null);
                    } else if (de2.l0(N0)) {
                        G = nd6.M0(2131742434, null);
                    } else {
                        int i9 = N0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? nd6.G(i9, "Members", new Object[0]) : te4.y(nd6.G(i9, "Members", new Object[0]), ", ", nd6.G(this.C2, "OnlineCount", new Object[0]));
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
                    z4 = N0.scam;
                    if (z4) {
                    }
                    nt1 nt1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.L == null) {
                    }
                    nt1Var62.j(this.L);
                    this.h = nd6.M0(2131745558, null);
                    f = fh3.f(N0.emoji_status);
                    nt1 nt1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = N0.bot_verification_icon;
                    nt1 nt1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (de2.d0(this.currentAccount, this.i1)) {
                    }
                    this.D6 = G;
                    this.E6 = null;
                    g4();
                    if (this.q1) {
                    }
                    if (l) {
                    }
                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                    if (chatPhoto2 != null) {
                    }
                    if (!this.q1) {
                    }
                    boolean H2 = this.o0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.y0(0, m3.getTop() - e2(), r53.h);
                    if (C == null) {
                    }
                    if (this.K2 == null) {
                    }
                    chat = N0;
                    if (m != null) {
                        this.C0 = m;
                        getFileLoader().V(m, chat, null, 0, 1);
                    }
                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                }
                Q2(true);
            }
        }
        z2 = false;
        this.A5 = false;
        this.B5 = false;
        str = "";
        if (this.e1 == 0) {
        }
        Q2(true);
    }

    public final float i2(float f) {
        this.J6 = f;
        byte b = this.J1;
        return te4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * hm.L(3.0f) : 0.0f, f);
    }

    public final void i3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            bl3 bl3Var = new bl3(null);
            bl3Var.p2 = str;
            presentFragment(bl3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof zv1) {
                finishFragment();
                ((zv1) eVar).a0.N1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x020e, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0bb4, code lost:
    
        if ((e2() + (r2 + r1)) >= r19.a.getMeasuredHeight()) goto L682;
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
    public final void i4() {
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
        os8 os8Var;
        pr8 pr8Var;
        jx8 jx8Var;
        int i5;
        int i6;
        TLRPC.UserFull userFull;
        int i7;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        iv8 iv8Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        e4(false);
        int i8 = this.O2;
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
        this.m4 = -1;
        this.n4 = -1;
        this.o4 = -1;
        this.p4 = -1;
        this.q4 = -1;
        this.v4 = -1;
        this.botPermissionBiometry = -1;
        this.botPermissionEmojiStatus = -1;
        this.botPermissionLocation = -1;
        this.x4 = -1;
        this.r4 = -1;
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = -1;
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
        this.y4 = -1;
        this.z4 = -1;
        this.N3 = -1;
        this.Z3 = -1;
        this.O3 = -1;
        this.Q3 = -1;
        this.P3 = -1;
        this.S3 = -1;
        this.T3 = -1;
        this.U3 = -1;
        this.A4 = -1;
        this.D3 = -1;
        this.b4 = -1;
        this.c4 = -1;
        this.d4 = -1;
        this.e4 = -1;
        this.B4 = -1;
        this.C4 = -1;
        this.D4 = -1;
        this.E4 = -1;
        this.F4 = -1;
        this.G4 = -1;
        this.H4 = -1;
        this.O4 = -1;
        this.P4 = -1;
        this.M4 = -1;
        this.S4 = -1;
        this.R3 = -1;
        this.I4 = -1;
        this.J4 = -1;
        this.K4 = -1;
        this.L4 = -1;
        this.N4 = -1;
        this.Q4 = false;
        boolean z2 = 1;
        int i9 = 1;
        z2 = 1;
        this.R4 = (this.e1 == 0 || (userFull7 = this.w2) == null || userFull7.wallet_card == null || (this.r0 != null && !this.s1)) ? false : true;
        this.T4 = -1;
        this.U4 = -1;
        this.V4 = -1;
        ArrayList arrayList2 = this.Z4;
        arrayList2.clear();
        ArrayList arrayList3 = this.a5;
        arrayList3.clear();
        rla rlaVar = this.R;
        if (rlaVar != null) {
            int[] iArr = rlaVar.c;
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
                long j = this.f1;
                if (j != 0) {
                    ae7 M0 = ye7.t1(this.currentAccount).M0(-j);
                    if (M0 != null) {
                    }
                }
                if (this.s2) {
                    long j2 = this.e1;
                    if (j2 != 0) {
                        ae7 M02 = ye7.t1(this.currentAccount).M0(j2);
                        if (M02 != null) {
                        }
                    }
                }
            }
            if (this.e1 == 0) {
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull8 = this.w2;
                if (userFull8 != null && userFull8.saved_music != null && (this.r0 == null || this.s1)) {
                    this.Q4 = true;
                }
                if (this.B3 < 0 && this.C3 < 0) {
                    if (this.Q4 || this.R4 || this.s6 != null || this.a0 == null) {
                        int i11 = this.O2;
                        this.O2 = i11 + 1;
                        this.C3 = i11;
                    } else {
                        int i12 = this.O2;
                        this.O2 = i12 + 1;
                        this.B3 = i12;
                    }
                }
                if (!nec.D(Y1) || this.s1) {
                    String p = nec.p(Y1);
                    TLRPC.UserFull userFull9 = this.w2;
                    Object[] objArr = ((userFull9 == null || TextUtils.isEmpty(userFull9.about)) && (Y1 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (Y1 == null || (TextUtils.isEmpty(Y1.phone) && TextUtils.isEmpty(this.n5))) ? false : true;
                    if (!this.s2 && (userFull3 = this.w2) != null && userFull3.unofficial_security_risk) {
                        int i13 = this.O2;
                        this.r4 = i13;
                        this.O2 = i13 + 2;
                        this.s4 = i13 + 1;
                    }
                    TLRPC.UserFull userFull10 = this.w2;
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((iv8Var = this.x2) != null && iv8Var.c && iv8Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.w2.personal_channel_id));
                        if (N0 != null && (de2.t0(N0) || !de2.r0(N0))) {
                            int i14 = this.O2;
                            this.R2 = i14;
                            this.O2 = i14 + 2;
                            this.S2 = i14 + 1;
                        }
                    }
                    if (!this.s2 && (objArr2 != false || objArr == false)) {
                        int i15 = this.O2;
                        this.O2 = i15 + 1;
                        this.H3 = i15;
                    }
                    TLRPC.UserFull userFull11 = this.w2;
                    if (userFull11 != null && !TextUtils.isEmpty(userFull11.about)) {
                        int i16 = this.O2;
                        this.O2 = i16 + 1;
                        this.K3 = i16;
                    }
                    if (Y1 != null && p != null) {
                        int i17 = this.O2;
                        this.O2 = i17 + 1;
                        this.M3 = i17;
                    }
                    TLRPC.UserFull userFull12 = this.w2;
                    if (userFull12 != null) {
                        if (userFull12.birthday != null) {
                            int i18 = this.O2;
                            this.O2 = i18 + 1;
                            this.V2 = i18;
                        }
                        if (userFull12.business_work_hours != null) {
                            int i19 = this.O2;
                            this.O2 = i19 + 1;
                            this.P3 = i19;
                        }
                        if (userFull12.business_location != null) {
                            int i20 = this.O2;
                            this.O2 = i20 + 1;
                            this.Q3 = i20;
                        }
                        if (userFull12.note != null) {
                            int i21 = this.O2;
                            this.O2 = i21 + 1;
                            this.I3 = i21;
                        }
                    }
                    if (this.a0 == null && this.e1 != getUserConfig().e()) {
                        int i22 = this.O2;
                        this.O2 = i22 + 1;
                        this.O3 = i22;
                    }
                    if (this.s2 && Y1 != null && Y1.bot_has_main_app) {
                        int i23 = this.O2;
                        this.O2 = i23 + 1;
                        this.l4 = i23;
                    }
                    TL_agent.settings settingsVar = r2() ? getMessagesController().D0().d : null;
                    if (settingsVar != null && settingsVar.keys.isEmpty()) {
                        int i24 = this.O2;
                        this.O2 = i24 + 1;
                        this.m4 = i24;
                    }
                    int i25 = this.O2;
                    this.O2 = i25 + 1;
                    this.S3 = i25;
                    if (settingsVar != null && !settingsVar.keys.isEmpty()) {
                        int i26 = this.O2;
                        this.n4 = i26;
                        int size = settingsVar.keys.size() + i26;
                        this.o4 = size;
                        this.p4 = size;
                        this.O2 = size + 2;
                        this.q4 = size + 1;
                    }
                    if (Y1 != null && Y1.linked_community_id != 0) {
                        int i27 = this.O2;
                        this.t4 = i27;
                        this.O2 = i27 + 2;
                        this.u4 = i27 + 1;
                    }
                    if (this.s2 && (userFull2 = this.w2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().m4.K2.f()) {
                        int i28 = this.O2;
                        this.T3 = i28;
                        this.O2 = i28 + 2;
                        this.U3 = i28 + 1;
                    }
                    if (this.s2) {
                        if (this.t2 == null && getContext() != null) {
                            this.t2 = tr0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = up0.b(getContext(), this.currentAccount, this.e1);
                        }
                        tr0 tr0Var = this.t2;
                        int i29 = (tr0Var == null || !tr0Var.d) ? i : 1;
                        up0 up0Var = this.u2;
                        int i30 = (up0Var == null || !up0Var.f) ? i : 1;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!hfa.d((Activity) getContext(), this.currentAccount, this.e1)) {
                                i7 = i;
                                if (i7 == 0 || i29 != 0 || i30 != 0) {
                                    int i31 = this.O2;
                                    int i32 = i31 + 1;
                                    this.O2 = i32;
                                    this.v4 = i31;
                                    if (i7 != 0) {
                                        int i33 = i31 + 2;
                                        this.O2 = i33;
                                        this.botPermissionEmojiStatus = i32;
                                        i32 = i33;
                                    }
                                    if (i29 != 0) {
                                        int i34 = i32 + 1;
                                        this.O2 = i34;
                                        this.botPermissionLocation = i32;
                                        i32 = i34;
                                    }
                                    if (i30 != 0) {
                                        int i35 = i32 + 1;
                                        this.O2 = i35;
                                        this.botPermissionBiometry = i32;
                                        i32 = i35;
                                    }
                                    this.O2 = i32 + 1;
                                    this.x4 = i32;
                                }
                            }
                        }
                        i7 = 1;
                        if (i7 == 0) {
                        }
                        int i312 = this.O2;
                        int i322 = i312 + 1;
                        this.O2 = i322;
                        this.v4 = i312;
                        if (i7 != 0) {
                        }
                        if (i29 != 0) {
                        }
                        if (i30 != 0) {
                        }
                        this.O2 = i322 + 1;
                        this.x4 = i322;
                    }
                    TLRPC.EncryptedChat encryptedChat = this.E2;
                    if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                        int i36 = this.O2;
                        this.y4 = i36;
                        this.z4 = i36 + 1;
                        this.O2 = i36 + 3;
                        this.A4 = i36 + 2;
                    }
                    if (Y1 != null && !this.s2 && encryptedChat == null && Y1.id != getUserConfig().e() && this.k1) {
                        int i37 = this.O2;
                        this.T4 = i37;
                        this.O2 = i37 + 2;
                        this.V4 = i37 + 1;
                    }
                    if (this.s2 && Y1 != null && Y1.bot && Y1.bot_can_edit) {
                        int i38 = this.O2;
                        this.b4 = i38;
                        this.O2 = i38 + 2;
                        this.c4 = i38 + 1;
                    }
                    if (Y1 != null && Y1.bot) {
                        TLRPC.UserFull userFull14 = this.w2;
                        if (userFull14 != null && userFull14.can_view_revenue && ku0.g(this.currentAccount).i(this.e1) > 0) {
                            int i39 = this.O2;
                            this.O2 = i39 + 1;
                            this.K4 = i39;
                        }
                        if (ku0.g(this.currentAccount).c(this.e1).amount > 0 || !ku0.g(this.currentAccount).k(this.e1).a[i].isEmpty()) {
                            int i40 = this.O2;
                            this.O2 = i40 + 1;
                            this.J4 = i40;
                        }
                    }
                    if (Y1 != null && this.s2 && !Y1.bot_nochats) {
                        int i41 = this.O2;
                        this.d4 = i41;
                        this.O2 = i41 + 2;
                        this.e4 = i41 + 1;
                    } else if (this.J4 >= 0) {
                        i6 = 1;
                        if (!this.s1 && this.m5 && Y1 != null && !Y1.contact && !Y1.bot && !nec.C(Y1.id)) {
                            int i42 = this.O2;
                            this.O2 = i42 + 1;
                            this.a4 = i42;
                            i6 = 1;
                        }
                        if (!this.s1 && this.j5 != 0 && this.k5 < 0 && de2.y(13, getMessagesController().N0(Long.valueOf(-this.k5)))) {
                            int i43 = this.O2;
                            this.O2 = i43 + 1;
                            this.X3 = i43;
                            i6 = 1;
                        }
                        if (!this.s1 || this.j5 == 0 || rw2.r(this.currentAccount).x(this.e1)) {
                            i9 = i6;
                        } else {
                            int i44 = this.O2;
                            this.O2 = i44 + 1;
                            this.Y3 = i44;
                        }
                        if (i9 != 0) {
                            int i45 = this.O2;
                            this.O2 = i45 + 1;
                            this.Z3 = i45;
                        }
                        if (!z || ((Y1 != null && Y1.bot && Y1.bot_can_edit && Y1.bot_has_main_app) || (!((userFull = this.w2) == null || userFull.common_chats_count == 0) || this.s1))) {
                            int i46 = this.O2;
                            this.O2 = i46 + 1;
                            this.S4 = i46;
                        } else if (this.V4 == -1 && this.o1) {
                            int i47 = this.O2;
                            this.V3 = i47;
                            this.O2 = i47 + 2;
                            this.V4 = i47 + 1;
                        }
                    }
                    i6 = i;
                    if (!this.s1) {
                        int i422 = this.O2;
                        this.O2 = i422 + 1;
                        this.a4 = i422;
                        i6 = 1;
                    }
                    if (!this.s1) {
                        int i432 = this.O2;
                        this.O2 = i432 + 1;
                        this.X3 = i432;
                        i6 = 1;
                    }
                    if (this.s1) {
                    }
                    i9 = i6;
                    if (i9 != 0) {
                    }
                    if (z) {
                    }
                    int i462 = this.O2;
                    this.O2 = i462 + 1;
                    this.S4 = i462;
                } else {
                    if (this.K2 == null) {
                        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                        if (userProfilePhoto != null) {
                            TLRPC.FileLocation fileLocation = userProfilePhoto.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        ys8 ys8Var = this.o0;
                        if (ys8Var == null || ys8Var.getRealCount() == 0) {
                            int i48 = this.O2;
                            this.P2 = i48;
                            this.O2 = i48 + 2;
                            this.Q2 = i48 + 1;
                        }
                    }
                    int i49 = this.O2;
                    this.T2 = i49;
                    this.U2 = i49 + 1;
                    this.W2 = i49 + 2;
                    this.X2 = i49 + 3;
                    this.O2 = i49 + 5;
                    this.e3 = i49 + 4;
                    Set set = getMessagesController().v3;
                    if (set.contains("PREMIUM_GRACE")) {
                        int i50 = this.O2;
                        this.Z2 = i50;
                        this.O2 = i50 + 2;
                        this.a3 = i50 + 1;
                    } else if (set.contains("VALIDATE_PHONE_NUMBER")) {
                        int i51 = this.O2;
                        this.b3 = i51;
                        this.O2 = i51 + 2;
                        this.Y2 = i51 + 1;
                    } else if (set.contains("VALIDATE_PASSWORD")) {
                        int i52 = this.O2;
                        this.d3 = i52;
                        this.O2 = i52 + 2;
                        this.c3 = i52 + 1;
                    }
                    int i53 = this.O2;
                    this.f3 = i53;
                    this.k3 = i53 + 1;
                    this.i3 = i53 + 2;
                    this.g3 = i53 + 3;
                    this.j3 = i53 + 4;
                    this.O2 = i53 + 6;
                    this.m3 = i53 + 5;
                    if (getMessagesController().m4.P0.f() || !getMessagesController().G0.isEmpty()) {
                        int i54 = this.O2;
                        this.O2 = i54 + 1;
                        this.l3 = i54;
                    }
                    int i55 = this.O2;
                    this.o3 = i55;
                    this.h3 = i55 + 1;
                    this.O2 = i55 + 3;
                    this.p3 = i55 + 2;
                    if (!getMessagesController().N3()) {
                        int i56 = this.O2;
                        this.O2 = i56 + 1;
                        this.f4 = i56;
                    }
                    if (getMessagesController().j5()) {
                        int i57 = this.O2;
                        this.O2 = i57 + 1;
                        this.g4 = i57;
                    }
                    e0b.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i58 = this.O2;
                    this.O2 = i58 + 1;
                    this.h4 = i58;
                    if (!getMessagesController().N3()) {
                        int i59 = this.O2;
                        this.O2 = i59 + 1;
                        this.i4 = i59;
                    }
                    if (!getMessagesController().O3()) {
                        int i60 = this.O2;
                        this.O2 = i60 + 1;
                        this.j4 = i60;
                    }
                    if (this.f4 >= 0 || this.g4 >= 0 || this.h4 >= 0 || this.i4 >= 0 || this.j4 >= 0) {
                        int i61 = this.O2;
                        this.O2 = i61 + 1;
                        this.k4 = i61;
                    }
                    int i62 = this.O2;
                    this.q3 = i62;
                    this.r3 = i62 + 1;
                    this.s3 = i62 + 2;
                    int i63 = i62 + 4;
                    this.O2 = i63;
                    this.t3 = i62 + 3;
                    boolean z3 = f21.a;
                    if (z3) {
                        this.u3 = i63;
                        i63 = i62 + 6;
                        this.O2 = i63;
                        this.v3 = i62 + 5;
                    }
                    if (z3) {
                        this.w3 = i63;
                        int i64 = i63 + 2;
                        this.x3 = i63 + 1;
                        i63 += 3;
                        this.O2 = i63;
                        this.y3 = i64;
                    }
                    this.z3 = i63;
                    this.O2 = i63 + 2;
                    this.A3 = i63 + 1;
                    i = 0;
                    i2 = i8;
                }
            } else {
                i = 0;
                i2 = i8;
                if (this.q1) {
                    if (this.B3 < 0 && this.C3 < 0) {
                        if (this.Q4 || this.R4 || this.s6 != null || this.a0 == null) {
                            int i65 = this.O2;
                            this.O2 = i65 + 1;
                            this.C3 = i65;
                        } else {
                            int i66 = this.O2;
                            this.O2 = i66 + 1;
                            this.B3 = i66;
                        }
                    }
                    int i67 = this.O2;
                    int i68 = i67 + 1;
                    this.O2 = i68;
                    this.M3 = i67;
                    if (this.a0 == null) {
                        int i69 = i67 + 2;
                        this.O2 = i69;
                        this.R3 = i68;
                        i68 = i69;
                    }
                    int i70 = i68 + 1;
                    this.O2 = i70;
                    this.S3 = i68;
                    if (z) {
                        this.O2 = i68 + 2;
                        this.S4 = i70;
                    }
                } else if (this.f1 != 0) {
                    TLRPC.ChatFull chatFull7 = this.v2;
                    if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || de2.t0(this.F2)) {
                        if (this.B3 < 0 && this.C3 < 0) {
                            if (this.Q4 || this.R4 || this.s6 != null || this.a0 == null) {
                                int i71 = this.O2;
                                this.O2 = i71 + 1;
                                this.C3 = i71;
                            } else {
                                int i72 = this.O2;
                                this.O2 = i72 + 1;
                                this.B3 = i72;
                            }
                        }
                        if (this.a0 == null) {
                            int i73 = this.O2;
                            this.O2 = i73 + 1;
                            this.E3 = i73;
                        }
                        TLRPC.ChatFull chatFull8 = this.v2;
                        if (chatFull8 != null) {
                            if (!TextUtils.isEmpty(chatFull8.about)) {
                                int i74 = this.O2;
                                this.O2 = i74 + 1;
                                this.L3 = i74;
                            }
                            if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                                int i75 = this.O2;
                                this.O2 = i75 + 1;
                                this.J3 = i75;
                            }
                        }
                        if (de2.t0(this.F2)) {
                            int i76 = this.O2;
                            this.O2 = i76 + 1;
                            this.M3 = i76;
                        }
                    }
                    if (this.B3 < 0 && this.C3 < 0) {
                        if (this.Q4 || this.R4 || this.s6 != null || this.a0 == null) {
                            int i77 = this.O2;
                            this.O2 = i77 + 1;
                            this.C3 = i77;
                        } else {
                            int i78 = this.O2;
                            this.O2 = i78 + 1;
                            this.B3 = i78;
                        }
                    }
                    if (this.a0 == null) {
                        if (this.E3 != -1) {
                            int i79 = this.O2;
                            this.O2 = i79 + 1;
                            this.N3 = i79;
                        }
                        int i80 = this.O2;
                        this.O2 = i80 + 1;
                        this.O3 = i80;
                    }
                    int i81 = this.O2;
                    if (i81 > 0) {
                        int i82 = i81 + 1;
                        this.O2 = i82;
                        this.S3 = i81;
                        i81 = i82;
                    }
                    TLRPC.Chat chat = this.F2;
                    if (chat != null && chat.linked_community_id != 0) {
                        this.t4 = i81;
                        this.O2 = i81 + 2;
                        this.u4 = i81 + 1;
                    }
                    if (de2.T(chat)) {
                        TLRPC.Chat chat2 = this.F2;
                        if (!chat2.megagroup) {
                            TLRPC.ChatFull chatFull9 = this.v2;
                            if (chatFull9 != null && (chat2.creator || chatFull9.can_view_participants)) {
                                if (this.a0 == null) {
                                    int i83 = this.O2;
                                    this.O2 = i83 + 1;
                                    this.B4 = i83;
                                }
                                int i84 = this.O2;
                                int i85 = i84 + 1;
                                this.O2 = i85;
                                this.F4 = i84;
                                if (chatFull9.requests_pending > 0) {
                                    int i86 = i84 + 2;
                                    this.O2 = i86;
                                    this.G4 = i85;
                                    i85 = i86;
                                }
                                int i87 = i85 + 1;
                                this.O2 = i87;
                                this.H4 = i85;
                                if (chatFull9.banned_count != 0 || chatFull9.kicked_count != 0) {
                                    this.O2 = i85 + 2;
                                    this.O4 = i87;
                                }
                                if ((chatFull9.can_view_stars_revenue && (ku0.g(this.currentAccount).c(-this.f1).amount > 0 || !ku0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull4 = this.v2) != null && chatFull4.can_view_revenue && ku0.g(this.currentAccount).i(-this.f1) > 0)) {
                                    int i88 = this.O2;
                                    this.O2 = i88 + 1;
                                    this.L4 = i88;
                                }
                                int i89 = this.O2;
                                this.I4 = i89;
                                this.O2 = i89 + 2;
                                this.M4 = i89 + 1;
                            }
                            if (de2.T(this.F2)) {
                                TLRPC.ChatFull chatFull10 = this.v2;
                                if (chatFull10 != null) {
                                    if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                        if (!de2.r0(this.F2) && de2.w(3, this.F2) && this.v2.participants_hidden) {
                                            int i90 = this.O2;
                                            this.E4 = i90;
                                            this.O2 = i90 + 2;
                                            this.P4 = i90 + 1;
                                        }
                                        vt8 vt8Var = this.O;
                                        if (vt8Var != null) {
                                            vt8Var.C1();
                                        }
                                    } else {
                                        if (de2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
                                            int i91 = this.O2;
                                            this.O2 = i91 + 1;
                                            this.E4 = i91;
                                        }
                                        if (this.v2.participants.participants.size() <= 5 || !z) {
                                            if (this.E4 == -1 && this.a0 == null) {
                                                int i92 = this.O2;
                                                this.O2 = i92 + 1;
                                                this.B4 = i92;
                                            }
                                            int i93 = this.O2;
                                            this.C4 = i93;
                                            int size2 = this.v2.participants.participants.size() + i93;
                                            this.D4 = size2;
                                            this.O2 = size2 + 1;
                                            this.P4 = size2;
                                            arrayList2.addAll(this.v2.participants.participants);
                                            ArrayList arrayList4 = this.D2;
                                            if (arrayList4 != null) {
                                                arrayList3.addAll(arrayList4);
                                            }
                                            vt8 vt8Var2 = this.O;
                                            if (vt8Var2 != null) {
                                                vt8Var2.h1(null, null);
                                            }
                                        } else {
                                            if (this.E4 != -1) {
                                                int i94 = this.O2;
                                                this.O2 = i94 + 1;
                                                this.P4 = i94;
                                            }
                                            vt8 vt8Var3 = this.O;
                                            if (vt8Var3 != null) {
                                                vt8Var3.h1(this.D2, this.v2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                    if (!de2.r0(this.F2) && de2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                        int i95 = this.O2;
                                        this.E4 = i95;
                                        this.O2 = i95 + 2;
                                        this.P4 = i95 + 1;
                                    }
                                    vt8 vt8Var4 = this.O;
                                    if (vt8Var4 != null) {
                                        vt8Var4.C1();
                                    }
                                } else {
                                    if (!de2.r0(this.F2) && de2.w(3, this.F2) && this.v2.participants_count < getMessagesController().Q2) {
                                        int i96 = this.O2;
                                        this.O2 = i96 + 1;
                                        this.E4 = i96;
                                    }
                                    int size3 = this.v2.participants.participants.size();
                                    if ((size3 <= 5 || !z || this.b5 == 1) && this.b5 != 2) {
                                        if (this.E4 == -1 && this.a0 == null) {
                                            int i97 = this.O2;
                                            this.O2 = i97 + 1;
                                            this.B4 = i97;
                                        }
                                        int i98 = this.O2;
                                        this.C4 = i98;
                                        int i99 = i98 + size3;
                                        this.D4 = i99;
                                        this.O2 = i99 + 1;
                                        this.P4 = i99;
                                        arrayList2.addAll(this.v2.participants.participants);
                                        ArrayList arrayList5 = this.D2;
                                        if (arrayList5 != null) {
                                            arrayList3.addAll(arrayList5);
                                        }
                                        this.b5 = (byte) 1;
                                        vt8 vt8Var5 = this.O;
                                        if (vt8Var5 != null) {
                                            vt8Var5.h1(null, null);
                                        }
                                    } else {
                                        if (this.E4 != -1) {
                                            int i100 = this.O2;
                                            this.O2 = i100 + 1;
                                            this.P4 = i100;
                                        }
                                        if (this.O != null) {
                                            if (!this.D2.isEmpty()) {
                                                this.b5 = (byte) 2;
                                            }
                                            this.O.h1(this.D2, this.v2);
                                        }
                                    }
                                }
                                if (this.V4 == -1) {
                                    TLRPC.Chat chat3 = this.F2;
                                    if (chat3.left && !chat3.kicked) {
                                        long j3 = ye7.x1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            pr8 pr8Var2 = this.a0;
                                            if (pr8Var2 == null || !pr8Var2.f()) {
                                                int i101 = this.O2;
                                                this.U4 = i101;
                                                this.O2 = i101 + 2;
                                                this.V4 = i101 + 1;
                                            }
                                            if (z) {
                                                int i102 = this.O2;
                                                this.O2 = i102 + 1;
                                                this.S4 = i102;
                                            }
                                            if (this.S4 == -1) {
                                                int i103 = this.O2;
                                                this.O2 = i103 + 1;
                                                this.D3 = i103;
                                            }
                                            if (this.actionBar != null) {
                                                i3 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : i);
                                            } else {
                                                i3 = i;
                                            }
                                            if (this.a != null && i2 <= this.O2) {
                                                i5 = this.F0;
                                                if (i5 != 0) {
                                                }
                                                i4 = i;
                                                os8Var = this.a;
                                                if (os8Var != null) {
                                                    os8Var.setTranslateSelectorPosition(this.P3);
                                                }
                                                pr8Var = this.a0;
                                                if (pr8Var != null) {
                                                    pr8Var.o(7, z2);
                                                }
                                                jx8Var = this.c0;
                                                if (jx8Var != null) {
                                                    TLRPC.UserFull userFull15 = this.w2;
                                                    if (userFull15 != null) {
                                                        jx8Var.setMusicDocument(userFull15.saved_music);
                                                    }
                                                    this.c0.setVisibility(this.Q4 ? i4 : 8);
                                                    if (this.R4) {
                                                        this.d0.setBalance(this.w2.wallet_card.balance);
                                                    }
                                                    yu8 yu8Var = this.d0;
                                                    if (!this.R4) {
                                                        i4 = 8;
                                                    }
                                                    yu8Var.setVisibility(i4);
                                                    this.c0.invalidate();
                                                    this.d0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.D0 = i4;
                                            os8Var = this.a;
                                            if (os8Var != null) {
                                            }
                                            pr8Var = this.a0;
                                            if (pr8Var != null) {
                                            }
                                            jx8Var = this.c0;
                                            if (jx8Var != null) {
                                            }
                                        }
                                    }
                                }
                            }
                            z2 = 0;
                            if (z) {
                            }
                            if (this.S4 == -1) {
                            }
                            if (this.actionBar != null) {
                            }
                            if (this.a != null) {
                                i5 = this.F0;
                                if (i5 != 0) {
                                }
                                i4 = i;
                                os8Var = this.a;
                                if (os8Var != null) {
                                }
                                pr8Var = this.a0;
                                if (pr8Var != null) {
                                }
                                jx8Var = this.c0;
                                if (jx8Var != null) {
                                }
                            }
                            i4 = i;
                            this.D0 = i4;
                            os8Var = this.a;
                            if (os8Var != null) {
                            }
                            pr8Var = this.a0;
                            if (pr8Var != null) {
                            }
                            jx8Var = this.c0;
                            if (jx8Var != null) {
                            }
                        }
                    }
                    TLRPC.ChatFull chatFull11 = this.v2;
                    if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (ku0.g(this.currentAccount).c(-this.f1).amount > 0 || !ku0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull = this.v2) != null && chatFull.can_view_revenue && ku0.g(this.currentAccount).i(-this.f1) > 0)) {
                        int i104 = this.O2;
                        this.L4 = i104;
                        this.O2 = i104 + 2;
                        this.M4 = i104 + 1;
                    }
                    if (de2.T(this.F2)) {
                    }
                    z2 = 0;
                    if (z) {
                    }
                    if (this.S4 == -1) {
                    }
                    if (this.actionBar != null) {
                    }
                    if (this.a != null) {
                    }
                    i4 = i;
                    this.D0 = i4;
                    os8Var = this.a;
                    if (os8Var != null) {
                    }
                    pr8Var = this.a0;
                    if (pr8Var != null) {
                    }
                    jx8Var = this.c0;
                    if (jx8Var != null) {
                    }
                }
            }
            z2 = i;
            if (this.S4 == -1) {
            }
            if (this.actionBar != null) {
            }
            if (this.a != null) {
            }
            i4 = i;
            this.D0 = i4;
            os8Var = this.a;
            if (os8Var != null) {
            }
            pr8Var = this.a0;
            if (pr8Var != null) {
            }
            jx8Var = this.c0;
            if (jx8Var != null) {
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
        z2 = i;
        if (this.S4 == -1) {
        }
        if (this.actionBar != null) {
        }
        if (this.a != null) {
        }
        i4 = i;
        this.D0 = i4;
        os8Var = this.a;
        if (os8Var != null) {
        }
        pr8Var = this.a0;
        if (pr8Var != null) {
        }
        jx8Var = this.c0;
        if (jx8Var != null) {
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
            v0 = brb.v0(brb.w8, this.A0);
        } else if (this.c6 || this.L5 > 0.5f) {
            v0 = brb.v0(brb.d6, this.A0);
        } else {
            oe7 oe7Var = this.s6;
            v0 = oe7Var != null ? oe7Var.d(brb.I.o()) : brb.v0(brb.s8, this.A0);
        }
        return co2.h(v0) > 0.699999988079071d;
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
        vt8 vt8Var;
        ys8 ys8Var = this.o0;
        Rect rect = this.M2;
        if (ys8Var != null && ys8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.S4 != -1 && (vt8Var = this.O) != null) {
            if (vt8Var.u0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    vt8 vt8Var2 = this.O;
                    return vt8Var2.getSelectedTab() == vt8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // el6
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final l53 j2() {
        l53 l53Var = this.K;
        if (l53Var != null) {
            return l53Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(brb.v0(brb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
        l53 l53Var2 = new l53(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = l53Var2;
        return l53Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j3(float f, float f2, int i, View view) {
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
        if (i == this.M3 || i == this.W2) {
            if (this.e1 == 0) {
                if (this.f1 != 0 && (N0 = getMessagesController().N0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || de2.t0(N0))) {
                    K = de2.K(N0, false);
                    b = fh3.b(K, N0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
            K = nec.p(Y1);
            if (Y1 != null && K != null) {
                b = fh3.b(K, Y1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.f1));
                    if (de2.t0(N02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().N2);
                        sb2.append("/");
                        sb2.append(de2.K(N02, false));
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().N2);
                        sb3.append("/c/");
                        sb3.append(N02.id);
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    jt8 jt8Var = new jt8(this, getParentActivity(), sb, sb);
                    showDialog(jt8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new dq8(this, b, jt8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!T1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new un7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        d41.b0(this).i(nd6.M0(2131743288, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.I3) {
            byte b3 = 2;
            if (i == this.H3 || i == this.U2) {
                if (!T1(i, view3)) {
                    TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(this.e1));
                    if (Y12 != null && (str = Y12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        if (i == this.H3 && Y12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = Y12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new dq8(this, str5, Y12, b3)), getClassGuid());
                            return true;
                        }
                        bw5 I = bw5.I(this, view3);
                        I.X(this.a.X0(view3, false));
                        I.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                I.b(R.drawable.msg_calls, nd6.M0(2131752549, null), new sr8(this, Y12, b2), false);
                                if (this.w2.video_calls_available) {
                                    I.b(R.drawable.msg_videocall, nd6.M0(2131743231, null), new sr8(this, Y12, b3), false);
                                }
                            }
                            if (!this.l5) {
                                I.b(R.drawable.msg_calls_regular, nd6.M0(2131752583, null), new sr8(this, Y12, (byte) 3), false);
                            }
                        }
                        I.b(R.drawable.msg_copy, nd6.M0(2131751700, null), new sr8(this, Y12, (byte) 4), false);
                        if (this.l5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.M0(2131754211, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new bbc(hm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new kp4(brb.I6, this.A0), indexOf, i2, 33);
                            }
                            I.j();
                            byte b4 = 13;
                            I.o(13, hm.L(200.0f), spannableStringBuilder);
                            if (I.A() instanceof TextView) {
                                TextView textView = (TextView) I.A();
                                int i3 = brb.I5;
                                asb.R(textView, brb.Y(brb.v0(i3, this.A0), 0, 6), null, asb.M(i3), this.A0);
                                textView.setOnClickListener(new x10(b4));
                            }
                        }
                        I.a0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.L3 || i == this.K3 || i == this.J3 || i == this.X2) {
                if (i != this.X2 || ((userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about))) {
                    if (!T1(i, view3)) {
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
                            boolean r = ye7.t1(this.currentAccount).j4.r();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String H0 = s6c.H0();
                            ru ruVar = new ru(this, view3, str6, i, zArr, strArr, H0);
                            if (zArr[0]) {
                                jue.b(str6, new mw1(this, strArr, zArr, H0, r, ruVar), new ez7(ruVar, (byte) 20), false);
                                return true;
                            }
                            ruVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.P3 || i == this.Q3) && getParentActivity() != null && (userFull2 = this.w2) != null) {
                if (i != this.P3) {
                    if (i == this.Q3 && !T1(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.w2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                            c0Var.U = new Path();
                            c0Var.setFitItems(true);
                            r7.c(false, false, c0Var, R.drawable.msg_copy, nd6.M0(2131751700, null), false, this.A0).setOnClickListener(new jg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            m8 m8Var = new m8(c0Var, -2, -2);
                            m8Var.e = true;
                            m8Var.c = (short) 220;
                            m8Var.setOutsideTouchable(true);
                            m8Var.setClippingEnabled(true);
                            m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            m8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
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
                            if (hm.O1()) {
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
                    str2 = aw7.k0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    r7.c(false, false, c0Var2, R.drawable.msg_copy, nd6.M0(2131751700, null), false, this.A0).setOnClickListener(new jg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    m8 m8Var2 = new m8(c0Var2, -2, -2);
                    m8Var2.e = true;
                    m8Var2.c = (short) 220;
                    m8Var2.setOutsideTouchable(true);
                    m8Var2.setClippingEnabled(true);
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    m8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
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
                    if (hm.O1() && (view2 = this.parentLayout.getView()) != null) {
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

    public final void j4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.U0.getSearchContainer().setVisibility(z ? 0 : 8);
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.setActive(!z);
        }
        this.actionBar.D(z);
        this.Y.setVisibility(i);
        at8 at8Var = this.v0;
        if (at8Var != null) {
            at8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        moa moaVar = this.T0;
        if (moaVar != null) {
            moaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        at8 at8Var2 = this.v0;
        if (at8Var2 != null) {
            at8Var2.setAlpha(1.0f);
        }
        ww8 ww8Var2 = this.w0;
        if (ww8Var2 != null) {
            ww8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        this.r.setAlpha(this.c6 ? 0.0f : 1.0f);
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

    public final float k2(int i) {
        View subtitleTextView;
        yoa yoaVar;
        j02 j02Var = this.r5;
        if (j02Var == null || (j02Var instanceof zv1) || j02Var.p() == null) {
            return 1.0f;
        }
        i92 p = this.r5.p();
        if (i == 0) {
            subtitleTextView = p.getTitleTextView();
            yoaVar = this.f;
        } else {
            subtitleTextView = p.getSubtitleTextView();
            yoaVar = this.r;
        }
        float textSize = yoaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof yoa) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((yoa) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void k3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            l3(E1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0));
        } else {
            this.f2 = this.l6;
            this.h2 = this.m6;
        }
    }

    public final void k4() {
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

    public final float l2(float f, int i, View view) {
        float left;
        int paddingLeft;
        j02 j02Var = this.r5;
        if (j02Var != null && !(j02Var instanceof zv1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            i92 p = this.r5.p();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.r5).getActionBar();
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
                bl3 bl3Var = this.q5;
                View C = (bl3Var == null || bl3Var.getFragmentView() == null) ? this.r5.C() : this.q5.getFragmentView();
                RectF rectF = this.q6;
                if (amc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (amc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void l3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - e2()) / ((this.a.getMeasuredWidth() - f2) - f2())));
        float N = ((hm.N(8.0f) + (hm.L(42.0f) * ((this.Q1 >= ((float) e2()) || max >= 0.33f) ? hm.R1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : b10.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (mk9.v(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? hm.m : 0) - (hm.p * 21.0f))));
        this.f2 = (hm.L(7.0f) * f) + hm.L(1.3f) + N;
        this.h2 = (((float) Math.floor(hm.p * 11.0f)) * f) + N + hm.L(24.0f);
    }

    public final void l4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? hm.m : 0.0f;
        int L = hm.L(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + L;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - L;
        at8 at8Var = this.v0;
        if (at8Var != null) {
            float z2 = bq1.z(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z3 = Math.abs(right - at8Var.g0) > 0.1f || Math.abs(menuPillLeft - at8Var.h0) > 0.1f || Math.abs(z2 - at8Var.i0) > 0.1f;
            at8Var.g0 = right;
            at8Var.h0 = menuPillLeft;
            if (z) {
                at8Var.n0.e(true, menuPillLeft);
            }
            at8Var.i0 = z2;
            if (z3) {
                at8Var.invalidate();
            }
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            float z4 = bq1.z(this.actionBar.getHeight(), f, 2.0f, f);
            int f2 = f2();
            boolean z5 = Math.abs(right - ww8Var.r) > 0.1f || Math.abs(menuPillLeft - ww8Var.s) > 0.1f || Math.abs(z4 - ww8Var.w) > 0.1f;
            ww8Var.r = right;
            ww8Var.s = menuPillLeft;
            if (z) {
                ww8Var.E.e(true, menuPillLeft);
            }
            ww8Var.w = z4;
            ww8Var.y = f2 + z4;
            if (z5) {
                ww8Var.invalidate();
            }
        }
    }

    public final float m2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * hm.L(22.0f);
    }

    public final void m3() {
        os8 os8Var = this.a;
        if (os8Var == null || this.c == null || os8Var.getChildCount() <= 0 || this.y6) {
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
            this.w6 = i2;
            int top = view.getTop();
            this.x6 = top;
            if (this.w6 == 0 && !this.p2 && top > e2()) {
                this.x6 = e2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void m4() {
        try {
            tb tbVar = this.U;
            if (tbVar != null && (tbVar.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(co2.p(brb.v0(brb.d6, this.A0), 100));
            }
            float f = this.b6;
            Drawable drawable = this.E;
            int[] iArr = this.d7;
            if (drawable != null) {
                int R0 = hm.R0(f, 1.0f, brb.v0(brb.qi, this.A0), brb.v0(brb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (R0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(R0, mode));
                }
                iArr[6] = R0;
            }
            Drawable drawable2 = this.Z6;
            if (drawable2 != null) {
                int v0 = brb.v0(brb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.a7;
            if (drawable3 != null) {
                int v02 = brb.v0(brb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.b7;
            if (drawable4 != null) {
                int v03 = brb.v0(brb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            do2 do2Var = this.c7;
            if (do2Var != null) {
                do2Var.y = brb.v0(brb.nk, this.A0);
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
            fd4.g(e, true);
        }
    }

    public final int n2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !de2.c0(getMessagesController().N0(Long.valueOf(this.f1)))) {
            return hm.L(50.0f);
        }
        return hm.L(P2() ? 24.0f : 38.0f);
    }

    public final void n3(boolean z) {
        int i = this.S4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            x66 x66Var = new x66(getParentActivity(), 2, 0.6f);
            x66Var.a = this.S4;
            x66Var.p = -this.a.getPaddingTop();
            this.c.v0(x66Var);
        }
    }

    public final void n4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        hm.T3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && de2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.w5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.J1 == 0;
    }

    public final l53 o2() {
        l53 l53Var = this.J;
        if (l53Var != null) {
            return l53Var;
        }
        this.y = brb.Q1.getConstantState().newDrawable().mutate();
        this.I = brb.R1.getConstantState().newDrawable().mutate();
        oe7 oe7Var = this.s6;
        if (oe7Var != null) {
            boolean o = oe7Var.o(brb.I.o());
            oe7 oe7Var2 = this.s6;
            int a = brb.a(0.1f, brb.I.o() ? -0.1f : -0.08f, o ? oe7Var2.k() : oe7Var2.i());
            Drawable drawable = this.y;
            int R0 = hm.R0(this.b6, 1.0f, a, brb.v0(brb.Fj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(R0, mode);
            this.I.setColorFilter(hm.R0(this.b6, 1.0f, -1, brb.v0(brb.d6, this.A0)), mode);
        }
        l53 l53Var2 = new l53(new go2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = l53Var2;
        return l53Var2;
    }

    public final ValueAnimator o3(final boolean z) {
        if (z) {
            hm.V2(getParentActivity(), this.classGuid);
            hm.g3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V1, z ? 0.0f : 1.0f);
        final float f = this.Q1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        Q2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.D(this.V1 > 0.5f);
        int i = this.V1 > 0.5f ? 0 : 8;
        moa moaVar = this.T0;
        if (moaVar != null) {
            moaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ns8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.e7;
                ProfileActivity.this.K2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new mt8(this, z, b));
        if (!z) {
            this.d5 = true;
            m3();
            hm.U2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(r53.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void o4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float E1 = E1();
        this.i6 = E1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        K1();
        t49 t49Var = this.s;
        if (t49Var == null || t49Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) + this.Q1) + this.U1) - hm.L(29.5f));
            z2 = E1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!de2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    t49 t49Var2 = this.s;
                    if (z2) {
                        t49Var2.setTag(null);
                    } else {
                        t49Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new bt8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        at8 at8Var = this.v0;
        if (at8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - hm.L(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? hm.m : 0;
            at8Var.j0 = measuredWidth;
            at8Var.l0 = z2;
            at8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            at8Var.invalidate();
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0) + this.Q1 + this.U1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        wja wjaVar;
        if (super.onBackPressed(z)) {
            vt8 vt8Var = this.O;
            if (vt8Var == null || (wjaVar = vt8Var.L0) == null || !wjaVar.o0) {
                if (this.S4 == -1 || vt8Var == null || !vt8Var.F1) {
                    return this.actionBar.isEnabled();
                }
                if (z) {
                    vt8Var.E(true);
                }
            } else if (z) {
                I3();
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
        this.z6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        q4();
        this.z6 = true;
        O1();
        if (!this.J0 || this.w5 || (view = this.fragmentView) == null) {
            return;
        }
        this.w5 = true;
        this.d5 = true;
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.onConfigurationChanged(configuration);
        }
        q2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - e2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((yoa) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0875  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        r7 r7Var;
        cv8 cv8Var;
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
        bl3 bl3Var;
        sj3 sj3Var;
        if (!this.J0) {
            i4();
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
                this.q5 = null;
                qm5 qm5Var = this.parentLayout;
                if (qm5Var != null && qm5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof j02) {
                        this.r5 = (j02) obj2;
                    }
                    if (obj2 instanceof fl6) {
                        obj2 = ((fl6) obj2).M;
                    }
                    if ((obj2 instanceof bl3) && (sj3Var = (bl3Var = (bl3) obj2).H3) != null) {
                        zj3 zj3Var = sj3Var.a;
                        if (um8.A(zj3Var)) {
                            this.q5 = bl3Var;
                            this.r5 = zj3Var;
                        }
                    }
                }
                Object obj3 = this.r5;
                if (obj3 == null || ((org.telegram.ui.ActionBar.e) obj3).getActionBar() == null) {
                    aVar = null;
                } else {
                    aVar = ((org.telegram.ui.ActionBar.e) this.r5).getActionBar();
                    aVar.setSkipDrawChild(true);
                }
                j02 j02Var = this.r5;
                byte b = 0;
                boolean z3 = (j02Var instanceof zv1) && ((zv1) j02Var).e != null;
                if (j02Var != null) {
                    ImageView imageView5 = this.j0;
                    if (imageView5 != null) {
                        if (!(j02Var instanceof zv1) || (chat = ((zv1) j02Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.j0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.j0.setVisibility(0);
                        }
                    }
                    if (this.m0 != null) {
                        j02 j02Var2 = this.r5;
                        if ((j02Var2 instanceof zv1) && de2.p0(((zv1) j02Var2).e)) {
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
                    k4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.J1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.p6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    r7Var = null;
                    layoutParams.rightMargin = (int) ((hm.p * (-21.0f)) + hm.L(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((hm.p * 21.0f) + (hm.q.x - hm.L(117.0f)));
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
                        this.S1 = e2();
                    } else {
                        str = "avatarAnimationProgress";
                        j2 = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((hm.q.x - hm.L(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    t49 t49Var = this.s;
                    if (t49Var != null && t49Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.ALPHA, f));
                    }
                    at8 at8Var = this.v0;
                    if (at8Var != null && this.J1 == 2) {
                        at8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<at8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = Z1(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.H(1090519039, false);
                        vu8 vu8Var = this.K6;
                        if (vu8Var != null) {
                            vu8Var.a(603979775);
                        }
                        mu8 mu8Var = this.N;
                        mu8Var.F = true;
                        mu8Var.setVisibility(0);
                    }
                    byte b2 = this.J1;
                    nt1 nt1Var = this.f;
                    if (b2 == 2) {
                        nt1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<nt1, Float>) View.ALPHA, f));
                    } else {
                        nt1Var.setAlpha(f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        at8 at8Var2 = this.v0;
                        if (a > j2) {
                            at8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<at8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            at8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    ww8 ww8Var = this.w0;
                    if (ww8Var != null) {
                        ww8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<ww8, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<moa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<moa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<moa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    xs8 xs8Var = this.f0;
                    if (xs8Var != null) {
                        xs8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, wt8.h0, 0.0f));
                    }
                    j02 j02Var3 = this.r5;
                    if (j02Var3 != null) {
                        i92 p = j02Var3.p();
                        if (p != null) {
                            e92 e92Var = p.e;
                            bl3 bl3Var2 = this.q5;
                            View C = (bl3Var2 == null || bl3Var2.getFragmentView() == null) ? this.r5.C() : this.q5.getFragmentView();
                            RectF rectF = this.q6;
                            this.p6 = amc.c(e92Var, C, rectF) ? rectF.left : 0.0f;
                            if (p.getSubtitleTextView() instanceof yoa) {
                            }
                        }
                        if (!p.T[0] && !t2(p)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = p.getSubtitleTextView();
                        this.f5 = subtitleTextView;
                        this.g5 = ((this.r5 instanceof zv1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.f5.getPaddingLeft();
                        this.Z.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<zs8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        zs8 zs8Var = this.r;
                        if (b3 == 2) {
                            zs8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<zs8, Float>) View.ALPHA, 1.0f));
                        } else {
                            zs8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    r7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    t49 t49Var2 = this.s;
                    if (t49Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(t49Var2, (Property<t49, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<t49, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<nt1, Float>) View.ALPHA, 0.0f));
                    }
                    at8 at8Var3 = this.v0;
                    if (at8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(at8Var3, (Property<at8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(at8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    ww8 ww8Var2 = this.w0;
                    if (ww8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ww8Var2, (Property<ww8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<moa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<moa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<moa, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    xs8 xs8Var2 = this.f0;
                    if (xs8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(xs8Var2, wt8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof zv1) {
                        zv1 zv1Var = (zv1) eVar;
                        qr1 qr1Var = zv1Var.p1;
                        hm.K(qr1Var, new bd8(this, qr1Var, zv1Var, (byte) 7));
                        View subtitleTextView2 = qr1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof yoa) && ((yoa) subtitleTextView2).getLeftDrawable() != null) || qr1Var.T[0] || t2(qr1Var)) {
                            this.f5 = qr1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<zs8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            cv8Var = this.L6;
                            if (cv8Var != null) {
                                cv8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(r53.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<zs8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        cv8Var = this.L6;
                        if (cv8Var != null) {
                        }
                    } else {
                        j02 j02Var4 = this.r5;
                        if (j02Var4 != null && j02Var4.p() != null) {
                            i92 p2 = this.r5.p();
                            hm.K(p2, new lr8(this, p2, (byte) 6));
                            if (t2(p2)) {
                                View subtitleTextView3 = p2.getSubtitleTextView();
                                this.f5 = subtitleTextView3;
                                this.g5 = ((this.r5 instanceof zv1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.f5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<zs8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                cv8Var = this.L6;
                                if (cv8Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        cv8Var = this.L6;
                        if (cv8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ds8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.P0 == null || (obj = this.r5) == null || (r6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().F) == null || (j = r6Var.j(32)) == null || j.getVisibility() != 0) {
                    r7Var2 = r7Var;
                } else {
                    j.setAlpha(0.0f);
                    if (z) {
                        this.P0.setVisibility(0);
                    }
                    this.P0.setTag(j);
                    r7Var2 = j;
                }
                animatorSet.addListener(new ac2((Object) this, (Object) aVar, (View) r7Var2, (Object) runnable, (byte) 3));
                animatorSet.setInterpolator(this.J1 == 2 ? r53.f : new DecelerateInterpolator());
                hm.d3(new au(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        os8 os8Var = this.a;
        if (os8Var != null) {
            os8Var.j1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x046e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        long e;
        rla rlaVar;
        lu8 lu8Var;
        this.e1 = this.arguments.getLong("user_id", 0L);
        this.f1 = this.arguments.getLong("chat_id", 0L);
        this.g1 = this.arguments.getLong("topic_id", 0L);
        this.h1 = this.arguments.getBoolean("saved", false);
        this.r1 = this.arguments.getBoolean("similar", false);
        this.q1 = this.g1 != 0;
        this.E1 = this.arguments.getLong("ban_chat_id", 0L);
        this.j5 = this.arguments.getInt("report_reaction_message_id", 0);
        this.k5 = this.arguments.getLong("report_reaction_from_dialog_id", 0L);
        this.m5 = this.arguments.getBoolean("show_add_to_contacts", true);
        this.n5 = o98.h(this.arguments.getString("vcard_phone"), false);
        this.o5 = this.arguments.getString("vcard_first_name");
        this.p5 = this.arguments.getString("vcard_last_name");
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
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                this.F2 = N0;
                if (N0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.c(new lr8(this, countDownLatch, (byte) 7));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().b4(this.F2, true);
                    }
                }
                h44 h44Var = this.Y1;
                if (h44Var != null) {
                    h44Var.i();
                }
                if (this.F2.megagroup) {
                    b2(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, op7.T);
                getNotificationCenter().b(this, op7.g1);
                getNotificationCenter().b(this, op7.v2);
                getNotificationCenter().b(this, op7.b1);
                getNotificationCenter().b(this, op7.q3);
                op7.e().b(this, op7.E5);
                this.D2 = new ArrayList();
                f4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().O0(this.f1);
                }
                if (de2.T(this.F2)) {
                    getMessagesController().f3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                S3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                rlaVar = this.R;
                if (rlaVar != null) {
                    rlaVar.b(this);
                    this.R = null;
                    rlaVar = null;
                }
                if (rlaVar == null) {
                }
                rlaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, op7.s);
                getNotificationCenter().b(this, op7.u);
                getNotificationCenter().b(this, op7.t5);
                getNotificationCenter().b(this, op7.D1);
                getNotificationCenter().b(this, op7.c0);
                getNotificationCenter().b(this, op7.y5);
                getNotificationCenter().b(this, op7.I5);
                getNotificationCenter().b(this, op7.j3);
                getNotificationCenter().b(this, op7.i5);
                getNotificationCenter().b(this, op7.z3);
                getNotificationCenter().b(this, op7.D3);
                getNotificationCenter().b(this, op7.b4);
                if (r2()) {
                }
                getNotificationCenter().b(this, op7.E3);
                getNotificationCenter().b(this, op7.y1);
                getNotificationCenter().b(this, op7.g3);
                getNotificationCenter().b(this, op7.H3);
                getNotificationCenter().b(this, op7.X3);
                getNotificationCenter().b(this, op7.Y3);
                op7.e().b(this, op7.l4);
                i4();
                lu8Var = this.d;
                if (lu8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new bs8(this, (byte) 5));
                }
                setBulletinDelegate(new s20(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().S0(null);
                }
                q3();
                this.S6 = !this.J0 ? hm.L(72.0f) : 0;
                this.T6 = this.J0 ? hm.L(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().b1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        h44 h44Var2 = this.Y1;
        if (h44Var2 != null) {
            h44Var2.i();
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
        if (Y1 != null) {
            getNotificationCenter().b(this, op7.N);
            getNotificationCenter().b(this, op7.s1);
            getNotificationCenter().b(this, op7.a0);
            getNotificationCenter().b(this, op7.Y);
            getNotificationCenter().b(this, op7.g0);
            getNotificationCenter().b(this, op7.D0);
            getNotificationCenter().b(this, op7.E0);
            getNotificationCenter().b(this, op7.k0);
            op7.e().b(this, op7.A4);
            this.k1 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            if (Y1.bot) {
                this.s2 = true;
                iu6 mediaDataController = getMediaDataController();
                long j2 = Y1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Z1(this.e1);
            getMessagesController().g3(getMessagesController().Y1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (nec.D(Y1)) {
                up5 up5Var = new up5(0, true, true);
                this.r0 = up5Var;
                up5Var.I = true;
                up5Var.a = this;
                up5Var.b = this;
                getMediaDataController().z();
                getMessagesController().m3();
                getMessagesController().p3(this.classGuid, getUserConfig().f(), true);
            }
            this.h5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            rlaVar = this.R;
            if (rlaVar != null && rlaVar.s != this.g1) {
                rlaVar.b(this);
                this.R = null;
                rlaVar = null;
            }
            if (rlaVar == null) {
                rlaVar = new rla(this);
                this.R = rlaVar;
            }
            rlaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, op7.s);
            getNotificationCenter().b(this, op7.u);
            getNotificationCenter().b(this, op7.t5);
            getNotificationCenter().b(this, op7.D1);
            getNotificationCenter().b(this, op7.c0);
            getNotificationCenter().b(this, op7.y5);
            getNotificationCenter().b(this, op7.I5);
            getNotificationCenter().b(this, op7.j3);
            getNotificationCenter().b(this, op7.i5);
            getNotificationCenter().b(this, op7.z3);
            getNotificationCenter().b(this, op7.D3);
            getNotificationCenter().b(this, op7.b4);
            if (r2()) {
                nc D0 = getMessagesController().D0();
                D0.g();
                D0.h();
            }
            getNotificationCenter().b(this, op7.E3);
            getNotificationCenter().b(this, op7.y1);
            getNotificationCenter().b(this, op7.g3);
            getNotificationCenter().b(this, op7.H3);
            getNotificationCenter().b(this, op7.X3);
            getNotificationCenter().b(this, op7.Y3);
            op7.e().b(this, op7.l4);
            i4();
            lu8Var = this.d;
            if (lu8Var != null) {
                lu8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && nec.D(getMessagesController().Y1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new bs8(this, (byte) 5));
            }
            setBulletinDelegate(new s20(this, (byte) 17));
            if (this.e1 != 0 && nec.D(getMessagesController().Y1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().S0(null);
            }
            q3();
            this.S6 = !this.J0 ? hm.L(72.0f) : 0;
            this.T6 = this.J0 ? hm.L(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.L0();
        }
        rla rlaVar = this.R;
        if (rlaVar != null) {
            rlaVar.b(this);
        }
        rla rlaVar2 = this.R;
        if (rlaVar2 != null) {
            rlaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.s);
        getNotificationCenter().n(this, op7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, op7.t5);
        getNotificationCenter().n(this, op7.D1);
        getNotificationCenter().n(this, op7.c0);
        getNotificationCenter().n(this, op7.y5);
        getNotificationCenter().n(this, op7.I5);
        getNotificationCenter().n(this, op7.j3);
        getNotificationCenter().n(this, op7.i5);
        getNotificationCenter().n(this, op7.z3);
        getNotificationCenter().n(this, op7.D3);
        getNotificationCenter().n(this, op7.b4);
        getNotificationCenter().n(this, op7.E3);
        getNotificationCenter().n(this, op7.y1);
        getNotificationCenter().n(this, op7.g3);
        getNotificationCenter().n(this, op7.H3);
        getNotificationCenter().n(this, op7.X3);
        getNotificationCenter().n(this, op7.Y3);
        op7.e().n(this, op7.l4);
        ys8 ys8Var = this.o0;
        if (ys8Var != null) {
            ys8Var.K();
        }
        lv8 lv8Var = this.n0;
        if (lv8Var != null) {
            lv8Var.c();
        }
        this.k6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, op7.s1);
            getNotificationCenter().n(this, op7.N);
            getNotificationCenter().n(this, op7.a0);
            getNotificationCenter().n(this, op7.Y);
            getNotificationCenter().n(this, op7.g0);
            getNotificationCenter().n(this, op7.D0);
            getNotificationCenter().n(this, op7.E0);
            getNotificationCenter().n(this, op7.k0);
            op7.e().n(this, op7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            op7.e().n(this, op7.E5);
            getNotificationCenter().n(this, op7.q3);
            getNotificationCenter().n(this, op7.T);
            getNotificationCenter().n(this, op7.g1);
            getNotificationCenter().n(this, op7.v2);
            getNotificationCenter().n(this, op7.b1);
        }
        xs8 xs8Var = this.f0;
        if (xs8Var != null) {
            xs8Var.setImageDrawable(null);
        }
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.c();
        }
        ct8 ct8Var = this.e5;
        if (ct8Var != null) {
            ct8Var.c();
        }
        zu8 zu8Var = this.z2;
        if (zu8Var != null && this.y2) {
            zu8Var.b(true);
            this.z2 = null;
        }
        j71 j71Var = this.I5;
        if (j71Var != null) {
            this.I5 = null;
            hm.c3(j71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        hka hkaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.i();
        }
        h44 h44Var = this.Y1;
        if (h44Var != null) {
            h44Var.g();
        }
        vt8 vt8Var = this.O;
        if (vt8Var == null || (hkaVar = vt8Var.W) == null) {
            return;
        }
        hkaVar.e = false;
        if (hkaVar.c != null) {
            hkaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.j(i, strArr, iArr);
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
                aoc.h(getParentActivity(), null, i);
                return;
            } else {
                aoc.l(this.F2, null, getMessagesController().h1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e1));
        if (Y1 == null) {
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
            aoc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        aoc.m(Y1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User Y1;
        tb tbVar;
        super.onResume();
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.e1 = true;
            gka gkaVar = vt8Var.K;
            if (gkaVar != null) {
                gkaVar.f();
            }
            mla mlaVar = vt8Var.N;
            if (mlaVar != null) {
                mlaVar.f();
            }
            nla nlaVar = vt8Var.M;
            if (nlaVar != null) {
                nlaVar.X(false);
            }
            for (int i = 0; i < vt8Var.n0.length; i++) {
                vt8Var.N(i);
            }
            hka hkaVar = vt8Var.W;
            if (hkaVar != null) {
                hkaVar.e = true;
                if (hkaVar.c != null) {
                    hkaVar.a.onResume();
                }
            }
        }
        q2();
        lu8 lu8Var = this.d;
        if (lu8Var != null) {
            this.c5 = true;
            lu8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.U) != null && tbVar.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.k();
            setParentActivityTitle(nd6.M0(2131745191, null));
        }
        h4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
        }
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            setParentActivityTitle(nt1Var.getText());
        }
        if (this.e1 != 0 && (Y1 = getMessagesController().Y1(Long.valueOf(this.e1))) != null && Y1.photo == null && this.Q1 >= e2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            r3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = e2();
            this.p2 = false;
            this.c.g1(0, e2() - this.a.getPaddingTop());
        }
        h44 h44Var = this.Y1;
        if (h44Var != null) {
            h44Var.a();
        }
        b4();
        Q2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(brb.v0(brb.i6, this.A0));
            J3();
            m4();
            C1();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        eoa eoaVar;
        if (z && (eoaVar = this.simpleActionBar) != null) {
            eoaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        eya eyaVar = this.T;
                        if (eyaVar != null) {
                            eyaVar.setParentExpanded(0.0f);
                        }
                        pr8 pr8Var = this.a0;
                        if (pr8Var != null) {
                            pr8Var.setParentExpanded(0.0f);
                        }
                        t3(0.0f);
                        jx8 jx8Var = this.c0;
                        if (jx8Var != null) {
                            jx8Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    H1();
                    if (this.I1) {
                        M1(true);
                    }
                }
                if (!this.w5) {
                    this.w5 = true;
                    this.d5 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.Y4);
            tb tbVar = this.U;
            if (tbVar != null && tbVar.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        J1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        tb tbVar = this.U;
        if (tbVar == null || tbVar.getVisibility() != 0) {
            return;
        }
        tb tbVar2 = this.U;
        if (z) {
            tbVar2.setAlpha(1.0f - f);
        } else {
            tbVar2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        pr8 pr8Var;
        super.onTransitionAnimationStart(z, z2);
        this.n6 = z;
        if (z && (pr8Var = this.a0) != null) {
            ArrayList arrayList = pr8Var.a;
            if (pr8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mr8 mr8Var = (mr8) arrayList.get(i);
                    q49 q49Var = mr8Var.k;
                    if (q49Var != null) {
                        if (mr8Var.a == 15) {
                            q49Var.H(14);
                        } else {
                            q49Var.H(0);
                        }
                        mr8Var.k.start();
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
                    float[] fArr = this.k6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.k6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.k6[1] = this.Y.getTranslationX();
                    this.k6[2] = this.Y.getTranslationY();
                    pr8 pr8Var2 = this.a0;
                    if (pr8Var2 != null) {
                        this.k6[3] = pr8Var2.getAlpha();
                    }
                    ww8 ww8Var = this.w0;
                    if (ww8Var != null) {
                        float[] fArr2 = this.k6;
                        fArr2[4] = ww8Var.e;
                        fArr2[5] = ww8Var.f;
                    }
                    if (this.K6 != null) {
                        this.k6[6] = r0.getAlpha();
                    }
                    this.k6[7] = this.f.getScaleX();
                    this.k6[8] = this.f.getTranslationY();
                    this.k6[9] = this.r.getTranslationY();
                    this.k6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.k6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.k6[13] = this.r.getTranslationX();
                    ei5 ei5Var = this.M6;
                    if (ei5Var != null) {
                        ei5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.Y4 = getNotificationCenter().p(new int[]{op7.r, op7.s, op7.W, op7.X, op7.E0, op7.u4}, this.Y4, true);
            } else {
                this.Y4 = getNotificationCenter().p(new int[]{op7.r, op7.s, op7.W, op7.X, op7.u4}, this.Y4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.i5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        J1();
    }

    public final boolean p2() {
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

    public final void p4() {
        xia xiaVar;
        wja wjaVar;
        n86 n86Var;
        int v0;
        this.t6.clear();
        xu8 xu8Var = this.d1;
        if (xu8Var != null) {
            xu8Var.a(this.s6, true);
        }
        zs8 zs8Var = this.r;
        if (zs8Var != null) {
            this.r.setTextColor(co2.f(this.l2, B1(zs8Var.getTag() instanceof Integer ? brb.v0(((Integer) this.r.getTag()).intValue(), this.A0) : brb.v0(brb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        vu8 vu8Var = this.K6;
        if (vu8Var != null) {
            vu8Var.a(co2.f(this.l2, brb.p1(0.5f, brb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(co2.f(this.b6, this.s6 != null ? -1 : brb.v0(brb.v8, this.A0), brb.v0(brb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            oe7 oe7Var = this.s6;
            aVar2.H(co2.f(this.b6, oe7Var != null ? 1090519039 : oe7Var != null ? 553648127 : brb.v0(brb.f8, this.A0), brb.v0(brb.z8, this.A0)), false);
        }
        if (this.y != null) {
            oe7 oe7Var2 = this.s6;
            if (oe7Var2 != null) {
                int g = oe7Var2.g();
                boolean o = this.s6.o(brb.I.o());
                oe7 oe7Var3 = this.s6;
                v0 = brb.a(0.1f, brb.I.o() ? -0.1f : -0.08f, co2.f(0.4f, g, o ? oe7Var3.k() : oe7Var3.i()));
            } else {
                v0 = brb.v0(brb.qi, this.A0);
            }
            this.y.setColorFilter(hm.R0(this.b6, 1.0f, v0, brb.v0(brb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(hm.R0(this.b6, 1.0f, this.s6 != null ? -1 : brb.v0(brb.ri, this.A0), brb.v0(brb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        nt1 nt1Var = this.f;
        if (nt1Var != null) {
            nt1Var.setTextColor(co2.f(this.l2, co2.f(this.b6, this.s6 != null ? -1 : brb.v0(brb.mi, this.A0), brb.v0(brb.Fj, this.A0)), -1));
        }
        a80 a80Var = this.a1;
        if (a80Var != null && (n86Var = (n86) a80Var.e) != null) {
            n86Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.s6 == null ? co2.f(this.T1, brb.v0(brb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        jx8 jx8Var = this.c0;
        if (jx8Var != null) {
            jx8Var.setColor(this.s6);
        }
        hm.d0(this.a, new tr8(this, (byte) 3));
        vt8 vt8Var = this.O;
        if (vt8Var != null && (wjaVar = vt8Var.L0) != null) {
            wjaVar.updateColors();
        }
        vt8 vt8Var2 = this.O;
        if (vt8Var2 != null && (xiaVar = vt8Var2.b0) != null) {
            xiaVar.m();
        }
        q4();
        P3();
        at8 at8Var = this.v0;
        if (at8Var != null) {
            at8Var.f(true, true);
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.a();
        }
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        long j = ((mh7) arrayList.get(0)).a;
        Bundle l = ht2.l("scrollToTopOnResume", true);
        if (fh3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (fh3.D(j)) {
            l.putLong("user_id", j);
        } else if (fh3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, bl3Var, null, null)) {
            return false;
        }
        op7 notificationCenter = getNotificationCenter();
        int i3 = op7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new zv1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(haa.g(getMessagesController().Y1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            jaa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final void q2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.o2 = point.x > point.y;
    }

    public final void q3() {
        pr8 pr8Var = this.a0;
        if (pr8Var != null) {
            if (this.s1) {
                pr8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                pr8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                pr8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                pr8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.f1));
                if (!de2.T(N0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = de2.n0(N0);
                pr8 pr8Var2 = this.a0;
                if (n0) {
                    pr8Var2.F = (byte) 3;
                } else if (de2.c0(N0)) {
                    pr8Var2.F = (byte) 4;
                } else {
                    pr8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void q4() {
        if (this.s != null) {
            try {
                int v0 = brb.v0(brb.oi, this.A0);
                int v02 = brb.v0(brb.pi, this.A0);
                int v03 = brb.v0(brb.ni, this.A0);
                if (this.s6 != null && brb.c1(v0)) {
                    v0 = brb.a(0.05f, -0.04f, this.s6.c(false));
                    oe7 oe7Var = this.s6;
                    if (oe7Var != null) {
                        int d = oe7Var.d(brb.I.o());
                        v02 = brb.C(brb.I.o(), brb.v0(brb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                t49 t49Var = this.A6;
                t49 t49Var2 = this.s;
                int[] iArr = this.B6;
                if (t49Var == t49Var2 && iArr[0] == v0 && iArr[1] == v02 && iArr[2] == v03) {
                    return;
                }
                this.A6 = t49Var2;
                iArr[0] = v0;
                iArr[1] = v02;
                iArr[2] = v03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                go2 go2Var = new go2(mutate, brb.h0(hm.L(56.0f), v0, v02), 0, 0);
                int L = hm.L(56.0f);
                int L2 = hm.L(56.0f);
                go2Var.e = L;
                go2Var.f = L2;
                this.s.setBackground(go2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(v03, mode));
            } catch (Exception unused) {
            }
        }
    }

    public final boolean r2() {
        return this.e1 != 0 && getMessagesController().D0().f(this.e1);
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
    public final void r3(float f) {
        int v0;
        boolean z;
        vu8 vu8Var;
        int i;
        int f2;
        ww8 ww8Var;
        xu8 xu8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? hm.m : 0);
            this.m2 = f;
            float S1 = hm.S1(f, this.n2);
            this.l2 = S1;
            J1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(hm.R1((float) Math.ceil(this.b2), 0.0f, S1));
            this.f0.setRoundRadiusForExpand((int) hm.R1(n2(), 0.0f, S1));
            xs8 xs8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            xs8Var.I = S1;
            xs8Var.J = f3;
            xs8Var.H = z2;
            at8 at8Var = this.v0;
            if (at8Var != null) {
                at8Var.setExpandProgress(S1);
            }
            ww8 ww8Var2 = this.w0;
            if (ww8Var2 != null) {
                ww8Var2.setExpandProgress(S1);
            }
            eya eyaVar = this.T;
            if (eyaVar != null) {
                eyaVar.setParentExpanded(S1);
            }
            pr8 pr8Var = this.a0;
            if (pr8Var != null) {
                pr8Var.setParentExpanded(S1);
            }
            t3(S1);
            jx8 jx8Var = this.c0;
            if (jx8Var != null) {
                jx8Var.setParentExpanded(S1);
            }
            moa moaVar = this.U0;
            if (moaVar != null) {
                float f4 = 1.0f - S1;
                moaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                moa moaVar2 = this.U0;
                moaVar2.setClickable(moaVar2.getAlpha() > 0.5f);
            }
            float E1 = E1();
            if (E1 >= 1.0f) {
                this.f0.setAlpha(1.0f);
            }
            if (!this.q2) {
                l3(E1, currentActionBarHeight);
            } else if (this.Q1 >= f2() && this.i2 < 0.33f) {
                k3();
            }
            rw9 rw9Var = this.L;
            if (rw9Var != null) {
                rw9Var.b(co2.f(S1, brb.v0(brb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.s6 != null ? -1 : co2.f(S1, brb.v0(brb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            l53 l53Var = this.J;
            if (l53Var != null) {
                l53Var.a(S1);
            }
            l53 l53Var2 = this.K;
            if (l53Var2 != null) {
                l53Var2.a(S1);
            }
            Q3(S1);
            float f5 = this.e2;
            float f6 = this.g2;
            float N = hm.N(8.0f);
            float N2 = hm.N(this.q2 ? 8.0f : -24.0f);
            float N3 = hm.N(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f8 = currentActionBarHeight;
            float Y1 = (((this.Q1 + f8) - Y1()) - hm.N(30.0f)) - this.f.getBottom();
            float z3 = bq1.z(N3, f5, 2.0f, N + f5);
            float f9 = this.f2;
            float f10 = 1.0f - S1;
            float f11 = f10 * f10;
            float f12 = f10 * 2.0f * S1;
            float f13 = (z3 * f12) + (f5 * f11);
            float f14 = S1 * S1;
            float f15 = (N3 * f14) + f13;
            float z4 = (Y1 * f14) + (bq1.z(Y1, f9, 2.0f, N2 + f9) * f12) + (f9 * f11);
            float N4 = hm.N(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float Y12 = (((this.Q1 + f8) - Y1()) - hm.N(10.0f)) - this.r.getBottom();
            float z5 = bq1.z(N4, f6, 2.0f, N + f6);
            float f16 = this.h2;
            float f17 = (N4 * f14) + (z5 * f12) + (f6 * f11);
            float z6 = (f14 * Y12) + (f12 * bq1.z(Y12, f16, 2.0f, N2 + f16)) + (f11 * f16);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? hm.m : 0)) - (hm.p * 21.0f)))) + hm.L(1.3f);
            float N5 = hm.N(22.7f) + floor;
            this.f.setTranslationX(f15);
            this.f.setTranslationY(Math.max(floor, z4));
            this.r.setTranslationX(h2(f17, Math.min(1.0f, E1) * this.H6));
            this.r.setTranslationY(i2(Math.max(N5, z6)));
            K3();
            d4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                v0 = brb.v0(num.intValue(), this.A0);
                if (num.intValue() == brb.si) {
                    z = true;
                    this.r.setTextColor(co2.f(S1, B1(v0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > f2()) {
                        this.f.setPivotY(hm.U1(S1, 0, r4.getMeasuredHeight()));
                        float f18 = (0.12f * E1) + 1.0f;
                        this.f.setScaleX(hm.R1(f18, 1.38f, S1));
                        this.f.setScaleY(hm.R1(f18, 1.38f, S1));
                    }
                    R2(0, Math.min(1.0f, E1), true);
                    vu8Var = this.K6;
                    if (vu8Var != null) {
                        vu8Var.a(co2.f(this.l2, brb.p1(0.5f, brb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    nt1 nt1Var = this.f;
                    if (this.s6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = co2.f(this.l2, brb.v0(brb.mi, this.A0), -1);
                    }
                    nt1Var.setTextColor(f2);
                    this.actionBar.I(this.s6 == null ? i : co2.f(S1, brb.v0(brb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(S1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) hm.R1(hm.N(100.0f), this.a.getMeasuredWidth() / this.c2, S1);
                    layoutParams.height = (int) hm.R1(hm.N(100.0f), (this.Q1 + f8) / this.c2, S1);
                    X1();
                    this.Y.requestLayout();
                    ww8Var = this.w0;
                    if (ww8Var != null) {
                        ww8Var.setExpandProgress(S1);
                    }
                    N3();
                    xu8Var = this.d1;
                    if (xu8Var == null && xu8Var.L) {
                        xu8Var.invalidate();
                        return;
                    }
                }
            } else {
                v0 = brb.v0(brb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(co2.f(S1, B1(v0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > f2()) {
            }
            R2(0, Math.min(1.0f, E1), true);
            vu8Var = this.K6;
            if (vu8Var != null) {
            }
            nt1 nt1Var2 = this.f;
            if (this.s6 == null) {
            }
            nt1Var2.setTextColor(f2);
            this.actionBar.I(this.s6 == null ? i : co2.f(S1, brb.v0(brb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(S1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) hm.R1(hm.N(100.0f), this.a.getMeasuredWidth() / this.c2, S1);
            layoutParams2.height = (int) hm.R1(hm.N(100.0f), (this.Q1 + f8) / this.c2, S1);
            X1();
            this.Y.requestLayout();
            ww8Var = this.w0;
            if (ww8Var != null) {
            }
            N3();
            xu8Var = this.d1;
            if (xu8Var == null) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.r0;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    public final boolean s2() {
        if (this.F2 != null) {
            return getMessagesController().n2(this.F2);
        }
        ye7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ye7.R2(userFull);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.r0;
        if (up5Var == null || (str = up5Var.f) == null) {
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
        J1();
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(hm.R1(l2(hm.L(2.0f), 2, this.actionBar.getBackButton()), hm.L(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            pr8 pr8Var = this.a0;
            if (pr8Var != null) {
                pr8Var.setParentExpanded(f);
            }
            t3(f);
            jx8 jx8Var = this.c0;
            if (jx8Var != null) {
                jx8Var.setParentExpanded(f);
            }
            eya eyaVar = this.T;
            if (eyaVar != null) {
                eyaVar.setParentExpanded(f);
            }
            K3();
            d4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(hm.L(48.0f) - (hm.L(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (de2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            wqb wqbVar = this.A0;
            int[][] iArr = rc0.L;
            v0 = brb.v0(brb.a7, wqbVar);
        }
        int i = this.h5;
        if (i == 0) {
            i = brb.v0(brb.s8, this.A0);
        }
        this.d1.setBackgroundColor(co2.f(f, co2.p(i, 0), v0));
        tvb tvbVar = this.m0;
        int f2 = co2.f(f, i, v0);
        tvbVar.k = true;
        tvbVar.b.setColor(f2);
        if (this.s6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (de2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            wqb wqbVar2 = this.A0;
            int[][] iArr2 = rc0.L;
            v02 = brb.v0(brb.g8, wqbVar2);
        }
        this.actionBar.I(co2.f(this.T1, brb.v0(brb.v8, this.A0), v02), false);
        int v04 = this.s6 == null ? brb.v0(brb.mi, this.A0) : -1;
        int v05 = brb.v0(brb.A8, this.A0);
        nt1 nt1Var = this.f;
        if (nt1Var != null && this.J1 != 2) {
            nt1Var.setTextColor(co2.f(f, v05, v04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = brb.v0(brb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (de2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            wqb wqbVar3 = this.A0;
            int[][] iArr3 = rc0.L;
            v03 = brb.v0(brb.h8, wqbVar3);
        }
        int v06 = brb.v0(zArr[0] ? brb.pa : brb.B8, this.A0);
        zs8 zs8Var = this.r;
        if (zs8Var != null && this.J1 != 2) {
            zs8Var.setTextColor(co2.f(f, v06, B1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        wqb wqbVar4 = this.A0;
        int[][] iArr4 = rc0.L;
        int v07 = brb.v0(brb.p8[rc0.d(j)], wqbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = rc0.c(j2);
        if (v07 != c) {
            this.q0.g(co2.f(f, c, v07));
            this.f0.invalidate();
        }
        int i2 = this.i5;
        if (i2 != 0) {
            setNavigationBarColor(co2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Q2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        fu8 fu8Var = this.o6;
        if (fu8Var != null) {
            fu8Var.invalidate();
        }
        if (a() > 0) {
            xs8 xs8Var = this.f0;
            if (xs8Var != null) {
                xs8Var.setProgressToStoriesInsets(this.T1);
            }
            at8 at8Var = this.v0;
            if (at8Var != null) {
                at8Var.setProgressToStoriesInsets(this.T1);
            }
            ww8 ww8Var = this.w0;
            if (ww8Var != null) {
                ww8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(qm5 qm5Var) {
        super.setParentLayout(qm5Var);
        h44 h44Var = this.Y1;
        if (h44Var != null) {
            h44Var.g();
            this.Y1 = null;
        }
        if (qm5Var == null || qm5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new h44(qm5Var.getParentActivity().getWindow(), new qr8(this, (byte) 0));
    }

    @Override // oka
    public final boolean t() {
        return this.n6;
    }

    public final boolean t2(i92 i92Var) {
        j02 j02Var = this.r5;
        if (((j02Var instanceof zv1) && !((zv1) j02Var).x4) || !(i92Var.getSubtitleTextView() instanceof yoa)) {
            return false;
        }
        return !TextUtils.equals(((yoa) i92Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void t3(float f) {
        this.U5 = f;
        fv8 fv8Var = this.T5;
        if (fv8Var != null) {
            fv8Var.b(f);
        }
        Z3();
    }

    @Override // el6
    public final void u() {
        this.a.A0(0);
    }

    public final boolean u2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void u3(TLRPC.ChatFull chatFull) {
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
        vt8 vt8Var = this.O;
        if (vt8Var != null) {
            vt8Var.setChatInfo(this.v2);
        }
        ys8 ys8Var = this.o0;
        if (ys8Var != null && !this.q1) {
            ys8Var.setChatInfo(this.v2);
        }
        at8 at8Var = this.v0;
        if (at8Var != null && (chatFull3 = this.v2) != null) {
            at8Var.setStories(chatFull3.stories);
        }
        ww8 ww8Var = this.w0;
        if (ww8Var != null) {
            ww8Var.a();
        }
        xs8 xs8Var = this.f0;
        if (xs8Var != null) {
            xs8Var.setHasStories(P2());
        }
        V1();
        if (this.f1 != 0) {
            boolean z = f21.a;
            boolean z2 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            pr8 pr8Var = this.a0;
            if (pr8Var != null) {
                pr8Var.o(3, z2);
            }
        }
    }

    public final void v2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                te7 te7Var = new te7(this.currentAccount, a());
                this.b0 = te7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = te7Var.c;
                    arrayList.clear();
                    te7Var.b();
                    arrayList.add(0, te7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.z().R0 == this.b0 && MediaController.z().H((s67) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.z().k();
            z = false;
        }
        MediaController.z().R0 = this.b0;
        MediaController.z().S0.clear();
        MediaController.z().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.z().V((s67) this.b0.c.get(0));
        }
        showDialog(new i30(getParentActivity(), this.A0));
    }

    public final void v3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.P6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.P6 = tL_emojiStatusCollectible;
            ei5 ei5Var = this.M6;
            byte b = 1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.O6 = null;
            this.M6 = new ei5(getParentActivity(), 3);
            this.N6 = brb.v(tL_emojiStatusCollectible.center_color | (-16777216), brb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.M6.setPadding(hm.L(4.0f), 0, hm.L(4.0f), hm.L(2.0f));
            this.M6.k(brb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.M6, dve.c(24.0f, -1));
            this.M6.v(9.33f);
            ei5 ei5Var2 = this.M6;
            Typeface o = hm.o();
            ei5Var2.I.x(o);
            ei5Var2.K.setTypeface(o);
            this.M6.u(tL_emojiStatusCollectible.title);
            ei5 ei5Var3 = this.M6;
            ei5Var3.d = -1L;
            ei5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            ei5 ei5Var4 = this.M6;
            ei5Var4.getClass();
            ei5Var4.E = hm.N(4.0f);
            ei5Var4.F = hm.N(2.66f);
            this.M6.s();
            this.M6.r(16.0f);
            this.M6.w();
            this.M6.setOnClickListener(new es8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < hm.L(82.0f)) {
                this.O6 = Boolean.FALSE;
                this.M6.setAlpha(0.0f);
            }
            N3();
            ei5 ei5Var5 = this.M6;
            Objects.requireNonNull(ei5Var5);
            hm.d3(new uh(ei5Var5, (byte) 7), 6000L);
        }
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    public final void w2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!de2.c0(getMessagesController().N0(Long.valueOf(this.f1)))) {
                                if (!W1()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.f1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new zv1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.f1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new zv1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        e3();
                        break;
                    }
                } else if (z) {
                    W1();
                    break;
                }
                break;
            case 1:
                X2(this.a0, f, f2, true);
                break;
            case 2:
                f3();
                break;
            case 3:
                V2();
                break;
            case 4:
                Y2();
                break;
            case 5:
            case 10:
            case 11:
                U2(false);
                break;
            case 6:
                U2(true);
                break;
            case 7:
                W2(true);
                break;
            case 8:
                he9.G0(a(), this);
                break;
            case 9:
                N2(false);
                break;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ie ieVar = new ie(3, this.A0, getParentActivity());
                ieVar.q(200L);
                ye7.t1(this.currentAccount).P1().j(a(), new i45(this, ieVar, (byte) 22), true, this.A0);
                break;
            case 13:
                T2(true);
                break;
            case 14:
                a3();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    bw5 I = bw5.I(this, this.a0);
                    I.w = false;
                    I.i = (byte) 3;
                    I.b(R.drawable.msg_qrcode, nd6.M0(2131746195, null), new w76(this, (byte) 27), false);
                    I.b(R.drawable.msg_copy, nd6.M0(2131746373, null), new ms8(f3, b), false);
                    I.b(R.drawable.msg_edit, nd6.M0(2131746315, null), new w76(this, (byte) 28), false);
                    I.c0 = true;
                    I.b0(f - hm.L(8.0f), this.a0.getMeasuredHeight() - hm.L(16.0f));
                    I.a0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new mea(null));
                break;
        }
    }

    public final void w3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof kgc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof ln) {
            ln lnVar = (ln) t;
            this.f0.w(null, null, lnVar);
            if (z) {
                lnVar.f(this.f0);
                return;
            }
            return;
        }
        ep5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    public final /* synthetic */ void x2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            nh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            nh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void y2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            j = j2 != 0 ? -j2 : this.i1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            ye7.t1(i).U(this.k5, j3);
        } else {
            ye7.t1(i).f0(this.k5, this.j5, j3);
        }
        this.j5 = 0;
        c4(false, false);
        c31 c31Var = new c31(getParentActivity(), this.A0);
        c31Var.h(R.raw.chats_infotip, new String[0]);
        c31Var.b.setText(nd6.M0(2131746099, null));
        d41.b0(this).b(c31Var, 1500).j();
    }

    @Override // el6
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    public final void z2(ai2[] ai2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().p1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().k1(this.k5);
        tL_messages_reportReaction.id = this.j5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new dg2((byte) 4));
        ai2 ai2Var = ai2VarArr[0];
        if (ai2Var != null && ai2Var.b()) {
            getMessagesController().d0(-this.k5, getMessagesController().Y1(Long.valueOf(this.e1)));
        }
        this.j5 = 0;
        c4(false, false);
        d41.b0(this).E(this.A0).j();
    }

    public final void z3(du8 du8Var) {
        if (this.t5 == du8Var) {
            return;
        }
        this.t5 = du8Var;
        hm.d0(this.a, new tr8(this, (byte) 1));
    }

    @Override // el6
    public final void F() {
    }

    @Override // tp5
    public final void T() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

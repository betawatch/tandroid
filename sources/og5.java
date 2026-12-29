// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class og5 extends dz0 implements ax7, VoIPService.StateListener, lc4 {
    public static og5 r5;
    public static boolean s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public final ImageView A1;
    public final ArrayList A2;
    public final Paint A3;
    public GradientDrawable A4;
    public final ImageView B1;
    public int B2;
    public final Paint B3;
    public final int[] B4;
    public ne9 C1;
    public final ic9 C2;
    public final ng5[] C3;
    public final xe5 C4;
    public final xf5 D1;
    public final ic9 D2;
    public float D3;
    public boolean D4;
    public final vo E1;
    public boolean E2;
    public ng5 E3;
    public boolean E4;
    public final h82 F1;
    public final hm0 F2;
    public ng5 F3;
    public RenderNode F4;
    public final a01 G1;
    public final hm0 G2;
    public long G3;
    public float G4;
    public final jg5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final qx I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final lj J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final gf5 K4;
    public final u8 L1;
    public final Matrix L2;
    public int L3;
    public ui5 L4;
    public final bwa M1;
    public final Paint M2;
    public float M3;
    public ug5 M4;
    public final yf5 N1;
    public float N2;
    public int N3;
    public nh5 N4;
    public final bwa O1;
    public float O2;
    public boolean O3;
    public sg5 O4;
    public final eg5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final mi4 Q1;
    public g8c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public bxb R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public oe2 S2;
    public final ye5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final ub T3;
    public vf5 T4;
    public final hh5 U1;
    public final String U2;
    public final kf5 U3;
    public int U4;
    public final int V1;
    public final kg5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final we5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final u8 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public qu5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final r7 a3;
    public zf5 a4;
    public int a5;
    public final UndoView[] b2;
    public final r7 b3;
    public int b4;
    public int b5;
    public final k5 c2;
    public final r7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final a8 d3;
    public final ov d4;
    public int d5;
    public bn5 e2;
    public final a8 e3;
    public final ch9 e4;
    public int e5;
    public bn5 f2;
    public final a8 f3;
    public final ni5 f4;
    public int f5;
    public int g2;
    public final a8 g3;
    public final tg5 g4;
    public int g5;
    public cg5 h2;
    public final a8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final tf6 i3;
    public final vf1 i4;
    public int i5;
    public sf5 j2;
    public final vf6 j3;
    public boolean j4;
    public int j5;
    public final af5 k1;
    public boolean k2;
    public final sf6 k3;
    public final ArrayList k4;
    public final im4 k5;
    public final pe5 l1;
    public long l2;
    public final a8 l3;
    public boolean l4;
    public Boolean l5;
    public final j5 m1;
    public boolean m2;
    public final a8 m3;
    public final ce5 m4;
    public Integer m5;
    public final te5 n1;
    public boolean n2;
    public final a8 n3;
    public final ru3 n4;
    public final fo0 n5;
    public final hnf o1;
    public final RectF o2;
    public final a8 o3;
    public final xq3 o4;
    public final fo0 o5;
    public final hnf p1;
    public boolean p2;
    public final a8 p3;
    public final ce5 p4;
    public final mc4 p5;
    public final hnf q1;
    public boolean q2;
    public final a8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final hnf r1;
    public float r2;
    public final a8 r3;
    public final cf5 r4;
    public final hnf s1;
    public lf5 s2;
    public final a8 s3;
    public final ze5 s4;
    public final hnf t1;
    public ukc t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final hnf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final rj1 v1;
    public final Paint v2;
    public final j4g v3;
    public final ic9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ce5 w3;
    public byte w4;
    public final a6 x1;
    public final ArrayList x2;
    public ik5 x3;
    public boolean x4;
    public final ff5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final ef5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public og5(final LaunchActivity launchActivity, j5 j5Var, oe2 oe2Var, bxb bxbVar, g8c g8cVar, boolean z, String str) {
        super((ule) null, (Context) launchActivity, true, true);
        final og5 og5Var;
        bxb bxbVar2;
        ConferenceCall conferenceCall;
        this.w1 = new Paint(1);
        this.b2 = new UndoView[2];
        this.i2 = new ArrayList();
        this.o2 = new RectF();
        this.v2 = new Paint(1);
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.v3 = new j4g(new ce5(this, (byte) 7));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new ng5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new vf1();
        this.k4 = new ArrayList();
        this.m4 = new ce5(this, b);
        this.n4 = new ru3(this, (byte) 15);
        this.o4 = new xq3((byte) 11);
        this.p4 = new ce5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        byte b2 = 1;
        this.k5 = new im4(this, b2);
        i63 i63Var = i63.f;
        this.n5 = new fo0(2, this, i63Var, 350L);
        this.o5 = new fo0(3, this, i63Var, 220L, true);
        this.p5 = new mc4(4, this, i63Var, 350L);
        this.q5 = new fo0(5, this, i63Var, 350L);
        nm.T(getWindow());
        this.T0 = true;
        this.m1 = j5Var;
        this.S2 = oe2Var;
        this.Q2 = g8cVar;
        this.R2 = bxbVar;
        this.U2 = str;
        this.a = j5Var.a;
        this.T2 = z;
        this.K0 = new x73();
        this.R0 = true;
        this.S0 = true;
        this.V1 = mk7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new bf5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new gf5(this);
        setOnDismissListener(new he5(this, b));
        this.r0 = (byte) 75;
        jg5 jg5Var = new jg5(this, launchActivity);
        this.H1 = jg5Var;
        cj2 cj2Var = new cj2(true);
        int i = yle.Zg;
        cj2Var.b(yle.t0(i));
        cj2Var.d();
        a01 a01Var = new a01(this, launchActivity, cj2Var, b2);
        this.G1 = a01Var;
        a01Var.setSubtitle("");
        a01Var.getSubtitleTextView().setVisibility(0);
        a01Var.w();
        a01Var.getAdditionalSubtitleTextView().setPadding(nm.M(24.0f), 0, 0, 0);
        nm.V3(1.0f, a01Var.getAdditionalSubtitleTextView(), this.l4, false);
        a01Var.getAdditionalSubtitleTextView().setTextColor(yle.t0(i));
        int i2 = yle.Ug;
        ane.l(a01Var, 6, i2, null);
        a01Var.setBackButtonImage(R.drawable.ic_ab_back);
        a01Var.setOccupyStatusBar(false);
        a01Var.setAllowOverlayTitle(false);
        int i3 = yle.Qg;
        ane.l(a01Var, 1, i3, null);
        ane.l(a01Var, 3, yle.t8, null);
        ane.c(a01Var, i3);
        ane.l(a01Var, 6, i2, null);
        a01Var.setActionBarMenuOnItemClick(new tf5(this, launchActivity));
        g8c groupCallPeer = g8cVar != null ? g8cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            llc llcVar = new llc();
            this.t2 = llcVar;
            llcVar.user_id = j5Var.e().e();
        } else if (groupCallPeer instanceof i8c) {
            hlc hlcVar = new hlc();
            this.t2 = hlcVar;
            hlcVar.channel_id = groupCallPeer.channel_id;
        } else if (groupCallPeer instanceof q8c) {
            llc llcVar2 = new llc();
            this.t2 = llcVar2;
            llcVar2.user_id = groupCallPeer.user_id;
        } else if (groupCallPeer instanceof m8c) {
            jlc jlcVar = new jlc();
            this.t2 = jlcVar;
            jlcVar.chat_id = groupCallPeer.chat_id;
        }
        VoIPService.audioLevelsCallback = new de5(this, (byte) 2);
        j5Var.c().b(this, ex7.x2);
        j5Var.c().b(this, ex7.O0);
        j5Var.c().b(this, ex7.V);
        j5Var.c().b(this, ex7.w1);
        j5Var.c().b(this, ex7.C2);
        j5Var.c().b(this, ex7.G0);
        j5Var.c().b(this, ex7.l0);
        j5Var.c().b(this, 2);
        j5Var.c().b(this, ex7.A2);
        j5Var.c().b(this, ex7.z2);
        j5Var.c().b(this, ex7.Y3);
        ex7.e().b(this, ex7.W4);
        ex7.e().b(this, ex7.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        ic9 ic9Var = new ic9(R.raw.voip_filled, nm.M(46.0f), nm.M(46.0f), true, null);
        this.C2 = ic9Var;
        this.D2 = new ic9(R.raw.hand_2, nm.M(46.0f), nm.M(46.0f), true, null);
        xf5 xf5Var = new xf5(this, launchActivity);
        this.D1 = xf5Var;
        this.b = xf5Var;
        xf5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (g8cVar != null) {
            bwa bwaVar = new bwa(launchActivity);
            this.M1 = bwaVar;
            bwaVar.setGravity(17);
            bwaVar.setTextColor(-1);
            bwaVar.setTypeface(nm.o());
            bwaVar.setTextSize(18);
            bwaVar.k(fj6.L0(2131742845));
            this.b.addView(bwaVar, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            yf5 yf5Var = new yf5(this, launchActivity);
            this.N1 = yf5Var;
            yf5Var.setGravity(17);
            yf5Var.setTextColor(-1);
            yf5Var.setTypeface(nm.o());
            yf5Var.setTextSize(60);
            this.b.addView(yf5Var, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            bwa bwaVar2 = new bwa(launchActivity);
            this.O1 = bwaVar2;
            bwaVar2.setGravity(17);
            bwaVar2.setTextColor(-1);
            bwaVar2.setTypeface(nm.o());
            bwaVar2.setTextSize(18);
            this.b.addView(bwaVar2, euh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        qx qxVar = new qx(this, launchActivity);
        this.I1 = qxVar;
        byte b3 = 0;
        qxVar.setClipToPadding(false);
        qxVar.setClipChildren(false);
        eg5 eg5Var = new eg5(this);
        this.P1 = eg5Var;
        eg5Var.o = i63Var;
        eg5Var.d = (short) 350;
        eg5Var.c = (short) 350;
        eg5Var.e = (short) 350;
        eg5Var.C = false;
        qxVar.setItemAnimator(eg5Var);
        qxVar.setOnScrollListener(new se5(this, (byte) 2));
        qxVar.setVerticalScrollBarEnabled(false);
        getContext();
        mi4 mi4Var = new mi4(t5 ? 6 : 2, qxVar);
        this.Q1 = mi4Var;
        qxVar.setLayoutManager(mi4Var);
        pe5 pe5Var = new pe5(this, b3);
        this.l1 = pe5Var;
        mi4Var.O = pe5Var;
        qxVar.i(new ws(this, (byte) 8));
        mi4Var.W = false;
        this.b.addView(qxVar, euh.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        qxVar.setAdapter(jg5Var);
        qxVar.setTopBottomSelectorRadius(13);
        ane.I(yle.Ng, qxVar);
        qxVar.setOnItemClickListener(new fw2((Object) this, (Object) launchActivity, (Object) oe2Var, (byte) 13));
        qxVar.setOnItemLongClickListener(new de5(this, (byte) 3));
        ch9 ch9Var = new ch9(launchActivity);
        this.e4 = ch9Var;
        this.b.addView(ch9Var, euh.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ni5 ni5Var = new ni5(oe2Var, this.a, this);
        this.f4 = ni5Var;
        ch9Var.setAdapter(ni5Var);
        pd5 pd5Var = new pd5(6, false);
        ch9Var.setLayoutManager(pd5Var);
        final byte b4 = 1;
        pd5Var.O = new pe5(this, b4);
        ch9Var.setOnItemClickListener(new qg9(this) { // from class: be5
            public final /* synthetic */ og5 b;

            {
                this.b = this;
            }

            @Override // qg9
            public final void f(int i5, View view) {
                byte b5 = b4;
                og5 og5Var2 = this.b;
                switch (b5) {
                    case 0:
                        sg5 sg5Var = (sg5) view;
                        if (sg5Var.getVideoParticipant() != null) {
                            og5Var2.R0(sg5Var.getVideoParticipant());
                            break;
                        } else {
                            og5Var2.R0(new pe2(sg5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ug5 ug5Var = (ug5) view;
                        if (ug5Var.getParticipant() != null) {
                            og5Var2.R0(ug5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        re3 re3Var = new re3();
        re3Var.C = false;
        re3Var.o = i63Var;
        re3Var.d = (short) 350;
        re3Var.c = (short) 350;
        re3Var.e = (short) 350;
        ch9Var.setItemAnimator(new re5(this));
        ch9Var.setOnScrollListener(new se5(this, (byte) 0));
        ni5Var.H(ch9Var, false, false);
        ch9Var.setVisibility(8);
        te5 te5Var = new te5(this, launchActivity);
        this.n1 = te5Var;
        int t0 = yle.t0(yle.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, nm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        hm0 hm0Var = new hm0(9);
        this.F2 = hm0Var;
        hm0 hm0Var2 = new hm0(12);
        this.G2 = hm0Var2;
        hm0Var.a = nm.M(62.0f) * 0.45454547f;
        hm0Var.b = nm.M(72.0f) * 0.45454547f;
        hm0Var.b();
        hm0Var2.a = nm.M(65.0f) * 0.45454547f;
        hm0Var2.b = nm.M(75.0f) * 0.45454547f;
        hm0Var2.b();
        int i5 = yle.rh;
        hm0Var.d.setColor(so2.p(yle.t0(i5), 38));
        hm0Var2.d.setColor(so2.p(yle.t0(i5), 76));
        hnf hnfVar = new hnf(launchActivity, 50.0f);
        this.r1 = hnfVar;
        hnfVar.setCheckable(true);
        hnfVar.setTextSize(12);
        te5Var.a(hnfVar);
        hnfVar.setOnClickListener(new ae5(this, (byte) 8));
        hnf hnfVar2 = new hnf(launchActivity, 50.0f);
        this.q1 = hnfVar2;
        hnfVar2.setCheckable(true);
        hnfVar2.setTextSize(12);
        hnfVar2.d(false, false);
        hnfVar2.setCrossOffset(-nm.O(3.5f));
        hnfVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, fj6.L0(2131742899), false, false);
        hnf hnfVar3 = new hnf(launchActivity, 50.0f);
        this.o1 = hnfVar3;
        hnfVar3.setCheckable(true);
        hnfVar3.setTextSize(12);
        hnfVar3.d(false, false);
        lc9 lc9Var = new lc9(launchActivity);
        hnfVar3.addView(lc9Var, euh.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        ic9 ic9Var2 = new ic9(R.raw.camera_flip, nm.M(24.0f), nm.M(24.0f), true, null);
        this.v4 = ic9Var2;
        lc9Var.setAnimation(ic9Var2);
        hnfVar3.setOnClickListener(new ae5(this, (byte) 11));
        te5Var.a(hnfVar3);
        hnf hnfVar4 = new hnf(launchActivity, 50.0f);
        this.p1 = hnfVar4;
        hnfVar4.setCheckable(true);
        hnfVar4.setTextSize(12);
        hnfVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        hnfVar4.addView(imageView, euh.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        hnfVar4.setOnClickListener(new ae5(this, (byte) 12));
        te5Var.a(hnfVar4);
        te5Var.a(hnfVar2);
        hnf hnfVar5 = new hnf(launchActivity, 50.0f);
        this.s1 = hnfVar5;
        hnfVar5.setTextSize(12);
        hnfVar5.c(R.drawable.calls_decline, -1, yle.t0(yle.mh), 0.3f, false, fj6.L0(2131742774), false, false);
        final byte b5 = 1;
        hnfVar5.setOnClickListener(new View.OnClickListener(this) { // from class: ge5
            public final /* synthetic */ og5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                LaunchActivity launchActivity2 = launchActivity;
                og5 og5Var2 = this.b;
                switch (b6) {
                    case 0:
                        LaunchActivity launchActivity3 = og5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            og5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, ex7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                og5Var2.H1(true, false);
                                og5Var2.G1(false);
                                og5Var2.S2.B();
                                og5Var2.z0(true);
                                og5Var2.n1.requestLayout();
                                break;
                            } else {
                                og5Var2.b2[0].d(1, false);
                                if (og5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    lf5 lf5Var = new lf5(og5Var2, launchActivity2, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    og5Var2.s2 = lf5Var;
                                    lf5Var.setBottomPadding(og5Var2.b.getPaddingBottom());
                                    og5Var2.c.addView(og5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ye5 ye5Var = og5Var2.S3;
                        ru3 ru3Var = ye5Var.l0;
                        if (ye5Var.k0) {
                            nm.r(ru3Var);
                        }
                        nm.i3(ru3Var, 3000L);
                        ye5Var.k0 = true;
                        oe2 oe2Var2 = og5Var2.S2;
                        if (oe2Var2 != null && !oe2Var2.k()) {
                            og5Var2.A1();
                            og5.h1(launchActivity2, new ce5(og5Var2, (byte) 4), false, false);
                            break;
                        } else {
                            og5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        hnf hnfVar6 = new hnf(launchActivity, 50.0f);
        this.t1 = hnfVar6;
        hnfVar6.setCheckable(true);
        hnfVar6.b(true, false);
        hnfVar6.setTextSize(12);
        hnfVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, fj6.L0(2131742704), false, false);
        rj1 rj1Var = new rj1((byte) 2, launchActivity, this);
        this.v1 = rj1Var;
        rj1Var.setAnimation(ic9Var);
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        hnf hnfVar7 = new hnf(launchActivity, 50.0f);
        this.u1 = hnfVar7;
        hnfVar7.setDrawBackground(false);
        hnfVar7.setTextSize(12);
        hnfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        hnfVar7.addView(rj1Var, euh.e(50, 50, 49));
        te5Var.a(hnfVar7);
        hnfVar7.setOnClickListener(new ve5(this));
        te5Var.a(hnfVar6);
        te5Var.a(hnfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(nm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(yle.t0(yle.xh));
        a01Var.setAlpha(0.0f);
        a01Var.getBackButton().setScaleX(0.9f);
        a01Var.getBackButton().setScaleY(0.9f);
        a01Var.getBackButton().setTranslationX(-nm.M(14.0f));
        a01Var.getTitleTextView().setTranslationY(nm.M(23.0f));
        a01Var.getSubtitleTextView().setTranslationY(nm.M(20.0f));
        a01Var.getAdditionalSubtitleTextView().setTranslationY(nm.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.a3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(fj6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new de5(this, (byte) 5));
        int i6 = yle.Rg;
        ane.Q(r7Var, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var.setOnClickListener(new ae5(this, (byte) 0));
        r7Var.P(yle.t0(i3), false);
        r7Var.P(yle.t0(i3), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.b3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(fj6.L0(2131754803));
        ane.Q(r7Var2, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var2.setOnClickListener(new ae5(this, (byte) 1));
        r7 r7Var3 = new r7(launchActivity, (r6) null, yle.t0(i3));
        this.c3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(fj6.L0(2131754803));
        ane.Q(r7Var3, yle.c0(yle.t0(i6), 6), null, ane.M(i6));
        r7Var3.setOnClickListener(new ae5(this, (byte) 2));
        we5 we5Var = new we5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = we5Var;
        h82 h82Var = new h82(launchActivity, (byte) 9);
        this.F1 = h82Var;
        h82Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        u8 u8Var = new u8(this, getContext());
        this.X2 = u8Var;
        ane.X(u8Var, i3, this.K0);
        u8Var.setTextSize(1, 11.0f);
        u8Var.setText(fj6.L0(2131742884));
        u8Var.setMaxLines(1);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        g8c g8cVar2 = groupCallPeer;
        u8Var.setPadding(nm.M(8.0f), nm.M(0.0f), nm.M(8.0f), nm.M(0.0f));
        if (!e1()) {
            u8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(we5Var, euh.l(1.0f, 0, -2));
        linearLayout.addView(u8Var, euh.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(h82Var, euh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, euh.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(a01Var, euh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, euh.o(48, 48));
        linearLayout2.addView(r7Var2, euh.o(48, 48));
        linearLayout2.addView(r7Var, euh.o(48, 48));
        this.b.addView(linearLayout2, euh.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        ane.h(yle.P5, null, view);
        this.b.addView(view, euh.c(1.0f, -1));
        for (int i7 = 0; i7 < 2; i7++) {
            this.b2[i7] = new pt1(this, launchActivity, (byte) 2);
            this.b2[i7].setAdditionalTranslationY(nm.M(10.0f));
            this.b2[i7].setTranslationZ(nm.M(5.0f));
            this.b.addView(this.b2[i7], euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        k5 k5Var = new k5(launchActivity, true);
        this.c2 = k5Var;
        k5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(k5Var, nm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i8 = yle.Ng;
        ane.Q(k5Var, yle.W(yle.t0(i8), 6, 6), null, ane.M(i8));
        r7 r7Var4 = this.a3;
        byte b6 = 3;
        byte b7 = 1;
        a8 d = r7Var4.d(1, 0, null, fj6.L0(2131742811), true, true, r7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        r7 r7Var5 = this.a3;
        a8 d2 = r7Var5.d(2, 0, null, fj6.L0(2131742764), true, true, r7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i9 = yle.fh;
        d.setCheckColor(i9);
        d.d(yle.t0(i9), yle.t0(i9));
        d2.setCheckColor(i9);
        d2.d(yle.t0(i9), yle.t0(i9));
        Paint paint3 = new Paint(1);
        paint3.setColor(yle.t0(yle.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = this.a3.f(null, fj6.L0(2131742809), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        a8 f2 = this.a3.f(null, fj6.L0(2131742692), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        tf6 tf6Var = new tf6(sf6.a());
        this.i3 = tf6Var;
        a8 f3 = this.a3.f(tf6Var, fj6.L0(2131744732), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(fj6.L0(sf6.a() ? 2131744730 : 2131744731));
        f3.getRightIcon().setBackground(yle.c0(yle.t0(i8), 1));
        int i10 = (fj6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = fj6.a0;
        rightIcon.setLayoutParams(euh.d(40, 40.0f, i10, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(so2.f(0.3f, yle.t0(yle.Pg), -16777216));
        boolean z3 = fj6.a0;
        FrameLayout.LayoutParams d3 = euh.d(-1, 28.0f, i10, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i11 = 0; i11 < 2; i11++) {
            View view3 = viewArr[i11];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = fj6.a0 ? nm.M(60.0f) : 0;
                layoutParams.rightMargin = fj6.a0 ? 0 : nm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(fj6.L0(2131744703));
        this.h3.getRightIcon().setOnClickListener(new ae5(this, b6));
        TextView b8 = this.a3.b(so2.f(0.3f, yle.t0(yle.Pg), -16777216));
        this.u3 = b8;
        ((ViewGroup.MarginLayoutParams) b8.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b8.getLayoutParams()).bottomMargin = 0;
        a8 f4 = this.a3.f(this.V2, fj6.L0(qe2.W(this.R2) ? 2131742895 : 2131742794), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        a8 f5 = this.a3.f(this.V2, fj6.L0(2131742795), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        a8 e = this.a3.e(3, R.drawable.msg_link, fj6.L0(2131742747));
        this.d3 = e;
        kg5 kg5Var = new kg5();
        this.V2 = kg5Var;
        a8 e2 = this.a3.e(9, R.drawable.msg_screencast, fj6.L0(2131742846));
        this.n3 = e2;
        a8 f6 = this.a3.f(kg5Var, fj6.L0(2131742758), 5, true, 0);
        this.m3 = f6;
        kg5Var.g = f6.getImageView();
        a8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, fj6.L0(2131742894));
        this.r3 = e3;
        a8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, fj6.L0(2131742896));
        this.s3 = e4;
        byte b9 = 4;
        a8 e5 = this.a3.e(4, R.drawable.msg_cancel, fj6.L0(c1() ? 2131742789 : qe2.W(this.R2) ? 2131742891 : 2131742790));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(yle.t0(yle.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i12 = yle.Qg;
        e3.d(yle.t0(i12), yle.t0(i12));
        e4.d(yle.t0(i12), yle.t0(i12));
        this.f3.d(yle.t0(i12), yle.t0(i12));
        this.g3.d(yle.t0(i12), yle.t0(i12));
        v1(this.h3, yle.t0(i12));
        int i13 = yle.eh;
        e5.d(yle.t0(i13), yle.t0(i13));
        e.d(yle.t0(i12), yle.t0(i12));
        f4.d(yle.t0(i12), yle.t0(i12));
        f5.d(yle.t0(i12), yle.t0(i12));
        f6.d(yle.t0(i12), yle.t0(i12));
        e2.d(yle.t0(i12), yle.t0(i12));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new cg5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new ae5(this, b9));
        ov ovVar = new ov((byte) 24, (Context) launchActivity, (Object) this);
        this.d4 = ovVar;
        xe5 xe5Var = new xe5(this);
        this.C4 = xe5Var;
        final byte b10 = 0;
        ovVar.setClipToPadding(false);
        xe5Var.C = false;
        xe5Var.o = i63.f;
        xe5Var.d = (short) 350;
        xe5Var.c = (short) 350;
        xe5Var.e = (short) 350;
        ovVar.setItemAnimator(xe5Var);
        ovVar.setOnScrollListener(new se5(this, b7));
        ovVar.setClipChildren(false);
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        ovVar.setLayoutManager(xb6Var);
        tg5 tg5Var = new tg5(oe2Var, this.a, this);
        this.g4 = tg5Var;
        ovVar.setAdapter(tg5Var);
        tg5Var.F(ovVar, false);
        ovVar.setOnItemClickListener(new qg9(this) { // from class: be5
            public final /* synthetic */ og5 b;

            {
                this.b = this;
            }

            @Override // qg9
            public final void f(int i52, View view4) {
                byte b52 = b10;
                og5 og5Var2 = this.b;
                switch (b52) {
                    case 0:
                        sg5 sg5Var = (sg5) view4;
                        if (sg5Var.getVideoParticipant() != null) {
                            og5Var2.R0(sg5Var.getVideoParticipant());
                            break;
                        } else {
                            og5Var2.R0(new pe2(sg5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ug5 ug5Var = (ug5) view4;
                        if (ug5Var.getParticipant() != null) {
                            og5Var2.R0(ug5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new de5(this, b10));
        ovVar.setVisibility(8);
        ovVar.i(new uj3((byte) 6));
        ye5 ye5Var = new ye5(this, launchActivity, this.I1, ovVar, this.Q3, this.S2, this);
        this.S3 = ye5Var;
        ye5Var.setClipChildren(false);
        tg5Var.E(this.Q3, ye5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, ye5Var);
        }
        ze5 ze5Var = new ze5(this, launchActivity);
        this.s4 = ze5Var;
        af5 af5Var = new af5(this, launchActivity, this.G1, this.I1, ze5Var);
        this.k1 = af5Var;
        af5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        af5Var.setInvalidateWithParent(true);
        ze5Var.setProfileGalleryView(af5Var);
        cf5 cf5Var = new cf5(this, launchActivity);
        this.r4 = cf5Var;
        cf5Var.setVisibility(8);
        af5Var.setVisibility(0);
        af5Var.b(new uw(this, b7));
        byte b11 = 15;
        ub ubVar = new ub(b11, launchActivity, this);
        this.T3 = ubVar;
        this.b.addView(ye5Var);
        ye5Var.addView(ovVar, euh.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, euh.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, euh.e(-1, 0, 83));
        hh5 hh5Var = new hh5(launchActivity);
        this.U1 = hh5Var;
        hh5Var.setDelegate(new df5(this));
        hh5Var.setClickCellDelegate(new zd3(this, b11));
        oe2 oe2Var2 = this.S2;
        if (oe2Var2 != null) {
            hh5Var.J0(this.m1.a, oe2Var2.h(false));
        }
        this.b.addView(hh5Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        vf6 vf6Var = new vf6(launchActivity);
        this.j3 = vf6Var;
        vf6Var.setOnContentHeightChanged(new ce5(this, b7));
        this.b.addView(vf6Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new sf6(new qe5(this));
        vo voVar = new vo(launchActivity, false, true, true);
        this.E1 = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, i63.h);
        voVar.setTypeface(nm.o());
        this.b.addView(this.n1);
        ef5 ef5Var = new ef5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = ef5Var;
        ef5Var.N = true;
        ef5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        ef5Var.getEditText().setLinkTextColor(-11683585);
        ef5Var.setHint(fj6.L0(2131743343));
        ef5Var.getEditText().addTextChangedListener(new i25(this, b7));
        ef5Var.v();
        ff5 ff5Var = new ff5(this, launchActivity);
        this.y1 = ff5Var;
        this.b.addView(ff5Var, euh.c(-1.0f, -1));
        a6 a6Var = new a6(launchActivity, (byte) 19);
        this.x1 = a6Var;
        a6Var.addView(ef5Var, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        a6Var.addView(voVar, euh.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        voVar.setTranslationY(-nm.M(20.0f));
        this.b.addView(a6Var, euh.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i14 = yle.c6;
        ane.R(imageView2, yle.d0(P(i14), 1, -1), null, ane.M(i14), this.K0);
        int i15 = yle.Z6;
        ule uleVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView2, i15, uleVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new ae5(this, (byte) 5));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        ane.R(imageView3, yle.d0(P(i14), 1, -1), null, ane.M(i14), this.K0);
        ane.s(imageView3, yle.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new ae5(this, (byte) 6));
        a6Var.addView(imageView2, euh.e(48, 48, 85));
        a6Var.addView(imageView3, euh.e(48, 48, 85));
        this.b.addView(ubVar);
        cf5Var.addView(af5Var, euh.c(-1.0f, -1));
        cf5Var.addView(ze5Var, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(cf5Var, euh.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (g8cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (qe2.T(this.R2) && (bxbVar2 = this.R2) != null && !bxbVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, euh.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            c08 c08Var = new c08(launchActivity);
            c08Var.setTextColor(-1);
            c08Var.setSelectorColor(-9598483);
            c08Var.setTextOffset(nm.M(10.0f));
            c08Var.setItemCount(5);
            hf5 hf5Var = new hf5(launchActivity);
            hf5Var.setItemCount(5);
            hf5Var.setTextColor(-1);
            hf5Var.setSelectorColor(-9598483);
            hf5Var.setTextOffset(-nm.M(10.0f));
            if5 if5Var = new if5(launchActivity);
            if5Var.setItemCount(5);
            if5Var.setTextColor(-1);
            if5Var.setSelectorColor(-9598483);
            if5Var.setTextOffset(-nm.M(34.0f));
            u8 u8Var2 = new u8(launchActivity);
            this.L1 = u8Var2;
            u8Var2.setLines(1);
            u8Var2.setSingleLine(true);
            u8Var2.setEllipsize(TextUtils.TruncateAt.END);
            u8Var2.setGravity(17);
            u8Var2.setTextColor(-1);
            u8Var2.setTypeface(nm.o());
            u8Var2.setTextSize(1, 14.0f);
            this.b.addView(u8Var2, euh.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            u8Var2.setOnClickListener(new fe5(this, c08Var, hf5Var, if5Var, bxbVar, j5Var, g8cVar2, (byte) 0));
            lj ljVar = new lj(launchActivity, c08Var, hf5Var, if5Var, (byte) 7);
            this.J1 = ljVar;
            ljVar.setWeightSum(1.0f);
            ljVar.setOrientation(0);
            this.b.addView(ljVar, euh.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i16 = calendar.get(1);
            int i17 = calendar.get(6);
            ljVar.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
            c08Var.setMinValue(0);
            c08Var.setMaxValue(365);
            c08Var.setWrapSelectorWheel(false);
            c08Var.setFormatter(new po0(currentTimeMillis, calendar, i16, (byte) 1));
            yu yuVar = new yu((Object) this, (Object) c08Var, (Object) hf5Var, (Object) if5Var, (byte) 12);
            c08Var.setOnValueChangedListener(yuVar);
            hf5Var.setMinValue(0);
            hf5Var.setMaxValue(23);
            ljVar.addView(hf5Var, euh.l(0.2f, 0, ex7.s4));
            hf5Var.setFormatter(new wa5((byte) 4));
            hf5Var.setOnValueChangedListener(yuVar);
            if5Var.setMinValue(0);
            if5Var.setMaxValue(59);
            if5Var.setValue(0);
            if5Var.setFormatter(new wa5((byte) 5));
            ljVar.addView(if5Var, euh.l(0.3f, 0, ex7.s4));
            if5Var.setOnValueChangedListener(yuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i18 = calendar.get(6);
            int i19 = calendar.get(12);
            int i20 = calendar.get(11);
            c08Var.setValue(i17 != i18 ? 1 : 0);
            if5Var.setValue(i19);
            hf5Var.setValue(i20);
            og5Var = this;
            qk.g(u8Var2, textView, 0L, 604800L, 2, c08Var, hf5Var, if5Var);
        } else {
            og5Var = this;
        }
        final byte b12 = 0;
        kf5 kf5Var = new kf5(og5Var, (ViewGroup) og5Var.getWindow().getDecorView(), og5Var.b, b12);
        og5Var.U3 = kf5Var;
        kf5Var.E = new bf5(og5Var);
        af5Var.setPinchToZoomHelper(kf5Var);
        og5Var.q1.setOnClickListener(new View.OnClickListener(og5Var) { // from class: ge5
            public final /* synthetic */ og5 b;

            {
                this.b = og5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b62 = b12;
                LaunchActivity launchActivity2 = launchActivity;
                og5 og5Var2 = this.b;
                switch (b62) {
                    case 0:
                        LaunchActivity launchActivity3 = og5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            og5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, ex7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                og5Var2.H1(true, false);
                                og5Var2.G1(false);
                                og5Var2.S2.B();
                                og5Var2.z0(true);
                                og5Var2.n1.requestLayout();
                                break;
                            } else {
                                og5Var2.b2[0].d(1, false);
                                if (og5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    lf5 lf5Var = new lf5(og5Var2, launchActivity2, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    og5Var2.s2 = lf5Var;
                                    lf5Var.setBottomPadding(og5Var2.b.getPaddingBottom());
                                    og5Var2.c.addView(og5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ye5 ye5Var2 = og5Var2.S3;
                        ru3 ru3Var = ye5Var2.l0;
                        if (ye5Var2.k0) {
                            nm.r(ru3Var);
                        }
                        nm.i3(ru3Var, 3000L);
                        ye5Var2.k0 = true;
                        oe2 oe2Var22 = og5Var2.S2;
                        if (oe2Var22 != null && !oe2Var22.k()) {
                            og5Var2.A1();
                            og5.h1(launchActivity2, new ce5(og5Var2, (byte) 4), false, false);
                            break;
                        } else {
                            og5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        og5Var.F1(false);
        og5Var.A1();
        og5Var.G1(false);
        og5Var.H1(false, false);
        og5Var.q1(0.0f);
        og5Var.I1();
        og5Var.b.addView(new FrameLayout(launchActivity), euh.e(-1, ex7.d3, 87));
        og5Var.t1.setOnClickListener(new ae5(og5Var, (byte) 7));
        og5Var.F0();
        u0i.a(og5Var.q1);
        u0i.a(og5Var.r1);
        u0i.a(og5Var.o1);
        u0i.a(og5Var.p1);
        u0i.a(og5Var.u1);
        u0i.a(og5Var.s1);
        u0i.a(og5Var.t1);
        ViewGroup viewGroup2 = og5Var.b;
        de5 de5Var = new de5(og5Var, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(viewGroup2, de5Var);
    }

    public static void O0(LaunchActivity launchActivity, j5 j5Var, bxb bxbVar, g8c g8cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        og5 og5Var;
        r3c r3cVar;
        oe2 oe2Var;
        if (r5 == null && d1a.T0 == null) {
            if (g8cVar != null) {
                oe2 i1 = mk7.w1(j5Var.a).i1(bxbVar.id, false, null);
                if (i1 != null && (r3cVar = i1.b) != null && r3cVar.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                og5 og5Var2 = new og5(launchActivity2, j5Var, i1, bxbVar, g8cVar, z, str);
                r5 = og5Var2;
                og5Var = og5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (oe2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                r3c r3cVar2 = oe2Var.b;
                if (r3cVar2 != null && r3cVar2.rtmp_stream && !oe2Var.k()) {
                    if (d1a.T0 != null || launchActivity == null) {
                        return;
                    }
                    d1a d1aVar = new d1a(launchActivity, j5Var, oe2Var, mk7.w1(j5Var.a).O0(Long.valueOf(oe2Var.c)));
                    d1a.T0 = d1aVar;
                    d1aVar.show();
                    return;
                }
                bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(oe2Var.c));
                oe2Var.b(true);
                og5Var = new og5(launchActivity, j5Var, oe2Var, O0, null, z, str);
                r5 = og5Var;
                launchActivity2 = launchActivity;
            }
            og5Var.a2 = launchActivity2;
            nm.h3(new xq3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return fj6.M0(2131742909, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? fj6.M0(2131742910, null) : fj6.M0(2131742911, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? fj6.M0(2131742913, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? fj6.M0(2131742908, null) : fj6.a0(null, null, 2131742907, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? fj6.M0(2131742905, null) : fj6.M0(2131742906, null) : fj6.M0(2131742904, null);
    }

    public static String X0() {
        return g14.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bxb chat = sharedInstance.getChat();
            oe2 oe2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !qe2.w(14, chat)) {
                m1(oe2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ze zeVar = alertDialog$Builder.a;
            if (isConference) {
                zeVar.V = fj6.M0(2131742878, null);
                zeVar.X = fj6.M0(2131742879, null);
            } else if (qe2.W(chat)) {
                zeVar.V = fj6.M0(2131742881, null);
                zeVar.X = fj6.M0(2131742882, null);
            } else {
                zeVar.V = fj6.M0(2131742771, null);
                zeVar.X = fj6.M0(2131742772, null);
            }
            sharedInstance.getAccount();
            oi2[] oi2VarArr = new oi2[1];
            LinearLayout j = y69.j(context, 1);
            if (!sharedInstance.isConference() || (oe2Var != null && (r3cVar = oe2Var.b) != null && r3cVar.creator)) {
                oi2 oi2Var = new oi2(context, 1);
                oi2VarArr[0] = oi2Var;
                oi2Var.setBackground(yle.L0(false));
                if (z) {
                    oi2VarArr[0].setTextColor(yle.v0(null, yle.d5, false));
                } else {
                    oi2VarArr[0].setTextColor(yle.v0(null, yle.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) oi2VarArr[0].getCheckBoxView();
                    int i = yle.ah;
                    int i2 = yle.Yg;
                    int i3 = yle.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                oi2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    oi2VarArr[0].e(fj6.M0(2131742880, null), "", false, false, false);
                } else if (qe2.W(chat)) {
                    oi2VarArr[0].e(fj6.M0(2131742883, null), "", false, false, false);
                } else {
                    oi2VarArr[0].e(fj6.M0(2131742773, null), "", false, false, false);
                }
                oi2VarArr[0].setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                j.addView(oi2VarArr[0], euh.o(-1, -2));
                oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            zeVar.M = yle.Yg;
            alertDialog$Builder.j(fj6.M0(2131742774, null), new fp1((Object) oe2Var, (Object) oi2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            if (z) {
                zeVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    zeVar.getWindow().setType(2038);
                } else {
                    zeVar.getWindow().setType(2003);
                }
                zeVar.getWindow().clearFlags(2);
            }
            if (!z) {
                zeVar.k(yle.v0(null, yle.dh, false));
            }
            zeVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.eh, null);
            }
            zeVar.p(yle.v0(null, yle.Qg, false));
        }
    }

    public static void m1(oe2 oe2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (oe2Var != null) {
            ArrayList arrayList = oe2Var.f;
            ArrayList arrayList2 = oe2Var.e;
            u3c u3cVar = (u3c) oe2Var.d.f(j);
            if (u3cVar != null) {
                oe2Var.d.e(j);
                arrayList2.remove(u3cVar);
                oe2Var.g.remove(u3cVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (dc7.G1(((pe2) arrayList.get(i)).a.peer) == dc7.G1(u3cVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                r3c r3cVar = oe2Var.b;
                r3cVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                u3c u3cVar2 = (u3c) arrayList2.get(i2);
                u3cVar2.lastActiveDate = u3cVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        ex7.e().k(ex7.w2, new Object[0]);
    }

    public static void v1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // dz0
    public final boolean A() {
        return !this.S3.b;
    }

    public final void A0(ug5 ug5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (ug5Var.getRenderer() != null) {
                ug5Var.getRenderer().setPrimaryView(null);
                ug5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (ug5Var.getRenderer() == null) {
            ug5Var.setRenderer(nh5.c(this.Q3, this.S3, ug5Var, null, null, ug5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        oe2 oe2Var;
        r3c r3cVar;
        r3c r3cVar2;
        bxb bxbVar;
        bxb bxbVar2;
        oe2 oe2Var2 = this.S2;
        r7 r7Var = this.a3;
        r7 r7Var2 = this.c3;
        if (oe2Var2 == null || oe2Var2.k()) {
            this.b3.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.S2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        j5 j5Var = this.m1;
        bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = qe2.y(3, this.R2);
        a8 a8Var = this.d3;
        if (y || (((!qe2.T(this.R2) || ((bxbVar2 = this.R2) != null && bxbVar2.megagroup)) && (qe2.t0(this.R2) || qe2.y(3, this.R2))) || (qe2.T(this.R2) && (bxbVar = this.R2) != null && !bxbVar.megagroup && qe2.t0(bxbVar)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        oe2 oe2Var3 = this.S2;
        a8 a8Var2 = this.s3;
        a8 a8Var3 = this.r3;
        if (oe2Var3 == null || (r3cVar2 = oe2Var3.b) == null || !r3cVar2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(r3cVar2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
        oe2 oe2Var4 = this.S2;
        a8 a8Var4 = this.g3;
        if (oe2Var4 == null || oe2Var4.k() || !(u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(apa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(fj6.M0(apa.E0 ? 2131742690 : 2131742691, null));
        oe2 oe2Var5 = this.S2;
        int i = (oe2Var5 == null || oe2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        a8 a8Var5 = this.h3;
        a8Var5.setVisibility(i);
        boolean a = sf6.a();
        this.i3.a(a, false);
        a8Var5.setSubtext(fj6.M0(a ? 2131744730 : 2131744731, null));
        C1();
        boolean C0 = C0();
        a8 a8Var6 = this.q3;
        a8 a8Var7 = this.e3;
        a8 a8Var8 = this.m3;
        a8 a8Var9 = this.n3;
        if (C0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (e1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (c1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (!this.S2.c() || this.S2.k()) {
                a8Var9.setVisibility(8);
            } else {
                a8Var9.setVisibility(0);
            }
            r7Var2.setVisibility(8);
            boolean z = this.S2.w;
            kg5 kg5Var = this.V2;
            kg5Var.f = z;
            kg5Var.d = 1.0f;
            kg5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ce5 ce5Var = this.w3;
            if (z2) {
                if (ce5Var == null) {
                    ce5 ce5Var2 = new ce5(this, (byte) 5);
                    this.w3 = ce5Var2;
                    nm.i3(ce5Var2, 1000L);
                }
                a8Var8.setText(fj6.M0(2131742733, null));
            } else {
                if (ce5Var != null) {
                    nm.r(ce5Var);
                    this.w3 = null;
                }
                a8Var8.setText(fj6.M0(2131742758, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.k(fj6.M0(2131742846, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.k(fj6.M0(2131742844, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(8);
            } else if (z4) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
                a8Var9.k(fj6.M0(2131742844, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(fj6.M0(2131742844, null));
            } else {
                a8Var9.k(fj6.M0(2131742846, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(fj6.M0(2131742846, null));
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
            }
            a8Var6.setVisibility(8);
            a8Var7.setVisibility(8);
            a8Var8.setVisibility(8);
        }
        boolean C02 = C0();
        a8 a8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        r7Var.R(4, (c1() && ((oe2Var = this.S2) == null || (r3cVar = oe2Var.b) == null || !r3cVar.creator)) ? false : true);
        this.f3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility == 0 || a8Var10.getVisibility() == 0 || a8Var.getVisibility() == 0 || a8Var9.getVisibility() == 0 || a8Var8.getVisibility() == 0 || a8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        k5 k5Var = this.c2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || e1() || this.t2 == null) {
            k5Var.setVisibility(8);
        } else {
            k5Var.setVisibility(0);
            long G1 = dc7.G1(this.t2);
            boolean D = gj3.D(G1);
            int i2 = j5Var.a;
            k5Var.setObject(D ? mk7.w1(i2).b2(Long.valueOf(G1)) : mk7.w1(i2).O0(Long.valueOf(-G1)));
        }
        bxb bxbVar3 = this.R2;
        if (bxbVar3 == null || qe2.W(bxbVar3) || !e1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != nm.M(96.0f)) {
            layoutParams.rightMargin = nm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
    }

    public final int B0() {
        qx qxVar = this.I1;
        int childCount = qxVar.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qxVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B1() {
        Integer num;
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        qx qxVar = this.I1;
        int childCount = qxVar.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(qxVar.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : qxVar.getPaddingTop();
        }
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - nm.M(14.0f)));
        float M = f + nm.M(14.0f) + a.getCurrentActionBarHeight();
        a01 a01Var = this.G1;
        Object tag = a01Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                a01Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                w0(a01Var.getTag() != null);
                ViewPropertyAnimator duration = a01Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -nm.M(14.0f)).setDuration(300L);
                i63 i63Var = i63.f;
                duration.setInterpolator(i63Var).start();
                a01Var.getTitleTextView().animate().translationY(!z ? 0.0f : nm.M(23.0f)).setDuration(300L).setInterpolator(i63Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                bwa subtitleTextView = a01Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                byte b = 2;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<bwa, Float>) property, a01Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : nm.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(i63Var);
                this.I4.addListener(new wl4(this, z, (byte) 3));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a01Var.getAdditionalSubtitleTextView(), (Property<bwa, Float>) property, !z ? 0.0f : nm.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(i63Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(a01Var, (Property<a01, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<h82, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new jf5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            a01Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            w0(a01Var.getTag() != null);
            ViewPropertyAnimator duration2 = a01Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -nm.M(14.0f)).setDuration(300L);
            i63 i63Var2 = i63.f;
            duration2.setInterpolator(i63Var2).start();
            a01Var.getTitleTextView().animate().translationY(!z ? 0.0f : nm.M(23.0f)).setDuration(300L).setInterpolator(i63Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            bwa subtitleTextView2 = a01Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            byte b2 = 2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<bwa, Float>) property3, a01Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : nm.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(i63Var2);
            this.I4.addListener(new wl4(this, z, (byte) 3));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(a01Var.getAdditionalSubtitleTextView(), (Property<bwa, Float>) property3, !z ? 0.0f : nm.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(i63Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(a01Var, (Property<a01, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<h82, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new jf5(this, b2));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    @Override // dz0
    public final void C() {
        LaunchActivity launchActivity;
        oe2 oe2Var;
        oe2 oe2Var2;
        r3c r3cVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        ye5 ye5Var = this.S3;
        if (ye5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((nh5) arrayList2.get(i)).f();
                ye5Var.removeView((View) arrayList2.get(i));
                ((nh5) arrayList2.get(i)).e();
                ((nh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ye5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ye5Var);
            }
        }
        sf6 sf6Var = this.k3;
        if (sf6Var.d) {
            sf6Var.d = false;
            Thread thread = sf6Var.e;
            if (thread != null) {
                thread.interrupt();
                sf6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.C();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        th5.k(getContext());
        oe2 oe2Var3 = this.S2;
        if (oe2Var3 != null) {
            ArrayList arrayList3 = oe2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((u3c) arrayList3.get(i2)).hasCameraFrame = 0;
                ((u3c) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((u3c) arrayList3.get(i2)).videoIndex = 0;
            }
            oe2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (oe2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        j5 j5Var = this.m1;
        long j = oe2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (oe2Var2 = sharedInstance.groupCall) == null || (r3cVar = oe2Var2.b) == null || r3cVar.id != j) {
            ex7.e().a(new rf5(j, launchActivity2, j5Var), ex7.w2);
        } else {
            O0(launchActivity2, j5Var, null, null, false, null);
        }
    }

    public final boolean C0() {
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return qe2.w(14, this.R2);
        }
        oe2 oe2Var = this.S2;
        return (oe2Var == null || (r3cVar = oe2Var.b) == null || !r3cVar.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        oe2 oe2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = sf6.a() && (oe2Var = this.S2) != null && !oe2Var.k() && r5 == this;
            sf6 sf6Var = this.k3;
            if (!z2) {
                if (sf6Var.d) {
                    sf6 sf6Var2 = this.k3;
                    if (sf6Var2.d) {
                        sf6Var2.d = false;
                        Thread thread = sf6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            sf6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    vf6 vf6Var = this.j3;
                    vf6Var.getClass();
                    ArrayList arrayList = new ArrayList(vf6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uf6 uf6Var = (uf6) obj;
                        vf6Var.a.remove(uf6Var);
                        vf6Var.removeView(uf6Var);
                    }
                    return;
                }
                return;
            }
            if (sf6Var.d) {
                return;
            }
            final sf6 sf6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            bxb bxbVar = this.R2;
            long j = bxbVar != null ? -bxbVar.id : 0L;
            if (sf6Var3.d) {
                return;
            }
            sf6Var3.d = true;
            final cl2 w0 = DictationAsr.w0(tq3.f(context, i2, j));
            boolean M = DictationAsr.M();
            sf6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    yp3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        yp3 yp3Var = k0[i3];
                        if (DictationAsr.N(yp3Var) && DictationAsr.V(yp3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(w0);
            y69.r(sf6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((yp3) w0.b, false, new zp3() { // from class: pf6
                @Override // zp3
                public final void a(boolean z3) {
                    sf6 sf6Var4 = sf6.this;
                    cl2 cl2Var = w0;
                    if (sf6Var4.d) {
                        if (!z3) {
                            sf6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new m66(sf6Var4, cl2Var, (byte) 18), "LiveCaptions");
                        sf6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            nm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0332  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(int i, boolean z) {
        boolean L;
        boolean L2;
        String M0;
        boolean z2;
        String str;
        boolean L3;
        boolean L4;
        boolean L5;
        byte b;
        ng5[] ng5VarArr;
        boolean z3;
        ng5 ng5Var;
        ng5 ng5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        ic9 ic9Var = this.C2;
        if (i == 7) {
            M0 = fj6.M0(2131742803, null);
            L5 = ic9Var.L(ex7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = fj6.M0(2131742727, null);
                        str2 = fj6.M0(2131742711, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = ic9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? ic9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = ic9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = ic9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = ic9Var.L(ex7.M3);
                        } else if (b2 == 2) {
                            L4 = ic9Var.L(36);
                        } else {
                            L3 = ic9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = fj6.M0(c1() ? 2131742642 : 2131742641, null);
                        L3 = ic9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = fj6.M0(2131742701, null);
                        L3 = ic9Var.L(99);
                    } else {
                        if (i != 4) {
                            u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
                            boolean z6 = (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? ic9Var.L(ex7.h5) : b3 == 6 ? ic9Var.L(ex7.w4) : b3 == 1 ? ic9Var.L(ex7.C2) : ic9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = ic9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = ic9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? ic9Var.L(36) : ic9Var.L(99);
                                    if (i != 3) {
                                        M0 = fj6.M0(2131751732, null);
                                    } else {
                                        M0 = fj6.M0(2131742701, null);
                                        str2 = fj6.M0(2131742700, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? zt6.o(M0, " ", str) : M0;
                                    hnf hnfVar = this.u1;
                                    hnfVar.setContentDescription(o);
                                    hnfVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    rj1 rj1Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                ic9Var.I(376);
                                            } else if (i == 7) {
                                                ic9Var.I(ex7.C2);
                                            } else if (i == 6) {
                                                ic9Var.I(ex7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    ic9Var.I(376);
                                                } else if (b4 == 7) {
                                                    ic9Var.I(ex7.O5);
                                                } else if (b4 == 6) {
                                                    ic9Var.I(ex7.f3);
                                                } else if (b4 == 2) {
                                                    ic9Var.I(0);
                                                    i2 = 0;
                                                    rj1Var.d();
                                                    rj1Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    ic9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    ic9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    ic9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            ic9Var.I(ex7.w4);
                                                        } else if (b5 == 6) {
                                                            ic9Var.I(ex7.M3);
                                                        } else if (b5 == 1) {
                                                            ic9Var.I(136);
                                                        } else {
                                                            ic9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        ic9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        ic9Var.I(ex7.O5);
                                                    } else if (b5 == 6) {
                                                        ic9Var.I(ex7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        ic9Var.I(0);
                                                    } else {
                                                        ic9Var.I(69);
                                                    }
                                                }
                                                rj1Var.d();
                                                rj1Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        rj1Var.d();
                                        rj1Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        ic9Var.J(ic9Var.f - 1, false, true);
                                        rj1Var.setVisibility(0);
                                    }
                                    hnfVar.invalidate();
                                    b = this.y3;
                                    ng5VarArr = this.C3;
                                    if (ng5VarArr[b] == null) {
                                        ng5VarArr[b] = new ng5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            ng5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                ng5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{yle.v0(null, yle.Rh, false), yle.v0(null, yle.Th, false), yle.v0(null, yle.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ng5 ng5Var3 = ng5VarArr[b7];
                                                    z3 = false;
                                                    ng5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{yle.v0(null, yle.sh, false), yle.v0(null, yle.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ng5Var = ng5VarArr[this.y3];
                                                    ng5Var2 = this.F3;
                                                    if (ng5Var == ng5Var2) {
                                                        this.E3 = ng5Var2;
                                                        this.F3 = ng5Var;
                                                        if (ng5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        ng5Var = ng5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ng5Var != null) {
                                                            byte b8 = ng5Var.i;
                                                            boolean z7 = (b8 == 1 || b8 == 0) ? true : z3;
                                                            z4 = b8 != 3 ? true : z3;
                                                            z5 = z7;
                                                        } else {
                                                            z4 = z3;
                                                            z5 = z4;
                                                        }
                                                        this.H3 = z5 ? 1.0f : 0.0f;
                                                        this.I3 = z4 ? 1.0f : 0.0f;
                                                    }
                                                    this.n1.invalidate();
                                                }
                                                ng5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{yle.v0(null, yle.oh, false), yle.v0(null, yle.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ng5Var = ng5VarArr[this.y3];
                                    ng5Var2 = this.F3;
                                    if (ng5Var == ng5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = ic9Var.L(ex7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            hnf hnfVar2 = this.u1;
                            hnfVar2.setContentDescription(o);
                            hnfVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            rj1 rj1Var2 = this.v1;
                            if (z) {
                            }
                            hnfVar2.invalidate();
                            b = this.y3;
                            ng5VarArr = this.C3;
                            if (ng5VarArr[b] == null) {
                            }
                            z3 = false;
                            ng5Var = ng5VarArr[this.y3];
                            ng5Var2 = this.F3;
                            if (ng5Var == ng5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = fj6.M0(2131742697, null);
                        str2 = fj6.M0(2131742698, null);
                        L3 = ic9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    hnf hnfVar22 = this.u1;
                    hnfVar22.setContentDescription(o);
                    hnfVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    rj1 rj1Var22 = this.v1;
                    if (z) {
                    }
                    hnfVar22.invalidate();
                    b = this.y3;
                    ng5VarArr = this.C3;
                    if (ng5VarArr[b] == null) {
                    }
                    z3 = false;
                    ng5Var = ng5VarArr[this.y3];
                    ng5Var2 = this.F3;
                    if (ng5Var == ng5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = fj6.M0(2131742740, null);
                L4 = ic9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                hnf hnfVar222 = this.u1;
                hnfVar222.setContentDescription(o);
                hnfVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                rj1 rj1Var222 = this.v1;
                if (z) {
                }
                hnfVar222.invalidate();
                b = this.y3;
                ng5VarArr = this.C3;
                if (ng5VarArr[b] == null) {
                }
                z3 = false;
                ng5Var = ng5VarArr[this.y3];
                ng5Var2 = this.F3;
                if (ng5Var == ng5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = fj6.M0(2131742748, null);
            L5 = ic9Var.L(ex7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        hnf hnfVar2222 = this.u1;
        hnfVar2222.setContentDescription(o);
        hnfVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        rj1 rj1Var2222 = this.v1;
        if (z) {
        }
        hnfVar2222.invalidate();
        b = this.y3;
        ng5VarArr = this.C3;
        if (ng5VarArr[b] == null) {
        }
        z3 = false;
        ng5Var = ng5VarArr[this.y3];
        ng5Var2 = this.F3;
        if (ng5Var == ng5Var2) {
        }
        if (!z) {
        }
        this.n1.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0() {
        boolean z;
        if (!this.Q4) {
            ub ubVar = this.T3;
            if (ubVar.getVisibility() == 0 && ubVar.getAlpha() == 1.0f) {
                z = true;
                if (this.c4 == z) {
                    this.c4 = z;
                    this.n1.invalidate();
                    this.b.invalidate();
                    this.I1.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        if (this.c4 == z) {
        }
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        oe2 oe2Var = this.S2;
        int i = currentTime - oe2Var.b.record_start_date;
        boolean z = oe2Var.w;
        a8 a8Var = this.m3;
        if (z) {
            a8Var.setSubtext(nm.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        lj ljVar = this.J1;
        if ((ljVar == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (ljVar == null) {
                return;
            }
        }
        if (!z) {
            ru3 ru3Var = this.n4;
            nm.r(ru3Var);
            ru3Var.run();
            oe2 oe2Var = this.S2;
            qx qxVar = this.I1;
            if (oe2Var == null || oe2Var.k()) {
                qxVar.setVisibility(4);
            } else {
                qxVar.setVisibility(0);
            }
            boolean W = qe2.W(this.R2);
            a8 a8Var = this.q3;
            if (W) {
                a8Var.setText(fj6.M0(2131742898, null));
            } else {
                a8Var.setText(fj6.M0(2131742805, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (i63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            i63 i63Var = i63.f;
            this.O2 = i63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * i63Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ljVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        yf5 yf5Var = this.N1;
        yf5Var.setAlpha(f);
        yf5Var.setScaleX(interpolation);
        yf5Var.setScaleY(interpolation);
        u8 u8Var = this.L1;
        u8Var.setScaleX(f3);
        u8Var.setScaleY(f3);
        u8Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != ljVar.getVisibility()) {
            ljVar.setVisibility(i);
            u8Var.setVisibility(i);
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            te5 te5Var = this.n1;
            te5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            te5Var.invalidate();
        }
        if (i == 3) {
            L0();
            K0();
            M0();
            H0();
            this.b.invalidate();
        }
        if (i == 4) {
            K0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void G0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        a6 a6Var = this.x1;
        a6Var.setAlpha(f);
        ff5 ff5Var = this.y1;
        ff5Var.setAlpha(f);
        if (a6Var.getVisibility() != i) {
            a6Var.setVisibility(i);
            ff5Var.setVisibility(i);
            if (i == 8) {
                ef5 ef5Var = this.z1;
                if (ef5Var.isFocused()) {
                    ef5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        hnf hnfVar = this.r1;
        if (hnfVar == null || hnfVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        te5 te5Var = this.n1;
        if (sharedInstance == null) {
            hnfVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, fj6.M0(2131742847, null), false, z);
            boolean z2 = qe2.t0(this.R2) || (qe2.N(this.R2) && qe2.w(3, this.R2));
            pg5 pg5Var = (pg5) te5Var.c.get(hnfVar);
            if (pg5Var != null) {
                pg5Var.d.a(z2, z);
                hnfVar.setEnabled(z2);
            }
            hnfVar.b(true, false);
            return;
        }
        pg5 pg5Var2 = (pg5) te5Var.c.get(hnfVar);
        if (pg5Var2 != null) {
            pg5Var2.d.a(true, z);
            hnfVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            hnfVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, fj6.M0(2131742913, null), false, z);
        } else if (z4) {
            hnfVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, fj6.M0(2131742649, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            hnfVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, fj6.M0(2131742911, null), false, z);
        } else {
            hnfVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, fj6.M0(2131742649, null), false, z);
        }
        hnfVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            nm.Q3(this.T1, i);
        }
        hnf hnfVar2 = this.p1;
        if (hnfVar2.getVisibility() == 0) {
            hnfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            hnfVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        ne9 ne9Var = this.C1;
        if (ne9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            ne9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            ne9 ne9Var2 = this.C1;
            if (ne9Var2.R0 || f != 1.0f) {
                return;
            }
            ne9Var2.R0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r28.l2) > 3000) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(boolean z, boolean z2) {
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        boolean z8;
        int i2;
        boolean z9;
        hnf hnfVar;
        hnf hnfVar2;
        hnf hnfVar3;
        boolean z10;
        oe2 oe2Var = this.S2;
        hnf hnfVar4 = this.s1;
        int i3 = 6;
        if (oe2Var == null || oe2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            hnfVar4.c(R.drawable.calls_decline, -1, yle.v0(null, yle.mh, false), 0.3f, false, fj6.M0(2131751964, null), false, false);
            F1(false);
            return;
        }
        z1(z);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isConverting() || sharedInstance.isSwitchingStream()) {
            j = 0;
        } else {
            if (this.l2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.L3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                D0();
                D1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
                z4 = u3cVar == null && !u3cVar.can_self_unmute && u3cVar.muted && !C0();
                if ((z4 && this.S2.c()) || z3) {
                    z6 = false;
                    z5 = true;
                } else {
                    z5 = false;
                    z6 = true;
                }
                if (z3) {
                    z7 = !z4;
                    i = 0;
                } else {
                    z7 = false;
                    i = 1;
                }
                if (t5) {
                    z8 = z7;
                    i2 = i;
                } else {
                    z8 = false;
                    i2 = 0;
                }
                int i5 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
                ye5 ye5Var = this.S3;
                int i6 = i5 + ((ye5Var == null && ye5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                hnf hnfVar5 = this.q1;
                if (z5) {
                    hnfVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, fj6.M0(2131742899, null), !z11, z);
                    hnfVar5.b(true, false);
                }
                hnf hnfVar6 = this.o1;
                if (i2 != 0) {
                    hnfVar6.c(0, -1, 0, 1.0f, true, fj6.M0(2131742816, null), false, false);
                    hnfVar6.b(true, false);
                }
                hnf hnfVar7 = this.p1;
                if (z8) {
                    hnfVar = hnfVar6;
                    hnfVar2 = hnfVar5;
                    hnfVar3 = hnfVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        nm.Q3(this.T1, i7);
                    }
                    hnfVar2 = hnfVar5;
                    hnfVar = hnfVar6;
                    hnfVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    hnfVar3 = hnfVar7;
                    z10 = z;
                    hnfVar3.b(U0() != 1, z10);
                }
                hnf hnfVar8 = hnfVar3;
                hnfVar4.c(R.drawable.calls_decline, -1, yle.v0(null, yle.mh, false), 0.3f, false, fj6.M0(2131742774, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                hnfVar2.d(true, z10);
                hnfVar.d(true, z10);
                hnfVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        u3c u3cVar2 = (u3c) this.S2.d.f(dc7.G1(this.t2));
        if (sharedInstance.micSwitching || u3cVar2 == null || u3cVar2.can_self_unmute || !u3cVar2.muted || C0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && u3cVar2 != null && u3cVar2.muted && !isMicMute) {
                D0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                D1(0, z);
            } else {
                D1(1, z);
            }
        } else {
            D0();
            if (u3cVar2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        u3c u3cVar3 = (u3c) this.S2.d.f(dc7.G1(this.t2));
        if (u3cVar3 == null) {
        }
        if (z4) {
        }
        z5 = false;
        z6 = true;
        if (z3) {
        }
        if (t5) {
        }
        int i52 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
        ye5 ye5Var2 = this.S3;
        int i62 = i52 + ((ye5Var2 == null && ye5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        hnf hnfVar52 = this.q1;
        if (z5) {
        }
        hnf hnfVar62 = this.o1;
        if (i2 != 0) {
        }
        hnf hnfVar72 = this.p1;
        if (z8) {
        }
        hnf hnfVar82 = hnfVar3;
        hnfVar4.c(R.drawable.calls_decline, -1, yle.v0(null, yle.mh, false), 0.3f, false, fj6.M0(2131742774, null), false, false);
        if (z9) {
            G1(false);
        }
        hnfVar2.d(true, z10);
        hnfVar.d(true, z10);
        hnfVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        te5 te5Var = this.n1;
        if (z) {
            te5Var.setTranslationX(0.0f);
            te5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            te5Var.setTranslationX(fo0Var.e * nm.M(94.0f));
            te5Var.setTranslationY(0.0f);
        } else {
            te5Var.setTranslationX(0.0f);
            te5Var.setTranslationY(fo0Var.e * nm.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        bxb O0;
        k2d k2dVar;
        a01 a01Var = this.G1;
        if (a01Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            u3c u3cVar = (u3c) this.S2.P.f(j);
            if (!u3cVar.self) {
                ye5 ye5Var = this.S3;
                ye5Var.getClass();
                if (ye5Var.x.get(dc7.G1(u3cVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long G1 = dc7.G1(u3cVar.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (G1 > 0) {
                            k2dVar = mk7.w1(i3).b2(Long.valueOf(G1));
                            O0 = null;
                        } else {
                            O0 = mk7.w1(i3).O0(Long.valueOf(G1));
                            k2dVar = null;
                        }
                        if (k2dVar != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (k2dVar != null) {
                                spannableStringBuilder.append(faf.k(k2dVar, true), new s6f(nm.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new s6f(nm.o()), 0);
                            }
                        }
                    }
                    i++;
                    if (i == 2) {
                        break;
                    }
                }
            }
        }
        if (i > 0) {
            String J0 = fj6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            a01Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        a01Var.getSubtitleTextView().k(fj6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            a01Var.invalidate();
            a01Var.getSubtitleTextView().setPivotX(0.0f);
            a01Var.getSubtitleTextView().setPivotY(a01Var.getMeasuredHeight() >> 1);
            a01Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            nm.W3(a01Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        ov ovVar = this.d4;
        if (z) {
            ovVar.setTranslationX(0.0f);
            ovVar.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            ovVar.setTranslationX(fo0Var.e * nm.M(94.0f));
            ovVar.setTranslationY(0.0f);
        } else {
            ovVar.setTranslationX(0.0f);
            ovVar.setTranslationY(fo0Var.e * nm.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        oe2 oe2Var = this.S2;
        we5 we5Var = this.W2;
        if (oe2Var == null) {
            if (qe2.W(this.R2)) {
                we5Var.b(fj6.M0(2131742872, null), z);
                return;
            } else {
                we5Var.b(fj6.M0(2131742751, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(oe2Var.b.title);
        a01 a01Var = this.G1;
        if (isEmpty) {
            bxb bxbVar = this.R2;
            if (bxbVar != null && !bxbVar.title.equals(a01Var.getTitle())) {
                bxb bxbVar2 = this.R2;
                a01 a01Var2 = this.G1;
                if (z) {
                    a01Var2.S(bxbVar2.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new ae5(this, (byte) 10));
                } else {
                    a01Var2.setTitle(bxbVar2.title);
                }
                if (!qe2.W(this.R2)) {
                    we5Var.b(fj6.M0(2131742716, null), z);
                } else if (e1()) {
                    we5Var.b(this.R2.title, z);
                } else {
                    we5Var.b(fj6.M0(2131742857, null), z);
                }
            } else if (this.R2 == null) {
                a01Var.setTitle(fj6.M0(2131751746, null));
                we5Var.b(fj6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(a01Var.getTitle())) {
            oe2 oe2Var2 = this.S2;
            a01 a01Var3 = this.G1;
            if (z) {
                a01Var3.S(oe2Var2.b.title, true, 180L, null);
                a01Var.getTitleTextView().setOnClickListener(new ae5(this, (byte) 9));
            } else {
                a01Var3.setTitle(oe2Var2.b.title);
            }
            we5Var.b(this.S2.b.title, z);
        }
        bwa titleTextView = a01Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                we5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                we5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new lg5(titleTextView));
            TextView textView = we5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new lg5(textView), (Drawable) null);
            TextView nextTextView = we5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new lg5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        j4g j4gVar = this.v3;
        float V1 = nm.V1(u5 ? (1.0f - this.q5.e) * nm.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * nm.M(94.0f)) - (nm.M(104.0f) * this.S3.c)) - nm.M(91.0f), -((j4gVar.d() - this.b.getPaddingBottom()) + f + (nm.M(68.0f) * this.o5.e) + nm.M(10.0f)), j4gVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - nm.M(250.0f));
        vf6 vf6Var = this.j3;
        if (vf6Var != null) {
            i = vf6Var.getContentHeight();
            vf6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        hh5 hh5Var = this.U1;
        hh5Var.setTranslationY(V1 - f2);
        hh5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        t31 t31Var;
        if (this.H != null) {
            int M = nm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - nm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(nm.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + nm.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            o41 o41Var = o41.x;
            if (o41Var == null || (t31Var = o41Var.e) == null || t31Var.getParent() == null || t31Var.getParent().getParent() != this.H) {
                return;
            }
            t31Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * nm.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = nm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(nm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = nm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(nm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void N0() {
        nh5 nh5Var = this.N4;
        if (nh5Var != null) {
            nh5Var.a.setRoundCorners(nm.M(8.0f));
            nh5 nh5Var2 = this.N4;
            nh5Var2.h = false;
            nh5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        ui5 ui5Var = this.L4;
        if (ui5Var != null && !this.P4 && ui5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        ui5 ui5Var2 = this.L4;
        if (ui5Var2 != null) {
            ui5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        sg5 sg5Var = this.O4;
        if (sg5Var != null) {
            sg5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // dz0
    public final ArrayList O() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (this.Q4 || !this.X3) {
            return;
        }
        if (z) {
            this.Q4 = true;
            o1(false, this.L4);
            return;
        }
        N0();
        this.b.removeView(this.W3);
        this.W3 = null;
        this.r4.setVisibility(8);
        this.b.invalidate();
        this.X3 = false;
        this.Q1.X = true;
        this.I1.invalidate();
        this.T3.setVisibility(8);
        if (this.k2) {
            this.k2 = false;
            z0(true);
        }
        E0();
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = yle.th;
            iArr[0] = yle.v0(null, i2, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.uh, false), yle.v0(null, yle.ih, false));
            iArr[2] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = yle.v0(null, yle.sh, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.hh, false), yle.v0(null, yle.ih, false));
            iArr[2] = yle.v0(null, yle.gh, false);
        } else if (i == 1) {
            iArr[0] = yle.v0(null, yle.ph, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.kh, false), yle.v0(null, yle.lh, false));
            iArr[2] = yle.v0(null, yle.jh, false);
        } else if (d1(i)) {
            iArr[0] = yle.v0(null, yle.Th, false);
            iArr[1] = yle.v0(null, yle.Uh, false);
            iArr[2] = yle.v0(null, yle.Vh, false);
        } else {
            int i3 = yle.th;
            iArr[0] = yle.v0(null, i3, false);
            iArr[1] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.vh, false), yle.v0(null, yle.wh, false));
            iArr[2] = nm.U0(this.M3, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = so2.f(0.5f, yle.v0(null, yle.Rh, false), yle.v0(null, yle.Th, false));
        } else if (i == 1) {
            iArr[3] = so2.f(0.75f, yle.v0(null, yle.kh, false), so2.f(0.5f, yle.v0(null, yle.oh, false), yle.v0(null, yle.qh, false)));
        } else {
            iArr[3] = so2.f(0.5f, yle.v0(null, yle.sh, false), yle.v0(null, yle.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(pe2 pe2Var) {
        pe2 pe2Var2;
        if (pe2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ye5 ye5Var = this.S3;
            if (ye5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            qx qxVar = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (pe2Var == null) {
                    if (qxVar.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = qxVar.getViewTreeObserver();
                        qf5 qf5Var = new qf5(this, b2);
                        this.h4 = qf5Var;
                        viewTreeObserver.addOnPreDrawListener(qf5Var);
                        return;
                    }
                    qxVar.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = qxVar.getViewTreeObserver();
                    qf5 qf5Var2 = new qf5(this, objArr == true ? 1 : 0);
                    this.h4 = qf5Var2;
                    viewTreeObserver2.addOnPreDrawListener(qf5Var2);
                    return;
                }
                ov ovVar = this.d4;
                if (ovVar.getVisibility() == 0) {
                    ye5Var.h(pe2Var);
                    nm.a4(ovVar);
                    return;
                }
                ovVar.setVisibility(0);
                tg5 tg5Var = this.g4;
                tg5Var.G(ovVar, false);
                this.k2 = true;
                if (!ye5Var.b) {
                    ArrayList arrayList = tg5Var.e;
                    xb6 xb6Var = (xb6) ovVar.getLayoutManager();
                    if (xb6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((pe2) arrayList.get(i)).equals(pe2Var)) {
                                xb6Var.g1(i, nm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = qxVar.getViewTreeObserver();
                y yVar = new y(this, pe2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            ni5 ni5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (pe2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    nh5 nh5Var = (nh5) arrayList4.get(i2);
                    ug5 ug5Var = nh5Var.c;
                    if (ug5Var != null) {
                        ug5Var.setRenderer(null);
                        sg5 sg5Var = nh5Var.d;
                        if (sg5Var != null) {
                            sg5Var.setRenderer(null);
                        }
                        ug5 ug5Var2 = nh5Var.e;
                        if (ug5Var2 != null) {
                            ug5Var2.setRenderer(null);
                        }
                        arrayList2.add(nh5Var.x);
                        nh5Var.b(false);
                        nh5Var.animate().alpha(0.0f).setListener(new mf5(this, nh5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                ni5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    nh5 nh5Var2 = (nh5) arrayList4.get(i3);
                    if (nh5Var2.e != null && ((pe2Var2 = nh5Var2.x) == null || !pe2Var2.equals(pe2Var))) {
                        arrayList2.add(nh5Var2.x);
                        nh5Var2.b(false);
                        sg5 sg5Var2 = nh5Var2.d;
                        if (sg5Var2 != null) {
                            sg5Var2.setRenderer(null);
                        }
                        ug5 ug5Var3 = nh5Var2.c;
                        if (ug5Var3 != null) {
                            ug5Var3.setRenderer(null);
                        }
                        nh5Var2.animate().alpha(0.0f).setListener(new mf5(this, nh5Var2, b2));
                    }
                }
                this.E4 = true;
                ni5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    nm.h3(new va5(this, arrayList2, b));
                }
            }
            boolean z2 = !ye5Var.b;
            ViewTreeObserver viewTreeObserver4 = qxVar.getViewTreeObserver();
            vq1 vq1Var = new vq1(this, pe2Var, z2);
            this.h4 = vq1Var;
            viewTreeObserver4.addOnPreDrawListener(vq1Var);
        }
    }

    public final int U0() {
        Integer num = this.m5;
        if (num != null) {
            return num.intValue();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0;
        }
        int currentAudioRoute = sharedInstance.getCurrentAudioRoute();
        if (currentAudioRoute != 0) {
            return currentAudioRoute != 1 ? 2 : 0;
        }
        return 1;
    }

    public final long V0() {
        bxb bxbVar = this.R2;
        if (bxbVar == null) {
            return 0L;
        }
        return bxbVar.id;
    }

    public final void W0(boolean z) {
        o2c o2cVar;
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !qe2.t0(O0)) {
            dxb P0 = mk7.w1(i2).P0(V0());
            String K = qe2.K(this.R2, false);
            String q = !TextUtils.isEmpty(K) ? zt6.q(mk7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (o2cVar = P0.exported_invite) == null) ? null : o2cVar.link;
            if (!TextUtils.isEmpty(q)) {
                k1(null, q, true, z);
                return;
            }
            zzd zzdVar = new zzd();
            zzdVar.peer = mk7.o1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(zzdVar, new mk1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                uae uaeVar = new uae();
                oe2 oe2Var = this.S2;
                uaeVar.call = oe2Var.h(oe2Var.a);
                uaeVar.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(uaeVar, new ie5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            ye5 ye5Var = this.S3;
            if (ye5Var.b) {
                return ye5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.b.removeView(undoViewArr[0]);
            this.b.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void Z0() {
        VoIPService sharedInstance;
        if (this.m2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        byte b = 1;
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        oe2 oe2Var = this.S2;
        if (oe2Var == null) {
            oe2 oe2Var2 = sharedInstance.groupCall;
            this.S2 = oe2Var2;
            this.g4.c = oe2Var2;
            this.S3.setGroupCall(oe2Var2);
            oe2Var = this.S2;
            this.f4.c = oe2Var;
        }
        hh5 hh5Var = this.U1;
        if (hh5Var != null) {
            hh5Var.J0(this.m1.a, oe2Var.h(false));
        }
        this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((u3c) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        yf5 yf5Var = this.N1;
        if (yf5Var == null || yf5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, yle.v0(null, yle.mh, false), 0.3f, false, fj6.M0(2131742774, null), false, true);
        G1(true);
        this.q3.setText(fj6.M0(qe2.W(this.R2) ? 2131742891 : 2131742790, null));
        qx qxVar = this.I1;
        qxVar.setVisibility(0);
        r7 r7Var = this.b3;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qxVar, (Property<qx, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qxVar, (Property<qx, Float>) View.TRANSLATION_Y, nm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yf5Var, (Property<yf5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yf5Var, (Property<yf5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yf5Var, (Property<yf5, Float>) property, 0.0f);
        bwa bwaVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property, 0.0f);
        bwa bwaVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(bwaVar2, (Property<bwa, Float>) property2, 0.0f), ObjectAnimator.ofFloat(bwaVar2, (Property<bwa, Float>) property3, 0.0f), ObjectAnimator.ofFloat(bwaVar2, (Property<bwa, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(i63.g);
        animatorSet.addListener(new jf5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            j5 j5Var = this.m1;
            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                ze[] zeVarArr = {new ze(3, null, getContext())};
                dbe dbeVar = new dbe();
                dbeVar.users = new ArrayList<>();
                oe2 oe2Var = this.S2;
                dbeVar.call = oe2Var.h(oe2Var.a);
                tbc tbcVar = new tbc();
                tbcVar.user_id = b2.id;
                tbcVar.access_hash = b2.access_hash;
                dbeVar.users.add(tbcVar);
                int sendRequest = ConnectionsManager.getInstance(j5Var.a).sendRequest(dbeVar, new ne5(this, j, zeVarArr, b2, z, dbeVar));
                if (sendRequest != 0) {
                    nm.i3(new nb5(this, zeVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = nm.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - nm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        u3c u3cVar;
        u3c u3cVar2;
        pe2 pe2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = ex7.x2;
        qx qxVar = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            oe2 oe2Var = this.S2;
            if (oe2Var == null || oe2Var.b.id != l.longValue()) {
                return;
            }
            oe2 oe2Var2 = this.S2;
            if (oe2Var2.b instanceof b4c) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            j5 j5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !oe2Var2.k())) {
                try {
                    Intent intent = new Intent(this.a2, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", V0());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.T2);
                    intent.putExtra("peerChannelId", this.Q2.channel_id);
                    intent.putExtra("peerChatId", this.Q2.chat_id);
                    intent.putExtra("peerUserId", this.Q2.user_id);
                    intent.putExtra("hash", this.U2);
                    intent.putExtra("peerAccessHash", this.Q2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", j5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                nm.i3(new ce5(this, b4), 3000L);
            }
            if (e1() && !this.S2.k()) {
                if (this.n2) {
                    return;
                }
                this.n2 = true;
                dismiss();
                return;
            }
            if (!this.m2 && VoIPService.getSharedInstance() != null) {
                this.S2.b(false);
                Z0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            A1();
            int childCount = qxVar.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = qxVar.getChildAt(i5);
                if (childAt instanceof ui5) {
                    ((ui5) childAt).a(true, false);
                }
            }
            if (this.L4 != null) {
                this.k2 = true;
            } else {
                z0(true);
            }
            I1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.y3 == 4;
            H1(true, booleanValue);
            J1(true);
            if (z && ((b = this.y3) == 1 || b == 0)) {
                Y0().j(38, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playAllowTalkSound();
                }
            }
            if (objArr.length >= 4) {
                Long l2 = (Long) objArr[3];
                long longValue = l2.longValue();
                if (longValue != 0) {
                    if (c1() && (sharedInstance = VoIPService.getSharedInstance()) != null && longValue == sharedInstance.convertingFromCallWithUserId) {
                        return;
                    }
                    try {
                        ArrayList arrayList = mk7.w1(j5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((g0c) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (gj3.D(longValue)) {
                        k2d b22 = mk7.w1(j5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || faf.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !qe2.r0(O0) || O0.verified || i4 != 0) {
                            Y0().k(0L, 44, O0, this.R2, null, null);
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
        if (i == ex7.z2) {
            ye5 ye5Var = this.S3;
            if (ye5Var.b && this.S2 != null) {
                boolean c = ye5Var.c();
                oe2 oe2Var3 = this.S2;
                if (oe2Var3 != null && ye5Var.b && (pe2Var = ye5Var.e) != null && oe2Var3.d.f(dc7.G1(pe2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    pe2 pe2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        pe2 pe2Var3 = (pe2) arrayList2.get(i4);
                        if (this.S2.P.g(dc7.G1(pe2Var3.a.peer), null) != null) {
                            u3c u3cVar3 = pe2Var3.a;
                            if (!u3cVar3.muted_by_you && ye5Var.d != dc7.G1(u3cVar3.peer)) {
                                pe2Var2 = pe2Var3;
                            }
                        }
                        i4++;
                    }
                    if (pe2Var2 != null) {
                        R0(pe2Var2);
                    }
                }
            }
            ye5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == ex7.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == ex7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = qk.K(getContext(), fj6.M0(2131742716, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? qe2.W(this.R2) ? fj6.M0(2131742862, null) : fj6.M0(2131742729, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? qe2.W(this.R2) ? fj6.M0(2131742888, null) : fj6.M0(2131742780, null) : h50.k(new StringBuilder(fj6.M0(2131751028, null)), "\n", str));
                K.i(new he5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == ex7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = dc7.G1(this.t2);
            oe2 oe2Var4 = this.S2;
            if (oe2Var4 == null || dxbVar.id != (-G1) || (u3cVar2 = (u3c) oe2Var4.d.f(G1)) == null) {
                return;
            }
            u3cVar2.about = dxbVar.about;
            z0(true);
            nm.a4(qxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).k(fj6.M0(TextUtils.isEmpty(u3cVar2.about) ? 2131742916 : 2131742826, null), TextUtils.isEmpty(u3cVar2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ex7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == ex7.C2) {
            int childCount2 = qxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                ci9 J = qxVar.J(qxVar.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof ui5) {
                        ui5 ui5Var = (ui5) view;
                        if (ui5Var.getParticipant() != null) {
                            ui5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == ex7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = dc7.G1(this.t2);
            if (this.S2 == null || G12 != l3.longValue() || (u3cVar = (u3c) this.S2.d.f(G12)) == null) {
                return;
            }
            u3cVar.about = ((l2d) objArr[1]).about;
            z0(true);
            nm.a4(qxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).k(fj6.M0(TextUtils.isEmpty(u3cVar.about) ? 2131742917 : 2131742827, null), TextUtils.isEmpty(u3cVar.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ex7.l0) {
            z0(true);
            nm.a4(qxVar);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = mk7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            nm.a4(qxVar);
            return;
        }
        if (i == ex7.A2) {
            lf5 lf5Var = this.s2;
            if (lf5Var != null) {
                lf5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == ex7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            cg5 cg5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            cg5Var.b(strArr);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        ik5 ik5Var = this.x3;
        if (ik5Var != null) {
            ik5Var.dismiss();
        }
        this.k2 = true;
        ex7.e().k(ex7.G2, new Object[0]);
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        ex7.f(i).n(this, ex7.O0);
        ex7.f(i2).n(this, ex7.x2);
        ex7.f(i2).n(this, ex7.V);
        ex7.f(i2).n(this, ex7.w1);
        ex7.f(i2).n(this, ex7.C2);
        ex7.f(i2).n(this, ex7.G0);
        ex7.f(i2).n(this, ex7.l0);
        ex7.f(i2).n(this, 2);
        ex7.f(i2).n(this, ex7.A2);
        ex7.f(i2).n(this, ex7.z2);
        ex7.f(i2).n(this, ex7.Y3);
        ex7.e().n(this, ex7.W4);
        ex7.e().n(this, ex7.E2);
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.a2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.a2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                Y0().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        oe2 oe2Var = this.S2;
        return oe2Var != null && oe2Var.b.rtmp_stream;
    }

    public final void f1(LaunchActivity launchActivity, oe2 oe2Var, View view, int i) {
        bxb bxbVar;
        final Long l;
        boolean z;
        final ne2 ne2Var;
        if (view instanceof ug5) {
            R0(((ug5) view).getParticipant());
            return;
        }
        if (view instanceof ui5) {
            w1((ui5) view);
            return;
        }
        boolean z2 = view instanceof vg5;
        final byte b = 0;
        final byte b2 = 1;
        jg5 jg5Var = this.H1;
        if (!z2) {
            if (i != jg5Var.x) {
                if (i != jg5Var.y) {
                    if (i == jg5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                oe2 oe2Var2 = this.S2;
                if (oe2Var2 == null || oe2Var2.b == null) {
                    return;
                }
                naf nafVar = new naf(launchActivity, this.a, new x73());
                oe2 oe2Var3 = this.S2;
                nafVar.r2.addAll(oe2Var3 != null ? (Collection) Collection.-EL.stream(oe2Var3.e).map(new v10((byte) 8)).collect(Collectors.toSet()) : null);
                nafVar.b1(false, true);
                nafVar.q2 = new ce5(this, (byte) 9);
                nafVar.b1(false, true);
                nafVar.s2 = new kg2((Object) this, (Object) oe2Var, (byte) 26);
                nafVar.show();
                return;
            }
            if (qe2.T(this.R2) && (bxbVar = this.R2) != null && !bxbVar.megagroup && qe2.t0(bxbVar)) {
                W0(false);
                return;
            }
            j5 j5Var = this.m1;
            dxb P0 = mk7.w1(j5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = j5Var.a;
                bxb bxbVar2 = this.R2;
                oe2 oe2Var4 = this.S2;
                ik5 ik5Var = new ik5(context, i2, bxbVar2, P0, oe2Var4.d, oe2Var4.n);
                this.x3 = ik5Var;
                ik5Var.setOnDismissListener(new he5(this, (byte) 3));
                ik5 ik5Var2 = this.x3;
                ik5Var2.Z1 = new qe5(this);
                ik5Var2.show();
                return;
            }
            return;
        }
        vg5 vg5Var = (vg5) view;
        if (vg5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", vg5Var.getUser().id);
                if (vg5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - jg5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - jg5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - jg5Var.f;
                    if (this.k2) {
                        if (i5 >= 0) {
                            ArrayList arrayList = this.y2;
                            if (i5 < arrayList.size()) {
                                l = (Long) arrayList.get(i5);
                                z = false;
                            }
                        }
                        l = null;
                        z = false;
                    } else {
                        if (i5 >= 0 && i5 < this.S2.j.size()) {
                            l = (Long) this.S2.j.get(i5);
                            z = false;
                        }
                        l = null;
                        z = false;
                    }
                    if (!z || (ne2Var = (ne2) this.S2.k.get(l)) == null) {
                    }
                    h16 I = h16.I(this.c, this.K0, vg5Var);
                    I.l(R.drawable.msg_endcall, fj6.M0(2131749102, null), new Runnable(this) { // from class: ke5
                        public final /* synthetic */ og5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ne2 ne2Var2 = ne2Var;
                            final og5 og5Var = this.b;
                            final byte b5 = 1;
                            og5Var.getClass();
                            switch (b3) {
                                case 0:
                                    mae maeVar = new mae();
                                    maeVar.msg_id = ne2Var2.a;
                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(maeVar, new RequestDelegate() { // from class: le5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            og5 og5Var2 = og5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    oe2 oe2Var5 = og5Var.S2;
                                    if (oe2Var5 != null) {
                                        ne2Var2.b = false;
                                        oe2Var5.k.put(l2, ne2Var2);
                                        og5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    mae maeVar2 = new mae();
                                    maeVar2.msg_id = ne2Var2.a;
                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(maeVar2, new RequestDelegate() { // from class: le5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            og5 og5Var2 = og5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ne2Var2.a));
                                    mk7.w1(og5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    oe2 oe2Var6 = og5Var.S2;
                                    if (oe2Var6 != null) {
                                        oe2Var6.j.remove(l2);
                                        og5Var.S2.n.remove(l2);
                                        og5Var.S2.k.remove(l2);
                                        og5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ne2Var.a());
                    I.b(R.drawable.msg_remove, fj6.M0(2131749113, null), new Runnable(this) { // from class: ke5
                        public final /* synthetic */ og5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ne2 ne2Var2 = ne2Var;
                            final og5 og5Var = this.b;
                            final byte b5 = 1;
                            og5Var.getClass();
                            switch (b3) {
                                case 0:
                                    mae maeVar = new mae();
                                    maeVar.msg_id = ne2Var2.a;
                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(maeVar, new RequestDelegate() { // from class: le5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            og5 og5Var2 = og5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    oe2 oe2Var5 = og5Var.S2;
                                    if (oe2Var5 != null) {
                                        ne2Var2.b = false;
                                        oe2Var5.k.put(l2, ne2Var2);
                                        og5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    mae maeVar2 = new mae();
                                    maeVar2.msg_id = ne2Var2.a;
                                    ConnectionsManager.getInstance(og5Var.a).sendRequest(maeVar2, new RequestDelegate() { // from class: le5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            og5 og5Var2 = og5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof y1d)) {
                                                        og5Var2.getClass();
                                                        break;
                                                    } else {
                                                        mk7.w1(og5Var2.a).d4((y1d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ne2Var2.a));
                                    mk7.w1(og5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    oe2 oe2Var6 = og5Var.S2;
                                    if (oe2Var6 != null) {
                                        oe2Var6.j.remove(l2);
                                        og5Var.S2.n.remove(l2);
                                        og5Var.S2.k.remove(l2);
                                        og5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(yle.a0(nm.M(8.0f), nm.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - jg5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - jg5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // dz0
    public final boolean g0() {
        s5 = true;
        ex7.e().k(ex7.G2, new Object[0]);
        th5.k(getContext());
        return false;
    }

    public final void g1(dz0 dz0Var, ze zeVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof yv1) {
            boolean pa = ((yv1) eVar).pa();
            this.p2 = true;
            this.q2 = true;
            nm.i3(new di((Object) dz0Var, (Object) editTextBoldCursor, z, (Object) zeVar, (byte) 20), pa ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (dz0Var != null) {
            dz0Var.s0(true);
        } else if (zeVar != null) {
            zeVar.l(true);
        }
        if (z) {
            nm.i3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((nh5) arrayList.get(i)).j(false);
        }
        xf5 xf5Var = this.D1;
        dxf dxfVar = xf5Var.w;
        if (dxfVar != null) {
            dxfVar.b(false);
        }
        xf5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        ov ovVar = this.d4;
        if (ovVar.getVisibility() == 0) {
            this.g4.G(ovVar, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((nh5) arrayList.get(i)).j(true);
        }
        xf5 xf5Var = this.D1;
        dxf dxfVar = xf5Var.w;
        if (dxfVar != null) {
            dxfVar.b(true);
        }
        xf5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        String str4;
        String str5;
        if (e1() && str != null) {
            str2 = null;
        }
        if (z2) {
            if (str == null) {
                str = str2;
            }
            nm.g(str);
            if (nm.H3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof yv1) {
                z3 = ((yv1) eVar).pa();
                this.q2 = true;
                this.p2 = true;
                if (str == null && str2 == null) {
                    str4 = str;
                    str3 = null;
                } else {
                    str3 = str;
                    str4 = str2;
                }
                if (str3 == null || !z) {
                    str5 = str4;
                } else {
                    str5 = qe2.W(this.R2) ? fj6.a0("VoipChannelInviteText", null, 2131742890, str4) : fj6.a0("VoipGroupInviteText", null, 2131742782, str4);
                }
                sf5 sf5Var = new sf5(this, getContext(), str5, str3, str4, str3);
                this.j2 = sf5Var;
                sf5Var.m2 = new df5(this);
                sf5Var.setOnDismissListener(new he5(this, (byte) 2));
                nm.i3(new ce5(this, (byte) 6), !z3 ? 200L : 0L);
            }
        }
        z3 = false;
        if (str == null) {
        }
        str3 = str;
        str4 = str2;
        if (str3 == null) {
        }
        str5 = str4;
        sf5 sf5Var2 = new sf5(this, getContext(), str5, str3, str4, str3);
        this.j2 = sf5Var2;
        sf5Var2.m2 = new df5(this);
        sf5Var2.setOnDismissListener(new he5(this, (byte) 2));
        nm.i3(new ce5(this, (byte) 6), !z3 ? 200L : 0L);
    }

    public final void l1() {
        oe2 oe2Var = this.S2;
        if (oe2Var == null || oe2Var.b == null) {
            return;
        }
        ze zeVar = new ze(3, null, getContext());
        zeVar.r(300L);
        uae uaeVar = new uae();
        z6c z6cVar = new z6c();
        uaeVar.call = z6cVar;
        r3c r3cVar = this.S2.b;
        z6cVar.id = r3cVar.id;
        z6cVar.access_hash = r3cVar.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(uaeVar, new dp0((Object) this, (Object) zeVar, (Object) uaeVar, (byte) 29));
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(yle.v0(null, yle.xh, false));
            }
            r7 r7Var = this.a3;
            if (r7Var != null) {
                int i = yle.Qg;
                r7Var.P(yle.v0(null, i, false), false);
                r7Var.P(yle.v0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(yle.v0(null, yle.Ng, false));
            }
            int v0 = yle.v0(null, yle.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, yle.v0(null, yle.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], java.lang.String, re, ule] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, ule] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void n1(u3c u3cVar, final long j, int i) {
        String str;
        ?? r14;
        TextView textView;
        int i2;
        String str2;
        String str3;
        ?? r15;
        int i3;
        String str4;
        int i4;
        EditText editText;
        boolean z;
        FrameLayout frameLayout;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            j5 j5Var = this.m1;
            TLObject b2 = j > 0 ? mk7.w1(j5Var.a).b2(Long.valueOf(j)) : mk7.w1(j5Var.a).O0(Long.valueOf(-j));
            byte b = 8;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(b2, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, b2, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = yle.Yg;
                ze zeVar = alertDialog$Builder.a;
                zeVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = yle.Qg;
                ane.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.s(nm.M(12.0f));
                cg0 cg0Var = new cg0(getContext());
                cg0Var.setRoundRadius(nm.M(20.0f));
                frameLayout2.addView(cg0Var, euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                sd0Var.q(b2);
                boolean z2 = b2 instanceof k2d;
                if (z2) {
                    k2d k2dVar = (k2d) b2;
                    cg0Var.g(k2dVar, sd0Var);
                    str = faf.k(k2dVar, true);
                } else {
                    bxb bxbVar = (bxb) b2;
                    cg0Var.g(bxbVar, sd0Var);
                    str = bxbVar.title;
                }
                TextView textView3 = new TextView(getContext());
                sh4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((fj6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                bxb bxbVar2 = this.R2;
                String str5 = bxbVar2 != null ? bxbVar2.title : "";
                if (i != 2) {
                    textView3.setText(fj6.M0(2131742812, null));
                    y69.q(null, null, 2131742813, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(fj6.M0(2131742831, null));
                    y69.q(null, null, 2131742832, new Object[]{str}, textView2);
                } else {
                    textView3.setText(fj6.M0(2131742755, null));
                    if (qe2.W(this.R2)) {
                        y69.q(null, null, 2131742874, new Object[]{str, str5}, textView2);
                    } else {
                        y69.q(null, null, 2131742756, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = fj6.a0;
                frameLayout2.addView(textView3, euh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(fj6.M0(2131742721, null), new jx3(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder.j(fj6.M0(2131742814, null), new hu0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(fj6.M0(2131752532, r14), r14);
                zeVar.k(yle.v0(r14, yle.dh, false));
                zeVar.show();
                if (i != 2 || (textView = (TextView) zeVar.d(-1)) == null) {
                    return;
                }
                ane.X(textView, yle.eh, r14);
                return;
            }
            byte b3 = 6;
            if (i == 6) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.u0(new yv1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof yv1) && ((yv1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new yv1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            if (i == 9) {
                qu5 qu5Var = this.Z3;
                if (qu5Var == null || !qu5Var.g()) {
                    k2d f = t9f.h(j5Var.a).f();
                    qu5 qu5Var2 = new qu5(0, true, true);
                    this.Z3 = qu5Var2;
                    qu5Var2.L = true;
                    qu5Var2.V = true;
                    qu5Var2.K = true;
                    qu5Var2.N = true;
                    qu5Var2.W = true;
                    qu5Var2.a = this.a2.O().getLastFragment();
                    qu5 qu5Var3 = this.Z3;
                    zf5 zf5Var = new zf5(this, j);
                    this.a4 = zf5Var;
                    qu5Var3.b = zf5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    qu5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ce5(this, b), new h5(b3), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = u3cVar.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? fj6.M0(2131743180, null) : fj6.M0(2131751382, null);
                final ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M0;
                zeVar2.X = fj6.M0(j > 0 ? 2131742806 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (mk7.w1(i7).P0(j2) == null) {
                        mk7.w1(i7).h3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = yle.Qg;
                ane.X(editText2, i8, null);
                editText2.setHint(j > 0 ? fj6.M0(2131743180, null) : fj6.M0(2131751382, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(yle.R(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : ex7.d4;
                hj hjVar = new hj(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = hjVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(yle.v0(null, yle.v6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, euh.d(20, 20.0f, fj6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(fj6.a0 ? nm.M(24.0f) : 0, nm.M(8.0f), fj6.a0 ? 0 : nm.M(24.0f), nm.M(8.0f));
                editText2.addTextChangedListener(new ij(i9, numberTextView));
                nm.Y3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final ch chVar = new ch(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(fj6.M0(2131745475, null), chVar);
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                zeVar2.R = new mg(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, euh.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                nm.J3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: dh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ze zeVar3 = zeVar2;
                            if (zeVar3.isShowing()) {
                                chVar.u(zeVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                zeVar2.k(yle.v0(null, yle.dh, false));
                zeVar2.show();
                zeVar2.p(yle.v0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, b2, 35);
                    sharedInstance.setParticipantVolume(u3cVar, 0);
                    return;
                }
                if ((u3cVar.flags & 128) == 0 || u3cVar.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, null, null, null);
                } else {
                    u3cVar.volume = 10000;
                    u3cVar.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(u3cVar, qe2.H(u3cVar));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = qk.a;
            if (gj3.D(j)) {
                k2d b22 = mk7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = mk7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742825;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742824;
            }
            String M02 = fj6.M0(i3, r15);
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.V = M02;
            LinearLayout j3 = y69.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = yle.Qg;
            ane.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(fj6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742823;
            }
            editText3.setHint(fj6.M0(i4, str4));
            editText3.setBackground(yle.R(context2));
            editText3.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                ane.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(fj6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(fj6.M0(2131748668, null));
                editText.setBackground(yle.R(context2));
                editText.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            } else {
                editText = null;
            }
            nm.J3(editText3);
            j3.addView(editText3, euh.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, euh.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            xg xgVar = new xg(editText3, j, i10, editText4);
            alertDialog$Builder3.j(fj6.M0(2131745475, null), xgVar);
            alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
            byte b4 = 0;
            zeVar3.R = new yg(editText3, editText4, b4);
            zeVar3.k(yle.v0(null, yle.dh, false));
            zeVar3.show();
            zeVar3.p(yle.v0(null, i11, false));
            zg zgVar = new zg(zeVar3, xgVar, b4);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(zgVar);
            } else {
                editText3.setOnEditorActionListener(zgVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o1(boolean z, ui5 ui5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        nh5 nh5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        nh5 nh5Var2;
        nh5 nh5Var3;
        float paddingLeft = this.b.getPaddingLeft() + nm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + nm.M(14.0f);
        boolean z3 = this.P4;
        af5 af5Var = this.k1;
        qx qxVar = this.I1;
        if (z3) {
            f2 = (qxVar.getX() + (ui5Var.getX() + ui5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (qxVar.getY() + (ui5Var.getY() + ui5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = ui5Var.getAvatarImageView().getMeasuredHeight() / qxVar.getMeasuredWidth();
            i = (int) ((ui5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (af5Var.H0.k(af5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            ug5 ug5Var = this.M4;
            ye5 ye5Var = this.S3;
            if (ug5Var == null || !z2) {
                sg5 sg5Var = this.O4;
                if (sg5Var != null) {
                    nh5 nh5Var4 = this.N4;
                    ov ovVar = this.d4;
                    if (nh5Var4 == null) {
                        float x = (ye5Var.getX() + (ovVar.getX() + (this.O4.getX() + sg5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ye5Var.getY() + (ovVar.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / qxVar.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (nh5Var = this.N4) != null) {
                            nh5Var.invalidate();
                            ye5Var.invalidate();
                            nh5 nh5Var5 = this.N4;
                            nh5Var5.h = false;
                            nh5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (ye5Var.getX() + (ovVar.getX() + sg5Var.getX())) - paddingLeft;
                        f = (ye5Var.getY() + (ovVar.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    nh5Var.invalidate();
                    ye5Var.invalidate();
                    nh5 nh5Var52 = this.N4;
                    nh5Var52.h = false;
                    nh5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (qxVar.getX() + ug5Var.getX()) - paddingLeft;
                f = ((qxVar.getY() + this.M4.getY()) + nm.M(2.0f)) - paddingTop;
                i = 0;
                f2 = x2;
            }
            f3 = 1.0f;
            if (!this.D4) {
            }
        }
        final float f6 = f;
        final float f7 = f3;
        final int i2 = i;
        ze5 ze5Var = this.s4;
        if (z) {
            cf5 cf5Var = this.r4;
            cf5Var.setScaleX(f7);
            cf5Var.setScaleY(f7);
            cf5Var.setTranslationX(f2);
            cf5Var.setTranslationY(f6);
            ze5Var.setAlpha(0.0f);
        }
        af5Var.N(i2, i2);
        if (this.Y3) {
            ub ubVar = this.T3;
            if (z) {
                ubVar.setAlpha(0.0f);
            }
            nu8.t(ubVar.animate(), z ? 1.0f : 0.0f, 220L);
        }
        nu8.t(ze5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (nh5Var3 = this.N4) != null) {
            nh5Var3.h = false;
            nh5Var3.j(true);
            if (af5Var.H0.k(af5Var.getCurrentItem()) != 0) {
                jh5 jh5Var = this.N4.a;
                jh5Var.I = false;
                c = 0;
                jh5Var.J = 0L;
                this.M4 = null;
                if (z) {
                    f4 = 1.0f;
                    f5 = 0.0f;
                } else {
                    f4 = 0.0f;
                    f5 = 1.0f;
                }
                float[] fArr = new float[2];
                fArr[c] = f4;
                fArr[1] = f5;
                ofFloat = ValueAnimator.ofFloat(fArr);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ee5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        og5 og5Var = og5.this;
                        og5Var.V3 = floatValue;
                        og5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        cf5 cf5Var2 = og5Var.r4;
                        cf5Var2.setScaleX(f8);
                        cf5Var2.setScaleY(f8);
                        cf5Var2.setTranslationX((1.0f - og5Var.V3) * f2);
                        cf5Var2.setTranslationY((1.0f - og5Var.V3) * f6);
                        if (!og5Var.Y3) {
                            og5Var.K4.setAlpha((int) (og5Var.V3 * 100.0f));
                        }
                        nh5 nh5Var6 = og5Var.N4;
                        if (nh5Var6 != null) {
                            nh5Var6.a.setRoundCorners((1.0f - og5Var.V3) * nm.M(8.0f));
                        }
                        cf5Var2.invalidate();
                        og5Var.b.invalidate();
                        af5 af5Var2 = og5Var.k1;
                        int i3 = (int) ((1.0f - og5Var.V3) * i2);
                        af5Var2.N(i3, i3);
                    }
                });
                this.R4 = ex7.f(this.m1.a).p(new int[]{ex7.d0, ex7.a2, ex7.C}, this.R4, true);
                nh5Var2 = this.M4 != null ? this.N4 : null;
                if (nh5Var2 != null) {
                    nh5Var2.f = true;
                }
                ofFloat.addListener(new yx((Object) this, (Object) nh5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(i63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(i63.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    jh5 jh5Var2 = this.N4.a;
                    if (jh5Var2.I) {
                        jh5Var2.K.add(ofFloat);
                    } else {
                        ofFloat.start();
                    }
                }
                E0();
            }
        }
        c = 0;
        if (z) {
        }
        float[] fArr2 = new float[2];
        fArr2[c] = f4;
        fArr2[1] = f5;
        ofFloat = ValueAnimator.ofFloat(fArr2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ee5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og5 og5Var = og5.this;
                og5Var.V3 = floatValue;
                og5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                cf5 cf5Var2 = og5Var.r4;
                cf5Var2.setScaleX(f8);
                cf5Var2.setScaleY(f8);
                cf5Var2.setTranslationX((1.0f - og5Var.V3) * f2);
                cf5Var2.setTranslationY((1.0f - og5Var.V3) * f6);
                if (!og5Var.Y3) {
                    og5Var.K4.setAlpha((int) (og5Var.V3 * 100.0f));
                }
                nh5 nh5Var6 = og5Var.N4;
                if (nh5Var6 != null) {
                    nh5Var6.a.setRoundCorners((1.0f - og5Var.V3) * nm.M(8.0f));
                }
                cf5Var2.invalidate();
                og5Var.b.invalidate();
                af5 af5Var2 = og5Var.k1;
                int i3 = (int) ((1.0f - og5Var.V3) * i2);
                af5Var2.N(i3, i3);
            }
        });
        this.R4 = ex7.f(this.m1.a).p(new int[]{ex7.d0, ex7.a2, ex7.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (nh5Var2 != null) {
        }
        ofFloat.addListener(new yx((Object) this, (Object) nh5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(i63.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        E0();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        qx qxVar = this.I1;
        if (qxVar.getVisibility() == 0) {
            nm.a4(qxVar);
        }
        ov ovVar = this.d4;
        if (ovVar.getVisibility() == 0) {
            nm.a4(ovVar);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((nh5) arrayList.get(i)).j(true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        lf5 lf5Var = this.s2;
        if (lf5Var != null) {
            lf5Var.a(false, false);
            return;
        }
        if (this.X3) {
            P0(true);
        } else if (this.S3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((nh5) arrayList.get(i)).j(true);
        }
        lf5 lf5Var = this.s2;
        if (lf5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        lf5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.L3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        y6c h;
        this.z1.setText("");
        oe2 oe2Var = this.S2;
        if (oe2Var == null || oe2Var.b == null || (h = oe2Var.h(oe2Var.a)) == null) {
            return;
        }
        oe2 oe2Var2 = this.S2;
        long j = oe2Var2.b.id;
        ukc ukcVar = oe2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(ukcVar != null ? gj3.n(ukcVar) : t9f.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        ye5 ye5Var = this.S3;
        float max = Math.max(f, ye5Var == null ? 0.0f : ye5Var.c);
        int i = yle.Sg;
        int v0 = yle.v0(null, i, false);
        int i2 = yle.Pg;
        int U0 = nm.U0(f, 1.0f, v0, yle.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.J(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = nm.U0(max, 1.0f, yle.v0(null, i, false), yle.v0(null, i2, false));
        int U02 = nm.U0(f, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, yle.ch, false));
        cg5 cg5Var = this.h2;
        if (cg5Var != null) {
            cg5Var.j = U02;
            ub ubVar = cg5Var.g;
            if (ubVar != null) {
                ubVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        qx qxVar = this.I1;
        qxVar.setGlowColor(U02);
        byte b = this.y3;
        if (b == 3 || d1(b)) {
            this.u1.invalidate();
        }
        View view = this.y4;
        if (view != null) {
            int i3 = this.N3;
            int[] iArr = this.B4;
            iArr[0] = i3;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.A4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.A4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.z4.setBackgroundColor(iArr[0]);
        }
        int U03 = nm.U0(f, 1.0f, yle.v0(null, yle.mh, false), yle.v0(null, yle.nh, false));
        this.s1.a(U03, U03);
        int U04 = nm.U0(f, 1.0f, yle.v0(null, yle.Ug, false), yle.v0(null, yle.Xg, false));
        int U05 = nm.U0(f, 1.0f, yle.v0(null, yle.Vg, false), yle.v0(null, yle.ah, false));
        int u0 = yle.u0(yle.xi, this.K0);
        int childCount = qxVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = qxVar.getChildAt(i4);
            if (childAt instanceof oi5) {
                oi5 oi5Var = (oi5) childAt;
                if (c1()) {
                    oi5Var.a(u0, u0);
                } else {
                    oi5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof ui5;
                a01 a01Var = this.G1;
                if (z) {
                    ((ui5) childAt).f(a01Var.getTag() != null ? yle.ah : yle.Vg, U05);
                } else if (childAt instanceof vg5) {
                    ((vg5) childAt).a(a01Var.getTag() != null ? yle.ah : yle.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        qxVar.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        vbe vbeVar = new vbe();
        oe2 oe2Var = this.S2;
        vbeVar.call = oe2Var.h(oe2Var.a);
        vbeVar.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        js3 js3Var = Utilities.d;
        Objects.requireNonNull(js3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(vbeVar, new jg2(js3Var, b), new je5(this, b));
    }

    public final void s1(float f) {
        qx qxVar;
        u3c u3cVar;
        ci9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        oe2 oe2Var = this.S2;
        if (oe2Var == null || (qxVar = this.I1) == null || (u3cVar = (u3c) oe2Var.d.f(dc7.G1(this.t2))) == null) {
            return;
        }
        ye5 ye5Var = this.S3;
        if (ye5Var.b) {
            int i = 0;
            while (true) {
                ov ovVar = this.d4;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                sg5 sg5Var = (sg5) ovVar.getChildAt(i);
                if (dc7.G1(sg5Var.getParticipant().peer) == dc7.G1(u3cVar.peer)) {
                    sg5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(u3cVar);
            if (indexOf >= 0 && (N = qxVar.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof ui5) {
                    ((ui5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ye5Var.i(u3cVar, f * 15.0f);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.U4 = i;
        this.V4 = i2;
        this.W4 = i3;
        this.X4 = i4;
        this.Y4 = i5;
        this.Z4 = i6;
        this.a5 = i7;
        this.b5 = i8;
        this.c5 = i9;
        this.d5 = i10;
        this.e5 = i11;
        this.f5 = i12;
        this.g5 = i13;
        this.h5 = i14;
        this.i5 = i15;
        this.j5 = i16;
    }

    public final void u1(float f) {
        int i;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - nm.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        ye5 ye5Var = this.S3;
        u8 u8Var = this.X2;
        we5 we5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - nm.M(14.0f))));
            i = (int) (nm.M(nm.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = oq1.f(min, 0.1f, 1.2f, 1.0f);
            we5Var.setScaleX(Math.max(0.9f, f3));
            we5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            we5Var.setAlpha((1.0f - ye5Var.c) * Math.max(0.0f, f4));
            u8Var.setScaleX(Math.max(0.9f, f3));
            u8Var.setScaleY(Math.max(0.9f, f3));
            u8Var.setAlpha((1.0f - ye5Var.c) * Math.max(0.0f, f4));
        } else {
            we5Var.setScaleX(1.0f);
            we5Var.setScaleY(1.0f);
            we5Var.setAlpha(1.0f - ye5Var.c);
            u8Var.setScaleX(1.0f);
            u8Var.setScaleY(1.0f);
            u8Var.setAlpha(1.0f - ye5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(44.0f)) - f5));
        lj ljVar = this.J1;
        if (ljVar != null) {
            ljVar.setTranslationY(Math.max(nm.M(4.0f), (f - nm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (qe2.w(2, r35.R2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0313, code lost:
    
        if (r12 == (-V0())) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02b1, code lost:
    
        if (r2.admin_rights.manage_call != false) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011c  */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67, types: [android.graphics.drawable.Drawable, boolean[]] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w1(View view) {
        ui5 ui5Var;
        mg5 mg5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        r3c r3cVar;
        long j;
        au5 m;
        au5 m2;
        boolean z2;
        zf5 zf5Var;
        TLRPC.FileLocation fileLocation;
        int x;
        int y;
        float y2;
        int measuredHeight;
        int i2;
        boolean z3;
        ?? r52;
        String str;
        String str2;
        int i3;
        String str3;
        int i4;
        tyb tybVar;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                P0(true);
                return false;
            }
            vf5 vf5Var = this.T4;
            if (vf5Var != null) {
                vf5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof ug5) {
                ug5 ug5Var = (ug5) view;
                if (ug5Var.getParticipant() != this.S2.z) {
                    ui5Var = new ui5(ug5Var.getContext());
                    ui5Var.e(this.m1, ug5Var.getParticipant().a, this.S2, dc7.G1(this.t2), null, false);
                    an anVar = ui5Var.s;
                    if (anVar != null) {
                        anVar.f();
                    }
                    this.P4 = false;
                    this.M4 = ug5Var;
                    this.N4 = ug5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(ui5Var, euh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (ui5Var != null) {
                        boolean z4 = (t5 || u5 || nm.E) ? false : true;
                        u3c participant = ui5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new fr1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new de5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            uf5 uf5Var = new uf5(getContext(), linearLayout, linearLayout2);
                            uf5Var.setMinimumWidth(nm.M(240.0f));
                            uf5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = nm.U0(this.M3, 1.0f, yle.v0(null, yle.Tg, false), yle.v0(null, yle.ch, false));
                            if (linearLayout2 == null || ui5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                mg5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                uf5Var.addView(linearLayout2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                mg5Var = new mg5(this, getContext(), participant);
                                linearLayout2.addView(mg5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(nm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            uf5Var.addView(linearLayout, euh.k(0.0f, mg5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            he heVar = new he(getContext(), uf5Var);
                            heVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(heVar, euh.c(-2.0f, -2));
                            long G1 = dc7.G1(participant.peer);
                            mg5 mg5Var2 = mg5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof llc;
                            j5 j5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (qe2.T(this.R2)) {
                                mk7 w1 = mk7.w1(j5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                sp6 sp6Var = (sp6) w1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = sp6Var == null ? null : (TLRPC.ChannelParticipant) sp6Var.f(j2);
                                if (channelParticipant != null) {
                                    if (!(channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
                                    }
                                    z = true;
                                }
                                z = false;
                            } else {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                                dxb P0 = mk7.w1(j5Var.a).P0(V0());
                                if (P0 != null && (tybVar = P0.participants) != null) {
                                    int size = tybVar.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i5);
                                        dxb dxbVar = P0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            P0 = dxbVar;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (ui5Var.c()) {
                                if (c1() && ui5Var.O) {
                                    str = null;
                                    h50.t(null, 2131742804, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(fj6.M0(ui5Var.b.getImageReceiver().D() ? 2131742915 : 2131742652, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (G1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742917;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742827;
                                    }
                                    arrayList.add(fj6.M0(i4, str3));
                                } else {
                                    arrayList.add(fj6.M0(TextUtils.isEmpty(str4) ? 2131742916 : 2131742826, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (G1 > 0) {
                                    i3 = 2131742825;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742824;
                                }
                                arrayList.add(fj6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        h50.u(null, 2131742728, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    h50.u(null, 2131742769, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(fj6.M0(2131742810, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                ukc ukcVar = participant.peer;
                                if (ukcVar != null) {
                                    long j3 = ukcVar.channel_id;
                                    if (j3 != 0 && !qe2.m0(this.a, j3)) {
                                        h50.t(null, 2131742763, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            oe2 oe2Var = this.S2;
                                            if (oe2Var != null && (r3cVar = oe2Var.b) != null && r3cVar.creator) {
                                                h50.t(null, 2131742721, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                h50.t(null, 2131742761, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    h50.u(null, 2131742728, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    h50.u(null, 2131742768, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                ukc ukcVar2 = participant.peer;
                                if (ukcVar2 != null) {
                                    long j4 = ukcVar2.channel_id;
                                    if (j4 != 0 && !qe2.m0(this.a, j4)) {
                                        h50.u(null, 2131742763, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                h50.u(null, 2131742762, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = yle.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(yle.v0(null, i8, false), yle.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = yle.eh;
                                    a8Var.d(yle.v0(null, i9, false), yle.v0(null, i9, false));
                                }
                                a8Var.setSelectorColor(yle.v0(r52, yle.Ng, z3));
                                a8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                u3c u3cVar = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new ah((Object) this, i7, (Object) arrayList4, (Object) u3cVar, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = u3cVar;
                            }
                            heVar.addView(uf5Var, euh.x(-2, -2, 51));
                            qx qxVar = this.I1;
                            qxVar.I0();
                            this.Q1.X = false;
                            this.L4 = ui5Var;
                            ui5Var.setAboutVisible(true);
                            this.b.invalidate();
                            qxVar.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (G1 > 0) {
                                int i10 = j5Var.a;
                                int i11 = j5Var.a;
                                k2d b2 = mk7.w1(i10).b2(Long.valueOf(G1));
                                m = au5.m(i11, 0, b2);
                                m2 = au5.m(i11, 1, b2);
                                j = G1;
                                if (mk7.w1(this.a).c2(j) == null) {
                                    mk7.w1(this.a).r3(0, b2, false);
                                }
                            } else {
                                j = G1;
                                int i12 = j5Var.a;
                                int i13 = j5Var.a;
                                bxb O0 = mk7.w1(i12).O0(Long.valueOf(-j));
                                m = au5.m(i13, 0, O0);
                                m2 = au5.m(i13, 1, O0);
                            }
                            nh5 nh5Var = this.N4;
                            boolean z7 = nh5Var != null && nh5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    cg0 avatarImageView = this.L4.getAvatarImageView();
                                    af5 af5Var = this.k1;
                                    af5Var.setParentAvatarImage(avatarImageView);
                                    af5Var.setHasActiveVideo(z7);
                                    af5Var.M(j, true);
                                    af5Var.setCreateThumbFromParent(true);
                                    af5Var.H(null, m, m2, true);
                                    nh5 nh5Var2 = this.N4;
                                    if (nh5Var2 != null) {
                                        nh5Var2.h = true;
                                        nh5Var2.j(true);
                                    }
                                    if (dc7.G1(this.t2) == j && this.Z3 != null && (zf5Var = this.a4) != null && (fileLocation = zf5Var.c) != null) {
                                        af5Var.A(zf5Var.d, au5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, euh.c(-2.0f, -2));
                                this.Y3 = true;
                                ub ubVar = this.T3;
                                if (ubVar == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - nm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -nm.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(so2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -nm.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / ex7.J2));
                                    ubVar.setBackground(new BitmapDrawable(createBitmap));
                                    ubVar.setAlpha(0.0f);
                                    ubVar.setVisibility(0);
                                    ubVar.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (mg5Var2 != null) {
                                    mg5Var2.invalidate();
                                }
                                o1(z8, ui5Var);
                                sg5 sg5Var = this.O4;
                                if (sg5Var != null) {
                                    sg5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            vf5 vf5Var2 = new vf5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = vf5Var2;
                            vf5Var2.e = true;
                            vf5Var2.c = (short) 220;
                            vf5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            sg5 sg5Var2 = this.O4;
                            if (sg5Var2 != null) {
                                boolean z9 = t5;
                                ye5 ye5Var = this.S3;
                                ov ovVar = this.d4;
                                if (z9) {
                                    x = nm.M(32.0f) + (((int) (ye5Var.getX() + (ovVar.getX() + sg5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ye5Var.getY() + (ovVar.getY() + this.O4.getY()))) - nm.M(6.0f);
                                } else {
                                    int x2 = ((int) (ye5Var.getX() + (ovVar.getX() + sg5Var2.getX()))) - nm.M(14.0f);
                                    y = (int) ((ye5Var.getY() + (ovVar.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((qxVar.getX() + qxVar.getMeasuredWidth()) + nm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = ui5Var.getY() + qxVar.getY();
                                    measuredHeight = ui5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + qxVar.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) qxVar.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(qxVar, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, fp.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof sg5) {
                    sg5 sg5Var3 = (sg5) view;
                    if (sg5Var3.getParticipant() != this.S2.z.a) {
                        ui5Var = new ui5(sg5Var3.getContext());
                        ui5Var.e(this.m1, sg5Var3.getParticipant(), this.S2, dc7.G1(this.t2), null, false);
                        an anVar2 = ui5Var.s;
                        if (anVar2 != null) {
                            anVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = sg5Var3;
                        nh5 renderer = sg5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(ui5Var, euh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    ui5Var = (ui5) view;
                    this.P4 = true;
                }
                if (ui5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            bn5 bn5Var = new bn5(8, null, getContext(), true);
            this.e2 = bn5Var;
            bn5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = qe2.W(this.R2);
            bn5 bn5Var2 = this.e2;
            if (W) {
                bn5Var2.setText(fj6.M0(2131742875, null));
            } else {
                bn5Var2.setText(fj6.M0(2131742757, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-nm.m);
        this.e2.c(view);
    }

    public final void y1() {
        oe2 oe2Var = this.S2;
        if (oe2Var == null || oe2Var.b == null) {
            return;
        }
        vbe vbeVar = new vbe();
        oe2 oe2Var2 = this.S2;
        vbeVar.call = oe2Var2.h(oe2Var2.a);
        vbeVar.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        js3 js3Var = Utilities.d;
        Objects.requireNonNull(js3Var);
        connectionsManager.sendRequestTyped(vbeVar, new jg2(js3Var, (byte) 0), new je5(this, (byte) 1));
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0246 A[EDGE_INSN: B:119:0x0246->B:120:0x0246 BREAK  A[LOOP:2: B:94:0x0202->B:101:0x0241], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02af A[LOOP:3: B:140:0x02a9->B:142:0x02af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019f A[LOOP:1: B:88:0x019d->B:89:0x019f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0206  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(boolean z) {
        qx qxVar;
        jg5 jg5Var;
        ye5 ye5Var;
        qx qxVar2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        qx qxVar3;
        ye5 ye5Var2;
        boolean z3;
        ov ovVar;
        ?? r0;
        ?? r8;
        oe2 oe2Var;
        boolean z4;
        pe2 pe2Var;
        pe2 pe2Var2;
        ci9 J;
        zd3 zd3Var;
        og5 og5Var = this;
        jg5 jg5Var2 = og5Var.H1;
        ye5 ye5Var3 = og5Var.S3;
        if (ye5Var3 == null || (qxVar = og5Var.I1) == null || og5Var.S2 == null || og5Var.k2) {
            return;
        }
        if (ye5Var3.b) {
            ye5Var3.setVisibleParticipant(true);
        }
        long G1 = dc7.G1(og5Var.S2.J);
        if (G1 != dc7.G1(og5Var.t2) && og5Var.S2.d.f(G1) != null) {
            og5Var.t2 = og5Var.S2.J;
        }
        int childCount = qxVar.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = qxVar.getChildAt(i8);
            ci9 J2 = qxVar.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = og5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(og5Var.S2.f);
        } else if (ye5Var3.b) {
            arrayList3.addAll(og5Var.S2.f);
            pe2 pe2Var3 = ye5Var3.e;
            if (pe2Var3 != null) {
                arrayList3.remove(pe2Var3);
            }
        }
        if (qxVar.getItemAnimator() != null && !z) {
            qxVar.setItemAnimator(null);
        } else if (qxVar.getItemAnimator() == null && z) {
            qxVar.setItemAnimator(og5Var.P1);
        }
        try {
            zd3Var = new zd3((Object) jg5Var2, (byte) 16);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    jg5Var = jg5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                jg5Var = jg5Var2;
                qxVar2 = qxVar;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ye5Var = ye5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            jg5Var = jg5Var2;
            ye5Var = ye5Var3;
            qxVar2 = qxVar;
            z2 = true;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
        }
        try {
            try {
                try {
                    int i9 = i7;
                    try {
                        ye5Var = ye5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ye5Var = ye5Var3;
                    }
                    try {
                        qxVar2 = qxVar;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        og5Var = this;
                                        jg5Var = jg5Var2;
                                        try {
                                            og5Var.t1(jg5Var2.O, jg5Var2.x, jg5Var2.d, jg5Var2.e, jg5Var2.f, jg5Var2.h, jg5Var2.n, jg5Var2.r, jg5Var2.s, jg5Var2.w, jg5Var2.K, jg5Var2.L, jg5Var2.M, jg5Var2.N, jg5Var2.y, jg5Var2.H);
                                            jg5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            p88.a(og5Var.k5, true).b(zd3Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            ug4.g(e, z2);
                                            jg5Var.f();
                                            ArrayList arrayList4 = og5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = og5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(og5Var.S2.g);
                                            ArrayList arrayList6 = og5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = og5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(og5Var.S2.j);
                                            ArrayList arrayList8 = og5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(og5Var.S2.m);
                                            ArrayList arrayList9 = og5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(og5Var.S2.l);
                                            jg5 jg5Var3 = jg5Var;
                                            og5Var.B2 = jg5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                qxVar3 = qxVar2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                qxVar2 = qxVar3;
                                            }
                                            boolean c = ye5Var.c();
                                            ye5Var2 = ye5Var;
                                            if (ye5Var2.b) {
                                            }
                                            z3 = false;
                                            tg5 tg5Var = og5Var.g4;
                                            ovVar = og5Var.d4;
                                            tg5Var.G(ovVar, z2);
                                            if (ovVar.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (qxVar3.getVisibility() == 0) {
                                            }
                                            r0 = og5Var.R3;
                                            r0.clear();
                                            r0.addAll(og5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            oe2Var = og5Var.S2;
                                            if (oe2Var != null) {
                                            }
                                            oe2 oe2Var2 = og5Var.S2;
                                            if (oe2Var2 != null) {
                                            }
                                            og5Var.q5.a(z4, z);
                                            if (z4 == og5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        og5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        jg5Var = jg5Var2;
                                        ug4.g(e, z2);
                                        jg5Var.f();
                                        ArrayList arrayList42 = og5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = og5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(og5Var.S2.g);
                                        ArrayList arrayList62 = og5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = og5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(og5Var.S2.j);
                                        ArrayList arrayList82 = og5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(og5Var.S2.m);
                                        ArrayList arrayList92 = og5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(og5Var.S2.l);
                                        jg5 jg5Var32 = jg5Var;
                                        og5Var.B2 = jg5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            qxVar3 = qxVar2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            qxVar2 = qxVar3;
                                        }
                                        boolean c2 = ye5Var.c();
                                        ye5Var2 = ye5Var;
                                        if (ye5Var2.b) {
                                        }
                                        z3 = false;
                                        tg5 tg5Var2 = og5Var.g4;
                                        ovVar = og5Var.d4;
                                        tg5Var2.G(ovVar, z2);
                                        if (ovVar.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (qxVar3.getVisibility() == 0) {
                                        }
                                        r0 = og5Var.R3;
                                        r0.clear();
                                        r0.addAll(og5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        oe2Var = og5Var.S2;
                                        if (oe2Var != null) {
                                        }
                                        oe2 oe2Var22 = og5Var.S2;
                                        if (oe2Var22 != null) {
                                        }
                                        og5Var.q5.a(z4, z);
                                        if (z4 == og5Var.x4) {
                                        }
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                i = childCount;
                                arrayList = arrayList3;
                                i2 = i9;
                                z2 = true;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            i = childCount;
                            arrayList = arrayList3;
                            i2 = i9;
                            jg5Var = jg5Var2;
                            ug4.g(e, z2);
                            jg5Var.f();
                            ArrayList arrayList422 = og5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = og5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(og5Var.S2.g);
                            ArrayList arrayList622 = og5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = og5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(og5Var.S2.j);
                            ArrayList arrayList822 = og5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(og5Var.S2.m);
                            ArrayList arrayList922 = og5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(og5Var.S2.l);
                            jg5 jg5Var322 = jg5Var;
                            og5Var.B2 = jg5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                qxVar3 = qxVar2;
                                if (i5 < i4) {
                                }
                                i5++;
                                qxVar2 = qxVar3;
                            }
                            boolean c22 = ye5Var.c();
                            ye5Var2 = ye5Var;
                            if (ye5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                tg5 tg5Var22 = og5Var.g4;
                                ovVar = og5Var.d4;
                                tg5Var22.G(ovVar, z2);
                                if (ovVar.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (qxVar3.getVisibility() == 0) {
                                }
                                r0 = og5Var.R3;
                                r0.clear();
                                r0.addAll(og5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                oe2Var = og5Var.S2;
                                if (oe2Var != null) {
                                }
                                oe2 oe2Var222 = og5Var.S2;
                                if (oe2Var222 != null) {
                                }
                                og5Var.q5.a(z4, z);
                                if (z4 == og5Var.x4) {
                                }
                            }
                            z3 = false;
                            tg5 tg5Var222 = og5Var.g4;
                            ovVar = og5Var.d4;
                            tg5Var222.G(ovVar, z2);
                            if (ovVar.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (qxVar3.getVisibility() == 0) {
                            }
                            r0 = og5Var.R3;
                            r0.clear();
                            r0.addAll(og5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            oe2Var = og5Var.S2;
                            if (oe2Var != null) {
                            }
                            oe2 oe2Var2222 = og5Var.S2;
                            if (oe2Var2222 != null) {
                            }
                            og5Var.q5.a(z4, z);
                            if (z4 == og5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        qxVar2 = qxVar;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        jg5Var = jg5Var2;
                        ug4.g(e, z2);
                        jg5Var.f();
                        ArrayList arrayList4222 = og5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = og5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(og5Var.S2.g);
                        ArrayList arrayList6222 = og5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = og5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(og5Var.S2.j);
                        ArrayList arrayList8222 = og5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(og5Var.S2.m);
                        ArrayList arrayList9222 = og5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(og5Var.S2.l);
                        jg5 jg5Var3222 = jg5Var;
                        og5Var.B2 = jg5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            qxVar3 = qxVar2;
                            if (i5 < i4) {
                            }
                            i5++;
                            qxVar2 = qxVar3;
                        }
                        boolean c222 = ye5Var.c();
                        ye5Var2 = ye5Var;
                        if (ye5Var2.b) {
                        }
                        z3 = false;
                        tg5 tg5Var2222 = og5Var.g4;
                        ovVar = og5Var.d4;
                        tg5Var2222.G(ovVar, z2);
                        if (ovVar.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (qxVar3.getVisibility() == 0) {
                        }
                        r0 = og5Var.R3;
                        r0.clear();
                        r0.addAll(og5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        oe2Var = og5Var.S2;
                        if (oe2Var != null) {
                        }
                        oe2 oe2Var22222 = og5Var.S2;
                        if (oe2Var22222 != null) {
                        }
                        og5Var.q5.a(z4, z);
                        if (z4 == og5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    ye5Var = ye5Var3;
                    qxVar2 = qxVar;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                jg5Var = jg5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ye5Var = ye5Var3;
                qxVar2 = qxVar;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            jg5Var = jg5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ye5Var = ye5Var3;
            qxVar2 = qxVar;
            ug4.g(e, z2);
            jg5Var.f();
            ArrayList arrayList42222 = og5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = og5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(og5Var.S2.g);
            ArrayList arrayList62222 = og5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = og5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(og5Var.S2.j);
            ArrayList arrayList82222 = og5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(og5Var.S2.m);
            ArrayList arrayList92222 = og5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(og5Var.S2.l);
            jg5 jg5Var32222 = jg5Var;
            og5Var.B2 = jg5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                qxVar3 = qxVar2;
                if (i5 < i4) {
                }
                i5++;
                qxVar2 = qxVar3;
            }
            boolean c2222 = ye5Var.c();
            ye5Var2 = ye5Var;
            if (ye5Var2.b) {
            }
            z3 = false;
            tg5 tg5Var22222 = og5Var.g4;
            ovVar = og5Var.d4;
            tg5Var22222.G(ovVar, z2);
            if (ovVar.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (qxVar3.getVisibility() == 0) {
            }
            r0 = og5Var.R3;
            r0.clear();
            r0.addAll(og5Var.Q3);
            while (r8 < r0.size()) {
            }
            oe2Var = og5Var.S2;
            if (oe2Var != null) {
            }
            oe2 oe2Var222222 = og5Var.S2;
            if (oe2Var222222 != null) {
            }
            og5Var.q5.a(z4, z);
            if (z4 == og5Var.x4) {
            }
        }
        ArrayList arrayList422222 = og5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((u3c) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            og5Var.Q1.g1(i2, view.getTop() - qxVar2.getPaddingTop());
        }
        ArrayList arrayList522222 = og5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(og5Var.S2.g);
        ArrayList arrayList622222 = og5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = og5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(og5Var.S2.j);
        ArrayList arrayList822222 = og5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(og5Var.S2.m);
        ArrayList arrayList922222 = og5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(og5Var.S2.l);
        jg5 jg5Var322222 = jg5Var;
        og5Var.B2 = jg5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            qxVar3 = qxVar2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = qxVar3.getChildAt(i5);
            if (((childAt2 instanceof ui5) || (childAt2 instanceof vg5)) && (J = qxVar3.J(childAt2)) != null) {
                if (childAt2 instanceof ui5) {
                    ((ui5) childAt2).setDrawDivider(J.b() != jg5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((vg5) childAt2).setDrawDivider(J.b() != jg5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            qxVar2 = qxVar3;
        }
        boolean c22222 = ye5Var.c();
        ye5Var2 = ye5Var;
        if (ye5Var2.b && (pe2Var2 = ye5Var2.e) != null && !oe2.E(pe2Var2.a, pe2Var2.b, og5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                og5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                og5Var.R0((pe2) arrayList2.get(0));
            }
            tg5 tg5Var222222 = og5Var.g4;
            ovVar = og5Var.d4;
            tg5Var222222.G(ovVar, z2);
            if (ovVar.getVisibility() == 0) {
                nm.a4(ovVar);
            }
            if (u5) {
                og5Var.f4.I(og5Var.e4, z2);
            }
            if (qxVar3.getVisibility() == 0) {
                nm.a4(qxVar3);
            }
            r0 = og5Var.R3;
            r0.clear();
            r0.addAll(og5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((nh5) r0.get(r8)).j(z2);
            }
            oe2Var = og5Var.S2;
            if (oe2Var != null && ye5Var2.b && (pe2Var = ye5Var2.e) != null) {
                oe2Var.d.f(dc7.G1(pe2Var.a.peer));
            }
            oe2 oe2Var2222222 = og5Var.S2;
            z4 = (oe2Var2222222 != null || oe2Var2222222.f.isEmpty()) ? z3 : z2;
            og5Var.q5.a(z4, z);
            if (z4 == og5Var.x4) {
                og5Var.x4 = z4;
                if (u5) {
                    og5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        tg5 tg5Var2222222 = og5Var.g4;
        ovVar = og5Var.d4;
        tg5Var2222222.G(ovVar, z2);
        if (ovVar.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (qxVar3.getVisibility() == 0) {
        }
        r0 = og5Var.R3;
        r0.clear();
        r0.addAll(og5Var.Q3);
        while (r8 < r0.size()) {
        }
        oe2Var = og5Var.S2;
        if (oe2Var != null) {
            oe2Var.d.f(dc7.G1(pe2Var.a.peer));
        }
        oe2 oe2Var22222222 = og5Var.S2;
        if (oe2Var22222222 != null) {
        }
        og5Var.q5.a(z4, z);
        if (z4 == og5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        oe2 oe2Var = this.S2;
        hnf hnfVar = this.t1;
        hnf hnfVar2 = this.p1;
        hnf hnfVar3 = this.r1;
        hnf hnfVar4 = this.o1;
        hnf hnfVar5 = this.q1;
        hnf hnfVar6 = this.s1;
        hnf hnfVar7 = this.u1;
        te5 te5Var = this.n1;
        boolean z7 = false;
        if (oe2Var == null || oe2Var.k()) {
            te5Var.c(hnfVar7, this.N2 > 0.1f, z);
            te5Var.c(hnfVar6, this.N2 > 0.1f, z);
            te5Var.c(hnfVar3, this.N2 > 0.1f, z);
            te5Var.c(hnfVar5, false, z);
            te5Var.c(hnfVar4, false, z);
            te5Var.c(hnfVar2, false, z);
            te5Var.c(hnfVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        u3c u3cVar = (u3c) this.S2.d.f(dc7.G1(this.t2));
        boolean z9 = (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || C0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            r3c r3cVar = this.S2.b;
            z2 = r3cVar != null && r3cVar.messages_enabled;
        }
        if ((z9 || !this.S2.c()) && !z8) {
            z3 = true;
            z4 = false;
        } else {
            z4 = true;
            z3 = false;
        }
        if (z8) {
            z6 = true;
            z5 = false;
        } else {
            z5 = !z9;
            z6 = false;
        }
        if (t5) {
            z5 = false;
        } else {
            z7 = z6;
        }
        te5Var.c(hnfVar7, true, z);
        te5Var.c(hnfVar6, true, z);
        te5Var.c(hnfVar5, z4, z);
        te5Var.c(hnfVar4, z7, z);
        te5Var.c(hnfVar3, z3, z);
        te5Var.c(hnfVar2, z5, z);
        te5Var.c(hnfVar, z2, z);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

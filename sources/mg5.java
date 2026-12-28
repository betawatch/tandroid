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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mg5 extends dz0 implements uv7, VoIPService.StateListener, kc4 {
    public static mg5 r5;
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
    public vc9 C1;
    public final pa9 C2;
    public final lg5[] C3;
    public final ve5 C4;
    public final vf5 D1;
    public final pa9 D2;
    public float D3;
    public boolean D4;
    public final vo E1;
    public boolean E2;
    public lg5 E3;
    public boolean E4;
    public final g82 F1;
    public final hm0 F2;
    public lg5 F3;
    public RenderNode F4;
    public final a01 G1;
    public final hm0 G2;
    public long G3;
    public float G4;
    public final hg5 H1;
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
    public final ef5 K4;
    public final u8 L1;
    public final Matrix L2;
    public int L3;
    public si5 L4;
    public final hua M1;
    public final Paint M2;
    public float M3;
    public sg5 M4;
    public final wf5 N1;
    public float N2;
    public int N3;
    public lh5 N4;
    public final hua O1;
    public float O2;
    public boolean O3;
    public qg5 O4;
    public final cg5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final li4 Q1;
    public p5c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public tub R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public ne2 S2;
    public final we5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final ub T3;
    public tf5 T4;
    public final fh5 U1;
    public final String U2;
    public final if5 U3;
    public int U4;
    public final int V1;
    public final ig5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final ue5 W2;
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
    public ou5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final r7 a3;
    public xf5 a4;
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
    public zm5 e2;
    public final a8 e3;
    public final kf9 e4;
    public int e5;
    public zm5 f2;
    public final a8 f3;
    public final li5 f4;
    public int f5;
    public int g2;
    public final a8 g3;
    public final rg5 g4;
    public int g5;
    public ag5 h2;
    public final a8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final pf6 i3;
    public final uf1 i4;
    public int i5;
    public qf5 j2;
    public final rf6 j3;
    public boolean j4;
    public int j5;
    public final ye5 k1;
    public boolean k2;
    public final of6 k3;
    public final ArrayList k4;
    public final hm4 k5;
    public final ne5 l1;
    public long l2;
    public final a8 l3;
    public boolean l4;
    public Boolean l5;
    public final j5 m1;
    public boolean m2;
    public final a8 m3;
    public final ae5 m4;
    public Integer m5;
    public final re5 n1;
    public boolean n2;
    public final a8 n3;
    public final qu3 n4;
    public final fo0 n5;
    public final mjf o1;
    public final RectF o2;
    public final a8 o3;
    public final wq3 o4;
    public final fo0 o5;
    public final mjf p1;
    public boolean p2;
    public final a8 p3;
    public final ae5 p4;
    public final lc4 p5;
    public final mjf q1;
    public boolean q2;
    public final a8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final mjf r1;
    public float r2;
    public final a8 r3;
    public final af5 r4;
    public final mjf s1;
    public jf5 s2;
    public final a8 s3;
    public final xe5 s4;
    public final mjf t1;
    public cic t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final mjf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final qj1 v1;
    public final Paint v2;
    public final o0g v3;
    public final pa9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ae5 w3;
    public byte w4;
    public final a6 x1;
    public final ArrayList x2;
    public gk5 x3;
    public boolean x4;
    public final df5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final cf5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public mg5(final LaunchActivity launchActivity, j5 j5Var, ne2 ne2Var, tub tubVar, p5c p5cVar, boolean z, String str) {
        super((wie) null, (Context) launchActivity, true, true);
        final mg5 mg5Var;
        tub tubVar2;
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
        this.v3 = new o0g(new ae5(this, (byte) 7));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new lg5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new uf1();
        this.k4 = new ArrayList();
        this.m4 = new ae5(this, b);
        this.n4 = new qu3(this, (byte) 15);
        this.o4 = new wq3((byte) 11);
        this.p4 = new ae5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        byte b2 = 1;
        this.k5 = new hm4(this, b2);
        h63 h63Var = h63.f;
        this.n5 = new fo0(2, this, h63Var, 350L);
        this.o5 = new fo0(3, this, h63Var, 220L, true);
        this.p5 = new lc4(4, this, h63Var, 350L);
        this.q5 = new fo0(5, this, h63Var, 350L);
        nm.T(getWindow());
        this.T0 = true;
        this.m1 = j5Var;
        this.S2 = ne2Var;
        this.Q2 = p5cVar;
        this.R2 = tubVar;
        this.U2 = str;
        this.a = j5Var.a;
        this.T2 = z;
        this.K0 = new w73();
        this.R0 = true;
        this.S0 = true;
        this.V1 = gj7.w1(this.a).r4.J.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new ze5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new ef5(this);
        setOnDismissListener(new fe5(this, b));
        this.r0 = (byte) 75;
        hg5 hg5Var = new hg5(this, launchActivity);
        this.H1 = hg5Var;
        bj2 bj2Var = new bj2(true);
        int i = aje.Zg;
        bj2Var.b(aje.t0(i));
        bj2Var.d();
        a01 a01Var = new a01(this, launchActivity, bj2Var, b2);
        this.G1 = a01Var;
        a01Var.setSubtitle("");
        a01Var.getSubtitleTextView().setVisibility(0);
        a01Var.w();
        a01Var.getAdditionalSubtitleTextView().setPadding(nm.M(24.0f), 0, 0, 0);
        nm.V3(1.0f, a01Var.getAdditionalSubtitleTextView(), this.l4, false);
        a01Var.getAdditionalSubtitleTextView().setTextColor(aje.t0(i));
        int i2 = aje.Ug;
        cke.l(a01Var, 6, i2, null);
        a01Var.setBackButtonImage(R.drawable.ic_ab_back);
        a01Var.setOccupyStatusBar(false);
        a01Var.setAllowOverlayTitle(false);
        int i3 = aje.Qg;
        cke.l(a01Var, 1, i3, null);
        cke.l(a01Var, 3, aje.t8, null);
        cke.c(a01Var, i3);
        cke.l(a01Var, 6, i2, null);
        a01Var.setActionBarMenuOnItemClick(new rf5(this, launchActivity));
        p5c groupCallPeer = p5cVar != null ? p5cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            tic ticVar = new tic();
            this.t2 = ticVar;
            ticVar.user_id = j5Var.e().e();
        } else if (groupCallPeer instanceof r5c) {
            pic picVar = new pic();
            this.t2 = picVar;
            picVar.channel_id = groupCallPeer.channel_id;
        } else if (groupCallPeer instanceof z5c) {
            tic ticVar2 = new tic();
            this.t2 = ticVar2;
            ticVar2.user_id = groupCallPeer.user_id;
        } else if (groupCallPeer instanceof v5c) {
            ric ricVar = new ric();
            this.t2 = ricVar;
            ricVar.chat_id = groupCallPeer.chat_id;
        }
        VoIPService.audioLevelsCallback = new be5(this, (byte) 2);
        j5Var.c().b(this, yv7.x2);
        j5Var.c().b(this, yv7.O0);
        j5Var.c().b(this, yv7.V);
        j5Var.c().b(this, yv7.w1);
        j5Var.c().b(this, yv7.C2);
        j5Var.c().b(this, yv7.G0);
        j5Var.c().b(this, yv7.l0);
        j5Var.c().b(this, 2);
        j5Var.c().b(this, yv7.A2);
        j5Var.c().b(this, yv7.z2);
        j5Var.c().b(this, yv7.Y3);
        yv7.e().b(this, yv7.W4);
        yv7.e().b(this, yv7.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        pa9 pa9Var = new pa9(R.raw.voip_filled, nm.M(46.0f), nm.M(46.0f), true, null);
        this.C2 = pa9Var;
        this.D2 = new pa9(R.raw.hand_2, nm.M(46.0f), nm.M(46.0f), true, null);
        vf5 vf5Var = new vf5(this, launchActivity);
        this.D1 = vf5Var;
        this.b = vf5Var;
        vf5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (p5cVar != null) {
            hua huaVar = new hua(launchActivity);
            this.M1 = huaVar;
            huaVar.setGravity(17);
            huaVar.setTextColor(-1);
            huaVar.setTypeface(nm.o());
            huaVar.setTextSize(18);
            huaVar.k(ki6.L0(2131742880));
            this.b.addView(huaVar, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            wf5 wf5Var = new wf5(this, launchActivity);
            this.N1 = wf5Var;
            wf5Var.setGravity(17);
            wf5Var.setTextColor(-1);
            wf5Var.setTypeface(nm.o());
            wf5Var.setTextSize(60);
            this.b.addView(wf5Var, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            hua huaVar2 = new hua(launchActivity);
            this.O1 = huaVar2;
            huaVar2.setGravity(17);
            huaVar2.setTextColor(-1);
            huaVar2.setTypeface(nm.o());
            huaVar2.setTextSize(18);
            this.b.addView(huaVar2, nqh.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        qx qxVar = new qx(this, launchActivity);
        this.I1 = qxVar;
        byte b3 = 0;
        qxVar.setClipToPadding(false);
        qxVar.setClipChildren(false);
        cg5 cg5Var = new cg5(this);
        this.P1 = cg5Var;
        cg5Var.o = h63Var;
        cg5Var.d = (short) 350;
        cg5Var.c = (short) 350;
        cg5Var.e = (short) 350;
        cg5Var.C = false;
        qxVar.setItemAnimator(cg5Var);
        qxVar.setOnScrollListener(new qe5(this, (byte) 2));
        qxVar.setVerticalScrollBarEnabled(false);
        getContext();
        li4 li4Var = new li4(t5 ? 6 : 2, qxVar);
        this.Q1 = li4Var;
        qxVar.setLayoutManager(li4Var);
        ne5 ne5Var = new ne5(this, b3);
        this.l1 = ne5Var;
        li4Var.O = ne5Var;
        qxVar.i(new ws(this, (byte) 8));
        li4Var.W = false;
        this.b.addView(qxVar, nqh.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        qxVar.setAdapter(hg5Var);
        qxVar.setTopBottomSelectorRadius(13);
        cke.I(aje.Ng, qxVar);
        qxVar.setOnItemClickListener(new ew2((Object) this, (Object) launchActivity, (Object) ne2Var, (byte) 13));
        qxVar.setOnItemLongClickListener(new be5(this, (byte) 3));
        kf9 kf9Var = new kf9(launchActivity);
        this.e4 = kf9Var;
        this.b.addView(kf9Var, nqh.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        li5 li5Var = new li5(ne2Var, this.a, this);
        this.f4 = li5Var;
        kf9Var.setAdapter(li5Var);
        nd5 nd5Var = new nd5(6, false);
        kf9Var.setLayoutManager(nd5Var);
        final byte b4 = 1;
        nd5Var.O = new ne5(this, b4);
        kf9Var.setOnItemClickListener(new ye9(this) { // from class: zd5
            public final /* synthetic */ mg5 b;

            {
                this.b = this;
            }

            @Override // ye9
            public final void f(int i5, View view) {
                byte b5 = b4;
                mg5 mg5Var2 = this.b;
                switch (b5) {
                    case 0:
                        qg5 qg5Var = (qg5) view;
                        if (qg5Var.getVideoParticipant() != null) {
                            mg5Var2.R0(qg5Var.getVideoParticipant());
                            break;
                        } else {
                            mg5Var2.R0(new oe2(qg5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        sg5 sg5Var = (sg5) view;
                        if (sg5Var.getParticipant() != null) {
                            mg5Var2.R0(sg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.o = h63Var;
        qe3Var.d = (short) 350;
        qe3Var.c = (short) 350;
        qe3Var.e = (short) 350;
        kf9Var.setItemAnimator(new pe5(this));
        kf9Var.setOnScrollListener(new qe5(this, (byte) 0));
        li5Var.H(kf9Var, false, false);
        kf9Var.setVisibility(8);
        re5 re5Var = new re5(this, launchActivity);
        this.n1 = re5Var;
        int t0 = aje.t0(aje.sh);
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
        int i5 = aje.rh;
        hm0Var.d.setColor(ro2.p(aje.t0(i5), 38));
        hm0Var2.d.setColor(ro2.p(aje.t0(i5), 76));
        mjf mjfVar = new mjf(launchActivity, 50.0f);
        this.r1 = mjfVar;
        mjfVar.setCheckable(true);
        mjfVar.setTextSize(12);
        re5Var.a(mjfVar);
        mjfVar.setOnClickListener(new yd5(this, (byte) 8));
        mjf mjfVar2 = new mjf(launchActivity, 50.0f);
        this.q1 = mjfVar2;
        mjfVar2.setCheckable(true);
        mjfVar2.setTextSize(12);
        mjfVar2.d(false, false);
        mjfVar2.setCrossOffset(-nm.O(3.5f));
        mjfVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, ki6.L0(2131742934), false, false);
        mjf mjfVar3 = new mjf(launchActivity, 50.0f);
        this.o1 = mjfVar3;
        mjfVar3.setCheckable(true);
        mjfVar3.setTextSize(12);
        mjfVar3.d(false, false);
        sa9 sa9Var = new sa9(launchActivity);
        mjfVar3.addView(sa9Var, nqh.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        pa9 pa9Var2 = new pa9(R.raw.camera_flip, nm.M(24.0f), nm.M(24.0f), true, null);
        this.v4 = pa9Var2;
        sa9Var.setAnimation(pa9Var2);
        mjfVar3.setOnClickListener(new yd5(this, (byte) 11));
        re5Var.a(mjfVar3);
        mjf mjfVar4 = new mjf(launchActivity, 50.0f);
        this.p1 = mjfVar4;
        mjfVar4.setCheckable(true);
        mjfVar4.setTextSize(12);
        mjfVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        mjfVar4.addView(imageView, nqh.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        mjfVar4.setOnClickListener(new yd5(this, (byte) 12));
        re5Var.a(mjfVar4);
        re5Var.a(mjfVar2);
        mjf mjfVar5 = new mjf(launchActivity, 50.0f);
        this.s1 = mjfVar5;
        mjfVar5.setTextSize(12);
        mjfVar5.c(R.drawable.calls_decline, -1, aje.t0(aje.mh), 0.3f, false, ki6.L0(2131742809), false, false);
        final byte b5 = 1;
        mjfVar5.setOnClickListener(new View.OnClickListener(this) { // from class: ee5
            public final /* synthetic */ mg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                LaunchActivity launchActivity2 = launchActivity;
                mg5 mg5Var2 = this.b;
                switch (b6) {
                    case 0:
                        LaunchActivity launchActivity3 = mg5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            mg5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, yv7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                mg5Var2.H1(true, false);
                                mg5Var2.G1(false);
                                mg5Var2.S2.B();
                                mg5Var2.z0(true);
                                mg5Var2.n1.requestLayout();
                                break;
                            } else {
                                mg5Var2.b2[0].d(1, false);
                                if (mg5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    jf5 jf5Var = new jf5(mg5Var2, launchActivity2, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    mg5Var2.s2 = jf5Var;
                                    jf5Var.setBottomPadding(mg5Var2.b.getPaddingBottom());
                                    mg5Var2.c.addView(mg5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        we5 we5Var = mg5Var2.S3;
                        qu3 qu3Var = we5Var.l0;
                        if (we5Var.k0) {
                            nm.r(qu3Var);
                        }
                        nm.i3(qu3Var, 3000L);
                        we5Var.k0 = true;
                        ne2 ne2Var2 = mg5Var2.S2;
                        if (ne2Var2 != null && !ne2Var2.k()) {
                            mg5Var2.A1();
                            mg5.h1(launchActivity2, new ae5(mg5Var2, (byte) 4), false, false);
                            break;
                        } else {
                            mg5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        mjf mjfVar6 = new mjf(launchActivity, 50.0f);
        this.t1 = mjfVar6;
        mjfVar6.setCheckable(true);
        mjfVar6.b(true, false);
        mjfVar6.setTextSize(12);
        mjfVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, ki6.L0(2131742739), false, false);
        qj1 qj1Var = new qj1((byte) 2, launchActivity, this);
        this.v1 = qj1Var;
        qj1Var.setAnimation(pa9Var);
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        mjf mjfVar7 = new mjf(launchActivity, 50.0f);
        this.u1 = mjfVar7;
        mjfVar7.setDrawBackground(false);
        mjfVar7.setTextSize(12);
        mjfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        mjfVar7.addView(qj1Var, nqh.e(50, 50, 49));
        re5Var.a(mjfVar7);
        mjfVar7.setOnClickListener(new te5(this));
        re5Var.a(mjfVar6);
        re5Var.a(mjfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(nm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(aje.t0(aje.xh));
        a01Var.setAlpha(0.0f);
        a01Var.getBackButton().setScaleX(0.9f);
        a01Var.getBackButton().setScaleY(0.9f);
        a01Var.getBackButton().setTranslationX(-nm.M(14.0f));
        a01Var.getTitleTextView().setTranslationY(nm.M(23.0f));
        a01Var.getSubtitleTextView().setTranslationY(nm.M(20.0f));
        a01Var.getAdditionalSubtitleTextView().setTranslationY(nm.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.a3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ki6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new be5(this, (byte) 5));
        int i6 = aje.Rg;
        cke.Q(r7Var, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var.setOnClickListener(new yd5(this, (byte) 0));
        r7Var.O(aje.t0(i3), false);
        r7Var.O(aje.t0(i3), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.b3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(ki6.L0(2131754803));
        cke.Q(r7Var2, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var2.setOnClickListener(new yd5(this, (byte) 1));
        r7 r7Var3 = new r7(launchActivity, (r6) null, aje.t0(i3));
        this.c3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(ki6.L0(2131754803));
        cke.Q(r7Var3, aje.c0(aje.t0(i6), 6), null, cke.M(i6));
        r7Var3.setOnClickListener(new yd5(this, (byte) 2));
        ue5 ue5Var = new ue5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = ue5Var;
        g82 g82Var = new g82(launchActivity, (byte) 9);
        this.F1 = g82Var;
        g82Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        u8 u8Var = new u8(this, getContext());
        this.X2 = u8Var;
        cke.X(u8Var, i3, this.K0);
        u8Var.setTextSize(1, 11.0f);
        u8Var.setText(ki6.L0(2131742919));
        u8Var.setMaxLines(1);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        p5c p5cVar2 = groupCallPeer;
        u8Var.setPadding(nm.M(8.0f), nm.M(0.0f), nm.M(8.0f), nm.M(0.0f));
        if (!e1()) {
            u8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(ue5Var, nqh.l(1.0f, 0, -2));
        linearLayout.addView(u8Var, nqh.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(g82Var, nqh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, nqh.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(a01Var, nqh.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, nqh.o(48, 48));
        linearLayout2.addView(r7Var2, nqh.o(48, 48));
        linearLayout2.addView(r7Var, nqh.o(48, 48));
        this.b.addView(linearLayout2, nqh.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        cke.h(aje.P5, null, view);
        this.b.addView(view, nqh.c(1.0f, -1));
        for (int i7 = 0; i7 < 2; i7++) {
            this.b2[i7] = new nt1(this, launchActivity, (byte) 2);
            this.b2[i7].setAdditionalTranslationY(nm.M(10.0f));
            this.b2[i7].setTranslationZ(nm.M(5.0f));
            this.b.addView(this.b2[i7], nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        k5 k5Var = new k5(launchActivity, true);
        this.c2 = k5Var;
        k5Var.setTag(R.id.fit_width_tag, Integer.valueOf(yv7.P3));
        this.a3.h(k5Var, nm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i8 = aje.Ng;
        cke.Q(k5Var, aje.W(aje.t0(i8), 6, 6), null, cke.M(i8));
        r7 r7Var4 = this.a3;
        byte b6 = 3;
        byte b7 = 1;
        a8 d = r7Var4.d(1, 0, null, ki6.L0(2131742846), true, true, r7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        r7 r7Var5 = this.a3;
        a8 d2 = r7Var5.d(2, 0, null, ki6.L0(2131742799), true, true, r7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i9 = aje.fh;
        d.setCheckColor(i9);
        d.d(aje.t0(i9), aje.t0(i9));
        d2.setCheckColor(i9);
        d2.d(aje.t0(i9), aje.t0(i9));
        Paint paint3 = new Paint(1);
        paint3.setColor(aje.t0(aje.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = this.a3.f(null, ki6.L0(2131742844), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        a8 f2 = this.a3.f(null, ki6.L0(2131742727), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        pf6 pf6Var = new pf6(of6.a());
        this.i3 = pf6Var;
        a8 f3 = this.a3.f(pf6Var, ki6.L0(2131744765), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(ki6.L0(of6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(aje.c0(aje.t0(i8), 1));
        int i10 = (ki6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ki6.a0;
        rightIcon.setLayoutParams(nqh.d(40, 40.0f, i10, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(ro2.f(0.3f, aje.t0(aje.Pg), -16777216));
        boolean z3 = ki6.a0;
        FrameLayout.LayoutParams d3 = nqh.d(-1, 28.0f, i10, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i11 = 0; i11 < 2; i11++) {
            View view3 = viewArr[i11];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = ki6.a0 ? nm.M(60.0f) : 0;
                layoutParams.rightMargin = ki6.a0 ? 0 : nm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(ki6.L0(2131744736));
        this.h3.getRightIcon().setOnClickListener(new yd5(this, b6));
        TextView b8 = this.a3.b(ro2.f(0.3f, aje.t0(aje.Pg), -16777216));
        this.u3 = b8;
        ((ViewGroup.MarginLayoutParams) b8.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b8.getLayoutParams()).bottomMargin = 0;
        a8 f4 = this.a3.f(this.V2, ki6.L0(pe2.W(this.R2) ? 2131742930 : 2131742829), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        a8 f5 = this.a3.f(this.V2, ki6.L0(2131742830), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        a8 e = this.a3.e(3, R.drawable.msg_link, ki6.L0(2131742782));
        this.d3 = e;
        ig5 ig5Var = new ig5();
        this.V2 = ig5Var;
        a8 e2 = this.a3.e(9, R.drawable.msg_screencast, ki6.L0(2131742881));
        this.n3 = e2;
        a8 f6 = this.a3.f(ig5Var, ki6.L0(2131742793), 5, true, 0);
        this.m3 = f6;
        ig5Var.g = f6.getImageView();
        a8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, ki6.L0(2131742929));
        this.r3 = e3;
        a8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, ki6.L0(2131742931));
        this.s3 = e4;
        byte b9 = 4;
        a8 e5 = this.a3.e(4, R.drawable.msg_cancel, ki6.L0(c1() ? 2131742824 : pe2.W(this.R2) ? 2131742926 : 2131742825));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(aje.t0(aje.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i12 = aje.Qg;
        e3.d(aje.t0(i12), aje.t0(i12));
        e4.d(aje.t0(i12), aje.t0(i12));
        this.f3.d(aje.t0(i12), aje.t0(i12));
        this.g3.d(aje.t0(i12), aje.t0(i12));
        v1(this.h3, aje.t0(i12));
        int i13 = aje.eh;
        e5.d(aje.t0(i13), aje.t0(i13));
        e.d(aje.t0(i12), aje.t0(i12));
        f4.d(aje.t0(i12), aje.t0(i12));
        f5.d(aje.t0(i12), aje.t0(i12));
        f6.d(aje.t0(i12), aje.t0(i12));
        e2.d(aje.t0(i12), aje.t0(i12));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new ag5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new yd5(this, b9));
        ov ovVar = new ov((byte) 24, (Context) launchActivity, (Object) this);
        this.d4 = ovVar;
        ve5 ve5Var = new ve5(this);
        this.C4 = ve5Var;
        final byte b10 = 0;
        ovVar.setClipToPadding(false);
        ve5Var.C = false;
        ve5Var.o = h63.f;
        ve5Var.d = (short) 350;
        ve5Var.c = (short) 350;
        ve5Var.e = (short) 350;
        ovVar.setItemAnimator(ve5Var);
        ovVar.setOnScrollListener(new qe5(this, b7));
        ovVar.setClipChildren(false);
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        ovVar.setLayoutManager(tb6Var);
        rg5 rg5Var = new rg5(ne2Var, this.a, this);
        this.g4 = rg5Var;
        ovVar.setAdapter(rg5Var);
        rg5Var.F(ovVar, false);
        ovVar.setOnItemClickListener(new ye9(this) { // from class: zd5
            public final /* synthetic */ mg5 b;

            {
                this.b = this;
            }

            @Override // ye9
            public final void f(int i52, View view4) {
                byte b52 = b10;
                mg5 mg5Var2 = this.b;
                switch (b52) {
                    case 0:
                        qg5 qg5Var = (qg5) view4;
                        if (qg5Var.getVideoParticipant() != null) {
                            mg5Var2.R0(qg5Var.getVideoParticipant());
                            break;
                        } else {
                            mg5Var2.R0(new oe2(qg5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        sg5 sg5Var = (sg5) view4;
                        if (sg5Var.getParticipant() != null) {
                            mg5Var2.R0(sg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new be5(this, b10));
        ovVar.setVisibility(8);
        ovVar.i(new tj3((byte) 6));
        we5 we5Var = new we5(this, launchActivity, this.I1, ovVar, this.Q3, this.S2, this);
        this.S3 = we5Var;
        we5Var.setClipChildren(false);
        rg5Var.E(this.Q3, we5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, we5Var);
        }
        xe5 xe5Var = new xe5(this, launchActivity);
        this.s4 = xe5Var;
        ye5 ye5Var = new ye5(this, launchActivity, this.G1, this.I1, xe5Var);
        this.k1 = ye5Var;
        ye5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ye5Var.setInvalidateWithParent(true);
        xe5Var.setProfileGalleryView(ye5Var);
        af5 af5Var = new af5(this, launchActivity);
        this.r4 = af5Var;
        af5Var.setVisibility(8);
        ye5Var.setVisibility(0);
        ye5Var.b(new uw(this, b7));
        byte b11 = 15;
        ub ubVar = new ub(b11, launchActivity, this);
        this.T3 = ubVar;
        this.b.addView(we5Var);
        we5Var.addView(ovVar, nqh.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, nqh.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, nqh.e(-1, 0, 83));
        fh5 fh5Var = new fh5(launchActivity);
        this.U1 = fh5Var;
        fh5Var.setDelegate(new bf5(this));
        fh5Var.setClickCellDelegate(new yd3(this, b11));
        ne2 ne2Var2 = this.S2;
        if (ne2Var2 != null) {
            fh5Var.J0(this.m1.a, ne2Var2.h(false));
        }
        this.b.addView(fh5Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        rf6 rf6Var = new rf6(launchActivity);
        this.j3 = rf6Var;
        rf6Var.setOnContentHeightChanged(new ae5(this, b7));
        this.b.addView(rf6Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new of6(new oe5(this));
        vo voVar = new vo(launchActivity, false, true, true);
        this.E1 = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, h63.h);
        voVar.setTypeface(nm.o());
        this.b.addView(this.n1);
        cf5 cf5Var = new cf5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = cf5Var;
        cf5Var.N = true;
        cf5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        cf5Var.getEditText().setLinkTextColor(-11683585);
        cf5Var.setHint(ki6.L0(2131743377));
        cf5Var.getEditText().addTextChangedListener(new h25(this, b7));
        cf5Var.v();
        df5 df5Var = new df5(this, launchActivity);
        this.y1 = df5Var;
        this.b.addView(df5Var, nqh.c(-1.0f, -1));
        a6 a6Var = new a6(launchActivity, (byte) 19);
        this.x1 = a6Var;
        a6Var.addView(cf5Var, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        a6Var.addView(voVar, nqh.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        voVar.setTranslationY(-nm.M(20.0f));
        this.b.addView(a6Var, nqh.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i14 = aje.c6;
        cke.R(imageView2, aje.d0(P(i14), 1, -1), null, cke.M(i14), this.K0);
        int i15 = aje.Z6;
        wie wieVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView2, i15, wieVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new yd5(this, (byte) 5));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        cke.R(imageView3, aje.d0(P(i14), 1, -1), null, cke.M(i14), this.K0);
        cke.s(imageView3, aje.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new yd5(this, (byte) 6));
        a6Var.addView(imageView2, nqh.e(48, 48, 85));
        a6Var.addView(imageView3, nqh.e(48, 48, 85));
        this.b.addView(ubVar);
        af5Var.addView(ye5Var, nqh.c(-1.0f, -1));
        af5Var.addView(xe5Var, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(af5Var, nqh.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (p5cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (pe2.T(this.R2) && (tubVar2 = this.R2) != null && !tubVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, nqh.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            wy7 wy7Var = new wy7(launchActivity);
            wy7Var.setTextColor(-1);
            wy7Var.setSelectorColor(-9598483);
            wy7Var.setTextOffset(nm.M(10.0f));
            wy7Var.setItemCount(5);
            ff5 ff5Var = new ff5(launchActivity);
            ff5Var.setItemCount(5);
            ff5Var.setTextColor(-1);
            ff5Var.setSelectorColor(-9598483);
            ff5Var.setTextOffset(-nm.M(10.0f));
            gf5 gf5Var = new gf5(launchActivity);
            gf5Var.setItemCount(5);
            gf5Var.setTextColor(-1);
            gf5Var.setSelectorColor(-9598483);
            gf5Var.setTextOffset(-nm.M(34.0f));
            u8 u8Var2 = new u8(launchActivity);
            this.L1 = u8Var2;
            u8Var2.setLines(1);
            u8Var2.setSingleLine(true);
            u8Var2.setEllipsize(TextUtils.TruncateAt.END);
            u8Var2.setGravity(17);
            u8Var2.setTextColor(-1);
            u8Var2.setTypeface(nm.o());
            u8Var2.setTextSize(1, 14.0f);
            this.b.addView(u8Var2, nqh.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            u8Var2.setOnClickListener(new de5(this, wy7Var, ff5Var, gf5Var, tubVar, j5Var, p5cVar2, (byte) 0));
            lj ljVar = new lj(launchActivity, wy7Var, ff5Var, gf5Var, (byte) 7);
            this.J1 = ljVar;
            ljVar.setWeightSum(1.0f);
            ljVar.setOrientation(0);
            this.b.addView(ljVar, nqh.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i16 = calendar.get(1);
            int i17 = calendar.get(6);
            ljVar.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
            wy7Var.setMinValue(0);
            wy7Var.setMaxValue(365);
            wy7Var.setWrapSelectorWheel(false);
            wy7Var.setFormatter(new po0(currentTimeMillis, calendar, i16, (byte) 1));
            yu yuVar = new yu((Object) this, (Object) wy7Var, (Object) ff5Var, (Object) gf5Var, (byte) 12);
            wy7Var.setOnValueChangedListener(yuVar);
            ff5Var.setMinValue(0);
            ff5Var.setMaxValue(23);
            ljVar.addView(ff5Var, nqh.l(0.2f, 0, yv7.s4));
            ff5Var.setFormatter(new ua5((byte) 5));
            ff5Var.setOnValueChangedListener(yuVar);
            gf5Var.setMinValue(0);
            gf5Var.setMaxValue(59);
            gf5Var.setValue(0);
            gf5Var.setFormatter(new ua5((byte) 6));
            ljVar.addView(gf5Var, nqh.l(0.3f, 0, yv7.s4));
            gf5Var.setOnValueChangedListener(yuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i18 = calendar.get(6);
            int i19 = calendar.get(12);
            int i20 = calendar.get(11);
            wy7Var.setValue(i17 != i18 ? 1 : 0);
            gf5Var.setValue(i19);
            ff5Var.setValue(i20);
            mg5Var = this;
            qk.g(u8Var2, textView, 0L, 604800L, 2, wy7Var, ff5Var, gf5Var);
        } else {
            mg5Var = this;
        }
        final byte b12 = 0;
        if5 if5Var = new if5(mg5Var, (ViewGroup) mg5Var.getWindow().getDecorView(), mg5Var.b, b12);
        mg5Var.U3 = if5Var;
        if5Var.E = new ze5(mg5Var);
        ye5Var.setPinchToZoomHelper(if5Var);
        mg5Var.q1.setOnClickListener(new View.OnClickListener(mg5Var) { // from class: ee5
            public final /* synthetic */ mg5 b;

            {
                this.b = mg5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b62 = b12;
                LaunchActivity launchActivity2 = launchActivity;
                mg5 mg5Var2 = this.b;
                switch (b62) {
                    case 0:
                        LaunchActivity launchActivity3 = mg5Var2.a2;
                        if (launchActivity3 != null && launchActivity3.checkSelfPermission("android.permission.CAMERA") != 0) {
                            mg5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, yv7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                mg5Var2.H1(true, false);
                                mg5Var2.G1(false);
                                mg5Var2.S2.B();
                                mg5Var2.z0(true);
                                mg5Var2.n1.requestLayout();
                                break;
                            } else {
                                mg5Var2.b2[0].d(1, false);
                                if (mg5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    jf5 jf5Var = new jf5(mg5Var2, launchActivity2, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    mg5Var2.s2 = jf5Var;
                                    jf5Var.setBottomPadding(mg5Var2.b.getPaddingBottom());
                                    mg5Var2.c.addView(mg5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        we5 we5Var2 = mg5Var2.S3;
                        qu3 qu3Var = we5Var2.l0;
                        if (we5Var2.k0) {
                            nm.r(qu3Var);
                        }
                        nm.i3(qu3Var, 3000L);
                        we5Var2.k0 = true;
                        ne2 ne2Var22 = mg5Var2.S2;
                        if (ne2Var22 != null && !ne2Var22.k()) {
                            mg5Var2.A1();
                            mg5.h1(launchActivity2, new ae5(mg5Var2, (byte) 4), false, false);
                            break;
                        } else {
                            mg5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        mg5Var.F1(false);
        mg5Var.A1();
        mg5Var.G1(false);
        mg5Var.H1(false, false);
        mg5Var.q1(0.0f);
        mg5Var.I1();
        mg5Var.b.addView(new FrameLayout(launchActivity), nqh.e(-1, yv7.d3, 87));
        mg5Var.t1.setOnClickListener(new yd5(mg5Var, (byte) 7));
        mg5Var.F0();
        cxh.a(mg5Var.q1);
        cxh.a(mg5Var.r1);
        cxh.a(mg5Var.o1);
        cxh.a(mg5Var.p1);
        cxh.a(mg5Var.u1);
        cxh.a(mg5Var.s1);
        cxh.a(mg5Var.t1);
        ViewGroup viewGroup2 = mg5Var.b;
        be5 be5Var = new be5(mg5Var, (byte) 1);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(viewGroup2, be5Var);
    }

    public static void O0(LaunchActivity launchActivity, j5 j5Var, tub tubVar, p5c p5cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        mg5 mg5Var;
        a1c a1cVar;
        ne2 ne2Var;
        if (r5 == null && kz9.T0 == null) {
            if (p5cVar != null) {
                ne2 i1 = gj7.w1(j5Var.a).i1(tubVar.id, false, null);
                if (i1 != null && (a1cVar = i1.b) != null && a1cVar.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                mg5 mg5Var2 = new mg5(launchActivity2, j5Var, i1, tubVar, p5cVar, z, str);
                r5 = mg5Var2;
                mg5Var = mg5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (ne2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                a1c a1cVar2 = ne2Var.b;
                if (a1cVar2 != null && a1cVar2.rtmp_stream && !ne2Var.k()) {
                    if (kz9.T0 != null || launchActivity == null) {
                        return;
                    }
                    kz9 kz9Var = new kz9(launchActivity, j5Var, ne2Var, gj7.w1(j5Var.a).O0(Long.valueOf(ne2Var.c)));
                    kz9.T0 = kz9Var;
                    kz9Var.show();
                    return;
                }
                tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(ne2Var.c));
                ne2Var.b(true);
                mg5Var = new mg5(launchActivity, j5Var, ne2Var, O0, null, z, str);
                r5 = mg5Var;
                launchActivity2 = launchActivity;
            }
            mg5Var.a2 = launchActivity2;
            nm.h3(new wq3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return ki6.M0(2131742944, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ki6.M0(2131742945, null) : ki6.M0(2131742946, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ki6.M0(2131742948, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ki6.M0(2131742943, null) : ki6.a0(null, null, 2131742942, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ki6.M0(2131742940, null) : ki6.M0(2131742941, null) : ki6.M0(2131742939, null);
    }

    public static String X0() {
        return f14.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        a1c a1cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            tub chat = sharedInstance.getChat();
            ne2 ne2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !pe2.w(14, chat)) {
                m1(ne2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ze zeVar = alertDialog$Builder.a;
            if (isConference) {
                zeVar.V = ki6.M0(2131742913, null);
                zeVar.X = ki6.M0(2131742914, null);
            } else if (pe2.W(chat)) {
                zeVar.V = ki6.M0(2131742916, null);
                zeVar.X = ki6.M0(2131742917, null);
            } else {
                zeVar.V = ki6.M0(2131742806, null);
                zeVar.X = ki6.M0(2131742807, null);
            }
            sharedInstance.getAccount();
            ni2[] ni2VarArr = new ni2[1];
            LinearLayout j = g59.j(context, 1);
            if (!sharedInstance.isConference() || (ne2Var != null && (a1cVar = ne2Var.b) != null && a1cVar.creator)) {
                ni2 ni2Var = new ni2(context, 1);
                ni2VarArr[0] = ni2Var;
                ni2Var.setBackground(aje.L0(false));
                if (z) {
                    ni2VarArr[0].setTextColor(aje.v0(null, aje.d5, false));
                } else {
                    ni2VarArr[0].setTextColor(aje.v0(null, aje.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ni2VarArr[0].getCheckBoxView();
                    int i = aje.ah;
                    int i2 = aje.Yg;
                    int i3 = aje.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                ni2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ni2VarArr[0].e(ki6.M0(2131742915, null), "", false, false, false);
                } else if (pe2.W(chat)) {
                    ni2VarArr[0].e(ki6.M0(2131742918, null), "", false, false, false);
                } else {
                    ni2VarArr[0].e(ki6.M0(2131742808, null), "", false, false, false);
                }
                ni2VarArr[0].setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                j.addView(ni2VarArr[0], nqh.o(-1, -2));
                ni2VarArr[0].setOnClickListener(new si(ni2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            zeVar.M = aje.Yg;
            alertDialog$Builder.j(ki6.M0(2131742809, null), new ip1((Object) ne2Var, (Object) ni2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
                zeVar.k(aje.v0(null, aje.dh, false));
            }
            zeVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.eh, null);
            }
            zeVar.p(aje.v0(null, aje.Qg, false));
        }
    }

    public static void m1(ne2 ne2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ne2Var != null) {
            ArrayList arrayList = ne2Var.f;
            ArrayList arrayList2 = ne2Var.e;
            d1c d1cVar = (d1c) ne2Var.d.f(j);
            if (d1cVar != null) {
                ne2Var.d.e(j);
                arrayList2.remove(d1cVar);
                ne2Var.g.remove(d1cVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (xa7.G1(((oe2) arrayList.get(i)).a.peer) == xa7.G1(d1cVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                a1c a1cVar = ne2Var.b;
                a1cVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                d1c d1cVar2 = (d1c) arrayList2.get(i2);
                d1cVar2.lastActiveDate = d1cVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        yv7.e().k(yv7.w2, new Object[0]);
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

    public final void A0(sg5 sg5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (sg5Var.getRenderer() != null) {
                sg5Var.getRenderer().setPrimaryView(null);
                sg5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (sg5Var.getRenderer() == null) {
            sg5Var.setRenderer(lh5.c(this.Q3, this.S3, sg5Var, null, null, sg5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        ne2 ne2Var;
        a1c a1cVar;
        a1c a1cVar2;
        tub tubVar;
        tub tubVar2;
        ne2 ne2Var2 = this.S2;
        r7 r7Var = this.a3;
        r7 r7Var2 = this.c3;
        if (ne2Var2 == null || ne2Var2.k()) {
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
        tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = pe2.y(3, this.R2);
        a8 a8Var = this.d3;
        if (y || (((!pe2.T(this.R2) || ((tubVar2 = this.R2) != null && tubVar2.megagroup)) && (pe2.t0(this.R2) || pe2.y(3, this.R2))) || (pe2.T(this.R2) && (tubVar = this.R2) != null && !tubVar.megagroup && pe2.t0(tubVar)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        ne2 ne2Var3 = this.S2;
        a8 a8Var2 = this.s3;
        a8 a8Var3 = this.r3;
        if (ne2Var3 == null || (a1cVar2 = ne2Var3.b) == null || !a1cVar2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(a1cVar2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
        ne2 ne2Var4 = this.S2;
        a8 a8Var4 = this.g3;
        if (ne2Var4 == null || ne2Var4.k() || !(d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(fna.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(ki6.M0(fna.E0 ? 2131742725 : 2131742726, null));
        ne2 ne2Var5 = this.S2;
        int i = (ne2Var5 == null || ne2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        a8 a8Var5 = this.h3;
        a8Var5.setVisibility(i);
        boolean a = of6.a();
        this.i3.a(a, false);
        a8Var5.setSubtext(ki6.M0(a ? 2131744763 : 2131744764, null));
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
            ig5 ig5Var = this.V2;
            ig5Var.f = z;
            ig5Var.d = 1.0f;
            ig5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ae5 ae5Var = this.w3;
            if (z2) {
                if (ae5Var == null) {
                    ae5 ae5Var2 = new ae5(this, (byte) 5);
                    this.w3 = ae5Var2;
                    nm.i3(ae5Var2, 1000L);
                }
                a8Var8.setText(ki6.M0(2131742768, null));
            } else {
                if (ae5Var != null) {
                    nm.r(ae5Var);
                    this.w3 = null;
                }
                a8Var8.setText(ki6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.k(ki6.M0(2131742881, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.k(ki6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(8);
            } else if (z4) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
                a8Var9.k(ki6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(ki6.M0(2131742879, null));
            } else {
                a8Var9.k(ki6.M0(2131742881, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(ki6.M0(2131742881, null));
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
        r7Var.Q(4, (c1() && ((ne2Var = this.S2) == null || (a1cVar = ne2Var.b) == null || !a1cVar.creator)) ? false : true);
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
            long G1 = xa7.G1(this.t2);
            boolean D = fj3.D(G1);
            int i2 = j5Var.a;
            k5Var.setObject(D ? gj7.w1(i2).b2(Long.valueOf(G1)) : gj7.w1(i2).O0(Long.valueOf(-G1)));
        }
        tub tubVar3 = this.R2;
        if (tubVar3 == null || pe2.W(tubVar3) || !e1() || a8Var.getVisibility() != 8) {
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
                h63 h63Var = h63.f;
                duration.setInterpolator(h63Var).start();
                a01Var.getTitleTextView().animate().translationY(!z ? 0.0f : nm.M(23.0f)).setDuration(300L).setInterpolator(h63Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                hua subtitleTextView = a01Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                byte b = 2;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<hua, Float>) property, a01Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : nm.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(h63Var);
                this.I4.addListener(new vl4(this, z, (byte) 3));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a01Var.getAdditionalSubtitleTextView(), (Property<hua, Float>) property, !z ? 0.0f : nm.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(h63Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(a01Var, (Property<a01, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<g82, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new hf5(this, b));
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
            h63 h63Var2 = h63.f;
            duration2.setInterpolator(h63Var2).start();
            a01Var.getTitleTextView().animate().translationY(!z ? 0.0f : nm.M(23.0f)).setDuration(300L).setInterpolator(h63Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            hua subtitleTextView2 = a01Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            byte b2 = 2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<hua, Float>) property3, a01Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : nm.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(h63Var2);
            this.I4.addListener(new vl4(this, z, (byte) 3));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(a01Var.getAdditionalSubtitleTextView(), (Property<hua, Float>) property3, !z ? 0.0f : nm.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(h63Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(a01Var, (Property<a01, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<g82, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new hf5(this, b2));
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
        ne2 ne2Var;
        ne2 ne2Var2;
        a1c a1cVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        we5 we5Var = this.S3;
        if (we5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((lh5) arrayList2.get(i)).f();
                we5Var.removeView((View) arrayList2.get(i));
                ((lh5) arrayList2.get(i)).e();
                ((lh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (we5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(we5Var);
            }
        }
        of6 of6Var = this.k3;
        if (of6Var.d) {
            of6Var.d = false;
            Thread thread = of6Var.e;
            if (thread != null) {
                thread.interrupt();
                of6Var.e = null;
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
        rh5.k(getContext());
        ne2 ne2Var3 = this.S2;
        if (ne2Var3 != null) {
            ArrayList arrayList3 = ne2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((d1c) arrayList3.get(i2)).hasCameraFrame = 0;
                ((d1c) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((d1c) arrayList3.get(i2)).videoIndex = 0;
            }
            ne2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (ne2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        j5 j5Var = this.m1;
        long j = ne2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (ne2Var2 = sharedInstance.groupCall) == null || (a1cVar = ne2Var2.b) == null || a1cVar.id != j) {
            yv7.e().a(new pf5(j, launchActivity2, j5Var), yv7.w2);
        } else {
            O0(launchActivity2, j5Var, null, null, false, null);
        }
    }

    public final boolean C0() {
        a1c a1cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return pe2.w(14, this.R2);
        }
        ne2 ne2Var = this.S2;
        return (ne2Var == null || (a1cVar = ne2Var.b) == null || !a1cVar.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        ne2 ne2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = of6.a() && (ne2Var = this.S2) != null && !ne2Var.k() && r5 == this;
            of6 of6Var = this.k3;
            if (!z2) {
                if (of6Var.d) {
                    of6 of6Var2 = this.k3;
                    if (of6Var2.d) {
                        of6Var2.d = false;
                        Thread thread = of6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            of6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    rf6 rf6Var = this.j3;
                    rf6Var.getClass();
                    ArrayList arrayList = new ArrayList(rf6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        qf6 qf6Var = (qf6) obj;
                        rf6Var.a.remove(qf6Var);
                        rf6Var.removeView(qf6Var);
                    }
                    return;
                }
                return;
            }
            if (of6Var.d) {
                return;
            }
            final of6 of6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            tub tubVar = this.R2;
            long j = tubVar != null ? -tubVar.id : 0L;
            if (of6Var3.d) {
                return;
            }
            of6Var3.d = true;
            final bl2 w0 = DictationAsr.w0(sq3.f(context, i2, j));
            boolean M = DictationAsr.M();
            of6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    xp3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        xp3 xp3Var = k0[i3];
                        if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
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
            g59.r(of6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((xp3) w0.b, false, new yp3() { // from class: lf6
                @Override // yp3
                public final void a(boolean z3) {
                    of6 of6Var4 = of6.this;
                    bl2 bl2Var = w0;
                    if (of6Var4.d) {
                        if (!z3) {
                            of6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new j66(of6Var4, bl2Var, (byte) 18), "LiveCaptions");
                        of6Var4.e = thread2;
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
        lg5[] lg5VarArr;
        boolean z3;
        lg5 lg5Var;
        lg5 lg5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        pa9 pa9Var = this.C2;
        if (i == 7) {
            M0 = ki6.M0(2131742838, null);
            L5 = pa9Var.L(yv7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = ki6.M0(2131742762, null);
                        str2 = ki6.M0(2131742746, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = pa9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? pa9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = pa9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = pa9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = pa9Var.L(yv7.M3);
                        } else if (b2 == 2) {
                            L4 = pa9Var.L(36);
                        } else {
                            L3 = pa9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = ki6.M0(c1() ? 2131742677 : 2131742676, null);
                        L3 = pa9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = ki6.M0(2131742736, null);
                        L3 = pa9Var.L(99);
                    } else {
                        if (i != 4) {
                            d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
                            boolean z6 = (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? pa9Var.L(yv7.h5) : b3 == 6 ? pa9Var.L(yv7.w4) : b3 == 1 ? pa9Var.L(yv7.C2) : pa9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = pa9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = pa9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? pa9Var.L(36) : pa9Var.L(99);
                                    if (i != 3) {
                                        M0 = ki6.M0(2131751732, null);
                                    } else {
                                        M0 = ki6.M0(2131742736, null);
                                        str2 = ki6.M0(2131742735, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? ss6.o(M0, " ", str) : M0;
                                    mjf mjfVar = this.u1;
                                    mjfVar.setContentDescription(o);
                                    mjfVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    qj1 qj1Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                pa9Var.I(376);
                                            } else if (i == 7) {
                                                pa9Var.I(yv7.C2);
                                            } else if (i == 6) {
                                                pa9Var.I(yv7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    pa9Var.I(376);
                                                } else if (b4 == 7) {
                                                    pa9Var.I(yv7.O5);
                                                } else if (b4 == 6) {
                                                    pa9Var.I(yv7.f3);
                                                } else if (b4 == 2) {
                                                    pa9Var.I(0);
                                                    i2 = 0;
                                                    qj1Var.d();
                                                    qj1Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    pa9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    pa9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    pa9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            pa9Var.I(yv7.w4);
                                                        } else if (b5 == 6) {
                                                            pa9Var.I(yv7.M3);
                                                        } else if (b5 == 1) {
                                                            pa9Var.I(136);
                                                        } else {
                                                            pa9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        pa9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        pa9Var.I(yv7.O5);
                                                    } else if (b5 == 6) {
                                                        pa9Var.I(yv7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        pa9Var.I(0);
                                                    } else {
                                                        pa9Var.I(69);
                                                    }
                                                }
                                                qj1Var.d();
                                                qj1Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        qj1Var.d();
                                        qj1Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        pa9Var.J(pa9Var.f - 1, false, true);
                                        qj1Var.setVisibility(0);
                                    }
                                    mjfVar.invalidate();
                                    b = this.y3;
                                    lg5VarArr = this.C3;
                                    if (lg5VarArr[b] == null) {
                                        lg5VarArr[b] = new lg5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            lg5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                lg5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{aje.v0(null, aje.Rh, false), aje.v0(null, aje.Th, false), aje.v0(null, aje.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    lg5 lg5Var3 = lg5VarArr[b7];
                                                    z3 = false;
                                                    lg5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{aje.v0(null, aje.sh, false), aje.v0(null, aje.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    lg5Var = lg5VarArr[this.y3];
                                                    lg5Var2 = this.F3;
                                                    if (lg5Var == lg5Var2) {
                                                        this.E3 = lg5Var2;
                                                        this.F3 = lg5Var;
                                                        if (lg5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        lg5Var = lg5Var2;
                                                    }
                                                    if (!z) {
                                                        if (lg5Var != null) {
                                                            byte b8 = lg5Var.i;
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
                                                lg5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{aje.v0(null, aje.oh, false), aje.v0(null, aje.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    lg5Var = lg5VarArr[this.y3];
                                    lg5Var2 = this.F3;
                                    if (lg5Var == lg5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = pa9Var.L(yv7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            mjf mjfVar2 = this.u1;
                            mjfVar2.setContentDescription(o);
                            mjfVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            qj1 qj1Var2 = this.v1;
                            if (z) {
                            }
                            mjfVar2.invalidate();
                            b = this.y3;
                            lg5VarArr = this.C3;
                            if (lg5VarArr[b] == null) {
                            }
                            z3 = false;
                            lg5Var = lg5VarArr[this.y3];
                            lg5Var2 = this.F3;
                            if (lg5Var == lg5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = ki6.M0(2131742732, null);
                        str2 = ki6.M0(2131742733, null);
                        L3 = pa9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    mjf mjfVar22 = this.u1;
                    mjfVar22.setContentDescription(o);
                    mjfVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    qj1 qj1Var22 = this.v1;
                    if (z) {
                    }
                    mjfVar22.invalidate();
                    b = this.y3;
                    lg5VarArr = this.C3;
                    if (lg5VarArr[b] == null) {
                    }
                    z3 = false;
                    lg5Var = lg5VarArr[this.y3];
                    lg5Var2 = this.F3;
                    if (lg5Var == lg5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = ki6.M0(2131742775, null);
                L4 = pa9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                mjf mjfVar222 = this.u1;
                mjfVar222.setContentDescription(o);
                mjfVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                qj1 qj1Var222 = this.v1;
                if (z) {
                }
                mjfVar222.invalidate();
                b = this.y3;
                lg5VarArr = this.C3;
                if (lg5VarArr[b] == null) {
                }
                z3 = false;
                lg5Var = lg5VarArr[this.y3];
                lg5Var2 = this.F3;
                if (lg5Var == lg5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = ki6.M0(2131742783, null);
            L5 = pa9Var.L(yv7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        mjf mjfVar2222 = this.u1;
        mjfVar2222.setContentDescription(o);
        mjfVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        qj1 qj1Var2222 = this.v1;
        if (z) {
        }
        mjfVar2222.invalidate();
        b = this.y3;
        lg5VarArr = this.C3;
        if (lg5VarArr[b] == null) {
        }
        z3 = false;
        lg5Var = lg5VarArr[this.y3];
        lg5Var2 = this.F3;
        if (lg5Var == lg5Var2) {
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
        ne2 ne2Var = this.S2;
        int i = currentTime - ne2Var.b.record_start_date;
        boolean z = ne2Var.w;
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
            qu3 qu3Var = this.n4;
            nm.r(qu3Var);
            qu3Var.run();
            ne2 ne2Var = this.S2;
            qx qxVar = this.I1;
            if (ne2Var == null || ne2Var.k()) {
                qxVar.setVisibility(4);
            } else {
                qxVar.setVisibility(0);
            }
            boolean W = pe2.W(this.R2);
            a8 a8Var = this.q3;
            if (W) {
                a8Var.setText(ki6.M0(2131742933, null));
            } else {
                a8Var.setText(ki6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (h63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            h63 h63Var = h63.f;
            this.O2 = h63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * h63Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ljVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        wf5 wf5Var = this.N1;
        wf5Var.setAlpha(f);
        wf5Var.setScaleX(interpolation);
        wf5Var.setScaleY(interpolation);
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

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            re5 re5Var = this.n1;
            re5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            re5Var.invalidate();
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
        df5 df5Var = this.y1;
        df5Var.setAlpha(f);
        if (a6Var.getVisibility() != i) {
            a6Var.setVisibility(i);
            df5Var.setVisibility(i);
            if (i == 8) {
                cf5 cf5Var = this.z1;
                if (cf5Var.isFocused()) {
                    cf5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        mjf mjfVar = this.r1;
        if (mjfVar == null || mjfVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        re5 re5Var = this.n1;
        if (sharedInstance == null) {
            mjfVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, ki6.M0(2131742882, null), false, z);
            boolean z2 = pe2.t0(this.R2) || (pe2.N(this.R2) && pe2.w(3, this.R2));
            ng5 ng5Var = (ng5) re5Var.c.get(mjfVar);
            if (ng5Var != null) {
                ng5Var.d.a(z2, z);
                mjfVar.setEnabled(z2);
            }
            mjfVar.b(true, false);
            return;
        }
        ng5 ng5Var2 = (ng5) re5Var.c.get(mjfVar);
        if (ng5Var2 != null) {
            ng5Var2.d.a(true, z);
            mjfVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            mjfVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, ki6.M0(2131742948, null), false, z);
        } else if (z4) {
            mjfVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, ki6.M0(2131742684, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            mjfVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, ki6.M0(2131742946, null), false, z);
        } else {
            mjfVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, ki6.M0(2131742684, null), false, z);
        }
        mjfVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            nm.Q3(this.T1, i);
        }
        mjf mjfVar2 = this.p1;
        if (mjfVar2.getVisibility() == 0) {
            mjfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            mjfVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        vc9 vc9Var = this.C1;
        if (vc9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            vc9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            vc9 vc9Var2 = this.C1;
            if (vc9Var2.R0 || f != 1.0f) {
                return;
            }
            vc9Var2.R0 = true;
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
        mjf mjfVar;
        mjf mjfVar2;
        mjf mjfVar3;
        boolean z10;
        ne2 ne2Var = this.S2;
        mjf mjfVar4 = this.s1;
        int i3 = 6;
        if (ne2Var == null || ne2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            mjfVar4.c(R.drawable.calls_decline, -1, aje.v0(null, aje.mh, false), 0.3f, false, ki6.M0(2131751964, null), false, false);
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
                d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
                z4 = d1cVar == null && !d1cVar.can_self_unmute && d1cVar.muted && !C0();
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
                we5 we5Var = this.S3;
                int i6 = i5 + ((we5Var == null && we5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                mjf mjfVar5 = this.q1;
                if (z5) {
                    mjfVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, ki6.M0(2131742934, null), !z11, z);
                    mjfVar5.b(true, false);
                }
                mjf mjfVar6 = this.o1;
                if (i2 != 0) {
                    mjfVar6.c(0, -1, 0, 1.0f, true, ki6.M0(2131742851, null), false, false);
                    mjfVar6.b(true, false);
                }
                mjf mjfVar7 = this.p1;
                if (z8) {
                    mjfVar = mjfVar6;
                    mjfVar2 = mjfVar5;
                    mjfVar3 = mjfVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        nm.Q3(this.T1, i7);
                    }
                    mjfVar2 = mjfVar5;
                    mjfVar = mjfVar6;
                    mjfVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    mjfVar3 = mjfVar7;
                    z10 = z;
                    mjfVar3.b(U0() != 1, z10);
                }
                mjf mjfVar8 = mjfVar3;
                mjfVar4.c(R.drawable.calls_decline, -1, aje.v0(null, aje.mh, false), 0.3f, false, ki6.M0(2131742809, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                mjfVar2.d(true, z10);
                mjfVar.d(true, z10);
                mjfVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        d1c d1cVar2 = (d1c) this.S2.d.f(xa7.G1(this.t2));
        if (sharedInstance.micSwitching || d1cVar2 == null || d1cVar2.can_self_unmute || !d1cVar2.muted || C0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && d1cVar2 != null && d1cVar2.muted && !isMicMute) {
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
            if (d1cVar2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        d1c d1cVar3 = (d1c) this.S2.d.f(xa7.G1(this.t2));
        if (d1cVar3 == null) {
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
        we5 we5Var2 = this.S3;
        int i62 = i52 + ((we5Var2 == null && we5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        mjf mjfVar52 = this.q1;
        if (z5) {
        }
        mjf mjfVar62 = this.o1;
        if (i2 != 0) {
        }
        mjf mjfVar72 = this.p1;
        if (z8) {
        }
        mjf mjfVar82 = mjfVar3;
        mjfVar4.c(R.drawable.calls_decline, -1, aje.v0(null, aje.mh, false), 0.3f, false, ki6.M0(2131742809, null), false, false);
        if (z9) {
            G1(false);
        }
        mjfVar2.d(true, z10);
        mjfVar.d(true, z10);
        mjfVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        re5 re5Var = this.n1;
        if (z) {
            re5Var.setTranslationX(0.0f);
            re5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            re5Var.setTranslationX(fo0Var.e * nm.M(94.0f));
            re5Var.setTranslationY(0.0f);
        } else {
            re5Var.setTranslationX(0.0f);
            re5Var.setTranslationY(fo0Var.e * nm.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        tub O0;
        qzc qzcVar;
        a01 a01Var = this.G1;
        if (a01Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            d1c d1cVar = (d1c) this.S2.P.f(j);
            if (!d1cVar.self) {
                we5 we5Var = this.S3;
                we5Var.getClass();
                if (we5Var.x.get(xa7.G1(d1cVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long G1 = xa7.G1(d1cVar.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (G1 > 0) {
                            qzcVar = gj7.w1(i3).b2(Long.valueOf(G1));
                            O0 = null;
                        } else {
                            O0 = gj7.w1(i3).O0(Long.valueOf(G1));
                            qzcVar = null;
                        }
                        if (qzcVar != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (qzcVar != null) {
                                spannableStringBuilder.append(n6f.k(qzcVar, true), new a3f(nm.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new a3f(nm.o()), 0);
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
            String J0 = ki6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            a01Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        a01Var.getSubtitleTextView().k(ki6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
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
        ne2 ne2Var = this.S2;
        ue5 ue5Var = this.W2;
        if (ne2Var == null) {
            if (pe2.W(this.R2)) {
                ue5Var.b(ki6.M0(2131742907, null), z);
                return;
            } else {
                ue5Var.b(ki6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ne2Var.b.title);
        a01 a01Var = this.G1;
        if (isEmpty) {
            tub tubVar = this.R2;
            if (tubVar != null && !tubVar.title.equals(a01Var.getTitle())) {
                tub tubVar2 = this.R2;
                a01 a01Var2 = this.G1;
                if (z) {
                    a01Var2.S(tubVar2.title, true, 180L, null);
                    a01Var.getTitleTextView().setOnClickListener(new yd5(this, (byte) 10));
                } else {
                    a01Var2.setTitle(tubVar2.title);
                }
                if (!pe2.W(this.R2)) {
                    ue5Var.b(ki6.M0(2131742751, null), z);
                } else if (e1()) {
                    ue5Var.b(this.R2.title, z);
                } else {
                    ue5Var.b(ki6.M0(2131742892, null), z);
                }
            } else if (this.R2 == null) {
                a01Var.setTitle(ki6.M0(2131751746, null));
                ue5Var.b(ki6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(a01Var.getTitle())) {
            ne2 ne2Var2 = this.S2;
            a01 a01Var3 = this.G1;
            if (z) {
                a01Var3.S(ne2Var2.b.title, true, 180L, null);
                a01Var.getTitleTextView().setOnClickListener(new yd5(this, (byte) 9));
            } else {
                a01Var3.setTitle(ne2Var2.b.title);
            }
            ue5Var.b(this.S2.b.title, z);
        }
        hua titleTextView = a01Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                ue5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                ue5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new jg5(titleTextView));
            TextView textView = ue5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new jg5(textView), (Drawable) null);
            TextView nextTextView = ue5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new jg5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        o0g o0gVar = this.v3;
        float V1 = nm.V1(u5 ? (1.0f - this.q5.e) * nm.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * nm.M(94.0f)) - (nm.M(104.0f) * this.S3.c)) - nm.M(91.0f), -((o0gVar.d() - this.b.getPaddingBottom()) + f + (nm.M(68.0f) * this.o5.e) + nm.M(10.0f)), o0gVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - nm.M(250.0f));
        rf6 rf6Var = this.j3;
        if (rf6Var != null) {
            i = rf6Var.getContentHeight();
            rf6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        fh5 fh5Var = this.U1;
        fh5Var.setTranslationY(V1 - f2);
        fh5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        s31 s31Var;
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
            n41 n41Var = n41.x;
            if (n41Var == null || (s31Var = n41Var.e) == null || s31Var.getParent() == null || s31Var.getParent().getParent() != this.H) {
                return;
            }
            s31Var.setTop(f > 0.5f);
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
        lh5 lh5Var = this.N4;
        if (lh5Var != null) {
            lh5Var.a.setRoundCorners(nm.M(8.0f));
            lh5 lh5Var2 = this.N4;
            lh5Var2.h = false;
            lh5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        si5 si5Var = this.L4;
        if (si5Var != null && !this.P4 && si5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        si5 si5Var2 = this.L4;
        if (si5Var2 != null) {
            si5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        qg5 qg5Var = this.O4;
        if (qg5Var != null) {
            qg5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = aje.th;
            iArr[0] = aje.v0(null, i2, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.uh, false), aje.v0(null, aje.ih, false));
            iArr[2] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = aje.v0(null, aje.sh, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.hh, false), aje.v0(null, aje.ih, false));
            iArr[2] = aje.v0(null, aje.gh, false);
        } else if (i == 1) {
            iArr[0] = aje.v0(null, aje.ph, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.kh, false), aje.v0(null, aje.lh, false));
            iArr[2] = aje.v0(null, aje.jh, false);
        } else if (d1(i)) {
            iArr[0] = aje.v0(null, aje.Th, false);
            iArr[1] = aje.v0(null, aje.Uh, false);
            iArr[2] = aje.v0(null, aje.Vh, false);
        } else {
            int i3 = aje.th;
            iArr[0] = aje.v0(null, i3, false);
            iArr[1] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.vh, false), aje.v0(null, aje.wh, false));
            iArr[2] = nm.U0(this.M3, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = ro2.f(0.5f, aje.v0(null, aje.Rh, false), aje.v0(null, aje.Th, false));
        } else if (i == 1) {
            iArr[3] = ro2.f(0.75f, aje.v0(null, aje.kh, false), ro2.f(0.5f, aje.v0(null, aje.oh, false), aje.v0(null, aje.qh, false)));
        } else {
            iArr[3] = ro2.f(0.5f, aje.v0(null, aje.sh, false), aje.v0(null, aje.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(oe2 oe2Var) {
        oe2 oe2Var2;
        if (oe2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            we5 we5Var = this.S3;
            if (we5Var.r != null) {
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
                if (oe2Var == null) {
                    if (qxVar.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = qxVar.getViewTreeObserver();
                        of5 of5Var = new of5(this, b2);
                        this.h4 = of5Var;
                        viewTreeObserver.addOnPreDrawListener(of5Var);
                        return;
                    }
                    qxVar.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = qxVar.getViewTreeObserver();
                    of5 of5Var2 = new of5(this, objArr == true ? 1 : 0);
                    this.h4 = of5Var2;
                    viewTreeObserver2.addOnPreDrawListener(of5Var2);
                    return;
                }
                ov ovVar = this.d4;
                if (ovVar.getVisibility() == 0) {
                    we5Var.h(oe2Var);
                    nm.a4(ovVar);
                    return;
                }
                ovVar.setVisibility(0);
                rg5 rg5Var = this.g4;
                rg5Var.G(ovVar, false);
                this.k2 = true;
                if (!we5Var.b) {
                    ArrayList arrayList = rg5Var.e;
                    tb6 tb6Var = (tb6) ovVar.getLayoutManager();
                    if (tb6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((oe2) arrayList.get(i)).equals(oe2Var)) {
                                tb6Var.g1(i, nm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = qxVar.getViewTreeObserver();
                y yVar = new y(this, oe2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            li5 li5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (oe2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    lh5 lh5Var = (lh5) arrayList4.get(i2);
                    sg5 sg5Var = lh5Var.c;
                    if (sg5Var != null) {
                        sg5Var.setRenderer(null);
                        qg5 qg5Var = lh5Var.d;
                        if (qg5Var != null) {
                            qg5Var.setRenderer(null);
                        }
                        sg5 sg5Var2 = lh5Var.e;
                        if (sg5Var2 != null) {
                            sg5Var2.setRenderer(null);
                        }
                        arrayList2.add(lh5Var.x);
                        lh5Var.b(false);
                        lh5Var.animate().alpha(0.0f).setListener(new kf5(this, lh5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                li5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    lh5 lh5Var2 = (lh5) arrayList4.get(i3);
                    if (lh5Var2.e != null && ((oe2Var2 = lh5Var2.x) == null || !oe2Var2.equals(oe2Var))) {
                        arrayList2.add(lh5Var2.x);
                        lh5Var2.b(false);
                        qg5 qg5Var2 = lh5Var2.d;
                        if (qg5Var2 != null) {
                            qg5Var2.setRenderer(null);
                        }
                        sg5 sg5Var3 = lh5Var2.c;
                        if (sg5Var3 != null) {
                            sg5Var3.setRenderer(null);
                        }
                        lh5Var2.animate().alpha(0.0f).setListener(new kf5(this, lh5Var2, b2));
                    }
                }
                this.E4 = true;
                li5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    nm.h3(new va5(this, arrayList2, b));
                }
            }
            boolean z2 = !we5Var.b;
            ViewTreeObserver viewTreeObserver4 = qxVar.getViewTreeObserver();
            tq1 tq1Var = new tq1(this, oe2Var, z2);
            this.h4 = tq1Var;
            viewTreeObserver4.addOnPreDrawListener(tq1Var);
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
        tub tubVar = this.R2;
        if (tubVar == null) {
            return 0L;
        }
        return tubVar.id;
    }

    public final void W0(boolean z) {
        xzb xzbVar;
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        tub O0 = gj7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !pe2.t0(O0)) {
            vub P0 = gj7.w1(i2).P0(V0());
            String K = pe2.K(this.R2, false);
            String q = !TextUtils.isEmpty(K) ? ss6.q(gj7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (xzbVar = P0.exported_invite) == null) ? null : xzbVar.link;
            if (!TextUtils.isEmpty(q)) {
                k1(null, q, true, z);
                return;
            }
            exd exdVar = new exd();
            exdVar.peer = gj7.o1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(exdVar, new lk1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                x7e x7eVar = new x7e();
                ne2 ne2Var = this.S2;
                x7eVar.call = ne2Var.h(ne2Var.a);
                x7eVar.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(x7eVar, new ge5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            we5 we5Var = this.S3;
            if (we5Var.b) {
                return we5Var.getUndoView();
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
        ne2 ne2Var = this.S2;
        if (ne2Var == null) {
            ne2 ne2Var2 = sharedInstance.groupCall;
            this.S2 = ne2Var2;
            this.g4.c = ne2Var2;
            this.S3.setGroupCall(ne2Var2);
            ne2Var = this.S2;
            this.f4.c = ne2Var;
        }
        fh5 fh5Var = this.U1;
        if (fh5Var != null) {
            fh5Var.J0(this.m1.a, ne2Var.h(false));
        }
        this.G1.setTitleRightMargin(nm.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d1c) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        wf5 wf5Var = this.N1;
        if (wf5Var == null || wf5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, aje.v0(null, aje.mh, false), 0.3f, false, ki6.M0(2131742809, null), false, true);
        G1(true);
        this.q3.setText(ki6.M0(pe2.W(this.R2) ? 2131742926 : 2131742825, null));
        qx qxVar = this.I1;
        qxVar.setVisibility(0);
        r7 r7Var = this.b3;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qxVar, (Property<qx, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qxVar, (Property<qx, Float>) View.TRANSLATION_Y, nm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wf5Var, (Property<wf5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(wf5Var, (Property<wf5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(wf5Var, (Property<wf5, Float>) property, 0.0f);
        hua huaVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, 0.0f);
        hua huaVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(huaVar2, (Property<hua, Float>) property2, 0.0f), ObjectAnimator.ofFloat(huaVar2, (Property<hua, Float>) property3, 0.0f), ObjectAnimator.ofFloat(huaVar2, (Property<hua, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(h63.g);
        animatorSet.addListener(new hf5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            j5 j5Var = this.m1;
            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                ze[] zeVarArr = {new ze(3, null, getContext())};
                g8e g8eVar = new g8e();
                g8eVar.users = new ArrayList<>();
                ne2 ne2Var = this.S2;
                g8eVar.call = ne2Var.h(ne2Var.a);
                c9c c9cVar = new c9c();
                c9cVar.user_id = b2.id;
                c9cVar.access_hash = b2.access_hash;
                g8eVar.users.add(c9cVar);
                int sendRequest = ConnectionsManager.getInstance(j5Var.a).sendRequest(g8eVar, new le5(this, j, zeVarArr, b2, z, g8eVar));
                if (sendRequest != 0) {
                    nm.i3(new lb5(this, zeVarArr, sendRequest, b), 500L);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        d1c d1cVar;
        d1c d1cVar2;
        oe2 oe2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = yv7.x2;
        qx qxVar = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            ne2 ne2Var = this.S2;
            if (ne2Var == null || ne2Var.b.id != l.longValue()) {
                return;
            }
            ne2 ne2Var2 = this.S2;
            if (ne2Var2.b instanceof k1c) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            j5 j5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !ne2Var2.k())) {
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
                    tg4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                nm.i3(new ae5(this, b4), 3000L);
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
                if (childAt instanceof si5) {
                    ((si5) childAt).a(true, false);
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
                        ArrayList arrayList = gj7.w1(j5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((yxb) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (fj3.D(longValue)) {
                        qzc b22 = gj7.w1(j5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || n6f.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !pe2.r0(O0) || O0.verified || i4 != 0) {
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
        if (i == yv7.z2) {
            we5 we5Var = this.S3;
            if (we5Var.b && this.S2 != null) {
                boolean c = we5Var.c();
                ne2 ne2Var3 = this.S2;
                if (ne2Var3 != null && we5Var.b && (oe2Var = we5Var.e) != null && ne2Var3.d.f(xa7.G1(oe2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    oe2 oe2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        oe2 oe2Var3 = (oe2) arrayList2.get(i4);
                        if (this.S2.P.g(xa7.G1(oe2Var3.a.peer), null) != null) {
                            d1c d1cVar3 = oe2Var3.a;
                            if (!d1cVar3.muted_by_you && we5Var.d != xa7.G1(d1cVar3.peer)) {
                                oe2Var2 = oe2Var3;
                            }
                        }
                        i4++;
                    }
                    if (oe2Var2 != null) {
                        R0(oe2Var2);
                    }
                }
            }
            we5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == yv7.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == yv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = qk.K(getContext(), ki6.M0(2131742751, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? pe2.W(this.R2) ? ki6.M0(2131742897, null) : ki6.M0(2131742764, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? pe2.W(this.R2) ? ki6.M0(2131742923, null) : ki6.M0(2131742815, null) : h50.k(new StringBuilder(ki6.M0(2131751028, null)), "\n", str));
                K.i(new fe5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == yv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = xa7.G1(this.t2);
            ne2 ne2Var4 = this.S2;
            if (ne2Var4 == null || vubVar.id != (-G1) || (d1cVar2 = (d1c) ne2Var4.d.f(G1)) == null) {
                return;
            }
            d1cVar2.about = vubVar.about;
            z0(true);
            nm.a4(qxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).k(ki6.M0(TextUtils.isEmpty(d1cVar2.about) ? 2131742951 : 2131742861, null), TextUtils.isEmpty(d1cVar2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == yv7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == yv7.C2) {
            int childCount2 = qxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                kg9 J = qxVar.J(qxVar.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof si5) {
                        si5 si5Var = (si5) view;
                        if (si5Var.getParticipant() != null) {
                            si5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == yv7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = xa7.G1(this.t2);
            if (this.S2 == null || G12 != l3.longValue() || (d1cVar = (d1c) this.S2.d.f(G12)) == null) {
                return;
            }
            d1cVar.about = ((rzc) objArr[1]).about;
            z0(true);
            nm.a4(qxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).k(ki6.M0(TextUtils.isEmpty(d1cVar.about) ? 2131742952 : 2131742862, null), TextUtils.isEmpty(d1cVar.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == yv7.l0) {
            z0(true);
            nm.a4(qxVar);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = gj7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            nm.a4(qxVar);
            return;
        }
        if (i == yv7.A2) {
            jf5 jf5Var = this.s2;
            if (jf5Var != null) {
                jf5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == yv7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ag5 ag5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ag5Var.b(strArr);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        gk5 gk5Var = this.x3;
        if (gk5Var != null) {
            gk5Var.dismiss();
        }
        this.k2 = true;
        yv7.e().k(yv7.G2, new Object[0]);
        j5 j5Var = this.m1;
        int i = j5Var.a;
        int i2 = j5Var.a;
        yv7.f(i).n(this, yv7.O0);
        yv7.f(i2).n(this, yv7.x2);
        yv7.f(i2).n(this, yv7.V);
        yv7.f(i2).n(this, yv7.w1);
        yv7.f(i2).n(this, yv7.C2);
        yv7.f(i2).n(this, yv7.G0);
        yv7.f(i2).n(this, yv7.l0);
        yv7.f(i2).n(this, 2);
        yv7.f(i2).n(this, yv7.A2);
        yv7.f(i2).n(this, yv7.z2);
        yv7.f(i2).n(this, yv7.Y3);
        yv7.e().n(this, yv7.W4);
        yv7.e().n(this, yv7.E2);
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
        ne2 ne2Var = this.S2;
        return ne2Var != null && ne2Var.b.rtmp_stream;
    }

    public final void f1(LaunchActivity launchActivity, ne2 ne2Var, View view, int i) {
        tub tubVar;
        final Long l;
        boolean z;
        final me2 me2Var;
        if (view instanceof sg5) {
            R0(((sg5) view).getParticipant());
            return;
        }
        if (view instanceof si5) {
            w1((si5) view);
            return;
        }
        boolean z2 = view instanceof tg5;
        final byte b = 0;
        final byte b2 = 1;
        hg5 hg5Var = this.H1;
        if (!z2) {
            if (i != hg5Var.x) {
                if (i != hg5Var.y) {
                    if (i == hg5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                ne2 ne2Var2 = this.S2;
                if (ne2Var2 == null || ne2Var2.b == null) {
                    return;
                }
                u6f u6fVar = new u6f(launchActivity, this.a, new w73());
                ne2 ne2Var3 = this.S2;
                u6fVar.r2.addAll(ne2Var3 != null ? (Collection) Collection.-EL.stream(ne2Var3.e).map(new v10((byte) 8)).collect(Collectors.toSet()) : null);
                u6fVar.b1(false, true);
                u6fVar.q2 = new ae5(this, (byte) 9);
                u6fVar.b1(false, true);
                u6fVar.s2 = new jg2((Object) this, (Object) ne2Var, (byte) 26);
                u6fVar.show();
                return;
            }
            if (pe2.T(this.R2) && (tubVar = this.R2) != null && !tubVar.megagroup && pe2.t0(tubVar)) {
                W0(false);
                return;
            }
            j5 j5Var = this.m1;
            vub P0 = gj7.w1(j5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = j5Var.a;
                tub tubVar2 = this.R2;
                ne2 ne2Var4 = this.S2;
                gk5 gk5Var = new gk5(context, i2, tubVar2, P0, ne2Var4.d, ne2Var4.n);
                this.x3 = gk5Var;
                gk5Var.setOnDismissListener(new fe5(this, (byte) 3));
                gk5 gk5Var2 = this.x3;
                gk5Var2.Z1 = new oe5(this);
                gk5Var2.show();
                return;
            }
            return;
        }
        tg5 tg5Var = (tg5) view;
        if (tg5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tg5Var.getUser().id);
                if (tg5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - hg5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - hg5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - hg5Var.f;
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
                    if (!z || (me2Var = (me2) this.S2.k.get(l)) == null) {
                    }
                    g16 I = g16.I(this.c, this.K0, tg5Var);
                    I.l(R.drawable.msg_endcall, ki6.M0(2131749102, null), new Runnable(this) { // from class: ie5
                        public final /* synthetic */ mg5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            me2 me2Var2 = me2Var;
                            final mg5 mg5Var = this.b;
                            final byte b5 = 1;
                            mg5Var.getClass();
                            switch (b3) {
                                case 0:
                                    p7e p7eVar = new p7e();
                                    p7eVar.msg_id = me2Var2.a;
                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(p7eVar, new RequestDelegate() { // from class: je5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            mg5 mg5Var2 = mg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ne2 ne2Var5 = mg5Var.S2;
                                    if (ne2Var5 != null) {
                                        me2Var2.b = false;
                                        ne2Var5.k.put(l2, me2Var2);
                                        mg5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    p7e p7eVar2 = new p7e();
                                    p7eVar2.msg_id = me2Var2.a;
                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(p7eVar2, new RequestDelegate() { // from class: je5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            mg5 mg5Var2 = mg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(me2Var2.a));
                                    gj7.w1(mg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ne2 ne2Var6 = mg5Var.S2;
                                    if (ne2Var6 != null) {
                                        ne2Var6.j.remove(l2);
                                        mg5Var.S2.n.remove(l2);
                                        mg5Var.S2.k.remove(l2);
                                        mg5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, me2Var.a());
                    I.b(R.drawable.msg_remove, ki6.M0(2131749113, null), new Runnable(this) { // from class: ie5
                        public final /* synthetic */ mg5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            me2 me2Var2 = me2Var;
                            final mg5 mg5Var = this.b;
                            final byte b5 = 1;
                            mg5Var.getClass();
                            switch (b3) {
                                case 0:
                                    p7e p7eVar = new p7e();
                                    p7eVar.msg_id = me2Var2.a;
                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(p7eVar, new RequestDelegate() { // from class: je5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            mg5 mg5Var2 = mg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ne2 ne2Var5 = mg5Var.S2;
                                    if (ne2Var5 != null) {
                                        me2Var2.b = false;
                                        ne2Var5.k.put(l2, me2Var2);
                                        mg5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    p7e p7eVar2 = new p7e();
                                    p7eVar2.msg_id = me2Var2.a;
                                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(p7eVar2, new RequestDelegate() { // from class: je5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            mg5 mg5Var2 = mg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof ezc)) {
                                                        mg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gj7.w1(mg5Var2.a).f4((ezc) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(me2Var2.a));
                                    gj7.w1(mg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ne2 ne2Var6 = mg5Var.S2;
                                    if (ne2Var6 != null) {
                                        ne2Var6.j.remove(l2);
                                        mg5Var.S2.n.remove(l2);
                                        mg5Var.S2.k.remove(l2);
                                        mg5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(aje.a0(nm.M(8.0f), nm.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - hg5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - hg5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // dz0
    public final boolean g0() {
        s5 = true;
        yv7.e().k(yv7.G2, new Object[0]);
        rh5.k(getContext());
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
            ((lh5) arrayList.get(i)).j(false);
        }
        vf5 vf5Var = this.D1;
        itf itfVar = vf5Var.w;
        if (itfVar != null) {
            itfVar.b(false);
        }
        vf5Var.J = true;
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
            ((lh5) arrayList.get(i)).j(true);
        }
        vf5 vf5Var = this.D1;
        itf itfVar = vf5Var.w;
        if (itfVar != null) {
            itfVar.b(true);
        }
        vf5Var.J = false;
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
                    str5 = pe2.W(this.R2) ? ki6.a0("VoipChannelInviteText", null, 2131742925, str4) : ki6.a0("VoipGroupInviteText", null, 2131742817, str4);
                }
                qf5 qf5Var = new qf5(this, getContext(), str5, str3, str4, str3);
                this.j2 = qf5Var;
                qf5Var.m2 = new bf5(this);
                qf5Var.setOnDismissListener(new fe5(this, (byte) 2));
                nm.i3(new ae5(this, (byte) 6), !z3 ? 200L : 0L);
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
        qf5 qf5Var2 = new qf5(this, getContext(), str5, str3, str4, str3);
        this.j2 = qf5Var2;
        qf5Var2.m2 = new bf5(this);
        qf5Var2.setOnDismissListener(new fe5(this, (byte) 2));
        nm.i3(new ae5(this, (byte) 6), !z3 ? 200L : 0L);
    }

    public final void l1() {
        ne2 ne2Var = this.S2;
        if (ne2Var == null || ne2Var.b == null) {
            return;
        }
        ze zeVar = new ze(3, null, getContext());
        zeVar.r(300L);
        x7e x7eVar = new x7e();
        i4c i4cVar = new i4c();
        x7eVar.call = i4cVar;
        a1c a1cVar = this.S2.b;
        i4cVar.id = a1cVar.id;
        i4cVar.access_hash = a1cVar.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(x7eVar, new dp0((Object) this, (Object) zeVar, (Object) x7eVar, (byte) 29));
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(aje.v0(null, aje.xh, false));
            }
            r7 r7Var = this.a3;
            if (r7Var != null) {
                int i = aje.Qg;
                r7Var.O(aje.v0(null, i, false), false);
                r7Var.O(aje.v0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(aje.v0(null, aje.Ng, false));
            }
            int v0 = aje.v0(null, aje.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, aje.v0(null, aje.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], java.lang.String, re, wie] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, wie] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void n1(d1c d1cVar, final long j, int i) {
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
            TLObject b2 = j > 0 ? gj7.w1(j5Var.a).b2(Long.valueOf(j)) : gj7.w1(j5Var.a).O0(Long.valueOf(-j));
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
                int i5 = aje.Yg;
                ze zeVar = alertDialog$Builder.a;
                zeVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = aje.Qg;
                cke.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.s(nm.M(12.0f));
                cg0 cg0Var = new cg0(getContext());
                cg0Var.setRoundRadius(nm.M(20.0f));
                frameLayout2.addView(cg0Var, nqh.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                sd0Var.q(b2);
                boolean z2 = b2 instanceof qzc;
                if (z2) {
                    qzc qzcVar = (qzc) b2;
                    cg0Var.g(qzcVar, sd0Var);
                    str = n6f.k(qzcVar, true);
                } else {
                    tub tubVar = (tub) b2;
                    cg0Var.g(tubVar, sd0Var);
                    str = tubVar.title;
                }
                TextView textView3 = new TextView(getContext());
                rh4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((ki6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                tub tubVar2 = this.R2;
                String str5 = tubVar2 != null ? tubVar2.title : "";
                if (i != 2) {
                    textView3.setText(ki6.M0(2131742847, null));
                    g59.q(null, null, 2131742848, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(ki6.M0(2131742866, null));
                    g59.q(null, null, 2131742867, new Object[]{str}, textView2);
                } else {
                    textView3.setText(ki6.M0(2131742790, null));
                    if (pe2.W(this.R2)) {
                        g59.q(null, null, 2131742909, new Object[]{str, str5}, textView2);
                    } else {
                        g59.q(null, null, 2131742791, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = ki6.a0;
                frameLayout2.addView(textView3, nqh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(ki6.M0(2131742756, null), new ix3(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder.j(ki6.M0(2131742849, null), new hu0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(ki6.M0(2131752532, r14), r14);
                zeVar.k(aje.v0(r14, aje.dh, false));
                zeVar.show();
                if (i != 2 || (textView = (TextView) zeVar.d(-1)) == null) {
                    return;
                }
                cke.X(textView, aje.eh, r14);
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
                ou5 ou5Var = this.Z3;
                if (ou5Var == null || !ou5Var.g()) {
                    qzc f = b6f.h(j5Var.a).f();
                    ou5 ou5Var2 = new ou5(0, true, true);
                    this.Z3 = ou5Var2;
                    ou5Var2.L = true;
                    ou5Var2.V = true;
                    ou5Var2.K = true;
                    ou5Var2.N = true;
                    ou5Var2.W = true;
                    ou5Var2.a = this.a2.O().getLastFragment();
                    ou5 ou5Var3 = this.Z3;
                    xf5 xf5Var = new xf5(this, j);
                    this.a4 = xf5Var;
                    ou5Var3.b = xf5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    ou5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ae5(this, b), new h5(b3), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = d1cVar.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = qk.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? ki6.M0(2131743214, null) : ki6.M0(2131751382, null);
                final ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M0;
                zeVar2.X = ki6.M0(j > 0 ? 2131742841 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (gj7.w1(i7).P0(j2) == null) {
                        gj7.w1(i7).j3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = aje.Qg;
                cke.X(editText2, i8, null);
                editText2.setHint(j > 0 ? ki6.M0(2131743214, null) : ki6.M0(2131751382, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(aje.R(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : yv7.d4;
                hj hjVar = new hj(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = hjVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(aje.v0(null, aje.v6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, nqh.d(20, 20.0f, ki6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(ki6.a0 ? nm.M(24.0f) : 0, nm.M(8.0f), ki6.a0 ? 0 : nm.M(24.0f), nm.M(8.0f));
                editText2.addTextChangedListener(new ij(i9, numberTextView));
                nm.Y3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final ch chVar = new ch(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(ki6.M0(2131745508, null), chVar);
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                zeVar2.R = new mg(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, nqh.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                zeVar2.k(aje.v0(null, aje.dh, false));
                zeVar2.show();
                zeVar2.p(aje.v0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, b2, 35);
                    sharedInstance.setParticipantVolume(d1cVar, 0);
                    return;
                }
                if ((d1cVar.flags & 128) == 0 || d1cVar.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, null, null, null);
                } else {
                    d1cVar.volume = 10000;
                    d1cVar.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(d1cVar, pe2.H(d1cVar));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = qk.a;
            if (fj3.D(j)) {
                qzc b22 = gj7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = gj7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742860;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742859;
            }
            String M02 = ki6.M0(i3, r15);
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.V = M02;
            LinearLayout j3 = g59.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = aje.Qg;
            cke.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(ki6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742858;
            }
            editText3.setHint(ki6.M0(i4, str4));
            editText3.setBackground(aje.R(context2));
            editText3.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                cke.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(ki6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(ki6.M0(2131748671, null));
                editText.setBackground(aje.R(context2));
                editText.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            } else {
                editText = null;
            }
            nm.J3(editText3);
            j3.addView(editText3, nqh.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, nqh.t(-1, -2, 0, 23, 12, 23, 21));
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
            alertDialog$Builder3.j(ki6.M0(2131745508, null), xgVar);
            alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
            byte b4 = 0;
            zeVar3.R = new yg(editText3, editText4, b4);
            zeVar3.k(aje.v0(null, aje.dh, false));
            zeVar3.show();
            zeVar3.p(aje.v0(null, i11, false));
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
    public final void o1(boolean z, si5 si5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        lh5 lh5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        lh5 lh5Var2;
        lh5 lh5Var3;
        float paddingLeft = this.b.getPaddingLeft() + nm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + nm.M(14.0f);
        boolean z3 = this.P4;
        ye5 ye5Var = this.k1;
        qx qxVar = this.I1;
        if (z3) {
            f2 = (qxVar.getX() + (si5Var.getX() + si5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (qxVar.getY() + (si5Var.getY() + si5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = si5Var.getAvatarImageView().getMeasuredHeight() / qxVar.getMeasuredWidth();
            i = (int) ((si5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (ye5Var.H0.k(ye5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            sg5 sg5Var = this.M4;
            we5 we5Var = this.S3;
            if (sg5Var == null || !z2) {
                qg5 qg5Var = this.O4;
                if (qg5Var != null) {
                    lh5 lh5Var4 = this.N4;
                    ov ovVar = this.d4;
                    if (lh5Var4 == null) {
                        float x = (we5Var.getX() + (ovVar.getX() + (this.O4.getX() + qg5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (we5Var.getY() + (ovVar.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / qxVar.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (lh5Var = this.N4) != null) {
                            lh5Var.invalidate();
                            we5Var.invalidate();
                            lh5 lh5Var5 = this.N4;
                            lh5Var5.h = false;
                            lh5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (we5Var.getX() + (ovVar.getX() + qg5Var.getX())) - paddingLeft;
                        f = (we5Var.getY() + (ovVar.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    lh5Var.invalidate();
                    we5Var.invalidate();
                    lh5 lh5Var52 = this.N4;
                    lh5Var52.h = false;
                    lh5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (qxVar.getX() + sg5Var.getX()) - paddingLeft;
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
        xe5 xe5Var = this.s4;
        if (z) {
            af5 af5Var = this.r4;
            af5Var.setScaleX(f7);
            af5Var.setScaleY(f7);
            af5Var.setTranslationX(f2);
            af5Var.setTranslationY(f6);
            xe5Var.setAlpha(0.0f);
        }
        ye5Var.N(i2, i2);
        if (this.Y3) {
            ub ubVar = this.T3;
            if (z) {
                ubVar.setAlpha(0.0f);
            }
            vs8.t(ubVar.animate(), z ? 1.0f : 0.0f, 220L);
        }
        vs8.t(xe5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (lh5Var3 = this.N4) != null) {
            lh5Var3.h = false;
            lh5Var3.j(true);
            if (ye5Var.H0.k(ye5Var.getCurrentItem()) != 0) {
                hh5 hh5Var = this.N4.a;
                hh5Var.I = false;
                c = 0;
                hh5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ce5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        mg5 mg5Var = mg5.this;
                        mg5Var.V3 = floatValue;
                        mg5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        af5 af5Var2 = mg5Var.r4;
                        af5Var2.setScaleX(f8);
                        af5Var2.setScaleY(f8);
                        af5Var2.setTranslationX((1.0f - mg5Var.V3) * f2);
                        af5Var2.setTranslationY((1.0f - mg5Var.V3) * f6);
                        if (!mg5Var.Y3) {
                            mg5Var.K4.setAlpha((int) (mg5Var.V3 * 100.0f));
                        }
                        lh5 lh5Var6 = mg5Var.N4;
                        if (lh5Var6 != null) {
                            lh5Var6.a.setRoundCorners((1.0f - mg5Var.V3) * nm.M(8.0f));
                        }
                        af5Var2.invalidate();
                        mg5Var.b.invalidate();
                        ye5 ye5Var2 = mg5Var.k1;
                        int i3 = (int) ((1.0f - mg5Var.V3) * i2);
                        ye5Var2.N(i3, i3);
                    }
                });
                this.R4 = yv7.f(this.m1.a).p(new int[]{yv7.d0, yv7.a2, yv7.C}, this.R4, true);
                lh5Var2 = this.M4 != null ? this.N4 : null;
                if (lh5Var2 != null) {
                    lh5Var2.f = true;
                }
                ofFloat.addListener(new yx((Object) this, (Object) lh5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(h63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(h63.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    hh5 hh5Var2 = this.N4.a;
                    if (hh5Var2.I) {
                        hh5Var2.K.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ce5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5 mg5Var = mg5.this;
                mg5Var.V3 = floatValue;
                mg5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                af5 af5Var2 = mg5Var.r4;
                af5Var2.setScaleX(f8);
                af5Var2.setScaleY(f8);
                af5Var2.setTranslationX((1.0f - mg5Var.V3) * f2);
                af5Var2.setTranslationY((1.0f - mg5Var.V3) * f6);
                if (!mg5Var.Y3) {
                    mg5Var.K4.setAlpha((int) (mg5Var.V3 * 100.0f));
                }
                lh5 lh5Var6 = mg5Var.N4;
                if (lh5Var6 != null) {
                    lh5Var6.a.setRoundCorners((1.0f - mg5Var.V3) * nm.M(8.0f));
                }
                af5Var2.invalidate();
                mg5Var.b.invalidate();
                ye5 ye5Var2 = mg5Var.k1;
                int i3 = (int) ((1.0f - mg5Var.V3) * i2);
                ye5Var2.N(i3, i3);
            }
        });
        this.R4 = yv7.f(this.m1.a).p(new int[]{yv7.d0, yv7.a2, yv7.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (lh5Var2 != null) {
        }
        ofFloat.addListener(new yx((Object) this, (Object) lh5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(h63.f);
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
            ((lh5) arrayList.get(i)).j(true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        jf5 jf5Var = this.s2;
        if (jf5Var != null) {
            jf5Var.a(false, false);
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
            ((lh5) arrayList.get(i)).j(true);
        }
        jf5 jf5Var = this.s2;
        if (jf5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        jf5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        h4c h;
        this.z1.setText("");
        ne2 ne2Var = this.S2;
        if (ne2Var == null || ne2Var.b == null || (h = ne2Var.h(ne2Var.a)) == null) {
            return;
        }
        ne2 ne2Var2 = this.S2;
        long j = ne2Var2.b.id;
        cic cicVar = ne2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(cicVar != null ? fj3.n(cicVar) : b6f.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        we5 we5Var = this.S3;
        float max = Math.max(f, we5Var == null ? 0.0f : we5Var.c);
        int i = aje.Sg;
        int v0 = aje.v0(null, i, false);
        int i2 = aje.Pg;
        int U0 = nm.U0(f, 1.0f, v0, aje.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = nm.U0(max, 1.0f, aje.v0(null, i, false), aje.v0(null, i2, false));
        int U02 = nm.U0(f, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, aje.ch, false));
        ag5 ag5Var = this.h2;
        if (ag5Var != null) {
            ag5Var.j = U02;
            ub ubVar = ag5Var.g;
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
        int U03 = nm.U0(f, 1.0f, aje.v0(null, aje.mh, false), aje.v0(null, aje.nh, false));
        this.s1.a(U03, U03);
        int U04 = nm.U0(f, 1.0f, aje.v0(null, aje.Ug, false), aje.v0(null, aje.Xg, false));
        int U05 = nm.U0(f, 1.0f, aje.v0(null, aje.Vg, false), aje.v0(null, aje.ah, false));
        int u0 = aje.u0(aje.xi, this.K0);
        int childCount = qxVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = qxVar.getChildAt(i4);
            if (childAt instanceof mi5) {
                mi5 mi5Var = (mi5) childAt;
                if (c1()) {
                    mi5Var.a(u0, u0);
                } else {
                    mi5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof si5;
                a01 a01Var = this.G1;
                if (z) {
                    ((si5) childAt).f(a01Var.getTag() != null ? aje.ah : aje.Vg, U05);
                } else if (childAt instanceof tg5) {
                    ((tg5) childAt).a(a01Var.getTag() != null ? aje.ah : aje.Vg, U05);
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
        y8e y8eVar = new y8e();
        ne2 ne2Var = this.S2;
        y8eVar.call = ne2Var.h(ne2Var.a);
        y8eVar.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        is3 is3Var = Utilities.d;
        Objects.requireNonNull(is3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(y8eVar, new ig2(is3Var, b), new he5(this, b));
    }

    public final void s1(float f) {
        qx qxVar;
        d1c d1cVar;
        kg9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        ne2 ne2Var = this.S2;
        if (ne2Var == null || (qxVar = this.I1) == null || (d1cVar = (d1c) ne2Var.d.f(xa7.G1(this.t2))) == null) {
            return;
        }
        we5 we5Var = this.S3;
        if (we5Var.b) {
            int i = 0;
            while (true) {
                ov ovVar = this.d4;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                qg5 qg5Var = (qg5) ovVar.getChildAt(i);
                if (xa7.G1(qg5Var.getParticipant().peer) == xa7.G1(d1cVar.peer)) {
                    qg5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(d1cVar);
            if (indexOf >= 0 && (N = qxVar.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof si5) {
                    ((si5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        we5Var.i(d1cVar, f * 15.0f);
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
        we5 we5Var = this.S3;
        u8 u8Var = this.X2;
        ue5 ue5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - nm.M(14.0f))));
            i = (int) (nm.M(nm.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = mq1.f(min, 0.1f, 1.2f, 1.0f);
            ue5Var.setScaleX(Math.max(0.9f, f3));
            ue5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            ue5Var.setAlpha((1.0f - we5Var.c) * Math.max(0.0f, f4));
            u8Var.setScaleX(Math.max(0.9f, f3));
            u8Var.setScaleY(Math.max(0.9f, f3));
            u8Var.setAlpha((1.0f - we5Var.c) * Math.max(0.0f, f4));
        } else {
            ue5Var.setScaleX(1.0f);
            ue5Var.setScaleY(1.0f);
            ue5Var.setAlpha(1.0f - we5Var.c);
            u8Var.setScaleX(1.0f);
            u8Var.setScaleY(1.0f);
            u8Var.setAlpha(1.0f - we5Var.c);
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
    
        if (pe2.w(2, r35.R2) != false) goto L183;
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
        si5 si5Var;
        kg5 kg5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        a1c a1cVar;
        long j;
        yt5 m;
        yt5 m2;
        boolean z2;
        xf5 xf5Var;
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
        lwb lwbVar;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                P0(true);
                return false;
            }
            tf5 tf5Var = this.T4;
            if (tf5Var != null) {
                tf5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof sg5) {
                sg5 sg5Var = (sg5) view;
                if (sg5Var.getParticipant() != this.S2.z) {
                    si5Var = new si5(sg5Var.getContext());
                    si5Var.e(this.m1, sg5Var.getParticipant().a, this.S2, xa7.G1(this.t2), null, false);
                    an anVar = si5Var.s;
                    if (anVar != null) {
                        anVar.f();
                    }
                    this.P4 = false;
                    this.M4 = sg5Var;
                    this.N4 = sg5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(si5Var, nqh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (si5Var != null) {
                        boolean z4 = (t5 || u5 || nm.E) ? false : true;
                        d1c participant = si5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new dr1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new be5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            sf5 sf5Var = new sf5(getContext(), linearLayout, linearLayout2);
                            sf5Var.setMinimumWidth(nm.M(240.0f));
                            sf5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = nm.U0(this.M3, 1.0f, aje.v0(null, aje.Tg, false), aje.v0(null, aje.ch, false));
                            if (linearLayout2 == null || si5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                kg5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                sf5Var.addView(linearLayout2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                kg5Var = new kg5(this, getContext(), participant);
                                linearLayout2.addView(kg5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(nm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            sf5Var.addView(linearLayout, nqh.k(0.0f, kg5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            he heVar = new he(getContext(), sf5Var);
                            heVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(heVar, nqh.c(-2.0f, -2));
                            long G1 = xa7.G1(participant.peer);
                            kg5 kg5Var2 = kg5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof tic;
                            j5 j5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (pe2.T(this.R2)) {
                                gj7 w1 = gj7.w1(j5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                xo6 xo6Var = (xo6) w1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = xo6Var == null ? null : (TLRPC.ChannelParticipant) xo6Var.f(j2);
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
                                vub P0 = gj7.w1(j5Var.a).P0(V0());
                                if (P0 != null && (lwbVar = P0.participants) != null) {
                                    int size = lwbVar.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i5);
                                        vub vubVar = P0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            P0 = vubVar;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (si5Var.c()) {
                                if (c1() && si5Var.O) {
                                    str = null;
                                    h50.t(null, 2131742839, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(ki6.M0(si5Var.b.getImageReceiver().D() ? 2131742950 : 2131742687, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (G1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742952;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742862;
                                    }
                                    arrayList.add(ki6.M0(i4, str3));
                                } else {
                                    arrayList.add(ki6.M0(TextUtils.isEmpty(str4) ? 2131742951 : 2131742861, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (G1 > 0) {
                                    i3 = 2131742860;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742859;
                                }
                                arrayList.add(ki6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        h50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    h50.u(null, 2131742804, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(ki6.M0(2131742845, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                cic cicVar = participant.peer;
                                if (cicVar != null) {
                                    long j3 = cicVar.channel_id;
                                    if (j3 != 0 && !pe2.m0(this.a, j3)) {
                                        h50.t(null, 2131742798, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            ne2 ne2Var = this.S2;
                                            if (ne2Var != null && (a1cVar = ne2Var.b) != null && a1cVar.creator) {
                                                h50.t(null, 2131742756, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                h50.t(null, 2131742796, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    h50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    h50.u(null, 2131742803, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                cic cicVar2 = participant.peer;
                                if (cicVar2 != null) {
                                    long j4 = cicVar2.channel_id;
                                    if (j4 != 0 && !pe2.m0(this.a, j4)) {
                                        h50.u(null, 2131742798, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                h50.u(null, 2131742797, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = aje.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(aje.v0(null, i8, false), aje.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = aje.eh;
                                    a8Var.d(aje.v0(null, i9, false), aje.v0(null, i9, false));
                                }
                                a8Var.setSelectorColor(aje.v0(r52, aje.Ng, z3));
                                a8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                d1c d1cVar = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new ah((Object) this, i7, (Object) arrayList4, (Object) d1cVar, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = d1cVar;
                            }
                            heVar.addView(sf5Var, nqh.x(-2, -2, 51));
                            qx qxVar = this.I1;
                            qxVar.I0();
                            this.Q1.X = false;
                            this.L4 = si5Var;
                            si5Var.setAboutVisible(true);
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
                                qzc b2 = gj7.w1(i10).b2(Long.valueOf(G1));
                                m = yt5.m(i11, 0, b2);
                                m2 = yt5.m(i11, 1, b2);
                                j = G1;
                                if (gj7.w1(this.a).c2(j) == null) {
                                    gj7.w1(this.a).t3(0, b2, false);
                                }
                            } else {
                                j = G1;
                                int i12 = j5Var.a;
                                int i13 = j5Var.a;
                                tub O0 = gj7.w1(i12).O0(Long.valueOf(-j));
                                m = yt5.m(i13, 0, O0);
                                m2 = yt5.m(i13, 1, O0);
                            }
                            lh5 lh5Var = this.N4;
                            boolean z7 = lh5Var != null && lh5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    cg0 avatarImageView = this.L4.getAvatarImageView();
                                    ye5 ye5Var = this.k1;
                                    ye5Var.setParentAvatarImage(avatarImageView);
                                    ye5Var.setHasActiveVideo(z7);
                                    ye5Var.M(j, true);
                                    ye5Var.setCreateThumbFromParent(true);
                                    ye5Var.H(null, m, m2, true);
                                    lh5 lh5Var2 = this.N4;
                                    if (lh5Var2 != null) {
                                        lh5Var2.h = true;
                                        lh5Var2.j(true);
                                    }
                                    if (xa7.G1(this.t2) == j && this.Z3 != null && (xf5Var = this.a4) != null && (fileLocation = xf5Var.c) != null) {
                                        ye5Var.A(xf5Var.d, yt5.e(fileLocation));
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
                                this.b.addView(this.W3, nqh.c(-2.0f, -2));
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
                                    canvas.drawColor(ro2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -nm.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / yv7.J2));
                                    ubVar.setBackground(new BitmapDrawable(createBitmap));
                                    ubVar.setAlpha(0.0f);
                                    ubVar.setVisibility(0);
                                    ubVar.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (kg5Var2 != null) {
                                    kg5Var2.invalidate();
                                }
                                o1(z8, si5Var);
                                qg5 qg5Var = this.O4;
                                if (qg5Var != null) {
                                    qg5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            tf5 tf5Var2 = new tf5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = tf5Var2;
                            tf5Var2.e = true;
                            tf5Var2.c = (short) 220;
                            tf5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            qg5 qg5Var2 = this.O4;
                            if (qg5Var2 != null) {
                                boolean z9 = t5;
                                we5 we5Var = this.S3;
                                ov ovVar = this.d4;
                                if (z9) {
                                    x = nm.M(32.0f) + (((int) (we5Var.getX() + (ovVar.getX() + qg5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (we5Var.getY() + (ovVar.getY() + this.O4.getY()))) - nm.M(6.0f);
                                } else {
                                    int x2 = ((int) (we5Var.getX() + (ovVar.getX() + qg5Var2.getX()))) - nm.M(14.0f);
                                    y = (int) ((we5Var.getY() + (ovVar.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((qxVar.getX() + qxVar.getMeasuredWidth()) + nm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = si5Var.getY() + qxVar.getY();
                                    measuredHeight = si5Var.getClipHeight();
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
                if (view instanceof qg5) {
                    qg5 qg5Var3 = (qg5) view;
                    if (qg5Var3.getParticipant() != this.S2.z.a) {
                        si5Var = new si5(qg5Var3.getContext());
                        si5Var.e(this.m1, qg5Var3.getParticipant(), this.S2, xa7.G1(this.t2), null, false);
                        an anVar2 = si5Var.s;
                        if (anVar2 != null) {
                            anVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = qg5Var3;
                        lh5 renderer = qg5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(si5Var, nqh.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    si5Var = (si5) view;
                    this.P4 = true;
                }
                if (si5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            zm5 zm5Var = new zm5(8, null, getContext(), true);
            this.e2 = zm5Var;
            zm5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, nqh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = pe2.W(this.R2);
            zm5 zm5Var2 = this.e2;
            if (W) {
                zm5Var2.setText(ki6.M0(2131742910, null));
            } else {
                zm5Var2.setText(ki6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-nm.m);
        this.e2.c(view);
    }

    public final void y1() {
        ne2 ne2Var = this.S2;
        if (ne2Var == null || ne2Var.b == null) {
            return;
        }
        y8e y8eVar = new y8e();
        ne2 ne2Var2 = this.S2;
        y8eVar.call = ne2Var2.h(ne2Var2.a);
        y8eVar.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        is3 is3Var = Utilities.d;
        Objects.requireNonNull(is3Var);
        connectionsManager.sendRequestTyped(y8eVar, new ig2(is3Var, (byte) 0), new he5(this, (byte) 1));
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
        hg5 hg5Var;
        we5 we5Var;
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
        we5 we5Var2;
        boolean z3;
        ov ovVar;
        ?? r0;
        ?? r8;
        ne2 ne2Var;
        boolean z4;
        oe2 oe2Var;
        oe2 oe2Var2;
        kg9 J;
        yd3 yd3Var;
        mg5 mg5Var = this;
        hg5 hg5Var2 = mg5Var.H1;
        we5 we5Var3 = mg5Var.S3;
        if (we5Var3 == null || (qxVar = mg5Var.I1) == null || mg5Var.S2 == null || mg5Var.k2) {
            return;
        }
        if (we5Var3.b) {
            we5Var3.setVisibleParticipant(true);
        }
        long G1 = xa7.G1(mg5Var.S2.J);
        if (G1 != xa7.G1(mg5Var.t2) && mg5Var.S2.d.f(G1) != null) {
            mg5Var.t2 = mg5Var.S2.J;
        }
        int childCount = qxVar.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = qxVar.getChildAt(i8);
            kg9 J2 = qxVar.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = mg5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(mg5Var.S2.f);
        } else if (we5Var3.b) {
            arrayList3.addAll(mg5Var.S2.f);
            oe2 oe2Var3 = we5Var3.e;
            if (oe2Var3 != null) {
                arrayList3.remove(oe2Var3);
            }
        }
        if (qxVar.getItemAnimator() != null && !z) {
            qxVar.setItemAnimator(null);
        } else if (qxVar.getItemAnimator() == null && z) {
            qxVar.setItemAnimator(mg5Var.P1);
        }
        try {
            yd3Var = new yd3((Object) hg5Var2, (byte) 16);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    hg5Var = hg5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                hg5Var = hg5Var2;
                qxVar2 = qxVar;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                we5Var = we5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            hg5Var = hg5Var2;
            we5Var = we5Var3;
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
                        we5Var = we5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        we5Var = we5Var3;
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
                                        mg5Var = this;
                                        hg5Var = hg5Var2;
                                        try {
                                            mg5Var.t1(hg5Var2.O, hg5Var2.x, hg5Var2.d, hg5Var2.e, hg5Var2.f, hg5Var2.h, hg5Var2.n, hg5Var2.r, hg5Var2.s, hg5Var2.w, hg5Var2.K, hg5Var2.L, hg5Var2.M, hg5Var2.N, hg5Var2.y, hg5Var2.H);
                                            hg5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            s2f.b(mg5Var.k5, true).b(yd3Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            tg4.g(e, z2);
                                            hg5Var.f();
                                            ArrayList arrayList4 = mg5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = mg5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(mg5Var.S2.g);
                                            ArrayList arrayList6 = mg5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = mg5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(mg5Var.S2.j);
                                            ArrayList arrayList8 = mg5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(mg5Var.S2.m);
                                            ArrayList arrayList9 = mg5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(mg5Var.S2.l);
                                            hg5 hg5Var3 = hg5Var;
                                            mg5Var.B2 = hg5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                qxVar3 = qxVar2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                qxVar2 = qxVar3;
                                            }
                                            boolean c = we5Var.c();
                                            we5Var2 = we5Var;
                                            if (we5Var2.b) {
                                            }
                                            z3 = false;
                                            rg5 rg5Var = mg5Var.g4;
                                            ovVar = mg5Var.d4;
                                            rg5Var.G(ovVar, z2);
                                            if (ovVar.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (qxVar3.getVisibility() == 0) {
                                            }
                                            r0 = mg5Var.R3;
                                            r0.clear();
                                            r0.addAll(mg5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            ne2Var = mg5Var.S2;
                                            if (ne2Var != null) {
                                            }
                                            ne2 ne2Var2 = mg5Var.S2;
                                            if (ne2Var2 != null) {
                                            }
                                            mg5Var.q5.a(z4, z);
                                            if (z4 == mg5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        mg5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        hg5Var = hg5Var2;
                                        tg4.g(e, z2);
                                        hg5Var.f();
                                        ArrayList arrayList42 = mg5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = mg5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(mg5Var.S2.g);
                                        ArrayList arrayList62 = mg5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = mg5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(mg5Var.S2.j);
                                        ArrayList arrayList82 = mg5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(mg5Var.S2.m);
                                        ArrayList arrayList92 = mg5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(mg5Var.S2.l);
                                        hg5 hg5Var32 = hg5Var;
                                        mg5Var.B2 = hg5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            qxVar3 = qxVar2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            qxVar2 = qxVar3;
                                        }
                                        boolean c2 = we5Var.c();
                                        we5Var2 = we5Var;
                                        if (we5Var2.b) {
                                        }
                                        z3 = false;
                                        rg5 rg5Var2 = mg5Var.g4;
                                        ovVar = mg5Var.d4;
                                        rg5Var2.G(ovVar, z2);
                                        if (ovVar.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (qxVar3.getVisibility() == 0) {
                                        }
                                        r0 = mg5Var.R3;
                                        r0.clear();
                                        r0.addAll(mg5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        ne2Var = mg5Var.S2;
                                        if (ne2Var != null) {
                                        }
                                        ne2 ne2Var22 = mg5Var.S2;
                                        if (ne2Var22 != null) {
                                        }
                                        mg5Var.q5.a(z4, z);
                                        if (z4 == mg5Var.x4) {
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
                            hg5Var = hg5Var2;
                            tg4.g(e, z2);
                            hg5Var.f();
                            ArrayList arrayList422 = mg5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = mg5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(mg5Var.S2.g);
                            ArrayList arrayList622 = mg5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = mg5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(mg5Var.S2.j);
                            ArrayList arrayList822 = mg5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(mg5Var.S2.m);
                            ArrayList arrayList922 = mg5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(mg5Var.S2.l);
                            hg5 hg5Var322 = hg5Var;
                            mg5Var.B2 = hg5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                qxVar3 = qxVar2;
                                if (i5 < i4) {
                                }
                                i5++;
                                qxVar2 = qxVar3;
                            }
                            boolean c22 = we5Var.c();
                            we5Var2 = we5Var;
                            if (we5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                rg5 rg5Var22 = mg5Var.g4;
                                ovVar = mg5Var.d4;
                                rg5Var22.G(ovVar, z2);
                                if (ovVar.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (qxVar3.getVisibility() == 0) {
                                }
                                r0 = mg5Var.R3;
                                r0.clear();
                                r0.addAll(mg5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                ne2Var = mg5Var.S2;
                                if (ne2Var != null) {
                                }
                                ne2 ne2Var222 = mg5Var.S2;
                                if (ne2Var222 != null) {
                                }
                                mg5Var.q5.a(z4, z);
                                if (z4 == mg5Var.x4) {
                                }
                            }
                            z3 = false;
                            rg5 rg5Var222 = mg5Var.g4;
                            ovVar = mg5Var.d4;
                            rg5Var222.G(ovVar, z2);
                            if (ovVar.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (qxVar3.getVisibility() == 0) {
                            }
                            r0 = mg5Var.R3;
                            r0.clear();
                            r0.addAll(mg5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            ne2Var = mg5Var.S2;
                            if (ne2Var != null) {
                            }
                            ne2 ne2Var2222 = mg5Var.S2;
                            if (ne2Var2222 != null) {
                            }
                            mg5Var.q5.a(z4, z);
                            if (z4 == mg5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        qxVar2 = qxVar;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        hg5Var = hg5Var2;
                        tg4.g(e, z2);
                        hg5Var.f();
                        ArrayList arrayList4222 = mg5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = mg5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(mg5Var.S2.g);
                        ArrayList arrayList6222 = mg5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = mg5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(mg5Var.S2.j);
                        ArrayList arrayList8222 = mg5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(mg5Var.S2.m);
                        ArrayList arrayList9222 = mg5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(mg5Var.S2.l);
                        hg5 hg5Var3222 = hg5Var;
                        mg5Var.B2 = hg5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            qxVar3 = qxVar2;
                            if (i5 < i4) {
                            }
                            i5++;
                            qxVar2 = qxVar3;
                        }
                        boolean c222 = we5Var.c();
                        we5Var2 = we5Var;
                        if (we5Var2.b) {
                        }
                        z3 = false;
                        rg5 rg5Var2222 = mg5Var.g4;
                        ovVar = mg5Var.d4;
                        rg5Var2222.G(ovVar, z2);
                        if (ovVar.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (qxVar3.getVisibility() == 0) {
                        }
                        r0 = mg5Var.R3;
                        r0.clear();
                        r0.addAll(mg5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        ne2Var = mg5Var.S2;
                        if (ne2Var != null) {
                        }
                        ne2 ne2Var22222 = mg5Var.S2;
                        if (ne2Var22222 != null) {
                        }
                        mg5Var.q5.a(z4, z);
                        if (z4 == mg5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    we5Var = we5Var3;
                    qxVar2 = qxVar;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                hg5Var = hg5Var2;
                arrayList = arrayList3;
                i2 = i7;
                we5Var = we5Var3;
                qxVar2 = qxVar;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            hg5Var = hg5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            we5Var = we5Var3;
            qxVar2 = qxVar;
            tg4.g(e, z2);
            hg5Var.f();
            ArrayList arrayList42222 = mg5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = mg5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(mg5Var.S2.g);
            ArrayList arrayList62222 = mg5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = mg5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(mg5Var.S2.j);
            ArrayList arrayList82222 = mg5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(mg5Var.S2.m);
            ArrayList arrayList92222 = mg5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(mg5Var.S2.l);
            hg5 hg5Var32222 = hg5Var;
            mg5Var.B2 = hg5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                qxVar3 = qxVar2;
                if (i5 < i4) {
                }
                i5++;
                qxVar2 = qxVar3;
            }
            boolean c2222 = we5Var.c();
            we5Var2 = we5Var;
            if (we5Var2.b) {
            }
            z3 = false;
            rg5 rg5Var22222 = mg5Var.g4;
            ovVar = mg5Var.d4;
            rg5Var22222.G(ovVar, z2);
            if (ovVar.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (qxVar3.getVisibility() == 0) {
            }
            r0 = mg5Var.R3;
            r0.clear();
            r0.addAll(mg5Var.Q3);
            while (r8 < r0.size()) {
            }
            ne2Var = mg5Var.S2;
            if (ne2Var != null) {
            }
            ne2 ne2Var222222 = mg5Var.S2;
            if (ne2Var222222 != null) {
            }
            mg5Var.q5.a(z4, z);
            if (z4 == mg5Var.x4) {
            }
        }
        ArrayList arrayList422222 = mg5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((d1c) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            mg5Var.Q1.g1(i2, view.getTop() - qxVar2.getPaddingTop());
        }
        ArrayList arrayList522222 = mg5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(mg5Var.S2.g);
        ArrayList arrayList622222 = mg5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = mg5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(mg5Var.S2.j);
        ArrayList arrayList822222 = mg5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(mg5Var.S2.m);
        ArrayList arrayList922222 = mg5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(mg5Var.S2.l);
        hg5 hg5Var322222 = hg5Var;
        mg5Var.B2 = hg5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            qxVar3 = qxVar2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = qxVar3.getChildAt(i5);
            if (((childAt2 instanceof si5) || (childAt2 instanceof tg5)) && (J = qxVar3.J(childAt2)) != null) {
                if (childAt2 instanceof si5) {
                    ((si5) childAt2).setDrawDivider(J.b() != hg5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((tg5) childAt2).setDrawDivider(J.b() != hg5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            qxVar2 = qxVar3;
        }
        boolean c22222 = we5Var.c();
        we5Var2 = we5Var;
        if (we5Var2.b && (oe2Var2 = we5Var2.e) != null && !ne2.E(oe2Var2.a, oe2Var2.b, mg5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                mg5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                mg5Var.R0((oe2) arrayList2.get(0));
            }
            rg5 rg5Var222222 = mg5Var.g4;
            ovVar = mg5Var.d4;
            rg5Var222222.G(ovVar, z2);
            if (ovVar.getVisibility() == 0) {
                nm.a4(ovVar);
            }
            if (u5) {
                mg5Var.f4.I(mg5Var.e4, z2);
            }
            if (qxVar3.getVisibility() == 0) {
                nm.a4(qxVar3);
            }
            r0 = mg5Var.R3;
            r0.clear();
            r0.addAll(mg5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((lh5) r0.get(r8)).j(z2);
            }
            ne2Var = mg5Var.S2;
            if (ne2Var != null && we5Var2.b && (oe2Var = we5Var2.e) != null) {
                ne2Var.d.f(xa7.G1(oe2Var.a.peer));
            }
            ne2 ne2Var2222222 = mg5Var.S2;
            z4 = (ne2Var2222222 != null || ne2Var2222222.f.isEmpty()) ? z3 : z2;
            mg5Var.q5.a(z4, z);
            if (z4 == mg5Var.x4) {
                mg5Var.x4 = z4;
                if (u5) {
                    mg5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        rg5 rg5Var2222222 = mg5Var.g4;
        ovVar = mg5Var.d4;
        rg5Var2222222.G(ovVar, z2);
        if (ovVar.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (qxVar3.getVisibility() == 0) {
        }
        r0 = mg5Var.R3;
        r0.clear();
        r0.addAll(mg5Var.Q3);
        while (r8 < r0.size()) {
        }
        ne2Var = mg5Var.S2;
        if (ne2Var != null) {
            ne2Var.d.f(xa7.G1(oe2Var.a.peer));
        }
        ne2 ne2Var22222222 = mg5Var.S2;
        if (ne2Var22222222 != null) {
        }
        mg5Var.q5.a(z4, z);
        if (z4 == mg5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ne2 ne2Var = this.S2;
        mjf mjfVar = this.t1;
        mjf mjfVar2 = this.p1;
        mjf mjfVar3 = this.r1;
        mjf mjfVar4 = this.o1;
        mjf mjfVar5 = this.q1;
        mjf mjfVar6 = this.s1;
        mjf mjfVar7 = this.u1;
        re5 re5Var = this.n1;
        boolean z7 = false;
        if (ne2Var == null || ne2Var.k()) {
            re5Var.c(mjfVar7, this.N2 > 0.1f, z);
            re5Var.c(mjfVar6, this.N2 > 0.1f, z);
            re5Var.c(mjfVar3, this.N2 > 0.1f, z);
            re5Var.c(mjfVar5, false, z);
            re5Var.c(mjfVar4, false, z);
            re5Var.c(mjfVar2, false, z);
            re5Var.c(mjfVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        d1c d1cVar = (d1c) this.S2.d.f(xa7.G1(this.t2));
        boolean z9 = (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || C0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            a1c a1cVar = this.S2.b;
            z2 = a1cVar != null && a1cVar.messages_enabled;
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
        re5Var.c(mjfVar7, true, z);
        re5Var.c(mjfVar6, true, z);
        re5Var.c(mjfVar5, z4, z);
        re5Var.c(mjfVar4, z7, z);
        re5Var.c(mjfVar3, z3, z);
        re5Var.c(mjfVar2, z5, z);
        re5Var.c(mjfVar, z2, z);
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

    @Override // kc4
    public final void a0(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

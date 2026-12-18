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
import org.telegram.tgnet.tl.TL_phone;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rk5 extends jz0 implements r18, VoIPService.StateListener, df4 {
    public static rk5 r5;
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
    public hk9 C1;
    public final bi9 C2;
    public final qk5[] C3;
    public final ji5 C4;
    public final xj5 D1;
    public final bi9 D2;
    public float D3;
    public boolean D4;
    public final ko E1;
    public boolean E2;
    public qk5 E3;
    public boolean E4;
    public final fi5 F1;
    public final gm0 F2;
    public qk5 F3;
    public RenderNode F4;
    public final kj5 G1;
    public final gm0 G2;
    public long G3;
    public float G4;
    public final mk5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final zj5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final fj5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final aj5 K4;
    public final dj5 L1;
    public final Matrix L2;
    public int L3;
    public fn5 L4;
    public final t3b M1;
    public final Paint M2;
    public float M3;
    public yk5 M4;
    public final yj5 N1;
    public float N2;
    public int N3;
    public rl5 N4;
    public final t3b O1;
    public float O2;
    public boolean O3;
    public wk5 O4;
    public final hk5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final hl4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public bg2 S2;
    public final mi5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final si5 T3;
    public uj5 T4;
    public final ll5 U1;
    public final String U2;
    public final gj5 U3;
    public int U4;
    public final int V1;
    public final nk5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final di5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final gi5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public fz5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public bk5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final l5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final ii5 d4;
    public int d5;
    public qr5 e2;
    public final c8 e3;
    public final bn9 e4;
    public int e5;
    public qr5 f2;
    public final c8 f3;
    public final ym5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final xk5 g4;
    public int g5;
    public fk5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final sk6 i3;
    public final lg1 i4;
    public int i5;
    public rj5 j2;
    public final uk6 j3;
    public boolean j4;
    public int j5;
    public final oi5 k1;
    public boolean k2;
    public final rk6 k3;
    public final ArrayList k4;
    public final vj5 k5;
    public final th5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final gh5 m4;
    public Integer m5;
    public final zh5 n1;
    public boolean n2;
    public final c8 n3;
    public final ei5 n4;
    public final fo0 n5;
    public final h7d o1;
    public final RectF o2;
    public final c8 o3;
    public final ur3 o4;
    public final fo0 o5;
    public final h7d p1;
    public boolean p2;
    public final c8 p3;
    public final gh5 p4;
    public final ef4 p5;
    public final h7d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final fo0 q5;
    public final h7d r1;
    public float r2;
    public final c8 r3;
    public final qi5 r4;
    public final h7d s1;
    public ij5 s2;
    public final c8 s3;
    public final ni5 s4;
    public final h7d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final h7d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final ai5 v1;
    public final Paint v2;
    public final kod v3;
    public final bi9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public gh5 w3;
    public byte w4;
    public final zi5 x1;
    public final ArrayList x2;
    public wo5 x3;
    public boolean x4;
    public final yi5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final wi5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public rk5(final LaunchActivity launchActivity, k5 k5Var, bg2 bg2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((f6c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final rk5 rk5Var;
        TLRPC.Chat chat2;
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
        this.v3 = new kod(new gh5(this, (byte) 4));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new qk5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new lg1();
        this.k4 = new ArrayList();
        this.m4 = new gh5(this, b);
        this.n4 = new ei5(this);
        this.o4 = new ur3((byte) 12);
        this.p4 = new gh5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new vj5(this);
        i83 i83Var = i83.f;
        this.n5 = new fo0(2, this, i83Var, 350L);
        this.o5 = new fo0(3, this, i83Var, 220L, true);
        this.p5 = new ef4(4, this, i83Var, 350L);
        this.q5 = new fo0(5, this, i83Var, 350L);
        cm.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = bg2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new x93();
        this.R0 = true;
        this.S0 = true;
        this.V1 = ep7.s1(this.a).q4.G.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new pi5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new aj5(this);
        setOnDismissListener(new lh5(this, b));
        this.r0 = (byte) 75;
        mk5 mk5Var = new mk5(this, launchActivity);
        this.H1 = mk5Var;
        uk2 uk2Var = new uk2(true);
        int i2 = j6c.Zg;
        uk2Var.b(j6c.t0(i2));
        uk2Var.d();
        kj5 kj5Var = new kj5(this, launchActivity, uk2Var);
        this.G1 = kj5Var;
        kj5Var.setSubtitle("");
        kj5Var.getSubtitleTextView().setVisibility(0);
        kj5Var.u();
        kj5Var.getAdditionalSubtitleTextView().setPadding(cm.M(24.0f), 0, 0, 0);
        cm.T3(1.0f, kj5Var.getAdditionalSubtitleTextView(), this.l4, false);
        kj5Var.getAdditionalSubtitleTextView().setTextColor(j6c.t0(i2));
        int i3 = j6c.Ug;
        m7c.l(kj5Var, 6, i3, null);
        kj5Var.setBackButtonImage(R.drawable.ic_ab_back);
        kj5Var.setOccupyStatusBar(false);
        kj5Var.setAllowOverlayTitle(false);
        int i4 = j6c.Qg;
        m7c.l(kj5Var, 1, i4, null);
        m7c.l(kj5Var, 3, j6c.t8, null);
        m7c.c(kj5Var, i4);
        m7c.l(kj5Var, 6, i3, null);
        kj5Var.setActionBarMenuOnItemClick(new sj5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                this.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                this.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                this.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new hh5(this, (byte) 2);
        k5Var.c().b(this, v18.x2);
        k5Var.c().b(this, v18.O0);
        k5Var.c().b(this, v18.V);
        k5Var.c().b(this, v18.w1);
        k5Var.c().b(this, v18.C2);
        k5Var.c().b(this, v18.G0);
        k5Var.c().b(this, v18.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, v18.A2);
        k5Var.c().b(this, v18.z2);
        k5Var.c().b(this, v18.V3);
        v18.e().b(this, v18.S4);
        v18.e().b(this, v18.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        bi9 bi9Var = new bi9(R.raw.voip_filled, cm.M(46.0f), cm.M(46.0f), true, null);
        this.C2 = bi9Var;
        this.D2 = new bi9(R.raw.hand_2, cm.M(46.0f), cm.M(46.0f), true, null);
        xj5 xj5Var = new xj5(this, launchActivity);
        this.D1 = xj5Var;
        this.b = xj5Var;
        xj5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            t3b t3bVar = new t3b(launchActivity);
            this.M1 = t3bVar;
            t3bVar.setGravity(17);
            t3bVar.setTextColor(-1);
            t3bVar.setTypeface(cm.o());
            t3bVar.setTextSize(18);
            t3bVar.k(on6.L0(2131742953));
            this.b.addView(t3bVar, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            yj5 yj5Var = new yj5(this, launchActivity);
            this.N1 = yj5Var;
            yj5Var.setGravity(17);
            yj5Var.setTextColor(-1);
            yj5Var.setTypeface(cm.o());
            yj5Var.setTextSize(60);
            this.b.addView(yj5Var, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            t3b t3bVar2 = new t3b(launchActivity);
            this.O1 = t3bVar2;
            t3bVar2.setGravity(17);
            t3bVar2.setTextColor(-1);
            t3bVar2.setTypeface(cm.o());
            t3bVar2.setTextSize(18);
            this.b.addView(t3bVar2, zdf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        zj5 zj5Var = new zj5(this, launchActivity);
        this.I1 = zj5Var;
        zj5Var.setClipToPadding(false);
        zj5Var.setClipChildren(false);
        hk5 hk5Var = new hk5(this);
        this.P1 = hk5Var;
        hk5Var.o = i83Var;
        hk5Var.d = (short) 350;
        hk5Var.c = (short) 350;
        hk5Var.e = (short) 350;
        hk5Var.C = false;
        zj5Var.setItemAnimator(hk5Var);
        zj5Var.setOnScrollListener(new ak5(this));
        zj5Var.setVerticalScrollBarEnabled(false);
        getContext();
        hl4 hl4Var = new hl4(t5 ? 6 : 2, zj5Var);
        this.Q1 = hl4Var;
        zj5Var.setLayoutManager(hl4Var);
        th5 th5Var = new th5(this);
        this.l1 = th5Var;
        hl4Var.O = th5Var;
        zj5Var.i(new uh5(this));
        hl4Var.W = false;
        this.b.addView(zj5Var, zdf.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        zj5Var.setAdapter(mk5Var);
        zj5Var.setTopBottomSelectorRadius(13);
        m7c.I(j6c.Ng, zj5Var);
        zj5Var.setOnItemClickListener(new by2((Object) this, (Object) launchActivity, (Object) bg2Var, (byte) 13));
        zj5Var.setOnItemLongClickListener(new hh5(this, (byte) 3));
        bn9 bn9Var = new bn9(launchActivity);
        this.e4 = bn9Var;
        this.b.addView(bn9Var, zdf.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ym5 ym5Var = new ym5(bg2Var, this.a, this);
        this.f4 = ym5Var;
        bn9Var.setAdapter(ym5Var);
        tg5 tg5Var = new tg5(6, false);
        bn9Var.setLayoutManager(tg5Var);
        tg5Var.O = new wh5(this);
        final byte b2 = 1;
        bn9Var.setOnItemClickListener(new pm9(this) { // from class: fh5
            public final /* synthetic */ rk5 b;

            {
                this.b = this;
            }

            @Override // pm9
            public final void d(int i6, View view) {
                byte b3 = b2;
                rk5 rk5Var2 = this.b;
                switch (b3) {
                    case 0:
                        wk5 wk5Var = (wk5) view;
                        if (wk5Var.getVideoParticipant() != null) {
                            rk5Var2.Q0(wk5Var.getVideoParticipant());
                            break;
                        } else {
                            rk5Var2.Q0(new cg2(wk5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        yk5 yk5Var = (yk5) view;
                        if (yk5Var.getParticipant() != null) {
                            rk5Var2.Q0(yk5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        pg3 pg3Var = new pg3();
        pg3Var.C = false;
        pg3Var.o = i83Var;
        pg3Var.d = (short) 350;
        pg3Var.c = (short) 350;
        pg3Var.e = (short) 350;
        bn9Var.setItemAnimator(new xh5(this));
        bn9Var.setOnScrollListener(new yh5(this));
        ym5Var.H(bn9Var, false, false);
        bn9Var.setVisibility(8);
        zh5 zh5Var = new zh5(this, launchActivity);
        this.n1 = zh5Var;
        int t0 = j6c.t0(j6c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, cm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        gm0 gm0Var = new gm0(9);
        this.F2 = gm0Var;
        gm0 gm0Var2 = new gm0(12);
        this.G2 = gm0Var2;
        gm0Var.a = cm.M(62.0f) * 0.45454547f;
        gm0Var.b = cm.M(72.0f) * 0.45454547f;
        gm0Var.b();
        gm0Var2.a = cm.M(65.0f) * 0.45454547f;
        gm0Var2.b = cm.M(75.0f) * 0.45454547f;
        gm0Var2.b();
        int i6 = j6c.rh;
        gm0Var.d.setColor(lq2.o(j6c.t0(i6), 38));
        gm0Var2.d.setColor(lq2.o(j6c.t0(i6), 76));
        h7d h7dVar = new h7d(launchActivity, 50.0f);
        this.r1 = h7dVar;
        h7dVar.setCheckable(true);
        h7dVar.setTextSize(12);
        zh5Var.a(h7dVar);
        h7dVar.setOnClickListener(new eh5(this, (byte) 6));
        h7d h7dVar2 = new h7d(launchActivity, 50.0f);
        this.q1 = h7dVar2;
        h7dVar2.setCheckable(true);
        h7dVar2.setTextSize(12);
        h7dVar2.d(false, false);
        h7dVar2.setCrossOffset(-cm.O(3.5f));
        h7dVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, on6.L0(2131743007), false, false);
        h7d h7dVar3 = new h7d(launchActivity, 50.0f);
        this.o1 = h7dVar3;
        h7dVar3.setCheckable(true);
        h7dVar3.setTextSize(12);
        h7dVar3.d(false, false);
        ei9 ei9Var = new ei9(launchActivity);
        h7dVar3.addView(ei9Var, zdf.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        bi9 bi9Var2 = new bi9(R.raw.camera_flip, cm.M(24.0f), cm.M(24.0f), true, null);
        this.v4 = bi9Var2;
        ei9Var.setAnimation(bi9Var2);
        h7dVar3.setOnClickListener(new eh5(this, (byte) 9));
        zh5Var.a(h7dVar3);
        h7d h7dVar4 = new h7d(launchActivity, 50.0f);
        this.p1 = h7dVar4;
        h7dVar4.setCheckable(true);
        h7dVar4.setTextSize(12);
        h7dVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        h7dVar4.addView(imageView, zdf.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        h7dVar4.setOnClickListener(new eh5(this, (byte) 10));
        zh5Var.a(h7dVar4);
        zh5Var.a(h7dVar2);
        h7d h7dVar5 = new h7d(launchActivity, 50.0f);
        this.s1 = h7dVar5;
        h7dVar5.setTextSize(12);
        h7dVar5.c(R.drawable.calls_decline, -1, j6c.t0(j6c.mh), 0.3f, false, on6.L0(2131742882), false, false);
        final byte b3 = 1;
        h7dVar5.setOnClickListener(new View.OnClickListener(this) { // from class: kh5
            public final /* synthetic */ rk5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                rk5 rk5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = rk5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rk5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, v18.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                rk5Var2.G1(true, false);
                                rk5Var2.F1(false);
                                rk5Var2.S2.B();
                                rk5Var2.x0(true);
                                rk5Var2.n1.requestLayout();
                                break;
                            } else {
                                rk5Var2.b2[0].d(1, false);
                                if (rk5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    ij5 ij5Var = new ij5(rk5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    rk5Var2.s2 = ij5Var;
                                    ij5Var.setBottomPadding(rk5Var2.b.getPaddingBottom());
                                    rk5Var2.c.addView(rk5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        mi5 mi5Var = rk5Var2.S3;
                        rz3 rz3Var = mi5Var.l0;
                        if (mi5Var.k0) {
                            cm.r(rz3Var);
                        }
                        cm.g3(rz3Var, 3000L);
                        mi5Var.k0 = true;
                        bg2 bg2Var2 = rk5Var2.S2;
                        if (bg2Var2 != null && !bg2Var2.k()) {
                            rk5Var2.z1();
                            rk5.g1(launchActivity3, new gh5(rk5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            rk5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        h7d h7dVar6 = new h7d(launchActivity, 50.0f);
        this.t1 = h7dVar6;
        h7dVar6.setCheckable(true);
        h7dVar6.b(true, false);
        h7dVar6.setTextSize(12);
        h7dVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, on6.L0(2131742812), false, false);
        ai5 ai5Var = new ai5(this, launchActivity);
        this.v1 = ai5Var;
        ai5Var.setAnimation(bi9Var);
        ai5Var.setScaleType(ImageView.ScaleType.CENTER);
        h7d h7dVar7 = new h7d(launchActivity, 50.0f);
        this.u1 = h7dVar7;
        h7dVar7.setDrawBackground(false);
        h7dVar7.setTextSize(12);
        h7dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        h7dVar7.addView(ai5Var, zdf.e(50, 50, 49));
        zh5Var.a(h7dVar7);
        h7dVar7.setOnClickListener(new ci5(this));
        zh5Var.a(h7dVar6);
        zh5Var.a(h7dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(cm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(j6c.t0(j6c.xh));
        kj5Var.setAlpha(0.0f);
        kj5Var.getBackButton().setScaleX(0.9f);
        kj5Var.getBackButton().setScaleY(0.9f);
        kj5Var.getBackButton().setTranslationX(-cm.M(14.0f));
        kj5Var.getTitleTextView().setTranslationY(cm.M(23.0f));
        kj5Var.getSubtitleTextView().setTranslationY(cm.M(20.0f));
        kj5Var.getAdditionalSubtitleTextView().setTranslationY(cm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(on6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new hh5(this, (byte) 5));
        int i7 = j6c.Rg;
        m7c.Q(t7Var, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var.setOnClickListener(new eh5(this, (byte) 11));
        t7Var.O(j6c.t0(i), false);
        t7Var.O(j6c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(on6.L0(2131754803));
        m7c.Q(t7Var2, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var2.setOnClickListener(new eh5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, j6c.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(on6.L0(2131754803));
        m7c.Q(t7Var3, j6c.b0(j6c.t0(i7), 6), null, m7c.M(i7));
        t7Var3.setOnClickListener(new eh5(this, b));
        di5 di5Var = new di5(this, launchActivity, launchActivity);
        this.W2 = di5Var;
        fi5 fi5Var = new fi5(launchActivity);
        this.F1 = fi5Var;
        fi5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        gi5 gi5Var = new gi5(this, getContext());
        this.X2 = gi5Var;
        m7c.X(gi5Var, i, this.K0);
        gi5Var.setTextSize(1, 11.0f);
        gi5Var.setText(on6.L0(2131742992));
        gi5Var.setMaxLines(1);
        gi5Var.setGravity(17);
        gi5Var.setTypeface(cm.o());
        gi5Var.setPadding(cm.M(8.0f), cm.M(0.0f), cm.M(8.0f), cm.M(0.0f));
        if (!d1()) {
            gi5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(di5Var, zdf.l(1.0f, 0, -2));
        linearLayout.addView(gi5Var, zdf.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(fi5Var, zdf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, zdf.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(kj5Var, zdf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, zdf.o(48, 48));
        linearLayout2.addView(t7Var2, zdf.o(48, 48));
        linearLayout2.addView(t7Var, zdf.o(48, 48));
        this.b.addView(linearLayout2, zdf.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        m7c.h(j6c.P5, null, view);
        this.b.addView(view, zdf.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new hi5(this, launchActivity);
            this.b2[i8].setAdditionalTranslationY(cm.M(10.0f));
            this.b2[i8].setTranslationZ(cm.M(5.0f));
            this.b.addView(this.b2[i8], zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(l5Var, cm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = j6c.Ng;
        m7c.Q(l5Var, j6c.V(j6c.t0(i9), 6, 6), null, m7c.M(i9));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, on6.L0(2131742919), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, on6.L0(2131742872), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = j6c.fh;
        d.setCheckColor(i10);
        d.d(j6c.t0(i10), j6c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(j6c.t0(i10), j6c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(j6c.t0(j6c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, on6.L0(2131742917), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, on6.L0(2131742800), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        sk6 sk6Var = new sk6(rk6.a());
        this.i3 = sk6Var;
        c8 f3 = this.a3.f(sk6Var, on6.L0(2131744836), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(on6.L0(rk6.a() ? 2131744834 : 2131744835));
        f3.getRightIcon().setBackground(j6c.b0(j6c.t0(i9), 1));
        int i11 = (on6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = on6.a0;
        rightIcon.setLayoutParams(zdf.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(lq2.f(0.3f, j6c.t0(j6c.Pg), -16777216));
        boolean z3 = on6.a0;
        FrameLayout.LayoutParams d3 = zdf.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = on6.a0 ? cm.M(60.0f) : 0;
                layoutParams.rightMargin = on6.a0 ? 0 : cm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(on6.L0(2131744807));
        this.h3.getRightIcon().setOnClickListener(new eh5(this, (byte) 1));
        TextView b4 = this.a3.b(lq2.f(0.3f, j6c.t0(j6c.Pg), -16777216));
        this.u3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, on6.L0(dg2.W(this.R2) ? 2131743003 : 2131742902), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, on6.L0(2131742903), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        c8 e = this.a3.e(3, R.drawable.msg_link, on6.L0(2131742855));
        this.d3 = e;
        nk5 nk5Var = new nk5();
        this.V2 = nk5Var;
        c8 e2 = this.a3.e(9, R.drawable.msg_screencast, on6.L0(2131742954));
        this.n3 = e2;
        c8 f6 = this.a3.f(nk5Var, on6.L0(2131742866), 5, true, 0);
        this.m3 = f6;
        nk5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, on6.L0(2131743002));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, on6.L0(2131743004));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, R.drawable.msg_cancel, on6.L0(b1() ? 2131742897 : dg2.W(this.R2) ? 2131742999 : 2131742898));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(j6c.t0(j6c.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i13 = j6c.Qg;
        e3.d(j6c.t0(i13), j6c.t0(i13));
        e4.d(j6c.t0(i13), j6c.t0(i13));
        this.f3.d(j6c.t0(i13), j6c.t0(i13));
        this.g3.d(j6c.t0(i13), j6c.t0(i13));
        u1(this.h3, j6c.t0(i13));
        int i14 = j6c.eh;
        e5.d(j6c.t0(i14), j6c.t0(i14));
        e.d(j6c.t0(i13), j6c.t0(i13));
        f4.d(j6c.t0(i13), j6c.t0(i13));
        f5.d(j6c.t0(i13), j6c.t0(i13));
        f6.d(j6c.t0(i13), j6c.t0(i13));
        e2.d(j6c.t0(i13), j6c.t0(i13));
        if (this.S2 != null) {
            Y0();
        }
        if (b1()) {
            this.h2 = new fk5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        I1(false);
        this.G1.getTitleTextView().setOnClickListener(new eh5(this, (byte) 2));
        ii5 ii5Var = new ii5(this, launchActivity);
        this.d4 = ii5Var;
        ji5 ji5Var = new ji5(this);
        this.C4 = ji5Var;
        final byte b5 = 0;
        ii5Var.setClipToPadding(false);
        ji5Var.C = false;
        ji5Var.o = i83.f;
        ji5Var.d = (short) 350;
        ji5Var.c = (short) 350;
        ji5Var.e = (short) 350;
        ii5Var.setItemAnimator(ji5Var);
        ii5Var.setOnScrollListener(new ki5(this));
        ii5Var.setClipChildren(false);
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        ii5Var.setLayoutManager(ug6Var);
        xk5 xk5Var = new xk5(bg2Var, this.a, this);
        this.g4 = xk5Var;
        ii5Var.setAdapter(xk5Var);
        xk5Var.F(ii5Var, false);
        ii5Var.setOnItemClickListener(new pm9(this) { // from class: fh5
            public final /* synthetic */ rk5 b;

            {
                this.b = this;
            }

            @Override // pm9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                rk5 rk5Var2 = this.b;
                switch (b32) {
                    case 0:
                        wk5 wk5Var = (wk5) view4;
                        if (wk5Var.getVideoParticipant() != null) {
                            rk5Var2.Q0(wk5Var.getVideoParticipant());
                            break;
                        } else {
                            rk5Var2.Q0(new cg2(wk5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        yk5 yk5Var = (yk5) view4;
                        if (yk5Var.getParticipant() != null) {
                            rk5Var2.Q0(yk5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ii5Var.setOnItemLongClickListener(new hh5(this, b5));
        ii5Var.setVisibility(8);
        ii5Var.i(new li5());
        mi5 mi5Var = new mi5(this, launchActivity, this.I1, ii5Var, this.Q3, this.S2, this);
        this.S3 = mi5Var;
        mi5Var.setClipChildren(false);
        xk5Var.E(this.Q3, mi5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, mi5Var);
        }
        ni5 ni5Var = new ni5(this, launchActivity);
        this.s4 = ni5Var;
        oi5 oi5Var = new oi5(this, launchActivity, this.G1, this.I1, ni5Var);
        this.k1 = oi5Var;
        oi5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        oi5Var.setInvalidateWithParent(true);
        ni5Var.setProfileGalleryView(oi5Var);
        qi5 qi5Var = new qi5(this, launchActivity);
        this.r4 = qi5Var;
        qi5Var.setVisibility(8);
        oi5Var.setVisibility(0);
        oi5Var.b(new ri5(this));
        si5 si5Var = new si5(this, launchActivity);
        this.T3 = si5Var;
        this.b.addView(mi5Var);
        mi5Var.addView(ii5Var, zdf.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, zdf.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, zdf.e(-1, 0, 83));
        ll5 ll5Var = new ll5(launchActivity);
        this.U1 = ll5Var;
        ll5Var.setDelegate(new ti5(this));
        ll5Var.setClickCellDelegate(new ui5(this));
        bg2 bg2Var2 = this.S2;
        if (bg2Var2 != null) {
            ll5Var.J0(this.m1.a, bg2Var2.h(false));
        }
        this.b.addView(ll5Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uk6 uk6Var = new uk6(launchActivity);
        this.j3 = uk6Var;
        uk6Var.setOnContentHeightChanged(new gh5(this, (byte) 1));
        this.b.addView(uk6Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new rk6(new vi5(this));
        ko koVar = new ko(launchActivity, false, true, true);
        this.E1 = koVar;
        koVar.setGravity(17);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTextColor(-1);
        koVar.b(0.4f, 320L, i83.h);
        koVar.setTypeface(cm.o());
        this.b.addView(this.n1);
        wi5 wi5Var = new wi5(this, launchActivity, this.D1, LaunchActivity.Q(), this.K0);
        this.z1 = wi5Var;
        wi5Var.N = true;
        wi5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        wi5Var.getEditText().setLinkTextColor(-11683585);
        wi5Var.setHint(on6.L0(2131743450));
        wi5Var.getEditText().addTextChangedListener(new xi5(this));
        wi5Var.v();
        yi5 yi5Var = new yi5(this, launchActivity);
        this.y1 = yi5Var;
        this.b.addView(yi5Var, zdf.c(-1.0f, -1));
        zi5 zi5Var = new zi5(launchActivity);
        this.x1 = zi5Var;
        zi5Var.addView(wi5Var, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        zi5Var.addView(koVar, zdf.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        koVar.setTranslationY(-cm.M(20.0f));
        this.b.addView(zi5Var, zdf.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i15 = j6c.c6;
        m7c.R(imageView2, j6c.c0(O(i15), 1, -1), null, m7c.M(i15), this.K0);
        int i16 = j6c.Z6;
        f6c f6cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView2, i16, f6cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new eh5(this, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        m7c.R(imageView3, j6c.c0(O(i15), 1, -1), null, m7c.M(i15), this.K0);
        m7c.s(imageView3, j6c.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new eh5(this, (byte) 4));
        zi5Var.addView(imageView2, zdf.e(48, 48, 85));
        zi5Var.addView(imageView3, zdf.e(48, 48, 85));
        this.b.addView(si5Var);
        qi5Var.addView(oi5Var, zdf.c(-1.0f, -1));
        qi5Var.addView(ni5Var, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(qi5Var, zdf.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        x0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (dg2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, zdf.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            s48 s48Var = new s48(launchActivity);
            s48Var.setTextColor(-1);
            s48Var.setSelectorColor(-9598483);
            s48Var.setTextOffset(cm.M(10.0f));
            s48Var.setItemCount(5);
            bj5 bj5Var = new bj5(launchActivity);
            bj5Var.setItemCount(5);
            bj5Var.setTextColor(-1);
            bj5Var.setSelectorColor(-9598483);
            bj5Var.setTextOffset(-cm.M(10.0f));
            cj5 cj5Var = new cj5(launchActivity);
            cj5Var.setItemCount(5);
            cj5Var.setTextColor(-1);
            cj5Var.setSelectorColor(-9598483);
            cj5Var.setTextOffset(-cm.M(34.0f));
            dj5 dj5Var = new dj5(launchActivity);
            this.L1 = dj5Var;
            dj5Var.setLines(1);
            dj5Var.setSingleLine(true);
            dj5Var.setEllipsize(TextUtils.TruncateAt.END);
            dj5Var.setGravity(17);
            dj5Var.setTextColor(-1);
            dj5Var.setTypeface(cm.o());
            dj5Var.setTextSize(1, 14.0f);
            this.b.addView(dj5Var, zdf.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            dj5Var.setOnClickListener(new ih5(this, s48Var, bj5Var, cj5Var, chat, k5Var, inputPeer2, (byte) 0));
            fj5 fj5Var = new fj5(launchActivity2, s48Var, bj5Var, cj5Var);
            this.J1 = fj5Var;
            fj5Var.setWeightSum(1.0f);
            fj5Var.setOrientation(0);
            this.b.addView(fj5Var, zdf.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            fj5Var.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
            s48Var.setMinValue(0);
            s48Var.setMaxValue(365);
            s48Var.setWrapSelectorWheel(false);
            s48Var.setFormatter(new po0(currentTimeMillis, calendar, i17, (byte) 1));
            ou ouVar = new ou((Object) this, (Object) s48Var, (Object) bj5Var, (Object) cj5Var, (byte) 12);
            rk5Var = this;
            s48Var.setOnValueChangedListener(ouVar);
            bj5Var.setMinValue(0);
            bj5Var.setMaxValue(23);
            fj5Var.addView(bj5Var, zdf.l(0.2f, 0, v18.s4));
            bj5Var.setFormatter(new wd5((byte) 4));
            bj5Var.setOnValueChangedListener(ouVar);
            cj5Var.setMinValue(0);
            cj5Var.setMaxValue(59);
            cj5Var.setValue(0);
            cj5Var.setFormatter(new wd5((byte) 5));
            fj5Var.addView(cj5Var, zdf.l(0.3f, 0, v18.s4));
            cj5Var.setOnValueChangedListener(ouVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            s48Var.setValue(i18 != i19 ? 1 : 0);
            cj5Var.setValue(i20);
            bj5Var.setValue(i21);
            ek.g(dj5Var, textView, 0L, 604800L, 2, s48Var, bj5Var, cj5Var);
        } else {
            launchActivity2 = launchActivity;
            rk5Var = this;
        }
        gj5 gj5Var = new gj5(rk5Var, (ViewGroup) rk5Var.getWindow().getDecorView(), rk5Var.b);
        rk5Var.U3 = gj5Var;
        gj5Var.E = new hj5(rk5Var);
        oi5Var.setPinchToZoomHelper(gj5Var);
        final byte b6 = 0;
        rk5Var.q1.setOnClickListener(new View.OnClickListener(rk5Var) { // from class: kh5
            public final /* synthetic */ rk5 b;

            {
                this.b = rk5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                rk5 rk5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = rk5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rk5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, v18.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                rk5Var2.G1(true, false);
                                rk5Var2.F1(false);
                                rk5Var2.S2.B();
                                rk5Var2.x0(true);
                                rk5Var2.n1.requestLayout();
                                break;
                            } else {
                                rk5Var2.b2[0].d(1, false);
                                if (rk5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    ij5 ij5Var = new ij5(rk5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    rk5Var2.s2 = ij5Var;
                                    ij5Var.setBottomPadding(rk5Var2.b.getPaddingBottom());
                                    rk5Var2.c.addView(rk5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        mi5 mi5Var2 = rk5Var2.S3;
                        rz3 rz3Var = mi5Var2.l0;
                        if (mi5Var2.k0) {
                            cm.r(rz3Var);
                        }
                        cm.g3(rz3Var, 3000L);
                        mi5Var2.k0 = true;
                        bg2 bg2Var22 = rk5Var2.S2;
                        if (bg2Var22 != null && !bg2Var22.k()) {
                            rk5Var2.z1();
                            rk5.g1(launchActivity3, new gh5(rk5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            rk5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        rk5Var.E1(false);
        rk5Var.z1();
        rk5Var.F1(false);
        rk5Var.G1(false, false);
        rk5Var.p1(0.0f);
        rk5Var.H1();
        rk5Var.b.addView(new FrameLayout(launchActivity2), zdf.e(-1, v18.d3, 87));
        rk5Var.t1.setOnClickListener(new eh5(rk5Var, (byte) 5));
        rk5Var.E0();
        nkf.a(rk5Var.q1);
        nkf.a(rk5Var.r1);
        nkf.a(rk5Var.o1);
        nkf.a(rk5Var.p1);
        nkf.a(rk5Var.u1);
        nkf.a(rk5Var.s1);
        nkf.a(rk5Var.t1);
        ViewGroup viewGroup2 = rk5Var.b;
        hh5 hh5Var = new hh5(rk5Var, (byte) 1);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(viewGroup2, hh5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        rk5 rk5Var;
        TLRPC.GroupCall groupCall;
        bg2 bg2Var;
        if (r5 == null && r7a.T0 == null) {
            if (inputPeer != null) {
                bg2 g1 = ep7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                rk5 rk5Var2 = new rk5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                r5 = rk5Var2;
                rk5Var = rk5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (bg2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = bg2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !bg2Var.k()) {
                    if (r7a.T0 != null || launchActivity == null) {
                        return;
                    }
                    r7a r7aVar = new r7a(launchActivity, k5Var, bg2Var, ep7.s1(k5Var.a).M0(Long.valueOf(bg2Var.c)));
                    r7a.T0 = r7aVar;
                    r7aVar.show();
                    return;
                }
                TLRPC.Chat M0 = ep7.s1(k5Var.a).M0(Long.valueOf(bg2Var.c));
                bg2Var.b(true);
                rk5Var = new rk5(launchActivity, k5Var, bg2Var, M0, null, z, str);
                r5 = rk5Var;
                launchActivity2 = launchActivity;
            }
            rk5Var.a2 = launchActivity2;
            cm.f3(new ur3((byte) 11));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return on6.M0(2131743017, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? on6.M0(2131743018, null) : on6.M0(2131743019, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? on6.M0(2131743021, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? on6.M0(2131743016, null) : on6.a0(null, null, 2131743015, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? on6.M0(2131743013, null) : on6.M0(2131743014, null) : on6.M0(2131743012, null);
    }

    public static String W0() {
        return f34.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            bg2 bg2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !dg2.w(14, chat)) {
                l1(bg2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ee eeVar = alertDialog$Builder.a;
            if (isConference) {
                eeVar.V = on6.M0(2131742986, null);
                eeVar.X = on6.M0(2131742987, null);
            } else if (dg2.W(chat)) {
                eeVar.V = on6.M0(2131742989, null);
                eeVar.X = on6.M0(2131742990, null);
            } else {
                eeVar.V = on6.M0(2131742879, null);
                eeVar.X = on6.M0(2131742880, null);
            }
            sharedInstance.getAccount();
            gk2[] gk2VarArr = new gk2[1];
            LinearLayout k = le9.k(context, 1);
            if (!sharedInstance.isConference() || (bg2Var != null && (groupCall = bg2Var.b) != null && groupCall.creator)) {
                gk2 gk2Var = new gk2(context, 1);
                gk2VarArr[0] = gk2Var;
                gk2Var.setBackground(j6c.K0(false));
                if (z) {
                    gk2VarArr[0].setTextColor(j6c.v0(null, j6c.d5, false));
                } else {
                    gk2VarArr[0].setTextColor(j6c.v0(null, j6c.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) gk2VarArr[0].getCheckBoxView();
                    int i = j6c.ah;
                    int i2 = j6c.Yg;
                    int i3 = j6c.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                gk2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    gk2VarArr[0].e(on6.M0(2131742988, null), "", false, false, false);
                } else if (dg2.W(chat)) {
                    gk2VarArr[0].e(on6.M0(2131742991, null), "", false, false, false);
                } else {
                    gk2VarArr[0].e(on6.M0(2131742881, null), "", false, false, false);
                }
                gk2VarArr[0].setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                k.addView(gk2VarArr[0], zdf.o(-1, -2));
                gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(k);
            eeVar.M = j6c.Yg;
            alertDialog$Builder.j(on6.M0(2131742882, null), new yp1((Object) bg2Var, (Object) gk2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            if (z) {
                eeVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    eeVar.getWindow().setType(2038);
                } else {
                    eeVar.getWindow().setType(2003);
                }
                eeVar.getWindow().clearFlags(2);
            }
            if (!z) {
                eeVar.k(j6c.v0(null, j6c.dh, false));
            }
            eeVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.eh, null);
            }
            eeVar.p(j6c.v0(null, j6c.Qg, false));
        }
    }

    public static void l1(bg2 bg2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (bg2Var != null) {
            ArrayList arrayList = bg2Var.f;
            ArrayList arrayList2 = bg2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(j);
            if (groupCallParticipant != null) {
                bg2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                bg2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (ug7.C1(((cg2) arrayList.get(i)).a.peer) == ug7.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = bg2Var.b;
                groupCall.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList2.get(i2);
                groupCallParticipant2.lastActiveDate = groupCallParticipant2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        v18.e().k(v18.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // jz0
    public final boolean A() {
        return !this.S3.b;
    }

    public final int A0() {
        zj5 zj5Var = this.I1;
        int childCount = zj5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zj5Var.getChildAt(i2);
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
    public final void A1() {
        Integer num;
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        zj5 zj5Var = this.I1;
        int childCount = zj5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(zj5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : zj5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - cm.M(14.0f)));
        float M = f + cm.M(14.0f) + a.getCurrentActionBarHeight();
        kj5 kj5Var = this.G1;
        Object tag = kj5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                kj5Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                u0(kj5Var.getTag() != null);
                ViewPropertyAnimator duration = kj5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cm.M(14.0f)).setDuration(300L);
                i83 i83Var = i83.f;
                duration.setInterpolator(i83Var).start();
                kj5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cm.M(23.0f)).setDuration(300L).setInterpolator(i83Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                t3b subtitleTextView = kj5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<t3b, Float>) property, kj5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cm.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(i83Var);
                this.I4.addListener(new ro4((byte) 3, this, z));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kj5Var.getAdditionalSubtitleTextView(), (Property<t3b, Float>) property, !z ? 0.0f : cm.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(i83Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(kj5Var, (Property<kj5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<fi5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new pj5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            kj5Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            u0(kj5Var.getTag() != null);
            ViewPropertyAnimator duration2 = kj5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cm.M(14.0f)).setDuration(300L);
            i83 i83Var2 = i83.f;
            duration2.setInterpolator(i83Var2).start();
            kj5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cm.M(23.0f)).setDuration(300L).setInterpolator(i83Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            t3b subtitleTextView2 = kj5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<t3b, Float>) property3, kj5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cm.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(i83Var2);
            this.I4.addListener(new ro4((byte) 3, this, z));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(kj5Var.getAdditionalSubtitleTextView(), (Property<t3b, Float>) property3, !z ? 0.0f : cm.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(i83Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(kj5Var, (Property<kj5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<fi5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new pj5(this, b));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            t1(M);
        }
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return dg2.w(14, this.R2);
        }
        bg2 bg2Var = this.S2;
        return (bg2Var == null || (groupCall = bg2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        bg2 bg2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = rk6.a() && (bg2Var = this.S2) != null && !bg2Var.k() && r5 == this;
            rk6 rk6Var = this.k3;
            if (!z2) {
                if (rk6Var.d) {
                    rk6 rk6Var2 = this.k3;
                    if (rk6Var2.d) {
                        rk6Var2.d = false;
                        Thread thread = rk6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            rk6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    uk6 uk6Var = this.j3;
                    uk6Var.getClass();
                    ArrayList arrayList = new ArrayList(uk6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        tk6 tk6Var = (tk6) obj;
                        uk6Var.a.remove(tk6Var);
                        uk6Var.removeView(tk6Var);
                    }
                    return;
                }
                return;
            }
            if (rk6Var.d) {
                return;
            }
            final rk6 rk6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            TLRPC.Chat chat = this.R2;
            long j = chat != null ? -chat.id : 0L;
            if (rk6Var3.d) {
                return;
            }
            rk6Var3.d = true;
            final re3 l0 = DictationAsr.l0(ts3.f(context, i2, j));
            boolean C = DictationAsr.C();
            rk6Var3.c = C;
            if (C) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.H()) {
                    yr3[] a0 = DictationAsr.a0();
                    int length = a0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        yr3 yr3Var = a0[i3];
                        if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(l0);
            le9.s(rk6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.C0((yr3) l0.b, false, new zr3() { // from class: ok6
                @Override // zr3
                public final void a(boolean z3) {
                    rk6 rk6Var4 = rk6.this;
                    re3 re3Var = l0;
                    if (rk6Var4.d) {
                        if (!z3) {
                            rk6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new xb6(rk6Var4, re3Var, (byte) 16), "LiveCaptions");
                        rk6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    @Override // jz0
    public final void C() {
        LaunchActivity launchActivity;
        bg2 bg2Var;
        bg2 bg2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        mi5 mi5Var = this.S3;
        if (mi5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((rl5) arrayList2.get(i)).f();
                mi5Var.removeView((View) arrayList2.get(i));
                ((rl5) arrayList2.get(i)).e();
                ((rl5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (mi5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(mi5Var);
            }
        }
        rk6 rk6Var = this.k3;
        if (rk6Var.d) {
            rk6Var.d = false;
            Thread thread = rk6Var.e;
            if (thread != null) {
                thread.interrupt();
                rk6Var.e = null;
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
        yl5.k(getContext());
        bg2 bg2Var3 = this.S2;
        if (bg2Var3 != null) {
            ArrayList arrayList3 = bg2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            bg2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (bg2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        k5 k5Var = this.m1;
        long j = bg2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (bg2Var2 = sharedInstance.groupCall) == null || (groupCall = bg2Var2.b) == null || groupCall.id != j) {
            v18.e().a(new qj5(j, launchActivity2, k5Var), v18.w2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void C0() {
        if (this.J3) {
            this.J3 = false;
            cm.r(this.p4);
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
    public final void C1(int i, boolean z) {
        boolean L;
        boolean L2;
        String M0;
        boolean z2;
        String str;
        boolean L3;
        boolean L4;
        boolean L5;
        byte b;
        qk5[] qk5VarArr;
        boolean z3;
        qk5 qk5Var;
        qk5 qk5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        bi9 bi9Var = this.C2;
        if (i == 7) {
            M0 = on6.M0(2131742911, null);
            L5 = bi9Var.L(v18.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = on6.M0(2131742835, null);
                        str2 = on6.M0(2131742819, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = bi9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? bi9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = bi9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = bi9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = bi9Var.L(v18.M3);
                        } else if (b2 == 2) {
                            L4 = bi9Var.L(36);
                        } else {
                            L3 = bi9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = on6.M0(b1() ? 2131742750 : 2131742749, null);
                        L3 = bi9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = on6.M0(2131742809, null);
                        L3 = bi9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? bi9Var.L(v18.h5) : b3 == 6 ? bi9Var.L(v18.w4) : b3 == 1 ? bi9Var.L(v18.C2) : bi9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = bi9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = bi9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? bi9Var.L(36) : bi9Var.L(99);
                                    if (i != 3) {
                                        M0 = on6.M0(2131751768, null);
                                    } else {
                                        M0 = on6.M0(2131742809, null);
                                        str2 = on6.M0(2131742808, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String m = !TextUtils.isEmpty(str) ? ny6.m(M0, " ", str) : M0;
                                    h7d h7dVar = this.u1;
                                    h7dVar.setContentDescription(m);
                                    h7dVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    ai5 ai5Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                bi9Var.I(376);
                                            } else if (i == 7) {
                                                bi9Var.I(v18.C2);
                                            } else if (i == 6) {
                                                bi9Var.I(v18.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    bi9Var.I(376);
                                                } else if (b4 == 7) {
                                                    bi9Var.I(v18.O5);
                                                } else if (b4 == 6) {
                                                    bi9Var.I(v18.f3);
                                                } else if (b4 == 2) {
                                                    bi9Var.I(0);
                                                    i2 = 0;
                                                    ai5Var.d();
                                                    ai5Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    bi9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && b1())) {
                                                    i2 = 0;
                                                    bi9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    bi9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            bi9Var.I(v18.w4);
                                                        } else if (b5 == 6) {
                                                            bi9Var.I(v18.M3);
                                                        } else if (b5 == 1) {
                                                            bi9Var.I(136);
                                                        } else {
                                                            bi9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        bi9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        bi9Var.I(v18.O5);
                                                    } else if (b5 == 6) {
                                                        bi9Var.I(v18.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        bi9Var.I(0);
                                                    } else {
                                                        bi9Var.I(69);
                                                    }
                                                }
                                                ai5Var.d();
                                                ai5Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        ai5Var.d();
                                        ai5Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        bi9Var.J(bi9Var.f - 1, false, true);
                                        ai5Var.setVisibility(0);
                                    }
                                    h7dVar.invalidate();
                                    b = this.y3;
                                    qk5VarArr = this.C3;
                                    if (qk5VarArr[b] == null) {
                                        qk5VarArr[b] = new qk5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            qk5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.y3;
                                            if (c1) {
                                                qk5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{j6c.v0(null, j6c.Rh, false), j6c.v0(null, j6c.Th, false), j6c.v0(null, j6c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    qk5 qk5Var3 = qk5VarArr[b7];
                                                    z3 = false;
                                                    qk5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{j6c.v0(null, j6c.sh, false), j6c.v0(null, j6c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    qk5Var = qk5VarArr[this.y3];
                                                    qk5Var2 = this.F3;
                                                    if (qk5Var == qk5Var2) {
                                                        this.E3 = qk5Var2;
                                                        this.F3 = qk5Var;
                                                        if (qk5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        qk5Var = qk5Var2;
                                                    }
                                                    if (!z) {
                                                        if (qk5Var != null) {
                                                            byte b8 = qk5Var.i;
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
                                                qk5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{j6c.v0(null, j6c.oh, false), j6c.v0(null, j6c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    qk5Var = qk5VarArr[this.y3];
                                    qk5Var2 = this.F3;
                                    if (qk5Var == qk5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = bi9Var.L(v18.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            h7d h7dVar2 = this.u1;
                            h7dVar2.setContentDescription(m);
                            h7dVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            ai5 ai5Var2 = this.v1;
                            if (z) {
                            }
                            h7dVar2.invalidate();
                            b = this.y3;
                            qk5VarArr = this.C3;
                            if (qk5VarArr[b] == null) {
                            }
                            z3 = false;
                            qk5Var = qk5VarArr[this.y3];
                            qk5Var2 = this.F3;
                            if (qk5Var == qk5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = on6.M0(2131742805, null);
                        str2 = on6.M0(2131742806, null);
                        L3 = bi9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    h7d h7dVar22 = this.u1;
                    h7dVar22.setContentDescription(m);
                    h7dVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    ai5 ai5Var22 = this.v1;
                    if (z) {
                    }
                    h7dVar22.invalidate();
                    b = this.y3;
                    qk5VarArr = this.C3;
                    if (qk5VarArr[b] == null) {
                    }
                    z3 = false;
                    qk5Var = qk5VarArr[this.y3];
                    qk5Var2 = this.F3;
                    if (qk5Var == qk5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = on6.M0(2131742848, null);
                L4 = bi9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                h7d h7dVar222 = this.u1;
                h7dVar222.setContentDescription(m);
                h7dVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                ai5 ai5Var222 = this.v1;
                if (z) {
                }
                h7dVar222.invalidate();
                b = this.y3;
                qk5VarArr = this.C3;
                if (qk5VarArr[b] == null) {
                }
                z3 = false;
                qk5Var = qk5VarArr[this.y3];
                qk5Var2 = this.F3;
                if (qk5Var == qk5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = on6.M0(2131742856, null);
            L5 = bi9Var.L(v18.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        h7d h7dVar2222 = this.u1;
        h7dVar2222.setContentDescription(m);
        h7dVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        ai5 ai5Var2222 = this.v1;
        if (z) {
        }
        h7dVar2222.invalidate();
        b = this.y3;
        qk5VarArr = this.C3;
        if (qk5VarArr[b] == null) {
        }
        z3 = false;
        qk5Var = qk5VarArr[this.y3];
        qk5Var2 = this.F3;
        if (qk5Var == qk5Var2) {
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
    public final void D0() {
        boolean z;
        if (!this.Q4) {
            si5 si5Var = this.T3;
            if (si5Var.getVisibility() == 0 && si5Var.getAlpha() == 1.0f) {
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

    public final void D1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        bg2 bg2Var = this.S2;
        int i = currentTime - bg2Var.b.record_start_date;
        boolean z = bg2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void E0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.n1.setAlpha(1.0f - this.n5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        fj5 fj5Var = this.J1;
        if ((fj5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (fj5Var == null) {
                return;
            }
        }
        if (!z) {
            ei5 ei5Var = this.n4;
            cm.r(ei5Var);
            ei5Var.run();
            bg2 bg2Var = this.S2;
            zj5 zj5Var = this.I1;
            if (bg2Var == null || bg2Var.k()) {
                zj5Var.setVisibility(4);
            } else {
                zj5Var.setVisibility(0);
            }
            boolean W = dg2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(on6.M0(2131743006, null));
            } else {
                c8Var.setText(on6.M0(2131742913, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (i83.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            i83 i83Var = i83.f;
            this.O2 = i83Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * i83Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        fj5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        yj5 yj5Var = this.N1;
        yj5Var.setAlpha(f);
        yj5Var.setScaleX(interpolation);
        yj5Var.setScaleY(interpolation);
        dj5 dj5Var = this.L1;
        dj5Var.setScaleX(f3);
        dj5Var.setScaleY(f3);
        dj5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != fj5Var.getVisibility()) {
            fj5Var.setVisibility(i);
            dj5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        zi5 zi5Var = this.x1;
        zi5Var.setAlpha(f);
        yi5 yi5Var = this.y1;
        yi5Var.setAlpha(f);
        if (zi5Var.getVisibility() != i) {
            zi5Var.setVisibility(i);
            yi5Var.setVisibility(i);
            if (i == 8) {
                wi5 wi5Var = this.z1;
                if (wi5Var.isFocused()) {
                    wi5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        h7d h7dVar = this.r1;
        if (h7dVar == null || h7dVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        zh5 zh5Var = this.n1;
        if (sharedInstance == null) {
            h7dVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, on6.M0(2131742955, null), false, z);
            boolean z2 = dg2.t0(this.R2) || (dg2.N(this.R2) && dg2.w(3, this.R2));
            sk5 sk5Var = (sk5) zh5Var.c.get(h7dVar);
            if (sk5Var != null) {
                sk5Var.d.a(z2, z);
                h7dVar.setEnabled(z2);
            }
            h7dVar.b(true, false);
            return;
        }
        sk5 sk5Var2 = (sk5) zh5Var.c.get(h7dVar);
        if (sk5Var2 != null) {
            sk5Var2.d.a(true, z);
            h7dVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            h7dVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, on6.M0(2131743021, null), false, z);
        } else if (z4) {
            h7dVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, on6.M0(2131742757, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            h7dVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, on6.M0(2131743019, null), false, z);
        } else {
            h7dVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, on6.M0(2131742757, null), false, z);
        }
        h7dVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            cm.O3(this.T1, i);
        }
        h7d h7dVar2 = this.p1;
        if (h7dVar2.getVisibility() == 0) {
            h7dVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            h7dVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        hk9 hk9Var = this.C1;
        if (hk9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            hk9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            hk9 hk9Var2 = this.C1;
            if (hk9Var2.R0 || f != 1.0f) {
                return;
            }
            hk9Var2.R0 = true;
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
    public final void G1(boolean z, boolean z2) {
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
        h7d h7dVar;
        h7d h7dVar2;
        h7d h7dVar3;
        boolean z10;
        bg2 bg2Var = this.S2;
        h7d h7dVar4 = this.s1;
        int i3 = 6;
        if (bg2Var == null || bg2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            h7dVar4.c(R.drawable.calls_decline, -1, j6c.v0(null, j6c.mh, false), 0.3f, false, on6.M0(2131752000, null), false, false);
            E1(false);
            return;
        }
        y1(z);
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
                C0();
                C1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0();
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
                mi5 mi5Var = this.S3;
                int i6 = i5 + ((mi5Var == null && mi5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                h7d h7dVar5 = this.q1;
                if (z5) {
                    h7dVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, on6.M0(2131743007, null), !z11, z);
                    h7dVar5.b(true, false);
                }
                h7d h7dVar6 = this.o1;
                if (i2 != 0) {
                    h7dVar6.c(0, -1, 0, 1.0f, true, on6.M0(2131742924, null), false, false);
                    h7dVar6.b(true, false);
                }
                h7d h7dVar7 = this.p1;
                if (z8) {
                    h7dVar = h7dVar6;
                    h7dVar2 = h7dVar5;
                    h7dVar3 = h7dVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        cm.O3(this.T1, i7);
                    }
                    h7dVar2 = h7dVar5;
                    h7dVar = h7dVar6;
                    h7dVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    h7dVar3 = h7dVar7;
                    z10 = z;
                    h7dVar3.b(T0() != 1, z10);
                }
                h7d h7dVar8 = h7dVar3;
                h7dVar4.c(R.drawable.calls_decline, -1, j6c.v0(null, j6c.mh, false), 0.3f, false, on6.M0(2131742882, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                h7dVar2.d(true, z10);
                h7dVar.d(true, z10);
                h7dVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            X0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
        if (sharedInstance.micSwitching || groupCallParticipant2 == null || groupCallParticipant2.can_self_unmute || !groupCallParticipant2.muted || B0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && groupCallParticipant2 != null && groupCallParticipant2.muted && !isMicMute) {
                C0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                C1(0, z);
            } else {
                C1(1, z);
            }
        } else {
            C0();
            if (groupCallParticipant2.raise_hand_rating != j) {
                C1(4, z);
            } else {
                C1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
        if (groupCallParticipant3 == null) {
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
        mi5 mi5Var2 = this.S3;
        int i62 = i52 + ((mi5Var2 == null && mi5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        h7d h7dVar52 = this.q1;
        if (z5) {
        }
        h7d h7dVar62 = this.o1;
        if (i2 != 0) {
        }
        h7d h7dVar72 = this.p1;
        if (z8) {
        }
        h7d h7dVar82 = h7dVar3;
        h7dVar4.c(R.drawable.calls_decline, -1, j6c.v0(null, j6c.mh, false), 0.3f, false, on6.M0(2131742882, null), false, false);
        if (z9) {
            F1(false);
        }
        h7dVar2.d(true, z10);
        h7dVar.d(true, z10);
        h7dVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = u5;
        zh5 zh5Var = this.n1;
        if (z) {
            zh5Var.setTranslationX(0.0f);
            zh5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            zh5Var.setTranslationX(fo0Var.e * cm.M(94.0f));
            zh5Var.setTranslationY(0.0f);
        } else {
            zh5Var.setTranslationX(0.0f);
            zh5Var.setTranslationY(fo0Var.e * cm.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        kj5 kj5Var = this.G1;
        if (kj5Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
            if (!groupCallParticipant.self) {
                mi5 mi5Var = this.S3;
                mi5Var.getClass();
                if (mi5Var.x.get(ug7.C1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long C1 = ug7.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = ep7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = ep7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(muc.k(user, true), new wqc(cm.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new wqc(cm.o()), 0);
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
            String J0 = on6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            kj5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        kj5Var.getSubtitleTextView().k(on6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            kj5Var.invalidate();
            kj5Var.getSubtitleTextView().setPivotX(0.0f);
            kj5Var.getSubtitleTextView().setPivotY(kj5Var.getMeasuredHeight() >> 1);
            kj5Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            cm.U3(kj5Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void I0() {
        boolean z = u5;
        ii5 ii5Var = this.d4;
        if (z) {
            ii5Var.setTranslationX(0.0f);
            ii5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fo0 fo0Var = this.n5;
        if (z2) {
            ii5Var.setTranslationX(fo0Var.e * cm.M(94.0f));
            ii5Var.setTranslationY(0.0f);
        } else {
            ii5Var.setTranslationX(0.0f);
            ii5Var.setTranslationY(fo0Var.e * cm.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        bg2 bg2Var = this.S2;
        di5 di5Var = this.W2;
        if (bg2Var == null) {
            if (dg2.W(this.R2)) {
                di5Var.b(on6.M0(2131742980, null), z);
                return;
            } else {
                di5Var.b(on6.M0(2131742859, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(bg2Var.b.title);
        kj5 kj5Var = this.G1;
        if (isEmpty) {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(kj5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                kj5 kj5Var2 = this.G1;
                if (z) {
                    kj5Var2.Q(chat2.title, true, 180L, null);
                    kj5Var.getTitleTextView().setOnClickListener(new eh5(this, (byte) 8));
                } else {
                    kj5Var2.setTitle(chat2.title);
                }
                if (!dg2.W(this.R2)) {
                    di5Var.b(on6.M0(2131742824, null), z);
                } else if (d1()) {
                    di5Var.b(this.R2.title, z);
                } else {
                    di5Var.b(on6.M0(2131742965, null), z);
                }
            } else if (this.R2 == null) {
                kj5Var.setTitle(on6.M0(2131751782, null));
                di5Var.b(on6.M0(2131751782, null), z);
            }
        } else if (!this.S2.b.title.equals(kj5Var.getTitle())) {
            bg2 bg2Var2 = this.S2;
            kj5 kj5Var3 = this.G1;
            if (z) {
                kj5Var3.Q(bg2Var2.b.title, true, 180L, null);
                kj5Var.getTitleTextView().setOnClickListener(new eh5(this, (byte) 7));
            } else {
                kj5Var3.setTitle(bg2Var2.b.title);
            }
            di5Var.b(this.S2.b.title, z);
        }
        t3b titleTextView = kj5Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                di5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                di5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new ok5(titleTextView));
            TextView textView = di5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ok5(textView), (Drawable) null);
            TextView nextTextView = di5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ok5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.p5.f;
        kod kodVar = this.v3;
        float U1 = cm.U1(u5 ? (1.0f - this.q5.e) * cm.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * cm.M(94.0f)) - (cm.M(104.0f) * this.S3.c)) - cm.M(91.0f), -((kodVar.d() - this.b.getPaddingBottom()) + f + (cm.M(68.0f) * this.o5.e) + cm.M(10.0f)), kodVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + U1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cm.M(250.0f));
        uk6 uk6Var = this.j3;
        if (uk6Var != null) {
            i = uk6Var.getContentHeight();
            uk6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f2 = i;
        ll5 ll5Var = this.U1;
        ll5Var.setTranslationY(U1 - f2);
        ll5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        a41 a41Var;
        if (this.H != null) {
            int M = cm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(cm.U1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + cm.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            w41 w41Var = w41.x;
            if (w41Var == null || (a41Var = w41Var.e) == null || a41Var.getParent() == null || a41Var.getParent().getParent() != this.H) {
                return;
            }
            a41Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cm.M(64.0f)));
        }
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.n5.e;
            zh5 zh5Var = this.n1;
            zh5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            zh5Var.invalidate();
        }
        if (i == 3) {
            K0();
            J0();
            L0();
            G0();
            this.b.invalidate();
        }
        if (i == 4) {
            J0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void L0() {
        float f = this.o5.e;
        float U1 = cm.U1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(U1);
        imageView.setScaleY(cm.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float U12 = cm.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(cm.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        rl5 rl5Var = this.N4;
        if (rl5Var != null) {
            rl5Var.a.setRoundCorners(cm.M(8.0f));
            rl5 rl5Var2 = this.N4;
            rl5Var2.h = false;
            rl5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        fn5 fn5Var = this.L4;
        if (fn5Var != null && !this.P4 && fn5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        fn5 fn5Var2 = this.L4;
        if (fn5Var2 != null) {
            fn5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        wk5 wk5Var = this.O4;
        if (wk5Var != null) {
            wk5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // jz0
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void O0(boolean z) {
        if (this.Q4 || !this.X3) {
            return;
        }
        if (z) {
            this.Q4 = true;
            n1(false, this.L4);
            return;
        }
        M0();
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
            x0(true);
        }
        D0();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = j6c.th;
            iArr[0] = j6c.v0(null, i2, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.uh, false), j6c.v0(null, j6c.ih, false));
            iArr[2] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = j6c.v0(null, j6c.sh, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.hh, false), j6c.v0(null, j6c.ih, false));
            iArr[2] = j6c.v0(null, j6c.gh, false);
        } else if (i == 1) {
            iArr[0] = j6c.v0(null, j6c.ph, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.kh, false), j6c.v0(null, j6c.lh, false));
            iArr[2] = j6c.v0(null, j6c.jh, false);
        } else if (c1(i)) {
            iArr[0] = j6c.v0(null, j6c.Th, false);
            iArr[1] = j6c.v0(null, j6c.Uh, false);
            iArr[2] = j6c.v0(null, j6c.Vh, false);
        } else {
            int i3 = j6c.th;
            iArr[0] = j6c.v0(null, i3, false);
            iArr[1] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.vh, false), j6c.v0(null, j6c.wh, false));
            iArr[2] = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = lq2.f(0.5f, j6c.v0(null, j6c.Rh, false), j6c.v0(null, j6c.Th, false));
        } else if (i == 1) {
            iArr[3] = lq2.f(0.75f, j6c.v0(null, j6c.kh, false), lq2.f(0.5f, j6c.v0(null, j6c.oh, false), j6c.v0(null, j6c.qh, false)));
        } else {
            iArr[3] = lq2.f(0.5f, j6c.v0(null, j6c.sh, false), j6c.v0(null, j6c.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(cg2 cg2Var) {
        cg2 cg2Var2;
        if (cg2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            mi5 mi5Var = this.S3;
            if (mi5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            zj5 zj5Var = this.I1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    zj5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (cg2Var == null) {
                    if (zj5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = zj5Var.getViewTreeObserver();
                        oj5 oj5Var = new oj5(this, b);
                        this.h4 = oj5Var;
                        viewTreeObserver.addOnPreDrawListener(oj5Var);
                        return;
                    }
                    zj5Var.setVisibility(0);
                    x0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = zj5Var.getViewTreeObserver();
                    oj5 oj5Var2 = new oj5(this, objArr == true ? 1 : 0);
                    this.h4 = oj5Var2;
                    viewTreeObserver2.addOnPreDrawListener(oj5Var2);
                    return;
                }
                ii5 ii5Var = this.d4;
                if (ii5Var.getVisibility() == 0) {
                    mi5Var.h(cg2Var);
                    cm.Y3(ii5Var);
                    return;
                }
                ii5Var.setVisibility(0);
                xk5 xk5Var = this.g4;
                xk5Var.G(ii5Var, false);
                this.k2 = true;
                if (!mi5Var.b) {
                    ArrayList arrayList = xk5Var.e;
                    ug6 ug6Var = (ug6) ii5Var.getLayoutManager();
                    if (ug6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((cg2) arrayList.get(i)).equals(cg2Var)) {
                                ug6Var.g1(i, cm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = zj5Var.getViewTreeObserver();
                y yVar = new y(this, cg2Var, (byte) 3);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                zj5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            ym5 ym5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (cg2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    rl5 rl5Var = (rl5) arrayList4.get(i2);
                    yk5 yk5Var = rl5Var.c;
                    if (yk5Var != null) {
                        yk5Var.setRenderer(null);
                        wk5 wk5Var = rl5Var.d;
                        if (wk5Var != null) {
                            wk5Var.setRenderer(null);
                        }
                        yk5 yk5Var2 = rl5Var.e;
                        if (yk5Var2 != null) {
                            yk5Var2.setRenderer(null);
                        }
                        arrayList2.add(rl5Var.x);
                        rl5Var.b(false);
                        rl5Var.animate().alpha(0.0f).setListener(new jj5(this, rl5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                ym5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    rl5 rl5Var2 = (rl5) arrayList4.get(i3);
                    if (rl5Var2.e != null && ((cg2Var2 = rl5Var2.x) == null || !cg2Var2.equals(cg2Var))) {
                        arrayList2.add(rl5Var2.x);
                        rl5Var2.b(false);
                        wk5 wk5Var2 = rl5Var2.d;
                        if (wk5Var2 != null) {
                            wk5Var2.setRenderer(null);
                        }
                        yk5 yk5Var3 = rl5Var2.c;
                        if (yk5Var3 != null) {
                            yk5Var3.setRenderer(null);
                        }
                        rl5Var2.animate().alpha(0.0f).setListener(new jj5(this, rl5Var2, b));
                    }
                }
                this.E4 = true;
                ym5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    cm.f3(new dg5(this, arrayList2, b));
                }
            }
            boolean z2 = !mi5Var.b;
            ViewTreeObserver viewTreeObserver4 = zj5Var.getViewTreeObserver();
            lr1 lr1Var = new lr1(this, cg2Var, z2);
            this.h4 = lr1Var;
            viewTreeObserver4.addOnPreDrawListener(lr1Var);
        }
    }

    public final int T0() {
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

    public final long U0() {
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !dg2.t0(M0)) {
            TLRPC.ChatFull N0 = ep7.s1(i2).N0(U0());
            String K = dg2.K(this.R2, false);
            String o = !TextUtils.isEmpty(K) ? ny6.o(ep7.s1(i2).S2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ep7.l1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new el1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                bg2 bg2Var = this.S2;
                exportgroupcallinvite.call = bg2Var.h(bg2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new mh5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!u5) {
            mi5 mi5Var = this.S3;
            if (mi5Var.b) {
                return mi5Var.getUndoView();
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

    public final void Y0() {
        VoIPService sharedInstance;
        if (this.m2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        bg2 bg2Var = this.S2;
        if (bg2Var == null) {
            bg2 bg2Var2 = sharedInstance.groupCall;
            this.S2 = bg2Var2;
            this.g4.c = bg2Var2;
            this.S3.setGroupCall(bg2Var2);
            bg2Var = this.S2;
            this.f4.c = bg2Var;
        }
        byte b = 0;
        ll5 ll5Var = this.U1;
        if (ll5Var != null) {
            ll5Var.J0(this.m1.a, bg2Var.h(false));
        }
        this.G1.setTitleRightMargin(cm.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        yj5 yj5Var = this.N1;
        if (yj5Var == null || yj5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, j6c.v0(null, j6c.mh, false), 0.3f, false, on6.M0(2131742882, null), false, true);
        F1(true);
        this.q3.setText(on6.M0(dg2.W(this.R2) ? 2131742999 : 2131742898, null));
        zj5 zj5Var = this.I1;
        zj5Var.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zj5Var, (Property<zj5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zj5Var, (Property<zj5, Float>) View.TRANSLATION_Y, cm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yj5Var, (Property<yj5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yj5Var, (Property<yj5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yj5Var, (Property<yj5, Float>) property, 0.0f);
        t3b t3bVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property, 0.0f);
        t3b t3bVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(t3bVar2, (Property<t3b, Float>) property2, 0.0f), ObjectAnimator.ofFloat(t3bVar2, (Property<t3b, Float>) property3, 0.0f), ObjectAnimator.ofFloat(t3bVar2, (Property<t3b, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(i83.g);
        animatorSet.addListener(new pj5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User X1 = ep7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                ee[] eeVarArr = {new ee(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                bg2 bg2Var = this.S2;
                invitetogroupcall.call = bg2Var.h(bg2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new qh5(this, j, eeVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    cm.g3(new rh5(this, eeVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = cm.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - cm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        bg2 bg2Var = this.S2;
        return bg2Var != null && bg2Var.b.rtmp_stream;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        cg2 cg2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = v18.x2;
        zj5 zj5Var = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            bg2 bg2Var = this.S2;
            if (bg2Var == null || bg2Var.b.id != l.longValue()) {
                return;
            }
            bg2 bg2Var2 = this.S2;
            if (bg2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            k5 k5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !bg2Var2.k())) {
                try {
                    Intent intent = new Intent(this.a2, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", U0());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.T2);
                    intent.putExtra("peerChannelId", this.Q2.channel_id);
                    intent.putExtra("peerChatId", this.Q2.chat_id);
                    intent.putExtra("peerUserId", this.Q2.user_id);
                    intent.putExtra("hash", this.U2);
                    intent.putExtra("peerAccessHash", this.Q2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                cm.g3(new gh5(this, b4), 3000L);
            }
            if (d1() && !this.S2.k()) {
                if (this.n2) {
                    return;
                }
                this.n2 = true;
                dismiss();
                return;
            }
            if (!this.m2 && VoIPService.getSharedInstance() != null) {
                this.S2.b(false);
                Y0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            z1();
            int childCount = zj5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = zj5Var.getChildAt(i5);
                if (childAt instanceof fn5) {
                    ((fn5) childAt).a(true, false);
                }
            }
            if (this.L4 != null) {
                this.k2 = true;
            } else {
                x0(true);
            }
            H1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.y3 == 4;
            G1(true, booleanValue);
            I1(true);
            if (z && ((b = this.y3) == 1 || b == 0)) {
                X0().j(38, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playAllowTalkSound();
                }
            }
            if (objArr.length >= 4) {
                Long l2 = (Long) objArr[3];
                long longValue = l2.longValue();
                if (longValue != 0) {
                    if (b1() && (sharedInstance = VoIPService.getSharedInstance()) != null && longValue == sharedInstance.convertingFromCallWithUserId) {
                        return;
                    }
                    try {
                        ArrayList arrayList = ep7.s1(k5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((TLRPC.Dialog) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (gl3.D(longValue)) {
                        TLRPC.User X1 = ep7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.S2.b.participants_count < 250 || muc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ep7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.S2.b.participants_count < 250 || !dg2.r0(M0) || M0.verified || i4 != 0) {
                            X0().k(0L, 44, M0, this.R2, null, null);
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
        if (i == v18.z2) {
            mi5 mi5Var = this.S3;
            if (mi5Var.b && this.S2 != null) {
                boolean c = mi5Var.c();
                bg2 bg2Var3 = this.S2;
                if (bg2Var3 != null && mi5Var.b && (cg2Var = mi5Var.e) != null && bg2Var3.d.f(ug7.C1(cg2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    cg2 cg2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        cg2 cg2Var3 = (cg2) arrayList2.get(i4);
                        if (this.S2.P.g(ug7.C1(cg2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = cg2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && mi5Var.d != ug7.C1(groupCallParticipant3.peer)) {
                                cg2Var2 = cg2Var3;
                            }
                        }
                        i4++;
                    }
                    if (cg2Var2 != null) {
                        Q0(cg2Var2);
                    }
                }
            }
            mi5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == v18.S4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == v18.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = ek.K(getContext(), on6.M0(2131742824, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? dg2.W(this.R2) ? on6.M0(2131742970, null) : on6.M0(2131742837, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? dg2.W(this.R2) ? on6.M0(2131742996, null) : on6.M0(2131742888, null) : y40.k(new StringBuilder(on6.M0(2131751064, null)), "\n", str));
                K.i(new lh5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == v18.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = ug7.C1(this.t2);
            bg2 bg2Var4 = this.S2;
            if (bg2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) bg2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            x0(true);
            cm.Y3(zj5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(on6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743024 : 2131742934, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == v18.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == v18.C2) {
            int childCount2 = zj5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                co9 J = zj5Var.J(zj5Var.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof fn5) {
                        fn5 fn5Var = (fn5) view;
                        if (fn5Var.getParticipant() != null) {
                            fn5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == v18.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = ug7.C1(this.t2);
            if (this.S2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            x0(true);
            cm.Y3(zj5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(on6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743025 : 2131742935, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == v18.l0) {
            x0(true);
            cm.Y3(zj5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = ep7.z5;
            if ((intValue & 16) != 0) {
                x0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            cm.Y3(zj5Var);
            return;
        }
        if (i == v18.A2) {
            ij5 ij5Var = this.s2;
            if (ij5Var != null) {
                ij5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == v18.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            fk5 fk5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            fk5Var.b(strArr);
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        wo5 wo5Var = this.x3;
        if (wo5Var != null) {
            wo5Var.dismiss();
        }
        this.k2 = true;
        v18.e().k(v18.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v18.f(i).n(this, v18.O0);
        v18.f(i2).n(this, v18.x2);
        v18.f(i2).n(this, v18.V);
        v18.f(i2).n(this, v18.w1);
        v18.f(i2).n(this, v18.C2);
        v18.f(i2).n(this, v18.G0);
        v18.f(i2).n(this, v18.l0);
        v18.f(i2).n(this, 2);
        v18.f(i2).n(this, v18.A2);
        v18.f(i2).n(this, v18.z2);
        v18.f(i2).n(this, v18.V3);
        v18.e().n(this, v18.S4);
        v18.e().n(this, v18.E2);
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
                X0().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // jz0
    public final boolean e0() {
        s5 = true;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(getContext());
        return false;
    }

    public final void e1(LaunchActivity launchActivity, bg2 bg2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ag2 ag2Var;
        if (view instanceof yk5) {
            Q0(((yk5) view).getParticipant());
            return;
        }
        if (view instanceof fn5) {
            v1((fn5) view);
            return;
        }
        boolean z2 = view instanceof zk5;
        final byte b = 0;
        final byte b2 = 1;
        mk5 mk5Var = this.H1;
        if (!z2) {
            if (i != mk5Var.x) {
                if (i != mk5Var.y) {
                    if (i == mk5Var.H) {
                        k1();
                        return;
                    }
                    return;
                }
                bg2 bg2Var2 = this.S2;
                if (bg2Var2 == null || bg2Var2.b == null) {
                    return;
                }
                tuc tucVar = new tuc(launchActivity, this.a, new x93());
                bg2 bg2Var3 = this.S2;
                tucVar.r2.addAll(bg2Var3 != null ? (Collection) Collection.-EL.stream(bg2Var3.e).map(new m10((byte) 8)).collect(Collectors.toSet()) : null);
                tucVar.a1(false, true);
                tucVar.q2 = new gh5(this, (byte) 9);
                tucVar.a1(false, true);
                tucVar.s2 = new ai2((Object) this, (Object) bg2Var, (byte) 24);
                tucVar.show();
                return;
            }
            if (dg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && dg2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.m1;
            TLRPC.ChatFull N0 = ep7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.R2;
                bg2 bg2Var4 = this.S2;
                wo5 wo5Var = new wo5(context, i2, chat2, N0, bg2Var4.d, bg2Var4.n);
                this.x3 = wo5Var;
                wo5Var.setOnDismissListener(new lh5(this, (byte) 3));
                wo5 wo5Var2 = this.x3;
                wo5Var2.Z1 = new vh5(this);
                wo5Var2.show();
                return;
            }
            return;
        }
        zk5 zk5Var = (zk5) view;
        if (zk5Var.getUser() != null) {
            if (!b1()) {
                this.a2.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zk5Var.getUser().id);
                if (zk5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - mk5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - mk5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - mk5Var.f;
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
                    if (!z || (ag2Var = (ag2) this.S2.k.get(l)) == null) {
                    }
                    y56 I = y56.I(this.c, this.K0, zk5Var);
                    I.l(R.drawable.msg_endcall, on6.M0(2131749145, null), new Runnable(this) { // from class: oh5
                        public final /* synthetic */ rk5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ag2 ag2Var2 = ag2Var;
                            final rk5 rk5Var = this.b;
                            final byte b5 = 1;
                            rk5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ag2Var2.a;
                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ph5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            rk5 rk5Var2 = rk5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    bg2 bg2Var5 = rk5Var.S2;
                                    if (bg2Var5 != null) {
                                        ag2Var2.b = false;
                                        bg2Var5.k.put(l2, ag2Var2);
                                        rk5Var.x0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ag2Var2.a;
                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ph5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            rk5 rk5Var2 = rk5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ag2Var2.a));
                                    ep7.s1(rk5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    bg2 bg2Var6 = rk5Var.S2;
                                    if (bg2Var6 != null) {
                                        bg2Var6.j.remove(l2);
                                        rk5Var.S2.n.remove(l2);
                                        rk5Var.S2.k.remove(l2);
                                        rk5Var.x0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ag2Var.a());
                    I.b(R.drawable.msg_remove, on6.M0(2131749156, null), new Runnable(this) { // from class: oh5
                        public final /* synthetic */ rk5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ag2 ag2Var2 = ag2Var;
                            final rk5 rk5Var = this.b;
                            final byte b5 = 1;
                            rk5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ag2Var2.a;
                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ph5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            rk5 rk5Var2 = rk5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    bg2 bg2Var5 = rk5Var.S2;
                                    if (bg2Var5 != null) {
                                        ag2Var2.b = false;
                                        bg2Var5.k.put(l2, ag2Var2);
                                        rk5Var.x0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ag2Var2.a;
                                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ph5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            rk5 rk5Var2 = rk5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        rk5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ep7.s1(rk5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ag2Var2.a));
                                    ep7.s1(rk5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    bg2 bg2Var6 = rk5Var.S2;
                                    if (bg2Var6 != null) {
                                        bg2Var6.j.remove(l2);
                                        rk5Var.S2.n.remove(l2);
                                        rk5Var.S2.k.remove(l2);
                                        rk5Var.x0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(j6c.Z(cm.M(8.0f), cm.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - mk5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - mk5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void f1(jz0 jz0Var, ee eeVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.N().getFragmentStack().get(this.a2.N().getFragmentStack().size() - 1);
        if (eVar instanceof zw1) {
            boolean ia = ((zw1) eVar).ia();
            this.p2 = true;
            this.q2 = true;
            cm.g3(new gh((Object) jz0Var, (Object) editTextBoldCursor, z, (Object) eeVar, (byte) 19), ia ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (jz0Var != null) {
            jz0Var.q0(true);
        } else if (eeVar != null) {
            eeVar.l(true);
        }
        if (z) {
            cm.g3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(false);
        }
        xj5 xj5Var = this.D1;
        bhd bhdVar = xj5Var.w;
        if (bhdVar != null) {
            bhdVar.b(false);
        }
        xj5Var.J = true;
        this.z1.u();
    }

    public final void i1() {
        v5 = false;
        this.H1.f();
        ii5 ii5Var = this.d4;
        if (ii5Var.getVisibility() == 0) {
            this.g4.G(ii5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(true);
        }
        xj5 xj5Var = this.D1;
        bhd bhdVar = xj5Var.w;
        if (bhdVar != null) {
            bhdVar.b(true);
        }
        xj5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j1(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        String str4;
        String str5;
        if (d1() && str != null) {
            str2 = null;
        }
        if (z2) {
            if (str == null) {
                str = str2;
            }
            cm.g(str);
            if (cm.F3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.a2.N().getFragmentStack().size() - 1);
            if (eVar instanceof zw1) {
                z3 = ((zw1) eVar).ia();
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
                    str5 = dg2.W(this.R2) ? on6.a0("VoipChannelInviteText", null, 2131742998, str4) : on6.a0("VoipGroupInviteText", null, 2131742890, str4);
                }
                rj5 rj5Var = new rj5(this, getContext(), str5, str3, str4, str3);
                this.j2 = rj5Var;
                rj5Var.m2 = new br4((Object) this, (byte) 6);
                rj5Var.setOnDismissListener(new lh5(this, (byte) 2));
                cm.g3(new gh5(this, (byte) 7), !z3 ? 200L : 0L);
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
        rj5 rj5Var2 = new rj5(this, getContext(), str5, str3, str4, str3);
        this.j2 = rj5Var2;
        rj5Var2.m2 = new br4((Object) this, (byte) 6);
        rj5Var2.setOnDismissListener(new lh5(this, (byte) 2));
        cm.g3(new gh5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(j6c.v0(null, j6c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = j6c.Qg;
                t7Var.O(j6c.v0(null, i, false), false);
                t7Var.O(j6c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(j6c.v0(null, j6c.Ng, false));
            }
            int v0 = j6c.v0(null, j6c.Qg, false);
            u1(this.r3, v0);
            u1(this.s3, v0);
            u1(this.f3, v0);
            u1(this.g3, v0);
            u1(this.h3, v0);
            u1(this.q3, j6c.v0(null, j6c.eh, false));
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.l3, v0);
            u1(this.m3, v0);
            u1(this.n3, v0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k1() {
        bg2 bg2Var = this.S2;
        if (bg2Var == null || bg2Var.b == null) {
            return;
        }
        ee eeVar = new ee(3, null, getContext());
        eeVar.r(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.S2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new ep0((Object) this, (Object) eeVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af  */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], f6c, java.lang.String, wd] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [f6c, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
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
        FrameLayout frameLayout;
        float f;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            k5 k5Var = this.m1;
            TLObject X1 = j > 0 ? ep7.s1(k5Var.a).X1(Long.valueOf(j)) : ep7.s1(k5Var.a).M0(Long.valueOf(-j));
            byte b = 7;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(X1, Boolean.TRUE, null, null, null, null);
                        X0().k(0L, 30, X1, null, null, null);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = j6c.Yg;
                ee eeVar = alertDialog$Builder.a;
                eeVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = j6c.Qg;
                m7c.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((on6.a0 ? 5 : 3) | 48);
                FrameLayout frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.s(cm.M(12.0f));
                xf0 xf0Var = new xf0(getContext());
                xf0Var.setRoundRadius(cm.M(20.0f));
                frameLayout2.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                ld0Var.o(X1);
                boolean z = X1 instanceof TLRPC.User;
                if (z) {
                    TLRPC.User user = (TLRPC.User) X1;
                    xf0Var.g(user, ld0Var);
                    str = muc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    xf0Var.g(chat, ld0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                nk4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((on6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.R2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(on6.M0(2131742920, null));
                    le9.r(null, null, 2131742921, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(on6.M0(2131742939, null));
                    le9.r(null, null, 2131742940, new Object[]{str}, textView2);
                } else {
                    textView3.setText(on6.M0(2131742863, null));
                    if (dg2.W(this.R2)) {
                        le9.r(null, null, 2131742982, new Object[]{str, str5}, textView2);
                    } else {
                        le9.r(null, null, 2131742864, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z2 = on6.a0;
                frameLayout2.addView(textView3, zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(on6.M0(2131742829, null), new p34(this, X1, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z) {
                        alertDialog$Builder.j(on6.M0(2131742922, null), new mu0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(on6.M0(2131752564, r14), r14);
                eeVar.k(j6c.v0(r14, j6c.dh, false));
                eeVar.show();
                if (i != 2 || (textView = (TextView) eeVar.d(-1)) == null) {
                    return;
                }
                m7c.X(textView, j6c.eh, r14);
                return;
            }
            if (i == 6) {
                this.a2.N0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.t0(new zw1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.N0(this.a);
                e eVar = (e) this.a2.N().getFragmentStack().get(this.a2.N().getFragmentStack().size() - 1);
                if ((eVar instanceof zw1) && ((zw1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.t0(new zw1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, Boolean.FALSE, null);
                C1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                fz5 fz5Var = this.Z3;
                if (fz5Var == null || !fz5Var.g()) {
                    TLRPC.User f2 = ztc.h(k5Var.a).f();
                    fz5 fz5Var2 = new fz5(0, true, true);
                    this.Z3 = fz5Var2;
                    fz5Var2.L = true;
                    fz5Var2.V = true;
                    fz5Var2.K = true;
                    fz5Var2.N = true;
                    fz5Var2.W = true;
                    fz5Var2.a = this.a2.N().getLastFragment();
                    fz5 fz5Var3 = this.Z3;
                    bk5 bk5Var = new bk5(this, j);
                    this.a4 = bk5Var;
                    fz5Var3.b = bk5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f2.photo;
                    fz5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new gh5(this, b2), new h5((byte) 6), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = ek.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? on6.M0(2131743287, null) : on6.M0(2131751418, null);
                final ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M0;
                eeVar2.X = on6.M0(j > 0 ? 2131742914 : 2131751421, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    if (ep7.s1(i7).N0(j2) == null) {
                        f = 8.0f;
                        ep7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = j6c.Qg;
                        m7c.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? on6.M0(2131743287, null) : on6.M0(2131751418, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(j6c.Q(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : v18.d4;
                        editText2.setFilters(new InputFilter[]{new ri(i9, context, numberTextView)});
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(j6c.v0(null, j6c.v6, false));
                        numberTextView.setImportantForAccessibility(2);
                        ViewGroup viewGroup = frameLayout;
                        viewGroup.addView(numberTextView, zdf.d(20, 20.0f, !on6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!on6.a0 ? cm.M(24.0f) : 0, cm.M(f), !on6.a0 ? 0 : cm.M(24.0f), cm.M(f));
                        editText2.addTextChangedListener(new si(i9, numberTextView));
                        cm.W3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(viewGroup);
                        final gg ggVar = new gg(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(on6.M0(2131745550, null), ggVar);
                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                        eeVar2.R = new sf(editText2, 1 == true ? 1 : 0);
                        viewGroup.addView(editText2, zdf.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        cm.H3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hg
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    ee eeVar3 = eeVar2;
                                    if (eeVar3.isShowing()) {
                                        ggVar.p(eeVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        eeVar2.k(j6c.v0(null, j6c.dh, false));
                        eeVar2.show();
                        eeVar2.p(j6c.v0(null, i8, false));
                        return;
                    }
                } else {
                    frameLayout = frameLayout3;
                }
                f = 8.0f;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = j6c.Qg;
                m7c.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? on6.M0(2131743287, null) : on6.M0(2131751418, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(j6c.Q(context));
                editText22.setMaxLines(4);
                editText22.setRawInputType(147457);
                editText22.setImeOptions(6);
                if (j <= 0) {
                }
                editText22.setFilters(new InputFilter[]{new ri(i9, context, numberTextView2)});
                numberTextView2.setCenterAlign(true);
                numberTextView2.setTextSize(15);
                numberTextView2.setTextColor(j6c.v0(null, j6c.v6, false));
                numberTextView2.setImportantForAccessibility(2);
                ViewGroup viewGroup2 = frameLayout;
                viewGroup2.addView(numberTextView2, zdf.d(20, 20.0f, !on6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!on6.a0 ? cm.M(24.0f) : 0, cm.M(f), !on6.a0 ? 0 : cm.M(24.0f), cm.M(f));
                editText22.addTextChangedListener(new si(i9, numberTextView2));
                cm.W3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(viewGroup2);
                final gg ggVar2 = new gg(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(on6.M0(2131745550, null), ggVar2);
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                eeVar2.R = new sf(editText22, 1 == true ? 1 : 0);
                viewGroup2.addView(editText22, zdf.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                cm.H3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hg
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ee eeVar3 = eeVar2;
                            if (eeVar3.isShowing()) {
                                ggVar2.p(eeVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                eeVar2.k(j6c.v0(null, j6c.dh, false));
                eeVar2.show();
                eeVar2.p(j6c.v0(null, i82, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, null, null);
                    X0().m(0L, X1, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(X1, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(X1, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, dg2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = ek.a;
            if (gl3.D(j)) {
                TLRPC.User X12 = ep7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = ep7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742933;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742932;
            }
            String M02 = on6.M0(i3, r15);
            ee eeVar3 = alertDialog$Builder3.a;
            eeVar3.V = M02;
            LinearLayout k = le9.k(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = j6c.Qg;
            m7c.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(on6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750648;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742931;
            }
            editText3.setHint(on6.M0(i4, str4));
            editText3.setBackground(j6c.Q(context2));
            editText3.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                m7c.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(on6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(on6.M0(2131748714, null));
                editText.setBackground(j6c.Q(context2));
                editText.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
            } else {
                editText = null;
            }
            cm.H3(editText3);
            k.addView(editText3, zdf.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                k.addView(editText, zdf.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(k);
            EditText editText4 = editText;
            wd bgVar = new bg(editText3, j, i10, editText4);
            alertDialog$Builder3.j(on6.M0(2131745550, null), bgVar);
            alertDialog$Builder3.g(on6.M0(2131752564, null), null);
            byte b3 = 0;
            eeVar3.R = new cg(editText3, editText4, b3);
            eeVar3.k(j6c.v0(null, j6c.dh, false));
            eeVar3.show();
            eeVar3.p(j6c.v0(null, i11, false));
            dg dgVar = new dg(eeVar3, bgVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(dgVar);
            } else {
                editText3.setOnEditorActionListener(dgVar);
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
    public final void n1(boolean z, fn5 fn5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        rl5 rl5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        rl5 rl5Var2;
        rl5 rl5Var3;
        float paddingLeft = this.b.getPaddingLeft() + cm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + cm.M(14.0f);
        boolean z3 = this.P4;
        oi5 oi5Var = this.k1;
        zj5 zj5Var = this.I1;
        if (z3) {
            f2 = (zj5Var.getX() + (fn5Var.getX() + fn5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (zj5Var.getY() + (fn5Var.getY() + fn5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = fn5Var.getAvatarImageView().getMeasuredHeight() / zj5Var.getMeasuredWidth();
            i = (int) ((fn5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (oi5Var.H0.k(oi5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            yk5 yk5Var = this.M4;
            mi5 mi5Var = this.S3;
            if (yk5Var == null || !z2) {
                wk5 wk5Var = this.O4;
                if (wk5Var != null) {
                    rl5 rl5Var4 = this.N4;
                    ii5 ii5Var = this.d4;
                    if (rl5Var4 == null) {
                        float x = (mi5Var.getX() + (ii5Var.getX() + (this.O4.getX() + wk5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (mi5Var.getY() + (ii5Var.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / zj5Var.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (rl5Var = this.N4) != null) {
                            rl5Var.invalidate();
                            mi5Var.invalidate();
                            rl5 rl5Var5 = this.N4;
                            rl5Var5.h = false;
                            rl5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (mi5Var.getX() + (ii5Var.getX() + wk5Var.getX())) - paddingLeft;
                        f = (mi5Var.getY() + (ii5Var.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    rl5Var.invalidate();
                    mi5Var.invalidate();
                    rl5 rl5Var52 = this.N4;
                    rl5Var52.h = false;
                    rl5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (zj5Var.getX() + yk5Var.getX()) - paddingLeft;
                f = ((zj5Var.getY() + this.M4.getY()) + cm.M(2.0f)) - paddingTop;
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
        ni5 ni5Var = this.s4;
        if (z) {
            qi5 qi5Var = this.r4;
            qi5Var.setScaleX(f7);
            qi5Var.setScaleY(f7);
            qi5Var.setTranslationX(f2);
            qi5Var.setTranslationY(f6);
            ni5Var.setAlpha(0.0f);
        }
        oi5Var.N(i2, i2);
        if (this.Y3) {
            si5 si5Var = this.T3;
            if (z) {
                si5Var.setAlpha(0.0f);
            }
            wz8.t(si5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        wz8.t(ni5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (rl5Var3 = this.N4) != null) {
            rl5Var3.h = false;
            rl5Var3.j(true);
            if (oi5Var.H0.k(oi5Var.getCurrentItem()) != 0) {
                nl5 nl5Var = this.N4.a;
                nl5Var.I = false;
                c = 0;
                nl5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jh5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        rk5 rk5Var = rk5.this;
                        rk5Var.V3 = floatValue;
                        rk5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        qi5 qi5Var2 = rk5Var.r4;
                        qi5Var2.setScaleX(f8);
                        qi5Var2.setScaleY(f8);
                        qi5Var2.setTranslationX((1.0f - rk5Var.V3) * f2);
                        qi5Var2.setTranslationY((1.0f - rk5Var.V3) * f6);
                        if (!rk5Var.Y3) {
                            rk5Var.K4.setAlpha((int) (rk5Var.V3 * 100.0f));
                        }
                        rl5 rl5Var6 = rk5Var.N4;
                        if (rl5Var6 != null) {
                            rl5Var6.a.setRoundCorners((1.0f - rk5Var.V3) * cm.M(8.0f));
                        }
                        qi5Var2.invalidate();
                        rk5Var.b.invalidate();
                        oi5 oi5Var2 = rk5Var.k1;
                        int i3 = (int) ((1.0f - rk5Var.V3) * i2);
                        oi5Var2.N(i3, i3);
                    }
                });
                this.R4 = v18.f(this.m1.a).p(new int[]{v18.d0, v18.a2, v18.C}, this.R4, true);
                rl5Var2 = this.M4 != null ? this.N4 : null;
                if (rl5Var2 != null) {
                    rl5Var2.f = true;
                }
                ofFloat.addListener(new px((Object) this, (Object) rl5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(i83.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(i83.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    nl5 nl5Var2 = this.N4.a;
                    if (nl5Var2.I) {
                        nl5Var2.K.add(ofFloat);
                    } else {
                        ofFloat.start();
                    }
                }
                D0();
            }
        }
        c = 0;
        if (z) {
        }
        float[] fArr2 = new float[2];
        fArr2[c] = f4;
        fArr2[1] = f5;
        ofFloat = ValueAnimator.ofFloat(fArr2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jh5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rk5 rk5Var = rk5.this;
                rk5Var.V3 = floatValue;
                rk5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                qi5 qi5Var2 = rk5Var.r4;
                qi5Var2.setScaleX(f8);
                qi5Var2.setScaleY(f8);
                qi5Var2.setTranslationX((1.0f - rk5Var.V3) * f2);
                qi5Var2.setTranslationY((1.0f - rk5Var.V3) * f6);
                if (!rk5Var.Y3) {
                    rk5Var.K4.setAlpha((int) (rk5Var.V3 * 100.0f));
                }
                rl5 rl5Var6 = rk5Var.N4;
                if (rl5Var6 != null) {
                    rl5Var6.a.setRoundCorners((1.0f - rk5Var.V3) * cm.M(8.0f));
                }
                qi5Var2.invalidate();
                rk5Var.b.invalidate();
                oi5 oi5Var2 = rk5Var.k1;
                int i3 = (int) ((1.0f - rk5Var.V3) * i2);
                oi5Var2.N(i3, i3);
            }
        });
        this.R4 = v18.f(this.m1.a).p(new int[]{v18.d0, v18.a2, v18.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (rl5Var2 != null) {
        }
        ofFloat.addListener(new px((Object) this, (Object) rl5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(i83.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.z1.setText("");
        bg2 bg2Var = this.S2;
        if (bg2Var == null || bg2Var.b == null || (h = bg2Var.h(bg2Var.a)) == null) {
            return;
        }
        bg2 bg2Var2 = this.S2;
        long j = bg2Var2.b.id;
        TLRPC.Peer peer = bg2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? gl3.n(peer) : ztc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        zj5 zj5Var = this.I1;
        if (zj5Var.getVisibility() == 0) {
            cm.Y3(zj5Var);
        }
        ii5 ii5Var = this.d4;
        if (ii5Var.getVisibility() == 0) {
            cm.Y3(ii5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((rl5) arrayList.get(i)).j(true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        ij5 ij5Var = this.s2;
        if (ij5Var != null) {
            ij5Var.a(false, false);
            return;
        }
        if (this.X3) {
            O0(true);
        } else if (this.S3.b) {
            Q0(null);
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
            ((rl5) arrayList.get(i)).j(true);
        }
        ij5 ij5Var = this.s2;
        if (ij5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        ij5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // jz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.L3 = i;
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        this.M3 = f;
        mi5 mi5Var = this.S3;
        float max = Math.max(f, mi5Var == null ? 0.0f : mi5Var.c);
        int i = j6c.Sg;
        int v0 = j6c.v0(null, i, false);
        int i2 = j6c.Pg;
        int T0 = cm.T0(f, 1.0f, v0, j6c.v0(null, i2, false));
        this.N3 = T0;
        this.F1.setBackgroundColor(T0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cm.T0(max, 1.0f, j6c.v0(null, i, false), j6c.v0(null, i2, false));
        int T02 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, j6c.ch, false));
        fk5 fk5Var = this.h2;
        if (fk5Var != null) {
            fk5Var.j = T02;
            wb wbVar = fk5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(T02);
        this.w1.setColor(T02);
        this.x1.invalidate();
        zj5 zj5Var = this.I1;
        zj5Var.setGlowColor(T02);
        byte b = this.y3;
        if (b == 3 || c1(b)) {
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
        int T03 = cm.T0(f, 1.0f, j6c.v0(null, j6c.mh, false), j6c.v0(null, j6c.nh, false));
        this.s1.a(T03, T03);
        int T04 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Ug, false), j6c.v0(null, j6c.Xg, false));
        int T05 = cm.T0(f, 1.0f, j6c.v0(null, j6c.Vg, false), j6c.v0(null, j6c.ah, false));
        int u0 = j6c.u0(j6c.xi, this.K0);
        int childCount = zj5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = zj5Var.getChildAt(i4);
            if (childAt instanceof zm5) {
                zm5 zm5Var = (zm5) childAt;
                if (b1()) {
                    zm5Var.a(u0, u0);
                } else {
                    zm5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof fn5;
                kj5 kj5Var = this.G1;
                if (z) {
                    ((fn5) childAt).f(kj5Var.getTag() != null ? j6c.ah : j6c.Vg, T05);
                } else if (childAt instanceof zk5) {
                    ((zk5) childAt).a(kj5Var.getTag() != null ? j6c.ah : j6c.Vg, T05);
                }
            }
        }
        this.b.invalidate();
        zj5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        bg2 bg2Var = this.S2;
        togglegroupcallsettings.call = bg2Var.h(bg2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        iu3 iu3Var = Utilities.d;
        Objects.requireNonNull(iu3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new zh2(iu3Var, b), new nh5(this, b));
    }

    public final void r1(float f) {
        zj5 zj5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        co9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        bg2 bg2Var = this.S2;
        if (bg2Var == null || (zj5Var = this.I1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(ug7.C1(this.t2))) == null) {
            return;
        }
        mi5 mi5Var = this.S3;
        if (mi5Var.b) {
            int i = 0;
            while (true) {
                ii5 ii5Var = this.d4;
                if (i >= ii5Var.getChildCount()) {
                    break;
                }
                wk5 wk5Var = (wk5) ii5Var.getChildAt(i);
                if (ug7.C1(wk5Var.getParticipant().peer) == ug7.C1(groupCallParticipant.peer)) {
                    wk5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (N = zj5Var.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof fn5) {
                    ((fn5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        mi5Var.i(groupCallParticipant, f * 15.0f);
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - cm.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        mi5 mi5Var = this.S3;
        gi5 gi5Var = this.X2;
        di5 di5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - cm.M(14.0f))));
            i = (int) (cm.M(cm.R1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float f3 = fr1.f(min, 0.1f, 1.2f, 1.0f);
            di5Var.setScaleX(Math.max(0.9f, f3));
            di5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            di5Var.setAlpha((1.0f - mi5Var.c) * Math.max(0.0f, f4));
            gi5Var.setScaleX(Math.max(0.9f, f3));
            gi5Var.setScaleY(Math.max(0.9f, f3));
            gi5Var.setAlpha((1.0f - mi5Var.c) * Math.max(0.0f, f4));
        } else {
            di5Var.setScaleX(1.0f);
            di5Var.setScaleY(1.0f);
            di5Var.setAlpha(1.0f - mi5Var.c);
            gi5Var.setScaleX(1.0f);
            gi5Var.setScaleY(1.0f);
            gi5Var.setAlpha(1.0f - mi5Var.c);
            if (this.M3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(44.0f)) - f5));
        fj5 fj5Var = this.J1;
        if (fj5Var != null) {
            fj5Var.setTranslationY(Math.max(cm.M(4.0f), (f - cm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        J1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (dg2.w(2, r35.R2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0313, code lost:
    
        if (r12 == (-U0())) goto L101;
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
    public final boolean v1(View view) {
        fn5 fn5Var;
        pk5 pk5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        qy5 m;
        qy5 m2;
        boolean z2;
        bk5 bk5Var;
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
        TLRPC.ChatParticipants chatParticipants;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                O0(true);
                return false;
            }
            uj5 uj5Var = this.T4;
            if (uj5Var != null) {
                uj5Var.dismiss();
                this.T4 = null;
                return false;
            }
            M0();
            if (view instanceof yk5) {
                yk5 yk5Var = (yk5) view;
                if (yk5Var.getParticipant() != this.S2.z) {
                    fn5Var = new fn5(yk5Var.getContext());
                    fn5Var.e(this.m1, yk5Var.getParticipant().a, this.S2, ug7.C1(this.t2), null, false);
                    pm pmVar = fn5Var.s;
                    if (pmVar != null) {
                        pmVar.f();
                    }
                    this.P4 = false;
                    this.M4 = yk5Var;
                    this.N4 = yk5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(fn5Var, zdf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (fn5Var != null) {
                        boolean z4 = (t5 || u5 || cm.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = fn5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ur1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new hh5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            tj5 tj5Var = new tj5(getContext(), linearLayout, linearLayout2);
                            tj5Var.setMinimumWidth(cm.M(240.0f));
                            tj5Var.setOrientation(1);
                            boolean z5 = z4;
                            int T0 = cm.T0(this.M3, 1.0f, j6c.v0(null, j6c.Tg, false), j6c.v0(null, j6c.ch, false));
                            if (linearLayout2 == null || fn5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                pk5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                tj5Var.addView(linearLayout2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                pk5Var = new pk5(this, getContext(), participant);
                                linearLayout2.addView(pk5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(cm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            tj5Var.addView(linearLayout, zdf.k(0.0f, pk5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            kd kdVar = new kd(getContext(), tj5Var);
                            kdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(kdVar, zdf.c(-2.0f, -2));
                            long C1 = ug7.C1(participant.peer);
                            pk5 pk5Var2 = pk5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof TLRPC.TL_peerUser;
                            k5 k5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (dg2.T(this.R2)) {
                                ep7 s1 = ep7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                cu6 cu6Var = (cu6) s1.v1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = cu6Var == null ? null : (TLRPC.ChannelParticipant) cu6Var.f(j2);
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
                                TLRPC.ChatFull N0 = ep7.s1(k5Var.a).N0(U0());
                                if (N0 != null && (chatParticipants = N0.participants) != null) {
                                    int size = chatParticipants.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i5);
                                        TLRPC.ChatFull chatFull = N0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            N0 = chatFull;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (fn5Var.c()) {
                                if (b1() && fn5Var.O) {
                                    str = null;
                                    y40.t(null, 2131742912, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(on6.M0(fn5Var.b.getImageReceiver().D() ? 2131743023 : 2131742760, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743025;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742935;
                                    }
                                    arrayList.add(on6.M0(i4, str3));
                                } else {
                                    arrayList.add(on6.M0(TextUtils.isEmpty(str4) ? 2131743024 : 2131742934, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131742933;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742932;
                                }
                                arrayList.add(on6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        y40.u(null, 2131742836, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    y40.u(null, 2131742877, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(on6.M0(2131742918, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                TLRPC.Peer peer = participant.peer;
                                if (peer != null) {
                                    long j3 = peer.channel_id;
                                    if (j3 != 0 && !dg2.m0(this.a, j3)) {
                                        y40.t(null, 2131742871, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            bg2 bg2Var = this.S2;
                                            if (bg2Var != null && (groupCall = bg2Var.b) != null && groupCall.creator) {
                                                y40.t(null, 2131742829, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                y40.t(null, 2131742869, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    y40.u(null, 2131742836, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    y40.u(null, 2131742876, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !dg2.m0(this.a, j4)) {
                                        y40.u(null, 2131742871, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                y40.u(null, 2131742870, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = j6c.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(j6c.v0(null, i8, false), j6c.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = j6c.eh;
                                    c8Var.d(j6c.v0(null, i9, false), j6c.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(j6c.v0(r52, j6c.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new eg((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            kdVar.addView(tj5Var, zdf.x(-2, -2, 51));
                            zj5 zj5Var = this.I1;
                            zj5Var.I0();
                            this.Q1.X = false;
                            this.L4 = fn5Var;
                            fn5Var.setAboutVisible(true);
                            this.b.invalidate();
                            zj5Var.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = ep7.s1(i10).X1(Long.valueOf(C1));
                                m = qy5.m(i11, 0, X1);
                                m2 = qy5.m(i11, 1, X1);
                                j = C1;
                                if (ep7.s1(this.a).Y1(j) == null) {
                                    ep7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = ep7.s1(i12).M0(Long.valueOf(-j));
                                m = qy5.m(i13, 0, M0);
                                m2 = qy5.m(i13, 1, M0);
                            }
                            rl5 rl5Var = this.N4;
                            boolean z7 = rl5Var != null && rl5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    xf0 avatarImageView = this.L4.getAvatarImageView();
                                    oi5 oi5Var = this.k1;
                                    oi5Var.setParentAvatarImage(avatarImageView);
                                    oi5Var.setHasActiveVideo(z7);
                                    oi5Var.M(j, true);
                                    oi5Var.setCreateThumbFromParent(true);
                                    oi5Var.H(null, m, m2, true);
                                    rl5 rl5Var2 = this.N4;
                                    if (rl5Var2 != null) {
                                        rl5Var2.h = true;
                                        rl5Var2.j(true);
                                    }
                                    if (ug7.C1(this.t2) == j && this.Z3 != null && (bk5Var = this.a4) != null && (fileLocation = bk5Var.c) != null) {
                                        oi5Var.A(bk5Var.d, qy5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, zdf.c(-2.0f, -2));
                                this.Y3 = true;
                                si5 si5Var = this.T3;
                                if (si5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - cm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -cm.m);
                                    this.a2.N().getView().draw(canvas);
                                    canvas.drawColor(lq2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -cm.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / v18.J2));
                                    si5Var.setBackground(new BitmapDrawable(createBitmap));
                                    si5Var.setAlpha(0.0f);
                                    si5Var.setVisibility(0);
                                    si5Var.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (pk5Var2 != null) {
                                    pk5Var2.invalidate();
                                }
                                n1(z8, fn5Var);
                                wk5 wk5Var = this.O4;
                                if (wk5Var != null) {
                                    wk5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            uj5 uj5Var2 = new uj5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = uj5Var2;
                            uj5Var2.e = true;
                            uj5Var2.c = (short) 220;
                            uj5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            wk5 wk5Var2 = this.O4;
                            if (wk5Var2 != null) {
                                boolean z9 = t5;
                                mi5 mi5Var = this.S3;
                                ii5 ii5Var = this.d4;
                                if (z9) {
                                    x = cm.M(32.0f) + (((int) (mi5Var.getX() + (ii5Var.getX() + wk5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (mi5Var.getY() + (ii5Var.getY() + this.O4.getY()))) - cm.M(6.0f);
                                } else {
                                    int x2 = ((int) (mi5Var.getX() + (ii5Var.getX() + wk5Var2.getX()))) - cm.M(14.0f);
                                    y = (int) ((mi5Var.getY() + (ii5Var.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((zj5Var.getX() + zj5Var.getMeasuredWidth()) + cm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = fn5Var.getY() + zj5Var.getY();
                                    measuredHeight = fn5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + zj5Var.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) zj5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(zj5Var, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, uo.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof wk5) {
                    wk5 wk5Var3 = (wk5) view;
                    if (wk5Var3.getParticipant() != this.S2.z.a) {
                        fn5Var = new fn5(wk5Var3.getContext());
                        fn5Var.e(this.m1, wk5Var3.getParticipant(), this.S2, ug7.C1(this.t2), null, false);
                        pm pmVar2 = fn5Var.s;
                        if (pmVar2 != null) {
                            pmVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = wk5Var3;
                        rl5 renderer = wk5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(fn5Var, zdf.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    fn5Var = (fn5) view;
                    this.P4 = true;
                }
                if (fn5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.e2 == null) {
            qr5 qr5Var = new qr5(8, null, getContext(), true);
            this.e2 = qr5Var;
            qr5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = dg2.W(this.R2);
            qr5 qr5Var2 = this.e2;
            if (W) {
                qr5Var2.setText(on6.M0(2131742983, null));
            } else {
                qr5Var2.setText(on6.M0(2131742865, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cm.m);
        this.e2.c(view);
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
    public final void x0(boolean z) {
        zj5 zj5Var;
        mk5 mk5Var;
        mi5 mi5Var;
        zj5 zj5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        zj5 zj5Var3;
        mi5 mi5Var2;
        boolean z3;
        ii5 ii5Var;
        ?? r0;
        ?? r8;
        bg2 bg2Var;
        boolean z4;
        cg2 cg2Var;
        cg2 cg2Var2;
        co9 J;
        hn4 hn4Var;
        rk5 rk5Var = this;
        mk5 mk5Var2 = rk5Var.H1;
        mi5 mi5Var3 = rk5Var.S3;
        if (mi5Var3 == null || (zj5Var = rk5Var.I1) == null || rk5Var.S2 == null || rk5Var.k2) {
            return;
        }
        if (mi5Var3.b) {
            mi5Var3.setVisibleParticipant(true);
        }
        long C1 = ug7.C1(rk5Var.S2.J);
        if (C1 != ug7.C1(rk5Var.t2) && rk5Var.S2.d.f(C1) != null) {
            rk5Var.t2 = rk5Var.S2.J;
        }
        int childCount = zj5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = zj5Var.getChildAt(i8);
            co9 J2 = zj5Var.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = rk5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(rk5Var.S2.f);
        } else if (mi5Var3.b) {
            arrayList3.addAll(rk5Var.S2.f);
            cg2 cg2Var3 = mi5Var3.e;
            if (cg2Var3 != null) {
                arrayList3.remove(cg2Var3);
            }
        }
        if (zj5Var.getItemAnimator() != null && !z) {
            zj5Var.setItemAnimator(null);
        } else if (zj5Var.getItemAnimator() == null && z) {
            zj5Var.setItemAnimator(rk5Var.P1);
        }
        try {
            hn4Var = new hn4((Object) mk5Var2, (byte) 8);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    mk5Var = mk5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                mk5Var = mk5Var2;
                zj5Var2 = zj5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                mi5Var = mi5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            mk5Var = mk5Var2;
            mi5Var = mi5Var3;
            zj5Var2 = zj5Var;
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
                        mi5Var = mi5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        mi5Var = mi5Var3;
                    }
                    try {
                        zj5Var2 = zj5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        rk5Var = this;
                                        mk5Var = mk5Var2;
                                        try {
                                            rk5Var.s1(mk5Var2.O, mk5Var2.x, mk5Var2.d, mk5Var2.e, mk5Var2.f, mk5Var2.h, mk5Var2.n, mk5Var2.r, mk5Var2.s, mk5Var2.w, mk5Var2.K, mk5Var2.L, mk5Var2.M, mk5Var2.N, mk5Var2.y, mk5Var2.H);
                                            mk5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            h18.a(rk5Var.k5, true).b(hn4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            pj4.g(e, z2);
                                            mk5Var.f();
                                            ArrayList arrayList4 = rk5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = rk5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(rk5Var.S2.g);
                                            ArrayList arrayList6 = rk5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = rk5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(rk5Var.S2.j);
                                            ArrayList arrayList8 = rk5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(rk5Var.S2.m);
                                            ArrayList arrayList9 = rk5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(rk5Var.S2.l);
                                            mk5 mk5Var3 = mk5Var;
                                            rk5Var.B2 = mk5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                zj5Var3 = zj5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                zj5Var2 = zj5Var3;
                                            }
                                            boolean c = mi5Var.c();
                                            mi5Var2 = mi5Var;
                                            if (mi5Var2.b) {
                                            }
                                            z3 = false;
                                            xk5 xk5Var = rk5Var.g4;
                                            ii5Var = rk5Var.d4;
                                            xk5Var.G(ii5Var, z2);
                                            if (ii5Var.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (zj5Var3.getVisibility() == 0) {
                                            }
                                            r0 = rk5Var.R3;
                                            r0.clear();
                                            r0.addAll(rk5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            bg2Var = rk5Var.S2;
                                            if (bg2Var != null) {
                                            }
                                            bg2 bg2Var2 = rk5Var.S2;
                                            if (bg2Var2 != null) {
                                            }
                                            rk5Var.q5.a(z4, z);
                                            if (z4 == rk5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        rk5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        mk5Var = mk5Var2;
                                        pj4.g(e, z2);
                                        mk5Var.f();
                                        ArrayList arrayList42 = rk5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = rk5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(rk5Var.S2.g);
                                        ArrayList arrayList62 = rk5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = rk5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(rk5Var.S2.j);
                                        ArrayList arrayList82 = rk5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(rk5Var.S2.m);
                                        ArrayList arrayList92 = rk5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(rk5Var.S2.l);
                                        mk5 mk5Var32 = mk5Var;
                                        rk5Var.B2 = mk5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            zj5Var3 = zj5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            zj5Var2 = zj5Var3;
                                        }
                                        boolean c2 = mi5Var.c();
                                        mi5Var2 = mi5Var;
                                        if (mi5Var2.b) {
                                        }
                                        z3 = false;
                                        xk5 xk5Var2 = rk5Var.g4;
                                        ii5Var = rk5Var.d4;
                                        xk5Var2.G(ii5Var, z2);
                                        if (ii5Var.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (zj5Var3.getVisibility() == 0) {
                                        }
                                        r0 = rk5Var.R3;
                                        r0.clear();
                                        r0.addAll(rk5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        bg2Var = rk5Var.S2;
                                        if (bg2Var != null) {
                                        }
                                        bg2 bg2Var22 = rk5Var.S2;
                                        if (bg2Var22 != null) {
                                        }
                                        rk5Var.q5.a(z4, z);
                                        if (z4 == rk5Var.x4) {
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
                            mk5Var = mk5Var2;
                            pj4.g(e, z2);
                            mk5Var.f();
                            ArrayList arrayList422 = rk5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = rk5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(rk5Var.S2.g);
                            ArrayList arrayList622 = rk5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = rk5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(rk5Var.S2.j);
                            ArrayList arrayList822 = rk5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(rk5Var.S2.m);
                            ArrayList arrayList922 = rk5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(rk5Var.S2.l);
                            mk5 mk5Var322 = mk5Var;
                            rk5Var.B2 = mk5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                zj5Var3 = zj5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                zj5Var2 = zj5Var3;
                            }
                            boolean c22 = mi5Var.c();
                            mi5Var2 = mi5Var;
                            if (mi5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                xk5 xk5Var22 = rk5Var.g4;
                                ii5Var = rk5Var.d4;
                                xk5Var22.G(ii5Var, z2);
                                if (ii5Var.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (zj5Var3.getVisibility() == 0) {
                                }
                                r0 = rk5Var.R3;
                                r0.clear();
                                r0.addAll(rk5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                bg2Var = rk5Var.S2;
                                if (bg2Var != null) {
                                }
                                bg2 bg2Var222 = rk5Var.S2;
                                if (bg2Var222 != null) {
                                }
                                rk5Var.q5.a(z4, z);
                                if (z4 == rk5Var.x4) {
                                }
                            }
                            z3 = false;
                            xk5 xk5Var222 = rk5Var.g4;
                            ii5Var = rk5Var.d4;
                            xk5Var222.G(ii5Var, z2);
                            if (ii5Var.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (zj5Var3.getVisibility() == 0) {
                            }
                            r0 = rk5Var.R3;
                            r0.clear();
                            r0.addAll(rk5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            bg2Var = rk5Var.S2;
                            if (bg2Var != null) {
                            }
                            bg2 bg2Var2222 = rk5Var.S2;
                            if (bg2Var2222 != null) {
                            }
                            rk5Var.q5.a(z4, z);
                            if (z4 == rk5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        zj5Var2 = zj5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        mk5Var = mk5Var2;
                        pj4.g(e, z2);
                        mk5Var.f();
                        ArrayList arrayList4222 = rk5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = rk5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(rk5Var.S2.g);
                        ArrayList arrayList6222 = rk5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = rk5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(rk5Var.S2.j);
                        ArrayList arrayList8222 = rk5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(rk5Var.S2.m);
                        ArrayList arrayList9222 = rk5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(rk5Var.S2.l);
                        mk5 mk5Var3222 = mk5Var;
                        rk5Var.B2 = mk5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            zj5Var3 = zj5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            zj5Var2 = zj5Var3;
                        }
                        boolean c222 = mi5Var.c();
                        mi5Var2 = mi5Var;
                        if (mi5Var2.b) {
                        }
                        z3 = false;
                        xk5 xk5Var2222 = rk5Var.g4;
                        ii5Var = rk5Var.d4;
                        xk5Var2222.G(ii5Var, z2);
                        if (ii5Var.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (zj5Var3.getVisibility() == 0) {
                        }
                        r0 = rk5Var.R3;
                        r0.clear();
                        r0.addAll(rk5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        bg2Var = rk5Var.S2;
                        if (bg2Var != null) {
                        }
                        bg2 bg2Var22222 = rk5Var.S2;
                        if (bg2Var22222 != null) {
                        }
                        rk5Var.q5.a(z4, z);
                        if (z4 == rk5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    mi5Var = mi5Var3;
                    zj5Var2 = zj5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                mk5Var = mk5Var2;
                arrayList = arrayList3;
                i2 = i7;
                mi5Var = mi5Var3;
                zj5Var2 = zj5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            mk5Var = mk5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            mi5Var = mi5Var3;
            zj5Var2 = zj5Var;
            pj4.g(e, z2);
            mk5Var.f();
            ArrayList arrayList42222 = rk5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = rk5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(rk5Var.S2.g);
            ArrayList arrayList62222 = rk5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = rk5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(rk5Var.S2.j);
            ArrayList arrayList82222 = rk5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(rk5Var.S2.m);
            ArrayList arrayList92222 = rk5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(rk5Var.S2.l);
            mk5 mk5Var32222 = mk5Var;
            rk5Var.B2 = mk5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                zj5Var3 = zj5Var2;
                if (i5 < i4) {
                }
                i5++;
                zj5Var2 = zj5Var3;
            }
            boolean c2222 = mi5Var.c();
            mi5Var2 = mi5Var;
            if (mi5Var2.b) {
            }
            z3 = false;
            xk5 xk5Var22222 = rk5Var.g4;
            ii5Var = rk5Var.d4;
            xk5Var22222.G(ii5Var, z2);
            if (ii5Var.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (zj5Var3.getVisibility() == 0) {
            }
            r0 = rk5Var.R3;
            r0.clear();
            r0.addAll(rk5Var.Q3);
            while (r8 < r0.size()) {
            }
            bg2Var = rk5Var.S2;
            if (bg2Var != null) {
            }
            bg2 bg2Var222222 = rk5Var.S2;
            if (bg2Var222222 != null) {
            }
            rk5Var.q5.a(z4, z);
            if (z4 == rk5Var.x4) {
            }
        }
        ArrayList arrayList422222 = rk5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            rk5Var.Q1.g1(i2, view.getTop() - zj5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = rk5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(rk5Var.S2.g);
        ArrayList arrayList622222 = rk5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = rk5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(rk5Var.S2.j);
        ArrayList arrayList822222 = rk5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(rk5Var.S2.m);
        ArrayList arrayList922222 = rk5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(rk5Var.S2.l);
        mk5 mk5Var322222 = mk5Var;
        rk5Var.B2 = mk5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            zj5Var3 = zj5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = zj5Var3.getChildAt(i5);
            if (((childAt2 instanceof fn5) || (childAt2 instanceof zk5)) && (J = zj5Var3.J(childAt2)) != null) {
                if (childAt2 instanceof fn5) {
                    ((fn5) childAt2).setDrawDivider(J.b() != mk5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((zk5) childAt2).setDrawDivider(J.b() != mk5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            zj5Var2 = zj5Var3;
        }
        boolean c22222 = mi5Var.c();
        mi5Var2 = mi5Var;
        if (mi5Var2.b && (cg2Var2 = mi5Var2.e) != null && !bg2.E(cg2Var2.a, cg2Var2.b, rk5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                rk5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                rk5Var.Q0((cg2) arrayList2.get(0));
            }
            xk5 xk5Var222222 = rk5Var.g4;
            ii5Var = rk5Var.d4;
            xk5Var222222.G(ii5Var, z2);
            if (ii5Var.getVisibility() == 0) {
                cm.Y3(ii5Var);
            }
            if (u5) {
                rk5Var.f4.I(rk5Var.e4, z2);
            }
            if (zj5Var3.getVisibility() == 0) {
                cm.Y3(zj5Var3);
            }
            r0 = rk5Var.R3;
            r0.clear();
            r0.addAll(rk5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((rl5) r0.get(r8)).j(z2);
            }
            bg2Var = rk5Var.S2;
            if (bg2Var != null && mi5Var2.b && (cg2Var = mi5Var2.e) != null) {
                bg2Var.d.f(ug7.C1(cg2Var.a.peer));
            }
            bg2 bg2Var2222222 = rk5Var.S2;
            z4 = (bg2Var2222222 != null || bg2Var2222222.f.isEmpty()) ? z3 : z2;
            rk5Var.q5.a(z4, z);
            if (z4 == rk5Var.x4) {
                rk5Var.x4 = z4;
                if (u5) {
                    rk5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        xk5 xk5Var2222222 = rk5Var.g4;
        ii5Var = rk5Var.d4;
        xk5Var2222222.G(ii5Var, z2);
        if (ii5Var.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (zj5Var3.getVisibility() == 0) {
        }
        r0 = rk5Var.R3;
        r0.clear();
        r0.addAll(rk5Var.Q3);
        while (r8 < r0.size()) {
        }
        bg2Var = rk5Var.S2;
        if (bg2Var != null) {
            bg2Var.d.f(ug7.C1(cg2Var.a.peer));
        }
        bg2 bg2Var22222222 = rk5Var.S2;
        if (bg2Var22222222 != null) {
        }
        rk5Var.q5.a(z4, z);
        if (z4 == rk5Var.x4) {
        }
    }

    public final void x1() {
        bg2 bg2Var = this.S2;
        if (bg2Var == null || bg2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        bg2 bg2Var2 = this.S2;
        togglegroupcallsettings.call = bg2Var2.h(bg2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        iu3 iu3Var = Utilities.d;
        Objects.requireNonNull(iu3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new zh2(iu3Var, (byte) 0), new nh5(this, (byte) 1));
    }

    public final void y0(yk5 yk5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (yk5Var.getRenderer() != null) {
                yk5Var.getRenderer().setPrimaryView(null);
                yk5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (yk5Var.getRenderer() == null) {
            yk5Var.setRenderer(rl5.c(this.Q3, this.S3, yk5Var, null, null, yk5Var.getParticipant(), this.S2, this));
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        bg2 bg2Var = this.S2;
        h7d h7dVar = this.t1;
        h7d h7dVar2 = this.p1;
        h7d h7dVar3 = this.r1;
        h7d h7dVar4 = this.o1;
        h7d h7dVar5 = this.q1;
        h7d h7dVar6 = this.s1;
        h7d h7dVar7 = this.u1;
        zh5 zh5Var = this.n1;
        boolean z7 = false;
        if (bg2Var == null || bg2Var.k()) {
            zh5Var.c(h7dVar7, this.N2 > 0.1f, z);
            zh5Var.c(h7dVar6, this.N2 > 0.1f, z);
            zh5Var.c(h7dVar3, this.N2 > 0.1f, z);
            zh5Var.c(h7dVar5, false, z);
            zh5Var.c(h7dVar4, false, z);
            zh5Var.c(h7dVar2, false, z);
            zh5Var.c(h7dVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            TLRPC.GroupCall groupCall = this.S2.b;
            z2 = groupCall != null && groupCall.messages_enabled;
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
        zh5Var.c(h7dVar7, true, z);
        zh5Var.c(h7dVar6, true, z);
        zh5Var.c(h7dVar5, z4, z);
        zh5Var.c(h7dVar4, z7, z);
        zh5Var.c(h7dVar3, z3, z);
        zh5Var.c(h7dVar2, z5, z);
        zh5Var.c(h7dVar, z2, z);
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }

    public final void z1() {
        bg2 bg2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        bg2 bg2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (bg2Var2 == null || bg2Var2.k()) {
            this.b3.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.S2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        k5 k5Var = this.m1;
        TLRPC.Chat M0 = ep7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.R2 = M0;
        }
        boolean y = dg2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!dg2.T(this.R2) || ((chat2 = this.R2) != null && chat2.megagroup)) && (dg2.t0(this.R2) || dg2.y(3, this.R2))) || (dg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && dg2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        bg2 bg2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (bg2Var3 == null || (groupCall2 = bg2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(ug7.C1(this.t2));
        bg2 bg2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (bg2Var4 == null || bg2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(hwa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(on6.M0(hwa.E0 ? 2131742798 : 2131742799, null));
        bg2 bg2Var5 = this.S2;
        int i = (bg2Var5 == null || bg2Var5.k() || !DictationAsr.Q()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = rk6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(on6.M0(a ? 2131744834 : 2131744835, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (!this.S2.c() || this.S2.k()) {
                c8Var9.setVisibility(8);
            } else {
                c8Var9.setVisibility(0);
            }
            t7Var2.setVisibility(8);
            boolean z = this.S2.w;
            nk5 nk5Var = this.V2;
            nk5Var.f = z;
            nk5Var.d = 1.0f;
            nk5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            gh5 gh5Var = this.w3;
            if (z2) {
                if (gh5Var == null) {
                    gh5 gh5Var2 = new gh5(this, (byte) 6);
                    this.w3 = gh5Var2;
                    cm.g3(gh5Var2, 1000L);
                }
                c8Var8.setText(on6.M0(2131742841, null));
            } else {
                if (gh5Var != null) {
                    cm.r(gh5Var);
                    this.w3 = null;
                }
                c8Var8.setText(on6.M0(2131742866, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(on6.M0(2131742954, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(on6.M0(2131742952, null), R.drawable.msg_screencast_off, null);
            }
            D1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(on6.M0(2131742952, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(on6.M0(2131742952, null));
            } else {
                c8Var9.k(on6.M0(2131742954, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(on6.M0(2131742954, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.l3;
        if (B02 && this.S2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.Q(4, (b1() && ((bg2Var = this.S2) == null || (groupCall = bg2Var.b) == null || !groupCall.creator)) ? false : true);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.c2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || d1() || this.t2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long C1 = ug7.C1(this.t2);
            boolean D = gl3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? ep7.s1(i2).X1(Long.valueOf(C1)) : ep7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 == null || dg2.W(chat3) || !d1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cm.M(96.0f)) {
            layoutParams.rightMargin = cm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cm.M(48.0f) << 1);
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

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}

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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pl5 extends d01 implements a38, VoIPService.StateListener, ag4 {
    public static pl5 r5;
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
    public vl9 C1;
    public final qj9 C2;
    public final ol5[] C3;
    public final hj5 C4;
    public final wk5 D1;
    public final qj9 D2;
    public float D3;
    public boolean D4;
    public final ip E1;
    public boolean E2;
    public ol5 E3;
    public boolean E4;
    public final dj5 F1;
    public final dn0 F2;
    public ol5 F3;
    public RenderNode F4;
    public final ik5 G1;
    public final dn0 G2;
    public long G3;
    public float G4;
    public final kl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final yk5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final dk5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final yj5 K4;
    public final bk5 L1;
    public final Matrix L2;
    public int L3;
    public do5 L4;
    public final i5b M1;
    public final Paint M2;
    public float M3;
    public wl5 M4;
    public final xk5 N1;
    public float N2;
    public int N3;
    public pm5 N4;
    public final i5b O1;
    public float O2;
    public boolean O3;
    public ul5 O4;
    public final fl5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final em4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public wg2 S2;
    public final kj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final qj5 T3;
    public tk5 T4;
    public final jm5 U1;
    public final String U2;
    public final ek5 U3;
    public int U4;
    public final int V1;
    public final ll5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final bj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final ej5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public e06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public al5 a4;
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
    public final gj5 d4;
    public int d5;
    public os5 e2;
    public final c8 e3;
    public final oo9 e4;
    public int e5;
    public os5 f2;
    public final c8 f3;
    public final wn5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final vl5 g4;
    public int g5;
    public dl5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final vl6 i3;
    public final dh1 i4;
    public int i5;
    public qk5 j2;
    public final xl6 j3;
    public boolean j4;
    public int j5;
    public final mj5 k1;
    public boolean k2;
    public final ul6 k3;
    public final ArrayList k4;
    public final uk5 k5;
    public final ri5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ei5 m4;
    public Integer m5;
    public final xi5 n1;
    public boolean n2;
    public final c8 n3;
    public final cj5 n4;
    public final bp0 n5;
    public final ate o1;
    public final RectF o2;
    public final c8 o3;
    public final xt3 o4;
    public final bp0 o5;
    public final ate p1;
    public boolean p2;
    public final c8 p3;
    public final ei5 p4;
    public final bg4 p5;
    public final ate q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final bp0 q5;
    public final ate r1;
    public float r2;
    public final c8 r3;
    public final oj5 r4;
    public final ate s1;
    public gk5 s2;
    public final c8 s3;
    public final lj5 s4;
    public final ate t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final ate u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final yi5 v1;
    public final Paint v2;
    public final eaf v3;
    public final qj9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ei5 w3;
    public byte w4;
    public final xj5 x1;
    public final ArrayList x2;
    public up5 x3;
    public boolean x4;
    public final wj5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final uj5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public pl5(final LaunchActivity launchActivity, k5 k5Var, wg2 wg2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((krd) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final pl5 pl5Var;
        int i2;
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
        this.v3 = new eaf(new ei5(this, (byte) 4));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new ol5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new dh1();
        this.k4 = new ArrayList();
        this.m4 = new ei5(this, b);
        this.n4 = new cj5(this);
        this.o4 = new xt3((byte) 11);
        this.p4 = new ei5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new uk5(this);
        d93 d93Var = d93.f;
        this.n5 = new bp0(2, this, d93Var, 350L);
        this.o5 = new bp0(3, this, d93Var, 220L, true);
        this.p5 = new bg4(4, this, d93Var, 350L);
        this.q5 = new bp0(5, this, d93Var, 350L);
        an.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = wg2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new ta3();
        this.R0 = true;
        this.S0 = true;
        this.V1 = kq7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new nj5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new yj5(this);
        setOnDismissListener(new ji5(this, b));
        this.r0 = (byte) 75;
        kl5 kl5Var = new kl5(this, launchActivity);
        this.H1 = kl5Var;
        ol2 ol2Var = new ol2(true);
        int i3 = ord.Zg;
        ol2Var.b(ord.t0(i3));
        ol2Var.d();
        ik5 ik5Var = new ik5(this, launchActivity, ol2Var);
        this.G1 = ik5Var;
        ik5Var.setSubtitle("");
        ik5Var.getSubtitleTextView().setVisibility(0);
        ik5Var.w();
        ik5Var.getAdditionalSubtitleTextView().setPadding(an.M(24.0f), 0, 0, 0);
        an.V3(1.0f, ik5Var.getAdditionalSubtitleTextView(), this.l4, false);
        ik5Var.getAdditionalSubtitleTextView().setTextColor(ord.t0(i3));
        int i4 = ord.Ug;
        qsd.l(ik5Var, 6, i4, null);
        ik5Var.setBackButtonImage(R.drawable.ic_ab_back);
        ik5Var.setOccupyStatusBar(false);
        ik5Var.setAllowOverlayTitle(false);
        int i5 = ord.Qg;
        qsd.l(ik5Var, 1, i5, null);
        qsd.l(ik5Var, 3, ord.t8, null);
        qsd.c(ik5Var, i5);
        qsd.l(ik5Var, 6, i4, null);
        ik5Var.setActionBarMenuOnItemClick(new rk5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i5;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i5;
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
        VoIPService.audioLevelsCallback = new fi5(this, (byte) 2);
        k5Var.c().b(this, e38.x2);
        k5Var.c().b(this, e38.O0);
        k5Var.c().b(this, e38.V);
        k5Var.c().b(this, e38.w1);
        k5Var.c().b(this, e38.C2);
        k5Var.c().b(this, e38.G0);
        k5Var.c().b(this, e38.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, e38.A2);
        k5Var.c().b(this, e38.z2);
        k5Var.c().b(this, e38.Y3);
        e38.e().b(this, e38.W4);
        e38.e().b(this, e38.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        qj9 qj9Var = new qj9(R.raw.voip_filled, an.M(46.0f), an.M(46.0f), true, null);
        this.C2 = qj9Var;
        this.D2 = new qj9(R.raw.hand_2, an.M(46.0f), an.M(46.0f), true, null);
        wk5 wk5Var = new wk5(this, launchActivity);
        this.D1 = wk5Var;
        this.b = wk5Var;
        wk5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.setPadding(i6, 0, i6, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            i5b i5bVar = new i5b(launchActivity);
            this.M1 = i5bVar;
            i5bVar.setGravity(17);
            i5bVar.setTextColor(-1);
            i5bVar.setTypeface(an.o());
            i5bVar.setTextSize(18);
            i5bVar.k(qo6.L0(2131742880));
            this.b.addView(i5bVar, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            xk5 xk5Var = new xk5(this, launchActivity);
            this.N1 = xk5Var;
            xk5Var.setGravity(17);
            xk5Var.setTextColor(-1);
            xk5Var.setTypeface(an.o());
            xk5Var.setTextSize(60);
            this.b.addView(xk5Var, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            i5b i5bVar2 = new i5b(launchActivity);
            this.O1 = i5bVar2;
            i5bVar2.setGravity(17);
            i5bVar2.setTextColor(-1);
            i5bVar2.setTypeface(an.o());
            i5bVar2.setTextSize(18);
            this.b.addView(i5bVar2, tzg.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        yk5 yk5Var = new yk5(this, launchActivity);
        this.I1 = yk5Var;
        yk5Var.setClipToPadding(false);
        yk5Var.setClipChildren(false);
        fl5 fl5Var = new fl5(this);
        this.P1 = fl5Var;
        fl5Var.o = d93Var;
        fl5Var.d = (short) 350;
        fl5Var.c = (short) 350;
        fl5Var.e = (short) 350;
        fl5Var.C = false;
        yk5Var.setItemAnimator(fl5Var);
        yk5Var.setOnScrollListener(new zk5(this));
        yk5Var.setVerticalScrollBarEnabled(false);
        getContext();
        em4 em4Var = new em4(t5 ? 6 : 2, yk5Var);
        this.Q1 = em4Var;
        yk5Var.setLayoutManager(em4Var);
        ri5 ri5Var = new ri5(this);
        this.l1 = ri5Var;
        em4Var.O = ri5Var;
        yk5Var.i(new si5(this));
        em4Var.W = false;
        this.b.addView(yk5Var, tzg.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        yk5Var.setAdapter(kl5Var);
        yk5Var.setTopBottomSelectorRadius(13);
        qsd.I(ord.Ng, yk5Var);
        yk5Var.setOnItemClickListener(new wy2((Object) this, (Object) launchActivity, (Object) wg2Var, (byte) 13));
        yk5Var.setOnItemLongClickListener(new fi5(this, (byte) 3));
        oo9 oo9Var = new oo9(launchActivity);
        this.e4 = oo9Var;
        this.b.addView(oo9Var, tzg.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        wn5 wn5Var = new wn5(wg2Var, this.a, this);
        this.f4 = wn5Var;
        oo9Var.setAdapter(wn5Var);
        rh5 rh5Var = new rh5(6, false);
        oo9Var.setLayoutManager(rh5Var);
        rh5Var.O = new ui5(this);
        final byte b2 = 1;
        oo9Var.setOnItemClickListener(new co9(this) { // from class: di5
            public final /* synthetic */ pl5 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i7, View view) {
                byte b3 = b2;
                pl5 pl5Var2 = this.b;
                switch (b3) {
                    case 0:
                        ul5 ul5Var = (ul5) view;
                        if (ul5Var.getVideoParticipant() != null) {
                            pl5Var2.R0(ul5Var.getVideoParticipant());
                            break;
                        } else {
                            pl5Var2.R0(new xg2(ul5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        wl5 wl5Var = (wl5) view;
                        if (wl5Var.getParticipant() != null) {
                            pl5Var2.R0(wl5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.o = d93Var;
        lh3Var.d = (short) 350;
        lh3Var.c = (short) 350;
        lh3Var.e = (short) 350;
        oo9Var.setItemAnimator(new vi5(this));
        oo9Var.setOnScrollListener(new wi5(this));
        wn5Var.H(oo9Var, false, false);
        oo9Var.setVisibility(8);
        xi5 xi5Var = new xi5(this, launchActivity);
        this.n1 = xi5Var;
        int t0 = ord.t0(ord.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, an.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        dn0 dn0Var = new dn0(9);
        this.F2 = dn0Var;
        dn0 dn0Var2 = new dn0(12);
        this.G2 = dn0Var2;
        dn0Var.a = an.M(62.0f) * 0.45454547f;
        dn0Var.b = an.M(72.0f) * 0.45454547f;
        dn0Var.b();
        dn0Var2.a = an.M(65.0f) * 0.45454547f;
        dn0Var2.b = an.M(75.0f) * 0.45454547f;
        dn0Var2.b();
        int i7 = ord.rh;
        dn0Var.d.setColor(gr2.p(ord.t0(i7), 38));
        dn0Var2.d.setColor(gr2.p(ord.t0(i7), 76));
        ate ateVar = new ate(launchActivity, 50.0f);
        this.r1 = ateVar;
        ateVar.setCheckable(true);
        ateVar.setTextSize(12);
        xi5Var.a(ateVar);
        ateVar.setOnClickListener(new ci5(this, (byte) 6));
        ate ateVar2 = new ate(launchActivity, 50.0f);
        this.q1 = ateVar2;
        ateVar2.setCheckable(true);
        ateVar2.setTextSize(12);
        ateVar2.d(false, false);
        ateVar2.setCrossOffset(-an.O(3.5f));
        ateVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, qo6.L0(2131742934), false, false);
        ate ateVar3 = new ate(launchActivity, 50.0f);
        this.o1 = ateVar3;
        ateVar3.setCheckable(true);
        ateVar3.setTextSize(12);
        ateVar3.d(false, false);
        tj9 tj9Var = new tj9(launchActivity);
        ateVar3.addView(tj9Var, tzg.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        qj9 qj9Var2 = new qj9(R.raw.camera_flip, an.M(24.0f), an.M(24.0f), true, null);
        this.v4 = qj9Var2;
        tj9Var.setAnimation(qj9Var2);
        ateVar3.setOnClickListener(new ci5(this, (byte) 9));
        xi5Var.a(ateVar3);
        ate ateVar4 = new ate(launchActivity, 50.0f);
        this.p1 = ateVar4;
        ateVar4.setCheckable(true);
        ateVar4.setTextSize(12);
        ateVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        ateVar4.addView(imageView, tzg.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        ateVar4.setOnClickListener(new ci5(this, (byte) 10));
        xi5Var.a(ateVar4);
        xi5Var.a(ateVar2);
        ate ateVar5 = new ate(launchActivity, 50.0f);
        this.s1 = ateVar5;
        ateVar5.setTextSize(12);
        ateVar5.c(R.drawable.calls_decline, -1, ord.t0(ord.mh), 0.3f, false, qo6.L0(2131742809), false, false);
        final byte b3 = 1;
        ateVar5.setOnClickListener(new View.OnClickListener(this) { // from class: ii5
            public final /* synthetic */ pl5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                pl5 pl5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = pl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            pl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, e38.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                pl5Var2.H1(true, false);
                                pl5Var2.G1(false);
                                pl5Var2.S2.B();
                                pl5Var2.z0(true);
                                pl5Var2.n1.requestLayout();
                                break;
                            } else {
                                pl5Var2.b2[0].d(1, false);
                                if (pl5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    gk5 gk5Var = new gk5(pl5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    pl5Var2.s2 = gk5Var;
                                    gk5Var.setBottomPadding(pl5Var2.b.getPaddingBottom());
                                    pl5Var2.c.addView(pl5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        kj5 kj5Var = pl5Var2.S3;
                        u04 u04Var = kj5Var.l0;
                        if (kj5Var.k0) {
                            an.r(u04Var);
                        }
                        an.i3(u04Var, 3000L);
                        kj5Var.k0 = true;
                        wg2 wg2Var2 = pl5Var2.S2;
                        if (wg2Var2 != null && !wg2Var2.k()) {
                            pl5Var2.A1();
                            pl5.h1(launchActivity3, new ei5(pl5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            pl5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        ate ateVar6 = new ate(launchActivity, 50.0f);
        this.t1 = ateVar6;
        ateVar6.setCheckable(true);
        ateVar6.b(true, false);
        ateVar6.setTextSize(12);
        ateVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, qo6.L0(2131742739), false, false);
        yi5 yi5Var = new yi5(this, launchActivity);
        this.v1 = yi5Var;
        yi5Var.setAnimation(qj9Var);
        yi5Var.setScaleType(ImageView.ScaleType.CENTER);
        ate ateVar7 = new ate(launchActivity, 50.0f);
        this.u1 = ateVar7;
        ateVar7.setDrawBackground(false);
        ateVar7.setTextSize(12);
        ateVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        ateVar7.addView(yi5Var, tzg.e(50, 50, 49));
        xi5Var.a(ateVar7);
        ateVar7.setOnClickListener(new aj5(this));
        xi5Var.a(ateVar6);
        xi5Var.a(ateVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(an.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(ord.t0(ord.xh));
        ik5Var.setAlpha(0.0f);
        ik5Var.getBackButton().setScaleX(0.9f);
        ik5Var.getBackButton().setScaleY(0.9f);
        ik5Var.getBackButton().setTranslationX(-an.M(14.0f));
        ik5Var.getTitleTextView().setTranslationY(an.M(23.0f));
        ik5Var.getSubtitleTextView().setTranslationY(an.M(20.0f));
        ik5Var.getAdditionalSubtitleTextView().setTranslationY(an.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, ord.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(qo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new fi5(this, (byte) 5));
        int i8 = ord.Rg;
        qsd.Q(t7Var, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var.setOnClickListener(new ci5(this, (byte) 11));
        t7Var.O(ord.t0(i), false);
        t7Var.O(ord.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, ord.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(qo6.L0(2131754803));
        qsd.Q(t7Var2, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var2.setOnClickListener(new ci5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, ord.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(qo6.L0(2131754803));
        qsd.Q(t7Var3, ord.c0(ord.t0(i8), 6), null, qsd.M(i8));
        t7Var3.setOnClickListener(new ci5(this, b));
        bj5 bj5Var = new bj5(this, launchActivity, launchActivity);
        this.W2 = bj5Var;
        dj5 dj5Var = new dj5(launchActivity);
        this.F1 = dj5Var;
        dj5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        ej5 ej5Var = new ej5(this, getContext());
        this.X2 = ej5Var;
        qsd.X(ej5Var, i, this.K0);
        ej5Var.setTextSize(1, 11.0f);
        ej5Var.setText(qo6.L0(2131742919));
        ej5Var.setMaxLines(1);
        ej5Var.setGravity(17);
        ej5Var.setTypeface(an.o());
        ej5Var.setPadding(an.M(8.0f), an.M(0.0f), an.M(8.0f), an.M(0.0f));
        if (!e1()) {
            ej5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(bj5Var, tzg.l(1.0f, 0, -2));
        linearLayout.addView(ej5Var, tzg.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(dj5Var, tzg.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, tzg.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(ik5Var, tzg.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, tzg.o(48, 48));
        linearLayout2.addView(t7Var2, tzg.o(48, 48));
        linearLayout2.addView(t7Var, tzg.o(48, 48));
        this.b.addView(linearLayout2, tzg.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        qsd.h(ord.P5, null, view);
        this.b.addView(view, tzg.c(1.0f, -1));
        for (int i9 = 0; i9 < 2; i9++) {
            this.b2[i9] = new fj5(this, launchActivity);
            this.b2[i9].setAdditionalTranslationY(an.M(10.0f));
            this.b2[i9].setTranslationZ(an.M(5.0f));
            this.b.addView(this.b2[i9], tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(l5Var, an.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i10 = ord.Ng;
        qsd.Q(l5Var, ord.W(ord.t0(i10), 6, 6), null, qsd.M(i10));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, qo6.L0(2131742846), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, qo6.L0(2131742799), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i11 = ord.fh;
        d.setCheckColor(i11);
        d.d(ord.t0(i11), ord.t0(i11));
        d2.setCheckColor(i11);
        d2.d(ord.t0(i11), ord.t0(i11));
        Paint paint3 = new Paint(1);
        paint3.setColor(ord.t0(ord.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(an.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, qo6.L0(2131742844), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, qo6.L0(2131742727), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        vl6 vl6Var = new vl6(ul6.a());
        this.i3 = vl6Var;
        c8 f3 = this.a3.f(vl6Var, qo6.L0(2131744765), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(qo6.L0(ul6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(ord.c0(ord.t0(i10), 1));
        int i12 = (qo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = qo6.a0;
        rightIcon.setLayoutParams(tzg.d(40, 40.0f, i12, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(gr2.f(0.3f, ord.t0(ord.Pg), -16777216));
        boolean z3 = qo6.a0;
        FrameLayout.LayoutParams d3 = tzg.d(-1, 28.0f, i12, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i13 = 0; i13 < 2; i13++) {
            View view3 = viewArr[i13];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = qo6.a0 ? an.M(60.0f) : 0;
                layoutParams.rightMargin = qo6.a0 ? 0 : an.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(qo6.L0(2131744736));
        this.h3.getRightIcon().setOnClickListener(new ci5(this, (byte) 1));
        TextView b4 = this.a3.b(gr2.f(0.3f, ord.t0(ord.Pg), -16777216));
        this.u3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, qo6.L0(yg2.W(this.R2) ? 2131742930 : 2131742829), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, qo6.L0(2131742830), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        c8 e = this.a3.e(3, R.drawable.msg_link, qo6.L0(2131742782));
        this.d3 = e;
        ll5 ll5Var = new ll5();
        this.V2 = ll5Var;
        c8 e2 = this.a3.e(9, R.drawable.msg_screencast, qo6.L0(2131742881));
        this.n3 = e2;
        c8 f6 = this.a3.f(ll5Var, qo6.L0(2131742793), 5, true, 0);
        this.m3 = f6;
        ll5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, qo6.L0(2131742929));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, qo6.L0(2131742931));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, R.drawable.msg_cancel, qo6.L0(c1() ? 2131742824 : yg2.W(this.R2) ? 2131742926 : 2131742825));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(ord.t0(ord.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i14 = ord.Qg;
        e3.d(ord.t0(i14), ord.t0(i14));
        e4.d(ord.t0(i14), ord.t0(i14));
        this.f3.d(ord.t0(i14), ord.t0(i14));
        this.g3.d(ord.t0(i14), ord.t0(i14));
        v1(this.h3, ord.t0(i14));
        int i15 = ord.eh;
        e5.d(ord.t0(i15), ord.t0(i15));
        e.d(ord.t0(i14), ord.t0(i14));
        f4.d(ord.t0(i14), ord.t0(i14));
        f5.d(ord.t0(i14), ord.t0(i14));
        f6.d(ord.t0(i14), ord.t0(i14));
        e2.d(ord.t0(i14), ord.t0(i14));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new dl5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new ci5(this, (byte) 2));
        gj5 gj5Var = new gj5(this, launchActivity);
        this.d4 = gj5Var;
        hj5 hj5Var = new hj5(this);
        this.C4 = hj5Var;
        final byte b5 = 0;
        gj5Var.setClipToPadding(false);
        hj5Var.C = false;
        hj5Var.o = d93.f;
        hj5Var.d = (short) 350;
        hj5Var.c = (short) 350;
        hj5Var.e = (short) 350;
        gj5Var.setItemAnimator(hj5Var);
        gj5Var.setOnScrollListener(new ij5(this));
        gj5Var.setClipChildren(false);
        xh6 xh6Var = new xh6();
        xh6Var.i1(0);
        gj5Var.setLayoutManager(xh6Var);
        vl5 vl5Var = new vl5(wg2Var, this.a, this);
        this.g4 = vl5Var;
        gj5Var.setAdapter(vl5Var);
        vl5Var.F(gj5Var, false);
        gj5Var.setOnItemClickListener(new co9(this) { // from class: di5
            public final /* synthetic */ pl5 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i72, View view4) {
                byte b32 = b5;
                pl5 pl5Var2 = this.b;
                switch (b32) {
                    case 0:
                        ul5 ul5Var = (ul5) view4;
                        if (ul5Var.getVideoParticipant() != null) {
                            pl5Var2.R0(ul5Var.getVideoParticipant());
                            break;
                        } else {
                            pl5Var2.R0(new xg2(ul5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        wl5 wl5Var = (wl5) view4;
                        if (wl5Var.getParticipant() != null) {
                            pl5Var2.R0(wl5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        gj5Var.setOnItemLongClickListener(new fi5(this, b5));
        gj5Var.setVisibility(8);
        gj5Var.i(new jj5());
        kj5 kj5Var = new kj5(this, launchActivity, this.I1, gj5Var, this.Q3, this.S2, this);
        this.S3 = kj5Var;
        kj5Var.setClipChildren(false);
        vl5Var.E(this.Q3, kj5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, kj5Var);
        }
        lj5 lj5Var = new lj5(this, launchActivity);
        this.s4 = lj5Var;
        mj5 mj5Var = new mj5(this, launchActivity, this.G1, this.I1, lj5Var);
        this.k1 = mj5Var;
        mj5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        mj5Var.setInvalidateWithParent(true);
        lj5Var.setProfileGalleryView(mj5Var);
        oj5 oj5Var = new oj5(this, launchActivity);
        this.r4 = oj5Var;
        oj5Var.setVisibility(8);
        mj5Var.setVisibility(0);
        mj5Var.b(new pj5(this));
        qj5 qj5Var = new qj5(this, launchActivity);
        this.T3 = qj5Var;
        this.b.addView(kj5Var);
        kj5Var.addView(gj5Var, tzg.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, tzg.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, tzg.e(-1, 0, 83));
        jm5 jm5Var = new jm5(launchActivity);
        this.U1 = jm5Var;
        jm5Var.setDelegate(new rj5(this));
        jm5Var.setClickCellDelegate(new sj5(this));
        wg2 wg2Var2 = this.S2;
        if (wg2Var2 != null) {
            jm5Var.J0(this.m1.a, wg2Var2.h(false));
        }
        this.b.addView(jm5Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xl6 xl6Var = new xl6(launchActivity);
        this.j3 = xl6Var;
        xl6Var.setOnContentHeightChanged(new ei5(this, (byte) 1));
        this.b.addView(xl6Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new ul6(new tj5(this));
        ip ipVar = new ip(launchActivity, false, true, true);
        this.E1 = ipVar;
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(-1);
        ipVar.b(0.4f, 320L, d93.h);
        ipVar.setTypeface(an.o());
        this.b.addView(this.n1);
        uj5 uj5Var = new uj5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = uj5Var;
        uj5Var.N = true;
        uj5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        uj5Var.getEditText().setLinkTextColor(-11683585);
        uj5Var.setHint(qo6.L0(2131743377));
        uj5Var.getEditText().addTextChangedListener(new vj5(this));
        uj5Var.v();
        wj5 wj5Var = new wj5(this, launchActivity);
        this.y1 = wj5Var;
        this.b.addView(wj5Var, tzg.c(-1.0f, -1));
        xj5 xj5Var = new xj5(launchActivity);
        this.x1 = xj5Var;
        xj5Var.addView(uj5Var, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        xj5Var.addView(ipVar, tzg.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        ipVar.setTranslationY(-an.M(20.0f));
        this.b.addView(xj5Var, tzg.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i16 = ord.c6;
        qsd.R(imageView2, ord.d0(O(i16), 1, -1), null, qsd.M(i16), this.K0);
        int i17 = ord.Z6;
        krd krdVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView2, i17, krdVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new ci5(this, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        qsd.R(imageView3, ord.d0(O(i16), 1, -1), null, qsd.M(i16), this.K0);
        qsd.s(imageView3, ord.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new ci5(this, (byte) 4));
        xj5Var.addView(imageView2, tzg.e(48, 48, 85));
        xj5Var.addView(imageView3, tzg.e(48, 48, 85));
        this.b.addView(qj5Var);
        oj5Var.addView(mj5Var, tzg.c(-1.0f, -1));
        oj5Var.addView(lj5Var, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(oj5Var, tzg.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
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
            if (yg2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, tzg.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            c68 c68Var = new c68(launchActivity);
            c68Var.setTextColor(-1);
            c68Var.setSelectorColor(-9598483);
            c68Var.setTextOffset(an.M(10.0f));
            c68Var.setItemCount(5);
            zj5 zj5Var = new zj5(launchActivity);
            zj5Var.setItemCount(5);
            zj5Var.setTextColor(-1);
            zj5Var.setSelectorColor(-9598483);
            zj5Var.setTextOffset(-an.M(10.0f));
            ak5 ak5Var = new ak5(launchActivity);
            ak5Var.setItemCount(5);
            ak5Var.setTextColor(-1);
            ak5Var.setSelectorColor(-9598483);
            ak5Var.setTextOffset(-an.M(34.0f));
            bk5 bk5Var = new bk5(launchActivity);
            this.L1 = bk5Var;
            bk5Var.setLines(1);
            bk5Var.setSingleLine(true);
            bk5Var.setEllipsize(TextUtils.TruncateAt.END);
            bk5Var.setGravity(17);
            bk5Var.setTextColor(-1);
            bk5Var.setTypeface(an.o());
            bk5Var.setTextSize(1, 14.0f);
            this.b.addView(bk5Var, tzg.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            bk5Var.setOnClickListener(new gi5(this, c68Var, zj5Var, ak5Var, chat, k5Var, inputPeer2, (byte) 0));
            dk5 dk5Var = new dk5(launchActivity2, c68Var, zj5Var, ak5Var);
            this.J1 = dk5Var;
            dk5Var.setWeightSum(1.0f);
            dk5Var.setOrientation(0);
            this.b.addView(dk5Var, tzg.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i18 = calendar.get(1);
            int i19 = calendar.get(6);
            dk5Var.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
            c68Var.setMinValue(0);
            c68Var.setMaxValue(365);
            c68Var.setWrapSelectorWheel(false);
            c68Var.setFormatter(new lp0(currentTimeMillis, calendar, i18, (byte) 1));
            mv mvVar = new mv((Object) this, (Object) c68Var, (Object) zj5Var, (Object) ak5Var, (byte) 12);
            pl5Var = this;
            c68Var.setOnValueChangedListener(mvVar);
            zj5Var.setMinValue(0);
            zj5Var.setMaxValue(23);
            dk5Var.addView(zj5Var, tzg.l(0.2f, 0, e38.s4));
            zj5Var.setFormatter(new ye5((byte) 4));
            zj5Var.setOnValueChangedListener(mvVar);
            ak5Var.setMinValue(0);
            ak5Var.setMaxValue(59);
            ak5Var.setValue(0);
            ak5Var.setFormatter(new ye5((byte) 5));
            dk5Var.addView(ak5Var, tzg.l(0.3f, 0, e38.s4));
            ak5Var.setOnValueChangedListener(mvVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i20 = calendar.get(6);
            int i21 = calendar.get(12);
            int i22 = calendar.get(11);
            c68Var.setValue(i19 != i20 ? 1 : 0);
            ak5Var.setValue(i21);
            zj5Var.setValue(i22);
            i2 = -1;
            dl.g(bk5Var, textView, 0L, 604800L, 2, c68Var, zj5Var, ak5Var);
        } else {
            launchActivity2 = launchActivity;
            pl5Var = this;
            i2 = -1;
        }
        ek5 ek5Var = new ek5(pl5Var, (ViewGroup) pl5Var.getWindow().getDecorView(), pl5Var.b);
        pl5Var.U3 = ek5Var;
        ek5Var.E = new fk5(pl5Var);
        mj5Var.setPinchToZoomHelper(ek5Var);
        final byte b6 = 0;
        pl5Var.q1.setOnClickListener(new View.OnClickListener(pl5Var) { // from class: ii5
            public final /* synthetic */ pl5 b;

            {
                this.b = pl5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                pl5 pl5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = pl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            pl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, e38.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                pl5Var2.H1(true, false);
                                pl5Var2.G1(false);
                                pl5Var2.S2.B();
                                pl5Var2.z0(true);
                                pl5Var2.n1.requestLayout();
                                break;
                            } else {
                                pl5Var2.b2[0].d(1, false);
                                if (pl5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    gk5 gk5Var = new gk5(pl5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    pl5Var2.s2 = gk5Var;
                                    gk5Var.setBottomPadding(pl5Var2.b.getPaddingBottom());
                                    pl5Var2.c.addView(pl5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        kj5 kj5Var2 = pl5Var2.S3;
                        u04 u04Var = kj5Var2.l0;
                        if (kj5Var2.k0) {
                            an.r(u04Var);
                        }
                        an.i3(u04Var, 3000L);
                        kj5Var2.k0 = true;
                        wg2 wg2Var22 = pl5Var2.S2;
                        if (wg2Var22 != null && !wg2Var22.k()) {
                            pl5Var2.A1();
                            pl5.h1(launchActivity3, new ei5(pl5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            pl5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        pl5Var.F1(false);
        pl5Var.A1();
        pl5Var.G1(false);
        pl5Var.H1(false, false);
        pl5Var.q1(0.0f);
        pl5Var.I1();
        pl5Var.b.addView(new FrameLayout(launchActivity2), tzg.e(i2, e38.d3, 87));
        pl5Var.t1.setOnClickListener(new ci5(pl5Var, (byte) 5));
        pl5Var.F0();
        m6h.a(pl5Var.q1);
        m6h.a(pl5Var.r1);
        m6h.a(pl5Var.o1);
        m6h.a(pl5Var.p1);
        m6h.a(pl5Var.u1);
        m6h.a(pl5Var.s1);
        m6h.a(pl5Var.t1);
        ViewGroup viewGroup2 = pl5Var.b;
        fi5 fi5Var = new fi5(pl5Var, (byte) 1);
        WeakHashMap weakHashMap = sne.a;
        kne.i(viewGroup2, fi5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        pl5 pl5Var;
        TLRPC.GroupCall groupCall;
        wg2 wg2Var;
        if (r5 == null && y8a.T0 == null) {
            if (inputPeer != null) {
                wg2 i1 = kq7.w1(k5Var.a).i1(chat.id, false, null);
                if (i1 != null && (groupCall = i1.b) != null && groupCall.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                pl5 pl5Var2 = new pl5(launchActivity2, k5Var, i1, chat, inputPeer, z, str);
                r5 = pl5Var2;
                pl5Var = pl5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (wg2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = wg2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !wg2Var.k()) {
                    if (y8a.T0 != null || launchActivity == null) {
                        return;
                    }
                    y8a y8aVar = new y8a(launchActivity, k5Var, wg2Var, kq7.w1(k5Var.a).O0(Long.valueOf(wg2Var.c)));
                    y8a.T0 = y8aVar;
                    y8aVar.show();
                    return;
                }
                TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(wg2Var.c));
                wg2Var.b(true);
                pl5Var = new pl5(launchActivity, k5Var, wg2Var, O0, null, z, str);
                r5 = pl5Var;
                launchActivity2 = launchActivity;
            }
            pl5Var.a2 = launchActivity2;
            an.h3(new xt3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return qo6.M0(2131742944, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? qo6.M0(2131742945, null) : qo6.M0(2131742946, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? qo6.M0(2131742948, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? qo6.M0(2131742943, null) : qo6.a0(null, null, 2131742942, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? qo6.M0(2131742940, null) : qo6.M0(2131742941, null) : qo6.M0(2131742939, null);
    }

    public static String X0() {
        return i44.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            wg2 wg2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !yg2.w(14, chat)) {
                m1(wg2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            df dfVar = alertDialog$Builder.a;
            if (isConference) {
                dfVar.V = qo6.M0(2131742913, null);
                dfVar.X = qo6.M0(2131742914, null);
            } else if (yg2.W(chat)) {
                dfVar.V = qo6.M0(2131742916, null);
                dfVar.X = qo6.M0(2131742917, null);
            } else {
                dfVar.V = qo6.M0(2131742806, null);
                dfVar.X = qo6.M0(2131742807, null);
            }
            sharedInstance.getAccount();
            al2[] al2VarArr = new al2[1];
            LinearLayout j = de9.j(context, 1);
            if (!sharedInstance.isConference() || (wg2Var != null && (groupCall = wg2Var.b) != null && groupCall.creator)) {
                al2 al2Var = new al2(context, 1);
                al2VarArr[0] = al2Var;
                al2Var.setBackground(ord.L0(false));
                if (z) {
                    al2VarArr[0].setTextColor(ord.v0(null, ord.d5, false));
                } else {
                    al2VarArr[0].setTextColor(ord.v0(null, ord.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) al2VarArr[0].getCheckBoxView();
                    int i = ord.ah;
                    int i2 = ord.Yg;
                    int i3 = ord.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                al2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    al2VarArr[0].e(qo6.M0(2131742915, null), "", false, false, false);
                } else if (yg2.W(chat)) {
                    al2VarArr[0].e(qo6.M0(2131742918, null), "", false, false, false);
                } else {
                    al2VarArr[0].e(qo6.M0(2131742808, null), "", false, false, false);
                }
                al2VarArr[0].setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                j.addView(al2VarArr[0], tzg.o(-1, -2));
                al2VarArr[0].setOnClickListener(new eg(al2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            dfVar.M = ord.Yg;
            alertDialog$Builder.j(qo6.M0(2131742809, null), new pq1((Object) wg2Var, (Object) al2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            if (z) {
                dfVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    dfVar.getWindow().setType(2038);
                } else {
                    dfVar.getWindow().setType(2003);
                }
                dfVar.getWindow().clearFlags(2);
            }
            if (!z) {
                dfVar.k(ord.v0(null, ord.dh, false));
            }
            dfVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.eh, null);
            }
            dfVar.p(ord.v0(null, ord.Qg, false));
        }
    }

    public static void m1(wg2 wg2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (wg2Var != null) {
            ArrayList arrayList = wg2Var.f;
            ArrayList arrayList2 = wg2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(j);
            if (groupCallParticipant != null) {
                wg2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                wg2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (vh7.F1(((xg2) arrayList.get(i)).a.peer) == vh7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = wg2Var.b;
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
        e38.e().k(e38.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // d01
    public final boolean A() {
        return !this.S3.b;
    }

    public final void A0(wl5 wl5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (wl5Var.getRenderer() != null) {
                wl5Var.getRenderer().setPrimaryView(null);
                wl5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (wl5Var.getRenderer() == null) {
            wl5Var.setRenderer(pm5.c(this.Q3, this.S3, wl5Var, null, null, wl5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        wg2 wg2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (wg2Var2 == null || wg2Var2.k()) {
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
        TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = yg2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!yg2.T(this.R2) || ((chat2 = this.R2) != null && chat2.megagroup)) && (yg2.t0(this.R2) || yg2.y(3, this.R2))) || (yg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && yg2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        wg2 wg2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (wg2Var3 == null || (groupCall2 = wg2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
        wg2 wg2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (wg2Var4 == null || wg2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(pxa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(qo6.M0(pxa.E0 ? 2131742725 : 2131742726, null));
        wg2 wg2Var5 = this.S2;
        int i = (wg2Var5 == null || wg2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = ul6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(qo6.M0(a ? 2131744763 : 2131744764, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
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
            ll5 ll5Var = this.V2;
            ll5Var.f = z;
            ll5Var.d = 1.0f;
            ll5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ei5 ei5Var = this.w3;
            if (z2) {
                if (ei5Var == null) {
                    ei5 ei5Var2 = new ei5(this, (byte) 6);
                    this.w3 = ei5Var2;
                    an.i3(ei5Var2, 1000L);
                }
                c8Var8.setText(qo6.M0(2131742768, null));
            } else {
                if (ei5Var != null) {
                    an.r(ei5Var);
                    this.w3 = null;
                }
                c8Var8.setText(qo6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(qo6.M0(2131742881, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(qo6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(qo6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(qo6.M0(2131742879, null));
            } else {
                c8Var9.k(qo6.M0(2131742881, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(qo6.M0(2131742881, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean C02 = C0();
        c8 c8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.Q(4, (c1() && ((wg2Var = this.S2) == null || (groupCall = wg2Var.b) == null || !groupCall.creator)) ? false : true);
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
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || e1() || this.t2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long F1 = vh7.F1(this.t2);
            boolean D = dm3.D(F1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? kq7.w1(i2).b2(Long.valueOf(F1)) : kq7.w1(i2).O0(Long.valueOf(-F1)));
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 == null || yg2.W(chat3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != an.M(96.0f)) {
            layoutParams.rightMargin = an.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(an.M(48.0f) << 1);
    }

    public final int B0() {
        yk5 yk5Var = this.I1;
        int childCount = yk5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = yk5Var.getChildAt(i2);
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
        yk5 yk5Var = this.I1;
        int childCount = yk5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(yk5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : yk5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - an.M(14.0f)));
        float M = f + an.M(14.0f) + a.getCurrentActionBarHeight();
        ik5 ik5Var = this.G1;
        Object tag = ik5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                ik5Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                w0(ik5Var.getTag() != null);
                ViewPropertyAnimator duration = ik5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -an.M(14.0f)).setDuration(300L);
                d93 d93Var = d93.f;
                duration.setInterpolator(d93Var).start();
                ik5Var.getTitleTextView().animate().translationY(!z ? 0.0f : an.M(23.0f)).setDuration(300L).setInterpolator(d93Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                i5b subtitleTextView = ik5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<i5b, Float>) property, ik5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : an.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(d93Var);
                this.I4.addListener(new pp4((byte) 3, this, z));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ik5Var.getAdditionalSubtitleTextView(), (Property<i5b, Float>) property, !z ? 0.0f : an.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(d93Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ik5Var, (Property<ik5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<dj5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new ok5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            ik5Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            w0(ik5Var.getTag() != null);
            ViewPropertyAnimator duration2 = ik5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -an.M(14.0f)).setDuration(300L);
            d93 d93Var2 = d93.f;
            duration2.setInterpolator(d93Var2).start();
            ik5Var.getTitleTextView().animate().translationY(!z ? 0.0f : an.M(23.0f)).setDuration(300L).setInterpolator(d93Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            i5b subtitleTextView2 = ik5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<i5b, Float>) property3, ik5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : an.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(d93Var2);
            this.I4.addListener(new pp4((byte) 3, this, z));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(ik5Var.getAdditionalSubtitleTextView(), (Property<i5b, Float>) property3, !z ? 0.0f : an.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(d93Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(ik5Var, (Property<ik5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<dj5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new ok5(this, b));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    @Override // d01
    public final void C() {
        LaunchActivity launchActivity;
        wg2 wg2Var;
        wg2 wg2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        kj5 kj5Var = this.S3;
        if (kj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((pm5) arrayList2.get(i)).f();
                kj5Var.removeView((View) arrayList2.get(i));
                ((pm5) arrayList2.get(i)).e();
                ((pm5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (kj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(kj5Var);
            }
        }
        ul6 ul6Var = this.k3;
        if (ul6Var.d) {
            ul6Var.d = false;
            Thread thread = ul6Var.e;
            if (thread != null) {
                thread.interrupt();
                ul6Var.e = null;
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
        wm5.k(getContext());
        wg2 wg2Var3 = this.S2;
        if (wg2Var3 != null) {
            ArrayList arrayList3 = wg2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            wg2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (wg2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        k5 k5Var = this.m1;
        long j = wg2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (wg2Var2 = sharedInstance.groupCall) == null || (groupCall = wg2Var2.b) == null || groupCall.id != j) {
            e38.e().a(new pk5(j, launchActivity2, k5Var), e38.w2);
        } else {
            O0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return yg2.w(14, this.R2);
        }
        wg2 wg2Var = this.S2;
        return (wg2Var == null || (groupCall = wg2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        wg2 wg2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = ul6.a() && (wg2Var = this.S2) != null && !wg2Var.k() && r5 == this;
            ul6 ul6Var = this.k3;
            if (!z2) {
                if (ul6Var.d) {
                    ul6 ul6Var2 = this.k3;
                    if (ul6Var2.d) {
                        ul6Var2.d = false;
                        Thread thread = ul6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            ul6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    xl6 xl6Var = this.j3;
                    xl6Var.getClass();
                    ArrayList arrayList = new ArrayList(xl6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        wl6 wl6Var = (wl6) obj;
                        xl6Var.a.remove(wl6Var);
                        xl6Var.removeView(wl6Var);
                    }
                    return;
                }
                return;
            }
            if (ul6Var.d) {
                return;
            }
            final ul6 ul6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            TLRPC.Chat chat = this.R2;
            long j = chat != null ? -chat.id : 0L;
            if (ul6Var3.d) {
                return;
            }
            ul6Var3.d = true;
            final t63 w0 = DictationAsr.w0(tt3.f(context, i2, j));
            boolean M = DictationAsr.M();
            ul6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    ys3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        ys3 ys3Var = k0[i3];
                        if (DictationAsr.N(ys3Var) && DictationAsr.V(ys3Var)) {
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
            de9.r(ul6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((ys3) w0.b, false, new zs3() { // from class: rl6
                @Override // zs3
                public final void a(boolean z3) {
                    ul6 ul6Var4 = ul6.this;
                    t63 t63Var = w0;
                    if (ul6Var4.d) {
                        if (!z3) {
                            ul6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new hc6(ul6Var4, t63Var, (byte) 18), "LiveCaptions");
                        ul6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            an.r(this.p4);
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
        ol5[] ol5VarArr;
        boolean z3;
        ol5 ol5Var;
        ol5 ol5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        qj9 qj9Var = this.C2;
        if (i == 7) {
            M0 = qo6.M0(2131742838, null);
            L5 = qj9Var.L(e38.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = qo6.M0(2131742762, null);
                        str2 = qo6.M0(2131742746, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = qj9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? qj9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = qj9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = qj9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = qj9Var.L(e38.M3);
                        } else if (b2 == 2) {
                            L4 = qj9Var.L(36);
                        } else {
                            L3 = qj9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = qo6.M0(c1() ? 2131742677 : 2131742676, null);
                        L3 = qj9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = qo6.M0(2131742736, null);
                        L3 = qj9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? qj9Var.L(e38.h5) : b3 == 6 ? qj9Var.L(e38.w4) : b3 == 1 ? qj9Var.L(e38.C2) : qj9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = qj9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = qj9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? qj9Var.L(36) : qj9Var.L(99);
                                    if (i != 3) {
                                        M0 = qo6.M0(2131751732, null);
                                    } else {
                                        M0 = qo6.M0(2131742736, null);
                                        str2 = qo6.M0(2131742735, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String n = !TextUtils.isEmpty(str) ? qz6.n(M0, " ", str) : M0;
                                    ate ateVar = this.u1;
                                    ateVar.setContentDescription(n);
                                    ateVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    yi5 yi5Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                qj9Var.I(376);
                                            } else if (i == 7) {
                                                qj9Var.I(e38.C2);
                                            } else if (i == 6) {
                                                qj9Var.I(e38.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    qj9Var.I(376);
                                                } else if (b4 == 7) {
                                                    qj9Var.I(e38.O5);
                                                } else if (b4 == 6) {
                                                    qj9Var.I(e38.f3);
                                                } else if (b4 == 2) {
                                                    qj9Var.I(0);
                                                    i2 = 0;
                                                    yi5Var.d();
                                                    yi5Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    qj9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    qj9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    qj9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            qj9Var.I(e38.w4);
                                                        } else if (b5 == 6) {
                                                            qj9Var.I(e38.M3);
                                                        } else if (b5 == 1) {
                                                            qj9Var.I(136);
                                                        } else {
                                                            qj9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        qj9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        qj9Var.I(e38.O5);
                                                    } else if (b5 == 6) {
                                                        qj9Var.I(e38.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        qj9Var.I(0);
                                                    } else {
                                                        qj9Var.I(69);
                                                    }
                                                }
                                                yi5Var.d();
                                                yi5Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        yi5Var.d();
                                        yi5Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        qj9Var.J(qj9Var.f - 1, false, true);
                                        yi5Var.setVisibility(0);
                                    }
                                    ateVar.invalidate();
                                    b = this.y3;
                                    ol5VarArr = this.C3;
                                    if (ol5VarArr[b] == null) {
                                        ol5VarArr[b] = new ol5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            ol5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                ol5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{ord.v0(null, ord.Rh, false), ord.v0(null, ord.Th, false), ord.v0(null, ord.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ol5 ol5Var3 = ol5VarArr[b7];
                                                    z3 = false;
                                                    ol5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ord.v0(null, ord.sh, false), ord.v0(null, ord.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ol5Var = ol5VarArr[this.y3];
                                                    ol5Var2 = this.F3;
                                                    if (ol5Var == ol5Var2) {
                                                        this.E3 = ol5Var2;
                                                        this.F3 = ol5Var;
                                                        if (ol5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        ol5Var = ol5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ol5Var != null) {
                                                            byte b8 = ol5Var.i;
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
                                                ol5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ord.v0(null, ord.oh, false), ord.v0(null, ord.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ol5Var = ol5VarArr[this.y3];
                                    ol5Var2 = this.F3;
                                    if (ol5Var == ol5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = qj9Var.L(e38.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            ate ateVar2 = this.u1;
                            ateVar2.setContentDescription(n);
                            ateVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            yi5 yi5Var2 = this.v1;
                            if (z) {
                            }
                            ateVar2.invalidate();
                            b = this.y3;
                            ol5VarArr = this.C3;
                            if (ol5VarArr[b] == null) {
                            }
                            z3 = false;
                            ol5Var = ol5VarArr[this.y3];
                            ol5Var2 = this.F3;
                            if (ol5Var == ol5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = qo6.M0(2131742732, null);
                        str2 = qo6.M0(2131742733, null);
                        L3 = qj9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    ate ateVar22 = this.u1;
                    ateVar22.setContentDescription(n);
                    ateVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    yi5 yi5Var22 = this.v1;
                    if (z) {
                    }
                    ateVar22.invalidate();
                    b = this.y3;
                    ol5VarArr = this.C3;
                    if (ol5VarArr[b] == null) {
                    }
                    z3 = false;
                    ol5Var = ol5VarArr[this.y3];
                    ol5Var2 = this.F3;
                    if (ol5Var == ol5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = qo6.M0(2131742775, null);
                L4 = qj9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                ate ateVar222 = this.u1;
                ateVar222.setContentDescription(n);
                ateVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                yi5 yi5Var222 = this.v1;
                if (z) {
                }
                ateVar222.invalidate();
                b = this.y3;
                ol5VarArr = this.C3;
                if (ol5VarArr[b] == null) {
                }
                z3 = false;
                ol5Var = ol5VarArr[this.y3];
                ol5Var2 = this.F3;
                if (ol5Var == ol5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = qo6.M0(2131742783, null);
            L5 = qj9Var.L(e38.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        ate ateVar2222 = this.u1;
        ateVar2222.setContentDescription(n);
        ateVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        yi5 yi5Var2222 = this.v1;
        if (z) {
        }
        ateVar2222.invalidate();
        b = this.y3;
        ol5VarArr = this.C3;
        if (ol5VarArr[b] == null) {
        }
        z3 = false;
        ol5Var = ol5VarArr[this.y3];
        ol5Var2 = this.F3;
        if (ol5Var == ol5Var2) {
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
            qj5 qj5Var = this.T3;
            if (qj5Var.getVisibility() == 0 && qj5Var.getAlpha() == 1.0f) {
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
        wg2 wg2Var = this.S2;
        int i = currentTime - wg2Var.b.record_start_date;
        boolean z = wg2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(an.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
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
        dk5 dk5Var = this.J1;
        if ((dk5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (dk5Var == null) {
                return;
            }
        }
        if (!z) {
            cj5 cj5Var = this.n4;
            an.r(cj5Var);
            cj5Var.run();
            wg2 wg2Var = this.S2;
            yk5 yk5Var = this.I1;
            if (wg2Var == null || wg2Var.k()) {
                yk5Var.setVisibility(4);
            } else {
                yk5Var.setVisibility(0);
            }
            boolean W = yg2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(qo6.M0(2131742933, null));
            } else {
                c8Var.setText(qo6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (d93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            d93 d93Var = d93.f;
            this.O2 = d93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * d93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        dk5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        xk5 xk5Var = this.N1;
        xk5Var.setAlpha(f);
        xk5Var.setScaleX(interpolation);
        xk5Var.setScaleY(interpolation);
        bk5 bk5Var = this.L1;
        bk5Var.setScaleX(f3);
        bk5Var.setScaleY(f3);
        bk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != dk5Var.getVisibility()) {
            dk5Var.setVisibility(i);
            bk5Var.setVisibility(i);
        }
    }

    public final void G0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        xj5 xj5Var = this.x1;
        xj5Var.setAlpha(f);
        wj5 wj5Var = this.y1;
        wj5Var.setAlpha(f);
        if (xj5Var.getVisibility() != i) {
            xj5Var.setVisibility(i);
            wj5Var.setVisibility(i);
            if (i == 8) {
                uj5 uj5Var = this.z1;
                if (uj5Var.isFocused()) {
                    uj5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        ate ateVar = this.r1;
        if (ateVar == null || ateVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        xi5 xi5Var = this.n1;
        if (sharedInstance == null) {
            ateVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, qo6.M0(2131742882, null), false, z);
            boolean z2 = yg2.t0(this.R2) || (yg2.N(this.R2) && yg2.w(3, this.R2));
            ql5 ql5Var = (ql5) xi5Var.c.get(ateVar);
            if (ql5Var != null) {
                ql5Var.d.a(z2, z);
                ateVar.setEnabled(z2);
            }
            ateVar.b(true, false);
            return;
        }
        ql5 ql5Var2 = (ql5) xi5Var.c.get(ateVar);
        if (ql5Var2 != null) {
            ql5Var2.d.a(true, z);
            ateVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            ateVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, qo6.M0(2131742948, null), false, z);
        } else if (z4) {
            ateVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, qo6.M0(2131742684, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            ateVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, qo6.M0(2131742946, null), false, z);
        } else {
            ateVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, qo6.M0(2131742684, null), false, z);
        }
        ateVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            an.Q3(this.T1, i);
        }
        ate ateVar2 = this.p1;
        if (ateVar2.getVisibility() == 0) {
            ateVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            ateVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        vl9 vl9Var = this.C1;
        if (vl9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            vl9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            vl9 vl9Var2 = this.C1;
            if (vl9Var2.R0 || f != 1.0f) {
                return;
            }
            vl9Var2.R0 = true;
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
        ate ateVar;
        ate ateVar2;
        ate ateVar3;
        boolean z10;
        wg2 wg2Var = this.S2;
        ate ateVar4 = this.s1;
        int i3 = 6;
        if (wg2Var == null || wg2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            ateVar4.c(R.drawable.calls_decline, -1, ord.v0(null, ord.mh, false), 0.3f, false, qo6.M0(2131751964, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0();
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
                kj5 kj5Var = this.S3;
                int i6 = i5 + ((kj5Var == null && kj5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                ate ateVar5 = this.q1;
                if (z5) {
                    ateVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, qo6.M0(2131742934, null), !z11, z);
                    ateVar5.b(true, false);
                }
                ate ateVar6 = this.o1;
                if (i2 != 0) {
                    ateVar6.c(0, -1, 0, 1.0f, true, qo6.M0(2131742851, null), false, false);
                    ateVar6.b(true, false);
                }
                ate ateVar7 = this.p1;
                if (z8) {
                    ateVar = ateVar6;
                    ateVar2 = ateVar5;
                    ateVar3 = ateVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        an.Q3(this.T1, i7);
                    }
                    ateVar2 = ateVar5;
                    ateVar = ateVar6;
                    ateVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    ateVar3 = ateVar7;
                    z10 = z;
                    ateVar3.b(U0() != 1, z10);
                }
                ate ateVar8 = ateVar3;
                ateVar4.c(R.drawable.calls_decline, -1, ord.v0(null, ord.mh, false), 0.3f, false, qo6.M0(2131742809, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                ateVar2.d(true, z10);
                ateVar.d(true, z10);
                ateVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
        if (sharedInstance.micSwitching || groupCallParticipant2 == null || groupCallParticipant2.can_self_unmute || !groupCallParticipant2.muted || C0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && groupCallParticipant2 != null && groupCallParticipant2.muted && !isMicMute) {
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
            if (groupCallParticipant2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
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
        kj5 kj5Var2 = this.S3;
        int i62 = i52 + ((kj5Var2 == null && kj5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        ate ateVar52 = this.q1;
        if (z5) {
        }
        ate ateVar62 = this.o1;
        if (i2 != 0) {
        }
        ate ateVar72 = this.p1;
        if (z8) {
        }
        ate ateVar82 = ateVar3;
        ateVar4.c(R.drawable.calls_decline, -1, ord.v0(null, ord.mh, false), 0.3f, false, qo6.M0(2131742809, null), false, false);
        if (z9) {
            G1(false);
        }
        ateVar2.d(true, z10);
        ateVar.d(true, z10);
        ateVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        xi5 xi5Var = this.n1;
        if (z) {
            xi5Var.setTranslationX(0.0f);
            xi5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        bp0 bp0Var = this.n5;
        if (z2) {
            xi5Var.setTranslationX(bp0Var.e * an.M(94.0f));
            xi5Var.setTranslationY(0.0f);
        } else {
            xi5Var.setTranslationX(0.0f);
            xi5Var.setTranslationY(bp0Var.e * an.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        TLRPC.Chat O0;
        TLRPC.User user;
        ik5 ik5Var = this.G1;
        if (ik5Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
            if (!groupCallParticipant.self) {
                kj5 kj5Var = this.S3;
                kj5Var.getClass();
                if (kj5Var.x.get(vh7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long F1 = vh7.F1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (F1 > 0) {
                            user = kq7.w1(i3).b2(Long.valueOf(F1));
                            O0 = null;
                        } else {
                            O0 = kq7.w1(i3).O0(Long.valueOf(F1));
                            user = null;
                        }
                        if (user != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(zfe.k(user, true), new ice(an.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new ice(an.o()), 0);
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
            String J0 = qo6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            ik5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        ik5Var.getSubtitleTextView().k(qo6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            ik5Var.invalidate();
            ik5Var.getSubtitleTextView().setPivotX(0.0f);
            ik5Var.getSubtitleTextView().setPivotY(ik5Var.getMeasuredHeight() >> 1);
            ik5Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            an.W3(ik5Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        gj5 gj5Var = this.d4;
        if (z) {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        bp0 bp0Var = this.n5;
        if (z2) {
            gj5Var.setTranslationX(bp0Var.e * an.M(94.0f));
            gj5Var.setTranslationY(0.0f);
        } else {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(bp0Var.e * an.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        wg2 wg2Var = this.S2;
        bj5 bj5Var = this.W2;
        if (wg2Var == null) {
            if (yg2.W(this.R2)) {
                bj5Var.b(qo6.M0(2131742907, null), z);
                return;
            } else {
                bj5Var.b(qo6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(wg2Var.b.title);
        ik5 ik5Var = this.G1;
        if (isEmpty) {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(ik5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                ik5 ik5Var2 = this.G1;
                if (z) {
                    ik5Var2.S(chat2.title, true, 180L, null);
                    ik5Var.getTitleTextView().setOnClickListener(new ci5(this, (byte) 8));
                } else {
                    ik5Var2.setTitle(chat2.title);
                }
                if (!yg2.W(this.R2)) {
                    bj5Var.b(qo6.M0(2131742751, null), z);
                } else if (e1()) {
                    bj5Var.b(this.R2.title, z);
                } else {
                    bj5Var.b(qo6.M0(2131742892, null), z);
                }
            } else if (this.R2 == null) {
                ik5Var.setTitle(qo6.M0(2131751746, null));
                bj5Var.b(qo6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(ik5Var.getTitle())) {
            wg2 wg2Var2 = this.S2;
            ik5 ik5Var3 = this.G1;
            if (z) {
                ik5Var3.S(wg2Var2.b.title, true, 180L, null);
                ik5Var.getTitleTextView().setOnClickListener(new ci5(this, (byte) 7));
            } else {
                ik5Var3.setTitle(wg2Var2.b.title);
            }
            bj5Var.b(this.S2.b.title, z);
        }
        i5b titleTextView = ik5Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                bj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                bj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new ml5(titleTextView));
            TextView textView = bj5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ml5(textView), (Drawable) null);
            TextView nextTextView = bj5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ml5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        eaf eafVar = this.v3;
        float V1 = an.V1(u5 ? (1.0f - this.q5.e) * an.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * an.M(94.0f)) - (an.M(104.0f) * this.S3.c)) - an.M(91.0f), -((eafVar.d() - this.b.getPaddingBottom()) + f + (an.M(68.0f) * this.o5.e) + an.M(10.0f)), eafVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - an.M(250.0f));
        xl6 xl6Var = this.j3;
        if (xl6Var != null) {
            i = xl6Var.getContentHeight();
            xl6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        jm5 jm5Var = this.U1;
        jm5Var.setTranslationY(V1 - f2);
        jm5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        u41 u41Var;
        if (this.H != null) {
            int M = an.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - an.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(an.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + an.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            q51 q51Var = q51.x;
            if (q51Var == null || (u41Var = q51Var.e) == null || u41Var.getParent() == null || u41Var.getParent().getParent() != this.H) {
                return;
            }
            u41Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * an.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = an.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(an.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = an.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(an.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    @Override // d01
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void N0() {
        pm5 pm5Var = this.N4;
        if (pm5Var != null) {
            pm5Var.a.setRoundCorners(an.M(8.0f));
            pm5 pm5Var2 = this.N4;
            pm5Var2.h = false;
            pm5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        do5 do5Var = this.L4;
        if (do5Var != null && !this.P4 && do5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        do5 do5Var2 = this.L4;
        if (do5Var2 != null) {
            do5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        ul5 ul5Var = this.O4;
        if (ul5Var != null) {
            ul5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            xi5 xi5Var = this.n1;
            xi5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            xi5Var.invalidate();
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
            int i2 = ord.th;
            iArr[0] = ord.v0(null, i2, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.uh, false), ord.v0(null, ord.ih, false));
            iArr[2] = an.U0(this.M3, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = ord.v0(null, ord.sh, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.hh, false), ord.v0(null, ord.ih, false));
            iArr[2] = ord.v0(null, ord.gh, false);
        } else if (i == 1) {
            iArr[0] = ord.v0(null, ord.ph, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.kh, false), ord.v0(null, ord.lh, false));
            iArr[2] = ord.v0(null, ord.jh, false);
        } else if (d1(i)) {
            iArr[0] = ord.v0(null, ord.Th, false);
            iArr[1] = ord.v0(null, ord.Uh, false);
            iArr[2] = ord.v0(null, ord.Vh, false);
        } else {
            int i3 = ord.th;
            iArr[0] = ord.v0(null, i3, false);
            iArr[1] = an.U0(this.M3, 1.0f, ord.v0(null, ord.vh, false), ord.v0(null, ord.wh, false));
            iArr[2] = an.U0(this.M3, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = gr2.f(0.5f, ord.v0(null, ord.Rh, false), ord.v0(null, ord.Th, false));
        } else if (i == 1) {
            iArr[3] = gr2.f(0.75f, ord.v0(null, ord.kh, false), gr2.f(0.5f, ord.v0(null, ord.oh, false), ord.v0(null, ord.qh, false)));
        } else {
            iArr[3] = gr2.f(0.5f, ord.v0(null, ord.sh, false), ord.v0(null, ord.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(xg2 xg2Var) {
        xg2 xg2Var2;
        if (xg2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            kj5 kj5Var = this.S3;
            if (kj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            yk5 yk5Var = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    yk5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (xg2Var == null) {
                    if (yk5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = yk5Var.getViewTreeObserver();
                        nk5 nk5Var = new nk5(this, b2);
                        this.h4 = nk5Var;
                        viewTreeObserver.addOnPreDrawListener(nk5Var);
                        return;
                    }
                    yk5Var.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = yk5Var.getViewTreeObserver();
                    nk5 nk5Var2 = new nk5(this, objArr == true ? 1 : 0);
                    this.h4 = nk5Var2;
                    viewTreeObserver2.addOnPreDrawListener(nk5Var2);
                    return;
                }
                gj5 gj5Var = this.d4;
                if (gj5Var.getVisibility() == 0) {
                    kj5Var.h(xg2Var);
                    an.a4(gj5Var);
                    return;
                }
                gj5Var.setVisibility(0);
                vl5 vl5Var = this.g4;
                vl5Var.G(gj5Var, false);
                this.k2 = true;
                if (!kj5Var.b) {
                    ArrayList arrayList = vl5Var.e;
                    xh6 xh6Var = (xh6) gj5Var.getLayoutManager();
                    if (xh6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((xg2) arrayList.get(i)).equals(xg2Var)) {
                                xh6Var.g1(i, an.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = yk5Var.getViewTreeObserver();
                y yVar = new y(this, xg2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                yk5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            wn5 wn5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (xg2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    pm5 pm5Var = (pm5) arrayList4.get(i2);
                    wl5 wl5Var = pm5Var.c;
                    if (wl5Var != null) {
                        wl5Var.setRenderer(null);
                        ul5 ul5Var = pm5Var.d;
                        if (ul5Var != null) {
                            ul5Var.setRenderer(null);
                        }
                        wl5 wl5Var2 = pm5Var.e;
                        if (wl5Var2 != null) {
                            wl5Var2.setRenderer(null);
                        }
                        arrayList2.add(pm5Var.x);
                        pm5Var.b(false);
                        pm5Var.animate().alpha(0.0f).setListener(new hk5(this, pm5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                wn5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    pm5 pm5Var2 = (pm5) arrayList4.get(i3);
                    if (pm5Var2.e != null && ((xg2Var2 = pm5Var2.x) == null || !xg2Var2.equals(xg2Var))) {
                        arrayList2.add(pm5Var2.x);
                        pm5Var2.b(false);
                        ul5 ul5Var2 = pm5Var2.d;
                        if (ul5Var2 != null) {
                            ul5Var2.setRenderer(null);
                        }
                        wl5 wl5Var3 = pm5Var2.c;
                        if (wl5Var3 != null) {
                            wl5Var3.setRenderer(null);
                        }
                        pm5Var2.animate().alpha(0.0f).setListener(new hk5(this, pm5Var2, b2));
                    }
                }
                this.E4 = true;
                wn5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    an.h3(new xe5(this, arrayList2, b));
                }
            }
            boolean z2 = !kj5Var.b;
            ViewTreeObserver viewTreeObserver4 = yk5Var.getViewTreeObserver();
            es1 es1Var = new es1(this, xg2Var, z2);
            this.h4 = es1Var;
            viewTreeObserver4.addOnPreDrawListener(es1Var);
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
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !yg2.t0(O0)) {
            TLRPC.ChatFull P0 = kq7.w1(i2).P0(V0());
            String K = yg2.K(this.R2, false);
            String p = !TextUtils.isEmpty(K) ? qz6.p(kq7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (tL_chatInviteExported = P0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(p)) {
                k1(null, p, true, z);
                return;
            }
            c5d c5dVar = new c5d();
            c5dVar.peer = kq7.p1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(c5dVar, new wl1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                zfd zfdVar = new zfd();
                wg2 wg2Var = this.S2;
                zfdVar.call = wg2Var.h(wg2Var.a);
                zfdVar.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(zfdVar, new ki5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            kj5 kj5Var = this.S3;
            if (kj5Var.b) {
                return kj5Var.getUndoView();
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
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        wg2 wg2Var = this.S2;
        if (wg2Var == null) {
            wg2 wg2Var2 = sharedInstance.groupCall;
            this.S2 = wg2Var2;
            this.g4.c = wg2Var2;
            this.S3.setGroupCall(wg2Var2);
            wg2Var = this.S2;
            this.f4.c = wg2Var;
        }
        byte b = 0;
        jm5 jm5Var = this.U1;
        if (jm5Var != null) {
            jm5Var.J0(this.m1.a, wg2Var.h(false));
        }
        this.G1.setTitleRightMargin(an.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        xk5 xk5Var = this.N1;
        if (xk5Var == null || xk5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, ord.v0(null, ord.mh, false), 0.3f, false, qo6.M0(2131742809, null), false, true);
        G1(true);
        this.q3.setText(qo6.M0(yg2.W(this.R2) ? 2131742926 : 2131742825, null));
        yk5 yk5Var = this.I1;
        yk5Var.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yk5Var, (Property<yk5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yk5Var, (Property<yk5, Float>) View.TRANSLATION_Y, an.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xk5Var, (Property<xk5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xk5Var, (Property<xk5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(xk5Var, (Property<xk5, Float>) property, 0.0f);
        i5b i5bVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, 0.0f);
        i5b i5bVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(i5bVar2, (Property<i5b, Float>) property2, 0.0f), ObjectAnimator.ofFloat(i5bVar2, (Property<i5b, Float>) property3, 0.0f), ObjectAnimator.ofFloat(i5bVar2, (Property<i5b, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(d93.g);
        animatorSet.addListener(new ok5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User b2 = kq7.w1(k5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                df[] dfVarArr = {new df(3, null, getContext())};
                igd igdVar = new igd();
                igdVar.users = new ArrayList<>();
                wg2 wg2Var = this.S2;
                igdVar.call = wg2Var.h(wg2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = b2.id;
                tL_inputUser.access_hash = b2.access_hash;
                igdVar.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(igdVar, new pi5(this, j, dfVarArr, b2, z, igdVar));
                if (sendRequest != 0) {
                    an.i3(new pf5(this, dfVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = an.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - an.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        xg2 xg2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = e38.x2;
        yk5 yk5Var = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            wg2 wg2Var = this.S2;
            if (wg2Var == null || wg2Var.b.id != l.longValue()) {
                return;
            }
            wg2 wg2Var2 = this.S2;
            if (wg2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            k5 k5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !wg2Var2.k())) {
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
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                an.i3(new ei5(this, b4), 3000L);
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
            int childCount = yk5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = yk5Var.getChildAt(i5);
                if (childAt instanceof do5) {
                    ((do5) childAt).a(true, false);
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
                        ArrayList arrayList = kq7.w1(k5Var.a).y;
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
                    if (dm3.D(longValue)) {
                        TLRPC.User b22 = kq7.w1(k5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || zfe.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !yg2.r0(O0) || O0.verified || i4 != 0) {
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
        if (i == e38.z2) {
            kj5 kj5Var = this.S3;
            if (kj5Var.b && this.S2 != null) {
                boolean c = kj5Var.c();
                wg2 wg2Var3 = this.S2;
                if (wg2Var3 != null && kj5Var.b && (xg2Var = kj5Var.e) != null && wg2Var3.d.f(vh7.F1(xg2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    xg2 xg2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        xg2 xg2Var3 = (xg2) arrayList2.get(i4);
                        if (this.S2.P.g(vh7.F1(xg2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = xg2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && kj5Var.d != vh7.F1(groupCallParticipant3.peer)) {
                                xg2Var2 = xg2Var3;
                            }
                        }
                        i4++;
                    }
                    if (xg2Var2 != null) {
                        R0(xg2Var2);
                    }
                }
            }
            kj5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == e38.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == e38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = dl.K(getContext(), qo6.M0(2131742751, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? yg2.W(this.R2) ? qo6.M0(2131742897, null) : qo6.M0(2131742764, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? yg2.W(this.R2) ? qo6.M0(2131742923, null) : qo6.M0(2131742815, null) : w50.k(new StringBuilder(qo6.M0(2131751028, null)), "\n", str));
                K.i(new ji5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == e38.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = vh7.F1(this.t2);
            wg2 wg2Var4 = this.S2;
            if (wg2Var4 == null || chatFull.id != (-F1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) wg2Var4.d.f(F1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            z0(true);
            an.a4(yk5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(qo6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131742951 : 2131742861, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == e38.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == e38.C2) {
            int childCount2 = yk5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                pp9 J = yk5Var.J(yk5Var.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof do5) {
                        do5 do5Var = (do5) view;
                        if (do5Var.getParticipant() != null) {
                            do5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == e38.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = vh7.F1(this.t2);
            if (this.S2 == null || F12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            z0(true);
            an.a4(yk5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(qo6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131742952 : 2131742862, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == e38.l0) {
            z0(true);
            an.a4(yk5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = kq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            an.a4(yk5Var);
            return;
        }
        if (i == e38.A2) {
            gk5 gk5Var = this.s2;
            if (gk5Var != null) {
                gk5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == e38.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            dl5 dl5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            dl5Var.b(strArr);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        up5 up5Var = this.x3;
        if (up5Var != null) {
            up5Var.dismiss();
        }
        this.k2 = true;
        e38.e().k(e38.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        e38.f(i).n(this, e38.O0);
        e38.f(i2).n(this, e38.x2);
        e38.f(i2).n(this, e38.V);
        e38.f(i2).n(this, e38.w1);
        e38.f(i2).n(this, e38.C2);
        e38.f(i2).n(this, e38.G0);
        e38.f(i2).n(this, e38.l0);
        e38.f(i2).n(this, 2);
        e38.f(i2).n(this, e38.A2);
        e38.f(i2).n(this, e38.z2);
        e38.f(i2).n(this, e38.Y3);
        e38.e().n(this, e38.W4);
        e38.e().n(this, e38.E2);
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
        wg2 wg2Var = this.S2;
        return wg2Var != null && wg2Var.b.rtmp_stream;
    }

    public final void f1(LaunchActivity launchActivity, wg2 wg2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final vg2 vg2Var;
        if (view instanceof wl5) {
            R0(((wl5) view).getParticipant());
            return;
        }
        if (view instanceof do5) {
            w1((do5) view);
            return;
        }
        boolean z2 = view instanceof xl5;
        final byte b = 0;
        final byte b2 = 1;
        kl5 kl5Var = this.H1;
        if (!z2) {
            if (i != kl5Var.x) {
                if (i != kl5Var.y) {
                    if (i == kl5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                wg2 wg2Var2 = this.S2;
                if (wg2Var2 == null || wg2Var2.b == null) {
                    return;
                }
                gge ggeVar = new gge(launchActivity, this.a, new ta3());
                wg2 wg2Var3 = this.S2;
                ggeVar.r2.addAll(wg2Var3 != null ? (Collection) Collection.-EL.stream(wg2Var3.e).map(new k20((byte) 8)).collect(Collectors.toSet()) : null);
                ggeVar.b1(false, true);
                ggeVar.q2 = new ei5(this, (byte) 9);
                ggeVar.b1(false, true);
                ggeVar.s2 = new vi2((Object) this, (Object) wg2Var, (byte) 26);
                ggeVar.show();
                return;
            }
            if (yg2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && yg2.t0(chat)) {
                W0(false);
                return;
            }
            k5 k5Var = this.m1;
            TLRPC.ChatFull P0 = kq7.w1(k5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.R2;
                wg2 wg2Var4 = this.S2;
                up5 up5Var = new up5(context, i2, chat2, P0, wg2Var4.d, wg2Var4.n);
                this.x3 = up5Var;
                up5Var.setOnDismissListener(new ji5(this, (byte) 3));
                up5 up5Var2 = this.x3;
                up5Var2.Z1 = new ti5(this);
                up5Var2.show();
                return;
            }
            return;
        }
        xl5 xl5Var = (xl5) view;
        if (xl5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", xl5Var.getUser().id);
                if (xl5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - kl5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - kl5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - kl5Var.f;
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
                    if (!z || (vg2Var = (vg2) this.S2.k.get(l)) == null) {
                    }
                    y66 I = y66.I(this.c, this.K0, xl5Var);
                    I.l(R.drawable.msg_endcall, qo6.M0(2131749102, null), new Runnable(this) { // from class: mi5
                        public final /* synthetic */ pl5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            vg2 vg2Var2 = vg2Var;
                            final pl5 pl5Var = this.b;
                            final byte b5 = 1;
                            pl5Var.getClass();
                            switch (b3) {
                                case 0:
                                    rfd rfdVar = new rfd();
                                    rfdVar.msg_id = vg2Var2.a;
                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(rfdVar, new RequestDelegate() { // from class: ni5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            pl5 pl5Var2 = pl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    wg2 wg2Var5 = pl5Var.S2;
                                    if (wg2Var5 != null) {
                                        vg2Var2.b = false;
                                        wg2Var5.k.put(l2, vg2Var2);
                                        pl5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    rfd rfdVar2 = new rfd();
                                    rfdVar2.msg_id = vg2Var2.a;
                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(rfdVar2, new RequestDelegate() { // from class: ni5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            pl5 pl5Var2 = pl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(vg2Var2.a));
                                    kq7.w1(pl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    wg2 wg2Var6 = pl5Var.S2;
                                    if (wg2Var6 != null) {
                                        wg2Var6.j.remove(l2);
                                        pl5Var.S2.n.remove(l2);
                                        pl5Var.S2.k.remove(l2);
                                        pl5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, vg2Var.a());
                    I.b(R.drawable.msg_remove, qo6.M0(2131749113, null), new Runnable(this) { // from class: mi5
                        public final /* synthetic */ pl5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            vg2 vg2Var2 = vg2Var;
                            final pl5 pl5Var = this.b;
                            final byte b5 = 1;
                            pl5Var.getClass();
                            switch (b3) {
                                case 0:
                                    rfd rfdVar = new rfd();
                                    rfdVar.msg_id = vg2Var2.a;
                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(rfdVar, new RequestDelegate() { // from class: ni5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            pl5 pl5Var2 = pl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    wg2 wg2Var5 = pl5Var.S2;
                                    if (wg2Var5 != null) {
                                        vg2Var2.b = false;
                                        wg2Var5.k.put(l2, vg2Var2);
                                        pl5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    rfd rfdVar2 = new rfd();
                                    rfdVar2.msg_id = vg2Var2.a;
                                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(rfdVar2, new RequestDelegate() { // from class: ni5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            pl5 pl5Var2 = pl5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        pl5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kq7.w1(pl5Var2.a).f4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(vg2Var2.a));
                                    kq7.w1(pl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    wg2 wg2Var6 = pl5Var.S2;
                                    if (wg2Var6 != null) {
                                        wg2Var6.j.remove(l2);
                                        pl5Var.S2.n.remove(l2);
                                        pl5Var.S2.k.remove(l2);
                                        pl5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(ord.a0(an.M(8.0f), an.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - kl5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - kl5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // d01
    public final boolean g0() {
        s5 = true;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(getContext());
        return false;
    }

    public final void g1(d01 d01Var, df dfVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof rx1) {
            boolean pa = ((rx1) eVar).pa();
            this.p2 = true;
            this.q2 = true;
            an.i3(new fi((Object) d01Var, (Object) editTextBoldCursor, z, (Object) dfVar, (byte) 19), pa ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (d01Var != null) {
            d01Var.s0(true);
        } else if (dfVar != null) {
            dfVar.l(true);
        }
        if (z) {
            an.i3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(false);
        }
        wk5 wk5Var = this.D1;
        x2f x2fVar = wk5Var.w;
        if (x2fVar != null) {
            x2fVar.b(false);
        }
        wk5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        gj5 gj5Var = this.d4;
        if (gj5Var.getVisibility() == 0) {
            this.g4.G(gj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(true);
        }
        wk5 wk5Var = this.D1;
        x2f x2fVar = wk5Var.w;
        if (x2fVar != null) {
            x2fVar.b(true);
        }
        wk5Var.J = false;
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
            an.g(str);
            if (an.H3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof rx1) {
                z3 = ((rx1) eVar).pa();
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
                    str5 = yg2.W(this.R2) ? qo6.a0("VoipChannelInviteText", null, 2131742925, str4) : qo6.a0("VoipGroupInviteText", null, 2131742817, str4);
                }
                qk5 qk5Var = new qk5(this, getContext(), str5, str3, str4, str3);
                this.j2 = qk5Var;
                byte b = 7;
                qk5Var.m2 = new zo4(this, b);
                qk5Var.setOnDismissListener(new ji5(this, (byte) 2));
                an.i3(new ei5(this, b), !z3 ? 200L : 0L);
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
        qk5 qk5Var2 = new qk5(this, getContext(), str5, str3, str4, str3);
        this.j2 = qk5Var2;
        byte b2 = 7;
        qk5Var2.m2 = new zo4(this, b2);
        qk5Var2.setOnDismissListener(new ji5(this, (byte) 2));
        an.i3(new ei5(this, b2), !z3 ? 200L : 0L);
    }

    public final void l1() {
        wg2 wg2Var = this.S2;
        if (wg2Var == null || wg2Var.b == null) {
            return;
        }
        df dfVar = new df(3, null, getContext());
        dfVar.r(300L);
        zfd zfdVar = new zfd();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        zfdVar.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.S2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(zfdVar, new aq0((Object) this, (Object) dfVar, (Object) zfdVar, (byte) 29));
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ord.v0(null, ord.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = ord.Qg;
                t7Var.O(ord.v0(null, i, false), false);
                t7Var.O(ord.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(ord.v0(null, ord.Ng, false));
            }
            int v0 = ord.v0(null, ord.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, ord.v0(null, ord.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad  */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.view.View, vg0] */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], java.lang.String, krd, ve] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22, types: [java.lang.String, krd] */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v8, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v12, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        String str;
        ?? r14;
        TextView textView;
        int i2;
        String str2;
        String str3;
        ?? r142;
        int i3;
        String str4;
        int i4;
        EditText editText;
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            k5 k5Var = this.m1;
            TLObject b2 = j > 0 ? kq7.w1(k5Var.a).b2(Long.valueOf(j)) : kq7.w1(k5Var.a).O0(Long.valueOf(-j));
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
                int i5 = ord.Yg;
                df dfVar = alertDialog$Builder.a;
                dfVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = ord.Qg;
                qsd.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
                ?? frameLayout = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout);
                je0 je0Var = new je0((krd) null);
                je0Var.s(an.M(12.0f));
                ?? vg0Var = new vg0(getContext());
                vg0Var.setRoundRadius(an.M(20.0f));
                frameLayout.addView(vg0Var, tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                je0Var.o(b2);
                boolean z2 = b2 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) b2;
                    vg0Var.g(user, je0Var);
                    str = zfe.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) b2;
                    vg0Var.g(chat, je0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                kl4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((qo6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.R2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(qo6.M0(2131742847, null));
                    de9.q(null, null, 2131742848, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(qo6.M0(2131742866, null));
                    de9.q(null, null, 2131742867, new Object[]{str}, textView2);
                } else {
                    textView3.setText(qo6.M0(2131742790, null));
                    if (yg2.W(this.R2)) {
                        de9.q(null, null, 2131742909, new Object[]{str, str5}, textView2);
                    } else {
                        de9.q(null, null, 2131742791, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = qo6.a0;
                frameLayout.addView(textView3, tzg.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout.addView(textView2, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(qo6.M0(2131742756, null), new j04(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder.j(qo6.M0(2131742849, null), new hv0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(qo6.M0(2131752532, r14), r14);
                dfVar.k(ord.v0(r14, ord.dh, false));
                dfVar.show();
                if (i != 2 || (textView = (TextView) dfVar.d(-1)) == null) {
                    return;
                }
                qsd.X(textView, ord.eh, r14);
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
                this.a2.u0(new rx1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof rx1) && ((rx1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new rx1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            byte b4 = 10;
            if (i == 9) {
                e06 e06Var = this.Z3;
                if (e06Var == null || !e06Var.g()) {
                    TLRPC.User f = mfe.h(k5Var.a).f();
                    e06 e06Var2 = new e06(0, true, true);
                    this.Z3 = e06Var2;
                    e06Var2.L = true;
                    e06Var2.V = true;
                    e06Var2.K = true;
                    e06Var2.N = true;
                    e06Var2.W = true;
                    e06Var2.a = this.a2.O().getLastFragment();
                    e06 e06Var3 = this.Z3;
                    al5 al5Var = new al5(this, j);
                    this.a4 = al5Var;
                    e06Var3.b = al5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    e06Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ei5(this, b4), new h5(b3), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = dl.a;
                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? qo6.M0(2131743214, null) : qo6.M0(2131751382, null);
                final df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M0;
                dfVar2.X = qo6.M0(j > 0 ? 2131742841 : 2131751385, null);
                ?? frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                if (j < 0) {
                    long j2 = -j;
                    if (kq7.w1(i7).P0(j2) == null) {
                        z = 0;
                        kq7.w1(i7).j3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = ord.Qg;
                        qsd.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? qo6.M0(2131743214, null) : qo6.M0(2131751382, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(ord.R(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : e38.d4;
                        qj qjVar = new qj(i9, context, numberTextView);
                        InputFilter[] inputFilterArr = new InputFilter[1];
                        inputFilterArr[z] = qjVar;
                        editText2.setFilters(inputFilterArr);
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(ord.v0(null, ord.v6, z));
                        numberTextView.setImportantForAccessibility(2);
                        frameLayout2.addView(numberTextView, tzg.d(20, 20.0f, !qo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!qo6.a0 ? an.M(24.0f) : 0, an.M(8.0f), !qo6.a0 ? 0 : an.M(24.0f), an.M(8.0f));
                        editText2.addTextChangedListener(new rj(i9, numberTextView));
                        an.Y3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(frameLayout2);
                        final fh fhVar = new fh(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(qo6.M0(2131745508, null), fhVar);
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                        dfVar2.R = new rg(editText2, 1 == true ? 1 : 0);
                        frameLayout2.addView(editText2, tzg.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        an.J3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gh
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    df dfVar3 = dfVar2;
                                    if (dfVar3.isShowing()) {
                                        fhVar.o(dfVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        dfVar2.k(ord.v0(null, ord.dh, false));
                        dfVar2.show();
                        dfVar2.p(ord.v0(null, i8, false));
                        return;
                    }
                }
                z = 0;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = ord.Qg;
                qsd.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? qo6.M0(2131743214, null) : qo6.M0(2131751382, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(ord.R(context));
                editText22.setMaxLines(4);
                editText22.setRawInputType(147457);
                editText22.setImeOptions(6);
                if (j <= 0) {
                }
                qj qjVar2 = new qj(i9, context, numberTextView2);
                InputFilter[] inputFilterArr2 = new InputFilter[1];
                inputFilterArr2[z] = qjVar2;
                editText22.setFilters(inputFilterArr2);
                numberTextView2.setCenterAlign(true);
                numberTextView2.setTextSize(15);
                numberTextView2.setTextColor(ord.v0(null, ord.v6, z));
                numberTextView2.setImportantForAccessibility(2);
                frameLayout2.addView(numberTextView2, tzg.d(20, 20.0f, !qo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!qo6.a0 ? an.M(24.0f) : 0, an.M(8.0f), !qo6.a0 ? 0 : an.M(24.0f), an.M(8.0f));
                editText22.addTextChangedListener(new rj(i9, numberTextView2));
                an.Y3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(frameLayout2);
                final fh fhVar2 = new fh(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(qo6.M0(2131745508, null), fhVar2);
                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                dfVar2.R = new rg(editText22, 1 == true ? 1 : 0);
                frameLayout2.addView(editText22, tzg.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                an.J3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            df dfVar3 = dfVar2;
                            if (dfVar3.isShowing()) {
                                fhVar2.o(dfVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                dfVar2.k(ord.v0(null, ord.dh, false));
                dfVar2.show();
                dfVar2.p(ord.v0(null, i82, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, b2, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, yg2.H(groupCallParticipant));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = dl.a;
            if (dm3.D(j)) {
                TLRPC.User b22 = kq7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = kq7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742860;
                r142 = 0;
            } else {
                r142 = 0;
                i3 = 2131742859;
            }
            String M02 = qo6.M0(i3, r142);
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.V = M02;
            ?? j3 = de9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = ord.Qg;
            qsd.X(editText3, i11, r142);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(qo6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742858;
            }
            editText3.setHint(qo6.M0(i4, str4));
            editText3.setBackground(ord.R(context2));
            editText3.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                qsd.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(qo6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(qo6.M0(2131748671, null));
                editText.setBackground(ord.R(context2));
                editText.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
            } else {
                editText = null;
            }
            an.J3(editText3);
            j3.addView(editText3, tzg.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, tzg.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            ah ahVar = new ah(editText3, j, i10, editText4);
            alertDialog$Builder3.j(qo6.M0(2131745508, null), ahVar);
            alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
            byte b5 = 0;
            dfVar3.R = new bh(editText3, editText4, b5);
            dfVar3.k(ord.v0(null, ord.dh, false));
            dfVar3.show();
            dfVar3.p(ord.v0(null, i11, false));
            ch chVar = new ch(dfVar3, ahVar, b5);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(chVar);
            } else {
                editText3.setOnEditorActionListener(chVar);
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
    public final void o1(boolean z, do5 do5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        pm5 pm5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        pm5 pm5Var2;
        pm5 pm5Var3;
        float paddingLeft = this.b.getPaddingLeft() + an.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + an.M(14.0f);
        boolean z3 = this.P4;
        mj5 mj5Var = this.k1;
        yk5 yk5Var = this.I1;
        if (z3) {
            f2 = (yk5Var.getX() + (do5Var.getX() + do5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (yk5Var.getY() + (do5Var.getY() + do5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = do5Var.getAvatarImageView().getMeasuredHeight() / yk5Var.getMeasuredWidth();
            i = (int) ((do5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (mj5Var.H0.k(mj5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            wl5 wl5Var = this.M4;
            kj5 kj5Var = this.S3;
            if (wl5Var == null || !z2) {
                ul5 ul5Var = this.O4;
                if (ul5Var != null) {
                    pm5 pm5Var4 = this.N4;
                    gj5 gj5Var = this.d4;
                    if (pm5Var4 == null) {
                        float x = (kj5Var.getX() + (gj5Var.getX() + (this.O4.getX() + ul5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (kj5Var.getY() + (gj5Var.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / yk5Var.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (pm5Var = this.N4) != null) {
                            pm5Var.invalidate();
                            kj5Var.invalidate();
                            pm5 pm5Var5 = this.N4;
                            pm5Var5.h = false;
                            pm5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (kj5Var.getX() + (gj5Var.getX() + ul5Var.getX())) - paddingLeft;
                        f = (kj5Var.getY() + (gj5Var.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    pm5Var.invalidate();
                    kj5Var.invalidate();
                    pm5 pm5Var52 = this.N4;
                    pm5Var52.h = false;
                    pm5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (yk5Var.getX() + wl5Var.getX()) - paddingLeft;
                f = ((yk5Var.getY() + this.M4.getY()) + an.M(2.0f)) - paddingTop;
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
        lj5 lj5Var = this.s4;
        if (z) {
            oj5 oj5Var = this.r4;
            oj5Var.setScaleX(f7);
            oj5Var.setScaleY(f7);
            oj5Var.setTranslationX(f2);
            oj5Var.setTranslationY(f6);
            lj5Var.setAlpha(0.0f);
        }
        mj5Var.N(i2, i2);
        if (this.Y3) {
            qj5 qj5Var = this.T3;
            if (z) {
                qj5Var.setAlpha(0.0f);
            }
            g19.t(qj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        g19.t(lj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (pm5Var3 = this.N4) != null) {
            pm5Var3.h = false;
            pm5Var3.j(true);
            if (mj5Var.H0.k(mj5Var.getCurrentItem()) != 0) {
                lm5 lm5Var = this.N4.a;
                lm5Var.I = false;
                c = 0;
                lm5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hi5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pl5 pl5Var = pl5.this;
                        pl5Var.V3 = floatValue;
                        pl5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        oj5 oj5Var2 = pl5Var.r4;
                        oj5Var2.setScaleX(f8);
                        oj5Var2.setScaleY(f8);
                        oj5Var2.setTranslationX((1.0f - pl5Var.V3) * f2);
                        oj5Var2.setTranslationY((1.0f - pl5Var.V3) * f6);
                        if (!pl5Var.Y3) {
                            pl5Var.K4.setAlpha((int) (pl5Var.V3 * 100.0f));
                        }
                        pm5 pm5Var6 = pl5Var.N4;
                        if (pm5Var6 != null) {
                            pm5Var6.a.setRoundCorners((1.0f - pl5Var.V3) * an.M(8.0f));
                        }
                        oj5Var2.invalidate();
                        pl5Var.b.invalidate();
                        mj5 mj5Var2 = pl5Var.k1;
                        int i3 = (int) ((1.0f - pl5Var.V3) * i2);
                        mj5Var2.N(i3, i3);
                    }
                });
                this.R4 = e38.f(this.m1.a).p(new int[]{e38.d0, e38.a2, e38.C}, this.R4, true);
                pm5Var2 = this.M4 != null ? this.N4 : null;
                if (pm5Var2 != null) {
                    pm5Var2.f = true;
                }
                ofFloat.addListener(new oy((Object) this, (Object) pm5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(d93.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(d93.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    lm5 lm5Var2 = this.N4.a;
                    if (lm5Var2.I) {
                        lm5Var2.K.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hi5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl5 pl5Var = pl5.this;
                pl5Var.V3 = floatValue;
                pl5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                oj5 oj5Var2 = pl5Var.r4;
                oj5Var2.setScaleX(f8);
                oj5Var2.setScaleY(f8);
                oj5Var2.setTranslationX((1.0f - pl5Var.V3) * f2);
                oj5Var2.setTranslationY((1.0f - pl5Var.V3) * f6);
                if (!pl5Var.Y3) {
                    pl5Var.K4.setAlpha((int) (pl5Var.V3 * 100.0f));
                }
                pm5 pm5Var6 = pl5Var.N4;
                if (pm5Var6 != null) {
                    pm5Var6.a.setRoundCorners((1.0f - pl5Var.V3) * an.M(8.0f));
                }
                oj5Var2.invalidate();
                pl5Var.b.invalidate();
                mj5 mj5Var2 = pl5Var.k1;
                int i3 = (int) ((1.0f - pl5Var.V3) * i2);
                mj5Var2.N(i3, i3);
            }
        });
        this.R4 = e38.f(this.m1.a).p(new int[]{e38.d0, e38.a2, e38.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (pm5Var2 != null) {
        }
        ofFloat.addListener(new oy((Object) this, (Object) pm5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(d93.f);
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
        yk5 yk5Var = this.I1;
        if (yk5Var.getVisibility() == 0) {
            an.a4(yk5Var);
        }
        gj5 gj5Var = this.d4;
        if (gj5Var.getVisibility() == 0) {
            an.a4(gj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm5) arrayList.get(i)).j(true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        gk5 gk5Var = this.s2;
        if (gk5Var != null) {
            gk5Var.a(false, false);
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
            ((pm5) arrayList.get(i)).j(true);
        }
        gk5 gk5Var = this.s2;
        if (gk5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        gk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // d01, android.app.Dialog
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
        TLRPC.InputGroupCall h;
        this.z1.setText("");
        wg2 wg2Var = this.S2;
        if (wg2Var == null || wg2Var.b == null || (h = wg2Var.h(wg2Var.a)) == null) {
            return;
        }
        wg2 wg2Var2 = this.S2;
        long j = wg2Var2.b.id;
        TLRPC.Peer peer = wg2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? dm3.n(peer) : mfe.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        kj5 kj5Var = this.S3;
        float max = Math.max(f, kj5Var == null ? 0.0f : kj5Var.c);
        int i = ord.Sg;
        int v0 = ord.v0(null, i, false);
        int i2 = ord.Pg;
        int U0 = an.U0(f, 1.0f, v0, ord.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = an.U0(max, 1.0f, ord.v0(null, i, false), ord.v0(null, i2, false));
        int U02 = an.U0(f, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, ord.ch, false));
        dl5 dl5Var = this.h2;
        if (dl5Var != null) {
            dl5Var.j = U02;
            wb wbVar = dl5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        yk5 yk5Var = this.I1;
        yk5Var.setGlowColor(U02);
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
        int U03 = an.U0(f, 1.0f, ord.v0(null, ord.mh, false), ord.v0(null, ord.nh, false));
        this.s1.a(U03, U03);
        int U04 = an.U0(f, 1.0f, ord.v0(null, ord.Ug, false), ord.v0(null, ord.Xg, false));
        int U05 = an.U0(f, 1.0f, ord.v0(null, ord.Vg, false), ord.v0(null, ord.ah, false));
        int u0 = ord.u0(ord.xi, this.K0);
        int childCount = yk5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = yk5Var.getChildAt(i4);
            if (childAt instanceof xn5) {
                xn5 xn5Var = (xn5) childAt;
                if (c1()) {
                    xn5Var.a(u0, u0);
                } else {
                    xn5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof do5;
                ik5 ik5Var = this.G1;
                if (z) {
                    ((do5) childAt).f(ik5Var.getTag() != null ? ord.ah : ord.Vg, U05);
                } else if (childAt instanceof xl5) {
                    ((xl5) childAt).a(ik5Var.getTag() != null ? ord.ah : ord.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        yk5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        ahd ahdVar = new ahd();
        wg2 wg2Var = this.S2;
        ahdVar.call = wg2Var.h(wg2Var.a);
        ahdVar.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        jv3 jv3Var = Utilities.d;
        Objects.requireNonNull(jv3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(ahdVar, new ui2(jv3Var, b), new li5(this, b));
    }

    public final void s1(float f) {
        yk5 yk5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        pp9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        wg2 wg2Var = this.S2;
        if (wg2Var == null || (yk5Var = this.I1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(vh7.F1(this.t2))) == null) {
            return;
        }
        kj5 kj5Var = this.S3;
        if (kj5Var.b) {
            int i = 0;
            while (true) {
                gj5 gj5Var = this.d4;
                if (i >= gj5Var.getChildCount()) {
                    break;
                }
                ul5 ul5Var = (ul5) gj5Var.getChildAt(i);
                if (vh7.F1(ul5Var.getParticipant().peer) == vh7.F1(groupCallParticipant.peer)) {
                    ul5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (N = yk5Var.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof do5) {
                    ((do5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        kj5Var.i(groupCallParticipant, f * 15.0f);
    }

    @Override // d01, android.app.Dialog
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
        float M = f - an.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        kj5 kj5Var = this.S3;
        ej5 ej5Var = this.X2;
        bj5 bj5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - an.M(14.0f))));
            i = (int) (an.M(an.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = xr1.f(min, 0.1f, 1.2f, 1.0f);
            bj5Var.setScaleX(Math.max(0.9f, f3));
            bj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            bj5Var.setAlpha((1.0f - kj5Var.c) * Math.max(0.0f, f4));
            ej5Var.setScaleX(Math.max(0.9f, f3));
            ej5Var.setScaleY(Math.max(0.9f, f3));
            ej5Var.setAlpha((1.0f - kj5Var.c) * Math.max(0.0f, f4));
        } else {
            bj5Var.setScaleX(1.0f);
            bj5Var.setScaleY(1.0f);
            bj5Var.setAlpha(1.0f - kj5Var.c);
            ej5Var.setScaleX(1.0f);
            ej5Var.setScaleY(1.0f);
            ej5Var.setAlpha(1.0f - kj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(an.M(4.0f), (f - an.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(an.M(4.0f), (f - an.M(44.0f)) - f5));
        dk5 dk5Var = this.J1;
        if (dk5Var != null) {
            dk5Var.setTranslationY(Math.max(an.M(4.0f), (f - an.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (yg2.w(2, r35.R2) != false) goto L183;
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
        do5 do5Var;
        nl5 nl5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        oz5 m;
        oz5 m2;
        boolean z2;
        al5 al5Var;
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
                P0(true);
                return false;
            }
            tk5 tk5Var = this.T4;
            if (tk5Var != null) {
                tk5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof wl5) {
                wl5 wl5Var = (wl5) view;
                if (wl5Var.getParticipant() != this.S2.z) {
                    do5Var = new do5(wl5Var.getContext());
                    do5Var.e(this.m1, wl5Var.getParticipant().a, this.S2, vh7.F1(this.t2), null, false);
                    nn nnVar = do5Var.s;
                    if (nnVar != null) {
                        nnVar.f();
                    }
                    this.P4 = false;
                    this.M4 = wl5Var;
                    this.N4 = wl5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(do5Var, tzg.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (do5Var != null) {
                        boolean z4 = (t5 || u5 || an.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = do5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new os1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new fi5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            sk5 sk5Var = new sk5(getContext(), linearLayout, linearLayout2);
                            sk5Var.setMinimumWidth(an.M(240.0f));
                            sk5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = an.U0(this.M3, 1.0f, ord.v0(null, ord.Tg, false), ord.v0(null, ord.ch, false));
                            if (linearLayout2 == null || do5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                nl5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                sk5Var.addView(linearLayout2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                nl5Var = new nl5(this, getContext(), participant);
                                linearLayout2.addView(nl5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(an.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            sk5Var.addView(linearLayout, tzg.k(0.0f, nl5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            le leVar = new le(getContext(), sk5Var);
                            leVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(leVar, tzg.c(-2.0f, -2));
                            long F1 = vh7.F1(participant.peer);
                            nl5 nl5Var2 = nl5Var;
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
                            } else if (yg2.T(this.R2)) {
                                kq7 w1 = kq7.w1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                fv6 fv6Var = (fv6) w1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = fv6Var == null ? null : (TLRPC.ChannelParticipant) fv6Var.f(j2);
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
                                TLRPC.ChatFull P0 = kq7.w1(k5Var.a).P0(V0());
                                if (P0 != null && (chatParticipants = P0.participants) != null) {
                                    int size = chatParticipants.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i5);
                                        TLRPC.ChatFull chatFull = P0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            P0 = chatFull;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (do5Var.c()) {
                                if (c1() && do5Var.O) {
                                    str = null;
                                    w50.t(null, 2131742839, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(qo6.M0(do5Var.b.getImageReceiver().D() ? 2131742950 : 2131742687, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (F1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742952;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742862;
                                    }
                                    arrayList.add(qo6.M0(i4, str3));
                                } else {
                                    arrayList.add(qo6.M0(TextUtils.isEmpty(str4) ? 2131742951 : 2131742861, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (F1 > 0) {
                                    i3 = 2131742860;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742859;
                                }
                                arrayList.add(qo6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        w50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    w50.u(null, 2131742804, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(qo6.M0(2131742845, null));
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
                                    if (j3 != 0 && !yg2.m0(this.a, j3)) {
                                        w50.t(null, 2131742798, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            wg2 wg2Var = this.S2;
                                            if (wg2Var != null && (groupCall = wg2Var.b) != null && groupCall.creator) {
                                                w50.t(null, 2131742756, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                w50.t(null, 2131742796, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    w50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    w50.u(null, 2131742803, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !yg2.m0(this.a, j4)) {
                                        w50.u(null, 2131742798, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                w50.u(null, 2131742797, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = ord.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(ord.v0(null, i8, false), ord.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = ord.eh;
                                    c8Var.d(ord.v0(null, i9, false), ord.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(ord.v0(r52, ord.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new dh((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            leVar.addView(sk5Var, tzg.x(-2, -2, 51));
                            yk5 yk5Var = this.I1;
                            yk5Var.I0();
                            this.Q1.X = false;
                            this.L4 = do5Var;
                            do5Var.setAboutVisible(true);
                            this.b.invalidate();
                            yk5Var.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (F1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User b2 = kq7.w1(i10).b2(Long.valueOf(F1));
                                m = oz5.m(i11, 0, b2);
                                m2 = oz5.m(i11, 1, b2);
                                j = F1;
                                if (kq7.w1(this.a).c2(j) == null) {
                                    kq7.w1(this.a).t3(0, b2, false);
                                }
                            } else {
                                j = F1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat O0 = kq7.w1(i12).O0(Long.valueOf(-j));
                                m = oz5.m(i13, 0, O0);
                                m2 = oz5.m(i13, 1, O0);
                            }
                            pm5 pm5Var = this.N4;
                            boolean z7 = pm5Var != null && pm5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    vg0 avatarImageView = this.L4.getAvatarImageView();
                                    mj5 mj5Var = this.k1;
                                    mj5Var.setParentAvatarImage(avatarImageView);
                                    mj5Var.setHasActiveVideo(z7);
                                    mj5Var.M(j, true);
                                    mj5Var.setCreateThumbFromParent(true);
                                    mj5Var.H(null, m, m2, true);
                                    pm5 pm5Var2 = this.N4;
                                    if (pm5Var2 != null) {
                                        pm5Var2.h = true;
                                        pm5Var2.j(true);
                                    }
                                    if (vh7.F1(this.t2) == j && this.Z3 != null && (al5Var = this.a4) != null && (fileLocation = al5Var.c) != null) {
                                        mj5Var.A(al5Var.d, oz5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, tzg.c(-2.0f, -2));
                                this.Y3 = true;
                                qj5 qj5Var = this.T3;
                                if (qj5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - an.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -an.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(gr2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -an.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / e38.J2));
                                    qj5Var.setBackground(new BitmapDrawable(createBitmap));
                                    qj5Var.setAlpha(0.0f);
                                    qj5Var.setVisibility(0);
                                    qj5Var.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (nl5Var2 != null) {
                                    nl5Var2.invalidate();
                                }
                                o1(z8, do5Var);
                                ul5 ul5Var = this.O4;
                                if (ul5Var != null) {
                                    ul5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            tk5 tk5Var2 = new tk5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = tk5Var2;
                            tk5Var2.e = true;
                            tk5Var2.c = (short) 220;
                            tk5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            ul5 ul5Var2 = this.O4;
                            if (ul5Var2 != null) {
                                boolean z9 = t5;
                                kj5 kj5Var = this.S3;
                                gj5 gj5Var = this.d4;
                                if (z9) {
                                    x = an.M(32.0f) + (((int) (kj5Var.getX() + (gj5Var.getX() + ul5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (kj5Var.getY() + (gj5Var.getY() + this.O4.getY()))) - an.M(6.0f);
                                } else {
                                    int x2 = ((int) (kj5Var.getX() + (gj5Var.getX() + ul5Var2.getX()))) - an.M(14.0f);
                                    y = (int) ((kj5Var.getY() + (gj5Var.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((yk5Var.getX() + yk5Var.getMeasuredWidth()) + an.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = do5Var.getY() + yk5Var.getY();
                                    measuredHeight = do5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + yk5Var.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) yk5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(yk5Var, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, sp.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof ul5) {
                    ul5 ul5Var3 = (ul5) view;
                    if (ul5Var3.getParticipant() != this.S2.z.a) {
                        do5Var = new do5(ul5Var3.getContext());
                        do5Var.e(this.m1, ul5Var3.getParticipant(), this.S2, vh7.F1(this.t2), null, false);
                        nn nnVar2 = do5Var.s;
                        if (nnVar2 != null) {
                            nnVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = ul5Var3;
                        pm5 renderer = ul5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(do5Var, tzg.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    do5Var = (do5) view;
                    this.P4 = true;
                }
                if (do5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            os5 os5Var = new os5(8, null, getContext(), true);
            this.e2 = os5Var;
            os5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, tzg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = yg2.W(this.R2);
            os5 os5Var2 = this.e2;
            if (W) {
                os5Var2.setText(qo6.M0(2131742910, null));
            } else {
                os5Var2.setText(qo6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-an.m);
        this.e2.c(view);
    }

    public final void y1() {
        wg2 wg2Var = this.S2;
        if (wg2Var == null || wg2Var.b == null) {
            return;
        }
        ahd ahdVar = new ahd();
        wg2 wg2Var2 = this.S2;
        ahdVar.call = wg2Var2.h(wg2Var2.a);
        ahdVar.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        jv3 jv3Var = Utilities.d;
        Objects.requireNonNull(jv3Var);
        connectionsManager.sendRequestTyped(ahdVar, new ui2(jv3Var, (byte) 0), new li5(this, (byte) 1));
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0244 A[EDGE_INSN: B:119:0x0244->B:120:0x0244 BREAK  A[LOOP:2: B:94:0x0200->B:101:0x023f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ad A[LOOP:3: B:140:0x02a7->B:142:0x02ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d A[LOOP:1: B:88:0x019b->B:89:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0204  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(boolean z) {
        yk5 yk5Var;
        kl5 kl5Var;
        kj5 kj5Var;
        yk5 yk5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        yk5 yk5Var3;
        kj5 kj5Var2;
        boolean z3;
        gj5 gj5Var;
        ?? r0;
        ?? r8;
        wg2 wg2Var;
        boolean z4;
        xg2 xg2Var;
        xg2 xg2Var2;
        pp9 J;
        kc5 kc5Var;
        pl5 pl5Var = this;
        kl5 kl5Var2 = pl5Var.H1;
        kj5 kj5Var3 = pl5Var.S3;
        if (kj5Var3 == null || (yk5Var = pl5Var.I1) == null || pl5Var.S2 == null || pl5Var.k2) {
            return;
        }
        byte b = 1;
        if (kj5Var3.b) {
            kj5Var3.setVisibleParticipant(true);
        }
        long F1 = vh7.F1(pl5Var.S2.J);
        if (F1 != vh7.F1(pl5Var.t2) && pl5Var.S2.d.f(F1) != null) {
            pl5Var.t2 = pl5Var.S2.J;
        }
        int childCount = yk5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = yk5Var.getChildAt(i8);
            pp9 J2 = yk5Var.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = pl5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(pl5Var.S2.f);
        } else if (kj5Var3.b) {
            arrayList3.addAll(pl5Var.S2.f);
            xg2 xg2Var3 = kj5Var3.e;
            if (xg2Var3 != null) {
                arrayList3.remove(xg2Var3);
            }
        }
        if (yk5Var.getItemAnimator() != null && !z) {
            yk5Var.setItemAnimator(null);
        } else if (yk5Var.getItemAnimator() == null && z) {
            yk5Var.setItemAnimator(pl5Var.P1);
        }
        try {
            kc5Var = new kc5(kl5Var2, b);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    kl5Var = kl5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                kl5Var = kl5Var2;
                yk5Var2 = yk5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                kj5Var = kj5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            kl5Var = kl5Var2;
            kj5Var = kj5Var3;
            yk5Var2 = yk5Var;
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
                        kj5Var = kj5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        kj5Var = kj5Var3;
                    }
                    try {
                        yk5Var2 = yk5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        pl5Var = this;
                                        kl5Var = kl5Var2;
                                        try {
                                            pl5Var.t1(kl5Var2.O, kl5Var2.x, kl5Var2.d, kl5Var2.e, kl5Var2.f, kl5Var2.h, kl5Var2.n, kl5Var2.r, kl5Var2.s, kl5Var2.w, kl5Var2.K, kl5Var2.L, kl5Var2.M, kl5Var2.N, kl5Var2.y, kl5Var2.H);
                                            kl5Var.E();
                                            z2 = true;
                                            try {
                                                re8.a(pl5Var.k5, true).b(kc5Var);
                                            } catch (Exception e5) {
                                                e = e5;
                                                mk4.g(e, z2);
                                                kl5Var.f();
                                                ArrayList arrayList4 = pl5Var.S2.e;
                                                size = arrayList4.size();
                                                while (i3 < size) {
                                                }
                                                if (view != null) {
                                                }
                                                ArrayList arrayList5 = pl5Var.w2;
                                                arrayList5.clear();
                                                arrayList5.addAll(pl5Var.S2.g);
                                                ArrayList arrayList6 = pl5Var.x2;
                                                arrayList6.clear();
                                                arrayList2 = arrayList;
                                                arrayList6.addAll(arrayList2);
                                                ArrayList arrayList7 = pl5Var.y2;
                                                arrayList7.clear();
                                                arrayList7.addAll(pl5Var.S2.j);
                                                ArrayList arrayList8 = pl5Var.z2;
                                                arrayList8.clear();
                                                arrayList8.addAll(pl5Var.S2.m);
                                                ArrayList arrayList9 = pl5Var.A2;
                                                arrayList9.clear();
                                                arrayList9.addAll(pl5Var.S2.l);
                                                kl5 kl5Var3 = kl5Var;
                                                pl5Var.B2 = kl5Var3.J;
                                                i4 = i;
                                                i5 = 0;
                                                while (true) {
                                                    yk5Var3 = yk5Var2;
                                                    if (i5 < i4) {
                                                    }
                                                    i5++;
                                                    yk5Var2 = yk5Var3;
                                                }
                                                boolean c = kj5Var.c();
                                                kj5Var2 = kj5Var;
                                                if (kj5Var2.b) {
                                                    if (!arrayList2.isEmpty()) {
                                                    }
                                                    vl5 vl5Var = pl5Var.g4;
                                                    gj5Var = pl5Var.d4;
                                                    vl5Var.G(gj5Var, z2);
                                                    if (gj5Var.getVisibility() == 0) {
                                                    }
                                                    if (u5) {
                                                    }
                                                    if (yk5Var3.getVisibility() == 0) {
                                                    }
                                                    r0 = pl5Var.R3;
                                                    r0.clear();
                                                    r0.addAll(pl5Var.Q3);
                                                    while (r8 < r0.size()) {
                                                    }
                                                    wg2Var = pl5Var.S2;
                                                    if (wg2Var != null) {
                                                    }
                                                    wg2 wg2Var2 = pl5Var.S2;
                                                    if (wg2Var2 != null) {
                                                    }
                                                    pl5Var.q5.a(z4, z);
                                                    if (z4 == pl5Var.x4) {
                                                    }
                                                }
                                                z3 = false;
                                                vl5 vl5Var2 = pl5Var.g4;
                                                gj5Var = pl5Var.d4;
                                                vl5Var2.G(gj5Var, z2);
                                                if (gj5Var.getVisibility() == 0) {
                                                }
                                                if (u5) {
                                                }
                                                if (yk5Var3.getVisibility() == 0) {
                                                }
                                                r0 = pl5Var.R3;
                                                r0.clear();
                                                r0.addAll(pl5Var.Q3);
                                                while (r8 < r0.size()) {
                                                }
                                                wg2Var = pl5Var.S2;
                                                if (wg2Var != null) {
                                                }
                                                wg2 wg2Var22 = pl5Var.S2;
                                                if (wg2Var22 != null) {
                                                }
                                                pl5Var.q5.a(z4, z);
                                                if (z4 == pl5Var.x4) {
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = true;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        pl5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        kl5Var = kl5Var2;
                                        mk4.g(e, z2);
                                        kl5Var.f();
                                        ArrayList arrayList42 = pl5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = pl5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(pl5Var.S2.g);
                                        ArrayList arrayList62 = pl5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = pl5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(pl5Var.S2.j);
                                        ArrayList arrayList82 = pl5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(pl5Var.S2.m);
                                        ArrayList arrayList92 = pl5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(pl5Var.S2.l);
                                        kl5 kl5Var32 = kl5Var;
                                        pl5Var.B2 = kl5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            yk5Var3 = yk5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            yk5Var2 = yk5Var3;
                                        }
                                        boolean c2 = kj5Var.c();
                                        kj5Var2 = kj5Var;
                                        if (kj5Var2.b) {
                                        }
                                        z3 = false;
                                        vl5 vl5Var22 = pl5Var.g4;
                                        gj5Var = pl5Var.d4;
                                        vl5Var22.G(gj5Var, z2);
                                        if (gj5Var.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (yk5Var3.getVisibility() == 0) {
                                        }
                                        r0 = pl5Var.R3;
                                        r0.clear();
                                        r0.addAll(pl5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        wg2Var = pl5Var.S2;
                                        if (wg2Var != null) {
                                        }
                                        wg2 wg2Var222 = pl5Var.S2;
                                        if (wg2Var222 != null) {
                                        }
                                        pl5Var.q5.a(z4, z);
                                        if (z4 == pl5Var.x4) {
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
                            kl5Var = kl5Var2;
                            mk4.g(e, z2);
                            kl5Var.f();
                            ArrayList arrayList422 = pl5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = pl5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(pl5Var.S2.g);
                            ArrayList arrayList622 = pl5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = pl5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(pl5Var.S2.j);
                            ArrayList arrayList822 = pl5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(pl5Var.S2.m);
                            ArrayList arrayList922 = pl5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(pl5Var.S2.l);
                            kl5 kl5Var322 = kl5Var;
                            pl5Var.B2 = kl5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                yk5Var3 = yk5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                yk5Var2 = yk5Var3;
                            }
                            boolean c22 = kj5Var.c();
                            kj5Var2 = kj5Var;
                            if (kj5Var2.b) {
                            }
                            z3 = false;
                            vl5 vl5Var222 = pl5Var.g4;
                            gj5Var = pl5Var.d4;
                            vl5Var222.G(gj5Var, z2);
                            if (gj5Var.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (yk5Var3.getVisibility() == 0) {
                            }
                            r0 = pl5Var.R3;
                            r0.clear();
                            r0.addAll(pl5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            wg2Var = pl5Var.S2;
                            if (wg2Var != null) {
                            }
                            wg2 wg2Var2222 = pl5Var.S2;
                            if (wg2Var2222 != null) {
                            }
                            pl5Var.q5.a(z4, z);
                            if (z4 == pl5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        yk5Var2 = yk5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        kl5Var = kl5Var2;
                        mk4.g(e, z2);
                        kl5Var.f();
                        ArrayList arrayList4222 = pl5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = pl5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(pl5Var.S2.g);
                        ArrayList arrayList6222 = pl5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = pl5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(pl5Var.S2.j);
                        ArrayList arrayList8222 = pl5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(pl5Var.S2.m);
                        ArrayList arrayList9222 = pl5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(pl5Var.S2.l);
                        kl5 kl5Var3222 = kl5Var;
                        pl5Var.B2 = kl5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            yk5Var3 = yk5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            yk5Var2 = yk5Var3;
                        }
                        boolean c222 = kj5Var.c();
                        kj5Var2 = kj5Var;
                        if (kj5Var2.b) {
                        }
                        z3 = false;
                        vl5 vl5Var2222 = pl5Var.g4;
                        gj5Var = pl5Var.d4;
                        vl5Var2222.G(gj5Var, z2);
                        if (gj5Var.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (yk5Var3.getVisibility() == 0) {
                        }
                        r0 = pl5Var.R3;
                        r0.clear();
                        r0.addAll(pl5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        wg2Var = pl5Var.S2;
                        if (wg2Var != null) {
                        }
                        wg2 wg2Var22222 = pl5Var.S2;
                        if (wg2Var22222 != null) {
                        }
                        pl5Var.q5.a(z4, z);
                        if (z4 == pl5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    kj5Var = kj5Var3;
                    yk5Var2 = yk5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                kl5Var = kl5Var2;
                arrayList = arrayList3;
                i2 = i7;
                kj5Var = kj5Var3;
                yk5Var2 = yk5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            kl5Var = kl5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            kj5Var = kj5Var3;
            yk5Var2 = yk5Var;
            mk4.g(e, z2);
            kl5Var.f();
            ArrayList arrayList42222 = pl5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = pl5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(pl5Var.S2.g);
            ArrayList arrayList62222 = pl5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = pl5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(pl5Var.S2.j);
            ArrayList arrayList82222 = pl5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(pl5Var.S2.m);
            ArrayList arrayList92222 = pl5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(pl5Var.S2.l);
            kl5 kl5Var32222 = kl5Var;
            pl5Var.B2 = kl5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                yk5Var3 = yk5Var2;
                if (i5 < i4) {
                }
                i5++;
                yk5Var2 = yk5Var3;
            }
            boolean c2222 = kj5Var.c();
            kj5Var2 = kj5Var;
            if (kj5Var2.b) {
            }
            z3 = false;
            vl5 vl5Var22222 = pl5Var.g4;
            gj5Var = pl5Var.d4;
            vl5Var22222.G(gj5Var, z2);
            if (gj5Var.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (yk5Var3.getVisibility() == 0) {
            }
            r0 = pl5Var.R3;
            r0.clear();
            r0.addAll(pl5Var.Q3);
            while (r8 < r0.size()) {
            }
            wg2Var = pl5Var.S2;
            if (wg2Var != null) {
            }
            wg2 wg2Var222222 = pl5Var.S2;
            if (wg2Var222222 != null) {
            }
            pl5Var.q5.a(z4, z);
            if (z4 == pl5Var.x4) {
            }
        }
        ArrayList arrayList422222 = pl5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            pl5Var.Q1.g1(i2, view.getTop() - yk5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = pl5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(pl5Var.S2.g);
        ArrayList arrayList622222 = pl5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = pl5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(pl5Var.S2.j);
        ArrayList arrayList822222 = pl5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(pl5Var.S2.m);
        ArrayList arrayList922222 = pl5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(pl5Var.S2.l);
        kl5 kl5Var322222 = kl5Var;
        pl5Var.B2 = kl5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            yk5Var3 = yk5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = yk5Var3.getChildAt(i5);
            if (((childAt2 instanceof do5) || (childAt2 instanceof xl5)) && (J = yk5Var3.J(childAt2)) != null) {
                if (childAt2 instanceof do5) {
                    ((do5) childAt2).setDrawDivider(J.b() != kl5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((xl5) childAt2).setDrawDivider(J.b() != kl5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            yk5Var2 = yk5Var3;
        }
        boolean c22222 = kj5Var.c();
        kj5Var2 = kj5Var;
        if (kj5Var2.b && (xg2Var2 = kj5Var2.e) != null && !wg2.E(xg2Var2.a, xg2Var2.b, pl5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                pl5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                pl5Var.R0((xg2) arrayList2.get(0));
            }
            vl5 vl5Var222222 = pl5Var.g4;
            gj5Var = pl5Var.d4;
            vl5Var222222.G(gj5Var, z2);
            if (gj5Var.getVisibility() == 0) {
                an.a4(gj5Var);
            }
            if (u5) {
                pl5Var.f4.I(pl5Var.e4, z2);
            }
            if (yk5Var3.getVisibility() == 0) {
                an.a4(yk5Var3);
            }
            r0 = pl5Var.R3;
            r0.clear();
            r0.addAll(pl5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((pm5) r0.get(r8)).j(z2);
            }
            wg2Var = pl5Var.S2;
            if (wg2Var != null && kj5Var2.b && (xg2Var = kj5Var2.e) != null) {
                wg2Var.d.f(vh7.F1(xg2Var.a.peer));
            }
            wg2 wg2Var2222222 = pl5Var.S2;
            z4 = (wg2Var2222222 != null || wg2Var2222222.f.isEmpty()) ? z3 : z2;
            pl5Var.q5.a(z4, z);
            if (z4 == pl5Var.x4) {
                pl5Var.x4 = z4;
                if (u5) {
                    pl5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        vl5 vl5Var2222222 = pl5Var.g4;
        gj5Var = pl5Var.d4;
        vl5Var2222222.G(gj5Var, z2);
        if (gj5Var.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (yk5Var3.getVisibility() == 0) {
        }
        r0 = pl5Var.R3;
        r0.clear();
        r0.addAll(pl5Var.Q3);
        while (r8 < r0.size()) {
        }
        wg2Var = pl5Var.S2;
        if (wg2Var != null) {
            wg2Var.d.f(vh7.F1(xg2Var.a.peer));
        }
        wg2 wg2Var22222222 = pl5Var.S2;
        if (wg2Var22222222 != null) {
        }
        pl5Var.q5.a(z4, z);
        if (z4 == pl5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        wg2 wg2Var = this.S2;
        ate ateVar = this.t1;
        ate ateVar2 = this.p1;
        ate ateVar3 = this.r1;
        ate ateVar4 = this.o1;
        ate ateVar5 = this.q1;
        ate ateVar6 = this.s1;
        ate ateVar7 = this.u1;
        xi5 xi5Var = this.n1;
        boolean z7 = false;
        if (wg2Var == null || wg2Var.k()) {
            xi5Var.c(ateVar7, this.N2 > 0.1f, z);
            xi5Var.c(ateVar6, this.N2 > 0.1f, z);
            xi5Var.c(ateVar3, this.N2 > 0.1f, z);
            xi5Var.c(ateVar5, false, z);
            xi5Var.c(ateVar4, false, z);
            xi5Var.c(ateVar2, false, z);
            xi5Var.c(ateVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(vh7.F1(this.t2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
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
        xi5Var.c(ateVar7, true, z);
        xi5Var.c(ateVar6, true, z);
        xi5Var.c(ateVar5, z4, z);
        xi5Var.c(ateVar4, z7, z);
        xi5Var.c(ateVar3, z3, z);
        xi5Var.c(ateVar2, z5, z);
        xi5Var.c(ateVar, z2, z);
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

    @Override // ag4
    public final void e0(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

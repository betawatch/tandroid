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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class td5 extends qy0 implements ut7, VoIPService.StateListener, wa4 {
    public static td5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final zc5 A1;
    public final d99 A2;
    public float A3;
    public boolean A4;
    public final ao B1;
    public boolean B2;
    public sd5 B3;
    public boolean B4;
    public final hb5 C1;
    public final kl0 C2;
    public sd5 C3;
    public RenderNode C4;
    public final mc5 D1;
    public final kl0 D2;
    public long D3;
    public float D4;
    public final od5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final bd5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final hc5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final cc5 H4;
    public final fc5 I1;
    public final Matrix I2;
    public int I3;
    public ig5 I4;
    public final tta J1;
    public final Paint J2;
    public float J3;
    public ae5 J4;
    public final ad5 K1;
    public float K2;
    public int K3;
    public te5 K4;
    public final tta L1;
    public float L2;
    public boolean L3;
    public yd5 L4;
    public final jd5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final zg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public qe2 P2;
    public final ob5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ub5 Q3;
    public wc5 Q4;
    public final ne5 R1;
    public final String R2;
    public final ic5 R3;
    public int R4;
    public final int S1;
    public final pd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final fb5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ib5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public is5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ed5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final t7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final t7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final c8 a3;
    public final kb5 a4;
    public int a5;
    public vk5 b2;
    public final c8 b3;
    public final ce9 b4;
    public int b5;
    public vk5 c2;
    public final c8 c3;
    public final bg5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final zd5 d4;
    public int d5;
    public hd5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final jd6 f3;
    public final mf1 f4;
    public int f5;
    public tc5 g2;
    public final ld6 g3;
    public boolean g4;
    public int g5;
    public final qb5 h1;
    public boolean h2;
    public final id6 h3;
    public final ArrayList h4;
    public final xc5 h5;
    public final va5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final ga5 j4;
    public Integer j5;
    public final bb5 k1;
    public boolean k2;
    public final c8 k3;
    public final gb5 k4;
    public final in0 k5;
    public final juc l1;
    public final RectF l2;
    public final c8 l3;
    public final no3 l4;
    public final in0 l5;
    public final juc m1;
    public boolean m2;
    public final c8 m3;
    public final ga5 m4;
    public final xa4 m5;
    public final juc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final in0 n5;
    public final juc o1;
    public float o2;
    public final c8 o3;
    public final sb5 o4;
    public final juc p1;
    public kc5 p2;
    public final c8 p3;
    public final pb5 p4;
    public final juc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final juc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final cb5 s1;
    public final Paint s2;
    public final ibd s3;
    public final d99 s4;
    public final Paint t1;
    public final ArrayList t2;
    public ga5 t3;
    public byte t4;
    public final bc5 u1;
    public final ArrayList u2;
    public bi5 u3;
    public boolean u4;
    public final ac5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final yb5 w1;
    public final ArrayList w2;
    public boolean w3;
    public final View w4;
    public final ImageView x1;
    public final ArrayList x2;
    public final Paint x3;
    public GradientDrawable x4;
    public final ImageView y1;
    public int y2;
    public final Paint y3;
    public final int[] y4;
    public ib9 z1;
    public final d99 z2;
    public final sd5[] z3;
    public final lb5 z4;

    public td5(final LaunchActivity launchActivity, k5 k5Var, qe2 qe2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((nvb) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.t1 = new Paint(1);
        this.Y1 = new UndoView[2];
        this.f2 = new ArrayList();
        this.l2 = new RectF();
        this.s2 = new Paint(1);
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.s3 = new ibd(new ga5(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new sd5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new mf1();
        this.h4 = new ArrayList();
        this.j4 = new ga5(this, b);
        this.k4 = new gb5(this);
        this.l4 = new no3((byte) 13);
        this.m4 = new ga5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new xc5(this);
        n63 n63Var = n63.f;
        this.k5 = new in0(2, this, n63Var, 350L);
        this.l5 = new in0(3, this, n63Var, 220L, true);
        this.m5 = new xa4(4, this, n63Var, 350L);
        final td5 td5Var = this;
        td5Var.n5 = new in0(5, this, n63Var, 350L);
        ul.T(td5Var.getWindow());
        td5Var.Q0 = true;
        td5Var.j1 = k5Var;
        td5Var.P2 = qe2Var;
        td5Var.N2 = inputPeer;
        td5Var.O2 = chat;
        td5Var.R2 = str;
        td5Var.a = k5Var.a;
        td5Var.Q2 = z;
        td5Var.H0 = new a83();
        td5Var.O0 = true;
        td5Var.P0 = true;
        td5Var.S1 = qh7.s1(td5Var.a).n4.F.f();
        td5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        td5Var.x0 = new rb5(td5Var);
        td5Var.r = true;
        td5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            td5Var.getWindow().setNavigationBarColor(-16777216);
        }
        td5Var.s = true;
        td5Var.E0 = -1;
        td5Var.H4 = new cc5(td5Var);
        td5Var.setOnDismissListener(new ma5(td5Var, b));
        td5Var.o0 = (byte) 75;
        od5 od5Var = new od5(td5Var, launchActivity);
        td5Var.E1 = od5Var;
        bj2 bj2Var = new bj2(true);
        int i2 = svb.fh;
        bj2Var.b(svb.v0(i2));
        bj2Var.d();
        mc5 mc5Var = new mc5(td5Var, launchActivity, bj2Var);
        td5Var.D1 = mc5Var;
        mc5Var.setSubtitle("");
        mc5Var.getSubtitleTextView().setVisibility(0);
        mc5Var.v();
        mc5Var.getAdditionalSubtitleTextView().setPadding(ul.M(24.0f), 0, 0, 0);
        ul.S3(1.0f, mc5Var.getAdditionalSubtitleTextView(), td5Var.i4, false);
        mc5Var.getAdditionalSubtitleTextView().setTextColor(svb.v0(i2));
        int i3 = svb.ah;
        qwb.l(mc5Var, 6, i3, null);
        mc5Var.setBackButtonImage(R.drawable.ic_ab_back);
        mc5Var.setOccupyStatusBar(false);
        mc5Var.setAllowOverlayTitle(false);
        int i4 = svb.Wg;
        qwb.l(mc5Var, 1, i4, null);
        qwb.l(mc5Var, 3, svb.z8, null);
        qwb.c(mc5Var, i4);
        qwb.l(mc5Var, 6, i3, null);
        mc5Var.setActionBarMenuOnItemClick(new uc5(td5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            td5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                td5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                td5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                td5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ha5(td5Var, (byte) 2);
        k5Var.c().b(td5Var, yt7.x2);
        k5Var.c().b(td5Var, yt7.O0);
        k5Var.c().b(td5Var, yt7.V);
        k5Var.c().b(td5Var, yt7.w1);
        k5Var.c().b(td5Var, yt7.C2);
        k5Var.c().b(td5Var, yt7.G0);
        k5Var.c().b(td5Var, yt7.l0);
        k5Var.c().b(td5Var, 2);
        k5Var.c().b(td5Var, yt7.A2);
        k5Var.c().b(td5Var, yt7.z2);
        k5Var.c().b(td5Var, yt7.V3);
        yt7.e().b(td5Var, yt7.S4);
        yt7.e().b(td5Var, yt7.E2);
        td5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        d99 d99Var = new d99(R.raw.voip_filled, ul.M(46.0f), ul.M(46.0f), true, null);
        td5Var.z2 = d99Var;
        td5Var.A2 = new d99(R.raw.hand_2, ul.M(46.0f), ul.M(46.0f), true, null);
        zc5 zc5Var = new zc5(td5Var, launchActivity);
        td5Var.A1 = zc5Var;
        td5Var.b = zc5Var;
        zc5Var.setClipToPadding(false);
        td5Var.b.setFocusable(true);
        td5Var.b.setFocusableInTouchMode(true);
        td5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = td5Var.b;
        int i5 = td5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        td5Var.b.setKeepScreenOn(true);
        td5Var.b.setClipChildren(false);
        td5Var.O1 = new ImageReceiver(td5Var.b);
        if (inputPeer != null) {
            tta ttaVar = new tta(launchActivity);
            td5Var.J1 = ttaVar;
            ttaVar.setGravity(17);
            ttaVar.setTextColor(-1);
            ttaVar.setTypeface(ul.o());
            ttaVar.setTextSize(18);
            ttaVar.k(fg6.L0(2131743029));
            td5Var.b.addView(ttaVar, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ad5 ad5Var = new ad5(td5Var, launchActivity);
            td5Var.K1 = ad5Var;
            ad5Var.setGravity(17);
            ad5Var.setTextColor(-1);
            ad5Var.setTypeface(ul.o());
            ad5Var.setTextSize(60);
            td5Var.b.addView(ad5Var, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            tta ttaVar2 = new tta(launchActivity);
            td5Var.L1 = ttaVar2;
            ttaVar2.setGravity(17);
            ttaVar2.setTextColor(-1);
            ttaVar2.setTypeface(ul.o());
            ttaVar2.setTextSize(18);
            td5Var.b.addView(ttaVar2, n0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        bd5 bd5Var = new bd5(td5Var, launchActivity);
        td5Var.F1 = bd5Var;
        bd5Var.setClipToPadding(false);
        bd5Var.setClipChildren(false);
        jd5 jd5Var = new jd5(td5Var);
        td5Var.M1 = jd5Var;
        jd5Var.o = n63Var;
        jd5Var.d = (short) 350;
        jd5Var.c = (short) 350;
        jd5Var.e = (short) 350;
        jd5Var.C = false;
        bd5Var.setItemAnimator(jd5Var);
        bd5Var.setOnScrollListener(new cd5(td5Var));
        bd5Var.setVerticalScrollBarEnabled(false);
        td5Var.getContext();
        zg4 zg4Var = new zg4(q5 ? 6 : 2, bd5Var);
        td5Var.N1 = zg4Var;
        bd5Var.setLayoutManager(zg4Var);
        va5 va5Var = new va5(td5Var);
        td5Var.i1 = va5Var;
        zg4Var.O = va5Var;
        bd5Var.i(new wa5(td5Var));
        zg4Var.W = false;
        td5Var.b.addView(bd5Var, n0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        bd5Var.setAdapter(od5Var);
        bd5Var.setTopBottomSelectorRadius(13);
        qwb.I(svb.Tg, bd5Var);
        bd5Var.setOnItemClickListener(new gw2((Object) td5Var, (Object) launchActivity, (Object) qe2Var, (byte) 13));
        bd5Var.setOnItemLongClickListener(new ha5(td5Var, (byte) 3));
        ce9 ce9Var = new ce9(launchActivity);
        td5Var.b4 = ce9Var;
        td5Var.b.addView(ce9Var, n0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        bg5 bg5Var = new bg5(qe2Var, td5Var.a, td5Var);
        td5Var.c4 = bg5Var;
        ce9Var.setAdapter(bg5Var);
        ba5 ba5Var = new ba5(6, false);
        ce9Var.setLayoutManager(ba5Var);
        ba5Var.O = new ya5(td5Var);
        final byte b2 = 1;
        ce9Var.setOnItemClickListener(new qd9(td5Var) { // from class: fa5
            public final /* synthetic */ td5 b;

            {
                this.b = td5Var;
            }

            @Override // qd9
            public final void d(int i6, View view) {
                byte b3 = b2;
                td5 td5Var2 = this.b;
                switch (b3) {
                    case 0:
                        yd5 yd5Var = (yd5) view;
                        if (yd5Var.getVideoParticipant() != null) {
                            td5Var2.Q0(yd5Var.getVideoParticipant());
                            break;
                        } else {
                            td5Var2.Q0(new re2(yd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ae5 ae5Var = (ae5) view;
                        if (ae5Var.getParticipant() != null) {
                            td5Var2.Q0(ae5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ee3 ee3Var = new ee3();
        ee3Var.C = false;
        ee3Var.o = n63Var;
        ee3Var.d = (short) 350;
        ee3Var.c = (short) 350;
        ee3Var.e = (short) 350;
        ce9Var.setItemAnimator(new za5(td5Var));
        ce9Var.setOnScrollListener(new ab5(td5Var));
        bg5Var.H(ce9Var, false, false);
        ce9Var.setVisibility(8);
        bb5 bb5Var = new bb5(td5Var, launchActivity);
        td5Var.k1 = bb5Var;
        int v0 = svb.v0(svb.yh);
        int red = Color.red(v0);
        int green = Color.green(v0);
        int blue = Color.blue(v0);
        td5Var.I2 = new Matrix();
        td5Var.H2 = new RadialGradient(0.0f, 0.0f, ul.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        td5Var.J2 = paint;
        paint.setShader(td5Var.H2);
        kl0 kl0Var = new kl0(9);
        td5Var.C2 = kl0Var;
        kl0 kl0Var2 = new kl0(12);
        td5Var.D2 = kl0Var2;
        kl0Var.a = ul.M(62.0f) * 0.45454547f;
        kl0Var.b = ul.M(72.0f) * 0.45454547f;
        kl0Var.b();
        kl0Var2.a = ul.M(65.0f) * 0.45454547f;
        kl0Var2.b = ul.M(75.0f) * 0.45454547f;
        kl0Var2.b();
        int i6 = svb.xh;
        kl0Var.d.setColor(qo2.o(svb.v0(i6), 38));
        kl0Var2.d.setColor(qo2.o(svb.v0(i6), 76));
        juc jucVar = new juc(launchActivity, 50.0f);
        td5Var.o1 = jucVar;
        jucVar.setCheckable(true);
        jucVar.setTextSize(12);
        bb5Var.a(jucVar);
        jucVar.setOnClickListener(new ea5(td5Var, (byte) 6));
        juc jucVar2 = new juc(launchActivity, 50.0f);
        td5Var.n1 = jucVar2;
        jucVar2.setCheckable(true);
        jucVar2.setTextSize(12);
        jucVar2.d(false, false);
        jucVar2.setCrossOffset(-ul.O(3.5f));
        jucVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, fg6.L0(2131743083), false, false);
        juc jucVar3 = new juc(launchActivity, 50.0f);
        td5Var.l1 = jucVar3;
        jucVar3.setCheckable(true);
        jucVar3.setTextSize(12);
        jucVar3.d(false, false);
        g99 g99Var = new g99(launchActivity);
        jucVar3.addView(g99Var, n0f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        d99 d99Var2 = new d99(R.raw.camera_flip, ul.M(24.0f), ul.M(24.0f), true, null);
        td5Var.s4 = d99Var2;
        g99Var.setAnimation(d99Var2);
        jucVar3.setOnClickListener(new ea5(td5Var, (byte) 9));
        bb5Var.a(jucVar3);
        juc jucVar4 = new juc(launchActivity, 50.0f);
        td5Var.m1 = jucVar4;
        jucVar4.setCheckable(true);
        jucVar4.setTextSize(12);
        jucVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        td5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        td5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        jucVar4.addView(imageView, n0f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        jucVar4.setOnClickListener(new ea5(td5Var, (byte) 10));
        bb5Var.a(jucVar4);
        bb5Var.a(jucVar2);
        juc jucVar5 = new juc(launchActivity, 50.0f);
        td5Var.p1 = jucVar5;
        jucVar5.setTextSize(12);
        jucVar5.c(R.drawable.calls_decline, -1, svb.v0(svb.sh), 0.3f, false, fg6.L0(2131742958), false, false);
        final byte b3 = 1;
        jucVar5.setOnClickListener(new View.OnClickListener(td5Var) { // from class: la5
            public final /* synthetic */ td5 b;

            {
                this.b = td5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                td5 td5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = td5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            td5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, yt7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                td5Var2.G1(true, false);
                                td5Var2.F1(false);
                                td5Var2.P2.B();
                                td5Var2.y0(true);
                                td5Var2.k1.requestLayout();
                                break;
                            } else {
                                td5Var2.Y1[0].d(1, false);
                                if (td5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    kc5 kc5Var = new kc5(td5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    td5Var2.p2 = kc5Var;
                                    kc5Var.setBottomPadding(td5Var2.b.getPaddingBottom());
                                    td5Var2.c.addView(td5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ob5 ob5Var = td5Var2.P3;
                        lw3 lw3Var = ob5Var.i0;
                        if (ob5Var.h0) {
                            ul.r(lw3Var);
                        }
                        ul.f3(lw3Var, 3000L);
                        ob5Var.h0 = true;
                        qe2 qe2Var2 = td5Var2.P2;
                        if (qe2Var2 != null && !qe2Var2.k()) {
                            td5Var2.z1();
                            td5.g1(launchActivity3, new ga5(td5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            td5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        juc jucVar6 = new juc(launchActivity, 50.0f);
        td5Var.q1 = jucVar6;
        jucVar6.setCheckable(true);
        jucVar6.b(true, false);
        jucVar6.setTextSize(12);
        jucVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, fg6.L0(2131742888), false, false);
        cb5 cb5Var = new cb5(td5Var, launchActivity);
        td5Var.s1 = cb5Var;
        cb5Var.setAnimation(d99Var);
        cb5Var.setScaleType(ImageView.ScaleType.CENTER);
        juc jucVar7 = new juc(launchActivity, 50.0f);
        td5Var.r1 = jucVar7;
        jucVar7.setDrawBackground(false);
        jucVar7.setTextSize(12);
        jucVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        jucVar7.addView(cb5Var, n0f.e(50, 50, 49));
        bb5Var.a(jucVar7);
        jucVar7.setOnClickListener(new eb5(td5Var));
        bb5Var.a(jucVar6);
        bb5Var.a(jucVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        td5Var.T1 = radialProgressView;
        radialProgressView.setSize(ul.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(svb.v0(svb.Dh));
        mc5Var.setAlpha(0.0f);
        mc5Var.getBackButton().setScaleX(0.9f);
        mc5Var.getBackButton().setScaleY(0.9f);
        mc5Var.getBackButton().setTranslationX(-ul.M(14.0f));
        mc5Var.getTitleTextView().setTranslationY(ul.M(23.0f));
        mc5Var.getSubtitleTextView().setTranslationY(ul.M(20.0f));
        mc5Var.getAdditionalSubtitleTextView().setTranslationY(ul.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(fg6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new ha5(td5Var, (byte) 5));
        int i7 = svb.Xg;
        qwb.Q(t7Var, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var.setOnClickListener(new ea5(td5Var, (byte) 11));
        t7Var.O(svb.v0(i), false);
        t7Var.O(svb.v0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(fg6.L0(2131754803));
        qwb.Q(t7Var2, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var2.setOnClickListener(new ea5(td5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, svb.v0(i));
        td5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(fg6.L0(2131754803));
        qwb.Q(t7Var3, svb.e0(svb.v0(i7), 6), null, qwb.M(i7));
        t7Var3.setOnClickListener(new ea5(td5Var, b));
        fb5 fb5Var = new fb5(td5Var, launchActivity, launchActivity);
        td5Var.T2 = fb5Var;
        hb5 hb5Var = new hb5(launchActivity);
        td5Var.C1 = hb5Var;
        hb5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        td5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ib5 ib5Var = new ib5(td5Var, td5Var.getContext());
        td5Var.U2 = ib5Var;
        qwb.X(ib5Var, i, td5Var.H0);
        ib5Var.setTextSize(1, 11.0f);
        ib5Var.setText(fg6.L0(2131743068));
        ib5Var.setMaxLines(1);
        ib5Var.setGravity(17);
        ib5Var.setTypeface(ul.o());
        ib5Var.setPadding(ul.M(8.0f), ul.M(0.0f), ul.M(8.0f), ul.M(0.0f));
        if (!td5Var.d1()) {
            ib5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(td5Var.getContext());
        td5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(fb5Var, n0f.l(1.0f, 0, -2));
        linearLayout.addView(ib5Var, n0f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        td5Var.b.addView(hb5Var, n0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.b.addView(linearLayout, n0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        td5Var.b.addView(mc5Var, n0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        td5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, n0f.o(48, 48));
        linearLayout2.addView(t7Var2, n0f.o(48, 48));
        linearLayout2.addView(t7Var, n0f.o(48, 48));
        td5Var.b.addView(linearLayout2, n0f.e(-2, 48, 53));
        View view = new View(launchActivity);
        td5Var.V1 = view;
        view.setAlpha(0.0f);
        qwb.h(svb.V5, null, view);
        td5Var.b.addView(view, n0f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            td5Var.Y1[i8] = new jb5(td5Var, launchActivity);
            td5Var.Y1[i8].setAdditionalTranslationY(ul.M(10.0f));
            td5Var.Y1[i8].setTranslationZ(ul.M(5.0f));
            td5Var.b.addView(td5Var.Y1[i8], n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        td5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(yt7.O3));
        td5Var.X2.h(l5Var, ul.M(48.0f));
        td5Var.X2.setShowSubmenuByMove(false);
        int i9 = svb.Tg;
        qwb.Q(l5Var, svb.Y(svb.v0(i9), 6, 6), null, qwb.M(i9));
        t7 t7Var4 = td5Var.X2;
        c8 d = t7Var4.d(1, 0, null, fg6.L0(2131742995), true, true, t7Var4.n0);
        td5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = td5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, fg6.L0(2131742948), true, true, t7Var5.n0);
        td5Var.m3 = d2;
        d2.o(false, true);
        int i10 = svb.lh;
        d.setCheckColor(i10);
        d.d(svb.v0(i10), svb.v0(i10));
        d2.setCheckColor(i10);
        d2.d(svb.v0(i10), svb.v0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(svb.v0(svb.Wg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ul.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = td5Var.X2.f(null, fg6.L0(2131742993), 10, true, R.drawable.msg_voice_speaker);
        td5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = td5Var.X2.f(null, fg6.L0(2131742876), 11, true, R.drawable.msg_noise_on);
        td5Var.d3 = f2;
        f2.setItemHeight(56);
        jd6 jd6Var = new jd6(id6.a());
        td5Var.f3 = jd6Var;
        c8 f3 = td5Var.X2.f(jd6Var, fg6.L0(2131744911), 14, false, 0);
        td5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(fg6.L0(id6.a() ? 2131744909 : 2131744910));
        f3.getRightIcon().setBackground(svb.e0(svb.v0(i9), 1));
        int i11 = (fg6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = fg6.a0;
        rightIcon.setLayoutParams(n0f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(qo2.f(0.3f, svb.v0(svb.Vg), -16777216));
        boolean z3 = fg6.a0;
        FrameLayout.LayoutParams d3 = n0f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = fg6.a0 ? ul.M(60.0f) : 0;
                layoutParams.rightMargin = fg6.a0 ? 0 : ul.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        td5Var.e3.getRightIcon().setContentDescription(fg6.L0(2131744882));
        td5Var.e3.getRightIcon().setOnClickListener(new ea5(td5Var, (byte) 1));
        TextView b4 = td5Var.X2.b(qo2.f(0.3f, svb.v0(svb.Vg), -16777216));
        td5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = td5Var.X2.f(td5Var.S2, fg6.L0(se2.W(td5Var.O2) ? 2131743079 : 2131742978), 6, true, R.drawable.msg_edit);
        td5Var.b3 = f4;
        c8 f5 = td5Var.X2.f(td5Var.S2, fg6.L0(2131742979), 7, false, R.drawable.msg_permissions);
        td5Var.i3 = f5;
        c8 e = td5Var.X2.e(3, R.drawable.msg_link, fg6.L0(2131742931));
        td5Var.a3 = e;
        pd5 pd5Var = new pd5();
        td5Var.S2 = pd5Var;
        c8 e2 = td5Var.X2.e(9, R.drawable.msg_screencast, fg6.L0(2131743030));
        td5Var.k3 = e2;
        c8 f6 = td5Var.X2.f(pd5Var, fg6.L0(2131742942), 5, true, 0);
        td5Var.j3 = f6;
        pd5Var.g = f6.getImageView();
        c8 e3 = td5Var.X2.e(12, R.drawable.menu_stream_comments_24, fg6.L0(2131743078));
        td5Var.o3 = e3;
        c8 e4 = td5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, fg6.L0(2131743080));
        td5Var.p3 = e4;
        c8 e5 = td5Var.X2.e(4, R.drawable.msg_cancel, fg6.L0(td5Var.b1() ? 2131742973 : se2.W(td5Var.O2) ? 2131743075 : 2131742974));
        td5Var.n3 = e5;
        td5Var.X2.setPopupItemsSelectorColor(svb.v0(svb.Tg));
        td5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = svb.Wg;
        e3.d(svb.v0(i13), svb.v0(i13));
        e4.d(svb.v0(i13), svb.v0(i13));
        td5Var.c3.d(svb.v0(i13), svb.v0(i13));
        td5Var.d3.d(svb.v0(i13), svb.v0(i13));
        u1(td5Var.e3, svb.v0(i13));
        int i14 = svb.kh;
        e5.d(svb.v0(i14), svb.v0(i14));
        e.d(svb.v0(i13), svb.v0(i13));
        f4.d(svb.v0(i13), svb.v0(i13));
        f5.d(svb.v0(i13), svb.v0(i13));
        f6.d(svb.v0(i13), svb.v0(i13));
        e2.d(svb.v0(i13), svb.v0(i13));
        if (td5Var.P2 != null) {
            td5Var.Y0();
        }
        if (td5Var.b1()) {
            td5Var.e2 = new hd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            td5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        td5Var.I1(false);
        td5Var.D1.getTitleTextView().setOnClickListener(new ea5(td5Var, (byte) 2));
        kb5 kb5Var = new kb5(td5Var, launchActivity);
        td5Var.a4 = kb5Var;
        lb5 lb5Var = new lb5(td5Var);
        td5Var.z4 = lb5Var;
        final byte b5 = 0;
        kb5Var.setClipToPadding(false);
        lb5Var.C = false;
        lb5Var.o = n63.f;
        lb5Var.d = (short) 350;
        lb5Var.c = (short) 350;
        lb5Var.e = (short) 350;
        kb5Var.setItemAnimator(lb5Var);
        kb5Var.setOnScrollListener(new mb5(td5Var));
        kb5Var.setClipChildren(false);
        l96 l96Var = new l96();
        l96Var.i1(0);
        kb5Var.setLayoutManager(l96Var);
        zd5 zd5Var = new zd5(qe2Var, td5Var.a, td5Var);
        td5Var.d4 = zd5Var;
        kb5Var.setAdapter(zd5Var);
        zd5Var.F(kb5Var, false);
        kb5Var.setOnItemClickListener(new qd9(td5Var) { // from class: fa5
            public final /* synthetic */ td5 b;

            {
                this.b = td5Var;
            }

            @Override // qd9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                td5 td5Var2 = this.b;
                switch (b32) {
                    case 0:
                        yd5 yd5Var = (yd5) view4;
                        if (yd5Var.getVideoParticipant() != null) {
                            td5Var2.Q0(yd5Var.getVideoParticipant());
                            break;
                        } else {
                            td5Var2.Q0(new re2(yd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ae5 ae5Var = (ae5) view4;
                        if (ae5Var.getParticipant() != null) {
                            td5Var2.Q0(ae5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        kb5Var.setOnItemLongClickListener(new ha5(td5Var, b5));
        kb5Var.setVisibility(8);
        kb5Var.i(new nb5());
        ob5 ob5Var = new ob5(td5Var, launchActivity, td5Var.F1, kb5Var, td5Var.N3, td5Var.P2, this);
        td5Var.P3 = ob5Var;
        ob5Var.setClipChildren(false);
        zd5Var.E(td5Var.N3, ob5Var);
        if (td5Var.b4 != null) {
            td5Var.c4.G(td5Var.N3, ob5Var);
        }
        pb5 pb5Var = new pb5(td5Var, launchActivity);
        td5Var.p4 = pb5Var;
        qb5 qb5Var = new qb5(td5Var, launchActivity, td5Var.D1, td5Var.F1, pb5Var);
        td5Var.h1 = qb5Var;
        qb5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        qb5Var.setInvalidateWithParent(true);
        pb5Var.setProfileGalleryView(qb5Var);
        sb5 sb5Var = new sb5(td5Var, launchActivity);
        td5Var.o4 = sb5Var;
        sb5Var.setVisibility(8);
        qb5Var.setVisibility(0);
        qb5Var.b(new tb5(td5Var));
        ub5 ub5Var = new ub5(td5Var, launchActivity);
        td5Var.Q3 = ub5Var;
        td5Var.b.addView(ob5Var);
        ob5Var.addView(kb5Var, n0f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        td5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        td5Var.v4 = view4;
        int[] iArr = td5Var.y4;
        iArr[0] = td5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, td5Var.y4);
        td5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        td5Var.b.addView(view4, n0f.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        td5Var.w4 = view5;
        view5.setBackgroundColor(td5Var.y4[0]);
        td5Var.b.addView(view5, n0f.e(-1, 0, 83));
        ne5 ne5Var = new ne5(launchActivity);
        td5Var.R1 = ne5Var;
        ne5Var.setDelegate(new vb5(td5Var));
        ne5Var.setClickCellDelegate(new wb5(td5Var));
        qe2 qe2Var2 = td5Var.P2;
        if (qe2Var2 != null) {
            ne5Var.H0(td5Var.j1.a, qe2Var2.h(false));
        }
        td5Var.b.addView(ne5Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ld6 ld6Var = new ld6(launchActivity);
        td5Var.g3 = ld6Var;
        ld6Var.setOnContentHeightChanged(new ga5(td5Var, (byte) 1));
        td5Var.b.addView(ld6Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.h3 = new id6(new xb5(td5Var));
        ao aoVar = new ao(launchActivity, false, true, true);
        td5Var.B1 = aoVar;
        aoVar.setGravity(17);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTextColor(-1);
        aoVar.b(0.4f, 320L, n63.h);
        aoVar.setTypeface(ul.o());
        td5Var.b.addView(td5Var.k1);
        yb5 yb5Var = new yb5(td5Var, launchActivity, td5Var.A1, LaunchActivity.Q(), td5Var.H0);
        td5Var.w1 = yb5Var;
        yb5Var.K = true;
        yb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(td5Var.S1)});
        yb5Var.getEditText().setLinkTextColor(-11683585);
        yb5Var.setHint(fg6.L0(2131743525));
        yb5Var.getEditText().addTextChangedListener(new zb5(td5Var));
        yb5Var.v();
        ac5 ac5Var = new ac5(td5Var, launchActivity);
        td5Var.v1 = ac5Var;
        td5Var.b.addView(ac5Var, n0f.c(-1.0f, -1));
        bc5 bc5Var = new bc5(launchActivity);
        td5Var.u1 = bc5Var;
        bc5Var.addView(yb5Var, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        bc5Var.addView(aoVar, n0f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        aoVar.setTranslationY(-ul.M(20.0f));
        td5Var.b.addView(bc5Var, n0f.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        td5Var.y1 = imageView2;
        int i15 = svb.i6;
        qwb.R(imageView2, svb.f0(td5Var.Q(i15), 1, -1), null, qwb.M(i15), td5Var.H0);
        int i16 = svb.f7;
        nvb nvbVar = td5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView2, i16, nvbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new ea5(td5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        td5Var.x1 = imageView3;
        qwb.R(imageView3, svb.f0(td5Var.Q(i15), 1, -1), null, qwb.M(i15), td5Var.H0);
        qwb.s(imageView3, svb.v6, td5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new ea5(td5Var, (byte) 4));
        bc5Var.addView(imageView2, n0f.e(48, 48, 85));
        bc5Var.addView(imageView3, n0f.e(48, 48, 85));
        td5Var.b.addView(ub5Var);
        sb5Var.addView(qb5Var, n0f.c(-1.0f, -1));
        sb5Var.addView(pb5Var, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        td5Var.b.addView(sb5Var, n0f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        td5Var.y0(false);
        td5Var.E1.f();
        if (r5) {
            td5Var.c4.I(td5Var.b4, false);
        }
        td5Var.y2 = td5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            td5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (se2.T(td5Var.O2) && (chat2 = td5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            td5Var.b.addView(textView, n0f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ww7 ww7Var = new ww7(launchActivity);
            ww7Var.setTextColor(-1);
            ww7Var.setSelectorColor(-9598483);
            ww7Var.setTextOffset(ul.M(10.0f));
            ww7Var.setItemCount(5);
            dc5 dc5Var = new dc5(launchActivity);
            dc5Var.setItemCount(5);
            dc5Var.setTextColor(-1);
            dc5Var.setSelectorColor(-9598483);
            dc5Var.setTextOffset(-ul.M(10.0f));
            ec5 ec5Var = new ec5(launchActivity);
            ec5Var.setItemCount(5);
            ec5Var.setTextColor(-1);
            ec5Var.setSelectorColor(-9598483);
            ec5Var.setTextOffset(-ul.M(34.0f));
            fc5 fc5Var = new fc5(launchActivity);
            td5Var.I1 = fc5Var;
            fc5Var.setLines(1);
            fc5Var.setSingleLine(true);
            fc5Var.setEllipsize(TextUtils.TruncateAt.END);
            fc5Var.setGravity(17);
            fc5Var.setTextColor(-1);
            fc5Var.setTypeface(ul.o());
            fc5Var.setTextSize(1, 14.0f);
            td5Var.b.addView(fc5Var, n0f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            fc5Var.setOnClickListener(new ia5(td5Var, ww7Var, dc5Var, ec5Var, chat, k5Var, inputPeer2, (byte) 0));
            hc5 hc5Var = new hc5(launchActivity2, ww7Var, dc5Var, ec5Var);
            td5Var.G1 = hc5Var;
            hc5Var.setWeightSum(1.0f);
            hc5Var.setOrientation(0);
            td5Var.b.addView(hc5Var, n0f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            hc5Var.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
            ww7Var.setMinValue(0);
            ww7Var.setMaxValue(365);
            ww7Var.setWrapSelectorWheel(false);
            ww7Var.setFormatter(new sn0(currentTimeMillis, calendar, i17, (byte) 1));
            gu guVar = new gu((Object) this, (Object) ww7Var, (Object) dc5Var, (Object) ec5Var, (byte) 12);
            ww7Var.setOnValueChangedListener(guVar);
            dc5Var.setMinValue(0);
            dc5Var.setMaxValue(23);
            hc5Var.addView(dc5Var, n0f.l(0.2f, 0, yt7.s4));
            dc5Var.setFormatter(new ka5((byte) 0));
            dc5Var.setOnValueChangedListener(guVar);
            ec5Var.setMinValue(0);
            ec5Var.setMaxValue(59);
            ec5Var.setValue(0);
            ec5Var.setFormatter(new ka5((byte) 1));
            hc5Var.addView(ec5Var, n0f.l(0.3f, 0, yt7.s4));
            ec5Var.setOnValueChangedListener(guVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ww7Var.setValue(i18 != i19 ? 1 : 0);
            ec5Var.setValue(i20);
            dc5Var.setValue(i21);
            td5Var = this;
            xj.g(fc5Var, textView, 0L, 604800L, 2, ww7Var, dc5Var, ec5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        ic5 ic5Var = new ic5(td5Var, (ViewGroup) td5Var.getWindow().getDecorView(), td5Var.b);
        td5Var.R3 = ic5Var;
        ic5Var.E = new jc5(td5Var);
        qb5Var.setPinchToZoomHelper(ic5Var);
        final byte b6 = 0;
        td5Var.n1.setOnClickListener(new View.OnClickListener(td5Var) { // from class: la5
            public final /* synthetic */ td5 b;

            {
                this.b = td5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                td5 td5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = td5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            td5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, yt7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                td5Var2.G1(true, false);
                                td5Var2.F1(false);
                                td5Var2.P2.B();
                                td5Var2.y0(true);
                                td5Var2.k1.requestLayout();
                                break;
                            } else {
                                td5Var2.Y1[0].d(1, false);
                                if (td5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    kc5 kc5Var = new kc5(td5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    td5Var2.p2 = kc5Var;
                                    kc5Var.setBottomPadding(td5Var2.b.getPaddingBottom());
                                    td5Var2.c.addView(td5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ob5 ob5Var2 = td5Var2.P3;
                        lw3 lw3Var = ob5Var2.i0;
                        if (ob5Var2.h0) {
                            ul.r(lw3Var);
                        }
                        ul.f3(lw3Var, 3000L);
                        ob5Var2.h0 = true;
                        qe2 qe2Var22 = td5Var2.P2;
                        if (qe2Var22 != null && !qe2Var22.k()) {
                            td5Var2.z1();
                            td5.g1(launchActivity3, new ga5(td5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            td5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        td5Var.E1(false);
        td5Var.z1();
        td5Var.F1(false);
        td5Var.G1(false, false);
        td5Var.p1(0.0f);
        td5Var.H1();
        td5Var.b.addView(new FrameLayout(launchActivity2), n0f.e(-1, yt7.d3, 87));
        td5Var.q1.setOnClickListener(new ea5(td5Var, (byte) 5));
        td5Var.E0();
        b7f.a(td5Var.n1);
        b7f.a(td5Var.o1);
        b7f.a(td5Var.l1);
        b7f.a(td5Var.m1);
        b7f.a(td5Var.r1);
        b7f.a(td5Var.p1);
        b7f.a(td5Var.q1);
        ViewGroup viewGroup2 = td5Var.b;
        ha5 ha5Var = new ha5(td5Var, (byte) 1);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(viewGroup2, ha5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        td5 td5Var;
        TLRPC.GroupCall groupCall;
        qe2 qe2Var;
        if (o5 == null && hy9.Q0 == null) {
            if (inputPeer != null) {
                qe2 g1 = qh7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                td5 td5Var2 = new td5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = td5Var2;
                td5Var = td5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (qe2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = qe2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !qe2Var.k()) {
                    if (hy9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    hy9 hy9Var = new hy9(launchActivity, k5Var, qe2Var, qh7.s1(k5Var.a).M0(Long.valueOf(qe2Var.c)));
                    hy9.Q0 = hy9Var;
                    hy9Var.show();
                    return;
                }
                TLRPC.Chat M0 = qh7.s1(k5Var.a).M0(Long.valueOf(qe2Var.c));
                qe2Var.b(true);
                td5Var = new td5(launchActivity, k5Var, qe2Var, M0, null, z, str);
                o5 = td5Var;
                launchActivity2 = launchActivity;
            }
            td5Var.X1 = launchActivity2;
            ul.e3(new no3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return fg6.M0(2131743093, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? fg6.M0(2131743094, null) : fg6.M0(2131743095, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? fg6.M0(2131743097, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? fg6.M0(2131743092, null) : fg6.a0(null, null, 2131743091, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? fg6.M0(2131743089, null) : fg6.M0(2131743090, null) : fg6.M0(2131743088, null);
    }

    public static String W0() {
        return sz3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            qe2 qe2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !se2.w(14, chat)) {
                l1(qe2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            wd wdVar = alertDialog$Builder.a;
            if (isConference) {
                wdVar.S = fg6.M0(2131743062, null);
                wdVar.U = fg6.M0(2131743063, null);
            } else if (se2.W(chat)) {
                wdVar.S = fg6.M0(2131743065, null);
                wdVar.U = fg6.M0(2131743066, null);
            } else {
                wdVar.S = fg6.M0(2131742955, null);
                wdVar.U = fg6.M0(2131742956, null);
            }
            sharedInstance.getAccount();
            ni2[] ni2VarArr = new ni2[1];
            LinearLayout j = to9.j(context, 1);
            if (!sharedInstance.isConference() || (qe2Var != null && (groupCall = qe2Var.b) != null && groupCall.creator)) {
                ni2 ni2Var = new ni2(context, 1);
                ni2VarArr[0] = ni2Var;
                ni2Var.setBackground(svb.M0(false));
                if (z) {
                    ni2VarArr[0].setTextColor(svb.x0(null, svb.j5, false));
                } else {
                    ni2VarArr[0].setTextColor(svb.x0(null, svb.Wg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ni2VarArr[0].getCheckBoxView();
                    int i = svb.gh;
                    int i2 = svb.eh;
                    int i3 = svb.ch;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                ni2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ni2VarArr[0].e(fg6.M0(2131743064, null), "", false, false, false);
                } else if (se2.W(chat)) {
                    ni2VarArr[0].e(fg6.M0(2131743067, null), "", false, false, false);
                } else {
                    ni2VarArr[0].e(fg6.M0(2131742957, null), "", false, false, false);
                }
                ni2VarArr[0].setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                j.addView(ni2VarArr[0], n0f.o(-1, -2));
                ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            wdVar.J = svb.eh;
            alertDialog$Builder.j(fg6.M0(2131742958, null), new fp1((Object) qe2Var, (Object) ni2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            if (z) {
                wdVar.N0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    wdVar.getWindow().setType(2038);
                } else {
                    wdVar.getWindow().setType(2003);
                }
                wdVar.getWindow().clearFlags(2);
            }
            if (!z) {
                wdVar.m(svb.x0(null, svb.jh, false));
            }
            wdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.kh, null);
            }
            wdVar.r(svb.x0(null, svb.Wg, false));
        }
    }

    public static void l1(qe2 qe2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (qe2Var != null) {
            ArrayList arrayList = qe2Var.f;
            ArrayList arrayList2 = qe2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(j);
            if (groupCallParticipant != null) {
                qe2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                qe2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (k97.C1(((re2) arrayList.get(i)).a.peer) == k97.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = qe2Var.b;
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
        yt7.e().k(yt7.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    public final int A0() {
        bd5 bd5Var = this.F1;
        int childCount = bd5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bd5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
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
        bd5 bd5Var = this.F1;
        int childCount = bd5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(bd5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : bd5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - ul.M(14.0f)));
        float M = f + ul.M(14.0f) + a.getCurrentActionBarHeight();
        mc5 mc5Var = this.D1;
        Object tag = mc5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                mc5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(mc5Var.getTag() != null);
                ViewPropertyAnimator duration = mc5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -ul.M(14.0f)).setDuration(300L);
                n63 n63Var = n63.f;
                duration.setInterpolator(n63Var).start();
                mc5Var.getTitleTextView().animate().translationY(!z ? 0.0f : ul.M(23.0f)).setDuration(300L).setInterpolator(n63Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                tta subtitleTextView = mc5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<tta, Float>) property, mc5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : ul.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(n63Var);
                this.F4.addListener(new oi4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc5Var.getAdditionalSubtitleTextView(), (Property<tta, Float>) property, !z ? 0.0f : ul.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(n63Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<hb5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new rc5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            mc5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(mc5Var.getTag() != null);
            ViewPropertyAnimator duration2 = mc5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -ul.M(14.0f)).setDuration(300L);
            n63 n63Var2 = n63.f;
            duration2.setInterpolator(n63Var2).start();
            mc5Var.getTitleTextView().animate().translationY(!z ? 0.0f : ul.M(23.0f)).setDuration(300L).setInterpolator(n63Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            tta subtitleTextView2 = mc5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<tta, Float>) property3, mc5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : ul.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(n63Var2);
            this.F4.addListener(new oi4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(mc5Var.getAdditionalSubtitleTextView(), (Property<tta, Float>) property3, !z ? 0.0f : ul.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(n63Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<hb5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new rc5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            t1(M);
        }
    }

    @Override // qy0
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return se2.w(14, this.O2);
        }
        qe2 qe2Var = this.P2;
        return (qe2Var == null || (groupCall = qe2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        qe2 qe2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = id6.a() && (qe2Var = this.P2) != null && !qe2Var.k() && o5 == this;
            id6 id6Var = this.h3;
            if (!z2) {
                if (id6Var.d) {
                    id6 id6Var2 = this.h3;
                    if (id6Var2.d) {
                        id6Var2.d = false;
                        Thread thread = id6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            id6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    ld6 ld6Var = this.g3;
                    ld6Var.getClass();
                    ArrayList arrayList = new ArrayList(ld6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        kd6 kd6Var = (kd6) obj;
                        ld6Var.a.remove(kd6Var);
                        ld6Var.removeView(kd6Var);
                    }
                    return;
                }
                return;
            }
            if (id6Var.d) {
                return;
            }
            final id6 id6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (id6Var3.d) {
                return;
            }
            id6Var3.d = true;
            final uo3 h0 = DictationAsr.h0(op3.d(context, i2, j));
            boolean A = DictationAsr.A();
            id6Var3.c = A;
            if (A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.A()) {
                    so3[] W = DictationAsr.W();
                    int length = W.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        so3 so3Var = W[i3];
                        if (DictationAsr.B(so3Var) && DictationAsr.I(so3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(h0);
            to9.s(id6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.x0((so3) h0.b, false, new to3() { // from class: fd6
                @Override // to3
                public final void a(boolean z3) {
                    id6 id6Var4 = id6.this;
                    uo3 uo3Var = h0;
                    if (id6Var4.d) {
                        if (!z3) {
                            id6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new j86(id6Var4, uo3Var, (byte) 6), "LiveCaptions");
                        id6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            ul.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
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
        sd5[] sd5VarArr;
        boolean z3;
        sd5 sd5Var;
        sd5 sd5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        d99 d99Var = this.z2;
        if (i == 7) {
            M0 = fg6.M0(2131742987, null);
            L5 = d99Var.L(yt7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = fg6.M0(2131742911, null);
                        str2 = fg6.M0(2131742895, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = d99Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? d99Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = d99Var.L(404);
                        } else if (b2 == 7) {
                            L3 = d99Var.L(376);
                        } else if (b2 == 6) {
                            L3 = d99Var.L(237);
                        } else if (b2 == 2) {
                            L4 = d99Var.L(36);
                        } else {
                            L3 = d99Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = fg6.M0(b1() ? 2131742826 : 2131742825, null);
                        L3 = d99Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = fg6.M0(2131742885, null);
                        L3 = d99Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? d99Var.L(yt7.h5) : b3 == 6 ? d99Var.L(yt7.w4) : b3 == 1 ? d99Var.L(yt7.C2) : d99Var.L(136);
                            } else if (b3 == 5) {
                                L2 = d99Var.L(404);
                            } else if (b3 == 7) {
                                L2 = d99Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? d99Var.L(36) : d99Var.L(99);
                                    if (i != 3) {
                                        M0 = fg6.M0(2131751767, null);
                                    } else {
                                        M0 = fg6.M0(2131742885, null);
                                        str2 = fg6.M0(2131742884, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String y = !TextUtils.isEmpty(str) ? xg4.y(M0, " ", str) : M0;
                                    juc jucVar = this.r1;
                                    jucVar.setContentDescription(y);
                                    jucVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    cb5 cb5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                d99Var.I(376);
                                            } else if (i == 7) {
                                                d99Var.I(yt7.C2);
                                            } else if (i == 6) {
                                                d99Var.I(yt7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    d99Var.I(376);
                                                } else if (b4 == 7) {
                                                    d99Var.I(yt7.O5);
                                                } else if (b4 == 6) {
                                                    d99Var.I(yt7.f3);
                                                } else if (b4 == 2) {
                                                    d99Var.I(0);
                                                    i2 = 0;
                                                    cb5Var.d();
                                                    cb5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    d99Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    d99Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    d99Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            d99Var.I(yt7.w4);
                                                        } else if (b5 == 6) {
                                                            d99Var.I(237);
                                                        } else if (b5 == 1) {
                                                            d99Var.I(136);
                                                        } else {
                                                            d99Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        d99Var.I(376);
                                                    } else if (b5 == 7) {
                                                        d99Var.I(yt7.O5);
                                                    } else if (b5 == 6) {
                                                        d99Var.I(yt7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        d99Var.I(0);
                                                    } else {
                                                        d99Var.I(69);
                                                    }
                                                }
                                                cb5Var.d();
                                                cb5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        cb5Var.d();
                                        cb5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        d99Var.J(d99Var.f - 1, false, true);
                                        cb5Var.setVisibility(0);
                                    }
                                    jucVar.invalidate();
                                    b = this.v3;
                                    sd5VarArr = this.z3;
                                    if (sd5VarArr[b] == null) {
                                        sd5VarArr[b] = new sd5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            sd5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                sd5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{svb.x0(null, svb.Xh, false), svb.x0(null, svb.Zh, false), svb.x0(null, svb.Yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    sd5 sd5Var3 = sd5VarArr[b7];
                                                    z3 = false;
                                                    sd5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{svb.x0(null, svb.yh, false), svb.x0(null, svb.xh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    sd5Var = sd5VarArr[this.v3];
                                                    sd5Var2 = this.C3;
                                                    if (sd5Var == sd5Var2) {
                                                        this.B3 = sd5Var2;
                                                        this.C3 = sd5Var;
                                                        if (sd5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        sd5Var = sd5Var2;
                                                    }
                                                    if (!z) {
                                                        if (sd5Var != null) {
                                                            byte b8 = sd5Var.i;
                                                            boolean z7 = (b8 == 1 || b8 == 0) ? true : z3;
                                                            z4 = b8 != 3 ? true : z3;
                                                            z5 = z7;
                                                        } else {
                                                            z4 = z3;
                                                            z5 = z4;
                                                        }
                                                        this.E3 = z5 ? 1.0f : 0.0f;
                                                        this.F3 = z4 ? 1.0f : 0.0f;
                                                    }
                                                    this.k1.invalidate();
                                                }
                                                sd5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{svb.x0(null, svb.uh, false), svb.x0(null, svb.wh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    sd5Var = sd5VarArr[this.v3];
                                    sd5Var2 = this.C3;
                                    if (sd5Var == sd5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = d99Var.L(237);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            juc jucVar2 = this.r1;
                            jucVar2.setContentDescription(y);
                            jucVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            cb5 cb5Var2 = this.s1;
                            if (z) {
                            }
                            jucVar2.invalidate();
                            b = this.v3;
                            sd5VarArr = this.z3;
                            if (sd5VarArr[b] == null) {
                            }
                            z3 = false;
                            sd5Var = sd5VarArr[this.v3];
                            sd5Var2 = this.C3;
                            if (sd5Var == sd5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = fg6.M0(2131742881, null);
                        str2 = fg6.M0(2131742882, null);
                        L3 = d99Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    juc jucVar22 = this.r1;
                    jucVar22.setContentDescription(y);
                    jucVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    cb5 cb5Var22 = this.s1;
                    if (z) {
                    }
                    jucVar22.invalidate();
                    b = this.v3;
                    sd5VarArr = this.z3;
                    if (sd5VarArr[b] == null) {
                    }
                    z3 = false;
                    sd5Var = sd5VarArr[this.v3];
                    sd5Var2 = this.C3;
                    if (sd5Var == sd5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = fg6.M0(2131742924, null);
                L4 = d99Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                juc jucVar222 = this.r1;
                jucVar222.setContentDescription(y);
                jucVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                cb5 cb5Var222 = this.s1;
                if (z) {
                }
                jucVar222.invalidate();
                b = this.v3;
                sd5VarArr = this.z3;
                if (sd5VarArr[b] == null) {
                }
                z3 = false;
                sd5Var = sd5VarArr[this.v3];
                sd5Var2 = this.C3;
                if (sd5Var == sd5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = fg6.M0(2131742932, null);
            L5 = d99Var.L(yt7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        juc jucVar2222 = this.r1;
        jucVar2222.setContentDescription(y);
        jucVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        cb5 cb5Var2222 = this.s1;
        if (z) {
        }
        jucVar2222.invalidate();
        b = this.v3;
        sd5VarArr = this.z3;
        if (sd5VarArr[b] == null) {
        }
        z3 = false;
        sd5Var = sd5VarArr[this.v3];
        sd5Var2 = this.C3;
        if (sd5Var == sd5Var2) {
        }
        if (!z) {
        }
        this.k1.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        boolean z;
        if (!this.N4) {
            ub5 ub5Var = this.Q3;
            if (ub5Var.getVisibility() == 0 && ub5Var.getAlpha() == 1.0f) {
                z = true;
                if (this.Z3 == z) {
                    this.Z3 = z;
                    this.k1.invalidate();
                    this.b.invalidate();
                    this.F1.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        if (this.Z3 == z) {
        }
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        qe2 qe2Var = this.P2;
        int i = currentTime - qe2Var.b.record_start_date;
        boolean z = qe2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(ul.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    @Override // qy0
    public final void E() {
        LaunchActivity launchActivity;
        qe2 qe2Var;
        qe2 qe2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ob5 ob5Var = this.P3;
        if (ob5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((te5) arrayList2.get(i)).f();
                ob5Var.removeView((View) arrayList2.get(i));
                ((te5) arrayList2.get(i)).e();
                ((te5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ob5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ob5Var);
            }
        }
        id6 id6Var = this.h3;
        if (id6Var.d) {
            id6Var.d = false;
            Thread thread = id6Var.e;
            if (thread != null) {
                thread.interrupt();
                id6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.E();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        af5.k(getContext());
        qe2 qe2Var3 = this.P2;
        if (qe2Var3 != null) {
            ArrayList arrayList3 = qe2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            qe2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (qe2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = qe2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (qe2Var2 = sharedInstance.groupCall) == null || (groupCall = qe2Var2.b) == null || groupCall.id != j) {
            yt7.e().a(new sc5(j, launchActivity2, k5Var), yt7.w2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void E0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.k1.setAlpha(1.0f - this.k5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        hc5 hc5Var = this.G1;
        if ((hc5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (hc5Var == null) {
                return;
            }
        }
        if (!z) {
            gb5 gb5Var = this.k4;
            ul.r(gb5Var);
            gb5Var.run();
            qe2 qe2Var = this.P2;
            bd5 bd5Var = this.F1;
            if (qe2Var == null || qe2Var.k()) {
                bd5Var.setVisibility(4);
            } else {
                bd5Var.setVisibility(0);
            }
            boolean W = se2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(fg6.M0(2131743082, null));
            } else {
                c8Var.setText(fg6.M0(2131742989, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (n63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            n63 n63Var = n63.f;
            this.L2 = n63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * n63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        hc5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        ad5 ad5Var = this.K1;
        ad5Var.setAlpha(f);
        ad5Var.setScaleX(interpolation);
        ad5Var.setScaleY(interpolation);
        fc5 fc5Var = this.I1;
        fc5Var.setScaleX(f3);
        fc5Var.setScaleY(f3);
        fc5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != hc5Var.getVisibility()) {
            hc5Var.setVisibility(i);
            fc5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        bc5 bc5Var = this.u1;
        bc5Var.setAlpha(f);
        ac5 ac5Var = this.v1;
        ac5Var.setAlpha(f);
        if (bc5Var.getVisibility() != i) {
            bc5Var.setVisibility(i);
            ac5Var.setVisibility(i);
            if (i == 8) {
                yb5 yb5Var = this.w1;
                if (yb5Var.isFocused()) {
                    yb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        juc jucVar = this.o1;
        if (jucVar == null || jucVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bb5 bb5Var = this.k1;
        if (sharedInstance == null) {
            jucVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, fg6.M0(2131743031, null), false, z);
            boolean z2 = se2.t0(this.O2) || (se2.N(this.O2) && se2.w(3, this.O2));
            ud5 ud5Var = (ud5) bb5Var.c.get(jucVar);
            if (ud5Var != null) {
                ud5Var.d.a(z2, z);
                jucVar.setEnabled(z2);
            }
            jucVar.b(true, false);
            return;
        }
        ud5 ud5Var2 = (ud5) bb5Var.c.get(jucVar);
        if (ud5Var2 != null) {
            ud5Var2.d.a(true, z);
            jucVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            jucVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, fg6.M0(2131743097, null), false, z);
        } else if (z4) {
            jucVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, fg6.M0(2131742833, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            jucVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, fg6.M0(2131743095, null), false, z);
        } else {
            jucVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, fg6.M0(2131742833, null), false, z);
        }
        jucVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            ul.N3(this.Q1, i);
        }
        juc jucVar2 = this.m1;
        if (jucVar2.getVisibility() == 0) {
            jucVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            jucVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        ib9 ib9Var = this.z1;
        if (ib9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            ib9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            ib9 ib9Var2 = this.z1;
            if (ib9Var2.O0 || f != 1.0f) {
                return;
            }
            ib9Var2.O0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r28.i2) > 3000) goto L19;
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
        juc jucVar;
        juc jucVar2;
        juc jucVar3;
        boolean z10;
        qe2 qe2Var = this.P2;
        juc jucVar4 = this.p1;
        int i3 = 6;
        if (qe2Var == null || qe2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            jucVar4.c(R.drawable.calls_decline, -1, svb.x0(null, svb.sh, false), 0.3f, false, fg6.M0(2131751999, null), false, false);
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
            if (this.i2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.I3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                C0();
                C1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0();
                if ((z4 && this.P2.c()) || z3) {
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
                if (q5) {
                    z8 = z7;
                    i2 = i;
                } else {
                    z8 = false;
                    i2 = 0;
                }
                int i5 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
                ob5 ob5Var = this.P3;
                int i6 = i5 + ((ob5Var == null && ob5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                juc jucVar5 = this.n1;
                if (z5) {
                    jucVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, fg6.M0(2131743083, null), !z11, z);
                    jucVar5.b(true, false);
                }
                juc jucVar6 = this.l1;
                if (i2 != 0) {
                    jucVar6.c(0, -1, 0, 1.0f, true, fg6.M0(2131743000, null), false, false);
                    jucVar6.b(true, false);
                }
                juc jucVar7 = this.m1;
                if (z8) {
                    jucVar = jucVar6;
                    jucVar2 = jucVar5;
                    jucVar3 = jucVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        ul.N3(this.Q1, i7);
                    }
                    jucVar2 = jucVar5;
                    jucVar = jucVar6;
                    jucVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    jucVar3 = jucVar7;
                    z10 = z;
                    jucVar3.b(T0() != 1, z10);
                }
                juc jucVar8 = jucVar3;
                jucVar4.c(R.drawable.calls_decline, -1, svb.x0(null, svb.sh, false), 0.3f, false, fg6.M0(2131742958, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                jucVar2.d(true, z10);
                jucVar.d(true, z10);
                jucVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
        if (groupCallParticipant3 == null) {
        }
        if (z4) {
        }
        z5 = false;
        z6 = true;
        if (z3) {
        }
        if (q5) {
        }
        int i52 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
        ob5 ob5Var2 = this.P3;
        int i62 = i52 + ((ob5Var2 == null && ob5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        juc jucVar52 = this.n1;
        if (z5) {
        }
        juc jucVar62 = this.l1;
        if (i2 != 0) {
        }
        juc jucVar72 = this.m1;
        if (z8) {
        }
        juc jucVar82 = jucVar3;
        jucVar4.c(R.drawable.calls_decline, -1, svb.x0(null, svb.sh, false), 0.3f, false, fg6.M0(2131742958, null), false, false);
        if (z9) {
            F1(false);
        }
        jucVar2.d(true, z10);
        jucVar.d(true, z10);
        jucVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        bb5 bb5Var = this.k1;
        if (z) {
            bb5Var.setTranslationX(0.0f);
            bb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        in0 in0Var = this.k5;
        if (z2) {
            bb5Var.setTranslationX(in0Var.e * ul.M(94.0f));
            bb5Var.setTranslationY(0.0f);
        } else {
            bb5Var.setTranslationX(0.0f);
            bb5Var.setTranslationY(in0Var.e * ul.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        mc5 mc5Var = this.D1;
        if (mc5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                ob5 ob5Var = this.P3;
                ob5Var.getClass();
                if (ob5Var.x.get(k97.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long C1 = k97.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = qh7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = qh7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(ijc.k(user, true), new vfc(ul.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new vfc(ul.o()), 0);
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
            String J0 = fg6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            mc5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        mc5Var.getSubtitleTextView().k(fg6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            mc5Var.invalidate();
            mc5Var.getSubtitleTextView().setPivotX(0.0f);
            mc5Var.getSubtitleTextView().setPivotY(mc5Var.getMeasuredHeight() >> 1);
            mc5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            ul.T3(mc5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        kb5 kb5Var = this.a4;
        if (z) {
            kb5Var.setTranslationX(0.0f);
            kb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        in0 in0Var = this.k5;
        if (z2) {
            kb5Var.setTranslationX(in0Var.e * ul.M(94.0f));
            kb5Var.setTranslationY(0.0f);
        } else {
            kb5Var.setTranslationX(0.0f);
            kb5Var.setTranslationY(in0Var.e * ul.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        qe2 qe2Var = this.P2;
        fb5 fb5Var = this.T2;
        if (qe2Var == null) {
            if (se2.W(this.O2)) {
                fb5Var.b(fg6.M0(2131743056, null), z);
                return;
            } else {
                fb5Var.b(fg6.M0(2131742935, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(qe2Var.b.title);
        mc5 mc5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(mc5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                mc5 mc5Var2 = this.D1;
                if (z) {
                    mc5Var2.R(chat2.title, true, 180L, null);
                    mc5Var.getTitleTextView().setOnClickListener(new ea5(this, (byte) 8));
                } else {
                    mc5Var2.setTitle(chat2.title);
                }
                if (!se2.W(this.O2)) {
                    fb5Var.b(fg6.M0(2131742900, null), z);
                } else if (d1()) {
                    fb5Var.b(this.O2.title, z);
                } else {
                    fb5Var.b(fg6.M0(2131743041, null), z);
                }
            } else if (this.O2 == null) {
                mc5Var.setTitle(fg6.M0(2131751781, null));
                fb5Var.b(fg6.M0(2131751781, null), z);
            }
        } else if (!this.P2.b.title.equals(mc5Var.getTitle())) {
            qe2 qe2Var2 = this.P2;
            mc5 mc5Var3 = this.D1;
            if (z) {
                mc5Var3.R(qe2Var2.b.title, true, 180L, null);
                mc5Var.getTitleTextView().setOnClickListener(new ea5(this, (byte) 7));
            } else {
                mc5Var3.setTitle(qe2Var2.b.title);
            }
            fb5Var.b(this.P2.b.title, z);
        }
        tta titleTextView = mc5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                fb5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                fb5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new qd5(titleTextView));
            TextView textView = fb5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new qd5(textView), (Drawable) null);
            TextView nextTextView = fb5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new qd5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        ibd ibdVar = this.s3;
        float T1 = ul.T1(r5 ? (1.0f - this.n5.e) * ul.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * ul.M(94.0f)) - (ul.M(104.0f) * this.P3.c)) - ul.M(91.0f), -((ibdVar.d() - this.b.getPaddingBottom()) + f + (ul.M(68.0f) * this.l5.e) + ul.M(10.0f)), ibdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - ul.M(250.0f));
        ld6 ld6Var = this.g3;
        if (ld6Var != null) {
            i = ld6Var.getContentHeight();
            ld6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f2 = i;
        ne5 ne5Var = this.R1;
        ne5Var.setTranslationY(T1 - f2);
        ne5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        d31 d31Var;
        if (this.E != null) {
            int M = ul.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - ul.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(ul.T1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + ul.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            z31 z31Var = z31.x;
            if (z31Var == null || (d31Var = z31Var.e) == null || d31Var.getParent() == null || d31Var.getParent().getParent() != this.E) {
                return;
            }
            d31Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * ul.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float T1 = ul.T1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(T1);
        imageView.setScaleY(ul.T1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float T12 = ul.T1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(T12);
        imageView2.setScaleY(ul.T1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        te5 te5Var = this.K4;
        if (te5Var != null) {
            te5Var.a.setRoundCorners(ul.M(8.0f));
            te5 te5Var2 = this.K4;
            te5Var2.h = false;
            te5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ig5 ig5Var = this.I4;
        if (ig5Var != null && !this.M4 && ig5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ig5 ig5Var2 = this.I4;
        if (ig5Var2 != null) {
            ig5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        yd5 yd5Var = this.L4;
        if (yd5Var != null) {
            yd5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    public final void O0(boolean z) {
        if (this.N4 || !this.U3) {
            return;
        }
        if (z) {
            this.N4 = true;
            n1(false, this.I4);
            return;
        }
        M0();
        this.b.removeView(this.T3);
        this.T3 = null;
        this.o4.setVisibility(8);
        this.b.invalidate();
        this.U3 = false;
        this.N1.X = true;
        this.F1.invalidate();
        this.Q3.setVisibility(8);
        if (this.h2) {
            this.h2 = false;
            y0(true);
        }
        D0();
    }

    @Override // qy0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = svb.zh;
            iArr[0] = svb.x0(null, i2, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Ah, false), svb.x0(null, svb.oh, false));
            iArr[2] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = svb.x0(null, svb.yh, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.nh, false), svb.x0(null, svb.oh, false));
            iArr[2] = svb.x0(null, svb.mh, false);
        } else if (i == 1) {
            iArr[0] = svb.x0(null, svb.vh, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.qh, false), svb.x0(null, svb.rh, false));
            iArr[2] = svb.x0(null, svb.ph, false);
        } else if (c1(i)) {
            iArr[0] = svb.x0(null, svb.Zh, false);
            iArr[1] = svb.x0(null, svb.ai, false);
            iArr[2] = svb.x0(null, svb.bi, false);
        } else {
            int i3 = svb.zh;
            iArr[0] = svb.x0(null, i3, false);
            iArr[1] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Bh, false), svb.x0(null, svb.Ch, false));
            iArr[2] = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = qo2.f(0.5f, svb.x0(null, svb.Xh, false), svb.x0(null, svb.Zh, false));
        } else if (i == 1) {
            iArr[3] = qo2.f(0.75f, svb.x0(null, svb.qh, false), qo2.f(0.5f, svb.x0(null, svb.uh, false), svb.x0(null, svb.wh, false)));
        } else {
            iArr[3] = qo2.f(0.5f, svb.x0(null, svb.yh, false), svb.x0(null, svb.xh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(re2 re2Var) {
        re2 re2Var2;
        if (re2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ob5 ob5Var = this.P3;
            if (ob5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            bd5 bd5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    bd5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (re2Var == null) {
                    if (bd5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = bd5Var.getViewTreeObserver();
                        qc5 qc5Var = new qc5(this, b);
                        this.e4 = qc5Var;
                        viewTreeObserver.addOnPreDrawListener(qc5Var);
                        return;
                    }
                    bd5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = bd5Var.getViewTreeObserver();
                    qc5 qc5Var2 = new qc5(this, objArr == true ? 1 : 0);
                    this.e4 = qc5Var2;
                    viewTreeObserver2.addOnPreDrawListener(qc5Var2);
                    return;
                }
                kb5 kb5Var = this.a4;
                if (kb5Var.getVisibility() == 0) {
                    ob5Var.h(re2Var);
                    ul.X3(kb5Var);
                    return;
                }
                kb5Var.setVisibility(0);
                zd5 zd5Var = this.d4;
                zd5Var.G(kb5Var, false);
                this.h2 = true;
                if (!ob5Var.b) {
                    ArrayList arrayList = zd5Var.e;
                    l96 l96Var = (l96) kb5Var.getLayoutManager();
                    if (l96Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((re2) arrayList.get(i)).equals(re2Var)) {
                                l96Var.g1(i, ul.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = bd5Var.getViewTreeObserver();
                z zVar = new z(this, re2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                bd5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            bg5 bg5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (re2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    te5 te5Var = (te5) arrayList4.get(i2);
                    ae5 ae5Var = te5Var.c;
                    if (ae5Var != null) {
                        ae5Var.setRenderer(null);
                        yd5 yd5Var = te5Var.d;
                        if (yd5Var != null) {
                            yd5Var.setRenderer(null);
                        }
                        ae5 ae5Var2 = te5Var.e;
                        if (ae5Var2 != null) {
                            ae5Var2.setRenderer(null);
                        }
                        arrayList2.add(te5Var.x);
                        te5Var.b(false);
                        te5Var.animate().alpha(0.0f).setListener(new lc5(this, te5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                bg5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    te5 te5Var2 = (te5) arrayList4.get(i3);
                    if (te5Var2.e != null && ((re2Var2 = te5Var2.x) == null || !re2Var2.equals(re2Var))) {
                        arrayList2.add(te5Var2.x);
                        te5Var2.b(false);
                        yd5 yd5Var2 = te5Var2.d;
                        if (yd5Var2 != null) {
                            yd5Var2.setRenderer(null);
                        }
                        ae5 ae5Var3 = te5Var2.c;
                        if (ae5Var3 != null) {
                            ae5Var3.setRenderer(null);
                        }
                        te5Var2.animate().alpha(0.0f).setListener(new lc5(this, te5Var2, b));
                    }
                }
                this.B4 = true;
                bg5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    ul.e3(new zh4(this, arrayList2, (byte) 22));
                }
            }
            boolean z2 = !ob5Var.b;
            ViewTreeObserver viewTreeObserver4 = bd5Var.getViewTreeObserver();
            nq1 nq1Var = new nq1(this, re2Var, z2);
            this.e4 = nq1Var;
            viewTreeObserver4.addOnPreDrawListener(nq1Var);
        }
    }

    public final int T0() {
        Integer num = this.j5;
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
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !se2.t0(M0)) {
            TLRPC.ChatFull N0 = qh7.s1(i2).N0(U0());
            String K = se2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? ez6.o(qh7.s1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = qh7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ck1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                qe2 qe2Var = this.P2;
                exportgroupcallinvite.call = qe2Var.h(qe2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new na5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ob5 ob5Var = this.P3;
            if (ob5Var.b) {
                return ob5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.Y1;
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
        if (this.j2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        this.j2 = true;
        this.t2.addAll(this.P2.g);
        this.u2.addAll(this.f2);
        this.v2.addAll(this.P2.j);
        this.w2.addAll(this.P2.m);
        this.x2.addAll(this.P2.l);
        this.I3 = sharedInstance.getCallState();
        qe2 qe2Var = this.P2;
        if (qe2Var == null) {
            qe2 qe2Var2 = sharedInstance.groupCall;
            this.P2 = qe2Var2;
            this.d4.c = qe2Var2;
            this.P3.setGroupCall(qe2Var2);
            qe2Var = this.P2;
            this.c4.c = qe2Var;
        }
        byte b = 0;
        ne5 ne5Var = this.R1;
        if (ne5Var != null) {
            ne5Var.H0(this.j1.a, qe2Var.h(false));
        }
        this.D1.setTitleRightMargin(ul.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        ad5 ad5Var = this.K1;
        if (ad5Var == null || ad5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, svb.x0(null, svb.sh, false), 0.3f, false, fg6.M0(2131742958, null), false, true);
        F1(true);
        this.n3.setText(fg6.M0(se2.W(this.O2) ? 2131743075 : 2131742974, null));
        bd5 bd5Var = this.F1;
        bd5Var.setVisibility(0);
        t7 t7Var = this.Y2;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bd5Var, (Property<bd5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bd5Var, (Property<bd5, Float>) View.TRANSLATION_Y, ul.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ad5Var, (Property<ad5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ad5Var, (Property<ad5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ad5Var, (Property<ad5, Float>) property, 0.0f);
        tta ttaVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, 0.0f);
        tta ttaVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ttaVar2, (Property<tta, Float>) property2, 0.0f), ObjectAnimator.ofFloat(ttaVar2, (Property<tta, Float>) property3, 0.0f), ObjectAnimator.ofFloat(ttaVar2, (Property<tta, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(n63.g);
        animatorSet.addListener(new rc5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                wd[] wdVarArr = {new wd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                qe2 qe2Var = this.P2;
                invitetogroupcall.call = qe2Var.h(qe2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new sa5(this, j, wdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    ul.f3(new ta5(this, wdVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = ul.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - ul.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        qe2 qe2Var = this.P2;
        return qe2Var != null && qe2Var.b.rtmp_stream;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        re2 re2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = yt7.x2;
        bd5 bd5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            qe2 qe2Var = this.P2;
            if (qe2Var == null || qe2Var.b.id != l.longValue()) {
                return;
            }
            qe2 qe2Var2 = this.P2;
            if (qe2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !qe2Var2.k())) {
                try {
                    Intent intent = new Intent(this.X1, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", U0());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.Q2);
                    intent.putExtra("peerChannelId", this.N2.channel_id);
                    intent.putExtra("peerChatId", this.N2.chat_id);
                    intent.putExtra("peerUserId", this.N2.user_id);
                    intent.putExtra("hash", this.R2);
                    intent.putExtra("peerAccessHash", this.N2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.Y3);
                    this.X1.startService(intent);
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                ul.f3(new ga5(this, b4), 3000L);
            }
            if (d1() && !this.P2.k()) {
                if (this.k2) {
                    return;
                }
                this.k2 = true;
                dismiss();
                return;
            }
            if (!this.j2 && VoIPService.getSharedInstance() != null) {
                this.P2.b(false);
                Y0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            z1();
            int childCount = bd5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = bd5Var.getChildAt(i5);
                if (childAt instanceof ig5) {
                    ((ig5) childAt).a(true, false);
                }
            }
            if (this.I4 != null) {
                this.h2 = true;
            } else {
                y0(true);
            }
            H1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.v3 == 4;
            G1(true, booleanValue);
            I1(true);
            if (z && ((b = this.v3) == 1 || b == 0)) {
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
                        ArrayList arrayList = qh7.s1(k5Var.a).y;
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
                    if (ai3.D(longValue)) {
                        TLRPC.User X1 = qh7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || ijc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = qh7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !se2.r0(M0) || M0.verified || i4 != 0) {
                            X0().k(0L, 44, M0, this.O2, null, null);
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
        if (i == yt7.z2) {
            ob5 ob5Var = this.P3;
            if (ob5Var.b && this.P2 != null) {
                boolean c = ob5Var.c();
                qe2 qe2Var3 = this.P2;
                if (qe2Var3 != null && ob5Var.b && (re2Var = ob5Var.e) != null && qe2Var3.d.f(k97.C1(re2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    re2 re2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        re2 re2Var3 = (re2) arrayList2.get(i4);
                        if (this.P2.P.g(k97.C1(re2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = re2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ob5Var.d != k97.C1(groupCallParticipant3.peer)) {
                                re2Var2 = re2Var3;
                            }
                        }
                        i4++;
                    }
                    if (re2Var2 != null) {
                        Q0(re2Var2);
                    }
                }
            }
            ob5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == yt7.S4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == yt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = xj.K(getContext(), fg6.M0(2131742900, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? se2.W(this.O2) ? fg6.M0(2131743046, null) : fg6.M0(2131742913, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? se2.W(this.O2) ? fg6.M0(2131743072, null) : fg6.M0(2131742964, null) : f10.k(new StringBuilder(fg6.M0(2131751063, null)), "\n", str));
                K.i(new ma5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == yt7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = k97.C1(this.q2);
            qe2 qe2Var4 = this.P2;
            if (qe2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) qe2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            ul.X3(bd5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(fg6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743100 : 2131743010, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == yt7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == yt7.C2) {
            int childCount2 = bd5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                ef9 H = bd5Var.H(bd5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof ig5) {
                        ig5 ig5Var = (ig5) view;
                        if (ig5Var.getParticipant() != null) {
                            ig5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == yt7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = k97.C1(this.q2);
            if (this.P2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            ul.X3(bd5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(fg6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743101 : 2131743011, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == yt7.l0) {
            y0(true);
            ul.X3(bd5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = qh7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            ul.X3(bd5Var);
            return;
        }
        if (i == yt7.A2) {
            kc5 kc5Var = this.p2;
            if (kc5Var != null) {
                kc5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == yt7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            hd5 hd5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            hd5Var.b(strArr);
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        bi5 bi5Var = this.u3;
        if (bi5Var != null) {
            bi5Var.dismiss();
        }
        this.h2 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        yt7.f(i).n(this, yt7.O0);
        yt7.f(i2).n(this, yt7.x2);
        yt7.f(i2).n(this, yt7.V);
        yt7.f(i2).n(this, yt7.w1);
        yt7.f(i2).n(this, yt7.C2);
        yt7.f(i2).n(this, yt7.G0);
        yt7.f(i2).n(this, yt7.l0);
        yt7.f(i2).n(this, 2);
        yt7.f(i2).n(this, yt7.A2);
        yt7.f(i2).n(this, yt7.z2);
        yt7.f(i2).n(this, yt7.V3);
        yt7.e().n(this, yt7.S4);
        yt7.e().n(this, yt7.E2);
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.X1 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.X1.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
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

    public final void e1(LaunchActivity launchActivity, qe2 qe2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final pe2 pe2Var;
        if (view instanceof ae5) {
            Q0(((ae5) view).getParticipant());
            return;
        }
        if (view instanceof ig5) {
            v1((ig5) view);
            return;
        }
        boolean z2 = view instanceof be5;
        final byte b = 0;
        final byte b2 = 1;
        od5 od5Var = this.E1;
        if (!z2) {
            if (i != od5Var.x) {
                if (i != od5Var.y) {
                    if (i == od5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                qe2 qe2Var2 = this.P2;
                if (qe2Var2 == null || qe2Var2.b == null) {
                    return;
                }
                pjc pjcVar = new pjc(launchActivity, this.a, new a83());
                qe2 qe2Var3 = this.P2;
                pjcVar.o2.addAll(qe2Var3 != null ? (Collection) Collection.-EL.stream(qe2Var3.e).map(new c10((byte) 8)).collect(Collectors.toSet()) : null);
                pjcVar.a1(false, true);
                pjcVar.n2 = new ga5(this, (byte) 9);
                pjcVar.a1(false, true);
                pjcVar.p2 = new lg2((Object) this, (Object) qe2Var, (byte) 25);
                pjcVar.show();
                return;
            }
            if (se2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && se2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = qh7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                qe2 qe2Var4 = this.P2;
                bi5 bi5Var = new bi5(context, i2, chat2, N0, qe2Var4.d, qe2Var4.n);
                this.u3 = bi5Var;
                bi5Var.setOnDismissListener(new ma5(this, (byte) 3));
                bi5 bi5Var2 = this.u3;
                bi5Var2.W1 = new xa5(this);
                bi5Var2.show();
                return;
            }
            return;
        }
        be5 be5Var = (be5) view;
        if (be5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", be5Var.getUser().id);
                if (be5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - od5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - od5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - od5Var.f;
                    if (this.h2) {
                        if (i5 >= 0) {
                            ArrayList arrayList = this.v2;
                            if (i5 < arrayList.size()) {
                                l = (Long) arrayList.get(i5);
                                z = false;
                            }
                        }
                        l = null;
                        z = false;
                    } else {
                        if (i5 >= 0 && i5 < this.P2.j.size()) {
                            l = (Long) this.P2.j.get(i5);
                            z = false;
                        }
                        l = null;
                        z = false;
                    }
                    if (!z || (pe2Var = (pe2) this.P2.k.get(l)) == null) {
                    }
                    sy5 I = sy5.I(this.c, this.H0, be5Var);
                    I.l(R.drawable.msg_endcall, fg6.M0(2131749207, null), new Runnable(this) { // from class: qa5
                        public final /* synthetic */ td5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            pe2 pe2Var2 = pe2Var;
                            final td5 td5Var = this.b;
                            final byte b5 = 1;
                            td5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = pe2Var2.a;
                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ra5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            td5 td5Var2 = td5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    qe2 qe2Var5 = td5Var.P2;
                                    if (qe2Var5 != null) {
                                        pe2Var2.b = false;
                                        qe2Var5.k.put(l2, pe2Var2);
                                        td5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = pe2Var2.a;
                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ra5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            td5 td5Var2 = td5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(pe2Var2.a));
                                    qh7.s1(td5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    qe2 qe2Var6 = td5Var.P2;
                                    if (qe2Var6 != null) {
                                        qe2Var6.j.remove(l2);
                                        td5Var.P2.n.remove(l2);
                                        td5Var.P2.k.remove(l2);
                                        td5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, pe2Var.a());
                    I.b(R.drawable.msg_remove, fg6.M0(2131749218, null), new Runnable(this) { // from class: qa5
                        public final /* synthetic */ td5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            pe2 pe2Var2 = pe2Var;
                            final td5 td5Var = this.b;
                            final byte b5 = 1;
                            td5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = pe2Var2.a;
                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ra5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            td5 td5Var2 = td5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    qe2 qe2Var5 = td5Var.P2;
                                    if (qe2Var5 != null) {
                                        pe2Var2.b = false;
                                        qe2Var5.k.put(l2, pe2Var2);
                                        td5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = pe2Var2.a;
                                    ConnectionsManager.getInstance(td5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ra5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            td5 td5Var2 = td5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        td5Var2.getClass();
                                                        break;
                                                    } else {
                                                        qh7.s1(td5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(pe2Var2.a));
                                    qh7.s1(td5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    qe2 qe2Var6 = td5Var.P2;
                                    if (qe2Var6 != null) {
                                        qe2Var6.j.remove(l2);
                                        td5Var.P2.n.remove(l2);
                                        td5Var.P2.k.remove(l2);
                                        td5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(svb.c0(ul.M(8.0f), ul.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - od5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - od5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // qy0
    public final boolean f0() {
        p5 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(getContext());
        return false;
    }

    public final void f1(qy0 qy0Var, wd wdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof gw1) {
            boolean ea = ((gw1) eVar).ea();
            this.m2 = true;
            this.n2 = true;
            ul.f3(new zg((Object) qy0Var, (Object) editTextBoldCursor, z, (Object) wdVar, (byte) 19), ea ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (qy0Var != null) {
            qy0Var.r0(true);
        } else if (wdVar != null) {
            wdVar.n(true);
        }
        if (z) {
            ul.f3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(false);
        }
        zc5 zc5Var = this.A1;
        b4d b4dVar = zc5Var.w;
        if (b4dVar != null) {
            b4dVar.b(false);
        }
        zc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        kb5 kb5Var = this.a4;
        if (kb5Var.getVisibility() == 0) {
            this.d4.G(kb5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(true);
        }
        zc5 zc5Var = this.A1;
        b4d b4dVar = zc5Var.w;
        if (b4dVar != null) {
            b4dVar.b(true);
        }
        zc5Var.G = false;
        this.w1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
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
            ul.g(str);
            if (ul.E3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof gw1) {
                z3 = ((gw1) eVar).ea();
                this.n2 = true;
                this.m2 = true;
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
                    str5 = se2.W(this.O2) ? fg6.a0("VoipChannelInviteText", null, 2131743074, str4) : fg6.a0("VoipGroupInviteText", null, 2131742966, str4);
                }
                tc5 tc5Var = new tc5(this, getContext(), str5, str3, str4, str3);
                this.g2 = tc5Var;
                tc5Var.j2 = new ad3((Object) this, (byte) 13);
                tc5Var.setOnDismissListener(new ma5(this, (byte) 2));
                ul.f3(new ga5(this, (byte) 7), !z3 ? 200L : 0L);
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
        tc5 tc5Var2 = new tc5(this, getContext(), str5, str3, str4, str3);
        this.g2 = tc5Var2;
        tc5Var2.j2 = new ad3((Object) this, (byte) 13);
        tc5Var2.setOnDismissListener(new ma5(this, (byte) 2));
        ul.f3(new ga5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        qe2 qe2Var = this.P2;
        if (qe2Var == null || qe2Var.b == null) {
            return;
        }
        wd wdVar = new wd(3, null, getContext());
        wdVar.t(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new io0((Object) this, (Object) wdVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    @Override // qy0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(svb.x0(null, svb.Dh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = svb.Wg;
                t7Var.O(svb.x0(null, i, false), false);
                t7Var.O(svb.x0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(svb.x0(null, svb.Tg, false));
            }
            int x0 = svb.x0(null, svb.Wg, false);
            u1(this.o3, x0);
            u1(this.p3, x0);
            u1(this.c3, x0);
            u1(this.d3, x0);
            u1(this.e3, x0);
            u1(this.n3, svb.x0(null, svb.kh, false));
            u1(this.a3, x0);
            u1(this.b3, x0);
            u1(this.i3, x0);
            u1(this.j3, x0);
            u1(this.k3, x0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], java.lang.String, nvb, td] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, nvb] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        String str;
        ?? r12;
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
            k5 k5Var = this.j1;
            TLObject X1 = j > 0 ? qh7.s1(k5Var.a).X1(Long.valueOf(j)) : qh7.s1(k5Var.a).M0(Long.valueOf(-j));
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(X1, Boolean.TRUE, null, null, null, null);
                        X0().k(0L, 30, X1, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = svb.eh;
                wd wdVar = alertDialog$Builder.a;
                wdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = svb.Wg;
                qwb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((fg6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.s(ul.M(12.0f));
                gf0 gf0Var = new gf0(getContext());
                gf0Var.setRoundRadius(ul.M(20.0f));
                frameLayout2.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                uc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    gf0Var.g(user, uc0Var);
                    str = ijc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    gf0Var.g(chat, uc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                xg4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((fg6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(fg6.M0(2131742996, null));
                    to9.r(null, null, 2131742997, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(fg6.M0(2131743015, null));
                    to9.r(null, null, 2131743016, new Object[]{str}, textView2);
                } else {
                    textView3.setText(fg6.M0(2131742939, null));
                    if (se2.W(this.O2)) {
                        to9.r(null, null, 2131743058, new Object[]{str, str5}, textView2);
                    } else {
                        to9.r(null, null, 2131742940, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = fg6.a0;
                frameLayout2.addView(textView3, n0f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(fg6.M0(2131742905, null), new c64(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(fg6.M0(2131742998, null), new tt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(fg6.M0(2131752563, r12), r12);
                wdVar.m(svb.x0(r12, svb.jh, false));
                wdVar.show();
                if (i != 2 || (textView = (TextView) wdVar.f(-1)) == null) {
                    return;
                }
                qwb.X(textView, svb.kh, r12);
                return;
            }
            byte b = 6;
            if (i == 6) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.X1.t0(new gw1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.N0(this.a);
                e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                if ((eVar instanceof gw1) && ((gw1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.t0(new gw1(bundle2));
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
                is5 is5Var = this.W3;
                if (is5Var == null || !is5Var.g()) {
                    TLRPC.User f = uic.h(k5Var.a).f();
                    is5 is5Var2 = new is5(0, true, true);
                    this.W3 = is5Var2;
                    is5Var2.I = true;
                    is5Var2.S = true;
                    is5Var2.H = true;
                    is5Var2.K = true;
                    is5Var2.T = true;
                    is5Var2.a = this.X1.N().getLastFragment();
                    is5 is5Var3 = this.W3;
                    ed5 ed5Var = new ed5(this, j);
                    this.X3 = ed5Var;
                    is5Var3.b = ed5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    is5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ga5(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = xj.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? fg6.M0(2131743362, null) : fg6.M0(2131751417, null);
                final wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M0;
                wdVar2.U = fg6.M0(j > 0 ? 2131742990 : 2131751420, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (qh7.s1(i7).N0(j2) == null) {
                        qh7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = svb.Wg;
                qwb.X(editText2, i8, null);
                editText2.setHint(j > 0 ? fg6.M0(2131743362, null) : fg6.M0(2131751417, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(svb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : yt7.d4;
                ki kiVar = new ki(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = kiVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(svb.x0(null, svb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, n0f.d(20, 20.0f, fg6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(fg6.a0 ? ul.M(24.0f) : 0, ul.M(8.0f), fg6.a0 ? 0 : ul.M(24.0f), ul.M(8.0f));
                editText2.addTextChangedListener(new li(i9, numberTextView));
                ul.V3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final zf zfVar = new zf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(fg6.M0(2131745619, null), zfVar);
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                wdVar2.O = new lf(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, n0f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                ul.G3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ag
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            wd wdVar3 = wdVar2;
                            if (wdVar3.isShowing()) {
                                zfVar.r(wdVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                wdVar2.m(svb.x0(null, svb.jh, false));
                wdVar2.show();
                wdVar2.r(svb.x0(null, i8, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, se2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = xj.a;
            if (ai3.D(j)) {
                TLRPC.User X12 = qh7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = qh7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743009;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743008;
            }
            String M02 = fg6.M0(i3, r15);
            wd wdVar3 = alertDialog$Builder3.a;
            wdVar3.S = M02;
            LinearLayout j3 = to9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = svb.Wg;
            qwb.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(fg6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750647;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743007;
            }
            editText3.setHint(fg6.M0(i4, str4));
            editText3.setBackground(svb.T(context2));
            editText3.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                qwb.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(fg6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(fg6.M0(2131748776, null));
                editText.setBackground(svb.T(context2));
                editText.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
            } else {
                editText = null;
            }
            ul.G3(editText3);
            j3.addView(editText3, n0f.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, n0f.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            uf ufVar = new uf(editText3, j, i10, editText4);
            alertDialog$Builder3.j(fg6.M0(2131745619, null), ufVar);
            alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
            byte b3 = 0;
            wdVar3.O = new vf(editText3, editText4, b3);
            wdVar3.m(svb.x0(null, svb.jh, false));
            wdVar3.show();
            wdVar3.r(svb.x0(null, i11, false));
            wf wfVar = new wf(wdVar3, ufVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(wfVar);
            } else {
                editText3.setOnEditorActionListener(wfVar);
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
    public final void n1(boolean z, ig5 ig5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        te5 te5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        te5 te5Var2;
        te5 te5Var3;
        float paddingLeft = this.b.getPaddingLeft() + ul.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + ul.M(14.0f);
        boolean z3 = this.M4;
        qb5 qb5Var = this.h1;
        bd5 bd5Var = this.F1;
        if (z3) {
            f2 = (bd5Var.getX() + (ig5Var.getX() + ig5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (bd5Var.getY() + (ig5Var.getY() + ig5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = ig5Var.getAvatarImageView().getMeasuredHeight() / bd5Var.getMeasuredWidth();
            i = (int) ((ig5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (qb5Var.E0.k(qb5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            ae5 ae5Var = this.J4;
            ob5 ob5Var = this.P3;
            if (ae5Var == null || !z2) {
                yd5 yd5Var = this.L4;
                if (yd5Var != null) {
                    te5 te5Var4 = this.K4;
                    kb5 kb5Var = this.a4;
                    if (te5Var4 == null) {
                        float x = (ob5Var.getX() + (kb5Var.getX() + (this.L4.getX() + yd5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ob5Var.getY() + (kb5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / bd5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (te5Var = this.K4) != null) {
                            te5Var.invalidate();
                            ob5Var.invalidate();
                            te5 te5Var5 = this.K4;
                            te5Var5.h = false;
                            te5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (ob5Var.getX() + (kb5Var.getX() + yd5Var.getX())) - paddingLeft;
                        f = (ob5Var.getY() + (kb5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    te5Var.invalidate();
                    ob5Var.invalidate();
                    te5 te5Var52 = this.K4;
                    te5Var52.h = false;
                    te5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (bd5Var.getX() + ae5Var.getX()) - paddingLeft;
                f = ((bd5Var.getY() + this.J4.getY()) + ul.M(2.0f)) - paddingTop;
                i = 0;
                f2 = x2;
            }
            f3 = 1.0f;
            if (!this.A4) {
            }
        }
        final float f6 = f;
        final float f7 = f3;
        final int i2 = i;
        pb5 pb5Var = this.p4;
        if (z) {
            sb5 sb5Var = this.o4;
            sb5Var.setScaleX(f7);
            sb5Var.setScaleY(f7);
            sb5Var.setTranslationX(f2);
            sb5Var.setTranslationY(f6);
            pb5Var.setAlpha(0.0f);
        }
        qb5Var.N(i2, i2);
        if (this.V3) {
            ub5 ub5Var = this.Q3;
            if (z) {
                ub5Var.setAlpha(0.0f);
            }
            er8.s(ub5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        er8.s(pb5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (te5Var3 = this.K4) != null) {
            te5Var3.h = false;
            te5Var3.j(true);
            if (qb5Var.E0.k(qb5Var.getCurrentItem()) != 0) {
                pe5 pe5Var = this.K4.a;
                pe5Var.F = false;
                c = 0;
                pe5Var.G = 0L;
                this.J4 = null;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ja5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        td5 td5Var = td5.this;
                        td5Var.S3 = floatValue;
                        td5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        sb5 sb5Var2 = td5Var.o4;
                        sb5Var2.setScaleX(f8);
                        sb5Var2.setScaleY(f8);
                        sb5Var2.setTranslationX((1.0f - td5Var.S3) * f2);
                        sb5Var2.setTranslationY((1.0f - td5Var.S3) * f6);
                        if (!td5Var.V3) {
                            td5Var.H4.setAlpha((int) (td5Var.S3 * 100.0f));
                        }
                        te5 te5Var6 = td5Var.K4;
                        if (te5Var6 != null) {
                            te5Var6.a.setRoundCorners((1.0f - td5Var.S3) * ul.M(8.0f));
                        }
                        sb5Var2.invalidate();
                        td5Var.b.invalidate();
                        qb5 qb5Var2 = td5Var.h1;
                        int i3 = (int) ((1.0f - td5Var.S3) * i2);
                        qb5Var2.N(i3, i3);
                    }
                });
                this.O4 = yt7.f(this.j1.a).p(new int[]{yt7.d0, yt7.a2, yt7.C}, this.O4, true);
                te5Var2 = this.J4 != null ? this.K4 : null;
                if (te5Var2 != null) {
                    te5Var2.f = true;
                }
                ofFloat.addListener(new ix((Object) this, (Object) te5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(n63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(n63.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    pe5 pe5Var2 = this.K4.a;
                    if (pe5Var2.F) {
                        pe5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ja5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td5 td5Var = td5.this;
                td5Var.S3 = floatValue;
                td5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                sb5 sb5Var2 = td5Var.o4;
                sb5Var2.setScaleX(f8);
                sb5Var2.setScaleY(f8);
                sb5Var2.setTranslationX((1.0f - td5Var.S3) * f2);
                sb5Var2.setTranslationY((1.0f - td5Var.S3) * f6);
                if (!td5Var.V3) {
                    td5Var.H4.setAlpha((int) (td5Var.S3 * 100.0f));
                }
                te5 te5Var6 = td5Var.K4;
                if (te5Var6 != null) {
                    te5Var6.a.setRoundCorners((1.0f - td5Var.S3) * ul.M(8.0f));
                }
                sb5Var2.invalidate();
                td5Var.b.invalidate();
                qb5 qb5Var2 = td5Var.h1;
                int i3 = (int) ((1.0f - td5Var.S3) * i2);
                qb5Var2.N(i3, i3);
            }
        });
        this.O4 = yt7.f(this.j1.a).p(new int[]{yt7.d0, yt7.a2, yt7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (te5Var2 != null) {
        }
        ofFloat.addListener(new ix((Object) this, (Object) te5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(n63.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        qe2 qe2Var = this.P2;
        if (qe2Var == null || qe2Var.b == null || (h = qe2Var.h(qe2Var.a)) == null) {
            return;
        }
        qe2 qe2Var2 = this.P2;
        long j = qe2Var2.b.id;
        TLRPC.Peer peer = qe2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? ai3.n(peer) : uic.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        bd5 bd5Var = this.F1;
        if (bd5Var.getVisibility() == 0) {
            ul.X3(bd5Var);
        }
        kb5 kb5Var = this.a4;
        if (kb5Var.getVisibility() == 0) {
            ul.X3(kb5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        kc5 kc5Var = this.p2;
        if (kc5Var != null) {
            kc5Var.a(false, false);
            return;
        }
        if (this.U3) {
            O0(true);
        } else if (this.P3.b) {
            Q0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((te5) arrayList.get(i)).j(true);
        }
        kc5 kc5Var = this.p2;
        if (kc5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        kc5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // qy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.add(this.j4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.I3 = i;
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        this.J3 = f;
        ob5 ob5Var = this.P3;
        float max = Math.max(f, ob5Var == null ? 0.0f : ob5Var.c);
        int i = svb.Yg;
        int x0 = svb.x0(null, i, false);
        int i2 = svb.Vg;
        int S0 = ul.S0(f, 1.0f, x0, svb.x0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = ul.S0(max, 1.0f, svb.x0(null, i, false), svb.x0(null, i2, false));
        int S02 = ul.S0(f, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, svb.ih, false));
        hd5 hd5Var = this.e2;
        if (hd5Var != null) {
            hd5Var.j = S02;
            vb vbVar = hd5Var.g;
            if (vbVar != null) {
                vbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        bd5 bd5Var = this.F1;
        bd5Var.setGlowColor(S02);
        byte b = this.v3;
        if (b == 3 || c1(b)) {
            this.r1.invalidate();
        }
        View view = this.v4;
        if (view != null) {
            int i3 = this.K3;
            int[] iArr = this.y4;
            iArr[0] = i3;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.x4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.x4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.w4.setBackgroundColor(iArr[0]);
        }
        int S03 = ul.S0(f, 1.0f, svb.x0(null, svb.sh, false), svb.x0(null, svb.th, false));
        this.p1.a(S03, S03);
        int S04 = ul.S0(f, 1.0f, svb.x0(null, svb.ah, false), svb.x0(null, svb.dh, false));
        int S05 = ul.S0(f, 1.0f, svb.x0(null, svb.bh, false), svb.x0(null, svb.gh, false));
        int w0 = svb.w0(svb.Di, this.H0);
        int childCount = bd5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = bd5Var.getChildAt(i4);
            if (childAt instanceof cg5) {
                cg5 cg5Var = (cg5) childAt;
                if (b1()) {
                    cg5Var.a(w0, w0);
                } else {
                    cg5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof ig5;
                mc5 mc5Var = this.D1;
                if (z) {
                    ((ig5) childAt).f(mc5Var.getTag() != null ? svb.gh : svb.bh, S05);
                } else if (childAt instanceof be5) {
                    ((be5) childAt).a(mc5Var.getTag() != null ? svb.gh : svb.bh, S05);
                }
            }
        }
        this.b.invalidate();
        bd5Var.invalidate();
        this.c.invalidate();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            bb5 bb5Var = this.k1;
            bb5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            bb5Var.invalidate();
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
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        qe2 qe2Var = this.P2;
        togglegroupcallsettings.call = qe2Var.h(qe2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        ar3 ar3Var = Utilities.d;
        Objects.requireNonNull(ar3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new kg2(ar3Var, b), new pa5(this, b));
    }

    public final void r1(float f) {
        bd5 bd5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ef9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        qe2 qe2Var = this.P2;
        if (qe2Var == null || (bd5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(k97.C1(this.q2))) == null) {
            return;
        }
        ob5 ob5Var = this.P3;
        if (ob5Var.b) {
            int i = 0;
            while (true) {
                kb5 kb5Var = this.a4;
                if (i >= kb5Var.getChildCount()) {
                    break;
                }
                yd5 yd5Var = (yd5) kb5Var.getChildAt(i);
                if (k97.C1(yd5Var.getParticipant().peer) == k97.C1(groupCallParticipant.peer)) {
                    yd5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = bd5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof ig5) {
                    ((ig5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ob5Var.i(groupCallParticipant, f * 15.0f);
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.R4 = i;
        this.S4 = i2;
        this.T4 = i3;
        this.U4 = i4;
        this.V4 = i5;
        this.W4 = i6;
        this.X4 = i7;
        this.Y4 = i8;
        this.Z4 = i9;
        this.a5 = i10;
        this.b5 = i11;
        this.c5 = i12;
        this.d5 = i13;
        this.e5 = i14;
        this.f5 = i15;
        this.g5 = i16;
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - ul.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        ob5 ob5Var = this.P3;
        ib5 ib5Var = this.U2;
        fb5 fb5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - ul.M(14.0f))));
            i = (int) (ul.M(ul.Q1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float h = iq1.h(min, 0.1f, 1.2f, 1.0f);
            fb5Var.setScaleX(Math.max(0.9f, h));
            fb5Var.setScaleY(Math.max(0.9f, h));
            float f3 = 1.0f - (min * 1.2f);
            fb5Var.setAlpha((1.0f - ob5Var.c) * Math.max(0.0f, f3));
            ib5Var.setScaleX(Math.max(0.9f, h));
            ib5Var.setScaleY(Math.max(0.9f, h));
            ib5Var.setAlpha((1.0f - ob5Var.c) * Math.max(0.0f, f3));
        } else {
            fb5Var.setScaleX(1.0f);
            fb5Var.setScaleY(1.0f);
            fb5Var.setAlpha(1.0f - ob5Var.c);
            ib5Var.setScaleX(1.0f);
            ib5Var.setScaleY(1.0f);
            ib5Var.setAlpha(1.0f - ob5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(44.0f)) - f4));
        hc5 hc5Var = this.G1;
        if (hc5Var != null) {
            hc5Var.setTranslationY(Math.max(ul.M(4.0f), (f - ul.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (se2.w(2, r35.O2) != false) goto L183;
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
        ig5 ig5Var;
        rd5 rd5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        sr5 m;
        sr5 m2;
        boolean z2;
        ed5 ed5Var;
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
        if (!this.M1.k() && getContext() != null) {
            if (this.N4 || this.U3) {
                O0(true);
                return false;
            }
            wc5 wc5Var = this.Q4;
            if (wc5Var != null) {
                wc5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof ae5) {
                ae5 ae5Var = (ae5) view;
                if (ae5Var.getParticipant() != this.P2.z) {
                    ig5Var = new ig5(ae5Var.getContext());
                    ig5Var.e(this.j1, ae5Var.getParticipant().a, this.P2, k97.C1(this.q2), null, false);
                    hm hmVar = ig5Var.s;
                    if (hmVar != null) {
                        hmVar.f();
                    }
                    this.M4 = false;
                    this.J4 = ae5Var;
                    this.K4 = ae5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(ig5Var, n0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (ig5Var != null) {
                        boolean z4 = (q5 || r5 || ul.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = ig5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new wq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ha5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            vc5 vc5Var = new vc5(getContext(), linearLayout, linearLayout2);
                            vc5Var.setMinimumWidth(ul.M(240.0f));
                            vc5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = ul.S0(this.J3, 1.0f, svb.x0(null, svb.Zg, false), svb.x0(null, svb.ih, false));
                            if (linearLayout2 == null || ig5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                rd5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                vc5Var.addView(linearLayout2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                rd5Var = new rd5(this, getContext(), participant);
                                linearLayout2.addView(rd5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(ul.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            vc5Var.addView(linearLayout, n0f.k(0.0f, rd5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            kd kdVar = new kd(getContext(), vc5Var);
                            kdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(kdVar, n0f.c(-2.0f, -2));
                            long C1 = k97.C1(participant.peer);
                            rd5 rd5Var2 = rd5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof TLRPC.TL_peerUser;
                            k5 k5Var = this.j1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (se2.T(this.O2)) {
                                qh7 s1 = qh7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                qm6 qm6Var = (qm6) s1.s1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = qm6Var == null ? null : (TLRPC.ChannelParticipant) qm6Var.f(j2);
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
                                TLRPC.ChatFull N0 = qh7.s1(k5Var.a).N0(U0());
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
                            if (ig5Var.c()) {
                                if (b1() && ig5Var.L) {
                                    str = null;
                                    f10.s(null, 2131742988, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(fg6.M0(ig5Var.b.getImageReceiver().E() ? 2131743099 : 2131742836, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743101;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743011;
                                    }
                                    arrayList.add(fg6.M0(i4, str3));
                                } else {
                                    arrayList.add(fg6.M0(TextUtils.isEmpty(str4) ? 2131743100 : 2131743010, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131743009;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743008;
                                }
                                arrayList.add(fg6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        f10.t(null, 2131742912, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    f10.t(null, 2131742953, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(fg6.M0(2131742994, null));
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
                                    if (j3 != 0 && !se2.m0(this.a, j3)) {
                                        f10.s(null, 2131742947, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            qe2 qe2Var = this.P2;
                                            if (qe2Var != null && (groupCall = qe2Var.b) != null && groupCall.creator) {
                                                f10.s(null, 2131742905, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                f10.s(null, 2131742945, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    f10.t(null, 2131742912, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    f10.t(null, 2131742952, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !se2.m0(this.a, j4)) {
                                        f10.t(null, 2131742947, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                f10.t(null, 2131742946, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = svb.Wg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(svb.x0(null, i8, false), svb.x0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = svb.kh;
                                    c8Var.d(svb.x0(null, i9, false), svb.x0(null, i9, false));
                                }
                                c8Var.setSelectorColor(svb.x0(r52, svb.Tg, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new xf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            kdVar.addView(vc5Var, n0f.x(-2, -2, 51));
                            bd5 bd5Var = this.F1;
                            bd5Var.G0();
                            this.N1.X = false;
                            this.I4 = ig5Var;
                            ig5Var.setAboutVisible(true);
                            this.b.invalidate();
                            bd5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = qh7.s1(i10).X1(Long.valueOf(C1));
                                m = sr5.m(i11, 0, X1);
                                m2 = sr5.m(i11, 1, X1);
                                j = C1;
                                if (qh7.s1(this.a).Y1(j) == null) {
                                    qh7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = qh7.s1(i12).M0(Long.valueOf(-j));
                                m = sr5.m(i13, 0, M0);
                                m2 = sr5.m(i13, 1, M0);
                            }
                            te5 te5Var = this.K4;
                            boolean z7 = te5Var != null && te5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    gf0 avatarImageView = this.I4.getAvatarImageView();
                                    qb5 qb5Var = this.h1;
                                    qb5Var.setParentAvatarImage(avatarImageView);
                                    qb5Var.setHasActiveVideo(z7);
                                    qb5Var.M(j, true);
                                    qb5Var.setCreateThumbFromParent(true);
                                    qb5Var.H(null, m, m2, true);
                                    te5 te5Var2 = this.K4;
                                    if (te5Var2 != null) {
                                        te5Var2.h = true;
                                        te5Var2.j(true);
                                    }
                                    if (k97.C1(this.q2) == j && this.W3 != null && (ed5Var = this.X3) != null && (fileLocation = ed5Var.c) != null) {
                                        qb5Var.A(ed5Var.d, sr5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, n0f.c(-2.0f, -2));
                                this.V3 = true;
                                ub5 ub5Var = this.Q3;
                                if (ub5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - ul.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -ul.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(qo2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -ul.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / yt7.J2));
                                    ub5Var.setBackground(new BitmapDrawable(createBitmap));
                                    ub5Var.setAlpha(0.0f);
                                    ub5Var.setVisibility(0);
                                    ub5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (rd5Var2 != null) {
                                    rd5Var2.invalidate();
                                }
                                n1(z8, ig5Var);
                                yd5 yd5Var = this.L4;
                                if (yd5Var != null) {
                                    yd5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            wc5 wc5Var2 = new wc5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = wc5Var2;
                            wc5Var2.e = true;
                            wc5Var2.c = (short) 220;
                            wc5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            yd5 yd5Var2 = this.L4;
                            if (yd5Var2 != null) {
                                boolean z9 = q5;
                                ob5 ob5Var = this.P3;
                                kb5 kb5Var = this.a4;
                                if (z9) {
                                    x = ul.M(32.0f) + (((int) (ob5Var.getX() + (kb5Var.getX() + yd5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ob5Var.getY() + (kb5Var.getY() + this.L4.getY()))) - ul.M(6.0f);
                                } else {
                                    int x2 = ((int) (ob5Var.getX() + (kb5Var.getX() + yd5Var2.getX()))) - ul.M(14.0f);
                                    y = (int) ((ob5Var.getY() + (kb5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((bd5Var.getX() + bd5Var.getMeasuredWidth()) + ul.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = ig5Var.getY() + bd5Var.getY();
                                    measuredHeight = ig5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + bd5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) bd5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(bd5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, lo.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof yd5) {
                    yd5 yd5Var3 = (yd5) view;
                    if (yd5Var3.getParticipant() != this.P2.z.a) {
                        ig5Var = new ig5(yd5Var3.getContext());
                        ig5Var.e(this.j1, yd5Var3.getParticipant(), this.P2, k97.C1(this.q2), null, false);
                        hm hmVar2 = ig5Var.s;
                        if (hmVar2 != null) {
                            hmVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = yd5Var3;
                        te5 renderer = yd5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(ig5Var, n0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    ig5Var = (ig5) view;
                    this.M4 = true;
                }
                if (ig5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            vk5 vk5Var = new vk5(8, null, getContext(), true);
            this.b2 = vk5Var;
            vk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, n0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = se2.W(this.O2);
            vk5 vk5Var2 = this.b2;
            if (W) {
                vk5Var2.setText(fg6.M0(2131743059, null));
            } else {
                vk5Var2.setText(fg6.M0(2131742941, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-ul.m);
        this.b2.c(view);
    }

    public final void x1() {
        qe2 qe2Var = this.P2;
        if (qe2Var == null || qe2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        qe2 qe2Var2 = this.P2;
        togglegroupcallsettings.call = qe2Var2.h(qe2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        ar3 ar3Var = Utilities.d;
        Objects.requireNonNull(ar3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new kg2(ar3Var, (byte) 0), new pa5(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0245 A[EDGE_INSN: B:119:0x0245->B:120:0x0245 BREAK  A[LOOP:2: B:94:0x0201->B:101:0x0240], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ae A[LOOP:3: B:140:0x02a8->B:142:0x02ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019e A[LOOP:1: B:88:0x019c->B:89:0x019e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0205  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(boolean z) {
        bd5 bd5Var;
        od5 od5Var;
        ob5 ob5Var;
        bd5 bd5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        bd5 bd5Var3;
        ob5 ob5Var2;
        boolean z3;
        kb5 kb5Var;
        ?? r0;
        ?? r8;
        qe2 qe2Var;
        boolean z4;
        re2 re2Var;
        re2 re2Var2;
        ef9 H;
        kt4 kt4Var;
        td5 td5Var = this;
        od5 od5Var2 = td5Var.E1;
        ob5 ob5Var3 = td5Var.P3;
        if (ob5Var3 == null || (bd5Var = td5Var.F1) == null || td5Var.P2 == null || td5Var.h2) {
            return;
        }
        if (ob5Var3.b) {
            ob5Var3.setVisibleParticipant(true);
        }
        long C1 = k97.C1(td5Var.P2.J);
        if (C1 != k97.C1(td5Var.q2) && td5Var.P2.d.f(C1) != null) {
            td5Var.q2 = td5Var.P2.J;
        }
        int childCount = bd5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = bd5Var.getChildAt(i8);
            ef9 H2 = bd5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = td5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(td5Var.P2.f);
        } else if (ob5Var3.b) {
            arrayList3.addAll(td5Var.P2.f);
            re2 re2Var3 = ob5Var3.e;
            if (re2Var3 != null) {
                arrayList3.remove(re2Var3);
            }
        }
        if (bd5Var.getItemAnimator() != null && !z) {
            bd5Var.setItemAnimator(null);
        } else if (bd5Var.getItemAnimator() == null && z) {
            bd5Var.setItemAnimator(td5Var.M1);
        }
        try {
            kt4Var = new kt4((Object) od5Var2, (byte) 4);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    od5Var = od5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                od5Var = od5Var2;
                bd5Var2 = bd5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ob5Var = ob5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            od5Var = od5Var2;
            ob5Var = ob5Var3;
            bd5Var2 = bd5Var;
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
                        ob5Var = ob5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ob5Var = ob5Var3;
                    }
                    try {
                        bd5Var2 = bd5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        td5Var = this;
                                        od5Var = od5Var2;
                                        try {
                                            td5Var.s1(od5Var2.L, od5Var2.x, od5Var2.d, od5Var2.e, od5Var2.f, od5Var2.h, od5Var2.n, od5Var2.r, od5Var2.s, od5Var2.w, od5Var2.H, od5Var2.I, od5Var2.J, od5Var2.K, od5Var2.y, od5Var2.E);
                                            od5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        td5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        od5Var = od5Var2;
                                        if4.g(e, z2);
                                        od5Var.f();
                                        ArrayList arrayList4 = td5Var.P2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = td5Var.t2;
                                        arrayList5.clear();
                                        arrayList5.addAll(td5Var.P2.g);
                                        ArrayList arrayList6 = td5Var.u2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = td5Var.v2;
                                        arrayList7.clear();
                                        arrayList7.addAll(td5Var.P2.j);
                                        ArrayList arrayList8 = td5Var.w2;
                                        arrayList8.clear();
                                        arrayList8.addAll(td5Var.P2.m);
                                        ArrayList arrayList9 = td5Var.x2;
                                        arrayList9.clear();
                                        arrayList9.addAll(td5Var.P2.l);
                                        od5 od5Var3 = od5Var;
                                        td5Var.y2 = od5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            bd5Var3 = bd5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            bd5Var2 = bd5Var3;
                                        }
                                        boolean c = ob5Var.c();
                                        ob5Var2 = ob5Var;
                                        if (ob5Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            zd5 zd5Var = td5Var.d4;
                                            kb5Var = td5Var.a4;
                                            zd5Var.G(kb5Var, z2);
                                            if (kb5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (bd5Var3.getVisibility() == 0) {
                                            }
                                            r0 = td5Var.O3;
                                            r0.clear();
                                            r0.addAll(td5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            qe2Var = td5Var.P2;
                                            if (qe2Var != null) {
                                            }
                                            qe2 qe2Var2 = td5Var.P2;
                                            if (qe2Var2 != null) {
                                            }
                                            td5Var.n5.a(z4, z);
                                            if (z4 == td5Var.u4) {
                                            }
                                        }
                                        z3 = false;
                                        zd5 zd5Var2 = td5Var.d4;
                                        kb5Var = td5Var.a4;
                                        zd5Var2.G(kb5Var, z2);
                                        if (kb5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (bd5Var3.getVisibility() == 0) {
                                        }
                                        r0 = td5Var.O3;
                                        r0.clear();
                                        r0.addAll(td5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        qe2Var = td5Var.P2;
                                        if (qe2Var != null) {
                                        }
                                        qe2 qe2Var22 = td5Var.P2;
                                        if (qe2Var22 != null) {
                                        }
                                        td5Var.n5.a(z4, z);
                                        if (z4 == td5Var.u4) {
                                        }
                                    }
                                    try {
                                        p48.a(td5Var.h5, true).b(kt4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        if4.g(e, z2);
                                        od5Var.f();
                                        ArrayList arrayList42 = td5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = td5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(td5Var.P2.g);
                                        ArrayList arrayList62 = td5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = td5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(td5Var.P2.j);
                                        ArrayList arrayList82 = td5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(td5Var.P2.m);
                                        ArrayList arrayList92 = td5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(td5Var.P2.l);
                                        od5 od5Var32 = od5Var;
                                        td5Var.y2 = od5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            bd5Var3 = bd5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            bd5Var2 = bd5Var3;
                                        }
                                        boolean c2 = ob5Var.c();
                                        ob5Var2 = ob5Var;
                                        if (ob5Var2.b) {
                                        }
                                        z3 = false;
                                        zd5 zd5Var22 = td5Var.d4;
                                        kb5Var = td5Var.a4;
                                        zd5Var22.G(kb5Var, z2);
                                        if (kb5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (bd5Var3.getVisibility() == 0) {
                                        }
                                        r0 = td5Var.O3;
                                        r0.clear();
                                        r0.addAll(td5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        qe2Var = td5Var.P2;
                                        if (qe2Var != null) {
                                        }
                                        qe2 qe2Var222 = td5Var.P2;
                                        if (qe2Var222 != null) {
                                        }
                                        td5Var.n5.a(z4, z);
                                        if (z4 == td5Var.u4) {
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
                            od5Var = od5Var2;
                            if4.g(e, z2);
                            od5Var.f();
                            ArrayList arrayList422 = td5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = td5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(td5Var.P2.g);
                            ArrayList arrayList622 = td5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = td5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(td5Var.P2.j);
                            ArrayList arrayList822 = td5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(td5Var.P2.m);
                            ArrayList arrayList922 = td5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(td5Var.P2.l);
                            od5 od5Var322 = od5Var;
                            td5Var.y2 = od5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                bd5Var3 = bd5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                bd5Var2 = bd5Var3;
                            }
                            boolean c22 = ob5Var.c();
                            ob5Var2 = ob5Var;
                            if (ob5Var2.b) {
                            }
                            z3 = false;
                            zd5 zd5Var222 = td5Var.d4;
                            kb5Var = td5Var.a4;
                            zd5Var222.G(kb5Var, z2);
                            if (kb5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (bd5Var3.getVisibility() == 0) {
                            }
                            r0 = td5Var.O3;
                            r0.clear();
                            r0.addAll(td5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            qe2Var = td5Var.P2;
                            if (qe2Var != null) {
                            }
                            qe2 qe2Var2222 = td5Var.P2;
                            if (qe2Var2222 != null) {
                            }
                            td5Var.n5.a(z4, z);
                            if (z4 == td5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        bd5Var2 = bd5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        od5Var = od5Var2;
                        if4.g(e, z2);
                        od5Var.f();
                        ArrayList arrayList4222 = td5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = td5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(td5Var.P2.g);
                        ArrayList arrayList6222 = td5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = td5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(td5Var.P2.j);
                        ArrayList arrayList8222 = td5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(td5Var.P2.m);
                        ArrayList arrayList9222 = td5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(td5Var.P2.l);
                        od5 od5Var3222 = od5Var;
                        td5Var.y2 = od5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            bd5Var3 = bd5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            bd5Var2 = bd5Var3;
                        }
                        boolean c222 = ob5Var.c();
                        ob5Var2 = ob5Var;
                        if (ob5Var2.b) {
                        }
                        z3 = false;
                        zd5 zd5Var2222 = td5Var.d4;
                        kb5Var = td5Var.a4;
                        zd5Var2222.G(kb5Var, z2);
                        if (kb5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (bd5Var3.getVisibility() == 0) {
                        }
                        r0 = td5Var.O3;
                        r0.clear();
                        r0.addAll(td5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        qe2Var = td5Var.P2;
                        if (qe2Var != null) {
                        }
                        qe2 qe2Var22222 = td5Var.P2;
                        if (qe2Var22222 != null) {
                        }
                        td5Var.n5.a(z4, z);
                        if (z4 == td5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    ob5Var = ob5Var3;
                    bd5Var2 = bd5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                od5Var = od5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ob5Var = ob5Var3;
                bd5Var2 = bd5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            od5Var = od5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ob5Var = ob5Var3;
            bd5Var2 = bd5Var;
            if4.g(e, z2);
            od5Var.f();
            ArrayList arrayList42222 = td5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = td5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(td5Var.P2.g);
            ArrayList arrayList62222 = td5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = td5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(td5Var.P2.j);
            ArrayList arrayList82222 = td5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(td5Var.P2.m);
            ArrayList arrayList92222 = td5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(td5Var.P2.l);
            od5 od5Var32222 = od5Var;
            td5Var.y2 = od5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                bd5Var3 = bd5Var2;
                if (i5 < i4) {
                }
                i5++;
                bd5Var2 = bd5Var3;
            }
            boolean c2222 = ob5Var.c();
            ob5Var2 = ob5Var;
            if (ob5Var2.b) {
            }
            z3 = false;
            zd5 zd5Var22222 = td5Var.d4;
            kb5Var = td5Var.a4;
            zd5Var22222.G(kb5Var, z2);
            if (kb5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (bd5Var3.getVisibility() == 0) {
            }
            r0 = td5Var.O3;
            r0.clear();
            r0.addAll(td5Var.N3);
            while (r8 < r0.size()) {
            }
            qe2Var = td5Var.P2;
            if (qe2Var != null) {
            }
            qe2 qe2Var222222 = td5Var.P2;
            if (qe2Var222222 != null) {
            }
            td5Var.n5.a(z4, z);
            if (z4 == td5Var.u4) {
            }
        }
        ArrayList arrayList422222 = td5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            td5Var.N1.g1(i2, view.getTop() - bd5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = td5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(td5Var.P2.g);
        ArrayList arrayList622222 = td5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = td5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(td5Var.P2.j);
        ArrayList arrayList822222 = td5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(td5Var.P2.m);
        ArrayList arrayList922222 = td5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(td5Var.P2.l);
        od5 od5Var322222 = od5Var;
        td5Var.y2 = od5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            bd5Var3 = bd5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = bd5Var3.getChildAt(i5);
            if (((childAt2 instanceof ig5) || (childAt2 instanceof be5)) && (H = bd5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof ig5) {
                    ((ig5) childAt2).setDrawDivider(H.b() != od5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((be5) childAt2).setDrawDivider(H.b() != od5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            bd5Var2 = bd5Var3;
        }
        boolean c22222 = ob5Var.c();
        ob5Var2 = ob5Var;
        if (ob5Var2.b && (re2Var2 = ob5Var2.e) != null && !qe2.E(re2Var2.a, re2Var2.b, td5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                td5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                td5Var.Q0((re2) arrayList2.get(0));
            }
            zd5 zd5Var222222 = td5Var.d4;
            kb5Var = td5Var.a4;
            zd5Var222222.G(kb5Var, z2);
            if (kb5Var.getVisibility() == 0) {
                ul.X3(kb5Var);
            }
            if (r5) {
                td5Var.c4.I(td5Var.b4, z2);
            }
            if (bd5Var3.getVisibility() == 0) {
                ul.X3(bd5Var3);
            }
            r0 = td5Var.O3;
            r0.clear();
            r0.addAll(td5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((te5) r0.get(r8)).j(z2);
            }
            qe2Var = td5Var.P2;
            if (qe2Var != null && ob5Var2.b && (re2Var = ob5Var2.e) != null) {
                qe2Var.d.f(k97.C1(re2Var.a.peer));
            }
            qe2 qe2Var2222222 = td5Var.P2;
            z4 = (qe2Var2222222 != null || qe2Var2222222.f.isEmpty()) ? z3 : z2;
            td5Var.n5.a(z4, z);
            if (z4 == td5Var.u4) {
                td5Var.u4 = z4;
                if (r5) {
                    td5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        zd5 zd5Var2222222 = td5Var.d4;
        kb5Var = td5Var.a4;
        zd5Var2222222.G(kb5Var, z2);
        if (kb5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (bd5Var3.getVisibility() == 0) {
        }
        r0 = td5Var.O3;
        r0.clear();
        r0.addAll(td5Var.N3);
        while (r8 < r0.size()) {
        }
        qe2Var = td5Var.P2;
        if (qe2Var != null) {
            qe2Var.d.f(k97.C1(re2Var.a.peer));
        }
        qe2 qe2Var22222222 = td5Var.P2;
        if (qe2Var22222222 != null) {
        }
        td5Var.n5.a(z4, z);
        if (z4 == td5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        qe2 qe2Var = this.P2;
        juc jucVar = this.q1;
        juc jucVar2 = this.m1;
        juc jucVar3 = this.o1;
        juc jucVar4 = this.l1;
        juc jucVar5 = this.n1;
        juc jucVar6 = this.p1;
        juc jucVar7 = this.r1;
        bb5 bb5Var = this.k1;
        boolean z7 = false;
        if (qe2Var == null || qe2Var.k()) {
            bb5Var.c(jucVar7, this.K2 > 0.1f, z);
            bb5Var.c(jucVar6, this.K2 > 0.1f, z);
            bb5Var.c(jucVar3, this.K2 > 0.1f, z);
            bb5Var.c(jucVar5, false, z);
            bb5Var.c(jucVar4, false, z);
            bb5Var.c(jucVar2, false, z);
            bb5Var.c(jucVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
        Boolean bool = this.i5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            TLRPC.GroupCall groupCall = this.P2.b;
            z2 = groupCall != null && groupCall.messages_enabled;
        }
        if ((z9 || !this.P2.c()) && !z8) {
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
        if (q5) {
            z5 = false;
        } else {
            z7 = z6;
        }
        bb5Var.c(jucVar7, true, z);
        bb5Var.c(jucVar6, true, z);
        bb5Var.c(jucVar5, z4, z);
        bb5Var.c(jucVar4, z7, z);
        bb5Var.c(jucVar3, z3, z);
        bb5Var.c(jucVar2, z5, z);
        bb5Var.c(jucVar, z2, z);
    }

    public final void z0(ae5 ae5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (ae5Var.getRenderer() != null) {
                ae5Var.getRenderer().setPrimaryView(null);
                ae5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (ae5Var.getRenderer() == null) {
            ae5Var.setRenderer(te5.c(this.N3, this.P3, ae5Var, null, null, ae5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        qe2 qe2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        qe2 qe2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (qe2Var2 == null || qe2Var2.k()) {
            this.Y2.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.P2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M0 = qh7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = se2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (y || (((!se2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (se2.t0(this.O2) || se2.y(3, this.O2))) || (se2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && se2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        qe2 qe2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (qe2Var3 == null || (groupCall2 = qe2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(k97.C1(this.q2));
        qe2 qe2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (qe2Var4 == null || qe2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(fma.D0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(fg6.M0(fma.D0 ? 2131742874 : 2131742875, null));
        qe2 qe2Var5 = this.P2;
        int i = (qe2Var5 == null || qe2Var5.k() || !DictationAsr.N()) ? 8 : 0;
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i);
        boolean a = id6.a();
        this.f3.a(a, false);
        c8Var5.setSubtext(fg6.M0(a ? 2131744909 : 2131744910, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (!this.P2.c() || this.P2.k()) {
                c8Var9.setVisibility(8);
            } else {
                c8Var9.setVisibility(0);
            }
            t7Var2.setVisibility(8);
            boolean z = this.P2.w;
            pd5 pd5Var = this.S2;
            pd5Var.f = z;
            pd5Var.d = 1.0f;
            pd5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            ga5 ga5Var = this.t3;
            if (z2) {
                if (ga5Var == null) {
                    ga5 ga5Var2 = new ga5(this, (byte) 6);
                    this.t3 = ga5Var2;
                    ul.f3(ga5Var2, 1000L);
                }
                c8Var8.setText(fg6.M0(2131742917, null));
            } else {
                if (ga5Var != null) {
                    ul.r(ga5Var);
                    this.t3 = null;
                }
                c8Var8.setText(fg6.M0(2131742942, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(fg6.M0(2131743030, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(fg6.M0(2131743028, null), R.drawable.msg_screencast_off, null);
            }
            D1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.P2.c() || z4) || this.P2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(fg6.M0(2131743028, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(fg6.M0(2131743028, null));
            } else {
                c8Var9.k(fg6.M0(2131743030, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(fg6.M0(2131743030, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.Q(4, (b1() && ((qe2Var = this.P2) == null || (groupCall = qe2Var.b) == null || !groupCall.creator)) ? false : true);
        this.c3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.Q2) || d1() || this.q2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long C1 = k97.C1(this.q2);
            boolean D = ai3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? qh7.s1(i2).X1(Long.valueOf(C1)) : qh7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || se2.W(chat3) || !d1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != ul.M(96.0f)) {
            layoutParams.rightMargin = ul.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(ul.M(48.0f) << 1);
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

    @Override // wa4
    public final void J(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

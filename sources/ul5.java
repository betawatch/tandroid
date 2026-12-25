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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_declineConferenceCallInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ul5 extends h01 implements r28, VoIPService.StateListener, fg4 {
    public static ul5 r5;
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
    public bl9 C1;
    public final vi9 C2;
    public final tl5[] C3;
    public final mj5 C4;
    public final bl5 D1;
    public final vi9 D2;
    public float D3;
    public boolean D4;
    public final kp E1;
    public boolean E2;
    public tl5 E3;
    public boolean E4;
    public final ij5 F1;
    public final gn0 F2;
    public tl5 F3;
    public RenderNode F4;
    public final nk5 G1;
    public final gn0 G2;
    public long G3;
    public float G4;
    public final pl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final dl5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final ik5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final dk5 K4;
    public final gk5 L1;
    public final Matrix L2;
    public int L3;
    public io5 L4;
    public final q4b M1;
    public final Paint M2;
    public float M3;
    public bm5 M4;
    public final cl5 N1;
    public float N2;
    public int N3;
    public um5 N4;
    public final q4b O1;
    public float O2;
    public boolean O3;
    public zl5 O4;
    public final kl5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final jm4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public dh2 S2;
    public final pj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final vj5 T3;
    public yk5 T4;
    public final om5 U1;
    public final String U2;
    public final jk5 U3;
    public int U4;
    public final int V1;
    public final ql5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final gj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final jj5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public i06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public fl5 a4;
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
    public final lj5 d4;
    public int d5;
    public ts5 e2;
    public final c8 e3;
    public final un9 e4;
    public int e5;
    public ts5 f2;
    public final c8 f3;
    public final bo5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final am5 g4;
    public int g5;
    public il5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final zl6 i3;
    public final hh1 i4;
    public int i5;
    public vk5 j2;
    public final bm6 j3;
    public boolean j4;
    public int j5;
    public final rj5 k1;
    public boolean k2;
    public final yl6 k3;
    public final ArrayList k4;
    public final zk5 k5;
    public final wi5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ji5 m4;
    public Integer m5;
    public final cj5 n1;
    public boolean n2;
    public final c8 n3;
    public final hj5 n4;
    public final ep0 n5;
    public final i8d o1;
    public final RectF o2;
    public final c8 o3;
    public final vs3 o4;
    public final ep0 o5;
    public final i8d p1;
    public boolean p2;
    public final c8 p3;
    public final ji5 p4;
    public final gg4 p5;
    public final i8d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final ep0 q5;
    public final i8d r1;
    public float r2;
    public final c8 r3;
    public final tj5 r4;
    public final i8d s1;
    public lk5 s2;
    public final c8 s3;
    public final qj5 s4;
    public final i8d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final i8d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final dj5 v1;
    public final Paint v2;
    public final qpd v3;
    public final vi9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ji5 w3;
    public byte w4;
    public final ck5 x1;
    public final ArrayList x2;
    public zp5 x3;
    public boolean x4;
    public final bk5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final zj5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public ul5(final LaunchActivity launchActivity, k5 k5Var, dh2 dh2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((z6c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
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
        this.v3 = new qpd(new ji5(this, (byte) 4));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new tl5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new hh1();
        this.k4 = new ArrayList();
        this.m4 = new ji5(this, b);
        this.n4 = new hj5(this);
        this.o4 = new vs3((byte) 12);
        this.p4 = new ji5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new zk5(this);
        k93 k93Var = k93.f;
        this.n5 = new ep0(2, this, k93Var, 350L);
        this.o5 = new ep0(3, this, k93Var, 220L, true);
        this.p5 = new gg4(4, this, k93Var, 350L);
        final ul5 ul5Var = this;
        ul5Var.q5 = new ep0(5, this, k93Var, 350L);
        cn.T(ul5Var.getWindow());
        ul5Var.T0 = true;
        ul5Var.m1 = k5Var;
        ul5Var.S2 = dh2Var;
        ul5Var.Q2 = inputPeer;
        ul5Var.R2 = chat;
        ul5Var.U2 = str;
        ul5Var.a = k5Var.a;
        ul5Var.T2 = z;
        ul5Var.K0 = new za3();
        ul5Var.R0 = true;
        ul5Var.S0 = true;
        ul5Var.V1 = cq7.w1(ul5Var.a).r4.K.f();
        ul5Var.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        ul5Var.A0 = new sj5(ul5Var);
        ul5Var.r = true;
        ul5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            ul5Var.getWindow().setNavigationBarColor(-16777216);
        }
        ul5Var.s = true;
        ul5Var.H0 = -1;
        ul5Var.K4 = new dk5(ul5Var);
        ul5Var.setOnDismissListener(new oi5(ul5Var, b));
        ul5Var.r0 = (byte) 75;
        pl5 pl5Var = new pl5(ul5Var, launchActivity);
        ul5Var.H1 = pl5Var;
        vl2 vl2Var = new vl2(true);
        int i2 = d7c.Zg;
        vl2Var.b(d7c.t0(i2));
        vl2Var.d();
        nk5 nk5Var = new nk5(ul5Var, launchActivity, vl2Var);
        ul5Var.G1 = nk5Var;
        nk5Var.setSubtitle("");
        nk5Var.getSubtitleTextView().setVisibility(0);
        nk5Var.x();
        nk5Var.getAdditionalSubtitleTextView().setPadding(cn.M(24.0f), 0, 0, 0);
        cn.U3(1.0f, nk5Var.getAdditionalSubtitleTextView(), ul5Var.l4, false);
        nk5Var.getAdditionalSubtitleTextView().setTextColor(d7c.t0(i2));
        int i3 = d7c.Ug;
        f8c.l(nk5Var, 6, i3, null);
        nk5Var.setBackButtonImage(R.drawable.ic_ab_back);
        nk5Var.setOccupyStatusBar(false);
        nk5Var.setAllowOverlayTitle(false);
        int i4 = d7c.Qg;
        f8c.l(nk5Var, 1, i4, null);
        f8c.l(nk5Var, 3, d7c.t8, null);
        f8c.c(nk5Var, i4);
        f8c.l(nk5Var, 6, i3, null);
        nk5Var.setActionBarMenuOnItemClick(new wk5(ul5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            ul5Var.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ul5Var.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                ul5Var.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ul5Var.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ki5(ul5Var, (byte) 2);
        k5Var.c().b(ul5Var, v28.x2);
        k5Var.c().b(ul5Var, v28.O0);
        k5Var.c().b(ul5Var, v28.V);
        k5Var.c().b(ul5Var, v28.w1);
        k5Var.c().b(ul5Var, v28.C2);
        k5Var.c().b(ul5Var, v28.G0);
        k5Var.c().b(ul5Var, v28.l0);
        k5Var.c().b(ul5Var, 2);
        k5Var.c().b(ul5Var, v28.A2);
        k5Var.c().b(ul5Var, v28.z2);
        k5Var.c().b(ul5Var, v28.Y3);
        v28.e().b(ul5Var, v28.W4);
        v28.e().b(ul5Var, v28.E2);
        ul5Var.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        vi9 vi9Var = new vi9(R.raw.voip_filled, cn.M(46.0f), cn.M(46.0f), true, null);
        ul5Var.C2 = vi9Var;
        ul5Var.D2 = new vi9(R.raw.hand_2, cn.M(46.0f), cn.M(46.0f), true, null);
        bl5 bl5Var = new bl5(ul5Var, launchActivity);
        ul5Var.D1 = bl5Var;
        ul5Var.b = bl5Var;
        bl5Var.setClipToPadding(false);
        ul5Var.b.setFocusable(true);
        ul5Var.b.setFocusableInTouchMode(true);
        ul5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = ul5Var.b;
        int i5 = ul5Var.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        ul5Var.b.setKeepScreenOn(true);
        ul5Var.b.setClipChildren(false);
        ul5Var.R1 = new ImageReceiver(ul5Var.b);
        if (inputPeer != null) {
            q4b q4bVar = new q4b(launchActivity);
            ul5Var.M1 = q4bVar;
            q4bVar.setGravity(17);
            q4bVar.setTextColor(-1);
            q4bVar.setTypeface(cn.o());
            q4bVar.setTextSize(18);
            q4bVar.k(uo6.L0(2131742880));
            ul5Var.b.addView(q4bVar, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            cl5 cl5Var = new cl5(ul5Var, launchActivity);
            ul5Var.N1 = cl5Var;
            cl5Var.setGravity(17);
            cl5Var.setTextColor(-1);
            cl5Var.setTypeface(cn.o());
            cl5Var.setTextSize(60);
            ul5Var.b.addView(cl5Var, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            q4b q4bVar2 = new q4b(launchActivity);
            ul5Var.O1 = q4bVar2;
            q4bVar2.setGravity(17);
            q4bVar2.setTextColor(-1);
            q4bVar2.setTypeface(cn.o());
            q4bVar2.setTextSize(18);
            ul5Var.b.addView(q4bVar2, eff.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        dl5 dl5Var = new dl5(ul5Var, launchActivity);
        ul5Var.I1 = dl5Var;
        dl5Var.setClipToPadding(false);
        dl5Var.setClipChildren(false);
        kl5 kl5Var = new kl5(ul5Var);
        ul5Var.P1 = kl5Var;
        kl5Var.o = k93Var;
        kl5Var.d = (short) 350;
        kl5Var.c = (short) 350;
        kl5Var.e = (short) 350;
        kl5Var.C = false;
        dl5Var.setItemAnimator(kl5Var);
        dl5Var.setOnScrollListener(new el5(ul5Var));
        dl5Var.setVerticalScrollBarEnabled(false);
        ul5Var.getContext();
        jm4 jm4Var = new jm4(t5 ? 6 : 2, dl5Var);
        ul5Var.Q1 = jm4Var;
        dl5Var.setLayoutManager(jm4Var);
        wi5 wi5Var = new wi5(ul5Var);
        ul5Var.l1 = wi5Var;
        jm4Var.O = wi5Var;
        dl5Var.i(new xi5(ul5Var));
        jm4Var.W = false;
        ul5Var.b.addView(dl5Var, eff.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        dl5Var.setAdapter(pl5Var);
        dl5Var.setTopBottomSelectorRadius(13);
        f8c.I(d7c.Ng, dl5Var);
        dl5Var.setOnItemClickListener(new cz2((Object) ul5Var, (Object) launchActivity, (Object) dh2Var, (byte) 13));
        dl5Var.setOnItemLongClickListener(new ki5(ul5Var, (byte) 3));
        un9 un9Var = new un9(launchActivity);
        ul5Var.e4 = un9Var;
        ul5Var.b.addView(un9Var, eff.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        bo5 bo5Var = new bo5(dh2Var, ul5Var.a, ul5Var);
        ul5Var.f4 = bo5Var;
        un9Var.setAdapter(bo5Var);
        wh5 wh5Var = new wh5(6, false);
        un9Var.setLayoutManager(wh5Var);
        wh5Var.O = new zi5(ul5Var);
        final byte b2 = 1;
        un9Var.setOnItemClickListener(new in9(ul5Var) { // from class: ii5
            public final /* synthetic */ ul5 b;

            {
                this.b = ul5Var;
            }

            @Override // in9
            public final void d(int i6, View view) {
                byte b3 = b2;
                ul5 ul5Var2 = this.b;
                switch (b3) {
                    case 0:
                        zl5 zl5Var = (zl5) view;
                        if (zl5Var.getVideoParticipant() != null) {
                            ul5Var2.R0(zl5Var.getVideoParticipant());
                            break;
                        } else {
                            ul5Var2.R0(new eh2(zl5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bm5 bm5Var = (bm5) view;
                        if (bm5Var.getParticipant() != null) {
                            ul5Var2.R0(bm5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        rh3 rh3Var = new rh3();
        rh3Var.C = false;
        rh3Var.o = k93Var;
        rh3Var.d = (short) 350;
        rh3Var.c = (short) 350;
        rh3Var.e = (short) 350;
        un9Var.setItemAnimator(new aj5(ul5Var));
        un9Var.setOnScrollListener(new bj5(ul5Var));
        bo5Var.H(un9Var, false, false);
        un9Var.setVisibility(8);
        cj5 cj5Var = new cj5(ul5Var, launchActivity);
        ul5Var.n1 = cj5Var;
        int t0 = d7c.t0(d7c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        ul5Var.L2 = new Matrix();
        ul5Var.K2 = new RadialGradient(0.0f, 0.0f, cn.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        ul5Var.M2 = paint;
        paint.setShader(ul5Var.K2);
        gn0 gn0Var = new gn0(9);
        ul5Var.F2 = gn0Var;
        gn0 gn0Var2 = new gn0(12);
        ul5Var.G2 = gn0Var2;
        gn0Var.a = cn.M(62.0f) * 0.45454547f;
        gn0Var.b = cn.M(72.0f) * 0.45454547f;
        gn0Var.b();
        gn0Var2.a = cn.M(65.0f) * 0.45454547f;
        gn0Var2.b = cn.M(75.0f) * 0.45454547f;
        gn0Var2.b();
        int i6 = d7c.rh;
        gn0Var.d.setColor(mr2.p(d7c.t0(i6), 38));
        gn0Var2.d.setColor(mr2.p(d7c.t0(i6), 76));
        i8d i8dVar = new i8d(launchActivity, 50.0f);
        ul5Var.r1 = i8dVar;
        i8dVar.setCheckable(true);
        i8dVar.setTextSize(12);
        cj5Var.a(i8dVar);
        i8dVar.setOnClickListener(new hi5(ul5Var, (byte) 6));
        i8d i8dVar2 = new i8d(launchActivity, 50.0f);
        ul5Var.q1 = i8dVar2;
        i8dVar2.setCheckable(true);
        i8dVar2.setTextSize(12);
        i8dVar2.d(false, false);
        i8dVar2.setCrossOffset(-cn.O(3.5f));
        i8dVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, uo6.L0(2131742934), false, false);
        i8d i8dVar3 = new i8d(launchActivity, 50.0f);
        ul5Var.o1 = i8dVar3;
        i8dVar3.setCheckable(true);
        i8dVar3.setTextSize(12);
        i8dVar3.d(false, false);
        yi9 yi9Var = new yi9(launchActivity);
        i8dVar3.addView(yi9Var, eff.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        vi9 vi9Var2 = new vi9(R.raw.camera_flip, cn.M(24.0f), cn.M(24.0f), true, null);
        ul5Var.v4 = vi9Var2;
        yi9Var.setAnimation(vi9Var2);
        i8dVar3.setOnClickListener(new hi5(ul5Var, (byte) 9));
        cj5Var.a(i8dVar3);
        i8d i8dVar4 = new i8d(launchActivity, 50.0f);
        ul5Var.p1 = i8dVar4;
        i8dVar4.setCheckable(true);
        i8dVar4.setTextSize(12);
        i8dVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        ul5Var.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ul5Var.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        i8dVar4.addView(imageView, eff.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        i8dVar4.setOnClickListener(new hi5(ul5Var, (byte) 10));
        cj5Var.a(i8dVar4);
        cj5Var.a(i8dVar2);
        i8d i8dVar5 = new i8d(launchActivity, 50.0f);
        ul5Var.s1 = i8dVar5;
        i8dVar5.setTextSize(12);
        i8dVar5.c(R.drawable.calls_decline, -1, d7c.t0(d7c.mh), 0.3f, false, uo6.L0(2131742809), false, false);
        final byte b3 = 1;
        i8dVar5.setOnClickListener(new View.OnClickListener(ul5Var) { // from class: ni5
            public final /* synthetic */ ul5 b;

            {
                this.b = ul5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                ul5 ul5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = ul5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ul5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, v28.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                ul5Var2.H1(true, false);
                                ul5Var2.G1(false);
                                ul5Var2.S2.B();
                                ul5Var2.z0(true);
                                ul5Var2.n1.requestLayout();
                                break;
                            } else {
                                ul5Var2.b2[0].d(1, false);
                                if (ul5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    lk5 lk5Var = new lk5(ul5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    ul5Var2.s2 = lk5Var;
                                    lk5Var.setBottomPadding(ul5Var2.b.getPaddingBottom());
                                    ul5Var2.c.addView(ul5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        pj5 pj5Var = ul5Var2.S3;
                        x04 x04Var = pj5Var.l0;
                        if (pj5Var.k0) {
                            cn.r(x04Var);
                        }
                        cn.h3(x04Var, 3000L);
                        pj5Var.k0 = true;
                        dh2 dh2Var2 = ul5Var2.S2;
                        if (dh2Var2 != null && !dh2Var2.k()) {
                            ul5Var2.A1();
                            ul5.h1(launchActivity3, new ji5(ul5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            ul5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        i8d i8dVar6 = new i8d(launchActivity, 50.0f);
        ul5Var.t1 = i8dVar6;
        i8dVar6.setCheckable(true);
        i8dVar6.b(true, false);
        i8dVar6.setTextSize(12);
        i8dVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, uo6.L0(2131742739), false, false);
        dj5 dj5Var = new dj5(ul5Var, launchActivity);
        ul5Var.v1 = dj5Var;
        dj5Var.setAnimation(vi9Var);
        dj5Var.setScaleType(ImageView.ScaleType.CENTER);
        i8d i8dVar7 = new i8d(launchActivity, 50.0f);
        ul5Var.u1 = i8dVar7;
        i8dVar7.setDrawBackground(false);
        i8dVar7.setTextSize(12);
        i8dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        i8dVar7.addView(dj5Var, eff.e(50, 50, 49));
        cj5Var.a(i8dVar7);
        i8dVar7.setOnClickListener(new fj5(ul5Var));
        cj5Var.a(i8dVar6);
        cj5Var.a(i8dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        ul5Var.W1 = radialProgressView;
        radialProgressView.setSize(cn.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(d7c.t0(d7c.xh));
        nk5Var.setAlpha(0.0f);
        nk5Var.getBackButton().setScaleX(0.9f);
        nk5Var.getBackButton().setScaleY(0.9f);
        nk5Var.getBackButton().setTranslationX(-cn.M(14.0f));
        nk5Var.getTitleTextView().setTranslationY(cn.M(23.0f));
        nk5Var.getSubtitleTextView().setTranslationY(cn.M(20.0f));
        nk5Var.getAdditionalSubtitleTextView().setTranslationY(cn.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(uo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new ki5(ul5Var, (byte) 5));
        int i7 = d7c.Rg;
        f8c.Q(t7Var, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var.setOnClickListener(new hi5(ul5Var, (byte) 11));
        t7Var.O(d7c.t0(i), false);
        t7Var.O(d7c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(uo6.L0(2131754803));
        f8c.Q(t7Var2, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var2.setOnClickListener(new hi5(ul5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, d7c.t0(i));
        ul5Var.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(uo6.L0(2131754803));
        f8c.Q(t7Var3, d7c.c0(d7c.t0(i7), 6), null, f8c.M(i7));
        t7Var3.setOnClickListener(new hi5(ul5Var, b));
        gj5 gj5Var = new gj5(ul5Var, launchActivity, launchActivity);
        ul5Var.W2 = gj5Var;
        ij5 ij5Var = new ij5(launchActivity);
        ul5Var.F1 = ij5Var;
        ij5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        ul5Var.Y2 = paint2;
        paint2.setColor(-12761513);
        jj5 jj5Var = new jj5(ul5Var, ul5Var.getContext());
        ul5Var.X2 = jj5Var;
        f8c.X(jj5Var, i, ul5Var.K0);
        jj5Var.setTextSize(1, 11.0f);
        jj5Var.setText(uo6.L0(2131742919));
        jj5Var.setMaxLines(1);
        jj5Var.setGravity(17);
        jj5Var.setTypeface(cn.o());
        jj5Var.setPadding(cn.M(8.0f), cn.M(0.0f), cn.M(8.0f), cn.M(0.0f));
        if (!ul5Var.e1()) {
            jj5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(ul5Var.getContext());
        ul5Var.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(gj5Var, eff.l(1.0f, 0, -2));
        linearLayout.addView(jj5Var, eff.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        ul5Var.b.addView(ij5Var, eff.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.b.addView(linearLayout, eff.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        ul5Var.b.addView(nk5Var, eff.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        ul5Var.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, eff.o(48, 48));
        linearLayout2.addView(t7Var2, eff.o(48, 48));
        linearLayout2.addView(t7Var, eff.o(48, 48));
        ul5Var.b.addView(linearLayout2, eff.e(-2, 48, 53));
        View view = new View(launchActivity);
        ul5Var.Y1 = view;
        view.setAlpha(0.0f);
        f8c.h(d7c.P5, null, view);
        ul5Var.b.addView(view, eff.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            ul5Var.b2[i8] = new kj5(ul5Var, launchActivity);
            ul5Var.b2[i8].setAdditionalTranslationY(cn.M(10.0f));
            ul5Var.b2[i8].setTranslationZ(cn.M(5.0f));
            ul5Var.b.addView(ul5Var.b2[i8], eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        ul5Var.c2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(v28.P3));
        ul5Var.a3.h(l5Var, cn.M(48.0f));
        ul5Var.a3.setShowSubmenuByMove(false);
        int i9 = d7c.Ng;
        f8c.Q(l5Var, d7c.W(d7c.t0(i9), 6, 6), null, f8c.M(i9));
        t7 t7Var4 = ul5Var.a3;
        c8 d = t7Var4.d(1, 0, null, uo6.L0(2131742846), true, true, t7Var4.q0);
        ul5Var.o3 = d;
        d.o(true, false);
        t7 t7Var5 = ul5Var.a3;
        c8 d2 = t7Var5.d(2, 0, null, uo6.L0(2131742799), true, true, t7Var5.q0);
        ul5Var.p3 = d2;
        d2.o(false, true);
        int i10 = d7c.fh;
        d.setCheckColor(i10);
        d.d(d7c.t0(i10), d7c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(d7c.t0(i10), d7c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(d7c.t0(d7c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = ul5Var.a3.f(null, uo6.L0(2131742844), 10, true, R.drawable.msg_voice_speaker);
        ul5Var.f3 = f;
        f.setItemHeight(56);
        c8 f2 = ul5Var.a3.f(null, uo6.L0(2131742727), 11, true, R.drawable.msg_noise_on);
        ul5Var.g3 = f2;
        f2.setItemHeight(56);
        zl6 zl6Var = new zl6(yl6.a());
        ul5Var.i3 = zl6Var;
        c8 f3 = ul5Var.a3.f(zl6Var, uo6.L0(2131744765), 14, false, 0);
        ul5Var.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(uo6.L0(yl6.a() ? 2131744763 : 2131744764));
        f3.getRightIcon().setBackground(d7c.c0(d7c.t0(i9), 1));
        int i11 = (uo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = uo6.a0;
        rightIcon.setLayoutParams(eff.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(mr2.f(0.3f, d7c.t0(d7c.Pg), -16777216));
        boolean z3 = uo6.a0;
        FrameLayout.LayoutParams d3 = eff.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = uo6.a0 ? cn.M(60.0f) : 0;
                layoutParams.rightMargin = uo6.a0 ? 0 : cn.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        ul5Var.h3.getRightIcon().setContentDescription(uo6.L0(2131744736));
        ul5Var.h3.getRightIcon().setOnClickListener(new hi5(ul5Var, (byte) 1));
        TextView b4 = ul5Var.a3.b(mr2.f(0.3f, d7c.t0(d7c.Pg), -16777216));
        ul5Var.u3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = ul5Var.a3.f(ul5Var.V2, uo6.L0(fh2.W(ul5Var.R2) ? 2131742930 : 2131742829), 6, true, R.drawable.msg_edit);
        ul5Var.e3 = f4;
        c8 f5 = ul5Var.a3.f(ul5Var.V2, uo6.L0(2131742830), 7, false, R.drawable.msg_permissions);
        ul5Var.l3 = f5;
        c8 e = ul5Var.a3.e(3, R.drawable.msg_link, uo6.L0(2131742782));
        ul5Var.d3 = e;
        ql5 ql5Var = new ql5();
        ul5Var.V2 = ql5Var;
        c8 e2 = ul5Var.a3.e(9, R.drawable.msg_screencast, uo6.L0(2131742881));
        ul5Var.n3 = e2;
        c8 f6 = ul5Var.a3.f(ql5Var, uo6.L0(2131742793), 5, true, 0);
        ul5Var.m3 = f6;
        ql5Var.g = f6.getImageView();
        c8 e3 = ul5Var.a3.e(12, R.drawable.menu_stream_comments_24, uo6.L0(2131742929));
        ul5Var.r3 = e3;
        c8 e4 = ul5Var.a3.e(13, R.drawable._menu_stream_comments_off_24, uo6.L0(2131742931));
        ul5Var.s3 = e4;
        c8 e5 = ul5Var.a3.e(4, R.drawable.msg_cancel, uo6.L0(ul5Var.c1() ? 2131742824 : fh2.W(ul5Var.R2) ? 2131742926 : 2131742825));
        ul5Var.q3 = e5;
        ul5Var.a3.setPopupItemsSelectorColor(d7c.t0(d7c.Ng));
        ul5Var.a3.getPopupLayout().setFitItems(true);
        int i13 = d7c.Qg;
        e3.d(d7c.t0(i13), d7c.t0(i13));
        e4.d(d7c.t0(i13), d7c.t0(i13));
        ul5Var.f3.d(d7c.t0(i13), d7c.t0(i13));
        ul5Var.g3.d(d7c.t0(i13), d7c.t0(i13));
        v1(ul5Var.h3, d7c.t0(i13));
        int i14 = d7c.eh;
        e5.d(d7c.t0(i14), d7c.t0(i14));
        e.d(d7c.t0(i13), d7c.t0(i13));
        f4.d(d7c.t0(i13), d7c.t0(i13));
        f5.d(d7c.t0(i13), d7c.t0(i13));
        f6.d(d7c.t0(i13), d7c.t0(i13));
        e2.d(d7c.t0(i13), d7c.t0(i13));
        if (ul5Var.S2 != null) {
            ul5Var.Z0();
        }
        if (ul5Var.c1()) {
            ul5Var.h2 = new il5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ul5Var.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        ul5Var.J1(false);
        ul5Var.G1.getTitleTextView().setOnClickListener(new hi5(ul5Var, (byte) 2));
        lj5 lj5Var = new lj5(ul5Var, launchActivity);
        ul5Var.d4 = lj5Var;
        mj5 mj5Var = new mj5(ul5Var);
        ul5Var.C4 = mj5Var;
        final byte b5 = 0;
        lj5Var.setClipToPadding(false);
        mj5Var.C = false;
        mj5Var.o = k93.f;
        mj5Var.d = (short) 350;
        mj5Var.c = (short) 350;
        mj5Var.e = (short) 350;
        lj5Var.setItemAnimator(mj5Var);
        lj5Var.setOnScrollListener(new nj5(ul5Var));
        lj5Var.setClipChildren(false);
        bi6 bi6Var = new bi6();
        bi6Var.i1(0);
        lj5Var.setLayoutManager(bi6Var);
        am5 am5Var = new am5(dh2Var, ul5Var.a, ul5Var);
        ul5Var.g4 = am5Var;
        lj5Var.setAdapter(am5Var);
        am5Var.F(lj5Var, false);
        lj5Var.setOnItemClickListener(new in9(ul5Var) { // from class: ii5
            public final /* synthetic */ ul5 b;

            {
                this.b = ul5Var;
            }

            @Override // in9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                ul5 ul5Var2 = this.b;
                switch (b32) {
                    case 0:
                        zl5 zl5Var = (zl5) view4;
                        if (zl5Var.getVideoParticipant() != null) {
                            ul5Var2.R0(zl5Var.getVideoParticipant());
                            break;
                        } else {
                            ul5Var2.R0(new eh2(zl5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bm5 bm5Var = (bm5) view4;
                        if (bm5Var.getParticipant() != null) {
                            ul5Var2.R0(bm5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        lj5Var.setOnItemLongClickListener(new ki5(ul5Var, b5));
        lj5Var.setVisibility(8);
        lj5Var.i(new oj5());
        pj5 pj5Var = new pj5(ul5Var, launchActivity, ul5Var.I1, lj5Var, ul5Var.Q3, ul5Var.S2, this);
        ul5Var.S3 = pj5Var;
        pj5Var.setClipChildren(false);
        am5Var.E(ul5Var.Q3, pj5Var);
        if (ul5Var.e4 != null) {
            ul5Var.f4.G(ul5Var.Q3, pj5Var);
        }
        qj5 qj5Var = new qj5(ul5Var, launchActivity);
        ul5Var.s4 = qj5Var;
        rj5 rj5Var = new rj5(ul5Var, launchActivity, ul5Var.G1, ul5Var.I1, qj5Var);
        ul5Var.k1 = rj5Var;
        rj5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        rj5Var.setInvalidateWithParent(true);
        qj5Var.setProfileGalleryView(rj5Var);
        tj5 tj5Var = new tj5(ul5Var, launchActivity);
        ul5Var.r4 = tj5Var;
        tj5Var.setVisibility(8);
        rj5Var.setVisibility(0);
        rj5Var.b(new uj5(ul5Var));
        vj5 vj5Var = new vj5(ul5Var, launchActivity);
        ul5Var.T3 = vj5Var;
        ul5Var.b.addView(pj5Var);
        pj5Var.addView(lj5Var, eff.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ul5Var.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        ul5Var.y4 = view4;
        int[] iArr = ul5Var.B4;
        iArr[0] = ul5Var.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, ul5Var.B4);
        ul5Var.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        ul5Var.b.addView(view4, eff.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        ul5Var.z4 = view5;
        view5.setBackgroundColor(ul5Var.B4[0]);
        ul5Var.b.addView(view5, eff.e(-1, 0, 83));
        om5 om5Var = new om5(launchActivity);
        ul5Var.U1 = om5Var;
        om5Var.setDelegate(new wj5(ul5Var));
        om5Var.setClickCellDelegate(new xj5(ul5Var));
        dh2 dh2Var2 = ul5Var.S2;
        if (dh2Var2 != null) {
            om5Var.J0(ul5Var.m1.a, dh2Var2.h(false));
        }
        ul5Var.b.addView(om5Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        bm6 bm6Var = new bm6(launchActivity);
        ul5Var.j3 = bm6Var;
        bm6Var.setOnContentHeightChanged(new ji5(ul5Var, (byte) 1));
        ul5Var.b.addView(bm6Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.k3 = new yl6(new yj5(ul5Var));
        kp kpVar = new kp(launchActivity, false, true, true);
        ul5Var.E1 = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, k93.h);
        kpVar.setTypeface(cn.o());
        ul5Var.b.addView(ul5Var.n1);
        zj5 zj5Var = new zj5(ul5Var, launchActivity, ul5Var.D1, LaunchActivity.R(), ul5Var.K0);
        ul5Var.z1 = zj5Var;
        zj5Var.N = true;
        zj5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ul5Var.V1)});
        zj5Var.getEditText().setLinkTextColor(-11683585);
        zj5Var.setHint(uo6.L0(2131743377));
        zj5Var.getEditText().addTextChangedListener(new ak5(ul5Var));
        zj5Var.v();
        bk5 bk5Var = new bk5(ul5Var, launchActivity);
        ul5Var.y1 = bk5Var;
        ul5Var.b.addView(bk5Var, eff.c(-1.0f, -1));
        ck5 ck5Var = new ck5(launchActivity);
        ul5Var.x1 = ck5Var;
        ck5Var.addView(zj5Var, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        ck5Var.addView(kpVar, eff.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        kpVar.setTranslationY(-cn.M(20.0f));
        ul5Var.b.addView(ck5Var, eff.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        ul5Var.B1 = imageView2;
        int i15 = d7c.c6;
        f8c.R(imageView2, d7c.d0(ul5Var.P(i15), 1, -1), null, f8c.M(i15), ul5Var.K0);
        int i16 = d7c.Z6;
        z6c z6cVar = ul5Var.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView2, i16, z6cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new hi5(ul5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        ul5Var.A1 = imageView3;
        f8c.R(imageView3, d7c.d0(ul5Var.P(i15), 1, -1), null, f8c.M(i15), ul5Var.K0);
        f8c.s(imageView3, d7c.p6, ul5Var.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new hi5(ul5Var, (byte) 4));
        ck5Var.addView(imageView2, eff.e(48, 48, 85));
        ck5Var.addView(imageView3, eff.e(48, 48, 85));
        ul5Var.b.addView(vj5Var);
        tj5Var.addView(rj5Var, eff.c(-1.0f, -1));
        tj5Var.addView(qj5Var, eff.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ul5Var.b.addView(tj5Var, eff.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        ul5Var.z0(false);
        ul5Var.H1.f();
        if (u5) {
            ul5Var.f4.I(ul5Var.e4, false);
        }
        ul5Var.B2 = ul5Var.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            ul5Var.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (fh2.T(ul5Var.R2) && (chat2 = ul5Var.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            ul5Var.b.addView(textView, eff.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            t58 t58Var = new t58(launchActivity);
            t58Var.setTextColor(-1);
            t58Var.setSelectorColor(-9598483);
            t58Var.setTextOffset(cn.M(10.0f));
            t58Var.setItemCount(5);
            ek5 ek5Var = new ek5(launchActivity);
            ek5Var.setItemCount(5);
            ek5Var.setTextColor(-1);
            ek5Var.setSelectorColor(-9598483);
            ek5Var.setTextOffset(-cn.M(10.0f));
            fk5 fk5Var = new fk5(launchActivity);
            fk5Var.setItemCount(5);
            fk5Var.setTextColor(-1);
            fk5Var.setSelectorColor(-9598483);
            fk5Var.setTextOffset(-cn.M(34.0f));
            gk5 gk5Var = new gk5(launchActivity);
            ul5Var.L1 = gk5Var;
            gk5Var.setLines(1);
            gk5Var.setSingleLine(true);
            gk5Var.setEllipsize(TextUtils.TruncateAt.END);
            gk5Var.setGravity(17);
            gk5Var.setTextColor(-1);
            gk5Var.setTypeface(cn.o());
            gk5Var.setTextSize(1, 14.0f);
            ul5Var.b.addView(gk5Var, eff.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            gk5Var.setOnClickListener(new li5(ul5Var, t58Var, ek5Var, fk5Var, chat, k5Var, inputPeer2, (byte) 0));
            ik5 ik5Var = new ik5(launchActivity2, t58Var, ek5Var, fk5Var);
            ul5Var.J1 = ik5Var;
            ik5Var.setWeightSum(1.0f);
            ik5Var.setOrientation(0);
            ul5Var.b.addView(ik5Var, eff.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            ik5Var.addView(t58Var, eff.l(0.5f, 0, v28.s4));
            t58Var.setMinValue(0);
            t58Var.setMaxValue(365);
            t58Var.setWrapSelectorWheel(false);
            t58Var.setFormatter(new op0(currentTimeMillis, calendar, i17, (byte) 1));
            ov ovVar = new ov((Object) this, (Object) t58Var, (Object) ek5Var, (Object) fk5Var, (byte) 12);
            t58Var.setOnValueChangedListener(ovVar);
            ek5Var.setMinValue(0);
            ek5Var.setMaxValue(23);
            ik5Var.addView(ek5Var, eff.l(0.2f, 0, v28.s4));
            ek5Var.setFormatter(new bf5((byte) 5));
            ek5Var.setOnValueChangedListener(ovVar);
            fk5Var.setMinValue(0);
            fk5Var.setMaxValue(59);
            fk5Var.setValue(0);
            fk5Var.setFormatter(new bf5((byte) 6));
            ik5Var.addView(fk5Var, eff.l(0.3f, 0, v28.s4));
            fk5Var.setOnValueChangedListener(ovVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            t58Var.setValue(i18 != i19 ? 1 : 0);
            fk5Var.setValue(i20);
            ek5Var.setValue(i21);
            ul5Var = this;
            el.g(gk5Var, textView, 0L, 604800L, 2, t58Var, ek5Var, fk5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        jk5 jk5Var = new jk5(ul5Var, (ViewGroup) ul5Var.getWindow().getDecorView(), ul5Var.b);
        ul5Var.U3 = jk5Var;
        jk5Var.E = new kk5(ul5Var);
        rj5Var.setPinchToZoomHelper(jk5Var);
        final byte b6 = 0;
        ul5Var.q1.setOnClickListener(new View.OnClickListener(ul5Var) { // from class: ni5
            public final /* synthetic */ ul5 b;

            {
                this.b = ul5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                ul5 ul5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = ul5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ul5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, v28.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                ul5Var2.H1(true, false);
                                ul5Var2.G1(false);
                                ul5Var2.S2.B();
                                ul5Var2.z0(true);
                                ul5Var2.n1.requestLayout();
                                break;
                            } else {
                                ul5Var2.b2[0].d(1, false);
                                if (ul5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    lk5 lk5Var = new lk5(ul5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    ul5Var2.s2 = lk5Var;
                                    lk5Var.setBottomPadding(ul5Var2.b.getPaddingBottom());
                                    ul5Var2.c.addView(ul5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        pj5 pj5Var2 = ul5Var2.S3;
                        x04 x04Var = pj5Var2.l0;
                        if (pj5Var2.k0) {
                            cn.r(x04Var);
                        }
                        cn.h3(x04Var, 3000L);
                        pj5Var2.k0 = true;
                        dh2 dh2Var22 = ul5Var2.S2;
                        if (dh2Var22 != null && !dh2Var22.k()) {
                            ul5Var2.A1();
                            ul5.h1(launchActivity3, new ji5(ul5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            ul5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        ul5Var.F1(false);
        ul5Var.A1();
        ul5Var.G1(false);
        ul5Var.H1(false, false);
        ul5Var.q1(0.0f);
        ul5Var.I1();
        ul5Var.b.addView(new FrameLayout(launchActivity2), eff.e(-1, v28.d3, 87));
        ul5Var.t1.setOnClickListener(new hi5(ul5Var, (byte) 5));
        ul5Var.F0();
        slf.a(ul5Var.q1);
        slf.a(ul5Var.r1);
        slf.a(ul5Var.o1);
        slf.a(ul5Var.p1);
        slf.a(ul5Var.u1);
        slf.a(ul5Var.s1);
        slf.a(ul5Var.t1);
        ViewGroup viewGroup2 = ul5Var.b;
        ki5 ki5Var = new ki5(ul5Var, (byte) 1);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(viewGroup2, ki5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        ul5 ul5Var;
        TLRPC.GroupCall groupCall;
        dh2 dh2Var;
        if (r5 == null && f8a.T0 == null) {
            if (inputPeer != null) {
                dh2 i1 = cq7.w1(k5Var.a).i1(chat.id, false, null);
                if (i1 != null && (groupCall = i1.b) != null && groupCall.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                ul5 ul5Var2 = new ul5(launchActivity2, k5Var, i1, chat, inputPeer, z, str);
                r5 = ul5Var2;
                ul5Var = ul5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (dh2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = dh2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !dh2Var.k()) {
                    if (f8a.T0 != null || launchActivity == null) {
                        return;
                    }
                    f8a f8aVar = new f8a(launchActivity, k5Var, dh2Var, cq7.w1(k5Var.a).O0(Long.valueOf(dh2Var.c)));
                    f8a.T0 = f8aVar;
                    f8aVar.show();
                    return;
                }
                TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(dh2Var.c));
                dh2Var.b(true);
                ul5Var = new ul5(launchActivity, k5Var, dh2Var, O0, null, z, str);
                r5 = ul5Var;
                launchActivity2 = launchActivity;
            }
            ul5Var.a2 = launchActivity2;
            cn.g3(new vs3((byte) 11));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return uo6.M0(2131742944, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? uo6.M0(2131742945, null) : uo6.M0(2131742946, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? uo6.M0(2131742948, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? uo6.M0(2131742943, null) : uo6.a0(null, null, 2131742942, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? uo6.M0(2131742940, null) : uo6.M0(2131742941, null) : uo6.M0(2131742939, null);
    }

    public static String X0() {
        return l44.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            dh2 dh2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !fh2.w(14, chat)) {
                m1(dh2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ef efVar = alertDialog$Builder.a;
            if (isConference) {
                efVar.V = uo6.M0(2131742913, null);
                efVar.X = uo6.M0(2131742914, null);
            } else if (fh2.W(chat)) {
                efVar.V = uo6.M0(2131742916, null);
                efVar.X = uo6.M0(2131742917, null);
            } else {
                efVar.V = uo6.M0(2131742806, null);
                efVar.X = uo6.M0(2131742807, null);
            }
            sharedInstance.getAccount();
            hl2[] hl2VarArr = new hl2[1];
            LinearLayout j = hd9.j(context, 1);
            if (!sharedInstance.isConference() || (dh2Var != null && (groupCall = dh2Var.b) != null && groupCall.creator)) {
                hl2 hl2Var = new hl2(context, 1);
                hl2VarArr[0] = hl2Var;
                hl2Var.setBackground(d7c.L0(false));
                if (z) {
                    hl2VarArr[0].setTextColor(d7c.v0(null, d7c.d5, false));
                } else {
                    hl2VarArr[0].setTextColor(d7c.v0(null, d7c.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) hl2VarArr[0].getCheckBoxView();
                    int i = d7c.ah;
                    int i2 = d7c.Yg;
                    int i3 = d7c.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                hl2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    hl2VarArr[0].e(uo6.M0(2131742915, null), "", false, false, false);
                } else if (fh2.W(chat)) {
                    hl2VarArr[0].e(uo6.M0(2131742918, null), "", false, false, false);
                } else {
                    hl2VarArr[0].e(uo6.M0(2131742808, null), "", false, false, false);
                }
                hl2VarArr[0].setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                j.addView(hl2VarArr[0], eff.o(-1, -2));
                hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            efVar.M = d7c.Yg;
            alertDialog$Builder.j(uo6.M0(2131742809, null), new tq1((Object) dh2Var, (Object) hl2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            if (z) {
                efVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    efVar.getWindow().setType(2038);
                } else {
                    efVar.getWindow().setType(2003);
                }
                efVar.getWindow().clearFlags(2);
            }
            if (!z) {
                efVar.k(d7c.v0(null, d7c.dh, false));
            }
            efVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.eh, null);
            }
            efVar.p(d7c.v0(null, d7c.Qg, false));
        }
    }

    public static void m1(dh2 dh2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (dh2Var != null) {
            ArrayList arrayList = dh2Var.f;
            ArrayList arrayList2 = dh2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(j);
            if (groupCallParticipant != null) {
                dh2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                dh2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (qh7.F1(((eh2) arrayList.get(i)).a.peer) == qh7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = dh2Var.b;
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
        v28.e().k(v28.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void A0(bm5 bm5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (bm5Var.getRenderer() != null) {
                bm5Var.getRenderer().setPrimaryView(null);
                bm5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (bm5Var.getRenderer() == null) {
            bm5Var.setRenderer(um5.c(this.Q3, this.S3, bm5Var, null, null, bm5Var.getParticipant(), this.S2, this));
        }
    }

    public final void A1() {
        dh2 dh2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        dh2 dh2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (dh2Var2 == null || dh2Var2.k()) {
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
        TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = fh2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!fh2.T(this.R2) || ((chat2 = this.R2) != null && chat2.megagroup)) && (fh2.t0(this.R2) || fh2.y(3, this.R2))) || (fh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && fh2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        dh2 dh2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (dh2Var3 == null || (groupCall2 = dh2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
        dh2 dh2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (dh2Var4 == null || dh2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(xwa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(uo6.M0(xwa.E0 ? 2131742725 : 2131742726, null));
        dh2 dh2Var5 = this.S2;
        int i = (dh2Var5 == null || dh2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = yl6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(uo6.M0(a ? 2131744763 : 2131744764, null));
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
            ql5 ql5Var = this.V2;
            ql5Var.f = z;
            ql5Var.d = 1.0f;
            ql5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ji5 ji5Var = this.w3;
            if (z2) {
                if (ji5Var == null) {
                    ji5 ji5Var2 = new ji5(this, (byte) 6);
                    this.w3 = ji5Var2;
                    cn.h3(ji5Var2, 1000L);
                }
                c8Var8.setText(uo6.M0(2131742768, null));
            } else {
                if (ji5Var != null) {
                    cn.r(ji5Var);
                    this.w3 = null;
                }
                c8Var8.setText(uo6.M0(2131742793, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(uo6.M0(2131742881, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(uo6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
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
                c8Var9.k(uo6.M0(2131742879, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(uo6.M0(2131742879, null));
            } else {
                c8Var9.k(uo6.M0(2131742881, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(uo6.M0(2131742881, null));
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
        t7Var.Q(4, (c1() && ((dh2Var = this.S2) == null || (groupCall = dh2Var.b) == null || !groupCall.creator)) ? false : true);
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
            long F1 = qh7.F1(this.t2);
            boolean D = im3.D(F1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? cq7.w1(i2).b2(Long.valueOf(F1)) : cq7.w1(i2).O0(Long.valueOf(-F1)));
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 == null || fh2.W(chat3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cn.M(96.0f)) {
            layoutParams.rightMargin = cn.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
    }

    @Override // h01
    public final boolean B() {
        return !this.S3.b;
    }

    public final int B0() {
        dl5 dl5Var = this.I1;
        int childCount = dl5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dl5Var.getChildAt(i2);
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
        dl5 dl5Var = this.I1;
        int childCount = dl5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(dl5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : dl5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - cn.M(14.0f)));
        float M = f + cn.M(14.0f) + a.getCurrentActionBarHeight();
        nk5 nk5Var = this.G1;
        Object tag = nk5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                nk5Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                w0(nk5Var.getTag() != null);
                ViewPropertyAnimator duration = nk5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cn.M(14.0f)).setDuration(300L);
                k93 k93Var = k93.f;
                duration.setInterpolator(k93Var).start();
                nk5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cn.M(23.0f)).setDuration(300L).setInterpolator(k93Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                q4b subtitleTextView = nk5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<q4b, Float>) property, nk5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cn.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(k93Var);
                this.I4.addListener(new wp4((byte) 3, this, z));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nk5Var.getAdditionalSubtitleTextView(), (Property<q4b, Float>) property, !z ? 0.0f : cn.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(k93Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(nk5Var, (Property<nk5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<ij5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new tk5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            nk5Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            w0(nk5Var.getTag() != null);
            ViewPropertyAnimator duration2 = nk5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -cn.M(14.0f)).setDuration(300L);
            k93 k93Var2 = k93.f;
            duration2.setInterpolator(k93Var2).start();
            nk5Var.getTitleTextView().animate().translationY(!z ? 0.0f : cn.M(23.0f)).setDuration(300L).setInterpolator(k93Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            q4b subtitleTextView2 = nk5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<q4b, Float>) property3, nk5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : cn.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(k93Var2);
            this.I4.addListener(new wp4((byte) 3, this, z));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(nk5Var.getAdditionalSubtitleTextView(), (Property<q4b, Float>) property3, !z ? 0.0f : cn.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(k93Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(nk5Var, (Property<nk5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<ij5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new tk5(this, b));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return fh2.w(14, this.R2);
        }
        dh2 dh2Var = this.S2;
        return (dh2Var == null || (groupCall = dh2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        dh2 dh2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = yl6.a() && (dh2Var = this.S2) != null && !dh2Var.k() && r5 == this;
            yl6 yl6Var = this.k3;
            if (!z2) {
                if (yl6Var.d) {
                    yl6 yl6Var2 = this.k3;
                    if (yl6Var2.d) {
                        yl6Var2.d = false;
                        Thread thread = yl6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            yl6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    bm6 bm6Var = this.j3;
                    bm6Var.getClass();
                    ArrayList arrayList = new ArrayList(bm6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        am6 am6Var = (am6) obj;
                        bm6Var.a.remove(am6Var);
                        bm6Var.removeView(am6Var);
                    }
                    return;
                }
                return;
            }
            if (yl6Var.d) {
                return;
            }
            final yl6 yl6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            TLRPC.Chat chat = this.R2;
            long j = chat != null ? -chat.id : 0L;
            if (yl6Var3.d) {
                return;
            }
            yl6Var3.d = true;
            final z63 w0 = DictationAsr.w0(yt3.f(context, i2, j));
            boolean M = DictationAsr.M();
            yl6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    dt3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        dt3 dt3Var = k0[i3];
                        if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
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
            hd9.r(yl6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((dt3) w0.b, false, new et3() { // from class: vl6
                @Override // et3
                public final void a(boolean z3) {
                    yl6 yl6Var4 = yl6.this;
                    z63 z63Var = w0;
                    if (yl6Var4.d) {
                        if (!z3) {
                            yl6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new mc6(yl6Var4, z63Var, (byte) 18), "LiveCaptions");
                        yl6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    @Override // h01
    public final void D() {
        LaunchActivity launchActivity;
        dh2 dh2Var;
        dh2 dh2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        pj5 pj5Var = this.S3;
        if (pj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((um5) arrayList2.get(i)).f();
                pj5Var.removeView((View) arrayList2.get(i));
                ((um5) arrayList2.get(i)).e();
                ((um5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (pj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(pj5Var);
            }
        }
        yl6 yl6Var = this.k3;
        if (yl6Var.d) {
            yl6Var.d = false;
            Thread thread = yl6Var.e;
            if (thread != null) {
                thread.interrupt();
                yl6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.D();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        bn5.k(getContext());
        dh2 dh2Var3 = this.S2;
        if (dh2Var3 != null) {
            ArrayList arrayList3 = dh2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            dh2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (dh2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        k5 k5Var = this.m1;
        long j = dh2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (dh2Var2 = sharedInstance.groupCall) == null || (groupCall = dh2Var2.b) == null || groupCall.id != j) {
            v28.e().a(new uk5(j, launchActivity2, k5Var), v28.w2);
        } else {
            O0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            cn.r(this.p4);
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
        tl5[] tl5VarArr;
        boolean z3;
        tl5 tl5Var;
        tl5 tl5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        vi9 vi9Var = this.C2;
        if (i == 7) {
            M0 = uo6.M0(2131742838, null);
            L5 = vi9Var.L(v28.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = uo6.M0(2131742762, null);
                        str2 = uo6.M0(2131742746, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = vi9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? vi9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = vi9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = vi9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = vi9Var.L(v28.M3);
                        } else if (b2 == 2) {
                            L4 = vi9Var.L(36);
                        } else {
                            L3 = vi9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = uo6.M0(c1() ? 2131742677 : 2131742676, null);
                        L3 = vi9Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = uo6.M0(2131742736, null);
                        L3 = vi9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? vi9Var.L(v28.h5) : b3 == 6 ? vi9Var.L(v28.w4) : b3 == 1 ? vi9Var.L(v28.C2) : vi9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = vi9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = vi9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? vi9Var.L(36) : vi9Var.L(99);
                                    if (i != 3) {
                                        M0 = uo6.M0(2131751732, null);
                                    } else {
                                        M0 = uo6.M0(2131742736, null);
                                        str2 = uo6.M0(2131742735, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String n = !TextUtils.isEmpty(str) ? jz6.n(M0, " ", str) : M0;
                                    i8d i8dVar = this.u1;
                                    i8dVar.setContentDescription(n);
                                    i8dVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    dj5 dj5Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                vi9Var.I(376);
                                            } else if (i == 7) {
                                                vi9Var.I(v28.C2);
                                            } else if (i == 6) {
                                                vi9Var.I(v28.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    vi9Var.I(376);
                                                } else if (b4 == 7) {
                                                    vi9Var.I(v28.O5);
                                                } else if (b4 == 6) {
                                                    vi9Var.I(v28.f3);
                                                } else if (b4 == 2) {
                                                    vi9Var.I(0);
                                                    i2 = 0;
                                                    dj5Var.d();
                                                    dj5Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    vi9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    vi9Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    vi9Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            vi9Var.I(v28.w4);
                                                        } else if (b5 == 6) {
                                                            vi9Var.I(v28.M3);
                                                        } else if (b5 == 1) {
                                                            vi9Var.I(136);
                                                        } else {
                                                            vi9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        vi9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        vi9Var.I(v28.O5);
                                                    } else if (b5 == 6) {
                                                        vi9Var.I(v28.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        vi9Var.I(0);
                                                    } else {
                                                        vi9Var.I(69);
                                                    }
                                                }
                                                dj5Var.d();
                                                dj5Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        dj5Var.d();
                                        dj5Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        vi9Var.J(vi9Var.f - 1, false, true);
                                        dj5Var.setVisibility(0);
                                    }
                                    i8dVar.invalidate();
                                    b = this.y3;
                                    tl5VarArr = this.C3;
                                    if (tl5VarArr[b] == null) {
                                        tl5VarArr[b] = new tl5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            tl5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                tl5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{d7c.v0(null, d7c.Rh, false), d7c.v0(null, d7c.Th, false), d7c.v0(null, d7c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    tl5 tl5Var3 = tl5VarArr[b7];
                                                    z3 = false;
                                                    tl5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{d7c.v0(null, d7c.sh, false), d7c.v0(null, d7c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    tl5Var = tl5VarArr[this.y3];
                                                    tl5Var2 = this.F3;
                                                    if (tl5Var == tl5Var2) {
                                                        this.E3 = tl5Var2;
                                                        this.F3 = tl5Var;
                                                        if (tl5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        tl5Var = tl5Var2;
                                                    }
                                                    if (!z) {
                                                        if (tl5Var != null) {
                                                            byte b8 = tl5Var.i;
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
                                                tl5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{d7c.v0(null, d7c.oh, false), d7c.v0(null, d7c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    tl5Var = tl5VarArr[this.y3];
                                    tl5Var2 = this.F3;
                                    if (tl5Var == tl5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = vi9Var.L(v28.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            i8d i8dVar2 = this.u1;
                            i8dVar2.setContentDescription(n);
                            i8dVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            dj5 dj5Var2 = this.v1;
                            if (z) {
                            }
                            i8dVar2.invalidate();
                            b = this.y3;
                            tl5VarArr = this.C3;
                            if (tl5VarArr[b] == null) {
                            }
                            z3 = false;
                            tl5Var = tl5VarArr[this.y3];
                            tl5Var2 = this.F3;
                            if (tl5Var == tl5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = uo6.M0(2131742732, null);
                        str2 = uo6.M0(2131742733, null);
                        L3 = vi9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    i8d i8dVar22 = this.u1;
                    i8dVar22.setContentDescription(n);
                    i8dVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    dj5 dj5Var22 = this.v1;
                    if (z) {
                    }
                    i8dVar22.invalidate();
                    b = this.y3;
                    tl5VarArr = this.C3;
                    if (tl5VarArr[b] == null) {
                    }
                    z3 = false;
                    tl5Var = tl5VarArr[this.y3];
                    tl5Var2 = this.F3;
                    if (tl5Var == tl5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = uo6.M0(2131742775, null);
                L4 = vi9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                i8d i8dVar222 = this.u1;
                i8dVar222.setContentDescription(n);
                i8dVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                dj5 dj5Var222 = this.v1;
                if (z) {
                }
                i8dVar222.invalidate();
                b = this.y3;
                tl5VarArr = this.C3;
                if (tl5VarArr[b] == null) {
                }
                z3 = false;
                tl5Var = tl5VarArr[this.y3];
                tl5Var2 = this.F3;
                if (tl5Var == tl5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = uo6.M0(2131742783, null);
            L5 = vi9Var.L(v28.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        i8d i8dVar2222 = this.u1;
        i8dVar2222.setContentDescription(n);
        i8dVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        dj5 dj5Var2222 = this.v1;
        if (z) {
        }
        i8dVar2222.invalidate();
        b = this.y3;
        tl5VarArr = this.C3;
        if (tl5VarArr[b] == null) {
        }
        z3 = false;
        tl5Var = tl5VarArr[this.y3];
        tl5Var2 = this.F3;
        if (tl5Var == tl5Var2) {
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
            vj5 vj5Var = this.T3;
            if (vj5Var.getVisibility() == 0 && vj5Var.getAlpha() == 1.0f) {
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
        dh2 dh2Var = this.S2;
        int i = currentTime - dh2Var.b.record_start_date;
        boolean z = dh2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cn.h0(i, false, false));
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
        ik5 ik5Var = this.J1;
        if ((ik5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (ik5Var == null) {
                return;
            }
        }
        if (!z) {
            hj5 hj5Var = this.n4;
            cn.r(hj5Var);
            hj5Var.run();
            dh2 dh2Var = this.S2;
            dl5 dl5Var = this.I1;
            if (dh2Var == null || dh2Var.k()) {
                dl5Var.setVisibility(4);
            } else {
                dl5Var.setVisibility(0);
            }
            boolean W = fh2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(uo6.M0(2131742933, null));
            } else {
                c8Var.setText(uo6.M0(2131742840, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (k93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            k93 k93Var = k93.f;
            this.O2 = k93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * k93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        ik5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        cl5 cl5Var = this.N1;
        cl5Var.setAlpha(f);
        cl5Var.setScaleX(interpolation);
        cl5Var.setScaleY(interpolation);
        gk5 gk5Var = this.L1;
        gk5Var.setScaleX(f3);
        gk5Var.setScaleY(f3);
        gk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != ik5Var.getVisibility()) {
            ik5Var.setVisibility(i);
            gk5Var.setVisibility(i);
        }
    }

    public final void G0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        ck5 ck5Var = this.x1;
        ck5Var.setAlpha(f);
        bk5 bk5Var = this.y1;
        bk5Var.setAlpha(f);
        if (ck5Var.getVisibility() != i) {
            ck5Var.setVisibility(i);
            bk5Var.setVisibility(i);
            if (i == 8) {
                zj5 zj5Var = this.z1;
                if (zj5Var.isFocused()) {
                    zj5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        i8d i8dVar = this.r1;
        if (i8dVar == null || i8dVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        cj5 cj5Var = this.n1;
        if (sharedInstance == null) {
            i8dVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, uo6.M0(2131742882, null), false, z);
            boolean z2 = fh2.t0(this.R2) || (fh2.N(this.R2) && fh2.w(3, this.R2));
            vl5 vl5Var = (vl5) cj5Var.c.get(i8dVar);
            if (vl5Var != null) {
                vl5Var.d.a(z2, z);
                i8dVar.setEnabled(z2);
            }
            i8dVar.b(true, false);
            return;
        }
        vl5 vl5Var2 = (vl5) cj5Var.c.get(i8dVar);
        if (vl5Var2 != null) {
            vl5Var2.d.a(true, z);
            i8dVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            i8dVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, uo6.M0(2131742948, null), false, z);
        } else if (z4) {
            i8dVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, uo6.M0(2131742684, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            i8dVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, uo6.M0(2131742946, null), false, z);
        } else {
            i8dVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, uo6.M0(2131742684, null), false, z);
        }
        i8dVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            cn.P3(this.T1, i);
        }
        i8d i8dVar2 = this.p1;
        if (i8dVar2.getVisibility() == 0) {
            i8dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            i8dVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        bl9 bl9Var = this.C1;
        if (bl9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            bl9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            bl9 bl9Var2 = this.C1;
            if (bl9Var2.R0 || f != 1.0f) {
                return;
            }
            bl9Var2.R0 = true;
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
        i8d i8dVar;
        i8d i8dVar2;
        i8d i8dVar3;
        boolean z10;
        dh2 dh2Var = this.S2;
        i8d i8dVar4 = this.s1;
        int i3 = 6;
        if (dh2Var == null || dh2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            i8dVar4.c(R.drawable.calls_decline, -1, d7c.v0(null, d7c.mh, false), 0.3f, false, uo6.M0(2131751964, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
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
                pj5 pj5Var = this.S3;
                int i6 = i5 + ((pj5Var == null && pj5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                i8d i8dVar5 = this.q1;
                if (z5) {
                    i8dVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, uo6.M0(2131742934, null), !z11, z);
                    i8dVar5.b(true, false);
                }
                i8d i8dVar6 = this.o1;
                if (i2 != 0) {
                    i8dVar6.c(0, -1, 0, 1.0f, true, uo6.M0(2131742851, null), false, false);
                    i8dVar6.b(true, false);
                }
                i8d i8dVar7 = this.p1;
                if (z8) {
                    i8dVar = i8dVar6;
                    i8dVar2 = i8dVar5;
                    i8dVar3 = i8dVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        cn.P3(this.T1, i7);
                    }
                    i8dVar2 = i8dVar5;
                    i8dVar = i8dVar6;
                    i8dVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    i8dVar3 = i8dVar7;
                    z10 = z;
                    i8dVar3.b(U0() != 1, z10);
                }
                i8d i8dVar8 = i8dVar3;
                i8dVar4.c(R.drawable.calls_decline, -1, d7c.v0(null, d7c.mh, false), 0.3f, false, uo6.M0(2131742809, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                i8dVar2.d(true, z10);
                i8dVar.d(true, z10);
                i8dVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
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
        pj5 pj5Var2 = this.S3;
        int i62 = i52 + ((pj5Var2 == null && pj5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        i8d i8dVar52 = this.q1;
        if (z5) {
        }
        i8d i8dVar62 = this.o1;
        if (i2 != 0) {
        }
        i8d i8dVar72 = this.p1;
        if (z8) {
        }
        i8d i8dVar82 = i8dVar3;
        i8dVar4.c(R.drawable.calls_decline, -1, d7c.v0(null, d7c.mh, false), 0.3f, false, uo6.M0(2131742809, null), false, false);
        if (z9) {
            G1(false);
        }
        i8dVar2.d(true, z10);
        i8dVar.d(true, z10);
        i8dVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        cj5 cj5Var = this.n1;
        if (z) {
            cj5Var.setTranslationX(0.0f);
            cj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        ep0 ep0Var = this.n5;
        if (z2) {
            cj5Var.setTranslationX(ep0Var.e * cn.M(94.0f));
            cj5Var.setTranslationY(0.0f);
        } else {
            cj5Var.setTranslationX(0.0f);
            cj5Var.setTranslationY(ep0Var.e * cn.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        TLRPC.Chat O0;
        TLRPC.User user;
        nk5 nk5Var = this.G1;
        if (nk5Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
            if (!groupCallParticipant.self) {
                pj5 pj5Var = this.S3;
                pj5Var.getClass();
                if (pj5Var.x.get(qh7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long F1 = qh7.F1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (F1 > 0) {
                            user = cq7.w1(i3).b2(Long.valueOf(F1));
                            O0 = null;
                        } else {
                            O0 = cq7.w1(i3).O0(Long.valueOf(F1));
                            user = null;
                        }
                        if (user != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(lvc.k(user, true), new vrc(cn.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new vrc(cn.o()), 0);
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
            String J0 = uo6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            nk5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        nk5Var.getSubtitleTextView().k(uo6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            nk5Var.invalidate();
            nk5Var.getSubtitleTextView().setPivotX(0.0f);
            nk5Var.getSubtitleTextView().setPivotY(nk5Var.getMeasuredHeight() >> 1);
            nk5Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            cn.V3(nk5Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        lj5 lj5Var = this.d4;
        if (z) {
            lj5Var.setTranslationX(0.0f);
            lj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        ep0 ep0Var = this.n5;
        if (z2) {
            lj5Var.setTranslationX(ep0Var.e * cn.M(94.0f));
            lj5Var.setTranslationY(0.0f);
        } else {
            lj5Var.setTranslationX(0.0f);
            lj5Var.setTranslationY(ep0Var.e * cn.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        dh2 dh2Var = this.S2;
        gj5 gj5Var = this.W2;
        if (dh2Var == null) {
            if (fh2.W(this.R2)) {
                gj5Var.b(uo6.M0(2131742907, null), z);
                return;
            } else {
                gj5Var.b(uo6.M0(2131742786, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(dh2Var.b.title);
        nk5 nk5Var = this.G1;
        if (isEmpty) {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(nk5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                nk5 nk5Var2 = this.G1;
                if (z) {
                    nk5Var2.S(chat2.title, true, 180L, null);
                    nk5Var.getTitleTextView().setOnClickListener(new hi5(this, (byte) 8));
                } else {
                    nk5Var2.setTitle(chat2.title);
                }
                if (!fh2.W(this.R2)) {
                    gj5Var.b(uo6.M0(2131742751, null), z);
                } else if (e1()) {
                    gj5Var.b(this.R2.title, z);
                } else {
                    gj5Var.b(uo6.M0(2131742892, null), z);
                }
            } else if (this.R2 == null) {
                nk5Var.setTitle(uo6.M0(2131751746, null));
                gj5Var.b(uo6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(nk5Var.getTitle())) {
            dh2 dh2Var2 = this.S2;
            nk5 nk5Var3 = this.G1;
            if (z) {
                nk5Var3.S(dh2Var2.b.title, true, 180L, null);
                nk5Var.getTitleTextView().setOnClickListener(new hi5(this, (byte) 7));
            } else {
                nk5Var3.setTitle(dh2Var2.b.title);
            }
            gj5Var.b(this.S2.b.title, z);
        }
        q4b titleTextView = nk5Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                gj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                gj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new rl5(titleTextView));
            TextView textView = gj5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rl5(textView), (Drawable) null);
            TextView nextTextView = gj5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rl5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        qpd qpdVar = this.v3;
        float V1 = cn.V1(u5 ? (1.0f - this.q5.e) * cn.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * cn.M(94.0f)) - (cn.M(104.0f) * this.S3.c)) - cn.M(91.0f), -((qpdVar.d() - this.b.getPaddingBottom()) + f + (cn.M(68.0f) * this.o5.e) + cn.M(10.0f)), qpdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cn.M(250.0f));
        bm6 bm6Var = this.j3;
        if (bm6Var != null) {
            i = bm6Var.getContentHeight();
            bm6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        om5 om5Var = this.U1;
        om5Var.setTranslationY(V1 - f2);
        om5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        y41 y41Var;
        if (this.H != null) {
            int M = cn.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cn.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(cn.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + cn.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            u51 u51Var = u51.x;
            if (u51Var == null || (y41Var = u51Var.e) == null || y41Var.getParent() == null || y41Var.getParent().getParent() != this.H) {
                return;
            }
            y41Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cn.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = cn.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(cn.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = cn.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(cn.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void N0() {
        um5 um5Var = this.N4;
        if (um5Var != null) {
            um5Var.a.setRoundCorners(cn.M(8.0f));
            um5 um5Var2 = this.N4;
            um5Var2.h = false;
            um5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        io5 io5Var = this.L4;
        if (io5Var != null && !this.P4 && io5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        io5 io5Var2 = this.L4;
        if (io5Var2 != null) {
            io5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        zl5 zl5Var = this.O4;
        if (zl5Var != null) {
            zl5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override // h01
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
            int i2 = d7c.th;
            iArr[0] = d7c.v0(null, i2, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.uh, false), d7c.v0(null, d7c.ih, false));
            iArr[2] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = d7c.v0(null, d7c.sh, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.hh, false), d7c.v0(null, d7c.ih, false));
            iArr[2] = d7c.v0(null, d7c.gh, false);
        } else if (i == 1) {
            iArr[0] = d7c.v0(null, d7c.ph, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.kh, false), d7c.v0(null, d7c.lh, false));
            iArr[2] = d7c.v0(null, d7c.jh, false);
        } else if (d1(i)) {
            iArr[0] = d7c.v0(null, d7c.Th, false);
            iArr[1] = d7c.v0(null, d7c.Uh, false);
            iArr[2] = d7c.v0(null, d7c.Vh, false);
        } else {
            int i3 = d7c.th;
            iArr[0] = d7c.v0(null, i3, false);
            iArr[1] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.vh, false), d7c.v0(null, d7c.wh, false));
            iArr[2] = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = mr2.f(0.5f, d7c.v0(null, d7c.Rh, false), d7c.v0(null, d7c.Th, false));
        } else if (i == 1) {
            iArr[3] = mr2.f(0.75f, d7c.v0(null, d7c.kh, false), mr2.f(0.5f, d7c.v0(null, d7c.oh, false), d7c.v0(null, d7c.qh, false)));
        } else {
            iArr[3] = mr2.f(0.5f, d7c.v0(null, d7c.sh, false), d7c.v0(null, d7c.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(eh2 eh2Var) {
        eh2 eh2Var2;
        if (eh2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            pj5 pj5Var = this.S3;
            if (pj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            dl5 dl5Var = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    dl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (eh2Var == null) {
                    if (dl5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = dl5Var.getViewTreeObserver();
                        sk5 sk5Var = new sk5(this, b2);
                        this.h4 = sk5Var;
                        viewTreeObserver.addOnPreDrawListener(sk5Var);
                        return;
                    }
                    dl5Var.setVisibility(0);
                    z0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = dl5Var.getViewTreeObserver();
                    sk5 sk5Var2 = new sk5(this, objArr == true ? 1 : 0);
                    this.h4 = sk5Var2;
                    viewTreeObserver2.addOnPreDrawListener(sk5Var2);
                    return;
                }
                lj5 lj5Var = this.d4;
                if (lj5Var.getVisibility() == 0) {
                    pj5Var.h(eh2Var);
                    cn.Z3(lj5Var);
                    return;
                }
                lj5Var.setVisibility(0);
                am5 am5Var = this.g4;
                am5Var.G(lj5Var, false);
                this.k2 = true;
                if (!pj5Var.b) {
                    ArrayList arrayList = am5Var.e;
                    bi6 bi6Var = (bi6) lj5Var.getLayoutManager();
                    if (bi6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((eh2) arrayList.get(i)).equals(eh2Var)) {
                                bi6Var.g1(i, cn.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = dl5Var.getViewTreeObserver();
                y yVar = new y(this, eh2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                dl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            bo5 bo5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (eh2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    um5 um5Var = (um5) arrayList4.get(i2);
                    bm5 bm5Var = um5Var.c;
                    if (bm5Var != null) {
                        bm5Var.setRenderer(null);
                        zl5 zl5Var = um5Var.d;
                        if (zl5Var != null) {
                            zl5Var.setRenderer(null);
                        }
                        bm5 bm5Var2 = um5Var.e;
                        if (bm5Var2 != null) {
                            bm5Var2.setRenderer(null);
                        }
                        arrayList2.add(um5Var.x);
                        um5Var.b(false);
                        um5Var.animate().alpha(0.0f).setListener(new mk5(this, um5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                bo5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    um5 um5Var2 = (um5) arrayList4.get(i3);
                    if (um5Var2.e != null && ((eh2Var2 = um5Var2.x) == null || !eh2Var2.equals(eh2Var))) {
                        arrayList2.add(um5Var2.x);
                        um5Var2.b(false);
                        zl5 zl5Var2 = um5Var2.d;
                        if (zl5Var2 != null) {
                            zl5Var2.setRenderer(null);
                        }
                        bm5 bm5Var3 = um5Var2.c;
                        if (bm5Var3 != null) {
                            bm5Var3.setRenderer(null);
                        }
                        um5Var2.animate().alpha(0.0f).setListener(new mk5(this, um5Var2, b2));
                    }
                }
                this.E4 = true;
                bo5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    cn.g3(new af5(this, arrayList2, b));
                }
            }
            boolean z2 = !pj5Var.b;
            ViewTreeObserver viewTreeObserver4 = dl5Var.getViewTreeObserver();
            is1 is1Var = new is1(this, eh2Var, z2);
            this.h4 = is1Var;
            viewTreeObserver4.addOnPreDrawListener(is1Var);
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
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !fh2.t0(O0)) {
            TLRPC.ChatFull P0 = cq7.w1(i2).P0(V0());
            String K = fh2.K(this.R2, false);
            String p = !TextUtils.isEmpty(K) ? jz6.p(cq7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (tL_chatInviteExported = P0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(p)) {
                k1(null, p, true, z);
                return;
            }
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = cq7.p1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new am1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                dh2 dh2Var = this.S2;
                tLMethod_phone_exportGroupCallInvite.call = dh2Var.h(dh2Var.a);
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new pi5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            pj5 pj5Var = this.S3;
            if (pj5Var.b) {
                return pj5Var.getUndoView();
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
        dh2 dh2Var = this.S2;
        if (dh2Var == null) {
            dh2 dh2Var2 = sharedInstance.groupCall;
            this.S2 = dh2Var2;
            this.g4.c = dh2Var2;
            this.S3.setGroupCall(dh2Var2);
            dh2Var = this.S2;
            this.f4.c = dh2Var;
        }
        byte b = 0;
        om5 om5Var = this.U1;
        if (om5Var != null) {
            om5Var.J0(this.m1.a, dh2Var.h(false));
        }
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        cl5 cl5Var = this.N1;
        if (cl5Var == null || cl5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, d7c.v0(null, d7c.mh, false), 0.3f, false, uo6.M0(2131742809, null), false, true);
        G1(true);
        this.q3.setText(uo6.M0(fh2.W(this.R2) ? 2131742926 : 2131742825, null));
        dl5 dl5Var = this.I1;
        dl5Var.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dl5Var, (Property<dl5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dl5Var, (Property<dl5, Float>) View.TRANSLATION_Y, cn.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cl5Var, (Property<cl5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cl5Var, (Property<cl5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cl5Var, (Property<cl5, Float>) property, 0.0f);
        q4b q4bVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property, 0.0f);
        q4b q4bVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(q4bVar2, (Property<q4b, Float>) property2, 0.0f), ObjectAnimator.ofFloat(q4bVar2, (Property<q4b, Float>) property3, 0.0f), ObjectAnimator.ofFloat(q4bVar2, (Property<q4b, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(k93.g);
        animatorSet.addListener(new tk5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User b2 = cq7.w1(k5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                ef[] efVarArr = {new ef(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                dh2 dh2Var = this.S2;
                tLMethod_phone_inviteToGroupCall.call = dh2Var.h(dh2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = b2.id;
                tL_inputUser.access_hash = b2.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new ui5(this, j, efVarArr, b2, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    cn.h3(new tf5(this, efVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = cn.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - cn.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        eh2 eh2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = v28.x2;
        dl5 dl5Var = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            dh2 dh2Var = this.S2;
            if (dh2Var == null || dh2Var.b.id != l.longValue()) {
                return;
            }
            dh2 dh2Var2 = this.S2;
            if (dh2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            k5 k5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !dh2Var2.k())) {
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
                    rk4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                cn.h3(new ji5(this, b4), 3000L);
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
            int childCount = dl5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = dl5Var.getChildAt(i5);
                if (childAt instanceof io5) {
                    ((io5) childAt).a(true, false);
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
                        ArrayList arrayList = cq7.w1(k5Var.a).y;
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
                    if (im3.D(longValue)) {
                        TLRPC.User b22 = cq7.w1(k5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || lvc.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat O0 = cq7.w1(k5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !fh2.r0(O0) || O0.verified || i4 != 0) {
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
        if (i == v28.z2) {
            pj5 pj5Var = this.S3;
            if (pj5Var.b && this.S2 != null) {
                boolean c = pj5Var.c();
                dh2 dh2Var3 = this.S2;
                if (dh2Var3 != null && pj5Var.b && (eh2Var = pj5Var.e) != null && dh2Var3.d.f(qh7.F1(eh2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    eh2 eh2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        eh2 eh2Var3 = (eh2) arrayList2.get(i4);
                        if (this.S2.P.g(qh7.F1(eh2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = eh2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && pj5Var.d != qh7.F1(groupCallParticipant3.peer)) {
                                eh2Var2 = eh2Var3;
                            }
                        }
                        i4++;
                    }
                    if (eh2Var2 != null) {
                        R0(eh2Var2);
                    }
                }
            }
            pj5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == v28.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == v28.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = el.K(getContext(), uo6.M0(2131742751, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? fh2.W(this.R2) ? uo6.M0(2131742897, null) : uo6.M0(2131742764, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? fh2.W(this.R2) ? uo6.M0(2131742923, null) : uo6.M0(2131742815, null) : y50.k(new StringBuilder(uo6.M0(2131751028, null)), "\n", str));
                K.i(new oi5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == v28.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = qh7.F1(this.t2);
            dh2 dh2Var4 = this.S2;
            if (dh2Var4 == null || chatFull.id != (-F1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) dh2Var4.d.f(F1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            z0(true);
            cn.Z3(dl5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(uo6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131742951 : 2131742861, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == v28.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == v28.C2) {
            int childCount2 = dl5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                vo9 J = dl5Var.J(dl5Var.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof io5) {
                        io5 io5Var = (io5) view;
                        if (io5Var.getParticipant() != null) {
                            io5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == v28.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = qh7.F1(this.t2);
            if (this.S2 == null || F12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            z0(true);
            cn.Z3(dl5Var);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(uo6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131742952 : 2131742862, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == v28.l0) {
            z0(true);
            cn.Z3(dl5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = cq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            cn.Z3(dl5Var);
            return;
        }
        if (i == v28.A2) {
            lk5 lk5Var = this.s2;
            if (lk5Var != null) {
                lk5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == v28.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            il5 il5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            il5Var.b(strArr);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        zp5 zp5Var = this.x3;
        if (zp5Var != null) {
            zp5Var.dismiss();
        }
        this.k2 = true;
        v28.e().k(v28.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v28.f(i).n(this, v28.O0);
        v28.f(i2).n(this, v28.x2);
        v28.f(i2).n(this, v28.V);
        v28.f(i2).n(this, v28.w1);
        v28.f(i2).n(this, v28.C2);
        v28.f(i2).n(this, v28.G0);
        v28.f(i2).n(this, v28.l0);
        v28.f(i2).n(this, 2);
        v28.f(i2).n(this, v28.A2);
        v28.f(i2).n(this, v28.z2);
        v28.f(i2).n(this, v28.Y3);
        v28.e().n(this, v28.W4);
        v28.e().n(this, v28.E2);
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
        dh2 dh2Var = this.S2;
        return dh2Var != null && dh2Var.b.rtmp_stream;
    }

    @Override // h01
    public final boolean f0() {
        s5 = true;
        v28.e().k(v28.G2, new Object[0]);
        bn5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, dh2 dh2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ch2 ch2Var;
        if (view instanceof bm5) {
            R0(((bm5) view).getParticipant());
            return;
        }
        if (view instanceof io5) {
            w1((io5) view);
            return;
        }
        boolean z2 = view instanceof cm5;
        final byte b = 0;
        final byte b2 = 1;
        pl5 pl5Var = this.H1;
        if (!z2) {
            if (i != pl5Var.x) {
                if (i != pl5Var.y) {
                    if (i == pl5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                dh2 dh2Var2 = this.S2;
                if (dh2Var2 == null || dh2Var2.b == null) {
                    return;
                }
                svc svcVar = new svc(launchActivity, this.a, new za3());
                dh2 dh2Var3 = this.S2;
                svcVar.r2.addAll(dh2Var3 != null ? (Collection) Collection.-EL.stream(dh2Var3.e).map(new m20((byte) 8)).collect(Collectors.toSet()) : null);
                svcVar.b1(false, true);
                svcVar.q2 = new ji5(this, (byte) 9);
                svcVar.b1(false, true);
                svcVar.s2 = new cj2((Object) this, (Object) dh2Var, (byte) 26);
                svcVar.show();
                return;
            }
            if (fh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && fh2.t0(chat)) {
                W0(false);
                return;
            }
            k5 k5Var = this.m1;
            TLRPC.ChatFull P0 = cq7.w1(k5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.R2;
                dh2 dh2Var4 = this.S2;
                zp5 zp5Var = new zp5(context, i2, chat2, P0, dh2Var4.d, dh2Var4.n);
                this.x3 = zp5Var;
                zp5Var.setOnDismissListener(new oi5(this, (byte) 3));
                zp5 zp5Var2 = this.x3;
                zp5Var2.Z1 = new yi5(this);
                zp5Var2.show();
                return;
            }
            return;
        }
        cm5 cm5Var = (cm5) view;
        if (cm5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", cm5Var.getUser().id);
                if (cm5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - pl5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - pl5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - pl5Var.f;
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
                    if (!z || (ch2Var = (ch2) this.S2.k.get(l)) == null) {
                    }
                    d76 I = d76.I(this.c, this.K0, cm5Var);
                    I.l(R.drawable.msg_endcall, uo6.M0(2131749102, null), new Runnable(this) { // from class: ri5
                        public final /* synthetic */ ul5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ch2 ch2Var2 = ch2Var;
                            final ul5 ul5Var = this.b;
                            final byte b5 = 1;
                            ul5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ch2Var2.a;
                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: si5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            ul5 ul5Var2 = ul5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    dh2 dh2Var5 = ul5Var.S2;
                                    if (dh2Var5 != null) {
                                        ch2Var2.b = false;
                                        dh2Var5.k.put(l2, ch2Var2);
                                        ul5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ch2Var2.a;
                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: si5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            ul5 ul5Var2 = ul5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ch2Var2.a));
                                    cq7.w1(ul5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    dh2 dh2Var6 = ul5Var.S2;
                                    if (dh2Var6 != null) {
                                        dh2Var6.j.remove(l2);
                                        ul5Var.S2.n.remove(l2);
                                        ul5Var.S2.k.remove(l2);
                                        ul5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ch2Var.a());
                    I.b(R.drawable.msg_remove, uo6.M0(2131749113, null), new Runnable(this) { // from class: ri5
                        public final /* synthetic */ ul5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ch2 ch2Var2 = ch2Var;
                            final ul5 ul5Var = this.b;
                            final byte b5 = 1;
                            ul5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ch2Var2.a;
                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: si5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            ul5 ul5Var2 = ul5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    dh2 dh2Var5 = ul5Var.S2;
                                    if (dh2Var5 != null) {
                                        ch2Var2.b = false;
                                        dh2Var5.k.put(l2, ch2Var2);
                                        ul5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ch2Var2.a;
                                    ConnectionsManager.getInstance(ul5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: si5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            ul5 ul5Var2 = ul5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ul5Var2.getClass();
                                                        break;
                                                    } else {
                                                        cq7.w1(ul5Var2.a).e4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ch2Var2.a));
                                    cq7.w1(ul5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    dh2 dh2Var6 = ul5Var.S2;
                                    if (dh2Var6 != null) {
                                        dh2Var6.j.remove(l2);
                                        ul5Var.S2.n.remove(l2);
                                        ul5Var.S2.k.remove(l2);
                                        ul5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(d7c.a0(cn.M(8.0f), cn.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - pl5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - pl5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void g1(h01 h01Var, ef efVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof wx1) {
            boolean ma = ((wx1) eVar).ma();
            this.p2 = true;
            this.q2 = true;
            cn.h3(new gi((Object) h01Var, (Object) editTextBoldCursor, z, (Object) efVar, (byte) 19), ma ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (h01Var != null) {
            h01Var.r0(true);
        } else if (efVar != null) {
            efVar.l(true);
        }
        if (z) {
            cn.h3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(false);
        }
        bl5 bl5Var = this.D1;
        hid hidVar = bl5Var.w;
        if (hidVar != null) {
            hidVar.b(false);
        }
        bl5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        lj5 lj5Var = this.d4;
        if (lj5Var.getVisibility() == 0) {
            this.g4.G(lj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(true);
        }
        bl5 bl5Var = this.D1;
        hid hidVar = bl5Var.w;
        if (hidVar != null) {
            hidVar.b(true);
        }
        bl5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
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
            cn.g(str);
            if (cn.G3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof wx1) {
                z3 = ((wx1) eVar).ma();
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
                    str5 = fh2.W(this.R2) ? uo6.a0("VoipChannelInviteText", null, 2131742925, str4) : uo6.a0("VoipGroupInviteText", null, 2131742817, str4);
                }
                vk5 vk5Var = new vk5(this, getContext(), str5, str3, str4, str3);
                this.j2 = vk5Var;
                vk5Var.m2 = new sp4((Object) this, (byte) 8);
                vk5Var.setOnDismissListener(new oi5(this, (byte) 2));
                cn.h3(new ji5(this, (byte) 7), !z3 ? 200L : 0L);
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
        vk5 vk5Var2 = new vk5(this, getContext(), str5, str3, str4, str3);
        this.j2 = vk5Var2;
        vk5Var2.m2 = new sp4((Object) this, (byte) 8);
        vk5Var2.setOnDismissListener(new oi5(this, (byte) 2));
        cn.h3(new ji5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(d7c.v0(null, d7c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = d7c.Qg;
                t7Var.O(d7c.v0(null, i, false), false);
                t7Var.O(d7c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(d7c.v0(null, d7c.Ng, false));
            }
            int v0 = d7c.v0(null, d7c.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, d7c.v0(null, d7c.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void l1() {
        dh2 dh2Var = this.S2;
        if (dh2Var == null || dh2Var.b == null) {
            return;
        }
        ef efVar = new ef(3, null, getContext());
        efVar.r(300L);
        TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.S2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new dq0((Object) this, (Object) efVar, (Object) tLMethod_phone_exportGroupCallInvite, (byte) 29));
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
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], java.lang.String, we, z6c] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, z6c] */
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
            TLObject b2 = j > 0 ? cq7.w1(k5Var.a).b2(Long.valueOf(j)) : cq7.w1(k5Var.a).O0(Long.valueOf(-j));
            byte b = 7;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(b2, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, b2, null, null, null);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = d7c.Yg;
                ef efVar = alertDialog$Builder.a;
                efVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = d7c.Qg;
                f8c.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((uo6.a0 ? 5 : 3) | 48);
                FrameLayout frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                le0 le0Var = new le0((z6c) null);
                le0Var.s(cn.M(12.0f));
                yg0 yg0Var = new yg0(getContext());
                yg0Var.setRoundRadius(cn.M(20.0f));
                frameLayout2.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                le0Var.o(b2);
                boolean z = b2 instanceof TLRPC.User;
                if (z) {
                    TLRPC.User user = (TLRPC.User) b2;
                    yg0Var.g(user, le0Var);
                    str = lvc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) b2;
                    yg0Var.g(chat, le0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                pl4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((uo6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.R2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(uo6.M0(2131742847, null));
                    hd9.q(null, null, 2131742848, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(uo6.M0(2131742866, null));
                    hd9.q(null, null, 2131742867, new Object[]{str}, textView2);
                } else {
                    textView3.setText(uo6.M0(2131742790, null));
                    if (fh2.W(this.R2)) {
                        hd9.q(null, null, 2131742909, new Object[]{str, str5}, textView2);
                    } else {
                        hd9.q(null, null, 2131742791, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z2 = uo6.a0;
                frameLayout2.addView(textView3, eff.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(uo6.M0(2131742756, null), new v44(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z) {
                        alertDialog$Builder.j(uo6.M0(2131742849, null), new lv0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(uo6.M0(2131752532, r14), r14);
                efVar.k(d7c.v0(r14, d7c.dh, false));
                efVar.show();
                if (i != 2 || (textView = (TextView) efVar.d(-1)) == null) {
                    return;
                }
                f8c.X(textView, d7c.eh, r14);
                return;
            }
            if (i == 6) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.u0(new wx1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof wx1) && ((wx1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new wx1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            byte b3 = 10;
            if (i == 9) {
                i06 i06Var = this.Z3;
                if (i06Var == null || !i06Var.g()) {
                    TLRPC.User f2 = yuc.h(k5Var.a).f();
                    i06 i06Var2 = new i06(0, true, true);
                    this.Z3 = i06Var2;
                    i06Var2.L = true;
                    i06Var2.V = true;
                    i06Var2.K = true;
                    i06Var2.N = true;
                    i06Var2.W = true;
                    i06Var2.a = this.a2.O().getLastFragment();
                    i06 i06Var3 = this.Z3;
                    fl5 fl5Var = new fl5(this, j);
                    this.a4 = fl5Var;
                    i06Var3.b = fl5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f2.photo;
                    i06Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ji5(this, b3), new h5((byte) 6), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = el.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? uo6.M0(2131743214, null) : uo6.M0(2131751382, null);
                final ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M0;
                efVar2.X = uo6.M0(j > 0 ? 2131742841 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    if (cq7.w1(i7).P0(j2) == null) {
                        f = 8.0f;
                        cq7.w1(i7).j3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = d7c.Qg;
                        f8c.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? uo6.M0(2131743214, null) : uo6.M0(2131751382, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(d7c.R(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : v28.d4;
                        editText2.setFilters(new InputFilter[]{new rj(i9, context, numberTextView)});
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(d7c.v0(null, d7c.v6, false));
                        numberTextView.setImportantForAccessibility(2);
                        ViewGroup viewGroup = frameLayout;
                        viewGroup.addView(numberTextView, eff.d(20, 20.0f, !uo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!uo6.a0 ? cn.M(24.0f) : 0, cn.M(f), !uo6.a0 ? 0 : cn.M(24.0f), cn.M(f));
                        editText2.addTextChangedListener(new sj(i9, numberTextView));
                        cn.X3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(viewGroup);
                        final gh ghVar = new gh(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(uo6.M0(2131745508, null), ghVar);
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        efVar2.R = new sg(editText2, 1 == true ? 1 : 0);
                        viewGroup.addView(editText2, eff.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        cn.I3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    ef efVar3 = efVar2;
                                    if (efVar3.isShowing()) {
                                        ghVar.y(efVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        efVar2.k(d7c.v0(null, d7c.dh, false));
                        efVar2.show();
                        efVar2.p(d7c.v0(null, i8, false));
                        return;
                    }
                } else {
                    frameLayout = frameLayout3;
                }
                f = 8.0f;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = d7c.Qg;
                f8c.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? uo6.M0(2131743214, null) : uo6.M0(2131751382, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(d7c.R(context));
                editText22.setMaxLines(4);
                editText22.setRawInputType(147457);
                editText22.setImeOptions(6);
                if (j <= 0) {
                }
                editText22.setFilters(new InputFilter[]{new rj(i9, context, numberTextView2)});
                numberTextView2.setCenterAlign(true);
                numberTextView2.setTextSize(15);
                numberTextView2.setTextColor(d7c.v0(null, d7c.v6, false));
                numberTextView2.setImportantForAccessibility(2);
                ViewGroup viewGroup2 = frameLayout;
                viewGroup2.addView(numberTextView2, eff.d(20, 20.0f, !uo6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!uo6.a0 ? cn.M(24.0f) : 0, cn.M(f), !uo6.a0 ? 0 : cn.M(24.0f), cn.M(f));
                editText22.addTextChangedListener(new sj(i9, numberTextView2));
                cn.X3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(viewGroup2);
                final gh ghVar2 = new gh(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(uo6.M0(2131745508, null), ghVar2);
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                efVar2.R = new sg(editText22, 1 == true ? 1 : 0);
                viewGroup2.addView(editText22, eff.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                cn.I3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: hh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ef efVar3 = efVar2;
                            if (efVar3.isShowing()) {
                                ghVar2.y(efVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                efVar2.k(d7c.v0(null, d7c.dh, false));
                efVar2.show();
                efVar2.p(d7c.v0(null, i82, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, fh2.H(groupCallParticipant));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = el.a;
            if (im3.D(j)) {
                TLRPC.User b22 = cq7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = cq7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742860;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742859;
            }
            String M02 = uo6.M0(i3, r15);
            ef efVar3 = alertDialog$Builder3.a;
            efVar3.V = M02;
            LinearLayout j3 = hd9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = d7c.Qg;
            f8c.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(uo6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742858;
            }
            editText3.setHint(uo6.M0(i4, str4));
            editText3.setBackground(d7c.R(context2));
            editText3.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                f8c.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(uo6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(uo6.M0(2131748671, null));
                editText.setBackground(d7c.R(context2));
                editText.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            } else {
                editText = null;
            }
            cn.I3(editText3);
            j3.addView(editText3, eff.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, eff.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            we bhVar = new bh(editText3, j, i10, editText4);
            alertDialog$Builder3.j(uo6.M0(2131745508, null), bhVar);
            alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
            byte b4 = 0;
            efVar3.R = new ch(editText3, editText4, b4);
            efVar3.k(d7c.v0(null, d7c.dh, false));
            efVar3.show();
            efVar3.p(d7c.v0(null, i11, false));
            dh dhVar = new dh(efVar3, bhVar, b4);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(dhVar);
            } else {
                editText3.setOnEditorActionListener(dhVar);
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
    public final void o1(boolean z, io5 io5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        um5 um5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        um5 um5Var2;
        um5 um5Var3;
        float paddingLeft = this.b.getPaddingLeft() + cn.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + cn.M(14.0f);
        boolean z3 = this.P4;
        rj5 rj5Var = this.k1;
        dl5 dl5Var = this.I1;
        if (z3) {
            f2 = (dl5Var.getX() + (io5Var.getX() + io5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (dl5Var.getY() + (io5Var.getY() + io5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = io5Var.getAvatarImageView().getMeasuredHeight() / dl5Var.getMeasuredWidth();
            i = (int) ((io5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (rj5Var.H0.k(rj5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            bm5 bm5Var = this.M4;
            pj5 pj5Var = this.S3;
            if (bm5Var == null || !z2) {
                zl5 zl5Var = this.O4;
                if (zl5Var != null) {
                    um5 um5Var4 = this.N4;
                    lj5 lj5Var = this.d4;
                    if (um5Var4 == null) {
                        float x = (pj5Var.getX() + (lj5Var.getX() + (this.O4.getX() + zl5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (pj5Var.getY() + (lj5Var.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / dl5Var.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (um5Var = this.N4) != null) {
                            um5Var.invalidate();
                            pj5Var.invalidate();
                            um5 um5Var5 = this.N4;
                            um5Var5.h = false;
                            um5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (pj5Var.getX() + (lj5Var.getX() + zl5Var.getX())) - paddingLeft;
                        f = (pj5Var.getY() + (lj5Var.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    um5Var.invalidate();
                    pj5Var.invalidate();
                    um5 um5Var52 = this.N4;
                    um5Var52.h = false;
                    um5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (dl5Var.getX() + bm5Var.getX()) - paddingLeft;
                f = ((dl5Var.getY() + this.M4.getY()) + cn.M(2.0f)) - paddingTop;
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
        qj5 qj5Var = this.s4;
        if (z) {
            tj5 tj5Var = this.r4;
            tj5Var.setScaleX(f7);
            tj5Var.setScaleY(f7);
            tj5Var.setTranslationX(f2);
            tj5Var.setTranslationY(f6);
            qj5Var.setAlpha(0.0f);
        }
        rj5Var.N(i2, i2);
        if (this.Y3) {
            vj5 vj5Var = this.T3;
            if (z) {
                vj5Var.setAlpha(0.0f);
            }
            k09.t(vj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        k09.t(qj5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (um5Var3 = this.N4) != null) {
            um5Var3.h = false;
            um5Var3.j(true);
            if (rj5Var.H0.k(rj5Var.getCurrentItem()) != 0) {
                qm5 qm5Var = this.N4.a;
                qm5Var.I = false;
                c = 0;
                qm5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mi5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ul5 ul5Var = ul5.this;
                        ul5Var.V3 = floatValue;
                        ul5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        tj5 tj5Var2 = ul5Var.r4;
                        tj5Var2.setScaleX(f8);
                        tj5Var2.setScaleY(f8);
                        tj5Var2.setTranslationX((1.0f - ul5Var.V3) * f2);
                        tj5Var2.setTranslationY((1.0f - ul5Var.V3) * f6);
                        if (!ul5Var.Y3) {
                            ul5Var.K4.setAlpha((int) (ul5Var.V3 * 100.0f));
                        }
                        um5 um5Var6 = ul5Var.N4;
                        if (um5Var6 != null) {
                            um5Var6.a.setRoundCorners((1.0f - ul5Var.V3) * cn.M(8.0f));
                        }
                        tj5Var2.invalidate();
                        ul5Var.b.invalidate();
                        rj5 rj5Var2 = ul5Var.k1;
                        int i3 = (int) ((1.0f - ul5Var.V3) * i2);
                        rj5Var2.N(i3, i3);
                    }
                });
                this.R4 = v28.f(this.m1.a).p(new int[]{v28.d0, v28.a2, v28.C}, this.R4, true);
                um5Var2 = this.M4 != null ? this.N4 : null;
                if (um5Var2 != null) {
                    um5Var2.f = true;
                }
                ofFloat.addListener(new qy((Object) this, (Object) um5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(k93.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(k93.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    qm5 qm5Var2 = this.N4.a;
                    if (qm5Var2.I) {
                        qm5Var2.K.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mi5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul5 ul5Var = ul5.this;
                ul5Var.V3 = floatValue;
                ul5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                tj5 tj5Var2 = ul5Var.r4;
                tj5Var2.setScaleX(f8);
                tj5Var2.setScaleY(f8);
                tj5Var2.setTranslationX((1.0f - ul5Var.V3) * f2);
                tj5Var2.setTranslationY((1.0f - ul5Var.V3) * f6);
                if (!ul5Var.Y3) {
                    ul5Var.K4.setAlpha((int) (ul5Var.V3 * 100.0f));
                }
                um5 um5Var6 = ul5Var.N4;
                if (um5Var6 != null) {
                    um5Var6.a.setRoundCorners((1.0f - ul5Var.V3) * cn.M(8.0f));
                }
                tj5Var2.invalidate();
                ul5Var.b.invalidate();
                rj5 rj5Var2 = ul5Var.k1;
                int i3 = (int) ((1.0f - ul5Var.V3) * i2);
                rj5Var2.N(i3, i3);
            }
        });
        this.R4 = v28.f(this.m1.a).p(new int[]{v28.d0, v28.a2, v28.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (um5Var2 != null) {
        }
        ofFloat.addListener(new qy((Object) this, (Object) um5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(k93.f);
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
        dl5 dl5Var = this.I1;
        if (dl5Var.getVisibility() == 0) {
            cn.Z3(dl5Var);
        }
        lj5 lj5Var = this.d4;
        if (lj5Var.getVisibility() == 0) {
            cn.Z3(lj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((um5) arrayList.get(i)).j(true);
        }
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        lk5 lk5Var = this.s2;
        if (lk5Var != null) {
            lk5Var.a(false, false);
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
            ((um5) arrayList.get(i)).j(true);
        }
        lk5 lk5Var = this.s2;
        if (lk5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        lk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // h01, android.app.Dialog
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
        dh2 dh2Var = this.S2;
        if (dh2Var == null || dh2Var.b == null || (h = dh2Var.h(dh2Var.a)) == null) {
            return;
        }
        dh2 dh2Var2 = this.S2;
        long j = dh2Var2.b.id;
        TLRPC.Peer peer = dh2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? im3.n(peer) : yuc.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        pj5 pj5Var = this.S3;
        float max = Math.max(f, pj5Var == null ? 0.0f : pj5Var.c);
        int i = d7c.Sg;
        int v0 = d7c.v0(null, i, false);
        int i2 = d7c.Pg;
        int U0 = cn.U0(f, 1.0f, v0, d7c.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cn.U0(max, 1.0f, d7c.v0(null, i, false), d7c.v0(null, i2, false));
        int U02 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, d7c.ch, false));
        il5 il5Var = this.h2;
        if (il5Var != null) {
            il5Var.j = U02;
            wb wbVar = il5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        dl5 dl5Var = this.I1;
        dl5Var.setGlowColor(U02);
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
        int U03 = cn.U0(f, 1.0f, d7c.v0(null, d7c.mh, false), d7c.v0(null, d7c.nh, false));
        this.s1.a(U03, U03);
        int U04 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Ug, false), d7c.v0(null, d7c.Xg, false));
        int U05 = cn.U0(f, 1.0f, d7c.v0(null, d7c.Vg, false), d7c.v0(null, d7c.ah, false));
        int u0 = d7c.u0(d7c.xi, this.K0);
        int childCount = dl5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = dl5Var.getChildAt(i4);
            if (childAt instanceof co5) {
                co5 co5Var = (co5) childAt;
                if (c1()) {
                    co5Var.a(u0, u0);
                } else {
                    co5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof io5;
                nk5 nk5Var = this.G1;
                if (z) {
                    ((io5) childAt).f(nk5Var.getTag() != null ? d7c.ah : d7c.Vg, U05);
                } else if (childAt instanceof cm5) {
                    ((cm5) childAt).a(nk5Var.getTag() != null ? d7c.ah : d7c.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        dl5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        dh2 dh2Var = this.S2;
        togglegroupcallsettings.call = dh2Var.h(dh2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        nv3 nv3Var = Utilities.d;
        Objects.requireNonNull(nv3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new bj2(nv3Var, b), new qi5(this, b));
    }

    public final void s1(float f) {
        dl5 dl5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        vo9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        dh2 dh2Var = this.S2;
        if (dh2Var == null || (dl5Var = this.I1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(qh7.F1(this.t2))) == null) {
            return;
        }
        pj5 pj5Var = this.S3;
        if (pj5Var.b) {
            int i = 0;
            while (true) {
                lj5 lj5Var = this.d4;
                if (i >= lj5Var.getChildCount()) {
                    break;
                }
                zl5 zl5Var = (zl5) lj5Var.getChildAt(i);
                if (qh7.F1(zl5Var.getParticipant().peer) == qh7.F1(groupCallParticipant.peer)) {
                    zl5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (N = dl5Var.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof io5) {
                    ((io5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        pj5Var.i(groupCallParticipant, f * 15.0f);
    }

    @Override // h01, android.app.Dialog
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
        float M = f - cn.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        pj5 pj5Var = this.S3;
        jj5 jj5Var = this.X2;
        gj5 gj5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - cn.M(14.0f))));
            i = (int) (cn.M(cn.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = bs1.f(min, 0.1f, 1.2f, 1.0f);
            gj5Var.setScaleX(Math.max(0.9f, f3));
            gj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            gj5Var.setAlpha((1.0f - pj5Var.c) * Math.max(0.0f, f4));
            jj5Var.setScaleX(Math.max(0.9f, f3));
            jj5Var.setScaleY(Math.max(0.9f, f3));
            jj5Var.setAlpha((1.0f - pj5Var.c) * Math.max(0.0f, f4));
        } else {
            gj5Var.setScaleX(1.0f);
            gj5Var.setScaleY(1.0f);
            gj5Var.setAlpha(1.0f - pj5Var.c);
            jj5Var.setScaleX(1.0f);
            jj5Var.setScaleY(1.0f);
            jj5Var.setAlpha(1.0f - pj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        ik5 ik5Var = this.J1;
        if (ik5Var != null) {
            ik5Var.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            cj5 cj5Var = this.n1;
            cj5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            cj5Var.invalidate();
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

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (fh2.w(2, r35.R2) != false) goto L183;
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
        io5 io5Var;
        sl5 sl5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        tz5 m;
        tz5 m2;
        boolean z2;
        fl5 fl5Var;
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
            yk5 yk5Var = this.T4;
            if (yk5Var != null) {
                yk5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof bm5) {
                bm5 bm5Var = (bm5) view;
                if (bm5Var.getParticipant() != this.S2.z) {
                    io5Var = new io5(bm5Var.getContext());
                    io5Var.e(this.m1, bm5Var.getParticipant().a, this.S2, qh7.F1(this.t2), null, false);
                    pn pnVar = io5Var.s;
                    if (pnVar != null) {
                        pnVar.f();
                    }
                    this.P4 = false;
                    this.M4 = bm5Var;
                    this.N4 = bm5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(io5Var, eff.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (io5Var != null) {
                        boolean z4 = (t5 || u5 || cn.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = io5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ss1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ki5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            xk5 xk5Var = new xk5(getContext(), linearLayout, linearLayout2);
                            xk5Var.setMinimumWidth(cn.M(240.0f));
                            xk5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = cn.U0(this.M3, 1.0f, d7c.v0(null, d7c.Tg, false), d7c.v0(null, d7c.ch, false));
                            if (linearLayout2 == null || io5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                sl5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                xk5Var.addView(linearLayout2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                sl5Var = new sl5(this, getContext(), participant);
                                linearLayout2.addView(sl5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(cn.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            xk5Var.addView(linearLayout, eff.k(0.0f, sl5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            le leVar = new le(getContext(), xk5Var);
                            leVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(leVar, eff.c(-2.0f, -2));
                            long F1 = qh7.F1(participant.peer);
                            sl5 sl5Var2 = sl5Var;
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
                            } else if (fh2.T(this.R2)) {
                                cq7 w1 = cq7.w1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                jv6 jv6Var = (jv6) w1.v1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = jv6Var == null ? null : (TLRPC.ChannelParticipant) jv6Var.f(j2);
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
                                TLRPC.ChatFull P0 = cq7.w1(k5Var.a).P0(V0());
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
                            if (io5Var.c()) {
                                if (c1() && io5Var.O) {
                                    str = null;
                                    y50.t(null, 2131742839, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(uo6.M0(io5Var.b.getImageReceiver().D() ? 2131742950 : 2131742687, str));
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
                                    arrayList.add(uo6.M0(i4, str3));
                                } else {
                                    arrayList.add(uo6.M0(TextUtils.isEmpty(str4) ? 2131742951 : 2131742861, null));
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
                                arrayList.add(uo6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        y50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    y50.u(null, 2131742804, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(uo6.M0(2131742845, null));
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
                                    if (j3 != 0 && !fh2.m0(this.a, j3)) {
                                        y50.t(null, 2131742798, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            dh2 dh2Var = this.S2;
                                            if (dh2Var != null && (groupCall = dh2Var.b) != null && groupCall.creator) {
                                                y50.t(null, 2131742756, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                y50.t(null, 2131742796, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    y50.u(null, 2131742763, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    y50.u(null, 2131742803, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !fh2.m0(this.a, j4)) {
                                        y50.u(null, 2131742798, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                y50.u(null, 2131742797, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = d7c.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(d7c.v0(null, i8, false), d7c.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = d7c.eh;
                                    c8Var.d(d7c.v0(null, i9, false), d7c.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(d7c.v0(r52, d7c.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new eh((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            leVar.addView(xk5Var, eff.x(-2, -2, 51));
                            dl5 dl5Var = this.I1;
                            dl5Var.I0();
                            this.Q1.X = false;
                            this.L4 = io5Var;
                            io5Var.setAboutVisible(true);
                            this.b.invalidate();
                            dl5Var.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (F1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User b2 = cq7.w1(i10).b2(Long.valueOf(F1));
                                m = tz5.m(i11, 0, b2);
                                m2 = tz5.m(i11, 1, b2);
                                j = F1;
                                if (cq7.w1(this.a).c2(j) == null) {
                                    cq7.w1(this.a).t3(0, b2, false);
                                }
                            } else {
                                j = F1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat O0 = cq7.w1(i12).O0(Long.valueOf(-j));
                                m = tz5.m(i13, 0, O0);
                                m2 = tz5.m(i13, 1, O0);
                            }
                            um5 um5Var = this.N4;
                            boolean z7 = um5Var != null && um5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    yg0 avatarImageView = this.L4.getAvatarImageView();
                                    rj5 rj5Var = this.k1;
                                    rj5Var.setParentAvatarImage(avatarImageView);
                                    rj5Var.setHasActiveVideo(z7);
                                    rj5Var.M(j, true);
                                    rj5Var.setCreateThumbFromParent(true);
                                    rj5Var.H(null, m, m2, true);
                                    um5 um5Var2 = this.N4;
                                    if (um5Var2 != null) {
                                        um5Var2.h = true;
                                        um5Var2.j(true);
                                    }
                                    if (qh7.F1(this.t2) == j && this.Z3 != null && (fl5Var = this.a4) != null && (fileLocation = fl5Var.c) != null) {
                                        rj5Var.A(fl5Var.d, tz5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, eff.c(-2.0f, -2));
                                this.Y3 = true;
                                vj5 vj5Var = this.T3;
                                if (vj5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - cn.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -cn.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(mr2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -cn.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / v28.J2));
                                    vj5Var.setBackground(new BitmapDrawable(createBitmap));
                                    vj5Var.setAlpha(0.0f);
                                    vj5Var.setVisibility(0);
                                    vj5Var.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (sl5Var2 != null) {
                                    sl5Var2.invalidate();
                                }
                                o1(z8, io5Var);
                                zl5 zl5Var = this.O4;
                                if (zl5Var != null) {
                                    zl5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            yk5 yk5Var2 = new yk5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = yk5Var2;
                            yk5Var2.e = true;
                            yk5Var2.c = (short) 220;
                            yk5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            zl5 zl5Var2 = this.O4;
                            if (zl5Var2 != null) {
                                boolean z9 = t5;
                                pj5 pj5Var = this.S3;
                                lj5 lj5Var = this.d4;
                                if (z9) {
                                    x = cn.M(32.0f) + (((int) (pj5Var.getX() + (lj5Var.getX() + zl5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (pj5Var.getY() + (lj5Var.getY() + this.O4.getY()))) - cn.M(6.0f);
                                } else {
                                    int x2 = ((int) (pj5Var.getX() + (lj5Var.getX() + zl5Var2.getX()))) - cn.M(14.0f);
                                    y = (int) ((pj5Var.getY() + (lj5Var.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((dl5Var.getX() + dl5Var.getMeasuredWidth()) + cn.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = io5Var.getY() + dl5Var.getY();
                                    measuredHeight = io5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + dl5Var.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) dl5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(dl5Var, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, up.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof zl5) {
                    zl5 zl5Var3 = (zl5) view;
                    if (zl5Var3.getParticipant() != this.S2.z.a) {
                        io5Var = new io5(zl5Var3.getContext());
                        io5Var.e(this.m1, zl5Var3.getParticipant(), this.S2, qh7.F1(this.t2), null, false);
                        pn pnVar2 = io5Var.s;
                        if (pnVar2 != null) {
                            pnVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = zl5Var3;
                        um5 renderer = zl5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(io5Var, eff.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    io5Var = (io5) view;
                    this.P4 = true;
                }
                if (io5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            ts5 ts5Var = new ts5(8, null, getContext(), true);
            this.e2 = ts5Var;
            ts5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, eff.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = fh2.W(this.R2);
            ts5 ts5Var2 = this.e2;
            if (W) {
                ts5Var2.setText(uo6.M0(2131742910, null));
            } else {
                ts5Var2.setText(uo6.M0(2131742792, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cn.m);
        this.e2.c(view);
    }

    public final void y1() {
        dh2 dh2Var = this.S2;
        if (dh2Var == null || dh2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        dh2 dh2Var2 = this.S2;
        togglegroupcallsettings.call = dh2Var2.h(dh2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        nv3 nv3Var = Utilities.d;
        Objects.requireNonNull(nv3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new bj2(nv3Var, (byte) 0), new qi5(this, (byte) 1));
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
        dl5 dl5Var;
        pl5 pl5Var;
        pj5 pj5Var;
        dl5 dl5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        dl5 dl5Var3;
        pj5 pj5Var2;
        boolean z3;
        lj5 lj5Var;
        ?? r0;
        ?? r8;
        dh2 dh2Var;
        boolean z4;
        eh2 eh2Var;
        eh2 eh2Var2;
        vo9 J;
        jo4 jo4Var;
        ul5 ul5Var = this;
        pl5 pl5Var2 = ul5Var.H1;
        pj5 pj5Var3 = ul5Var.S3;
        if (pj5Var3 == null || (dl5Var = ul5Var.I1) == null || ul5Var.S2 == null || ul5Var.k2) {
            return;
        }
        if (pj5Var3.b) {
            pj5Var3.setVisibleParticipant(true);
        }
        long F1 = qh7.F1(ul5Var.S2.J);
        if (F1 != qh7.F1(ul5Var.t2) && ul5Var.S2.d.f(F1) != null) {
            ul5Var.t2 = ul5Var.S2.J;
        }
        int childCount = dl5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = dl5Var.getChildAt(i8);
            vo9 J2 = dl5Var.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = ul5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(ul5Var.S2.f);
        } else if (pj5Var3.b) {
            arrayList3.addAll(ul5Var.S2.f);
            eh2 eh2Var3 = pj5Var3.e;
            if (eh2Var3 != null) {
                arrayList3.remove(eh2Var3);
            }
        }
        if (dl5Var.getItemAnimator() != null && !z) {
            dl5Var.setItemAnimator(null);
        } else if (dl5Var.getItemAnimator() == null && z) {
            dl5Var.setItemAnimator(ul5Var.P1);
        }
        try {
            jo4Var = new jo4((Object) pl5Var2, (byte) 9);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    pl5Var = pl5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                pl5Var = pl5Var2;
                dl5Var2 = dl5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                pj5Var = pj5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            pl5Var = pl5Var2;
            pj5Var = pj5Var3;
            dl5Var2 = dl5Var;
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
                        pj5Var = pj5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        pj5Var = pj5Var3;
                    }
                    try {
                        dl5Var2 = dl5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        ul5Var = this;
                                        pl5Var = pl5Var2;
                                        try {
                                            ul5Var.t1(pl5Var2.O, pl5Var2.x, pl5Var2.d, pl5Var2.e, pl5Var2.f, pl5Var2.h, pl5Var2.n, pl5Var2.r, pl5Var2.s, pl5Var2.w, pl5Var2.K, pl5Var2.L, pl5Var2.M, pl5Var2.N, pl5Var2.y, pl5Var2.H);
                                            pl5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            wd8.a(ul5Var.k5, true).b(jo4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            rk4.g(e, z2);
                                            pl5Var.f();
                                            ArrayList arrayList4 = ul5Var.S2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = ul5Var.w2;
                                            arrayList5.clear();
                                            arrayList5.addAll(ul5Var.S2.g);
                                            ArrayList arrayList6 = ul5Var.x2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = ul5Var.y2;
                                            arrayList7.clear();
                                            arrayList7.addAll(ul5Var.S2.j);
                                            ArrayList arrayList8 = ul5Var.z2;
                                            arrayList8.clear();
                                            arrayList8.addAll(ul5Var.S2.m);
                                            ArrayList arrayList9 = ul5Var.A2;
                                            arrayList9.clear();
                                            arrayList9.addAll(ul5Var.S2.l);
                                            pl5 pl5Var3 = pl5Var;
                                            ul5Var.B2 = pl5Var3.J;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                dl5Var3 = dl5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                dl5Var2 = dl5Var3;
                                            }
                                            boolean c = pj5Var.c();
                                            pj5Var2 = pj5Var;
                                            if (pj5Var2.b) {
                                            }
                                            z3 = false;
                                            am5 am5Var = ul5Var.g4;
                                            lj5Var = ul5Var.d4;
                                            am5Var.G(lj5Var, z2);
                                            if (lj5Var.getVisibility() == 0) {
                                            }
                                            if (u5) {
                                            }
                                            if (dl5Var3.getVisibility() == 0) {
                                            }
                                            r0 = ul5Var.R3;
                                            r0.clear();
                                            r0.addAll(ul5Var.Q3);
                                            while (r8 < r0.size()) {
                                            }
                                            dh2Var = ul5Var.S2;
                                            if (dh2Var != null) {
                                            }
                                            dh2 dh2Var2 = ul5Var.S2;
                                            if (dh2Var2 != null) {
                                            }
                                            ul5Var.q5.a(z4, z);
                                            if (z4 == ul5Var.x4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        ul5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        pl5Var = pl5Var2;
                                        rk4.g(e, z2);
                                        pl5Var.f();
                                        ArrayList arrayList42 = ul5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = ul5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(ul5Var.S2.g);
                                        ArrayList arrayList62 = ul5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = ul5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(ul5Var.S2.j);
                                        ArrayList arrayList82 = ul5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(ul5Var.S2.m);
                                        ArrayList arrayList92 = ul5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(ul5Var.S2.l);
                                        pl5 pl5Var32 = pl5Var;
                                        ul5Var.B2 = pl5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            dl5Var3 = dl5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            dl5Var2 = dl5Var3;
                                        }
                                        boolean c2 = pj5Var.c();
                                        pj5Var2 = pj5Var;
                                        if (pj5Var2.b) {
                                        }
                                        z3 = false;
                                        am5 am5Var2 = ul5Var.g4;
                                        lj5Var = ul5Var.d4;
                                        am5Var2.G(lj5Var, z2);
                                        if (lj5Var.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (dl5Var3.getVisibility() == 0) {
                                        }
                                        r0 = ul5Var.R3;
                                        r0.clear();
                                        r0.addAll(ul5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        dh2Var = ul5Var.S2;
                                        if (dh2Var != null) {
                                        }
                                        dh2 dh2Var22 = ul5Var.S2;
                                        if (dh2Var22 != null) {
                                        }
                                        ul5Var.q5.a(z4, z);
                                        if (z4 == ul5Var.x4) {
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
                            pl5Var = pl5Var2;
                            rk4.g(e, z2);
                            pl5Var.f();
                            ArrayList arrayList422 = ul5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = ul5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(ul5Var.S2.g);
                            ArrayList arrayList622 = ul5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = ul5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(ul5Var.S2.j);
                            ArrayList arrayList822 = ul5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(ul5Var.S2.m);
                            ArrayList arrayList922 = ul5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(ul5Var.S2.l);
                            pl5 pl5Var322 = pl5Var;
                            ul5Var.B2 = pl5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                dl5Var3 = dl5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                dl5Var2 = dl5Var3;
                            }
                            boolean c22 = pj5Var.c();
                            pj5Var2 = pj5Var;
                            if (pj5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                am5 am5Var22 = ul5Var.g4;
                                lj5Var = ul5Var.d4;
                                am5Var22.G(lj5Var, z2);
                                if (lj5Var.getVisibility() == 0) {
                                }
                                if (u5) {
                                }
                                if (dl5Var3.getVisibility() == 0) {
                                }
                                r0 = ul5Var.R3;
                                r0.clear();
                                r0.addAll(ul5Var.Q3);
                                while (r8 < r0.size()) {
                                }
                                dh2Var = ul5Var.S2;
                                if (dh2Var != null) {
                                }
                                dh2 dh2Var222 = ul5Var.S2;
                                if (dh2Var222 != null) {
                                }
                                ul5Var.q5.a(z4, z);
                                if (z4 == ul5Var.x4) {
                                }
                            }
                            z3 = false;
                            am5 am5Var222 = ul5Var.g4;
                            lj5Var = ul5Var.d4;
                            am5Var222.G(lj5Var, z2);
                            if (lj5Var.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (dl5Var3.getVisibility() == 0) {
                            }
                            r0 = ul5Var.R3;
                            r0.clear();
                            r0.addAll(ul5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            dh2Var = ul5Var.S2;
                            if (dh2Var != null) {
                            }
                            dh2 dh2Var2222 = ul5Var.S2;
                            if (dh2Var2222 != null) {
                            }
                            ul5Var.q5.a(z4, z);
                            if (z4 == ul5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        dl5Var2 = dl5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        pl5Var = pl5Var2;
                        rk4.g(e, z2);
                        pl5Var.f();
                        ArrayList arrayList4222 = ul5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = ul5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(ul5Var.S2.g);
                        ArrayList arrayList6222 = ul5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = ul5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(ul5Var.S2.j);
                        ArrayList arrayList8222 = ul5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(ul5Var.S2.m);
                        ArrayList arrayList9222 = ul5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(ul5Var.S2.l);
                        pl5 pl5Var3222 = pl5Var;
                        ul5Var.B2 = pl5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            dl5Var3 = dl5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            dl5Var2 = dl5Var3;
                        }
                        boolean c222 = pj5Var.c();
                        pj5Var2 = pj5Var;
                        if (pj5Var2.b) {
                        }
                        z3 = false;
                        am5 am5Var2222 = ul5Var.g4;
                        lj5Var = ul5Var.d4;
                        am5Var2222.G(lj5Var, z2);
                        if (lj5Var.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (dl5Var3.getVisibility() == 0) {
                        }
                        r0 = ul5Var.R3;
                        r0.clear();
                        r0.addAll(ul5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        dh2Var = ul5Var.S2;
                        if (dh2Var != null) {
                        }
                        dh2 dh2Var22222 = ul5Var.S2;
                        if (dh2Var22222 != null) {
                        }
                        ul5Var.q5.a(z4, z);
                        if (z4 == ul5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    pj5Var = pj5Var3;
                    dl5Var2 = dl5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                pl5Var = pl5Var2;
                arrayList = arrayList3;
                i2 = i7;
                pj5Var = pj5Var3;
                dl5Var2 = dl5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            pl5Var = pl5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            pj5Var = pj5Var3;
            dl5Var2 = dl5Var;
            rk4.g(e, z2);
            pl5Var.f();
            ArrayList arrayList42222 = ul5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = ul5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(ul5Var.S2.g);
            ArrayList arrayList62222 = ul5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = ul5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(ul5Var.S2.j);
            ArrayList arrayList82222 = ul5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(ul5Var.S2.m);
            ArrayList arrayList92222 = ul5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(ul5Var.S2.l);
            pl5 pl5Var32222 = pl5Var;
            ul5Var.B2 = pl5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                dl5Var3 = dl5Var2;
                if (i5 < i4) {
                }
                i5++;
                dl5Var2 = dl5Var3;
            }
            boolean c2222 = pj5Var.c();
            pj5Var2 = pj5Var;
            if (pj5Var2.b) {
            }
            z3 = false;
            am5 am5Var22222 = ul5Var.g4;
            lj5Var = ul5Var.d4;
            am5Var22222.G(lj5Var, z2);
            if (lj5Var.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (dl5Var3.getVisibility() == 0) {
            }
            r0 = ul5Var.R3;
            r0.clear();
            r0.addAll(ul5Var.Q3);
            while (r8 < r0.size()) {
            }
            dh2Var = ul5Var.S2;
            if (dh2Var != null) {
            }
            dh2 dh2Var222222 = ul5Var.S2;
            if (dh2Var222222 != null) {
            }
            ul5Var.q5.a(z4, z);
            if (z4 == ul5Var.x4) {
            }
        }
        ArrayList arrayList422222 = ul5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            ul5Var.Q1.g1(i2, view.getTop() - dl5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = ul5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(ul5Var.S2.g);
        ArrayList arrayList622222 = ul5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = ul5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(ul5Var.S2.j);
        ArrayList arrayList822222 = ul5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(ul5Var.S2.m);
        ArrayList arrayList922222 = ul5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(ul5Var.S2.l);
        pl5 pl5Var322222 = pl5Var;
        ul5Var.B2 = pl5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            dl5Var3 = dl5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = dl5Var3.getChildAt(i5);
            if (((childAt2 instanceof io5) || (childAt2 instanceof cm5)) && (J = dl5Var3.J(childAt2)) != null) {
                if (childAt2 instanceof io5) {
                    ((io5) childAt2).setDrawDivider(J.b() != pl5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((cm5) childAt2).setDrawDivider(J.b() != pl5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            dl5Var2 = dl5Var3;
        }
        boolean c22222 = pj5Var.c();
        pj5Var2 = pj5Var;
        if (pj5Var2.b && (eh2Var2 = pj5Var2.e) != null && !dh2.E(eh2Var2.a, eh2Var2.b, ul5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                ul5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                ul5Var.R0((eh2) arrayList2.get(0));
            }
            am5 am5Var222222 = ul5Var.g4;
            lj5Var = ul5Var.d4;
            am5Var222222.G(lj5Var, z2);
            if (lj5Var.getVisibility() == 0) {
                cn.Z3(lj5Var);
            }
            if (u5) {
                ul5Var.f4.I(ul5Var.e4, z2);
            }
            if (dl5Var3.getVisibility() == 0) {
                cn.Z3(dl5Var3);
            }
            r0 = ul5Var.R3;
            r0.clear();
            r0.addAll(ul5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((um5) r0.get(r8)).j(z2);
            }
            dh2Var = ul5Var.S2;
            if (dh2Var != null && pj5Var2.b && (eh2Var = pj5Var2.e) != null) {
                dh2Var.d.f(qh7.F1(eh2Var.a.peer));
            }
            dh2 dh2Var2222222 = ul5Var.S2;
            z4 = (dh2Var2222222 != null || dh2Var2222222.f.isEmpty()) ? z3 : z2;
            ul5Var.q5.a(z4, z);
            if (z4 == ul5Var.x4) {
                ul5Var.x4 = z4;
                if (u5) {
                    ul5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        am5 am5Var2222222 = ul5Var.g4;
        lj5Var = ul5Var.d4;
        am5Var2222222.G(lj5Var, z2);
        if (lj5Var.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (dl5Var3.getVisibility() == 0) {
        }
        r0 = ul5Var.R3;
        r0.clear();
        r0.addAll(ul5Var.Q3);
        while (r8 < r0.size()) {
        }
        dh2Var = ul5Var.S2;
        if (dh2Var != null) {
            dh2Var.d.f(qh7.F1(eh2Var.a.peer));
        }
        dh2 dh2Var22222222 = ul5Var.S2;
        if (dh2Var22222222 != null) {
        }
        ul5Var.q5.a(z4, z);
        if (z4 == ul5Var.x4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        dh2 dh2Var = this.S2;
        i8d i8dVar = this.t1;
        i8d i8dVar2 = this.p1;
        i8d i8dVar3 = this.r1;
        i8d i8dVar4 = this.o1;
        i8d i8dVar5 = this.q1;
        i8d i8dVar6 = this.s1;
        i8d i8dVar7 = this.u1;
        cj5 cj5Var = this.n1;
        boolean z7 = false;
        if (dh2Var == null || dh2Var.k()) {
            cj5Var.c(i8dVar7, this.N2 > 0.1f, z);
            cj5Var.c(i8dVar6, this.N2 > 0.1f, z);
            cj5Var.c(i8dVar3, this.N2 > 0.1f, z);
            cj5Var.c(i8dVar5, false, z);
            cj5Var.c(i8dVar4, false, z);
            cj5Var.c(i8dVar2, false, z);
            cj5Var.c(i8dVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(qh7.F1(this.t2));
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
        cj5Var.c(i8dVar7, true, z);
        cj5Var.c(i8dVar6, true, z);
        cj5Var.c(i8dVar5, z4, z);
        cj5Var.c(i8dVar4, z7, z);
        cj5Var.c(i8dVar3, z3, z);
        cj5Var.c(i8dVar2, z5, z);
        cj5Var.c(i8dVar, z2, z);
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

    @Override // fg4
    public final void u0(float f, int i) {
    }
}

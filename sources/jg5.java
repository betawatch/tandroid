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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jg5 extends ry0 implements tw7, VoIPService.StateListener, nb4 {
    public static jg5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final pf5 A1;
    public final cd9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public ig5 B3;
    public boolean B4;
    public final wd5 C1;
    public final pl0 C2;
    public ig5 C3;
    public RenderNode C4;
    public final bf5 D1;
    public final pl0 D2;
    public long D3;
    public float D4;
    public final eg5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final rf5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final we5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final re5 H4;
    public final ue5 I1;
    public final Matrix I2;
    public int I3;
    public xi5 I4;
    public final xxa J1;
    public final Paint J2;
    public float J3;
    public qg5 J4;
    public final qf5 K1;
    public float K2;
    public int K3;
    public jh5 K4;
    public final xxa L1;
    public float L2;
    public boolean L3;
    public og5 L4;
    public final zf5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final ph4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ze2 P2;
    public final de5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final je5 Q3;
    public mf5 Q4;
    public final dh5 R1;
    public final String R2;
    public final xe5 R3;
    public int R4;
    public final int S1;
    public final fg5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final ud5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final xd5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public vu5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public tf5 X3;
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
    public final zd5 a4;
    public int a5;
    public jn5 b2;
    public final c8 b3;
    public final bi9 b4;
    public int b5;
    public jn5 c2;
    public final c8 c3;
    public final qi5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final pg5 d4;
    public int d5;
    public xf5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final ag6 f3;
    public final qf1 f4;
    public int f5;
    public jf5 g2;
    public final cg6 g3;
    public boolean g4;
    public int g5;
    public final fe5 h1;
    public boolean h2;
    public final zf6 h3;
    public final ArrayList h4;
    public final nf5 h5;
    public final kd5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final wc5 j4;
    public Integer j5;
    public final qd5 k1;
    public boolean k2;
    public final c8 k3;
    public final vd5 k4;
    public final mn0 k5;
    public final f0d l1;
    public final RectF l2;
    public final c8 l3;
    public final fp3 l4;
    public final mn0 l5;
    public final f0d m1;
    public boolean m2;
    public final c8 m3;
    public final wc5 m4;
    public final ob4 m5;
    public final f0d n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final mn0 n5;
    public final f0d o1;
    public float o2;
    public final c8 o3;
    public final he5 o4;
    public final f0d p1;
    public ze5 p2;
    public final c8 p3;
    public final ee5 p4;
    public final f0d q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final f0d r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final rd5 s1;
    public final Paint s2;
    public final jhd s3;
    public final cd9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public wc5 t3;
    public byte t4;
    public final qe5 u1;
    public final ArrayList u2;
    public pk5 u3;
    public boolean u4;
    public final pe5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final ne5 w1;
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
    public hf9 z1;
    public final cd9 z2;
    public final ig5[] z3;
    public final ae5 z4;

    public jg5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((k0c) null, (Context) launchActivity, true, true);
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
        this.s3 = new jhd(new wc5(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ig5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new qf1();
        this.h4 = new ArrayList();
        this.j4 = new wc5(this, b);
        this.k4 = new vd5(this);
        this.l4 = new fp3((byte) 12);
        this.m4 = new wc5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new nf5(this);
        a73 a73Var = a73.f;
        this.k5 = new mn0(2, this, a73Var, 350L);
        this.l5 = new mn0(3, this, a73Var, 220L, true);
        this.m5 = new ob4(4, this, a73Var, 350L);
        final jg5 jg5Var = this;
        jg5Var.n5 = new mn0(5, this, a73Var, 350L);
        bm.T(jg5Var.getWindow());
        jg5Var.Q0 = true;
        jg5Var.j1 = k5Var;
        jg5Var.P2 = ze2Var;
        jg5Var.N2 = inputPeer;
        jg5Var.O2 = chat;
        jg5Var.R2 = str;
        jg5Var.a = k5Var.a;
        jg5Var.Q2 = z;
        jg5Var.H0 = new m83();
        jg5Var.O0 = true;
        jg5Var.P0 = true;
        jg5Var.S1 = pk7.u1(jg5Var.a).n4.K.f();
        jg5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        jg5Var.x0 = new ge5(jg5Var);
        jg5Var.r = true;
        jg5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            jg5Var.getWindow().setNavigationBarColor(-16777216);
        }
        jg5Var.s = true;
        jg5Var.E0 = -1;
        jg5Var.H4 = new re5(jg5Var);
        jg5Var.setOnDismissListener(new cd5(jg5Var, b));
        jg5Var.o0 = (byte) 75;
        eg5 eg5Var = new eg5(jg5Var, launchActivity);
        jg5Var.E1 = eg5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = p0c.Zg;
        rj2Var.b(p0c.t0(i2));
        rj2Var.d();
        bf5 bf5Var = new bf5(jg5Var, launchActivity, rj2Var);
        jg5Var.D1 = bf5Var;
        bf5Var.setSubtitle("");
        bf5Var.getSubtitleTextView().setVisibility(0);
        bf5Var.u();
        bf5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.U3(1.0f, bf5Var.getAdditionalSubtitleTextView(), jg5Var.i4, false);
        bf5Var.getAdditionalSubtitleTextView().setTextColor(p0c.t0(i2));
        int i3 = p0c.Ug;
        r1c.l(bf5Var, 6, i3, null);
        bf5Var.setBackButtonImage(R.drawable.ic_ab_back);
        bf5Var.setOccupyStatusBar(false);
        bf5Var.setAllowOverlayTitle(false);
        int i4 = p0c.Qg;
        r1c.l(bf5Var, 1, i4, null);
        r1c.l(bf5Var, 3, p0c.t8, null);
        r1c.c(bf5Var, i4);
        r1c.l(bf5Var, 6, i3, null);
        bf5Var.setActionBarMenuOnItemClick(new kf5(jg5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            jg5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                jg5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                jg5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                jg5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new xc5(jg5Var, (byte) 2);
        k5Var.c().b(jg5Var, xw7.x2);
        k5Var.c().b(jg5Var, xw7.O0);
        k5Var.c().b(jg5Var, xw7.V);
        k5Var.c().b(jg5Var, xw7.w1);
        k5Var.c().b(jg5Var, xw7.C2);
        k5Var.c().b(jg5Var, xw7.G0);
        k5Var.c().b(jg5Var, xw7.l0);
        k5Var.c().b(jg5Var, 2);
        k5Var.c().b(jg5Var, xw7.A2);
        k5Var.c().b(jg5Var, xw7.z2);
        k5Var.c().b(jg5Var, xw7.Y3);
        xw7.e().b(jg5Var, xw7.V4);
        xw7.e().b(jg5Var, xw7.E2);
        jg5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        cd9 cd9Var = new cd9(R.raw.voip_filled, bm.M(46.0f), bm.M(46.0f), true, null);
        jg5Var.z2 = cd9Var;
        jg5Var.A2 = new cd9(R.raw.hand_2, bm.M(46.0f), bm.M(46.0f), true, null);
        pf5 pf5Var = new pf5(jg5Var, launchActivity);
        jg5Var.A1 = pf5Var;
        jg5Var.b = pf5Var;
        pf5Var.setClipToPadding(false);
        jg5Var.b.setFocusable(true);
        jg5Var.b.setFocusableInTouchMode(true);
        jg5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = jg5Var.b;
        int i5 = jg5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        jg5Var.b.setKeepScreenOn(true);
        jg5Var.b.setClipChildren(false);
        jg5Var.O1 = new ImageReceiver(jg5Var.b);
        if (inputPeer != null) {
            xxa xxaVar = new xxa(launchActivity);
            jg5Var.J1 = xxaVar;
            xxaVar.setGravity(17);
            xxaVar.setTextColor(-1);
            xxaVar.setTypeface(bm.o());
            xxaVar.setTextSize(18);
            xxaVar.k(wi6.L0(2131742908));
            jg5Var.b.addView(xxaVar, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            qf5 qf5Var = new qf5(jg5Var, launchActivity);
            jg5Var.K1 = qf5Var;
            qf5Var.setGravity(17);
            qf5Var.setTextColor(-1);
            qf5Var.setTypeface(bm.o());
            qf5Var.setTextSize(60);
            jg5Var.b.addView(qf5Var, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            xxa xxaVar2 = new xxa(launchActivity);
            jg5Var.L1 = xxaVar2;
            xxaVar2.setGravity(17);
            xxaVar2.setTextColor(-1);
            xxaVar2.setTypeface(bm.o());
            xxaVar2.setTextSize(18);
            jg5Var.b.addView(xxaVar2, o6f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        rf5 rf5Var = new rf5(jg5Var, launchActivity);
        jg5Var.F1 = rf5Var;
        rf5Var.setClipToPadding(false);
        rf5Var.setClipChildren(false);
        zf5 zf5Var = new zf5(jg5Var);
        jg5Var.M1 = zf5Var;
        zf5Var.o = a73Var;
        zf5Var.d = (short) 350;
        zf5Var.c = (short) 350;
        zf5Var.e = (short) 350;
        zf5Var.C = false;
        rf5Var.setItemAnimator(zf5Var);
        rf5Var.setOnScrollListener(new sf5(jg5Var));
        rf5Var.setVerticalScrollBarEnabled(false);
        jg5Var.getContext();
        ph4 ph4Var = new ph4(q5 ? 6 : 2, rf5Var);
        jg5Var.N1 = ph4Var;
        rf5Var.setLayoutManager(ph4Var);
        kd5 kd5Var = new kd5(jg5Var);
        jg5Var.i1 = kd5Var;
        ph4Var.O = kd5Var;
        rf5Var.i(new ld5(jg5Var));
        ph4Var.W = false;
        jg5Var.b.addView(rf5Var, o6f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        rf5Var.setAdapter(eg5Var);
        rf5Var.setTopBottomSelectorRadius(13);
        r1c.I(p0c.Ng, rf5Var);
        rf5Var.setOnItemClickListener(new tw2((Object) jg5Var, (Object) launchActivity, (Object) ze2Var, (byte) 13));
        rf5Var.setOnItemLongClickListener(new xc5(jg5Var, (byte) 3));
        bi9 bi9Var = new bi9(launchActivity);
        jg5Var.b4 = bi9Var;
        jg5Var.b.addView(bi9Var, o6f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        qi5 qi5Var = new qi5(ze2Var, jg5Var.a, jg5Var);
        jg5Var.c4 = qi5Var;
        bi9Var.setAdapter(qi5Var);
        jc5 jc5Var = new jc5(6, false);
        bi9Var.setLayoutManager(jc5Var);
        jc5Var.O = new nd5(jg5Var);
        final byte b2 = 1;
        bi9Var.setOnItemClickListener(new ph9(jg5Var) { // from class: vc5
            public final /* synthetic */ jg5 b;

            {
                this.b = jg5Var;
            }

            @Override // ph9
            public final void e(int i6, View view) {
                byte b3 = b2;
                jg5 jg5Var2 = this.b;
                switch (b3) {
                    case 0:
                        og5 og5Var = (og5) view;
                        if (og5Var.getVideoParticipant() != null) {
                            jg5Var2.R0(og5Var.getVideoParticipant());
                            break;
                        } else {
                            jg5Var2.R0(new af2(og5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        qg5 qg5Var = (qg5) view;
                        if (qg5Var.getParticipant() != null) {
                            jg5Var2.R0(qg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.o = a73Var;
        qe3Var.d = (short) 350;
        qe3Var.c = (short) 350;
        qe3Var.e = (short) 350;
        bi9Var.setItemAnimator(new od5(jg5Var));
        bi9Var.setOnScrollListener(new pd5(jg5Var));
        qi5Var.H(bi9Var, false, false);
        bi9Var.setVisibility(8);
        qd5 qd5Var = new qd5(jg5Var, launchActivity);
        jg5Var.k1 = qd5Var;
        int t0 = p0c.t0(p0c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        jg5Var.I2 = new Matrix();
        jg5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        jg5Var.J2 = paint;
        paint.setShader(jg5Var.H2);
        pl0 pl0Var = new pl0(9);
        jg5Var.C2 = pl0Var;
        pl0 pl0Var2 = new pl0(12);
        jg5Var.D2 = pl0Var2;
        pl0Var.a = bm.M(62.0f) * 0.45454547f;
        pl0Var.b = bm.M(72.0f) * 0.45454547f;
        pl0Var.b();
        pl0Var2.a = bm.M(65.0f) * 0.45454547f;
        pl0Var2.b = bm.M(75.0f) * 0.45454547f;
        pl0Var2.b();
        int i6 = p0c.rh;
        pl0Var.d.setColor(fp2.p(p0c.t0(i6), 38));
        pl0Var2.d.setColor(fp2.p(p0c.t0(i6), 76));
        f0d f0dVar = new f0d(launchActivity, 50.0f);
        jg5Var.o1 = f0dVar;
        f0dVar.setCheckable(true);
        f0dVar.setTextSize(12);
        qd5Var.a(f0dVar);
        f0dVar.setOnClickListener(new uc5(jg5Var, (byte) 6));
        f0d f0dVar2 = new f0d(launchActivity, 50.0f);
        jg5Var.n1 = f0dVar2;
        f0dVar2.setCheckable(true);
        f0dVar2.setTextSize(12);
        f0dVar2.d(false, false);
        f0dVar2.setCrossOffset(-bm.O(3.5f));
        f0dVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, wi6.L0(2131742962), false, false);
        f0d f0dVar3 = new f0d(launchActivity, 50.0f);
        jg5Var.l1 = f0dVar3;
        f0dVar3.setCheckable(true);
        f0dVar3.setTextSize(12);
        f0dVar3.d(false, false);
        fd9 fd9Var = new fd9(launchActivity);
        f0dVar3.addView(fd9Var, o6f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        cd9 cd9Var2 = new cd9(R.raw.camera_flip, bm.M(24.0f), bm.M(24.0f), true, null);
        jg5Var.s4 = cd9Var2;
        fd9Var.setAnimation(cd9Var2);
        f0dVar3.setOnClickListener(new uc5(jg5Var, (byte) 9));
        qd5Var.a(f0dVar3);
        f0d f0dVar4 = new f0d(launchActivity, 50.0f);
        jg5Var.m1 = f0dVar4;
        f0dVar4.setCheckable(true);
        f0dVar4.setTextSize(12);
        f0dVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        jg5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jg5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        f0dVar4.addView(imageView, o6f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        f0dVar4.setOnClickListener(new uc5(jg5Var, (byte) 10));
        qd5Var.a(f0dVar4);
        qd5Var.a(f0dVar2);
        f0d f0dVar5 = new f0d(launchActivity, 50.0f);
        jg5Var.p1 = f0dVar5;
        f0dVar5.setTextSize(12);
        f0dVar5.c(R.drawable.calls_decline, -1, p0c.t0(p0c.mh), 0.3f, false, wi6.L0(2131742837), false, false);
        final byte b3 = 1;
        f0dVar5.setOnClickListener(new View.OnClickListener(jg5Var) { // from class: bd5
            public final /* synthetic */ jg5 b;

            {
                this.b = jg5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                jg5 jg5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = jg5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jg5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, xw7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                jg5Var2.H1(true, false);
                                jg5Var2.G1(false);
                                jg5Var2.P2.B();
                                jg5Var2.z0(true);
                                jg5Var2.k1.requestLayout();
                                break;
                            } else {
                                jg5Var2.Y1[0].d(1, false);
                                if (jg5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    ze5 ze5Var = new ze5(jg5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jg5Var2.p2 = ze5Var;
                                    ze5Var.setBottomPadding(jg5Var2.b.getPaddingBottom());
                                    jg5Var2.c.addView(jg5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        de5 de5Var = jg5Var2.P3;
                        gx3 gx3Var = de5Var.i0;
                        if (de5Var.h0) {
                            bm.r(gx3Var);
                        }
                        bm.h3(gx3Var, 3000L);
                        de5Var.h0 = true;
                        ze2 ze2Var2 = jg5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            jg5Var2.A1();
                            jg5.h1(launchActivity3, new wc5(jg5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            jg5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        f0d f0dVar6 = new f0d(launchActivity, 50.0f);
        jg5Var.q1 = f0dVar6;
        f0dVar6.setCheckable(true);
        f0dVar6.b(true, false);
        f0dVar6.setTextSize(12);
        f0dVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, wi6.L0(2131742767), false, false);
        rd5 rd5Var = new rd5(jg5Var, launchActivity);
        jg5Var.s1 = rd5Var;
        rd5Var.setAnimation(cd9Var);
        rd5Var.setScaleType(ImageView.ScaleType.CENTER);
        f0d f0dVar7 = new f0d(launchActivity, 50.0f);
        jg5Var.r1 = f0dVar7;
        f0dVar7.setDrawBackground(false);
        f0dVar7.setTextSize(12);
        f0dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        f0dVar7.addView(rd5Var, o6f.e(50, 50, 49));
        qd5Var.a(f0dVar7);
        f0dVar7.setOnClickListener(new td5(jg5Var));
        qd5Var.a(f0dVar6);
        qd5Var.a(f0dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        jg5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(p0c.t0(p0c.xh));
        bf5Var.setAlpha(0.0f);
        bf5Var.getBackButton().setScaleX(0.9f);
        bf5Var.getBackButton().setScaleY(0.9f);
        bf5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        bf5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        bf5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        bf5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(wi6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new xc5(jg5Var, (byte) 5));
        int i7 = p0c.Rg;
        r1c.Q(t7Var, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var.setOnClickListener(new uc5(jg5Var, (byte) 11));
        t7Var.O(p0c.t0(i), false);
        t7Var.O(p0c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(wi6.L0(2131754803));
        r1c.Q(t7Var2, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var2.setOnClickListener(new uc5(jg5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, p0c.t0(i));
        jg5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(wi6.L0(2131754803));
        r1c.Q(t7Var3, p0c.c0(p0c.t0(i7), 6), null, r1c.M(i7));
        t7Var3.setOnClickListener(new uc5(jg5Var, b));
        ud5 ud5Var = new ud5(jg5Var, launchActivity, launchActivity);
        jg5Var.T2 = ud5Var;
        wd5 wd5Var = new wd5(launchActivity);
        jg5Var.C1 = wd5Var;
        wd5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        jg5Var.V2 = paint2;
        paint2.setColor(-12761513);
        xd5 xd5Var = new xd5(jg5Var, jg5Var.getContext());
        jg5Var.U2 = xd5Var;
        r1c.X(xd5Var, i, jg5Var.H0);
        xd5Var.setTextSize(1, 11.0f);
        xd5Var.setText(wi6.L0(2131742947));
        xd5Var.setMaxLines(1);
        xd5Var.setGravity(17);
        xd5Var.setTypeface(bm.o());
        xd5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!jg5Var.e1()) {
            xd5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(jg5Var.getContext());
        jg5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(ud5Var, o6f.l(1.0f, 0, -2));
        linearLayout.addView(xd5Var, o6f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        jg5Var.b.addView(wd5Var, o6f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.b.addView(linearLayout, o6f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        jg5Var.b.addView(bf5Var, o6f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        jg5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, o6f.o(48, 48));
        linearLayout2.addView(t7Var2, o6f.o(48, 48));
        linearLayout2.addView(t7Var, o6f.o(48, 48));
        jg5Var.b.addView(linearLayout2, o6f.e(-2, 48, 53));
        View view = new View(launchActivity);
        jg5Var.V1 = view;
        view.setAlpha(0.0f);
        r1c.h(p0c.P5, null, view);
        jg5Var.b.addView(view, o6f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            jg5Var.Y1[i8] = new yd5(jg5Var, launchActivity);
            jg5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            jg5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            jg5Var.b.addView(jg5Var.Y1[i8], o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        jg5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(xw7.P3));
        jg5Var.X2.h(l5Var, bm.M(48.0f));
        jg5Var.X2.setShowSubmenuByMove(false);
        int i9 = p0c.Ng;
        r1c.Q(l5Var, p0c.W(p0c.t0(i9), 6, 6), null, r1c.M(i9));
        t7 t7Var4 = jg5Var.X2;
        c8 d = t7Var4.d(1, 0, null, wi6.L0(2131742874), true, true, t7Var4.n0);
        jg5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = jg5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, wi6.L0(2131742827), true, true, t7Var5.n0);
        jg5Var.m3 = d2;
        d2.o(false, true);
        int i10 = p0c.fh;
        d.setCheckColor(i10);
        d.d(p0c.t0(i10), p0c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(p0c.t0(i10), p0c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(p0c.t0(p0c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = jg5Var.X2.f(null, wi6.L0(2131742872), 10, true, R.drawable.msg_voice_speaker);
        jg5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = jg5Var.X2.f(null, wi6.L0(2131742755), 11, true, R.drawable.msg_noise_on);
        jg5Var.d3 = f2;
        f2.setItemHeight(56);
        ag6 ag6Var = new ag6(zf6.a());
        jg5Var.f3 = ag6Var;
        c8 f3 = jg5Var.X2.f(ag6Var, wi6.L0(2131744793), 14, false, 0);
        jg5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(wi6.L0(zf6.a() ? 2131744791 : 2131744792));
        f3.getRightIcon().setBackground(p0c.c0(p0c.t0(i9), 1));
        int i11 = (wi6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = wi6.a0;
        rightIcon.setLayoutParams(o6f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(fp2.f(0.3f, p0c.t0(p0c.Pg), -16777216));
        boolean z3 = wi6.a0;
        FrameLayout.LayoutParams d3 = o6f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = wi6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = wi6.a0 ? 0 : bm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        jg5Var.e3.getRightIcon().setContentDescription(wi6.L0(2131744764));
        jg5Var.e3.getRightIcon().setOnClickListener(new uc5(jg5Var, (byte) 1));
        TextView b4 = jg5Var.X2.b(fp2.f(0.3f, p0c.t0(p0c.Pg), -16777216));
        jg5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = jg5Var.X2.f(jg5Var.S2, wi6.L0(bf2.W(jg5Var.O2) ? 2131742958 : 2131742857), 6, true, R.drawable.msg_edit);
        jg5Var.b3 = f4;
        c8 f5 = jg5Var.X2.f(jg5Var.S2, wi6.L0(2131742858), 7, false, R.drawable.msg_permissions);
        jg5Var.i3 = f5;
        c8 e = jg5Var.X2.e(3, R.drawable.msg_link, wi6.L0(2131742810));
        jg5Var.a3 = e;
        fg5 fg5Var = new fg5();
        jg5Var.S2 = fg5Var;
        c8 e2 = jg5Var.X2.e(9, R.drawable.msg_screencast, wi6.L0(2131742909));
        jg5Var.k3 = e2;
        c8 f6 = jg5Var.X2.f(fg5Var, wi6.L0(2131742821), 5, true, 0);
        jg5Var.j3 = f6;
        fg5Var.g = f6.getImageView();
        c8 e3 = jg5Var.X2.e(12, R.drawable.menu_stream_comments_24, wi6.L0(2131742957));
        jg5Var.o3 = e3;
        c8 e4 = jg5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, wi6.L0(2131742959));
        jg5Var.p3 = e4;
        c8 e5 = jg5Var.X2.e(4, R.drawable.msg_cancel, wi6.L0(jg5Var.c1() ? 2131742852 : bf2.W(jg5Var.O2) ? 2131742954 : 2131742853));
        jg5Var.n3 = e5;
        jg5Var.X2.setPopupItemsSelectorColor(p0c.t0(p0c.Ng));
        jg5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = p0c.Qg;
        e3.d(p0c.t0(i13), p0c.t0(i13));
        e4.d(p0c.t0(i13), p0c.t0(i13));
        jg5Var.c3.d(p0c.t0(i13), p0c.t0(i13));
        jg5Var.d3.d(p0c.t0(i13), p0c.t0(i13));
        v1(jg5Var.e3, p0c.t0(i13));
        int i14 = p0c.eh;
        e5.d(p0c.t0(i14), p0c.t0(i14));
        e.d(p0c.t0(i13), p0c.t0(i13));
        f4.d(p0c.t0(i13), p0c.t0(i13));
        f5.d(p0c.t0(i13), p0c.t0(i13));
        f6.d(p0c.t0(i13), p0c.t0(i13));
        e2.d(p0c.t0(i13), p0c.t0(i13));
        if (jg5Var.P2 != null) {
            jg5Var.Z0();
        }
        if (jg5Var.c1()) {
            jg5Var.e2 = new xf5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            jg5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        jg5Var.J1(false);
        jg5Var.D1.getTitleTextView().setOnClickListener(new uc5(jg5Var, (byte) 2));
        zd5 zd5Var = new zd5(jg5Var, launchActivity);
        jg5Var.a4 = zd5Var;
        ae5 ae5Var = new ae5(jg5Var);
        jg5Var.z4 = ae5Var;
        final byte b5 = 0;
        zd5Var.setClipToPadding(false);
        ae5Var.C = false;
        ae5Var.o = a73.f;
        ae5Var.d = (short) 350;
        ae5Var.c = (short) 350;
        ae5Var.e = (short) 350;
        zd5Var.setItemAnimator(ae5Var);
        zd5Var.setOnScrollListener(new be5(jg5Var));
        zd5Var.setClipChildren(false);
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        zd5Var.setLayoutManager(cc6Var);
        pg5 pg5Var = new pg5(ze2Var, jg5Var.a, jg5Var);
        jg5Var.d4 = pg5Var;
        zd5Var.setAdapter(pg5Var);
        pg5Var.F(zd5Var, false);
        zd5Var.setOnItemClickListener(new ph9(jg5Var) { // from class: vc5
            public final /* synthetic */ jg5 b;

            {
                this.b = jg5Var;
            }

            @Override // ph9
            public final void e(int i62, View view4) {
                byte b32 = b5;
                jg5 jg5Var2 = this.b;
                switch (b32) {
                    case 0:
                        og5 og5Var = (og5) view4;
                        if (og5Var.getVideoParticipant() != null) {
                            jg5Var2.R0(og5Var.getVideoParticipant());
                            break;
                        } else {
                            jg5Var2.R0(new af2(og5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        qg5 qg5Var = (qg5) view4;
                        if (qg5Var.getParticipant() != null) {
                            jg5Var2.R0(qg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        zd5Var.setOnItemLongClickListener(new xc5(jg5Var, b5));
        zd5Var.setVisibility(8);
        zd5Var.i(new ce5());
        de5 de5Var = new de5(jg5Var, launchActivity, jg5Var.F1, zd5Var, jg5Var.N3, jg5Var.P2, this);
        jg5Var.P3 = de5Var;
        de5Var.setClipChildren(false);
        pg5Var.E(jg5Var.N3, de5Var);
        if (jg5Var.b4 != null) {
            jg5Var.c4.G(jg5Var.N3, de5Var);
        }
        ee5 ee5Var = new ee5(jg5Var, launchActivity);
        jg5Var.p4 = ee5Var;
        fe5 fe5Var = new fe5(jg5Var, launchActivity, jg5Var.D1, jg5Var.F1, ee5Var);
        jg5Var.h1 = fe5Var;
        fe5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        fe5Var.setInvalidateWithParent(true);
        ee5Var.setProfileGalleryView(fe5Var);
        he5 he5Var = new he5(jg5Var, launchActivity);
        jg5Var.o4 = he5Var;
        he5Var.setVisibility(8);
        fe5Var.setVisibility(0);
        fe5Var.b(new ie5(jg5Var));
        je5 je5Var = new je5(jg5Var, launchActivity);
        jg5Var.Q3 = je5Var;
        jg5Var.b.addView(de5Var);
        de5Var.addView(zd5Var, o6f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jg5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        jg5Var.v4 = view4;
        int[] iArr = jg5Var.y4;
        iArr[0] = jg5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, jg5Var.y4);
        jg5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        jg5Var.b.addView(view4, o6f.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        jg5Var.w4 = view5;
        view5.setBackgroundColor(jg5Var.y4[0]);
        jg5Var.b.addView(view5, o6f.e(-1, 0, 83));
        dh5 dh5Var = new dh5(launchActivity);
        jg5Var.R1 = dh5Var;
        dh5Var.setDelegate(new ke5(jg5Var));
        dh5Var.setClickCellDelegate(new le5(jg5Var));
        ze2 ze2Var2 = jg5Var.P2;
        if (ze2Var2 != null) {
            dh5Var.J0(jg5Var.j1.a, ze2Var2.h(false));
        }
        jg5Var.b.addView(dh5Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        cg6 cg6Var = new cg6(launchActivity);
        jg5Var.g3 = cg6Var;
        cg6Var.setOnContentHeightChanged(new wc5(jg5Var, (byte) 1));
        jg5Var.b.addView(cg6Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.h3 = new zf6(new me5(jg5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        jg5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, a73.h);
        joVar.setTypeface(bm.o());
        jg5Var.b.addView(jg5Var.k1);
        ne5 ne5Var = new ne5(jg5Var, launchActivity, jg5Var.A1, LaunchActivity.R(), jg5Var.H0);
        jg5Var.w1 = ne5Var;
        ne5Var.K = true;
        ne5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jg5Var.S1)});
        ne5Var.getEditText().setLinkTextColor(-11683585);
        ne5Var.setHint(wi6.L0(2131743405));
        ne5Var.getEditText().addTextChangedListener(new oe5(jg5Var));
        ne5Var.v();
        pe5 pe5Var = new pe5(jg5Var, launchActivity);
        jg5Var.v1 = pe5Var;
        jg5Var.b.addView(pe5Var, o6f.c(-1.0f, -1));
        qe5 qe5Var = new qe5(launchActivity);
        jg5Var.u1 = qe5Var;
        qe5Var.addView(ne5Var, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        qe5Var.addView(joVar, o6f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        jg5Var.b.addView(qe5Var, o6f.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        jg5Var.y1 = imageView2;
        int i15 = p0c.c6;
        r1c.R(imageView2, p0c.d0(jg5Var.Q(i15), 1, -1), null, r1c.M(i15), jg5Var.H0);
        int i16 = p0c.Z6;
        k0c k0cVar = jg5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView2, i16, k0cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new uc5(jg5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        jg5Var.x1 = imageView3;
        r1c.R(imageView3, p0c.d0(jg5Var.Q(i15), 1, -1), null, r1c.M(i15), jg5Var.H0);
        r1c.s(imageView3, p0c.p6, jg5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new uc5(jg5Var, (byte) 4));
        qe5Var.addView(imageView2, o6f.e(48, 48, 85));
        qe5Var.addView(imageView3, o6f.e(48, 48, 85));
        jg5Var.b.addView(je5Var);
        he5Var.addView(fe5Var, o6f.c(-1.0f, -1));
        he5Var.addView(ee5Var, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jg5Var.b.addView(he5Var, o6f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        jg5Var.z0(false);
        jg5Var.E1.f();
        if (r5) {
            jg5Var.c4.I(jg5Var.b4, false);
        }
        jg5Var.y2 = jg5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            jg5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(jg5Var.O2) && (chat2 = jg5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            jg5Var.b.addView(textView, o6f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            uz7 uz7Var = new uz7(launchActivity);
            uz7Var.setTextColor(-1);
            uz7Var.setSelectorColor(-9598483);
            uz7Var.setTextOffset(bm.M(10.0f));
            uz7Var.setItemCount(5);
            se5 se5Var = new se5(launchActivity);
            se5Var.setItemCount(5);
            se5Var.setTextColor(-1);
            se5Var.setSelectorColor(-9598483);
            se5Var.setTextOffset(-bm.M(10.0f));
            te5 te5Var = new te5(launchActivity);
            te5Var.setItemCount(5);
            te5Var.setTextColor(-1);
            te5Var.setSelectorColor(-9598483);
            te5Var.setTextOffset(-bm.M(34.0f));
            ue5 ue5Var = new ue5(launchActivity);
            jg5Var.I1 = ue5Var;
            ue5Var.setLines(1);
            ue5Var.setSingleLine(true);
            ue5Var.setEllipsize(TextUtils.TruncateAt.END);
            ue5Var.setGravity(17);
            ue5Var.setTextColor(-1);
            ue5Var.setTypeface(bm.o());
            ue5Var.setTextSize(1, 14.0f);
            jg5Var.b.addView(ue5Var, o6f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            ue5Var.setOnClickListener(new yc5(jg5Var, uz7Var, se5Var, te5Var, chat, k5Var, inputPeer2, (byte) 0));
            we5 we5Var = new we5(launchActivity2, uz7Var, se5Var, te5Var);
            jg5Var.G1 = we5Var;
            we5Var.setWeightSum(1.0f);
            we5Var.setOrientation(0);
            jg5Var.b.addView(we5Var, o6f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            we5Var.addView(uz7Var, o6f.l(0.5f, 0, xw7.s4));
            uz7Var.setMinValue(0);
            uz7Var.setMaxValue(365);
            uz7Var.setWrapSelectorWheel(false);
            uz7Var.setFormatter(new wn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu((Object) this, (Object) uz7Var, (Object) se5Var, (Object) te5Var, (byte) 12);
            uz7Var.setOnValueChangedListener(muVar);
            se5Var.setMinValue(0);
            se5Var.setMaxValue(23);
            we5Var.addView(se5Var, o6f.l(0.2f, 0, xw7.s4));
            se5Var.setFormatter(new ad5((byte) 0));
            se5Var.setOnValueChangedListener(muVar);
            te5Var.setMinValue(0);
            te5Var.setMaxValue(59);
            te5Var.setValue(0);
            te5Var.setFormatter(new ad5((byte) 1));
            we5Var.addView(te5Var, o6f.l(0.3f, 0, xw7.s4));
            te5Var.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            uz7Var.setValue(i18 != i19 ? 1 : 0);
            te5Var.setValue(i20);
            se5Var.setValue(i21);
            jg5Var = this;
            dk.g(ue5Var, textView, 0L, 604800L, 2, uz7Var, se5Var, te5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        xe5 xe5Var = new xe5(jg5Var, (ViewGroup) jg5Var.getWindow().getDecorView(), jg5Var.b);
        jg5Var.R3 = xe5Var;
        xe5Var.E = new ye5(jg5Var);
        fe5Var.setPinchToZoomHelper(xe5Var);
        final byte b6 = 0;
        jg5Var.n1.setOnClickListener(new View.OnClickListener(jg5Var) { // from class: bd5
            public final /* synthetic */ jg5 b;

            {
                this.b = jg5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                jg5 jg5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = jg5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jg5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, xw7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                jg5Var2.H1(true, false);
                                jg5Var2.G1(false);
                                jg5Var2.P2.B();
                                jg5Var2.z0(true);
                                jg5Var2.k1.requestLayout();
                                break;
                            } else {
                                jg5Var2.Y1[0].d(1, false);
                                if (jg5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    ze5 ze5Var = new ze5(jg5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jg5Var2.p2 = ze5Var;
                                    ze5Var.setBottomPadding(jg5Var2.b.getPaddingBottom());
                                    jg5Var2.c.addView(jg5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        de5 de5Var2 = jg5Var2.P3;
                        gx3 gx3Var = de5Var2.i0;
                        if (de5Var2.h0) {
                            bm.r(gx3Var);
                        }
                        bm.h3(gx3Var, 3000L);
                        de5Var2.h0 = true;
                        ze2 ze2Var22 = jg5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            jg5Var2.A1();
                            jg5.h1(launchActivity3, new wc5(jg5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            jg5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        jg5Var.F1(false);
        jg5Var.A1();
        jg5Var.G1(false);
        jg5Var.H1(false, false);
        jg5Var.q1(0.0f);
        jg5Var.I1();
        jg5Var.b.addView(new FrameLayout(launchActivity2), o6f.e(-1, xw7.d3, 87));
        jg5Var.q1.setOnClickListener(new uc5(jg5Var, (byte) 5));
        jg5Var.F0();
        cdf.a(jg5Var.n1);
        cdf.a(jg5Var.o1);
        cdf.a(jg5Var.l1);
        cdf.a(jg5Var.m1);
        cdf.a(jg5Var.r1);
        cdf.a(jg5Var.p1);
        cdf.a(jg5Var.q1);
        ViewGroup viewGroup2 = jg5Var.b;
        xc5 xc5Var = new xc5(jg5Var, (byte) 1);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(viewGroup2, xc5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        jg5 jg5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && y1a.Q0 == null) {
            if (inputPeer != null) {
                ze2 g1 = pk7.u1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                jg5 jg5Var2 = new jg5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = jg5Var2;
                jg5Var = jg5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (ze2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = ze2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                    if (y1a.Q0 != null || launchActivity == null) {
                        return;
                    }
                    y1a y1aVar = new y1a(launchActivity, k5Var, ze2Var, pk7.u1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                    y1a.Q0 = y1aVar;
                    y1aVar.show();
                    return;
                }
                TLRPC.Chat M0 = pk7.u1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                ze2Var.b(true);
                jg5Var = new jg5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                o5 = jg5Var;
                launchActivity2 = launchActivity;
            }
            jg5Var.X1 = launchActivity2;
            bm.g3(new fp3((byte) 11));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return wi6.M0(2131742972, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? wi6.M0(2131742973, null) : wi6.M0(2131742974, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? wi6.M0(2131742976, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? wi6.M0(2131742971, null) : wi6.a0(null, null, 2131742970, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? wi6.M0(2131742968, null) : wi6.M0(2131742969, null) : wi6.M0(2131742967, null);
    }

    public static String X0() {
        return l04.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            ze2 ze2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !bf2.w(14, chat)) {
                m1(ze2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            de deVar = alertDialog$Builder.a;
            if (isConference) {
                deVar.S = wi6.M0(2131742941, null);
                deVar.U = wi6.M0(2131742942, null);
            } else if (bf2.W(chat)) {
                deVar.S = wi6.M0(2131742944, null);
                deVar.U = wi6.M0(2131742945, null);
            } else {
                deVar.S = wi6.M0(2131742834, null);
                deVar.U = wi6.M0(2131742835, null);
            }
            sharedInstance.getAccount();
            dj2[] dj2VarArr = new dj2[1];
            LinearLayout i = nu9.i(context, 1);
            if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                dj2 dj2Var = new dj2(context, 1);
                dj2VarArr[0] = dj2Var;
                dj2Var.setBackground(p0c.L0(false));
                if (z) {
                    dj2VarArr[0].setTextColor(p0c.v0(null, p0c.d5, false));
                } else {
                    dj2VarArr[0].setTextColor(p0c.v0(null, p0c.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                    int i2 = p0c.ah;
                    int i3 = p0c.Yg;
                    int i4 = p0c.Wg;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                dj2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    dj2VarArr[0].e(wi6.M0(2131742943, null), "", false, false, false);
                } else if (bf2.W(chat)) {
                    dj2VarArr[0].e(wi6.M0(2131742946, null), "", false, false, false);
                } else {
                    dj2VarArr[0].e(wi6.M0(2131742836, null), "", false, false, false);
                }
                dj2VarArr[0].setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                i.addView(dj2VarArr[0], o6f.o(-1, -2));
                dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            deVar.J = p0c.Yg;
            alertDialog$Builder.j(wi6.M0(2131742837, null), new cp1((Object) ze2Var, (Object) dj2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            if (z) {
                deVar.N0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    deVar.getWindow().setType(2038);
                } else {
                    deVar.getWindow().setType(2003);
                }
                deVar.getWindow().clearFlags(2);
            }
            if (!z) {
                deVar.k(p0c.v0(null, p0c.dh, false));
            }
            deVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.eh, null);
            }
            deVar.p(p0c.v0(null, p0c.Qg, false));
        }
    }

    public static void m1(ze2 ze2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ze2Var != null) {
            ArrayList arrayList = ze2Var.f;
            ArrayList arrayList2 = ze2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(j);
            if (groupCallParticipant != null) {
                ze2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                ze2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (fc7.F1(((af2) arrayList.get(i)).a.peer) == fc7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = ze2Var.b;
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
        xw7.e().k(xw7.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0(qg5 qg5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (qg5Var.getRenderer() != null) {
                qg5Var.getRenderer().setPrimaryView(null);
                qg5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (qg5Var.getRenderer() == null) {
            qg5Var.setRenderer(jh5.c(this.N3, this.P3, qg5Var, null, null, qg5Var.getParticipant(), this.P2, this));
        }
    }

    public final void A1() {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ze2 ze2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (ze2Var2 == null || ze2Var2.k()) {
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
        TLRPC.Chat M0 = pk7.u1(k5Var.a).M0(Long.valueOf(V0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = bf2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (y || (((!bf2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (bf2.t0(this.O2) || bf2.y(3, this.O2))) || (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        ze2 ze2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (ze2Var3 == null || (groupCall2 = ze2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 == null || ze2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(hqa.F0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(wi6.M0(hqa.F0 ? 2131742753 : 2131742754, null));
        ze2 ze2Var5 = this.P2;
        int i = (ze2Var5 == null || ze2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i);
        boolean a = zf6.a();
        this.f3.a(a, false);
        c8Var5.setSubtext(wi6.M0(a ? 2131744791 : 2131744792, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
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
            fg5 fg5Var = this.S2;
            fg5Var.f = z;
            fg5Var.d = 1.0f;
            fg5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            wc5 wc5Var = this.t3;
            if (z2) {
                if (wc5Var == null) {
                    wc5 wc5Var2 = new wc5(this, (byte) 6);
                    this.t3 = wc5Var2;
                    bm.h3(wc5Var2, 1000L);
                }
                c8Var8.setText(wi6.M0(2131742796, null));
            } else {
                if (wc5Var != null) {
                    bm.r(wc5Var);
                    this.t3 = null;
                }
                c8Var8.setText(wi6.M0(2131742821, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(wi6.M0(2131742909, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(wi6.M0(2131742907, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.P2.c() || z4) || this.P2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(wi6.M0(2131742907, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(wi6.M0(2131742907, null));
            } else {
                c8Var9.k(wi6.M0(2131742909, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(wi6.M0(2131742909, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean C02 = C0();
        c8 c8Var10 = this.i3;
        if (C02 && this.P2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.Q(4, (c1() && ((ze2Var = this.P2) == null || (groupCall = ze2Var.b) == null || !groupCall.creator)) ? false : true);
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
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.Q2) || e1() || this.q2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long F1 = fc7.F1(this.q2);
            boolean D = qi3.D(F1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? pk7.u1(i2).Z1(Long.valueOf(F1)) : pk7.u1(i2).M0(Long.valueOf(-F1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || bf2.W(chat3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != bm.M(96.0f)) {
            layoutParams.rightMargin = bm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
    }

    @Override // ry0
    public final boolean B() {
        return !this.P3.b;
    }

    public final int B0() {
        rf5 rf5Var = this.F1;
        int childCount = rf5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rf5Var.getChildAt(i2);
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
        rf5 rf5Var = this.F1;
        int childCount = rf5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(rf5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : rf5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - bm.M(14.0f)));
        float M = f + bm.M(14.0f) + a.getCurrentActionBarHeight();
        bf5 bf5Var = this.D1;
        Object tag = bf5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                bf5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                w0(bf5Var.getTag() != null);
                ViewPropertyAnimator duration = bf5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -bm.M(14.0f)).setDuration(300L);
                a73 a73Var = a73.f;
                duration.setInterpolator(a73Var).start();
                bf5Var.getTitleTextView().animate().translationY(!z ? 0.0f : bm.M(23.0f)).setDuration(300L).setInterpolator(a73Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                xxa subtitleTextView = bf5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<xxa, Float>) property, bf5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : bm.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(a73Var);
                this.F4.addListener(new xk4((byte) 3, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bf5Var.getAdditionalSubtitleTextView(), (Property<xxa, Float>) property, !z ? 0.0f : bm.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(a73Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<wd5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new hf5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            bf5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            w0(bf5Var.getTag() != null);
            ViewPropertyAnimator duration2 = bf5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -bm.M(14.0f)).setDuration(300L);
            a73 a73Var2 = a73.f;
            duration2.setInterpolator(a73Var2).start();
            bf5Var.getTitleTextView().animate().translationY(!z ? 0.0f : bm.M(23.0f)).setDuration(300L).setInterpolator(a73Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            xxa subtitleTextView2 = bf5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<xxa, Float>) property3, bf5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : bm.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(a73Var2);
            this.F4.addListener(new xk4((byte) 3, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(bf5Var.getAdditionalSubtitleTextView(), (Property<xxa, Float>) property3, !z ? 0.0f : bm.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(a73Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<wd5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new hf5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            u1(M);
        }
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return bf2.w(14, this.O2);
        }
        ze2 ze2Var = this.P2;
        return (ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void C1() {
        boolean z;
        ze2 ze2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = zf6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this;
            zf6 zf6Var = this.h3;
            if (!z2) {
                if (zf6Var.d) {
                    zf6 zf6Var2 = this.h3;
                    if (zf6Var2.d) {
                        zf6Var2.d = false;
                        Thread thread = zf6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            zf6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    cg6 cg6Var = this.g3;
                    cg6Var.getClass();
                    ArrayList arrayList = new ArrayList(cg6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        bg6 bg6Var = (bg6) obj;
                        cg6Var.a.remove(bg6Var);
                        cg6Var.removeView(bg6Var);
                    }
                    return;
                }
                return;
            }
            if (zf6Var.d) {
                return;
            }
            final zf6 zf6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (zf6Var3.d) {
                return;
            }
            zf6Var3.d = true;
            final ue3 w0 = DictationAsr.w0(iq3.f(context, i2, j));
            boolean M = DictationAsr.M();
            zf6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    np3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        np3 np3Var = k0[i3];
                        if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
            nu9.s(zf6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((np3) w0.b, false, new op3() { // from class: wf6
                @Override // op3
                public final void a(boolean z3) {
                    zf6 zf6Var4 = zf6.this;
                    ue3 ue3Var = w0;
                    if (zf6Var4.d) {
                        if (!z3) {
                            zf6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new n86(zf6Var4, ue3Var, (byte) 10), "LiveCaptions");
                        zf6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void D0() {
        if (this.G3) {
            this.G3 = false;
            bm.r(this.m4);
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
        ig5[] ig5VarArr;
        boolean z3;
        ig5 ig5Var;
        ig5 ig5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        cd9 cd9Var = this.z2;
        if (i == 7) {
            M0 = wi6.M0(2131742866, null);
            L5 = cd9Var.L(xw7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = wi6.M0(2131742790, null);
                        str2 = wi6.M0(2131742774, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = cd9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? cd9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = cd9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = cd9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = cd9Var.L(xw7.M3);
                        } else if (b2 == 2) {
                            L4 = cd9Var.L(36);
                        } else {
                            L3 = cd9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = wi6.M0(c1() ? 2131742705 : 2131742704, null);
                        L3 = cd9Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = wi6.M0(2131742764, null);
                        L3 = cd9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? cd9Var.L(xw7.h5) : b3 == 6 ? cd9Var.L(xw7.w4) : b3 == 1 ? cd9Var.L(xw7.C2) : cd9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = cd9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = cd9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? cd9Var.L(36) : cd9Var.L(99);
                                    if (i != 3) {
                                        M0 = wi6.M0(2131751765, null);
                                    } else {
                                        M0 = wi6.M0(2131742764, null);
                                        str2 = wi6.M0(2131742763, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String x = !TextUtils.isEmpty(str) ? ho4.x(M0, " ", str) : M0;
                                    f0d f0dVar = this.r1;
                                    f0dVar.setContentDescription(x);
                                    f0dVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    rd5 rd5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                cd9Var.I(376);
                                            } else if (i == 7) {
                                                cd9Var.I(xw7.C2);
                                            } else if (i == 6) {
                                                cd9Var.I(xw7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    cd9Var.I(376);
                                                } else if (b4 == 7) {
                                                    cd9Var.I(xw7.O5);
                                                } else if (b4 == 6) {
                                                    cd9Var.I(xw7.f3);
                                                } else if (b4 == 2) {
                                                    cd9Var.I(0);
                                                    i2 = 0;
                                                    rd5Var.d();
                                                    rd5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    cd9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && c1())) {
                                                    i2 = 0;
                                                    cd9Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    cd9Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            cd9Var.I(xw7.w4);
                                                        } else if (b5 == 6) {
                                                            cd9Var.I(xw7.M3);
                                                        } else if (b5 == 1) {
                                                            cd9Var.I(136);
                                                        } else {
                                                            cd9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        cd9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        cd9Var.I(xw7.O5);
                                                    } else if (b5 == 6) {
                                                        cd9Var.I(xw7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        cd9Var.I(0);
                                                    } else {
                                                        cd9Var.I(69);
                                                    }
                                                }
                                                rd5Var.d();
                                                rd5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        rd5Var.d();
                                        rd5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        cd9Var.J(cd9Var.f - 1, false, true);
                                        rd5Var.setVisibility(0);
                                    }
                                    f0dVar.invalidate();
                                    b = this.v3;
                                    ig5VarArr = this.z3;
                                    if (ig5VarArr[b] == null) {
                                        ig5VarArr[b] = new ig5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            ig5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.v3;
                                            if (d1) {
                                                ig5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{p0c.v0(null, p0c.Rh, false), p0c.v0(null, p0c.Th, false), p0c.v0(null, p0c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ig5 ig5Var3 = ig5VarArr[b7];
                                                    z3 = false;
                                                    ig5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{p0c.v0(null, p0c.sh, false), p0c.v0(null, p0c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ig5Var = ig5VarArr[this.v3];
                                                    ig5Var2 = this.C3;
                                                    if (ig5Var == ig5Var2) {
                                                        this.B3 = ig5Var2;
                                                        this.C3 = ig5Var;
                                                        if (ig5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        ig5Var = ig5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ig5Var != null) {
                                                            byte b8 = ig5Var.i;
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
                                                ig5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{p0c.v0(null, p0c.oh, false), p0c.v0(null, p0c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ig5Var = ig5VarArr[this.v3];
                                    ig5Var2 = this.C3;
                                    if (ig5Var == ig5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = cd9Var.L(xw7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            f0d f0dVar2 = this.r1;
                            f0dVar2.setContentDescription(x);
                            f0dVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            rd5 rd5Var2 = this.s1;
                            if (z) {
                            }
                            f0dVar2.invalidate();
                            b = this.v3;
                            ig5VarArr = this.z3;
                            if (ig5VarArr[b] == null) {
                            }
                            z3 = false;
                            ig5Var = ig5VarArr[this.v3];
                            ig5Var2 = this.C3;
                            if (ig5Var == ig5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = wi6.M0(2131742760, null);
                        str2 = wi6.M0(2131742761, null);
                        L3 = cd9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    f0d f0dVar22 = this.r1;
                    f0dVar22.setContentDescription(x);
                    f0dVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    rd5 rd5Var22 = this.s1;
                    if (z) {
                    }
                    f0dVar22.invalidate();
                    b = this.v3;
                    ig5VarArr = this.z3;
                    if (ig5VarArr[b] == null) {
                    }
                    z3 = false;
                    ig5Var = ig5VarArr[this.v3];
                    ig5Var2 = this.C3;
                    if (ig5Var == ig5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = wi6.M0(2131742803, null);
                L4 = cd9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                f0d f0dVar222 = this.r1;
                f0dVar222.setContentDescription(x);
                f0dVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                rd5 rd5Var222 = this.s1;
                if (z) {
                }
                f0dVar222.invalidate();
                b = this.v3;
                ig5VarArr = this.z3;
                if (ig5VarArr[b] == null) {
                }
                z3 = false;
                ig5Var = ig5VarArr[this.v3];
                ig5Var2 = this.C3;
                if (ig5Var == ig5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = wi6.M0(2131742811, null);
            L5 = cd9Var.L(xw7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        f0d f0dVar2222 = this.r1;
        f0dVar2222.setContentDescription(x);
        f0dVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        rd5 rd5Var2222 = this.s1;
        if (z) {
        }
        f0dVar2222.invalidate();
        b = this.v3;
        ig5VarArr = this.z3;
        if (ig5VarArr[b] == null) {
        }
        z3 = false;
        ig5Var = ig5VarArr[this.v3];
        ig5Var2 = this.C3;
        if (ig5Var == ig5Var2) {
        }
        if (!z) {
        }
        this.k1.invalidate();
    }

    @Override // ry0
    public final void E() {
        LaunchActivity launchActivity;
        ze2 ze2Var;
        ze2 ze2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        de5 de5Var = this.P3;
        if (de5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((jh5) arrayList2.get(i)).f();
                de5Var.removeView((View) arrayList2.get(i));
                ((jh5) arrayList2.get(i)).e();
                ((jh5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (de5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(de5Var);
            }
        }
        zf6 zf6Var = this.h3;
        if (zf6Var.d) {
            zf6Var.d = false;
            Thread thread = zf6Var.e;
            if (thread != null) {
                thread.interrupt();
                zf6Var.e = null;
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
        qh5.k(getContext());
        ze2 ze2Var3 = this.P2;
        if (ze2Var3 != null) {
            ArrayList arrayList3 = ze2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            ze2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (ze2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = ze2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (ze2Var2 = sharedInstance.groupCall) == null || (groupCall = ze2Var2.b) == null || groupCall.id != j) {
            xw7.e().a(new if5(j, launchActivity2, k5Var), xw7.w2);
        } else {
            O0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0() {
        boolean z;
        if (!this.N4) {
            je5 je5Var = this.Q3;
            if (je5Var.getVisibility() == 0 && je5Var.getAlpha() == 1.0f) {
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

    public final void E1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        ze2 ze2Var = this.P2;
        int i = currentTime - ze2Var.b.record_start_date;
        boolean z = ze2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(bm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.k1.setAlpha(1.0f - this.k5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        we5 we5Var = this.G1;
        if ((we5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (we5Var == null) {
                return;
            }
        }
        if (!z) {
            vd5 vd5Var = this.k4;
            bm.r(vd5Var);
            vd5Var.run();
            ze2 ze2Var = this.P2;
            rf5 rf5Var = this.F1;
            if (ze2Var == null || ze2Var.k()) {
                rf5Var.setVisibility(4);
            } else {
                rf5Var.setVisibility(0);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(wi6.M0(2131742961, null));
            } else {
                c8Var.setText(wi6.M0(2131742868, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (a73.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            a73 a73Var = a73.f;
            this.L2 = a73Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * a73Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        we5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        qf5 qf5Var = this.K1;
        qf5Var.setAlpha(f);
        qf5Var.setScaleX(interpolation);
        qf5Var.setScaleY(interpolation);
        ue5 ue5Var = this.I1;
        ue5Var.setScaleX(f3);
        ue5Var.setScaleY(f3);
        ue5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != we5Var.getVisibility()) {
            we5Var.setVisibility(i);
            ue5Var.setVisibility(i);
        }
    }

    public final void G0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        qe5 qe5Var = this.u1;
        qe5Var.setAlpha(f);
        pe5 pe5Var = this.v1;
        pe5Var.setAlpha(f);
        if (qe5Var.getVisibility() != i) {
            qe5Var.setVisibility(i);
            pe5Var.setVisibility(i);
            if (i == 8) {
                ne5 ne5Var = this.w1;
                if (ne5Var.isFocused()) {
                    ne5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        f0d f0dVar = this.o1;
        if (f0dVar == null || f0dVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        qd5 qd5Var = this.k1;
        if (sharedInstance == null) {
            f0dVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, wi6.M0(2131742910, null), false, z);
            boolean z2 = bf2.t0(this.O2) || (bf2.N(this.O2) && bf2.w(3, this.O2));
            kg5 kg5Var = (kg5) qd5Var.c.get(f0dVar);
            if (kg5Var != null) {
                kg5Var.d.a(z2, z);
                f0dVar.setEnabled(z2);
            }
            f0dVar.b(true, false);
            return;
        }
        kg5 kg5Var2 = (kg5) qd5Var.c.get(f0dVar);
        if (kg5Var2 != null) {
            kg5Var2.d.a(true, z);
            f0dVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            f0dVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, wi6.M0(2131742976, null), false, z);
        } else if (z4) {
            f0dVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, wi6.M0(2131742712, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            f0dVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, wi6.M0(2131742974, null), false, z);
        } else {
            f0dVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, wi6.M0(2131742712, null), false, z);
        }
        f0dVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            bm.P3(this.Q1, i);
        }
        f0d f0dVar2 = this.m1;
        if (f0dVar2.getVisibility() == 0) {
            f0dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            f0dVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        hf9 hf9Var = this.z1;
        if (hf9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            hf9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            hf9 hf9Var2 = this.z1;
            if (hf9Var2.O0 || f != 1.0f) {
                return;
            }
            hf9Var2.O0 = true;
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
        f0d f0dVar;
        f0d f0dVar2;
        f0d f0dVar3;
        boolean z10;
        ze2 ze2Var = this.P2;
        f0d f0dVar4 = this.p1;
        int i3 = 6;
        if (ze2Var == null || ze2Var.k()) {
            if (C0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            f0dVar4.c(R.drawable.calls_decline, -1, p0c.v0(null, p0c.mh, false), 0.3f, false, wi6.M0(2131751997, null), false, false);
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
            if (this.i2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.I3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                D0();
                D1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0();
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
                de5 de5Var = this.P3;
                int i6 = i5 + ((de5Var == null && de5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                f0d f0dVar5 = this.n1;
                if (z5) {
                    f0dVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, wi6.M0(2131742962, null), !z11, z);
                    f0dVar5.b(true, false);
                }
                f0d f0dVar6 = this.l1;
                if (i2 != 0) {
                    f0dVar6.c(0, -1, 0, 1.0f, true, wi6.M0(2131742879, null), false, false);
                    f0dVar6.b(true, false);
                }
                f0d f0dVar7 = this.m1;
                if (z8) {
                    f0dVar = f0dVar6;
                    f0dVar2 = f0dVar5;
                    f0dVar3 = f0dVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        bm.P3(this.Q1, i7);
                    }
                    f0dVar2 = f0dVar5;
                    f0dVar = f0dVar6;
                    f0dVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    f0dVar3 = f0dVar7;
                    z10 = z;
                    f0dVar3.b(U0() != 1, z10);
                }
                f0d f0dVar8 = f0dVar3;
                f0dVar4.c(R.drawable.calls_decline, -1, p0c.v0(null, p0c.mh, false), 0.3f, false, wi6.M0(2131742837, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                f0dVar2.d(true, z10);
                f0dVar.d(true, z10);
                f0dVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            Y0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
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
        de5 de5Var2 = this.P3;
        int i62 = i52 + ((de5Var2 == null && de5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        f0d f0dVar52 = this.n1;
        if (z5) {
        }
        f0d f0dVar62 = this.l1;
        if (i2 != 0) {
        }
        f0d f0dVar72 = this.m1;
        if (z8) {
        }
        f0d f0dVar82 = f0dVar3;
        f0dVar4.c(R.drawable.calls_decline, -1, p0c.v0(null, p0c.mh, false), 0.3f, false, wi6.M0(2131742837, null), false, false);
        if (z9) {
            G1(false);
        }
        f0dVar2.d(true, z10);
        f0dVar.d(true, z10);
        f0dVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = r5;
        qd5 qd5Var = this.k1;
        if (z) {
            qd5Var.setTranslationX(0.0f);
            qd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        mn0 mn0Var = this.k5;
        if (z2) {
            qd5Var.setTranslationX(mn0Var.e * bm.M(94.0f));
            qd5Var.setTranslationY(0.0f);
        } else {
            qd5Var.setTranslationX(0.0f);
            qd5Var.setTranslationY(mn0Var.e * bm.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        bf5 bf5Var = this.D1;
        if (bf5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                de5 de5Var = this.P3;
                de5Var.getClass();
                if (de5Var.x.get(fc7.F1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long F1 = fc7.F1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (F1 > 0) {
                            user = pk7.u1(i3).Z1(Long.valueOf(F1));
                            M0 = null;
                        } else {
                            M0 = pk7.u1(i3).M0(Long.valueOf(F1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(moc.k(user, true), new vkc(bm.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new vkc(bm.o()), 0);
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
            String J0 = wi6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            bf5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        bf5Var.getSubtitleTextView().k(wi6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            bf5Var.invalidate();
            bf5Var.getSubtitleTextView().setPivotX(0.0f);
            bf5Var.getSubtitleTextView().setPivotY(bf5Var.getMeasuredHeight() >> 1);
            bf5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            bm.V3(bf5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void J0() {
        boolean z = r5;
        zd5 zd5Var = this.a4;
        if (z) {
            zd5Var.setTranslationX(0.0f);
            zd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        mn0 mn0Var = this.k5;
        if (z2) {
            zd5Var.setTranslationX(mn0Var.e * bm.M(94.0f));
            zd5Var.setTranslationY(0.0f);
        } else {
            zd5Var.setTranslationX(0.0f);
            zd5Var.setTranslationY(mn0Var.e * bm.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        ze2 ze2Var = this.P2;
        ud5 ud5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                ud5Var.b(wi6.M0(2131742935, null), z);
                return;
            } else {
                ud5Var.b(wi6.M0(2131742814, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        bf5 bf5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(bf5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                bf5 bf5Var2 = this.D1;
                if (z) {
                    bf5Var2.Q(chat2.title, true, 180L, null);
                    bf5Var.getTitleTextView().setOnClickListener(new uc5(this, (byte) 8));
                } else {
                    bf5Var2.setTitle(chat2.title);
                }
                if (!bf2.W(this.O2)) {
                    ud5Var.b(wi6.M0(2131742779, null), z);
                } else if (e1()) {
                    ud5Var.b(this.O2.title, z);
                } else {
                    ud5Var.b(wi6.M0(2131742920, null), z);
                }
            } else if (this.O2 == null) {
                bf5Var.setTitle(wi6.M0(2131751779, null));
                ud5Var.b(wi6.M0(2131751779, null), z);
            }
        } else if (!this.P2.b.title.equals(bf5Var.getTitle())) {
            ze2 ze2Var2 = this.P2;
            bf5 bf5Var3 = this.D1;
            if (z) {
                bf5Var3.Q(ze2Var2.b.title, true, 180L, null);
                bf5Var.getTitleTextView().setOnClickListener(new uc5(this, (byte) 7));
            } else {
                bf5Var3.setTitle(ze2Var2.b.title);
            }
            ud5Var.b(this.P2.b.title, z);
        }
        xxa titleTextView = bf5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                ud5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                ud5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new gg5(titleTextView));
            TextView textView = ud5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gg5(textView), (Drawable) null);
            TextView nextTextView = ud5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gg5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.m5.f;
        jhd jhdVar = this.s3;
        float V1 = bm.V1(r5 ? (1.0f - this.n5.e) * bm.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f), -((jhdVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f)), jhdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + V1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        cg6 cg6Var = this.g3;
        if (cg6Var != null) {
            i = cg6Var.getContentHeight();
            cg6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        dh5 dh5Var = this.R1;
        dh5Var.setTranslationY(V1 - f2);
        dh5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        f31 f31Var;
        if (this.E != null) {
            int M = bm.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - bm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(bm.V1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + bm.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            b41 b41Var = b41.x;
            if (b41Var == null || (f31Var = b41Var.e) == null || f31Var.getParent() == null || f31Var.getParent().getParent() != this.E) {
                return;
            }
            f31Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * bm.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.l5.e;
        float V1 = bm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(V1);
        imageView.setScaleY(bm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = bm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(bm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void N0() {
        jh5 jh5Var = this.K4;
        if (jh5Var != null) {
            jh5Var.a.setRoundCorners(bm.M(8.0f));
            jh5 jh5Var2 = this.K4;
            jh5Var2.h = false;
            jh5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        xi5 xi5Var = this.I4;
        if (xi5Var != null && !this.M4 && xi5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        xi5 xi5Var2 = this.I4;
        if (xi5Var2 != null) {
            xi5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        og5 og5Var = this.L4;
        if (og5Var != null) {
            og5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    @Override // ry0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (this.N4 || !this.U3) {
            return;
        }
        if (z) {
            this.N4 = true;
            o1(false, this.I4);
            return;
        }
        N0();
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
            z0(true);
        }
        E0();
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = p0c.th;
            iArr[0] = p0c.v0(null, i2, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.uh, false), p0c.v0(null, p0c.ih, false));
            iArr[2] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = p0c.v0(null, p0c.sh, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.hh, false), p0c.v0(null, p0c.ih, false));
            iArr[2] = p0c.v0(null, p0c.gh, false);
        } else if (i == 1) {
            iArr[0] = p0c.v0(null, p0c.ph, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.kh, false), p0c.v0(null, p0c.lh, false));
            iArr[2] = p0c.v0(null, p0c.jh, false);
        } else if (d1(i)) {
            iArr[0] = p0c.v0(null, p0c.Th, false);
            iArr[1] = p0c.v0(null, p0c.Uh, false);
            iArr[2] = p0c.v0(null, p0c.Vh, false);
        } else {
            int i3 = p0c.th;
            iArr[0] = p0c.v0(null, i3, false);
            iArr[1] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.vh, false), p0c.v0(null, p0c.wh, false));
            iArr[2] = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = fp2.f(0.5f, p0c.v0(null, p0c.Rh, false), p0c.v0(null, p0c.Th, false));
        } else if (i == 1) {
            iArr[3] = fp2.f(0.75f, p0c.v0(null, p0c.kh, false), fp2.f(0.5f, p0c.v0(null, p0c.oh, false), p0c.v0(null, p0c.qh, false)));
        } else {
            iArr[3] = fp2.f(0.5f, p0c.v0(null, p0c.sh, false), p0c.v0(null, p0c.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            de5 de5Var = this.P3;
            if (de5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            rf5 rf5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    rf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (af2Var == null) {
                    if (rf5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = rf5Var.getViewTreeObserver();
                        gf5 gf5Var = new gf5(this, b);
                        this.e4 = gf5Var;
                        viewTreeObserver.addOnPreDrawListener(gf5Var);
                        return;
                    }
                    rf5Var.setVisibility(0);
                    z0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = rf5Var.getViewTreeObserver();
                    gf5 gf5Var2 = new gf5(this, objArr == true ? 1 : 0);
                    this.e4 = gf5Var2;
                    viewTreeObserver2.addOnPreDrawListener(gf5Var2);
                    return;
                }
                zd5 zd5Var = this.a4;
                if (zd5Var.getVisibility() == 0) {
                    de5Var.h(af2Var);
                    bm.Z3(zd5Var);
                    return;
                }
                zd5Var.setVisibility(0);
                pg5 pg5Var = this.d4;
                pg5Var.G(zd5Var, false);
                this.h2 = true;
                if (!de5Var.b) {
                    ArrayList arrayList = pg5Var.e;
                    cc6 cc6Var = (cc6) zd5Var.getLayoutManager();
                    if (cc6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((af2) arrayList.get(i)).equals(af2Var)) {
                                cc6Var.g1(i, bm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = rf5Var.getViewTreeObserver();
                z zVar = new z(this, af2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                rf5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            qi5 qi5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (af2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    jh5 jh5Var = (jh5) arrayList4.get(i2);
                    qg5 qg5Var = jh5Var.c;
                    if (qg5Var != null) {
                        qg5Var.setRenderer(null);
                        og5 og5Var = jh5Var.d;
                        if (og5Var != null) {
                            og5Var.setRenderer(null);
                        }
                        qg5 qg5Var2 = jh5Var.e;
                        if (qg5Var2 != null) {
                            qg5Var2.setRenderer(null);
                        }
                        arrayList2.add(jh5Var.x);
                        jh5Var.b(false);
                        jh5Var.animate().alpha(0.0f).setListener(new af5(this, jh5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                qi5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    jh5 jh5Var2 = (jh5) arrayList4.get(i3);
                    if (jh5Var2.e != null && ((af2Var2 = jh5Var2.x) == null || !af2Var2.equals(af2Var))) {
                        arrayList2.add(jh5Var2.x);
                        jh5Var2.b(false);
                        og5 og5Var2 = jh5Var2.d;
                        if (og5Var2 != null) {
                            og5Var2.setRenderer(null);
                        }
                        qg5 qg5Var3 = jh5Var2.c;
                        if (qg5Var3 != null) {
                            qg5Var3.setRenderer(null);
                        }
                        jh5Var2.animate().alpha(0.0f).setListener(new af5(this, jh5Var2, b));
                    }
                }
                this.B4 = true;
                qi5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    bm.g3(new pi4(this, arrayList2, (byte) 25));
                }
            }
            boolean z2 = !de5Var.b;
            ViewTreeObserver viewTreeObserver4 = rf5Var.getViewTreeObserver();
            mq1 mq1Var = new mq1(this, af2Var, z2);
            this.e4 = mq1Var;
            viewTreeObserver4.addOnPreDrawListener(mq1Var);
        }
    }

    public final int U0() {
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

    public final long V0() {
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(V0()));
        byte b = 0;
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = pk7.u1(i2).N0(V0());
            String K = bf2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? j47.o(pk7.u1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                k1(null, o, true, z);
                return;
            }
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = pk7.n1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new fk1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                ze2 ze2Var = this.P2;
                tLMethod_phone_exportGroupCallInvite.call = ze2Var.h(ze2Var.a);
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new dd5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!r5) {
            de5 de5Var = this.P3;
            if (de5Var.b) {
                return de5Var.getUndoView();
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

    public final void Z0() {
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
        ze2 ze2Var = this.P2;
        if (ze2Var == null) {
            ze2 ze2Var2 = sharedInstance.groupCall;
            this.P2 = ze2Var2;
            this.d4.c = ze2Var2;
            this.P3.setGroupCall(ze2Var2);
            ze2Var = this.P2;
            this.c4.c = ze2Var;
        }
        byte b = 0;
        dh5 dh5Var = this.R1;
        if (dh5Var != null) {
            dh5Var.J0(this.j1.a, ze2Var.h(false));
        }
        this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        qf5 qf5Var = this.K1;
        if (qf5Var == null || qf5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, p0c.v0(null, p0c.mh, false), 0.3f, false, wi6.M0(2131742837, null), false, true);
        G1(true);
        this.n3.setText(wi6.M0(bf2.W(this.O2) ? 2131742954 : 2131742853, null));
        rf5 rf5Var = this.F1;
        rf5Var.setVisibility(0);
        t7 t7Var = this.Y2;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rf5Var, (Property<rf5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rf5Var, (Property<rf5, Float>) View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qf5Var, (Property<qf5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qf5Var, (Property<qf5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(qf5Var, (Property<qf5, Float>) property, 0.0f);
        xxa xxaVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(xxaVar, (Property<xxa, Float>) property, 0.0f);
        xxa xxaVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(xxaVar2, (Property<xxa, Float>) property2, 0.0f), ObjectAnimator.ofFloat(xxaVar2, (Property<xxa, Float>) property3, 0.0f), ObjectAnimator.ofFloat(xxaVar2, (Property<xxa, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(a73.g);
        animatorSet.addListener(new hf5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(Long.valueOf(j));
            if (Z1 != null) {
                byte b = 1;
                de[] deVarArr = {new de(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                ze2 ze2Var = this.P2;
                tLMethod_phone_inviteToGroupCall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = Z1.id;
                tL_inputUser.access_hash = Z1.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new id5(this, j, deVarArr, Z1, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    bm.h3(new ga5(this, deVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = bm.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - bm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        af2 af2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = xw7.x2;
        rf5 rf5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            ze2 ze2Var = this.P2;
            if (ze2Var == null || ze2Var.b.id != l.longValue()) {
                return;
            }
            ze2 ze2Var2 = this.P2;
            if (ze2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !ze2Var2.k())) {
                try {
                    Intent intent = new Intent(this.X1, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", V0());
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
                    zf4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                bm.h3(new wc5(this, b4), 3000L);
            }
            if (e1() && !this.P2.k()) {
                if (this.k2) {
                    return;
                }
                this.k2 = true;
                dismiss();
                return;
            }
            if (!this.j2 && VoIPService.getSharedInstance() != null) {
                this.P2.b(false);
                Z0();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            A1();
            int childCount = rf5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = rf5Var.getChildAt(i5);
                if (childAt instanceof xi5) {
                    ((xi5) childAt).a(true, false);
                }
            }
            if (this.I4 != null) {
                this.h2 = true;
            } else {
                z0(true);
            }
            I1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.v3 == 4;
            H1(true, booleanValue);
            J1(true);
            if (z && ((b = this.v3) == 1 || b == 0)) {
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
                        ArrayList arrayList = pk7.u1(k5Var.a).y;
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
                    if (qi3.D(longValue)) {
                        TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(l2);
                        if (Z1 != null) {
                            if (this.P2.b.participants_count < 250 || moc.y(Z1) || Z1.verified || i4 != 0) {
                                Y0().k(0L, 44, Z1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = pk7.u1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !bf2.r0(M0) || M0.verified || i4 != 0) {
                            Y0().k(0L, 44, M0, this.O2, null, null);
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
        if (i == xw7.z2) {
            de5 de5Var = this.P3;
            if (de5Var.b && this.P2 != null) {
                boolean c = de5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && de5Var.b && (af2Var = de5Var.e) != null && ze2Var3.d.f(fc7.F1(af2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    af2 af2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        af2 af2Var3 = (af2) arrayList2.get(i4);
                        if (this.P2.P.g(fc7.F1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && de5Var.d != fc7.F1(groupCallParticipant3.peer)) {
                                af2Var2 = af2Var3;
                            }
                        }
                        i4++;
                    }
                    if (af2Var2 != null) {
                        R0(af2Var2);
                    }
                }
            }
            de5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == xw7.V4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == xw7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = dk.K(getContext(), wi6.M0(2131742779, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? bf2.W(this.O2) ? wi6.M0(2131742925, null) : wi6.M0(2131742792, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? bf2.W(this.O2) ? wi6.M0(2131742951, null) : wi6.M0(2131742843, null) : o40.l(new StringBuilder(wi6.M0(2131751061, null)), "\n", str));
                K.i(new cd5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == xw7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = fc7.F1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 == null || chatFull.id != (-F1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(F1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            z0(true);
            bm.Z3(rf5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(wi6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131742979 : 2131742889, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == xw7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == xw7.C2) {
            int childCount2 = rf5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                cj9 J = rf5Var.J(rf5Var.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof xi5) {
                        xi5 xi5Var = (xi5) view;
                        if (xi5Var.getParticipant() != null) {
                            xi5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == xw7.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = fc7.F1(this.q2);
            if (this.P2 == null || F12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(F12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            z0(true);
            bm.Z3(rf5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(wi6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131742980 : 2131742890, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == xw7.l0) {
            z0(true);
            bm.Z3(rf5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = pk7.w5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            bm.Z3(rf5Var);
            return;
        }
        if (i == xw7.A2) {
            ze5 ze5Var = this.p2;
            if (ze5Var != null) {
                ze5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == xw7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            xf5 xf5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            xf5Var.b(strArr);
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        pk5 pk5Var = this.u3;
        if (pk5Var != null) {
            pk5Var.dismiss();
        }
        this.h2 = true;
        xw7.e().k(xw7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        xw7.f(i).n(this, xw7.O0);
        xw7.f(i2).n(this, xw7.x2);
        xw7.f(i2).n(this, xw7.V);
        xw7.f(i2).n(this, xw7.w1);
        xw7.f(i2).n(this, xw7.C2);
        xw7.f(i2).n(this, xw7.G0);
        xw7.f(i2).n(this, xw7.l0);
        xw7.f(i2).n(this, 2);
        xw7.f(i2).n(this, xw7.A2);
        xw7.f(i2).n(this, xw7.z2);
        xw7.f(i2).n(this, xw7.Y3);
        xw7.e().n(this, xw7.V4);
        xw7.e().n(this, xw7.E2);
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
                Y0().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        ze2 ze2Var = this.P2;
        return ze2Var != null && ze2Var.b.rtmp_stream;
    }

    @Override // ry0
    public final boolean f0() {
        p5 = true;
        xw7.e().k(xw7.G2, new Object[0]);
        qh5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, ze2 ze2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ye2 ye2Var;
        if (view instanceof qg5) {
            R0(((qg5) view).getParticipant());
            return;
        }
        if (view instanceof xi5) {
            w1((xi5) view);
            return;
        }
        boolean z2 = view instanceof rg5;
        final byte b = 0;
        final byte b2 = 1;
        eg5 eg5Var = this.E1;
        if (!z2) {
            if (i != eg5Var.x) {
                if (i != eg5Var.y) {
                    if (i == eg5Var.E) {
                        l1();
                        return;
                    }
                    return;
                }
                ze2 ze2Var2 = this.P2;
                if (ze2Var2 == null || ze2Var2.b == null) {
                    return;
                }
                toc tocVar = new toc(launchActivity, this.a, new m83());
                ze2 ze2Var3 = this.P2;
                tocVar.o2.addAll(ze2Var3 != null ? (Collection) Collection.-EL.stream(ze2Var3.e).map(new h10((byte) 8)).collect(Collectors.toSet()) : null);
                tocVar.b1(false, true);
                tocVar.n2 = new wc5(this, (byte) 9);
                tocVar.b1(false, true);
                tocVar.p2 = new xg2((Object) this, (Object) ze2Var, (byte) 24);
                tocVar.show();
                return;
            }
            if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                W0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = pk7.u1(k5Var.a).N0(V0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                ze2 ze2Var4 = this.P2;
                pk5 pk5Var = new pk5(context, i2, chat2, N0, ze2Var4.d, ze2Var4.n);
                this.u3 = pk5Var;
                pk5Var.setOnDismissListener(new cd5(this, (byte) 3));
                pk5 pk5Var2 = this.u3;
                pk5Var2.W1 = new md5(this);
                pk5Var2.show();
                return;
            }
            return;
        }
        rg5 rg5Var = (rg5) view;
        if (rg5Var.getUser() != null) {
            if (!c1()) {
                this.X1.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", rg5Var.getUser().id);
                if (rg5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - eg5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - eg5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - eg5Var.f;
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
                    if (!z || (ye2Var = (ye2) this.P2.k.get(l)) == null) {
                    }
                    g16 I = g16.I(this.c, this.H0, rg5Var);
                    I.l(R.drawable.msg_endcall, wi6.M0(2131749132, null), new Runnable(this) { // from class: fd5
                        public final /* synthetic */ jg5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ye2 ye2Var2 = ye2Var;
                            final jg5 jg5Var = this.b;
                            final byte b5 = 1;
                            jg5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: gd5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            jg5 jg5Var2 = jg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ze2 ze2Var5 = jg5Var.P2;
                                    if (ze2Var5 != null) {
                                        ye2Var2.b = false;
                                        ze2Var5.k.put(l2, ye2Var2);
                                        jg5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: gd5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            jg5 jg5Var2 = jg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                    pk7.u1(jg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ze2 ze2Var6 = jg5Var.P2;
                                    if (ze2Var6 != null) {
                                        ze2Var6.j.remove(l2);
                                        jg5Var.P2.n.remove(l2);
                                        jg5Var.P2.k.remove(l2);
                                        jg5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ye2Var.a());
                    I.b(R.drawable.msg_remove, wi6.M0(2131749143, null), new Runnable(this) { // from class: fd5
                        public final /* synthetic */ jg5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ye2 ye2Var2 = ye2Var;
                            final jg5 jg5Var = this.b;
                            final byte b5 = 1;
                            jg5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() { // from class: gd5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            jg5 jg5Var2 = jg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ze2 ze2Var5 = jg5Var.P2;
                                    if (ze2Var5 != null) {
                                        ye2Var2.b = false;
                                        ze2Var5.k.put(l2, ye2Var2);
                                        jg5Var.z0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() { // from class: gd5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            jg5 jg5Var2 = jg5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jg5Var2.getClass();
                                                        break;
                                                    } else {
                                                        pk7.u1(jg5Var2.a).b4((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                    pk7.u1(jg5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ze2 ze2Var6 = jg5Var.P2;
                                    if (ze2Var6 != null) {
                                        ze2Var6.j.remove(l2);
                                        jg5Var.P2.n.remove(l2);
                                        jg5Var.P2.k.remove(l2);
                                        jg5Var.z0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(p0c.a0(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - eg5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - eg5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void g1(ry0 ry0Var, de deVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.O().getFragmentStack().get(this.X1.O().getFragmentStack().size() - 1);
        if (eVar instanceof zv1) {
            boolean da = ((zv1) eVar).da();
            this.m2 = true;
            this.n2 = true;
            bm.h3(new fh((Object) ry0Var, (Object) editTextBoldCursor, z, (Object) deVar, (byte) 19), da ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (ry0Var != null) {
            ry0Var.s0(true);
        } else if (deVar != null) {
            deVar.l(true);
        }
        if (z) {
            bm.h3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(false);
        }
        pf5 pf5Var = this.A1;
        aad aadVar = pf5Var.w;
        if (aadVar != null) {
            aadVar.b(false);
        }
        pf5Var.G = true;
        this.w1.u();
    }

    public final void j1() {
        s5 = false;
        this.E1.f();
        zd5 zd5Var = this.a4;
        if (zd5Var.getVisibility() == 0) {
            this.d4.G(zd5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(true);
        }
        pf5 pf5Var = this.A1;
        aad aadVar = pf5Var.w;
        if (aadVar != null) {
            aadVar.b(true);
        }
        pf5Var.G = false;
        this.w1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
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
            bm.g(str);
            if (bm.G3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.X1.O().getFragmentStack().size() - 1);
            if (eVar instanceof zv1) {
                z3 = ((zv1) eVar).da();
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
                    str5 = bf2.W(this.O2) ? wi6.a0("VoipChannelInviteText", null, 2131742953, str4) : wi6.a0("VoipGroupInviteText", null, 2131742845, str4);
                }
                jf5 jf5Var = new jf5(this, getContext(), str5, str3, str4, str3);
                this.g2 = jf5Var;
                jf5Var.j2 = new en4((Object) this, (byte) 6);
                jf5Var.setOnDismissListener(new cd5(this, (byte) 2));
                bm.h3(new wc5(this, (byte) 7), !z3 ? 200L : 0L);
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
        jf5 jf5Var2 = new jf5(this, getContext(), str5, str3, str4, str3);
        this.g2 = jf5Var2;
        jf5Var2.j2 = new en4((Object) this, (byte) 6);
        jf5Var2.setOnDismissListener(new cd5(this, (byte) 2));
        bm.h3(new wc5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(p0c.v0(null, p0c.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = p0c.Qg;
                t7Var.O(p0c.v0(null, i, false), false);
                t7Var.O(p0c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(p0c.v0(null, p0c.Ng, false));
            }
            int v0 = p0c.v0(null, p0c.Qg, false);
            v1(this.o3, v0);
            v1(this.p3, v0);
            v1(this.c3, v0);
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.n3, p0c.v0(null, p0c.eh, false));
            v1(this.a3, v0);
            v1(this.b3, v0);
            v1(this.i3, v0);
            v1(this.j3, v0);
            v1(this.k3, v0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void l1() {
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null) {
            return;
        }
        de deVar = new de(3, null, getContext());
        deVar.r(300L);
        TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new mo0((Object) this, (Object) deVar, (Object) tLMethod_phone_exportGroupCallInvite, (byte) 29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad  */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.view.View, mf0] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean[], java.lang.String, k0c, vd] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.lang.String, k0c] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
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
        ?? r13;
        TextView textView;
        int i2;
        String str2;
        String str3;
        ?? r132;
        int i3;
        String str4;
        int i4;
        EditText editText;
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            k5 k5Var = this.j1;
            TLObject Z1 = j > 0 ? pk7.u1(k5Var.a).Z1(Long.valueOf(j)) : pk7.u1(k5Var.a).M0(Long.valueOf(-j));
            byte b = 6;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(Z1, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, Z1, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = p0c.Yg;
                de deVar = alertDialog$Builder.a;
                deVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = p0c.Qg;
                r1c.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
                ?? frameLayout = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout);
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.s(bm.M(12.0f));
                ?? mf0Var = new mf0(getContext());
                mf0Var.setRoundRadius(bm.M(20.0f));
                frameLayout.addView(mf0Var, o6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                ad0Var.o(Z1);
                boolean z2 = Z1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) Z1;
                    mf0Var.g(user, ad0Var);
                    str = moc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) Z1;
                    mf0Var.g(chat, ad0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                xu2.s(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((wi6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(wi6.M0(2131742875, null));
                    nu9.r(null, null, 2131742876, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(wi6.M0(2131742894, null));
                    nu9.r(null, null, 2131742895, new Object[]{str}, textView2);
                } else {
                    textView3.setText(wi6.M0(2131742818, null));
                    if (bf2.W(this.O2)) {
                        nu9.r(null, null, 2131742937, new Object[]{str, str5}, textView2);
                    } else {
                        nu9.r(null, null, 2131742819, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = wi6.a0;
                frameLayout.addView(textView3, o6f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout.addView(textView2, o6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r13 = 0;
                    alertDialog$Builder.j(wi6.M0(2131742784, null), new t64(this, Z1, (byte) 6));
                } else {
                    r13 = 0;
                    r13 = 0;
                    if (z2) {
                        alertDialog$Builder.j(wi6.M0(2131742877, null), new ut0((Object) this, Z1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(wi6.M0(2131752564, r13), r13);
                deVar.k(p0c.v0(r13, p0c.dh, false));
                deVar.show();
                if (i != 2 || (textView = (TextView) deVar.d(-1)) == null) {
                    return;
                }
                r1c.X(textView, p0c.eh, r13);
                return;
            }
            if (i == 6) {
                this.X1.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.X1.u0(new zv1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.P0(this.a);
                e eVar = (e) this.X1.O().getFragmentStack().get(this.X1.O().getFragmentStack().size() - 1);
                if ((eVar instanceof zv1) && ((zv1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.u0(new zv1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(Z1, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                vu5 vu5Var = this.W3;
                if (vu5Var == null || !vu5Var.g()) {
                    TLRPC.User f = znc.h(k5Var.a).f();
                    vu5 vu5Var2 = new vu5(0, true, true);
                    this.W3 = vu5Var2;
                    vu5Var2.I = true;
                    vu5Var2.S = true;
                    vu5Var2.H = true;
                    vu5Var2.K = true;
                    vu5Var2.T = true;
                    vu5Var2.a = this.X1.O().getLastFragment();
                    vu5 vu5Var3 = this.W3;
                    tf5 tf5Var = new tf5(this, j);
                    this.X3 = tf5Var;
                    vu5Var3.b = tf5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    vu5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new wc5(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = dk.a;
                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? wi6.M0(2131743242, null) : wi6.M0(2131751415, null);
                final de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M0;
                deVar2.U = wi6.M0(j > 0 ? 2131742869 : 2131751418, null);
                ?? frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                if (j < 0) {
                    long j2 = -j;
                    if (pk7.u1(i7).N0(j2) == null) {
                        z = 0;
                        pk7.u1(i7).g3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = p0c.Qg;
                        r1c.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? wi6.M0(2131743242, null) : wi6.M0(2131751415, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(p0c.R(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : xw7.d4;
                        qi qiVar = new qi(i9, context, numberTextView);
                        InputFilter[] inputFilterArr = new InputFilter[1];
                        inputFilterArr[z] = qiVar;
                        editText2.setFilters(inputFilterArr);
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(p0c.v0(null, p0c.v6, z));
                        numberTextView.setImportantForAccessibility(2);
                        frameLayout2.addView(numberTextView, o6f.d(20, 20.0f, !wi6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!wi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), !wi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
                        editText2.addTextChangedListener(new ri(i9, numberTextView));
                        bm.X3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(frameLayout2);
                        final fg fgVar = new fg(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(wi6.M0(2131745536, null), fgVar);
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                        deVar2.O = new rf(editText2, 1 == true ? 1 : 0);
                        frameLayout2.addView(editText2, o6f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        bm.I3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    de deVar3 = deVar2;
                                    if (deVar3.isShowing()) {
                                        fgVar.u(deVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        deVar2.k(p0c.v0(null, p0c.dh, false));
                        deVar2.show();
                        deVar2.p(p0c.v0(null, i8, false));
                        return;
                    }
                }
                z = 0;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = p0c.Qg;
                r1c.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? wi6.M0(2131743242, null) : wi6.M0(2131751415, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(p0c.R(context));
                editText22.setMaxLines(4);
                editText22.setRawInputType(147457);
                editText22.setImeOptions(6);
                if (j <= 0) {
                }
                qi qiVar2 = new qi(i9, context, numberTextView2);
                InputFilter[] inputFilterArr2 = new InputFilter[1];
                inputFilterArr2[z] = qiVar2;
                editText22.setFilters(inputFilterArr2);
                numberTextView2.setCenterAlign(true);
                numberTextView2.setTextSize(15);
                numberTextView2.setTextColor(p0c.v0(null, p0c.v6, z));
                numberTextView2.setImportantForAccessibility(2);
                frameLayout2.addView(numberTextView2, o6f.d(20, 20.0f, !wi6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!wi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), !wi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
                editText22.addTextChangedListener(new ri(i9, numberTextView2));
                bm.X3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(frameLayout2);
                final fg fgVar2 = new fg(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(wi6.M0(2131745536, null), fgVar2);
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                deVar2.O = new rf(editText22, 1 == true ? 1 : 0);
                frameLayout2.addView(editText22, o6f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                bm.I3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            de deVar3 = deVar2;
                            if (deVar3.isShowing()) {
                                fgVar2.u(deVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                deVar2.k(p0c.v0(null, p0c.dh, false));
                deVar2.show();
                deVar2.p(p0c.v0(null, i82, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(Z1, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, Z1, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(Z1, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(Z1, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, bf2.H(groupCallParticipant));
                Y0().k(0L, i == i2 ? 31 : 36, Z1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = dk.a;
            if (qi3.D(j)) {
                TLRPC.User Z12 = pk7.u1(i10).Z1(Long.valueOf(j));
                str2 = Z12.first_name;
                str3 = Z12.last_name;
            } else {
                str2 = pk7.u1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742888;
                r132 = 0;
            } else {
                r132 = 0;
                i3 = 2131742887;
            }
            String M02 = wi6.M0(i3, r132);
            de deVar3 = alertDialog$Builder3.a;
            deVar3.S = M02;
            ?? i11 = nu9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = p0c.Qg;
            r1c.X(editText3, i12, r132);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(wi6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750645;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742886;
            }
            editText3.setHint(wi6.M0(i4, str4));
            editText3.setBackground(p0c.R(context2));
            editText3.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                r1c.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(wi6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(wi6.M0(2131748701, null));
                editText.setBackground(p0c.R(context2));
                editText.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            } else {
                editText = null;
            }
            bm.I3(editText3);
            i11.addView(editText3, o6f.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, o6f.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(i11);
            EditText editText4 = editText;
            ag agVar = new ag(editText3, j, i10, editText4);
            alertDialog$Builder3.j(wi6.M0(2131745536, null), agVar);
            alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
            byte b3 = 0;
            deVar3.O = new bg(editText3, editText4, b3);
            deVar3.k(p0c.v0(null, p0c.dh, false));
            deVar3.show();
            deVar3.p(p0c.v0(null, i12, false));
            cg cgVar = new cg(deVar3, agVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(cgVar);
            } else {
                editText3.setOnEditorActionListener(cgVar);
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
    public final void o1(boolean z, xi5 xi5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        jh5 jh5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        jh5 jh5Var2;
        jh5 jh5Var3;
        float paddingLeft = this.b.getPaddingLeft() + bm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + bm.M(14.0f);
        boolean z3 = this.M4;
        fe5 fe5Var = this.h1;
        rf5 rf5Var = this.F1;
        if (z3) {
            f2 = (rf5Var.getX() + (xi5Var.getX() + xi5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (rf5Var.getY() + (xi5Var.getY() + xi5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = xi5Var.getAvatarImageView().getMeasuredHeight() / rf5Var.getMeasuredWidth();
            i = (int) ((xi5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (fe5Var.E0.k(fe5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            qg5 qg5Var = this.J4;
            de5 de5Var = this.P3;
            if (qg5Var == null || !z2) {
                og5 og5Var = this.L4;
                if (og5Var != null) {
                    jh5 jh5Var4 = this.K4;
                    zd5 zd5Var = this.a4;
                    if (jh5Var4 == null) {
                        float x = (de5Var.getX() + (zd5Var.getX() + (this.L4.getX() + og5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (de5Var.getY() + (zd5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / rf5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (jh5Var = this.K4) != null) {
                            jh5Var.invalidate();
                            de5Var.invalidate();
                            jh5 jh5Var5 = this.K4;
                            jh5Var5.h = false;
                            jh5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (de5Var.getX() + (zd5Var.getX() + og5Var.getX())) - paddingLeft;
                        f = (de5Var.getY() + (zd5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    jh5Var.invalidate();
                    de5Var.invalidate();
                    jh5 jh5Var52 = this.K4;
                    jh5Var52.h = false;
                    jh5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (rf5Var.getX() + qg5Var.getX()) - paddingLeft;
                f = ((rf5Var.getY() + this.J4.getY()) + bm.M(2.0f)) - paddingTop;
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
        ee5 ee5Var = this.p4;
        if (z) {
            he5 he5Var = this.o4;
            he5Var.setScaleX(f7);
            he5Var.setScaleY(f7);
            he5Var.setTranslationX(f2);
            he5Var.setTranslationY(f6);
            ee5Var.setAlpha(0.0f);
        }
        fe5Var.N(i2, i2);
        if (this.V3) {
            je5 je5Var = this.Q3;
            if (z) {
                je5Var.setAlpha(0.0f);
            }
            vu8.t(je5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        vu8.t(ee5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (jh5Var3 = this.K4) != null) {
            jh5Var3.h = false;
            jh5Var3.j(true);
            if (fe5Var.E0.k(fe5Var.getCurrentItem()) != 0) {
                fh5 fh5Var = this.K4.a;
                fh5Var.F = false;
                c = 0;
                fh5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zc5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jg5 jg5Var = jg5.this;
                        jg5Var.S3 = floatValue;
                        jg5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        he5 he5Var2 = jg5Var.o4;
                        he5Var2.setScaleX(f8);
                        he5Var2.setScaleY(f8);
                        he5Var2.setTranslationX((1.0f - jg5Var.S3) * f2);
                        he5Var2.setTranslationY((1.0f - jg5Var.S3) * f6);
                        if (!jg5Var.V3) {
                            jg5Var.H4.setAlpha((int) (jg5Var.S3 * 100.0f));
                        }
                        jh5 jh5Var6 = jg5Var.K4;
                        if (jh5Var6 != null) {
                            jh5Var6.a.setRoundCorners((1.0f - jg5Var.S3) * bm.M(8.0f));
                        }
                        he5Var2.invalidate();
                        jg5Var.b.invalidate();
                        fe5 fe5Var2 = jg5Var.h1;
                        int i3 = (int) ((1.0f - jg5Var.S3) * i2);
                        fe5Var2.N(i3, i3);
                    }
                });
                this.O4 = xw7.f(this.j1.a).p(new int[]{xw7.d0, xw7.a2, xw7.C}, this.O4, true);
                jh5Var2 = this.J4 != null ? this.K4 : null;
                if (jh5Var2 != null) {
                    jh5Var2.f = true;
                }
                ofFloat.addListener(new nx((Object) this, (Object) jh5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(a73.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(a73.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    fh5 fh5Var2 = this.K4.a;
                    if (fh5Var2.F) {
                        fh5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zc5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg5 jg5Var = jg5.this;
                jg5Var.S3 = floatValue;
                jg5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                he5 he5Var2 = jg5Var.o4;
                he5Var2.setScaleX(f8);
                he5Var2.setScaleY(f8);
                he5Var2.setTranslationX((1.0f - jg5Var.S3) * f2);
                he5Var2.setTranslationY((1.0f - jg5Var.S3) * f6);
                if (!jg5Var.V3) {
                    jg5Var.H4.setAlpha((int) (jg5Var.S3 * 100.0f));
                }
                jh5 jh5Var6 = jg5Var.K4;
                if (jh5Var6 != null) {
                    jh5Var6.a.setRoundCorners((1.0f - jg5Var.S3) * bm.M(8.0f));
                }
                he5Var2.invalidate();
                jg5Var.b.invalidate();
                fe5 fe5Var2 = jg5Var.h1;
                int i3 = (int) ((1.0f - jg5Var.S3) * i2);
                fe5Var2.N(i3, i3);
            }
        });
        this.O4 = xw7.f(this.j1.a).p(new int[]{xw7.d0, xw7.a2, xw7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (jh5Var2 != null) {
        }
        ofFloat.addListener(new nx((Object) this, (Object) jh5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(a73.f);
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
        rf5 rf5Var = this.F1;
        if (rf5Var.getVisibility() == 0) {
            bm.Z3(rf5Var);
        }
        zd5 zd5Var = this.a4;
        if (zd5Var.getVisibility() == 0) {
            bm.Z3(zd5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((jh5) arrayList.get(i)).j(true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        ze5 ze5Var = this.p2;
        if (ze5Var != null) {
            ze5Var.a(false, false);
            return;
        }
        if (this.U3) {
            P0(true);
        } else if (this.P3.b) {
            R0(null);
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
            ((jh5) arrayList.get(i)).j(true);
        }
        ze5 ze5Var = this.p2;
        if (ze5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        ze5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // ry0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.add(this.j4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.I3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null || (h = ze2Var.h(ze2Var.a)) == null) {
            return;
        }
        ze2 ze2Var2 = this.P2;
        long j = ze2Var2.b.id;
        TLRPC.Peer peer = ze2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? qi3.n(peer) : znc.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.J3 = f;
        de5 de5Var = this.P3;
        float max = Math.max(f, de5Var == null ? 0.0f : de5Var.c);
        int i = p0c.Sg;
        int v0 = p0c.v0(null, i, false);
        int i2 = p0c.Pg;
        int U0 = bm.U0(f, 1.0f, v0, p0c.v0(null, i2, false));
        this.K3 = U0;
        this.C1.setBackgroundColor(U0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.U0(max, 1.0f, p0c.v0(null, i, false), p0c.v0(null, i2, false));
        int U02 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, p0c.ch, false));
        xf5 xf5Var = this.e2;
        if (xf5Var != null) {
            xf5Var.j = U02;
            wb wbVar = xf5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(U02);
        this.t1.setColor(U02);
        this.u1.invalidate();
        rf5 rf5Var = this.F1;
        rf5Var.setGlowColor(U02);
        byte b = this.v3;
        if (b == 3 || d1(b)) {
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
        int U03 = bm.U0(f, 1.0f, p0c.v0(null, p0c.mh, false), p0c.v0(null, p0c.nh, false));
        this.p1.a(U03, U03);
        int U04 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Ug, false), p0c.v0(null, p0c.Xg, false));
        int U05 = bm.U0(f, 1.0f, p0c.v0(null, p0c.Vg, false), p0c.v0(null, p0c.ah, false));
        int u0 = p0c.u0(p0c.xi, this.H0);
        int childCount = rf5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = rf5Var.getChildAt(i4);
            if (childAt instanceof ri5) {
                ri5 ri5Var = (ri5) childAt;
                if (c1()) {
                    ri5Var.a(u0, u0);
                } else {
                    ri5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof xi5;
                bf5 bf5Var = this.D1;
                if (z) {
                    ((xi5) childAt).f(bf5Var.getTag() != null ? p0c.ah : p0c.Vg, U05);
                } else if (childAt instanceof rg5) {
                    ((rg5) childAt).a(bf5Var.getTag() != null ? p0c.ah : p0c.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        rf5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var = this.P2;
        togglegroupcallsettings.call = ze2Var.h(ze2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        wr3 wr3Var = Utilities.d;
        Objects.requireNonNull(wr3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(wr3Var, b), new ed5(this, b));
    }

    public final void s1(float f) {
        rf5 rf5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        cj9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var == null || (rf5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(fc7.F1(this.q2))) == null) {
            return;
        }
        de5 de5Var = this.P3;
        if (de5Var.b) {
            int i = 0;
            while (true) {
                zd5 zd5Var = this.a4;
                if (i >= zd5Var.getChildCount()) {
                    break;
                }
                og5 og5Var = (og5) zd5Var.getChildAt(i);
                if (fc7.F1(og5Var.getParticipant().peer) == fc7.F1(groupCallParticipant.peer)) {
                    og5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (N = rf5Var.N(indexOf + this.E1.d)) != null) {
                View view = N.a;
                if (view instanceof xi5) {
                    ((xi5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        de5Var.i(groupCallParticipant, f * 15.0f);
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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

    public final void u1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - bm.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        de5 de5Var = this.P3;
        xd5 xd5Var = this.U2;
        ud5 ud5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - bm.M(14.0f))));
            i = (int) (bm.M(bm.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float i2 = xr1.i(min, 0.1f, 1.2f, 1.0f);
            ud5Var.setScaleX(Math.max(0.9f, i2));
            ud5Var.setScaleY(Math.max(0.9f, i2));
            float f3 = 1.0f - (min * 1.2f);
            ud5Var.setAlpha((1.0f - de5Var.c) * Math.max(0.0f, f3));
            xd5Var.setScaleX(Math.max(0.9f, i2));
            xd5Var.setScaleY(Math.max(0.9f, i2));
            xd5Var.setAlpha((1.0f - de5Var.c) * Math.max(0.0f, f3));
        } else {
            ud5Var.setScaleX(1.0f);
            ud5Var.setScaleY(1.0f);
            ud5Var.setAlpha(1.0f - de5Var.c);
            xd5Var.setScaleX(1.0f);
            xd5Var.setScaleY(1.0f);
            xd5Var.setAlpha(1.0f - de5Var.c);
            if (this.J3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        we5 we5Var = this.G1;
        if (we5Var != null) {
            we5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        K1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (bf2.w(2, r35.O2) != false) goto L183;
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
        xi5 xi5Var;
        hg5 hg5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        gu5 m;
        gu5 m2;
        boolean z2;
        tf5 tf5Var;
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
                P0(true);
                return false;
            }
            mf5 mf5Var = this.Q4;
            if (mf5Var != null) {
                mf5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            N0();
            if (view instanceof qg5) {
                qg5 qg5Var = (qg5) view;
                if (qg5Var.getParticipant() != this.P2.z) {
                    xi5Var = new xi5(qg5Var.getContext());
                    xi5Var.e(this.j1, qg5Var.getParticipant().a, this.P2, fc7.F1(this.q2), null, false);
                    om omVar = xi5Var.s;
                    if (omVar != null) {
                        omVar.f();
                    }
                    this.M4 = false;
                    this.J4 = qg5Var;
                    this.K4 = qg5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(xi5Var, o6f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (xi5Var != null) {
                        boolean z4 = (q5 || r5 || bm.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = xi5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new wq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new xc5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            lf5 lf5Var = new lf5(getContext(), linearLayout, linearLayout2);
                            lf5Var.setMinimumWidth(bm.M(240.0f));
                            lf5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = bm.U0(this.J3, 1.0f, p0c.v0(null, p0c.Tg, false), p0c.v0(null, p0c.ch, false));
                            if (linearLayout2 == null || xi5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                hg5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                lf5Var.addView(linearLayout2, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                hg5Var = new hg5(this, getContext(), participant);
                                linearLayout2.addView(hg5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(bm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            lf5Var.addView(linearLayout, o6f.k(0.0f, hg5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            jd jdVar = new jd(getContext(), lf5Var);
                            jdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jdVar, o6f.c(-2.0f, -2));
                            long F1 = fc7.F1(participant.peer);
                            hg5 hg5Var2 = hg5Var;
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
                            } else if (bf2.T(this.O2)) {
                                pk7 u1 = pk7.u1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                kp6 kp6Var = (kp6) u1.s1.f(V0());
                                TLRPC.ChannelParticipant channelParticipant = kp6Var == null ? null : (TLRPC.ChannelParticipant) kp6Var.f(j2);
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
                                TLRPC.ChatFull N0 = pk7.u1(k5Var.a).N0(V0());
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
                            if (xi5Var.c()) {
                                if (c1() && xi5Var.L) {
                                    str = null;
                                    o40.t(null, 2131742867, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(wi6.M0(xi5Var.b.getImageReceiver().D() ? 2131742978 : 2131742715, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (F1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742980;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742890;
                                    }
                                    arrayList.add(wi6.M0(i4, str3));
                                } else {
                                    arrayList.add(wi6.M0(TextUtils.isEmpty(str4) ? 2131742979 : 2131742889, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (F1 > 0) {
                                    i3 = 2131742888;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742887;
                                }
                                arrayList.add(wi6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (C0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        o40.u(null, 2131742791, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    o40.u(null, 2131742832, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(wi6.M0(2131742873, null));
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
                                    if (j3 != 0 && !bf2.m0(this.a, j3)) {
                                        o40.t(null, 2131742826, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            ze2 ze2Var = this.P2;
                                            if (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator) {
                                                o40.t(null, 2131742784, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                o40.t(null, 2131742824, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    o40.u(null, 2131742791, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    o40.u(null, 2131742831, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !bf2.m0(this.a, j4)) {
                                        o40.u(null, 2131742826, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                o40.u(null, 2131742825, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = p0c.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(p0c.v0(null, i8, false), p0c.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = p0c.eh;
                                    c8Var.d(p0c.v0(null, i9, false), p0c.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(p0c.v0(r52, p0c.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new dg((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            jdVar.addView(lf5Var, o6f.x(-2, -2, 51));
                            rf5 rf5Var = this.F1;
                            rf5Var.I0();
                            this.N1.X = false;
                            this.I4 = xi5Var;
                            xi5Var.setAboutVisible(true);
                            this.b.invalidate();
                            rf5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (F1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User Z1 = pk7.u1(i10).Z1(Long.valueOf(F1));
                                m = gu5.m(i11, 0, Z1);
                                m2 = gu5.m(i11, 1, Z1);
                                j = F1;
                                if (pk7.u1(this.a).a2(j) == null) {
                                    pk7.u1(this.a).q3(0, Z1, false);
                                }
                            } else {
                                j = F1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = pk7.u1(i12).M0(Long.valueOf(-j));
                                m = gu5.m(i13, 0, M0);
                                m2 = gu5.m(i13, 1, M0);
                            }
                            jh5 jh5Var = this.K4;
                            boolean z7 = jh5Var != null && jh5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    mf0 avatarImageView = this.I4.getAvatarImageView();
                                    fe5 fe5Var = this.h1;
                                    fe5Var.setParentAvatarImage(avatarImageView);
                                    fe5Var.setHasActiveVideo(z7);
                                    fe5Var.M(j, true);
                                    fe5Var.setCreateThumbFromParent(true);
                                    fe5Var.H(null, m, m2, true);
                                    jh5 jh5Var2 = this.K4;
                                    if (jh5Var2 != null) {
                                        jh5Var2.h = true;
                                        jh5Var2.j(true);
                                    }
                                    if (fc7.F1(this.q2) == j && this.W3 != null && (tf5Var = this.X3) != null && (fileLocation = tf5Var.c) != null) {
                                        fe5Var.A(tf5Var.d, gu5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, o6f.c(-2.0f, -2));
                                this.V3 = true;
                                je5 je5Var = this.Q3;
                                if (je5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - bm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -bm.m);
                                    this.X1.O().getView().draw(canvas);
                                    canvas.drawColor(fp2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -bm.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / xw7.J2));
                                    je5Var.setBackground(new BitmapDrawable(createBitmap));
                                    je5Var.setAlpha(0.0f);
                                    je5Var.setVisibility(0);
                                    je5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (hg5Var2 != null) {
                                    hg5Var2.invalidate();
                                }
                                o1(z8, xi5Var);
                                og5 og5Var = this.L4;
                                if (og5Var != null) {
                                    og5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            mf5 mf5Var2 = new mf5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = mf5Var2;
                            mf5Var2.e = true;
                            mf5Var2.c = (short) 220;
                            mf5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            og5 og5Var2 = this.L4;
                            if (og5Var2 != null) {
                                boolean z9 = q5;
                                de5 de5Var = this.P3;
                                zd5 zd5Var = this.a4;
                                if (z9) {
                                    x = bm.M(32.0f) + (((int) (de5Var.getX() + (zd5Var.getX() + og5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (de5Var.getY() + (zd5Var.getY() + this.L4.getY()))) - bm.M(6.0f);
                                } else {
                                    int x2 = ((int) (de5Var.getX() + (zd5Var.getX() + og5Var2.getX()))) - bm.M(14.0f);
                                    y = (int) ((de5Var.getY() + (zd5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((rf5Var.getX() + rf5Var.getMeasuredWidth()) + bm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = xi5Var.getY() + rf5Var.getY();
                                    measuredHeight = xi5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + rf5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) rf5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(rf5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, to.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof og5) {
                    og5 og5Var3 = (og5) view;
                    if (og5Var3.getParticipant() != this.P2.z.a) {
                        xi5Var = new xi5(og5Var3.getContext());
                        xi5Var.e(this.j1, og5Var3.getParticipant(), this.P2, fc7.F1(this.q2), null, false);
                        om omVar2 = xi5Var.s;
                        if (omVar2 != null) {
                            omVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = og5Var3;
                        jh5 renderer = og5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(xi5Var, o6f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    xi5Var = (xi5) view;
                    this.M4 = true;
                }
                if (xi5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.b2 == null) {
            jn5 jn5Var = new jn5(8, null, getContext(), true);
            this.b2 = jn5Var;
            jn5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, o6f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            jn5 jn5Var2 = this.b2;
            if (W) {
                jn5Var2.setText(wi6.M0(2131742938, null));
            } else {
                jn5Var2.setText(wi6.M0(2131742820, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-bm.m);
        this.b2.c(view);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.k5.e;
            qd5 qd5Var = this.k1;
            qd5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            qd5Var.invalidate();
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
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final void y1() {
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var2 = this.P2;
        togglegroupcallsettings.call = ze2Var2.h(ze2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        wr3 wr3Var = Utilities.d;
        Objects.requireNonNull(wr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(wr3Var, (byte) 0), new ed5(this, (byte) 1));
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
    public final void z0(boolean z) {
        rf5 rf5Var;
        eg5 eg5Var;
        de5 de5Var;
        rf5 rf5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        rf5 rf5Var3;
        de5 de5Var2;
        boolean z3;
        zd5 zd5Var;
        ?? r0;
        ?? r8;
        ze2 ze2Var;
        boolean z4;
        af2 af2Var;
        af2 af2Var2;
        cj9 J;
        pr4 pr4Var;
        jg5 jg5Var = this;
        eg5 eg5Var2 = jg5Var.E1;
        de5 de5Var3 = jg5Var.P3;
        if (de5Var3 == null || (rf5Var = jg5Var.F1) == null || jg5Var.P2 == null || jg5Var.h2) {
            return;
        }
        if (de5Var3.b) {
            de5Var3.setVisibleParticipant(true);
        }
        long F1 = fc7.F1(jg5Var.P2.J);
        if (F1 != fc7.F1(jg5Var.q2) && jg5Var.P2.d.f(F1) != null) {
            jg5Var.q2 = jg5Var.P2.J;
        }
        int childCount = rf5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = rf5Var.getChildAt(i8);
            cj9 J2 = rf5Var.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = jg5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(jg5Var.P2.f);
        } else if (de5Var3.b) {
            arrayList3.addAll(jg5Var.P2.f);
            af2 af2Var3 = de5Var3.e;
            if (af2Var3 != null) {
                arrayList3.remove(af2Var3);
            }
        }
        if (rf5Var.getItemAnimator() != null && !z) {
            rf5Var.setItemAnimator(null);
        } else if (rf5Var.getItemAnimator() == null && z) {
            rf5Var.setItemAnimator(jg5Var.M1);
        }
        try {
            pr4Var = new pr4((Object) eg5Var2, (byte) 6);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    eg5Var = eg5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                eg5Var = eg5Var2;
                rf5Var2 = rf5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                de5Var = de5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            eg5Var = eg5Var2;
            de5Var = de5Var3;
            rf5Var2 = rf5Var;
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
                        de5Var = de5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        de5Var = de5Var3;
                    }
                    try {
                        rf5Var2 = rf5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        jg5Var = this;
                                        eg5Var = eg5Var2;
                                        try {
                                            jg5Var.t1(eg5Var2.L, eg5Var2.x, eg5Var2.d, eg5Var2.e, eg5Var2.f, eg5Var2.h, eg5Var2.n, eg5Var2.r, eg5Var2.s, eg5Var2.w, eg5Var2.H, eg5Var2.I, eg5Var2.J, eg5Var2.K, eg5Var2.y, eg5Var2.E);
                                            eg5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        jg5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        eg5Var = eg5Var2;
                                        zf4.g(e, z2);
                                        eg5Var.f();
                                        ArrayList arrayList4 = jg5Var.P2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = jg5Var.t2;
                                        arrayList5.clear();
                                        arrayList5.addAll(jg5Var.P2.g);
                                        ArrayList arrayList6 = jg5Var.u2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = jg5Var.v2;
                                        arrayList7.clear();
                                        arrayList7.addAll(jg5Var.P2.j);
                                        ArrayList arrayList8 = jg5Var.w2;
                                        arrayList8.clear();
                                        arrayList8.addAll(jg5Var.P2.m);
                                        ArrayList arrayList9 = jg5Var.x2;
                                        arrayList9.clear();
                                        arrayList9.addAll(jg5Var.P2.l);
                                        eg5 eg5Var3 = eg5Var;
                                        jg5Var.y2 = eg5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            rf5Var3 = rf5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            rf5Var2 = rf5Var3;
                                        }
                                        boolean c = de5Var.c();
                                        de5Var2 = de5Var;
                                        if (de5Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            pg5 pg5Var = jg5Var.d4;
                                            zd5Var = jg5Var.a4;
                                            pg5Var.G(zd5Var, z2);
                                            if (zd5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (rf5Var3.getVisibility() == 0) {
                                            }
                                            r0 = jg5Var.O3;
                                            r0.clear();
                                            r0.addAll(jg5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            ze2Var = jg5Var.P2;
                                            if (ze2Var != null) {
                                            }
                                            ze2 ze2Var2 = jg5Var.P2;
                                            if (ze2Var2 != null) {
                                            }
                                            jg5Var.n5.a(z4, z);
                                            if (z4 == jg5Var.u4) {
                                            }
                                        }
                                        z3 = false;
                                        pg5 pg5Var2 = jg5Var.d4;
                                        zd5Var = jg5Var.a4;
                                        pg5Var2.G(zd5Var, z2);
                                        if (zd5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (rf5Var3.getVisibility() == 0) {
                                        }
                                        r0 = jg5Var.O3;
                                        r0.clear();
                                        r0.addAll(jg5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        ze2Var = jg5Var.P2;
                                        if (ze2Var != null) {
                                        }
                                        ze2 ze2Var22 = jg5Var.P2;
                                        if (ze2Var22 != null) {
                                        }
                                        jg5Var.n5.a(z4, z);
                                        if (z4 == jg5Var.u4) {
                                        }
                                    }
                                    try {
                                        kw7.a(jg5Var.h5, true).b(pr4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        zf4.g(e, z2);
                                        eg5Var.f();
                                        ArrayList arrayList42 = jg5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = jg5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(jg5Var.P2.g);
                                        ArrayList arrayList62 = jg5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = jg5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(jg5Var.P2.j);
                                        ArrayList arrayList82 = jg5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(jg5Var.P2.m);
                                        ArrayList arrayList92 = jg5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(jg5Var.P2.l);
                                        eg5 eg5Var32 = eg5Var;
                                        jg5Var.y2 = eg5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            rf5Var3 = rf5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            rf5Var2 = rf5Var3;
                                        }
                                        boolean c2 = de5Var.c();
                                        de5Var2 = de5Var;
                                        if (de5Var2.b) {
                                        }
                                        z3 = false;
                                        pg5 pg5Var22 = jg5Var.d4;
                                        zd5Var = jg5Var.a4;
                                        pg5Var22.G(zd5Var, z2);
                                        if (zd5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (rf5Var3.getVisibility() == 0) {
                                        }
                                        r0 = jg5Var.O3;
                                        r0.clear();
                                        r0.addAll(jg5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        ze2Var = jg5Var.P2;
                                        if (ze2Var != null) {
                                        }
                                        ze2 ze2Var222 = jg5Var.P2;
                                        if (ze2Var222 != null) {
                                        }
                                        jg5Var.n5.a(z4, z);
                                        if (z4 == jg5Var.u4) {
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
                            eg5Var = eg5Var2;
                            zf4.g(e, z2);
                            eg5Var.f();
                            ArrayList arrayList422 = jg5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = jg5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(jg5Var.P2.g);
                            ArrayList arrayList622 = jg5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = jg5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(jg5Var.P2.j);
                            ArrayList arrayList822 = jg5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(jg5Var.P2.m);
                            ArrayList arrayList922 = jg5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(jg5Var.P2.l);
                            eg5 eg5Var322 = eg5Var;
                            jg5Var.y2 = eg5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                rf5Var3 = rf5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                rf5Var2 = rf5Var3;
                            }
                            boolean c22 = de5Var.c();
                            de5Var2 = de5Var;
                            if (de5Var2.b) {
                            }
                            z3 = false;
                            pg5 pg5Var222 = jg5Var.d4;
                            zd5Var = jg5Var.a4;
                            pg5Var222.G(zd5Var, z2);
                            if (zd5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (rf5Var3.getVisibility() == 0) {
                            }
                            r0 = jg5Var.O3;
                            r0.clear();
                            r0.addAll(jg5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            ze2Var = jg5Var.P2;
                            if (ze2Var != null) {
                            }
                            ze2 ze2Var2222 = jg5Var.P2;
                            if (ze2Var2222 != null) {
                            }
                            jg5Var.n5.a(z4, z);
                            if (z4 == jg5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        rf5Var2 = rf5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        eg5Var = eg5Var2;
                        zf4.g(e, z2);
                        eg5Var.f();
                        ArrayList arrayList4222 = jg5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = jg5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(jg5Var.P2.g);
                        ArrayList arrayList6222 = jg5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = jg5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(jg5Var.P2.j);
                        ArrayList arrayList8222 = jg5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(jg5Var.P2.m);
                        ArrayList arrayList9222 = jg5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(jg5Var.P2.l);
                        eg5 eg5Var3222 = eg5Var;
                        jg5Var.y2 = eg5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            rf5Var3 = rf5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            rf5Var2 = rf5Var3;
                        }
                        boolean c222 = de5Var.c();
                        de5Var2 = de5Var;
                        if (de5Var2.b) {
                        }
                        z3 = false;
                        pg5 pg5Var2222 = jg5Var.d4;
                        zd5Var = jg5Var.a4;
                        pg5Var2222.G(zd5Var, z2);
                        if (zd5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (rf5Var3.getVisibility() == 0) {
                        }
                        r0 = jg5Var.O3;
                        r0.clear();
                        r0.addAll(jg5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        ze2Var = jg5Var.P2;
                        if (ze2Var != null) {
                        }
                        ze2 ze2Var22222 = jg5Var.P2;
                        if (ze2Var22222 != null) {
                        }
                        jg5Var.n5.a(z4, z);
                        if (z4 == jg5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    de5Var = de5Var3;
                    rf5Var2 = rf5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                eg5Var = eg5Var2;
                arrayList = arrayList3;
                i2 = i7;
                de5Var = de5Var3;
                rf5Var2 = rf5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            eg5Var = eg5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            de5Var = de5Var3;
            rf5Var2 = rf5Var;
            zf4.g(e, z2);
            eg5Var.f();
            ArrayList arrayList42222 = jg5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = jg5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(jg5Var.P2.g);
            ArrayList arrayList62222 = jg5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = jg5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(jg5Var.P2.j);
            ArrayList arrayList82222 = jg5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(jg5Var.P2.m);
            ArrayList arrayList92222 = jg5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(jg5Var.P2.l);
            eg5 eg5Var32222 = eg5Var;
            jg5Var.y2 = eg5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                rf5Var3 = rf5Var2;
                if (i5 < i4) {
                }
                i5++;
                rf5Var2 = rf5Var3;
            }
            boolean c2222 = de5Var.c();
            de5Var2 = de5Var;
            if (de5Var2.b) {
            }
            z3 = false;
            pg5 pg5Var22222 = jg5Var.d4;
            zd5Var = jg5Var.a4;
            pg5Var22222.G(zd5Var, z2);
            if (zd5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (rf5Var3.getVisibility() == 0) {
            }
            r0 = jg5Var.O3;
            r0.clear();
            r0.addAll(jg5Var.N3);
            while (r8 < r0.size()) {
            }
            ze2Var = jg5Var.P2;
            if (ze2Var != null) {
            }
            ze2 ze2Var222222 = jg5Var.P2;
            if (ze2Var222222 != null) {
            }
            jg5Var.n5.a(z4, z);
            if (z4 == jg5Var.u4) {
            }
        }
        ArrayList arrayList422222 = jg5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            jg5Var.N1.g1(i2, view.getTop() - rf5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = jg5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(jg5Var.P2.g);
        ArrayList arrayList622222 = jg5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = jg5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(jg5Var.P2.j);
        ArrayList arrayList822222 = jg5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(jg5Var.P2.m);
        ArrayList arrayList922222 = jg5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(jg5Var.P2.l);
        eg5 eg5Var322222 = eg5Var;
        jg5Var.y2 = eg5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            rf5Var3 = rf5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = rf5Var3.getChildAt(i5);
            if (((childAt2 instanceof xi5) || (childAt2 instanceof rg5)) && (J = rf5Var3.J(childAt2)) != null) {
                if (childAt2 instanceof xi5) {
                    ((xi5) childAt2).setDrawDivider(J.b() != eg5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((rg5) childAt2).setDrawDivider(J.b() != eg5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            rf5Var2 = rf5Var3;
        }
        boolean c22222 = de5Var.c();
        de5Var2 = de5Var;
        if (de5Var2.b && (af2Var2 = de5Var2.e) != null && !ze2.E(af2Var2.a, af2Var2.b, jg5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                jg5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                jg5Var.R0((af2) arrayList2.get(0));
            }
            pg5 pg5Var222222 = jg5Var.d4;
            zd5Var = jg5Var.a4;
            pg5Var222222.G(zd5Var, z2);
            if (zd5Var.getVisibility() == 0) {
                bm.Z3(zd5Var);
            }
            if (r5) {
                jg5Var.c4.I(jg5Var.b4, z2);
            }
            if (rf5Var3.getVisibility() == 0) {
                bm.Z3(rf5Var3);
            }
            r0 = jg5Var.O3;
            r0.clear();
            r0.addAll(jg5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((jh5) r0.get(r8)).j(z2);
            }
            ze2Var = jg5Var.P2;
            if (ze2Var != null && de5Var2.b && (af2Var = de5Var2.e) != null) {
                ze2Var.d.f(fc7.F1(af2Var.a.peer));
            }
            ze2 ze2Var2222222 = jg5Var.P2;
            z4 = (ze2Var2222222 != null || ze2Var2222222.f.isEmpty()) ? z3 : z2;
            jg5Var.n5.a(z4, z);
            if (z4 == jg5Var.u4) {
                jg5Var.u4 = z4;
                if (r5) {
                    jg5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        pg5 pg5Var2222222 = jg5Var.d4;
        zd5Var = jg5Var.a4;
        pg5Var2222222.G(zd5Var, z2);
        if (zd5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (rf5Var3.getVisibility() == 0) {
        }
        r0 = jg5Var.O3;
        r0.clear();
        r0.addAll(jg5Var.N3);
        while (r8 < r0.size()) {
        }
        ze2Var = jg5Var.P2;
        if (ze2Var != null) {
            ze2Var.d.f(fc7.F1(af2Var.a.peer));
        }
        ze2 ze2Var22222222 = jg5Var.P2;
        if (ze2Var22222222 != null) {
        }
        jg5Var.n5.a(z4, z);
        if (z4 == jg5Var.u4) {
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ze2 ze2Var = this.P2;
        f0d f0dVar = this.q1;
        f0d f0dVar2 = this.m1;
        f0d f0dVar3 = this.o1;
        f0d f0dVar4 = this.l1;
        f0d f0dVar5 = this.n1;
        f0d f0dVar6 = this.p1;
        f0d f0dVar7 = this.r1;
        qd5 qd5Var = this.k1;
        boolean z7 = false;
        if (ze2Var == null || ze2Var.k()) {
            qd5Var.c(f0dVar7, this.K2 > 0.1f, z);
            qd5Var.c(f0dVar6, this.K2 > 0.1f, z);
            qd5Var.c(f0dVar3, this.K2 > 0.1f, z);
            qd5Var.c(f0dVar5, false, z);
            qd5Var.c(f0dVar4, false, z);
            qd5Var.c(f0dVar2, false, z);
            qd5Var.c(f0dVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(fc7.F1(this.q2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || C0()) ? false : true;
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
        qd5Var.c(f0dVar7, true, z);
        qd5Var.c(f0dVar6, true, z);
        qd5Var.c(f0dVar5, z4, z);
        qd5Var.c(f0dVar4, z7, z);
        qd5Var.c(f0dVar3, z3, z);
        qd5Var.c(f0dVar2, z5, z);
        qd5Var.c(f0dVar, z2, z);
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

    @Override // nb4
    public final void o0(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

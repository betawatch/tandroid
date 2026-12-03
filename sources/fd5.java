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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fd5 extends ly0 implements as7, VoIPService.StateListener, ta4 {
    public static fd5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final lc5 A1;
    public final l79 A2;
    public float A3;
    public boolean A4;
    public final vn B1;
    public boolean B2;
    public ed5 B3;
    public boolean B4;
    public final ta5 C1;
    public final el0 C2;
    public ed5 C3;
    public RenderNode C4;
    public final yb5 D1;
    public final el0 D2;
    public long D3;
    public float D4;
    public final ad5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final nc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final tb5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ob5 H4;
    public final rb5 I1;
    public final Matrix I2;
    public int I3;
    public vf5 I4;
    public final ura J1;
    public final Paint J2;
    public float J3;
    public md5 J4;
    public final mc5 K1;
    public float K2;
    public int K3;
    public ge5 K4;
    public final ura L1;
    public float L2;
    public boolean L3;
    public kd5 L4;
    public final vc5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final lg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public me2 P2;
    public final ab5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final gb5 Q3;
    public ic5 Q4;
    public final zd5 R1;
    public final String R2;
    public final ub5 R3;
    public int R4;
    public final int S1;
    public final bd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final ra5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ua5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public ur5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public pc5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final r7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final r7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final a8 a3;
    public final wa5 a4;
    public int a5;
    public hk5 b2;
    public final a8 b3;
    public final mc9 b4;
    public int b5;
    public hk5 c2;
    public final a8 c3;
    public final of5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final ld5 d4;
    public int d5;
    public tc5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final vc6 f3;
    public final hf1 f4;
    public int f5;
    public fc5 g2;
    public final xc6 g3;
    public boolean g4;
    public int g5;
    public final cb5 h1;
    public boolean h2;
    public final uc6 h3;
    public final ArrayList h4;
    public final jc5 h5;
    public final ha5 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final s95 j4;
    public Integer j5;
    public final na5 k1;
    public boolean k2;
    public final a8 k3;
    public final sa5 k4;
    public final dn0 k5;
    public final nsc l1;
    public final RectF l2;
    public final a8 l3;
    public final ho3 l4;
    public final dn0 l5;
    public final nsc m1;
    public boolean m2;
    public final a8 m3;
    public final s95 m4;
    public final ua4 m5;
    public final nsc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final dn0 n5;
    public final nsc o1;
    public float o2;
    public final a8 o3;
    public final eb5 o4;
    public final nsc p1;
    public wb5 p2;
    public final a8 p3;
    public final bb5 p4;
    public final nsc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final nsc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final oa5 s1;
    public final Paint s2;
    public final n9d s3;
    public final l79 s4;
    public final Paint t1;
    public final ArrayList t2;
    public s95 t3;
    public byte t4;
    public final nb5 u1;
    public final ArrayList u2;
    public nh5 u3;
    public boolean u4;
    public final mb5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final kb5 w1;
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
    public s99 z1;
    public final l79 z2;
    public final ed5[] z3;
    public final xa5 z4;

    public fd5(final LaunchActivity launchActivity, k5 k5Var, me2 me2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((stb) null, (Context) launchActivity, true, true);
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
        this.s3 = new n9d(new s95(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ed5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new hf1();
        this.h4 = new ArrayList();
        this.j4 = new s95(this, b);
        this.k4 = new sa5(this);
        this.l4 = new ho3((byte) 13);
        this.m4 = new s95(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new jc5(this);
        k63 k63Var = k63.f;
        this.k5 = new dn0(2, this, k63Var, 350L);
        this.l5 = new dn0(3, this, k63Var, 220L, true);
        this.m5 = new ua4(4, this, k63Var, 350L);
        final fd5 fd5Var = this;
        fd5Var.n5 = new dn0(5, this, k63Var, 350L);
        pl.T(fd5Var.getWindow());
        fd5Var.Q0 = true;
        fd5Var.j1 = k5Var;
        fd5Var.P2 = me2Var;
        fd5Var.N2 = inputPeer;
        fd5Var.O2 = chat;
        fd5Var.R2 = str;
        fd5Var.a = k5Var.a;
        fd5Var.Q2 = z;
        fd5Var.H0 = new w73();
        fd5Var.O0 = true;
        fd5Var.P0 = true;
        fd5Var.S1 = ah7.s1(fd5Var.a).n4.E.f();
        fd5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        fd5Var.x0 = new db5(fd5Var);
        fd5Var.r = true;
        fd5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            fd5Var.getWindow().setNavigationBarColor(-16777216);
        }
        fd5Var.s = true;
        fd5Var.E0 = -1;
        fd5Var.H4 = new ob5(fd5Var);
        fd5Var.setOnDismissListener(new y95(fd5Var, b));
        fd5Var.o0 = (byte) 75;
        ad5 ad5Var = new ad5(fd5Var, launchActivity);
        fd5Var.E1 = ad5Var;
        xi2 xi2Var = new xi2(true);
        int i2 = wtb.hh;
        xi2Var.b(wtb.u0(i2));
        xi2Var.d();
        yb5 yb5Var = new yb5(fd5Var, launchActivity, xi2Var);
        fd5Var.D1 = yb5Var;
        yb5Var.setSubtitle("");
        yb5Var.getSubtitleTextView().setVisibility(0);
        yb5Var.u();
        yb5Var.getAdditionalSubtitleTextView().setPadding(pl.M(24.0f), 0, 0, 0);
        pl.S3(1.0f, yb5Var.getAdditionalSubtitleTextView(), fd5Var.i4, false);
        yb5Var.getAdditionalSubtitleTextView().setTextColor(wtb.u0(i2));
        int i3 = wtb.ch;
        uub.l(yb5Var, 6, i3, null);
        yb5Var.setBackButtonImage(R.drawable.ic_ab_back);
        yb5Var.setOccupyStatusBar(false);
        yb5Var.setAllowOverlayTitle(false);
        int i4 = wtb.Yg;
        uub.l(yb5Var, 1, i4, null);
        uub.l(yb5Var, 3, wtb.z8, null);
        uub.c(yb5Var, i4);
        uub.l(yb5Var, 6, i3, null);
        yb5Var.setActionBarMenuOnItemClick(new gc5(fd5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            fd5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                fd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                fd5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                fd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new t95(fd5Var, (byte) 2);
        k5Var.c().b(fd5Var, es7.v2);
        k5Var.c().b(fd5Var, es7.M0);
        k5Var.c().b(fd5Var, es7.T);
        k5Var.c().b(fd5Var, es7.u1);
        k5Var.c().b(fd5Var, es7.A2);
        k5Var.c().b(fd5Var, es7.E0);
        k5Var.c().b(fd5Var, es7.j0);
        k5Var.c().b(fd5Var, 2);
        k5Var.c().b(fd5Var, es7.y2);
        k5Var.c().b(fd5Var, es7.x2);
        k5Var.c().b(fd5Var, es7.T3);
        es7.e().b(fd5Var, es7.Q4);
        es7.e().b(fd5Var, es7.C2);
        fd5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        l79 l79Var = new l79(R.raw.voip_filled, pl.M(46.0f), pl.M(46.0f), true, null);
        fd5Var.z2 = l79Var;
        fd5Var.A2 = new l79(R.raw.hand_2, pl.M(46.0f), pl.M(46.0f), true, null);
        lc5 lc5Var = new lc5(fd5Var, launchActivity);
        fd5Var.A1 = lc5Var;
        fd5Var.b = lc5Var;
        lc5Var.setClipToPadding(false);
        fd5Var.b.setFocusable(true);
        fd5Var.b.setFocusableInTouchMode(true);
        fd5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = fd5Var.b;
        int i5 = fd5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        fd5Var.b.setKeepScreenOn(true);
        fd5Var.b.setClipChildren(false);
        fd5Var.O1 = new ImageReceiver(fd5Var.b);
        if (inputPeer != null) {
            ura uraVar = new ura(launchActivity);
            fd5Var.J1 = uraVar;
            uraVar.setGravity(17);
            uraVar.setTextColor(-1);
            uraVar.setTypeface(pl.o());
            uraVar.setTextSize(18);
            uraVar.k(qf6.L0(2131743071));
            fd5Var.b.addView(uraVar, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            mc5 mc5Var = new mc5(fd5Var, launchActivity);
            fd5Var.K1 = mc5Var;
            mc5Var.setGravity(17);
            mc5Var.setTextColor(-1);
            mc5Var.setTypeface(pl.o());
            mc5Var.setTextSize(60);
            fd5Var.b.addView(mc5Var, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            ura uraVar2 = new ura(launchActivity);
            fd5Var.L1 = uraVar2;
            uraVar2.setGravity(17);
            uraVar2.setTextColor(-1);
            uraVar2.setTypeface(pl.o());
            uraVar2.setTextSize(18);
            fd5Var.b.addView(uraVar2, sye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        nc5 nc5Var = new nc5(fd5Var, launchActivity);
        fd5Var.F1 = nc5Var;
        nc5Var.setClipToPadding(false);
        nc5Var.setClipChildren(false);
        vc5 vc5Var = new vc5(fd5Var);
        fd5Var.M1 = vc5Var;
        vc5Var.o = k63Var;
        vc5Var.d = (short) 350;
        vc5Var.c = (short) 350;
        vc5Var.e = (short) 350;
        vc5Var.C = false;
        nc5Var.setItemAnimator(vc5Var);
        nc5Var.setOnScrollListener(new oc5(fd5Var));
        nc5Var.setVerticalScrollBarEnabled(false);
        fd5Var.getContext();
        lg4 lg4Var = new lg4(q5 ? 6 : 2, nc5Var);
        fd5Var.N1 = lg4Var;
        nc5Var.setLayoutManager(lg4Var);
        ha5 ha5Var = new ha5(fd5Var);
        fd5Var.i1 = ha5Var;
        lg4Var.O = ha5Var;
        nc5Var.i(new ia5(fd5Var));
        lg4Var.W = false;
        fd5Var.b.addView(nc5Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        nc5Var.setAdapter(ad5Var);
        nc5Var.setTopBottomSelectorRadius(13);
        uub.I(wtb.Vg, nc5Var);
        nc5Var.setOnItemClickListener(new cw2((Object) fd5Var, (Object) launchActivity, (Object) me2Var, (byte) 13));
        nc5Var.setOnItemLongClickListener(new t95(fd5Var, (byte) 3));
        mc9 mc9Var = new mc9(launchActivity);
        fd5Var.b4 = mc9Var;
        fd5Var.b.addView(mc9Var, sye.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        of5 of5Var = new of5(me2Var, fd5Var.a, fd5Var);
        fd5Var.c4 = of5Var;
        mc9Var.setAdapter(of5Var);
        n95 n95Var = new n95(6, false);
        mc9Var.setLayoutManager(n95Var);
        n95Var.O = new ka5(fd5Var);
        final byte b2 = 1;
        mc9Var.setOnItemClickListener(new ac9(fd5Var) { // from class: r95
            public final /* synthetic */ fd5 b;

            {
                this.b = fd5Var;
            }

            @Override // ac9
            public final void c(int i6, View view) {
                byte b3 = b2;
                fd5 fd5Var2 = this.b;
                switch (b3) {
                    case 0:
                        kd5 kd5Var = (kd5) view;
                        if (kd5Var.getVideoParticipant() != null) {
                            fd5Var2.Q0(kd5Var.getVideoParticipant());
                            break;
                        } else {
                            fd5Var2.Q0(new ne2(kd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        md5 md5Var = (md5) view;
                        if (md5Var.getParticipant() != null) {
                            fd5Var2.Q0(md5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        zd3 zd3Var = new zd3();
        zd3Var.C = false;
        zd3Var.o = k63Var;
        zd3Var.d = (short) 350;
        zd3Var.c = (short) 350;
        zd3Var.e = (short) 350;
        mc9Var.setItemAnimator(new la5(fd5Var));
        mc9Var.setOnScrollListener(new ma5(fd5Var));
        of5Var.H(mc9Var, false, false);
        mc9Var.setVisibility(8);
        na5 na5Var = new na5(fd5Var, launchActivity);
        fd5Var.k1 = na5Var;
        int u0 = wtb.u0(wtb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        fd5Var.I2 = new Matrix();
        fd5Var.H2 = new RadialGradient(0.0f, 0.0f, pl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        fd5Var.J2 = paint;
        paint.setShader(fd5Var.H2);
        el0 el0Var = new el0(9);
        fd5Var.C2 = el0Var;
        el0 el0Var2 = new el0(12);
        fd5Var.D2 = el0Var2;
        el0Var.a = pl.M(62.0f) * 0.45454547f;
        el0Var.b = pl.M(72.0f) * 0.45454547f;
        el0Var.b();
        el0Var2.a = pl.M(65.0f) * 0.45454547f;
        el0Var2.b = pl.M(75.0f) * 0.45454547f;
        el0Var2.b();
        int i6 = wtb.zh;
        el0Var.d.setColor(mo2.o(wtb.u0(i6), 38));
        el0Var2.d.setColor(mo2.o(wtb.u0(i6), 76));
        nsc nscVar = new nsc(launchActivity, 50.0f);
        fd5Var.o1 = nscVar;
        nscVar.setCheckable(true);
        nscVar.setTextSize(12);
        na5Var.a(nscVar);
        nscVar.setOnClickListener(new q95(fd5Var, (byte) 6));
        nsc nscVar2 = new nsc(launchActivity, 50.0f);
        fd5Var.n1 = nscVar2;
        nscVar2.setCheckable(true);
        nscVar2.setTextSize(12);
        nscVar2.d(false, false);
        nscVar2.setCrossOffset(-pl.O(3.5f));
        nscVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, qf6.L0(2131743125), false, false);
        nsc nscVar3 = new nsc(launchActivity, 50.0f);
        fd5Var.l1 = nscVar3;
        nscVar3.setCheckable(true);
        nscVar3.setTextSize(12);
        nscVar3.d(false, false);
        o79 o79Var = new o79(launchActivity);
        nscVar3.addView(o79Var, sye.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        l79 l79Var2 = new l79(R.raw.camera_flip, pl.M(24.0f), pl.M(24.0f), true, null);
        fd5Var.s4 = l79Var2;
        o79Var.setAnimation(l79Var2);
        nscVar3.setOnClickListener(new q95(fd5Var, (byte) 9));
        na5Var.a(nscVar3);
        nsc nscVar4 = new nsc(launchActivity, 50.0f);
        fd5Var.m1 = nscVar4;
        nscVar4.setCheckable(true);
        nscVar4.setTextSize(12);
        nscVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        fd5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fd5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        nscVar4.addView(imageView, sye.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nscVar4.setOnClickListener(new q95(fd5Var, (byte) 10));
        na5Var.a(nscVar4);
        na5Var.a(nscVar2);
        nsc nscVar5 = new nsc(launchActivity, 50.0f);
        fd5Var.p1 = nscVar5;
        nscVar5.setTextSize(12);
        nscVar5.c(R.drawable.calls_decline, -1, wtb.u0(wtb.uh), 0.3f, false, qf6.L0(2131743000), false, false);
        final byte b3 = 1;
        nscVar5.setOnClickListener(new View.OnClickListener(fd5Var) { // from class: x95
            public final /* synthetic */ fd5 b;

            {
                this.b = fd5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                fd5 fd5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = fd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            fd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                fd5Var2.G1(true, false);
                                fd5Var2.F1(false);
                                fd5Var2.P2.B();
                                fd5Var2.y0(true);
                                fd5Var2.k1.requestLayout();
                                break;
                            } else {
                                fd5Var2.Y1[0].d(1, false);
                                if (fd5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    wb5 wb5Var = new wb5(fd5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    fd5Var2.p2 = wb5Var;
                                    wb5Var.setBottomPadding(fd5Var2.b.getPaddingBottom());
                                    fd5Var2.c.addView(fd5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ab5 ab5Var = fd5Var2.P3;
                        gw3 gw3Var = ab5Var.i0;
                        if (ab5Var.h0) {
                            pl.r(gw3Var);
                        }
                        pl.f3(gw3Var, 3000L);
                        ab5Var.h0 = true;
                        me2 me2Var2 = fd5Var2.P2;
                        if (me2Var2 != null && !me2Var2.k()) {
                            fd5Var2.z1();
                            fd5.g1(launchActivity3, new s95(fd5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            fd5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        nsc nscVar6 = new nsc(launchActivity, 50.0f);
        fd5Var.q1 = nscVar6;
        nscVar6.setCheckable(true);
        nscVar6.b(true, false);
        nscVar6.setTextSize(12);
        nscVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, qf6.L0(2131742930), false, false);
        oa5 oa5Var = new oa5(fd5Var, launchActivity);
        fd5Var.s1 = oa5Var;
        oa5Var.setAnimation(l79Var);
        oa5Var.setScaleType(ImageView.ScaleType.CENTER);
        nsc nscVar7 = new nsc(launchActivity, 50.0f);
        fd5Var.r1 = nscVar7;
        nscVar7.setDrawBackground(false);
        nscVar7.setTextSize(12);
        nscVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nscVar7.addView(oa5Var, sye.e(50, 50, 49));
        na5Var.a(nscVar7);
        nscVar7.setOnClickListener(new qa5(fd5Var));
        na5Var.a(nscVar6);
        na5Var.a(nscVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        fd5Var.T1 = radialProgressView;
        radialProgressView.setSize(pl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(wtb.u0(wtb.Fh));
        yb5Var.setAlpha(0.0f);
        yb5Var.getBackButton().setScaleX(0.9f);
        yb5Var.getBackButton().setScaleY(0.9f);
        yb5Var.getBackButton().setTranslationX(-pl.M(14.0f));
        yb5Var.getTitleTextView().setTranslationY(pl.M(23.0f));
        yb5Var.getSubtitleTextView().setTranslationY(pl.M(20.0f));
        yb5Var.getAdditionalSubtitleTextView().setTranslationY(pl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(qf6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new t95(fd5Var, (byte) 5));
        int i7 = wtb.Zg;
        uub.Q(r7Var, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var.setOnClickListener(new q95(fd5Var, (byte) 11));
        r7Var.O(wtb.u0(i), false);
        r7Var.O(wtb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(qf6.L0(2131754803));
        uub.Q(r7Var2, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var2.setOnClickListener(new q95(fd5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, wtb.u0(i));
        fd5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(qf6.L0(2131754803));
        uub.Q(r7Var3, wtb.e0(wtb.u0(i7), 6), null, uub.M(i7));
        r7Var3.setOnClickListener(new q95(fd5Var, b));
        ra5 ra5Var = new ra5(fd5Var, launchActivity, launchActivity);
        fd5Var.T2 = ra5Var;
        ta5 ta5Var = new ta5(launchActivity);
        fd5Var.C1 = ta5Var;
        ta5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        fd5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ua5 ua5Var = new ua5(fd5Var, fd5Var.getContext());
        fd5Var.U2 = ua5Var;
        uub.X(ua5Var, i, fd5Var.H0);
        ua5Var.setTextSize(1, 11.0f);
        ua5Var.setText(qf6.L0(2131743110));
        ua5Var.setMaxLines(1);
        ua5Var.setGravity(17);
        ua5Var.setTypeface(pl.o());
        ua5Var.setPadding(pl.M(8.0f), pl.M(0.0f), pl.M(8.0f), pl.M(0.0f));
        if (!fd5Var.d1()) {
            ua5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(fd5Var.getContext());
        fd5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(ra5Var, sye.l(1.0f, 0, -2));
        linearLayout.addView(ua5Var, sye.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        fd5Var.b.addView(ta5Var, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.b.addView(linearLayout, sye.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        fd5Var.b.addView(yb5Var, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        fd5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, sye.o(48, 48));
        linearLayout2.addView(r7Var2, sye.o(48, 48));
        linearLayout2.addView(r7Var, sye.o(48, 48));
        fd5Var.b.addView(linearLayout2, sye.e(-2, 48, 53));
        View view = new View(launchActivity);
        fd5Var.V1 = view;
        view.setAlpha(0.0f);
        uub.h(wtb.V5, null, view);
        fd5Var.b.addView(view, sye.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            fd5Var.Y1[i8] = new va5(fd5Var, launchActivity);
            fd5Var.Y1[i8].setAdditionalTranslationY(pl.M(10.0f));
            fd5Var.Y1[i8].setTranslationZ(pl.M(5.0f));
            fd5Var.b.addView(fd5Var.Y1[i8], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        fd5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(es7.O3));
        fd5Var.X2.h(l5Var, pl.M(48.0f));
        fd5Var.X2.setShowSubmenuByMove(false);
        int i9 = wtb.Vg;
        uub.Q(l5Var, wtb.Y(wtb.u0(i9), 6, 6), null, uub.M(i9));
        r7 r7Var4 = fd5Var.X2;
        a8 d = r7Var4.d(1, 0, null, qf6.L0(2131743037), true, true, r7Var4.n0);
        fd5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = fd5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, qf6.L0(2131742990), true, true, r7Var5.n0);
        fd5Var.m3 = d2;
        d2.n(false, true);
        int i10 = wtb.nh;
        d.setCheckColor(i10);
        d.d(wtb.u0(i10), wtb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(wtb.u0(i10), wtb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(wtb.u0(wtb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = fd5Var.X2.f(null, qf6.L0(2131743035), 10, true, R.drawable.msg_voice_speaker);
        fd5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = fd5Var.X2.f(null, qf6.L0(2131742918), 11, true, R.drawable.msg_noise_on);
        fd5Var.d3 = f2;
        f2.setItemHeight(56);
        vc6 vc6Var = new vc6(uc6.a());
        fd5Var.f3 = vc6Var;
        a8 f3 = fd5Var.X2.f(vc6Var, qf6.L0(2131744951), 14, false, 0);
        fd5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(qf6.L0(uc6.a() ? 2131744949 : 2131744950));
        f3.getRightIcon().setBackground(wtb.e0(wtb.u0(i9), 1));
        int i11 = (qf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = qf6.a0;
        rightIcon.setLayoutParams(sye.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(mo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        boolean z3 = qf6.a0;
        FrameLayout.LayoutParams d3 = sye.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = qf6.a0 ? pl.M(60.0f) : 0;
                layoutParams.rightMargin = qf6.a0 ? 0 : pl.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        fd5Var.e3.getRightIcon().setContentDescription(qf6.L0(2131744924));
        fd5Var.e3.getRightIcon().setOnClickListener(new q95(fd5Var, (byte) 1));
        TextView b4 = fd5Var.X2.b(mo2.f(0.3f, wtb.u0(wtb.Xg), -16777216));
        fd5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = fd5Var.X2.f(fd5Var.S2, qf6.L0(oe2.W(fd5Var.O2) ? 2131743121 : 2131743020), 6, true, R.drawable.msg_edit);
        fd5Var.b3 = f4;
        a8 f5 = fd5Var.X2.f(fd5Var.S2, qf6.L0(2131743021), 7, false, R.drawable.msg_permissions);
        fd5Var.i3 = f5;
        a8 e = fd5Var.X2.e(3, R.drawable.msg_link, qf6.L0(2131742973));
        fd5Var.a3 = e;
        bd5 bd5Var = new bd5();
        fd5Var.S2 = bd5Var;
        a8 e2 = fd5Var.X2.e(9, R.drawable.msg_screencast, qf6.L0(2131743072));
        fd5Var.k3 = e2;
        a8 f6 = fd5Var.X2.f(bd5Var, qf6.L0(2131742984), 5, true, 0);
        fd5Var.j3 = f6;
        bd5Var.g = f6.getImageView();
        a8 e3 = fd5Var.X2.e(12, R.drawable.menu_stream_comments_24, qf6.L0(2131743120));
        fd5Var.o3 = e3;
        a8 e4 = fd5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, qf6.L0(2131743122));
        fd5Var.p3 = e4;
        a8 e5 = fd5Var.X2.e(4, R.drawable.msg_cancel, qf6.L0(fd5Var.b1() ? 2131743015 : oe2.W(fd5Var.O2) ? 2131743117 : 2131743016));
        fd5Var.n3 = e5;
        fd5Var.X2.setPopupItemsSelectorColor(wtb.u0(wtb.Vg));
        fd5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = wtb.Yg;
        e3.d(wtb.u0(i13), wtb.u0(i13));
        e4.d(wtb.u0(i13), wtb.u0(i13));
        fd5Var.c3.d(wtb.u0(i13), wtb.u0(i13));
        fd5Var.d3.d(wtb.u0(i13), wtb.u0(i13));
        u1(fd5Var.e3, wtb.u0(i13));
        int i14 = wtb.mh;
        e5.d(wtb.u0(i14), wtb.u0(i14));
        e.d(wtb.u0(i13), wtb.u0(i13));
        f4.d(wtb.u0(i13), wtb.u0(i13));
        f5.d(wtb.u0(i13), wtb.u0(i13));
        f6.d(wtb.u0(i13), wtb.u0(i13));
        e2.d(wtb.u0(i13), wtb.u0(i13));
        if (fd5Var.P2 != null) {
            fd5Var.Y0();
        }
        if (fd5Var.b1()) {
            fd5Var.e2 = new tc5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            fd5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        fd5Var.I1(false);
        fd5Var.D1.getTitleTextView().setOnClickListener(new q95(fd5Var, (byte) 2));
        wa5 wa5Var = new wa5(fd5Var, launchActivity);
        fd5Var.a4 = wa5Var;
        xa5 xa5Var = new xa5(fd5Var);
        fd5Var.z4 = xa5Var;
        final byte b5 = 0;
        wa5Var.setClipToPadding(false);
        xa5Var.C = false;
        xa5Var.o = k63.f;
        xa5Var.d = (short) 350;
        xa5Var.c = (short) 350;
        xa5Var.e = (short) 350;
        wa5Var.setItemAnimator(xa5Var);
        wa5Var.setOnScrollListener(new ya5(fd5Var));
        wa5Var.setClipChildren(false);
        w86 w86Var = new w86();
        w86Var.i1(0);
        wa5Var.setLayoutManager(w86Var);
        ld5 ld5Var = new ld5(me2Var, fd5Var.a, fd5Var);
        fd5Var.d4 = ld5Var;
        wa5Var.setAdapter(ld5Var);
        ld5Var.F(wa5Var, false);
        wa5Var.setOnItemClickListener(new ac9(fd5Var) { // from class: r95
            public final /* synthetic */ fd5 b;

            {
                this.b = fd5Var;
            }

            @Override // ac9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                fd5 fd5Var2 = this.b;
                switch (b32) {
                    case 0:
                        kd5 kd5Var = (kd5) view4;
                        if (kd5Var.getVideoParticipant() != null) {
                            fd5Var2.Q0(kd5Var.getVideoParticipant());
                            break;
                        } else {
                            fd5Var2.Q0(new ne2(kd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        md5 md5Var = (md5) view4;
                        if (md5Var.getParticipant() != null) {
                            fd5Var2.Q0(md5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        wa5Var.setOnItemLongClickListener(new t95(fd5Var, b5));
        wa5Var.setVisibility(8);
        wa5Var.i(new za5());
        ab5 ab5Var = new ab5(fd5Var, launchActivity, fd5Var.F1, wa5Var, fd5Var.N3, fd5Var.P2, this);
        fd5Var.P3 = ab5Var;
        ab5Var.setClipChildren(false);
        ld5Var.E(fd5Var.N3, ab5Var);
        if (fd5Var.b4 != null) {
            fd5Var.c4.G(fd5Var.N3, ab5Var);
        }
        bb5 bb5Var = new bb5(fd5Var, launchActivity);
        fd5Var.p4 = bb5Var;
        cb5 cb5Var = new cb5(fd5Var, launchActivity, fd5Var.D1, fd5Var.F1, bb5Var);
        fd5Var.h1 = cb5Var;
        cb5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        cb5Var.setInvalidateWithParent(true);
        bb5Var.setProfileGalleryView(cb5Var);
        eb5 eb5Var = new eb5(fd5Var, launchActivity);
        fd5Var.o4 = eb5Var;
        eb5Var.setVisibility(8);
        cb5Var.setVisibility(0);
        cb5Var.b(new fb5(fd5Var));
        gb5 gb5Var = new gb5(fd5Var, launchActivity);
        fd5Var.Q3 = gb5Var;
        fd5Var.b.addView(ab5Var);
        ab5Var.addView(wa5Var, sye.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        fd5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        fd5Var.v4 = view4;
        int[] iArr = fd5Var.y4;
        iArr[0] = fd5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, fd5Var.y4);
        fd5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        fd5Var.b.addView(view4, sye.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        fd5Var.w4 = view5;
        view5.setBackgroundColor(fd5Var.y4[0]);
        fd5Var.b.addView(view5, sye.e(-1, 0, 83));
        zd5 zd5Var = new zd5(launchActivity);
        fd5Var.R1 = zd5Var;
        zd5Var.setDelegate(new hb5(fd5Var));
        zd5Var.setClickCellDelegate(new ib5(fd5Var));
        me2 me2Var2 = fd5Var.P2;
        if (me2Var2 != null) {
            zd5Var.H0(fd5Var.j1.a, me2Var2.h(false));
        }
        fd5Var.b.addView(zd5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xc6 xc6Var = new xc6(launchActivity);
        fd5Var.g3 = xc6Var;
        xc6Var.setOnContentHeightChanged(new s95(fd5Var, (byte) 1));
        fd5Var.b.addView(xc6Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.h3 = new uc6(new jb5(fd5Var));
        vn vnVar = new vn(launchActivity, false, true, true);
        fd5Var.B1 = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, k63.h);
        vnVar.setTypeface(pl.o());
        fd5Var.b.addView(fd5Var.k1);
        kb5 kb5Var = new kb5(fd5Var, launchActivity, fd5Var.A1, LaunchActivity.Q(), fd5Var.H0);
        fd5Var.w1 = kb5Var;
        kb5Var.K = true;
        kb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fd5Var.S1)});
        kb5Var.getEditText().setLinkTextColor(-11683585);
        kb5Var.setHint(qf6.L0(2131743567));
        kb5Var.getEditText().addTextChangedListener(new lb5(fd5Var));
        kb5Var.v();
        mb5 mb5Var = new mb5(fd5Var, launchActivity);
        fd5Var.v1 = mb5Var;
        fd5Var.b.addView(mb5Var, sye.c(-1.0f, -1));
        nb5 nb5Var = new nb5(launchActivity);
        fd5Var.u1 = nb5Var;
        nb5Var.addView(kb5Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        nb5Var.addView(vnVar, sye.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        vnVar.setTranslationY(-pl.M(20.0f));
        fd5Var.b.addView(nb5Var, sye.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        fd5Var.y1 = imageView2;
        int i15 = wtb.i6;
        uub.R(imageView2, wtb.f0(fd5Var.Q(i15), 1, -1), null, uub.M(i15), fd5Var.H0);
        int i16 = wtb.f7;
        stb stbVar = fd5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView2, i16, stbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new q95(fd5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        fd5Var.x1 = imageView3;
        uub.R(imageView3, wtb.f0(fd5Var.Q(i15), 1, -1), null, uub.M(i15), fd5Var.H0);
        uub.s(imageView3, wtb.v6, fd5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new q95(fd5Var, (byte) 4));
        nb5Var.addView(imageView2, sye.e(48, 48, 85));
        nb5Var.addView(imageView3, sye.e(48, 48, 85));
        fd5Var.b.addView(gb5Var);
        eb5Var.addView(cb5Var, sye.c(-1.0f, -1));
        eb5Var.addView(bb5Var, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        fd5Var.b.addView(eb5Var, sye.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        fd5Var.y0(false);
        fd5Var.E1.f();
        if (r5) {
            fd5Var.c4.I(fd5Var.b4, false);
        }
        fd5Var.y2 = fd5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            fd5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (oe2.T(fd5Var.O2) && (chat2 = fd5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            fd5Var.b.addView(textView, sye.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            fv7 fv7Var = new fv7(launchActivity);
            fv7Var.setTextColor(-1);
            fv7Var.setSelectorColor(-9598483);
            fv7Var.setTextOffset(pl.M(10.0f));
            fv7Var.setItemCount(5);
            pb5 pb5Var = new pb5(launchActivity);
            pb5Var.setItemCount(5);
            pb5Var.setTextColor(-1);
            pb5Var.setSelectorColor(-9598483);
            pb5Var.setTextOffset(-pl.M(10.0f));
            qb5 qb5Var = new qb5(launchActivity);
            qb5Var.setItemCount(5);
            qb5Var.setTextColor(-1);
            qb5Var.setSelectorColor(-9598483);
            qb5Var.setTextOffset(-pl.M(34.0f));
            rb5 rb5Var = new rb5(launchActivity);
            fd5Var.I1 = rb5Var;
            rb5Var.setLines(1);
            rb5Var.setSingleLine(true);
            rb5Var.setEllipsize(TextUtils.TruncateAt.END);
            rb5Var.setGravity(17);
            rb5Var.setTextColor(-1);
            rb5Var.setTypeface(pl.o());
            rb5Var.setTextSize(1, 14.0f);
            fd5Var.b.addView(rb5Var, sye.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            rb5Var.setOnClickListener(new u95(fd5Var, fv7Var, pb5Var, qb5Var, chat, k5Var, inputPeer2, (byte) 0));
            tb5 tb5Var = new tb5(launchActivity2, fv7Var, pb5Var, qb5Var);
            fd5Var.G1 = tb5Var;
            tb5Var.setWeightSum(1.0f);
            tb5Var.setOrientation(0);
            fd5Var.b.addView(tb5Var, sye.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            tb5Var.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
            fv7Var.setMinValue(0);
            fv7Var.setMaxValue(365);
            fv7Var.setWrapSelectorWheel(false);
            fv7Var.setFormatter(new nn0(currentTimeMillis, calendar, i17, (byte) 1));
            bu buVar = new bu((Object) this, (Object) fv7Var, (Object) pb5Var, (Object) qb5Var, (byte) 12);
            fv7Var.setOnValueChangedListener(buVar);
            pb5Var.setMinValue(0);
            pb5Var.setMaxValue(23);
            tb5Var.addView(pb5Var, sye.l(0.2f, 0, es7.s4));
            pb5Var.setFormatter(new w95((byte) 0));
            pb5Var.setOnValueChangedListener(buVar);
            qb5Var.setMinValue(0);
            qb5Var.setMaxValue(59);
            qb5Var.setValue(0);
            qb5Var.setFormatter(new w95((byte) 1));
            tb5Var.addView(qb5Var, sye.l(0.3f, 0, es7.s4));
            qb5Var.setOnValueChangedListener(buVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            fv7Var.setValue(i18 != i19 ? 1 : 0);
            qb5Var.setValue(i20);
            pb5Var.setValue(i21);
            fd5Var = this;
            rj.g(rb5Var, textView, 0L, 604800L, 2, fv7Var, pb5Var, qb5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        ub5 ub5Var = new ub5(fd5Var, (ViewGroup) fd5Var.getWindow().getDecorView(), fd5Var.b);
        fd5Var.R3 = ub5Var;
        ub5Var.E = new vb5(fd5Var);
        cb5Var.setPinchToZoomHelper(ub5Var);
        final byte b6 = 0;
        fd5Var.n1.setOnClickListener(new View.OnClickListener(fd5Var) { // from class: x95
            public final /* synthetic */ fd5 b;

            {
                this.b = fd5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                fd5 fd5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = fd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            fd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                fd5Var2.G1(true, false);
                                fd5Var2.F1(false);
                                fd5Var2.P2.B();
                                fd5Var2.y0(true);
                                fd5Var2.k1.requestLayout();
                                break;
                            } else {
                                fd5Var2.Y1[0].d(1, false);
                                if (fd5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    wb5 wb5Var = new wb5(fd5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    fd5Var2.p2 = wb5Var;
                                    wb5Var.setBottomPadding(fd5Var2.b.getPaddingBottom());
                                    fd5Var2.c.addView(fd5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ab5 ab5Var2 = fd5Var2.P3;
                        gw3 gw3Var = ab5Var2.i0;
                        if (ab5Var2.h0) {
                            pl.r(gw3Var);
                        }
                        pl.f3(gw3Var, 3000L);
                        ab5Var2.h0 = true;
                        me2 me2Var22 = fd5Var2.P2;
                        if (me2Var22 != null && !me2Var22.k()) {
                            fd5Var2.z1();
                            fd5.g1(launchActivity3, new s95(fd5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            fd5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        fd5Var.E1(false);
        fd5Var.z1();
        fd5Var.F1(false);
        fd5Var.G1(false, false);
        fd5Var.p1(0.0f);
        fd5Var.H1();
        fd5Var.b.addView(new FrameLayout(launchActivity2), sye.e(-1, es7.d3, 87));
        fd5Var.q1.setOnClickListener(new q95(fd5Var, (byte) 5));
        fd5Var.E0();
        d5f.a(fd5Var.n1);
        d5f.a(fd5Var.o1);
        d5f.a(fd5Var.l1);
        d5f.a(fd5Var.m1);
        d5f.a(fd5Var.r1);
        d5f.a(fd5Var.p1);
        d5f.a(fd5Var.q1);
        ViewGroup viewGroup2 = fd5Var.b;
        t95 t95Var = new t95(fd5Var, (byte) 1);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup2, t95Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        fd5 fd5Var;
        TLRPC.GroupCall groupCall;
        me2 me2Var;
        if (o5 == null && ow9.Q0 == null) {
            if (inputPeer != null) {
                me2 g1 = ah7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                fd5 fd5Var2 = new fd5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = fd5Var2;
                fd5Var = fd5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (me2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = me2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !me2Var.k()) {
                    if (ow9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    ow9 ow9Var = new ow9(launchActivity, k5Var, me2Var, ah7.s1(k5Var.a).M0(Long.valueOf(me2Var.c)));
                    ow9.Q0 = ow9Var;
                    ow9Var.show();
                    return;
                }
                TLRPC.Chat M0 = ah7.s1(k5Var.a).M0(Long.valueOf(me2Var.c));
                me2Var.b(true);
                fd5Var = new fd5(launchActivity, k5Var, me2Var, M0, null, z, str);
                o5 = fd5Var;
                launchActivity2 = launchActivity;
            }
            fd5Var.X1 = launchActivity2;
            pl.e3(new ho3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return qf6.M0(2131743135, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? qf6.M0(2131743136, null) : qf6.M0(2131743137, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? qf6.M0(2131743139, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? qf6.M0(2131743134, null) : qf6.a0(null, null, 2131743133, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? qf6.M0(2131743131, null) : qf6.M0(2131743132, null) : qf6.M0(2131743130, null);
    }

    public static String W0() {
        return nz3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            me2 me2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !oe2.w(14, chat)) {
                l1(me2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            qd qdVar = alertDialog$Builder.a;
            if (isConference) {
                qdVar.S = qf6.M0(2131743104, null);
                qdVar.U = qf6.M0(2131743105, null);
            } else if (oe2.W(chat)) {
                qdVar.S = qf6.M0(2131743107, null);
                qdVar.U = qf6.M0(2131743108, null);
            } else {
                qdVar.S = qf6.M0(2131742997, null);
                qdVar.U = qf6.M0(2131742998, null);
            }
            sharedInstance.getAccount();
            ji2[] ji2VarArr = new ji2[1];
            LinearLayout i = ep9.i(context, 1);
            if (!sharedInstance.isConference() || (me2Var != null && (groupCall = me2Var.b) != null && groupCall.creator)) {
                ji2 ji2Var = new ji2(context, 1);
                ji2VarArr[0] = ji2Var;
                ji2Var.setBackground(wtb.L0(false));
                if (z) {
                    ji2VarArr[0].setTextColor(wtb.w0(null, wtb.j5, false));
                } else {
                    ji2VarArr[0].setTextColor(wtb.w0(null, wtb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ji2VarArr[0].getCheckBoxView();
                    int i2 = wtb.ih;
                    int i3 = wtb.gh;
                    int i4 = wtb.eh;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                ji2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ji2VarArr[0].e(qf6.M0(2131743106, null), "", false, false, false);
                } else if (oe2.W(chat)) {
                    ji2VarArr[0].e(qf6.M0(2131743109, null), "", false, false, false);
                } else {
                    ji2VarArr[0].e(qf6.M0(2131742999, null), "", false, false, false);
                }
                ji2VarArr[0].setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                i.addView(ji2VarArr[0], sye.o(-1, -2));
                ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            qdVar.J = wtb.gh;
            alertDialog$Builder.j(qf6.M0(2131743000, null), new qo1((Object) me2Var, (Object) ji2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            if (z) {
                qdVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    qdVar.getWindow().setType(2038);
                } else {
                    qdVar.getWindow().setType(2003);
                }
                qdVar.getWindow().clearFlags(2);
            }
            if (!z) {
                qdVar.j(wtb.w0(null, wtb.lh, false));
            }
            qdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.mh, null);
            }
            qdVar.o(wtb.w0(null, wtb.Yg, false));
        }
    }

    public static void l1(me2 me2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (me2Var != null) {
            ArrayList arrayList = me2Var.f;
            ArrayList arrayList2 = me2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(j);
            if (groupCallParticipant != null) {
                me2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                me2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (u87.C1(((ne2) arrayList.get(i)).a.peer) == u87.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = me2Var.b;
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
        es7.e().k(es7.u2, new Object[0]);
    }

    public static void u1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // ly0
    public final boolean A() {
        return !this.P3.b;
    }

    public final int A0() {
        nc5 nc5Var = this.F1;
        int childCount = nc5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = nc5Var.getChildAt(i2);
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
        nc5 nc5Var = this.F1;
        int childCount = nc5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(nc5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : nc5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - pl.M(14.0f)));
        float M = f + pl.M(14.0f) + a.getCurrentActionBarHeight();
        yb5 yb5Var = this.D1;
        Object tag = yb5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                yb5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(yb5Var.getTag() != null);
                ViewPropertyAnimator duration = yb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pl.M(14.0f)).setDuration(300L);
                k63 k63Var = k63.f;
                duration.setInterpolator(k63Var).start();
                yb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : pl.M(23.0f)).setDuration(300L).setInterpolator(k63Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                ura subtitleTextView = yb5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<ura, Float>) property, yb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pl.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(k63Var);
                this.F4.addListener(new ai4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yb5Var.getAdditionalSubtitleTextView(), (Property<ura, Float>) property, !z ? 0.0f : pl.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(k63Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(yb5Var, (Property<yb5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<ta5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new dc5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            yb5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(yb5Var.getTag() != null);
            ViewPropertyAnimator duration2 = yb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pl.M(14.0f)).setDuration(300L);
            k63 k63Var2 = k63.f;
            duration2.setInterpolator(k63Var2).start();
            yb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : pl.M(23.0f)).setDuration(300L).setInterpolator(k63Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            ura subtitleTextView2 = yb5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<ura, Float>) property3, yb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pl.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(k63Var2);
            this.F4.addListener(new ai4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(yb5Var.getAdditionalSubtitleTextView(), (Property<ura, Float>) property3, !z ? 0.0f : pl.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(k63Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(yb5Var, (Property<yb5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<ta5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new dc5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            t1(M);
        }
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return oe2.w(14, this.O2);
        }
        me2 me2Var = this.P2;
        return (me2Var == null || (groupCall = me2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        me2 me2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = uc6.a() && (me2Var = this.P2) != null && !me2Var.k() && o5 == this;
            uc6 uc6Var = this.h3;
            if (!z2) {
                if (uc6Var.d) {
                    uc6 uc6Var2 = this.h3;
                    if (uc6Var2.d) {
                        uc6Var2.d = false;
                        Thread thread = uc6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            uc6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    xc6 xc6Var = this.g3;
                    xc6Var.getClass();
                    ArrayList arrayList = new ArrayList(xc6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        wc6 wc6Var = (wc6) obj;
                        xc6Var.a.remove(wc6Var);
                        xc6Var.removeView(wc6Var);
                    }
                    return;
                }
                return;
            }
            if (uc6Var.d) {
                return;
            }
            final uc6 uc6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (uc6Var3.d) {
                return;
            }
            uc6Var3.d = true;
            final oo3 d0 = DictationAsr.d0(jp3.d(context, i2, j));
            boolean y = DictationAsr.y();
            uc6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    mo3[] T = DictationAsr.T();
                    int length = T.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        mo3 mo3Var = T[i3];
                        if (DictationAsr.z(mo3Var) && DictationAsr.G(mo3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(d0);
            ep9.r(uc6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.t0((mo3) d0.b, false, new no3() { // from class: qc6
                @Override // no3
                public final void a(boolean z3) {
                    uc6 uc6Var4 = uc6.this;
                    oo3 oo3Var = d0;
                    if (uc6Var4.d) {
                        if (!z3) {
                            uc6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new y96(uc6Var4, oo3Var, (byte) 4), "LiveCaptions");
                        uc6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            pl.r(this.m4);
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
        ed5[] ed5VarArr;
        boolean z3;
        ed5 ed5Var;
        ed5 ed5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        l79 l79Var = this.z2;
        if (i == 7) {
            M0 = qf6.M0(2131743029, null);
            L5 = l79Var.L(es7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = qf6.M0(2131742953, null);
                        str2 = qf6.M0(2131742937, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = l79Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? l79Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = l79Var.L(404);
                        } else if (b2 == 7) {
                            L3 = l79Var.L(376);
                        } else if (b2 == 6) {
                            L3 = l79Var.L(es7.L3);
                        } else if (b2 == 2) {
                            L4 = l79Var.L(36);
                        } else {
                            L3 = l79Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = qf6.M0(b1() ? 2131742868 : 2131742867, null);
                        L3 = l79Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = qf6.M0(2131742927, null);
                        L3 = l79Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? l79Var.L(es7.h5) : b3 == 6 ? l79Var.L(es7.w4) : b3 == 1 ? l79Var.L(es7.C2) : l79Var.L(es7.R1);
                            } else if (b3 == 5) {
                                L2 = l79Var.L(404);
                            } else if (b3 == 7) {
                                L2 = l79Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? l79Var.L(36) : l79Var.L(99);
                                    if (i != 3) {
                                        M0 = qf6.M0(2131751766, null);
                                    } else {
                                        M0 = qf6.M0(2131742927, null);
                                        str2 = qf6.M0(2131742926, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String x = !TextUtils.isEmpty(str) ? en4.x(M0, " ", str) : M0;
                                    nsc nscVar = this.r1;
                                    nscVar.setContentDescription(x);
                                    nscVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    oa5 oa5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                l79Var.I(376);
                                            } else if (i == 7) {
                                                l79Var.I(es7.C2);
                                            } else if (i == 6) {
                                                l79Var.I(es7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    l79Var.I(376);
                                                } else if (b4 == 7) {
                                                    l79Var.I(es7.O5);
                                                } else if (b4 == 6) {
                                                    l79Var.I(es7.f3);
                                                } else if (b4 == 2) {
                                                    l79Var.I(0);
                                                    i2 = 0;
                                                    oa5Var.d();
                                                    oa5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    l79Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    l79Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    l79Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            l79Var.I(es7.w4);
                                                        } else if (b5 == 6) {
                                                            l79Var.I(es7.L3);
                                                        } else if (b5 == 1) {
                                                            l79Var.I(es7.R1);
                                                        } else {
                                                            l79Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        l79Var.I(376);
                                                    } else if (b5 == 7) {
                                                        l79Var.I(es7.O5);
                                                    } else if (b5 == 6) {
                                                        l79Var.I(es7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        l79Var.I(0);
                                                    } else {
                                                        l79Var.I(69);
                                                    }
                                                }
                                                oa5Var.d();
                                                oa5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        oa5Var.d();
                                        oa5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        l79Var.J(l79Var.f - 1, false, true);
                                        oa5Var.setVisibility(0);
                                    }
                                    nscVar.invalidate();
                                    b = this.v3;
                                    ed5VarArr = this.z3;
                                    if (ed5VarArr[b] == null) {
                                        ed5VarArr[b] = new ed5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            ed5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                ed5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false), wtb.w0(null, wtb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ed5 ed5Var3 = ed5VarArr[b7];
                                                    z3 = false;
                                                    ed5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ed5Var = ed5VarArr[this.v3];
                                                    ed5Var2 = this.C3;
                                                    if (ed5Var == ed5Var2) {
                                                        this.B3 = ed5Var2;
                                                        this.C3 = ed5Var;
                                                        if (ed5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        ed5Var = ed5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ed5Var != null) {
                                                            byte b8 = ed5Var.i;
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
                                                ed5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ed5Var = ed5VarArr[this.v3];
                                    ed5Var2 = this.C3;
                                    if (ed5Var == ed5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = l79Var.L(es7.L3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            nsc nscVar2 = this.r1;
                            nscVar2.setContentDescription(x);
                            nscVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            oa5 oa5Var2 = this.s1;
                            if (z) {
                            }
                            nscVar2.invalidate();
                            b = this.v3;
                            ed5VarArr = this.z3;
                            if (ed5VarArr[b] == null) {
                            }
                            z3 = false;
                            ed5Var = ed5VarArr[this.v3];
                            ed5Var2 = this.C3;
                            if (ed5Var == ed5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = qf6.M0(2131742923, null);
                        str2 = qf6.M0(2131742924, null);
                        L3 = l79Var.L(es7.R1);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    nsc nscVar22 = this.r1;
                    nscVar22.setContentDescription(x);
                    nscVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    oa5 oa5Var22 = this.s1;
                    if (z) {
                    }
                    nscVar22.invalidate();
                    b = this.v3;
                    ed5VarArr = this.z3;
                    if (ed5VarArr[b] == null) {
                    }
                    z3 = false;
                    ed5Var = ed5VarArr[this.v3];
                    ed5Var2 = this.C3;
                    if (ed5Var == ed5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = qf6.M0(2131742966, null);
                L4 = l79Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                nsc nscVar222 = this.r1;
                nscVar222.setContentDescription(x);
                nscVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                oa5 oa5Var222 = this.s1;
                if (z) {
                }
                nscVar222.invalidate();
                b = this.v3;
                ed5VarArr = this.z3;
                if (ed5VarArr[b] == null) {
                }
                z3 = false;
                ed5Var = ed5VarArr[this.v3];
                ed5Var2 = this.C3;
                if (ed5Var == ed5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = qf6.M0(2131742974, null);
            L5 = l79Var.L(es7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        nsc nscVar2222 = this.r1;
        nscVar2222.setContentDescription(x);
        nscVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        oa5 oa5Var2222 = this.s1;
        if (z) {
        }
        nscVar2222.invalidate();
        b = this.v3;
        ed5VarArr = this.z3;
        if (ed5VarArr[b] == null) {
        }
        z3 = false;
        ed5Var = ed5VarArr[this.v3];
        ed5Var2 = this.C3;
        if (ed5Var == ed5Var2) {
        }
        if (!z) {
        }
        this.k1.invalidate();
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            na5 na5Var = this.k1;
            na5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            na5Var.invalidate();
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        boolean z;
        if (!this.N4) {
            gb5 gb5Var = this.Q3;
            if (gb5Var.getVisibility() == 0 && gb5Var.getAlpha() == 1.0f) {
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
        me2 me2Var = this.P2;
        int i = currentTime - me2Var.b.record_start_date;
        boolean z = me2Var.w;
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(pl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    @Override // ly0
    public final void E() {
        LaunchActivity launchActivity;
        me2 me2Var;
        me2 me2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ab5 ab5Var = this.P3;
        if (ab5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ge5) arrayList2.get(i)).f();
                ab5Var.removeView((View) arrayList2.get(i));
                ((ge5) arrayList2.get(i)).e();
                ((ge5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ab5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ab5Var);
            }
        }
        uc6 uc6Var = this.h3;
        if (uc6Var.d) {
            uc6Var.d = false;
            Thread thread = uc6Var.e;
            if (thread != null) {
                thread.interrupt();
                uc6Var.e = null;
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
        ne5.k(getContext());
        me2 me2Var3 = this.P2;
        if (me2Var3 != null) {
            ArrayList arrayList3 = me2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            me2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (me2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = me2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (me2Var2 = sharedInstance.groupCall) == null || (groupCall = me2Var2.b) == null || groupCall.id != j) {
            es7.e().a(new ec5(j, launchActivity2, k5Var), es7.u2);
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
        tb5 tb5Var = this.G1;
        if ((tb5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (tb5Var == null) {
                return;
            }
        }
        if (!z) {
            sa5 sa5Var = this.k4;
            pl.r(sa5Var);
            sa5Var.run();
            me2 me2Var = this.P2;
            nc5 nc5Var = this.F1;
            if (me2Var == null || me2Var.k()) {
                nc5Var.setVisibility(4);
            } else {
                nc5Var.setVisibility(0);
            }
            boolean W = oe2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(qf6.M0(2131743124, null));
            } else {
                a8Var.setText(qf6.M0(2131743031, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (k63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            k63 k63Var = k63.f;
            this.L2 = k63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * k63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        tb5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        mc5 mc5Var = this.K1;
        mc5Var.setAlpha(f);
        mc5Var.setScaleX(interpolation);
        mc5Var.setScaleY(interpolation);
        rb5 rb5Var = this.I1;
        rb5Var.setScaleX(f3);
        rb5Var.setScaleY(f3);
        rb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != tb5Var.getVisibility()) {
            tb5Var.setVisibility(i);
            rb5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        nb5 nb5Var = this.u1;
        nb5Var.setAlpha(f);
        mb5 mb5Var = this.v1;
        mb5Var.setAlpha(f);
        if (nb5Var.getVisibility() != i) {
            nb5Var.setVisibility(i);
            mb5Var.setVisibility(i);
            if (i == 8) {
                kb5 kb5Var = this.w1;
                if (kb5Var.isFocused()) {
                    kb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        nsc nscVar = this.o1;
        if (nscVar == null || nscVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        na5 na5Var = this.k1;
        if (sharedInstance == null) {
            nscVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, qf6.M0(2131743073, null), false, z);
            boolean z2 = oe2.t0(this.O2) || (oe2.N(this.O2) && oe2.w(3, this.O2));
            gd5 gd5Var = (gd5) na5Var.c.get(nscVar);
            if (gd5Var != null) {
                gd5Var.d.a(z2, z);
                nscVar.setEnabled(z2);
            }
            nscVar.b(true, false);
            return;
        }
        gd5 gd5Var2 = (gd5) na5Var.c.get(nscVar);
        if (gd5Var2 != null) {
            gd5Var2.d.a(true, z);
            nscVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            nscVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, qf6.M0(2131743139, null), false, z);
        } else if (z4) {
            nscVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, qf6.M0(2131742875, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            nscVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, qf6.M0(2131743137, null), false, z);
        } else {
            nscVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, qf6.M0(2131742875, null), false, z);
        }
        nscVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            pl.N3(this.Q1, i);
        }
        nsc nscVar2 = this.m1;
        if (nscVar2.getVisibility() == 0) {
            nscVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            nscVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        s99 s99Var = this.z1;
        if (s99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            s99Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            s99 s99Var2 = this.z1;
            if (s99Var2.O0 || f != 1.0f) {
                return;
            }
            s99Var2.O0 = true;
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
        nsc nscVar;
        nsc nscVar2;
        nsc nscVar3;
        boolean z10;
        me2 me2Var = this.P2;
        nsc nscVar4 = this.p1;
        int i3 = 6;
        if (me2Var == null || me2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            nscVar4.c(R.drawable.calls_decline, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, qf6.M0(2131751998, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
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
                ab5 ab5Var = this.P3;
                int i6 = i5 + ((ab5Var == null && ab5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                nsc nscVar5 = this.n1;
                if (z5) {
                    nscVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, qf6.M0(2131743125, null), !z11, z);
                    nscVar5.b(true, false);
                }
                nsc nscVar6 = this.l1;
                if (i2 != 0) {
                    nscVar6.c(0, -1, 0, 1.0f, true, qf6.M0(2131743042, null), false, false);
                    nscVar6.b(true, false);
                }
                nsc nscVar7 = this.m1;
                if (z8) {
                    nscVar = nscVar6;
                    nscVar2 = nscVar5;
                    nscVar3 = nscVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        pl.N3(this.Q1, i7);
                    }
                    nscVar2 = nscVar5;
                    nscVar = nscVar6;
                    nscVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    nscVar3 = nscVar7;
                    z10 = z;
                    nscVar3.b(T0() != 1, z10);
                }
                nsc nscVar8 = nscVar3;
                nscVar4.c(R.drawable.calls_decline, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, qf6.M0(2131743000, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                nscVar2.d(true, z10);
                nscVar.d(true, z10);
                nscVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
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
        ab5 ab5Var2 = this.P3;
        int i62 = i52 + ((ab5Var2 == null && ab5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        nsc nscVar52 = this.n1;
        if (z5) {
        }
        nsc nscVar62 = this.l1;
        if (i2 != 0) {
        }
        nsc nscVar72 = this.m1;
        if (z8) {
        }
        nsc nscVar82 = nscVar3;
        nscVar4.c(R.drawable.calls_decline, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, qf6.M0(2131743000, null), false, false);
        if (z9) {
            F1(false);
        }
        nscVar2.d(true, z10);
        nscVar.d(true, z10);
        nscVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        na5 na5Var = this.k1;
        if (z) {
            na5Var.setTranslationX(0.0f);
            na5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            na5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            na5Var.setTranslationY(0.0f);
        } else {
            na5Var.setTranslationX(0.0f);
            na5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        yb5 yb5Var = this.D1;
        if (yb5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                ab5 ab5Var = this.P3;
                ab5Var.getClass();
                if (ab5Var.x.get(u87.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long C1 = u87.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = ah7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = ah7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(mhc.k(user, true), new zdc(pl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new zdc(pl.o()), 0);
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
            String J0 = qf6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            yb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        yb5Var.getSubtitleTextView().k(qf6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            yb5Var.invalidate();
            yb5Var.getSubtitleTextView().setPivotX(0.0f);
            yb5Var.getSubtitleTextView().setPivotY(yb5Var.getMeasuredHeight() >> 1);
            yb5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            pl.T3(yb5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        wa5 wa5Var = this.a4;
        if (z) {
            wa5Var.setTranslationX(0.0f);
            wa5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            wa5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            wa5Var.setTranslationY(0.0f);
        } else {
            wa5Var.setTranslationX(0.0f);
            wa5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        me2 me2Var = this.P2;
        ra5 ra5Var = this.T2;
        if (me2Var == null) {
            if (oe2.W(this.O2)) {
                ra5Var.b(qf6.M0(2131743098, null), z);
                return;
            } else {
                ra5Var.b(qf6.M0(2131742977, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(me2Var.b.title);
        yb5 yb5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(yb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                yb5 yb5Var2 = this.D1;
                if (z) {
                    yb5Var2.R(chat2.title, true, 180L, null);
                    yb5Var.getTitleTextView().setOnClickListener(new q95(this, (byte) 8));
                } else {
                    yb5Var2.setTitle(chat2.title);
                }
                if (!oe2.W(this.O2)) {
                    ra5Var.b(qf6.M0(2131742942, null), z);
                } else if (d1()) {
                    ra5Var.b(this.O2.title, z);
                } else {
                    ra5Var.b(qf6.M0(2131743083, null), z);
                }
            } else if (this.O2 == null) {
                yb5Var.setTitle(qf6.M0(2131751780, null));
                ra5Var.b(qf6.M0(2131751780, null), z);
            }
        } else if (!this.P2.b.title.equals(yb5Var.getTitle())) {
            me2 me2Var2 = this.P2;
            yb5 yb5Var3 = this.D1;
            if (z) {
                yb5Var3.R(me2Var2.b.title, true, 180L, null);
                yb5Var.getTitleTextView().setOnClickListener(new q95(this, (byte) 7));
            } else {
                yb5Var3.setTitle(me2Var2.b.title);
            }
            ra5Var.b(this.P2.b.title, z);
        }
        ura titleTextView = yb5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                ra5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                ra5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new cd5(titleTextView));
            TextView textView = ra5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new cd5(textView), (Drawable) null);
            TextView nextTextView = ra5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new cd5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        n9d n9dVar = this.s3;
        float T1 = pl.T1(r5 ? (1.0f - this.n5.e) * pl.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * pl.M(94.0f)) - (pl.M(104.0f) * this.P3.c)) - pl.M(91.0f), -((n9dVar.d() - this.b.getPaddingBottom()) + f + (pl.M(68.0f) * this.l5.e) + pl.M(10.0f)), n9dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pl.M(250.0f));
        xc6 xc6Var = this.g3;
        if (xc6Var != null) {
            i = xc6Var.getContentHeight();
            xc6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f2 = i;
        zd5 zd5Var = this.R1;
        zd5Var.setTranslationY(T1 - f2);
        zd5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        y21 y21Var;
        if (this.E != null) {
            int M = pl.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - pl.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(pl.T1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + pl.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            u31 u31Var = u31.x;
            if (u31Var == null || (y21Var = u31Var.e) == null || y21Var.getParent() == null || y21Var.getParent().getParent() != this.E) {
                return;
            }
            y21Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * pl.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float T1 = pl.T1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(T1);
        imageView.setScaleY(pl.T1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float T12 = pl.T1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(T12);
        imageView2.setScaleY(pl.T1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        ge5 ge5Var = this.K4;
        if (ge5Var != null) {
            ge5Var.a.setRoundCorners(pl.M(8.0f));
            ge5 ge5Var2 = this.K4;
            ge5Var2.h = false;
            ge5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        vf5 vf5Var = this.I4;
        if (vf5Var != null && !this.M4 && vf5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        vf5 vf5Var2 = this.I4;
        if (vf5Var2 != null) {
            vf5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        kd5 kd5Var = this.L4;
        if (kd5Var != null) {
            kd5Var.getAvatarImageView().setAlpha(1.0f);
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

    @Override // ly0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = wtb.Bh;
            iArr[0] = wtb.w0(null, i2, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.Ch, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = wtb.w0(null, wtb.Ah, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.ph, false), wtb.w0(null, wtb.qh, false));
            iArr[2] = wtb.w0(null, wtb.oh, false);
        } else if (i == 1) {
            iArr[0] = wtb.w0(null, wtb.xh, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.sh, false), wtb.w0(null, wtb.th, false));
            iArr[2] = wtb.w0(null, wtb.rh, false);
        } else if (c1(i)) {
            iArr[0] = wtb.w0(null, wtb.bi, false);
            iArr[1] = wtb.w0(null, wtb.ci, false);
            iArr[2] = wtb.w0(null, wtb.di, false);
        } else {
            int i3 = wtb.Bh;
            iArr[0] = wtb.w0(null, i3, false);
            iArr[1] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.Dh, false), wtb.w0(null, wtb.Eh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = mo2.f(0.5f, wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false));
        } else if (i == 1) {
            iArr[3] = mo2.f(0.75f, wtb.w0(null, wtb.sh, false), mo2.f(0.5f, wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)));
        } else {
            iArr[3] = mo2.f(0.5f, wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(ne2 ne2Var) {
        ne2 ne2Var2;
        if (ne2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ab5 ab5Var = this.P3;
            if (ab5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            nc5 nc5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    nc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (ne2Var == null) {
                    if (nc5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = nc5Var.getViewTreeObserver();
                        cc5 cc5Var = new cc5(this, b);
                        this.e4 = cc5Var;
                        viewTreeObserver.addOnPreDrawListener(cc5Var);
                        return;
                    }
                    nc5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = nc5Var.getViewTreeObserver();
                    cc5 cc5Var2 = new cc5(this, objArr == true ? 1 : 0);
                    this.e4 = cc5Var2;
                    viewTreeObserver2.addOnPreDrawListener(cc5Var2);
                    return;
                }
                wa5 wa5Var = this.a4;
                if (wa5Var.getVisibility() == 0) {
                    ab5Var.h(ne2Var);
                    pl.X3(wa5Var);
                    return;
                }
                wa5Var.setVisibility(0);
                ld5 ld5Var = this.d4;
                ld5Var.G(wa5Var, false);
                this.h2 = true;
                if (!ab5Var.b) {
                    ArrayList arrayList = ld5Var.e;
                    w86 w86Var = (w86) wa5Var.getLayoutManager();
                    if (w86Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((ne2) arrayList.get(i)).equals(ne2Var)) {
                                w86Var.g1(i, pl.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = nc5Var.getViewTreeObserver();
                z zVar = new z(this, ne2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                nc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            of5 of5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (ne2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    ge5 ge5Var = (ge5) arrayList4.get(i2);
                    md5 md5Var = ge5Var.c;
                    if (md5Var != null) {
                        md5Var.setRenderer(null);
                        kd5 kd5Var = ge5Var.d;
                        if (kd5Var != null) {
                            kd5Var.setRenderer(null);
                        }
                        md5 md5Var2 = ge5Var.e;
                        if (md5Var2 != null) {
                            md5Var2.setRenderer(null);
                        }
                        arrayList2.add(ge5Var.x);
                        ge5Var.b(false);
                        ge5Var.animate().alpha(0.0f).setListener(new xb5(this, ge5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                of5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ge5 ge5Var2 = (ge5) arrayList4.get(i3);
                    if (ge5Var2.e != null && ((ne2Var2 = ge5Var2.x) == null || !ne2Var2.equals(ne2Var))) {
                        arrayList2.add(ge5Var2.x);
                        ge5Var2.b(false);
                        kd5 kd5Var2 = ge5Var2.d;
                        if (kd5Var2 != null) {
                            kd5Var2.setRenderer(null);
                        }
                        md5 md5Var3 = ge5Var2.c;
                        if (md5Var3 != null) {
                            md5Var3.setRenderer(null);
                        }
                        ge5Var2.animate().alpha(0.0f).setListener(new xb5(this, ge5Var2, b));
                    }
                }
                this.B4 = true;
                of5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    pl.e3(new ji4(this, arrayList2, (byte) 20));
                }
            }
            boolean z2 = !ab5Var.b;
            ViewTreeObserver viewTreeObserver4 = nc5Var.getViewTreeObserver();
            iq1 iq1Var = new iq1(this, ne2Var, z2);
            this.e4 = iq1Var;
            viewTreeObserver4.addOnPreDrawListener(iq1Var);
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
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !oe2.t0(M0)) {
            TLRPC.ChatFull N0 = ah7.s1(i2).N0(U0());
            String K = oe2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? x07.o(ah7.s1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ah7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new xj1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                me2 me2Var = this.P2;
                exportgroupcallinvite.call = me2Var.h(me2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new z95(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ab5 ab5Var = this.P3;
            if (ab5Var.b) {
                return ab5Var.getUndoView();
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
        me2 me2Var = this.P2;
        if (me2Var == null) {
            me2 me2Var2 = sharedInstance.groupCall;
            this.P2 = me2Var2;
            this.d4.c = me2Var2;
            this.P3.setGroupCall(me2Var2);
            me2Var = this.P2;
            this.c4.c = me2Var;
        }
        byte b = 0;
        zd5 zd5Var = this.R1;
        if (zd5Var != null) {
            zd5Var.H0(this.j1.a, me2Var.h(false));
        }
        this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        mc5 mc5Var = this.K1;
        if (mc5Var == null || mc5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, wtb.w0(null, wtb.uh, false), 0.3f, false, qf6.M0(2131743000, null), false, true);
        F1(true);
        this.n3.setText(qf6.M0(oe2.W(this.O2) ? 2131743117 : 2131743016, null));
        nc5 nc5Var = this.F1;
        nc5Var.setVisibility(0);
        r7 r7Var = this.Y2;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nc5Var, (Property<nc5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nc5Var, (Property<nc5, Float>) View.TRANSLATION_Y, pl.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property, 0.0f);
        ura uraVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, 0.0f);
        ura uraVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property2, 0.0f), ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property3, 0.0f), ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(k63.g);
        animatorSet.addListener(new dc5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                qd[] qdVarArr = {new qd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                me2 me2Var = this.P2;
                invitetogroupcall.call = me2Var.h(me2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new ea5(this, j, qdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    pl.f3(new fa5(this, qdVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = pl.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - pl.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        me2 me2Var = this.P2;
        return me2Var != null && me2Var.b.rtmp_stream;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        ne2 ne2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = es7.v2;
        nc5 nc5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            me2 me2Var = this.P2;
            if (me2Var == null || me2Var.b.id != l.longValue()) {
                return;
            }
            me2 me2Var2 = this.P2;
            if (me2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !me2Var2.k())) {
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
                    ve4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                pl.f3(new s95(this, b4), 3000L);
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
            int childCount = nc5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = nc5Var.getChildAt(i5);
                if (childAt instanceof vf5) {
                    ((vf5) childAt).a(true, false);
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
                        ArrayList arrayList = ah7.s1(k5Var.a).y;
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
                    if (vh3.D(longValue)) {
                        TLRPC.User X1 = ah7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || mhc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ah7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !oe2.r0(M0) || M0.verified || i4 != 0) {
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
        if (i == es7.x2) {
            ab5 ab5Var = this.P3;
            if (ab5Var.b && this.P2 != null) {
                boolean c = ab5Var.c();
                me2 me2Var3 = this.P2;
                if (me2Var3 != null && ab5Var.b && (ne2Var = ab5Var.e) != null && me2Var3.d.f(u87.C1(ne2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ne2 ne2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        ne2 ne2Var3 = (ne2) arrayList2.get(i4);
                        if (this.P2.P.g(u87.C1(ne2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ne2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ab5Var.d != u87.C1(groupCallParticipant3.peer)) {
                                ne2Var2 = ne2Var3;
                            }
                        }
                        i4++;
                    }
                    if (ne2Var2 != null) {
                        Q0(ne2Var2);
                    }
                }
            }
            ab5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == es7.Q4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == es7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = rj.K(getContext(), qf6.M0(2131742942, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? oe2.W(this.O2) ? qf6.M0(2131743088, null) : qf6.M0(2131742955, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? oe2.W(this.O2) ? qf6.M0(2131743114, null) : qf6.M0(2131743006, null) : a10.k(new StringBuilder(qf6.M0(2131751062, null)), "\n", str));
                K.i(new y95(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == es7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = u87.C1(this.q2);
            me2 me2Var4 = this.P2;
            if (me2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) me2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            pl.X3(nc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(qf6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743142 : 2131743052, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == es7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == es7.A2) {
            int childCount2 = nc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                pd9 H = nc5Var.H(nc5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof vf5) {
                        vf5 vf5Var = (vf5) view;
                        if (vf5Var.getParticipant() != null) {
                            vf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == es7.E0) {
            Long l3 = (Long) objArr[0];
            long C12 = u87.C1(this.q2);
            if (this.P2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            pl.X3(nc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(qf6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743143 : 2131743053, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == es7.j0) {
            y0(true);
            pl.X3(nc5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = ah7.u5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            pl.X3(nc5Var);
            return;
        }
        if (i == es7.y2) {
            wb5 wb5Var = this.p2;
            if (wb5Var != null) {
                wb5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == es7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            tc5 tc5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            tc5Var.b(strArr);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        nh5 nh5Var = this.u3;
        if (nh5Var != null) {
            nh5Var.dismiss();
        }
        this.h2 = true;
        es7.e().k(es7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        es7.f(i).n(this, es7.M0);
        es7.f(i2).n(this, es7.v2);
        es7.f(i2).n(this, es7.T);
        es7.f(i2).n(this, es7.u1);
        es7.f(i2).n(this, es7.A2);
        es7.f(i2).n(this, es7.E0);
        es7.f(i2).n(this, es7.j0);
        es7.f(i2).n(this, 2);
        es7.f(i2).n(this, es7.y2);
        es7.f(i2).n(this, es7.x2);
        es7.f(i2).n(this, es7.T3);
        es7.e().n(this, es7.Q4);
        es7.e().n(this, es7.C2);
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

    public final void e1(LaunchActivity launchActivity, me2 me2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final le2 le2Var;
        if (view instanceof md5) {
            Q0(((md5) view).getParticipant());
            return;
        }
        if (view instanceof vf5) {
            v1((vf5) view);
            return;
        }
        boolean z2 = view instanceof nd5;
        final byte b = 0;
        final byte b2 = 1;
        ad5 ad5Var = this.E1;
        if (!z2) {
            if (i != ad5Var.x) {
                if (i != ad5Var.y) {
                    if (i == ad5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                me2 me2Var2 = this.P2;
                if (me2Var2 == null || me2Var2.b == null) {
                    return;
                }
                thc thcVar = new thc(launchActivity, this.a, new w73());
                me2 me2Var3 = this.P2;
                thcVar.o2.addAll(me2Var3 != null ? (Collection) Collection.-EL.stream(me2Var3.e).map(new x00((byte) 8)).collect(Collectors.toSet()) : null);
                thcVar.a1(false, true);
                thcVar.n2 = new s95(this, (byte) 9);
                thcVar.a1(false, true);
                thcVar.p2 = new hg2((Object) this, (Object) me2Var, (byte) 25);
                thcVar.show();
                return;
            }
            if (oe2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && oe2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = ah7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                me2 me2Var4 = this.P2;
                nh5 nh5Var = new nh5(context, i2, chat2, N0, me2Var4.d, me2Var4.n);
                this.u3 = nh5Var;
                nh5Var.setOnDismissListener(new y95(this, (byte) 3));
                nh5 nh5Var2 = this.u3;
                nh5Var2.W1 = new ja5(this);
                nh5Var2.show();
                return;
            }
            return;
        }
        nd5 nd5Var = (nd5) view;
        if (nd5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", nd5Var.getUser().id);
                if (nd5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - ad5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - ad5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - ad5Var.f;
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
                    if (!z || (le2Var = (le2) this.P2.k.get(l)) == null) {
                    }
                    dy5 I = dy5.I(this.c, this.H0, nd5Var);
                    I.l(R.drawable.msg_endcall, qf6.M0(2131749206, null), new Runnable(this) { // from class: ca5
                        public final /* synthetic */ fd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            le2 le2Var2 = le2Var;
                            final fd5 fd5Var = this.b;
                            final byte b5 = 1;
                            fd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = le2Var2.a;
                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: da5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            fd5 fd5Var2 = fd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    me2 me2Var5 = fd5Var.P2;
                                    if (me2Var5 != null) {
                                        le2Var2.b = false;
                                        me2Var5.k.put(l2, le2Var2);
                                        fd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = le2Var2.a;
                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: da5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            fd5 fd5Var2 = fd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(le2Var2.a));
                                    ah7.s1(fd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    me2 me2Var6 = fd5Var.P2;
                                    if (me2Var6 != null) {
                                        me2Var6.j.remove(l2);
                                        fd5Var.P2.n.remove(l2);
                                        fd5Var.P2.k.remove(l2);
                                        fd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, le2Var.a());
                    I.b(R.drawable.msg_remove, qf6.M0(2131749217, null), new Runnable(this) { // from class: ca5
                        public final /* synthetic */ fd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            le2 le2Var2 = le2Var;
                            final fd5 fd5Var = this.b;
                            final byte b5 = 1;
                            fd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = le2Var2.a;
                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: da5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            fd5 fd5Var2 = fd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    me2 me2Var5 = fd5Var.P2;
                                    if (me2Var5 != null) {
                                        le2Var2.b = false;
                                        me2Var5.k.put(l2, le2Var2);
                                        fd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = le2Var2.a;
                                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: da5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            fd5 fd5Var2 = fd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        fd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ah7.s1(fd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(le2Var2.a));
                                    ah7.s1(fd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    me2 me2Var6 = fd5Var.P2;
                                    if (me2Var6 != null) {
                                        me2Var6.j.remove(l2);
                                        fd5Var.P2.n.remove(l2);
                                        fd5Var.P2.k.remove(l2);
                                        fd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(wtb.c0(pl.M(8.0f), pl.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - ad5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - ad5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // ly0
    public final boolean f0() {
        p5 = true;
        es7.e().k(es7.E2, new Object[0]);
        ne5.k(getContext());
        return false;
    }

    public final void f1(ly0 ly0Var, qd qdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof cw1) {
            boolean ea = ((cw1) eVar).ea();
            this.m2 = true;
            this.n2 = true;
            pl.f3(new tg((Object) ly0Var, (Object) editTextBoldCursor, z, (Object) qdVar, (byte) 19), ea ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (ly0Var != null) {
            ly0Var.r0(true);
        } else if (qdVar != null) {
            qdVar.k(true);
        }
        if (z) {
            pl.f3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(false);
        }
        lc5 lc5Var = this.A1;
        e2d e2dVar = lc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(false);
        }
        lc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        wa5 wa5Var = this.a4;
        if (wa5Var.getVisibility() == 0) {
            this.d4.G(wa5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(true);
        }
        lc5 lc5Var = this.A1;
        e2d e2dVar = lc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(true);
        }
        lc5Var.G = false;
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
            pl.g(str);
            if (pl.E3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof cw1) {
                z3 = ((cw1) eVar).ea();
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
                    str5 = oe2.W(this.O2) ? qf6.a0("VoipChannelInviteText", null, 2131743116, str4) : qf6.a0("VoipGroupInviteText", null, 2131743008, str4);
                }
                fc5 fc5Var = new fc5(this, getContext(), str5, str3, str4, str3);
                this.g2 = fc5Var;
                fc5Var.j2 = new oz3((Object) this, (byte) 10);
                fc5Var.setOnDismissListener(new y95(this, (byte) 2));
                pl.f3(new s95(this, (byte) 7), !z3 ? 200L : 0L);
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
        fc5 fc5Var2 = new fc5(this, getContext(), str5, str3, str4, str3);
        this.g2 = fc5Var2;
        fc5Var2.j2 = new oz3((Object) this, (byte) 10);
        fc5Var2.setOnDismissListener(new y95(this, (byte) 2));
        pl.f3(new s95(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        me2 me2Var = this.P2;
        if (me2Var == null || me2Var.b == null) {
            return;
        }
        qd qdVar = new qd(3, null, getContext());
        qdVar.q(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new wrc(this, qdVar, exportgroupcallinvite, (byte) 1));
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(wtb.w0(null, wtb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = wtb.Yg;
                r7Var.O(wtb.w0(null, i, false), false);
                r7Var.O(wtb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(wtb.w0(null, wtb.Vg, false));
            }
            int w0 = wtb.w0(null, wtb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, wtb.w0(null, wtb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], java.lang.String, nd, stb] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, stb] */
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
            TLObject X1 = j > 0 ? ah7.s1(k5Var.a).X1(Long.valueOf(j)) : ah7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                int i5 = wtb.gh;
                qd qdVar = alertDialog$Builder.a;
                qdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = wtb.Yg;
                uub.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((qf6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.s(pl.M(12.0f));
                bf0 bf0Var = new bf0(getContext());
                bf0Var.setRoundRadius(pl.M(20.0f));
                frameLayout2.addView(bf0Var, sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                pc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    bf0Var.g(user, pc0Var);
                    str = mhc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                zt2.t(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((qf6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(qf6.M0(2131743038, null));
                    ep9.q(null, null, 2131743039, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(qf6.M0(2131743057, null));
                    ep9.q(null, null, 2131743058, new Object[]{str}, textView2);
                } else {
                    textView3.setText(qf6.M0(2131742981, null));
                    if (oe2.W(this.O2)) {
                        ep9.q(null, null, 2131743100, new Object[]{str, str5}, textView2);
                    } else {
                        ep9.q(null, null, 2131742982, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = qf6.a0;
                frameLayout2.addView(textView3, sye.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(qf6.M0(2131742947, null), new y54(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(qf6.M0(2131743040, null), new ot0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(qf6.M0(2131752562, r12), r12);
                qdVar.j(wtb.w0(r12, wtb.lh, false));
                qdVar.show();
                if (i != 2 || (textView = (TextView) qdVar.c(-1)) == null) {
                    return;
                }
                uub.X(textView, wtb.mh, r12);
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
                this.X1.t0(new cw1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.N0(this.a);
                e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                if ((eVar instanceof cw1) && ((cw1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.t0(new cw1(bundle2));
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
                ur5 ur5Var = this.W3;
                if (ur5Var == null || !ur5Var.g()) {
                    TLRPC.User f = ygc.h(k5Var.a).f();
                    ur5 ur5Var2 = new ur5(0, true, true);
                    this.W3 = ur5Var2;
                    ur5Var2.I = true;
                    ur5Var2.S = true;
                    ur5Var2.H = true;
                    ur5Var2.K = true;
                    ur5Var2.T = true;
                    ur5Var2.a = this.X1.N().getLastFragment();
                    ur5 ur5Var3 = this.W3;
                    pc5 pc5Var = new pc5(this, j);
                    this.X3 = pc5Var;
                    ur5Var3.b = pc5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    ur5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new s95(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = rj.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? qf6.M0(2131743404, null) : qf6.M0(2131751416, null);
                final qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M0;
                qdVar2.U = qf6.M0(j > 0 ? 2131743032 : 2131751419, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (ah7.s1(i7).N0(j2) == null) {
                        ah7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = wtb.Yg;
                uub.X(editText2, i8, null);
                editText2.setHint(j > 0 ? qf6.M0(2131743404, null) : qf6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(wtb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : es7.d4;
                ei eiVar = new ei(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = eiVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(wtb.w0(null, wtb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, sye.d(20, 20.0f, qf6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(qf6.a0 ? pl.M(24.0f) : 0, pl.M(8.0f), qf6.a0 ? 0 : pl.M(24.0f), pl.M(8.0f));
                editText2.addTextChangedListener(new fi(i9, numberTextView));
                pl.V3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final tf tfVar = new tf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(qf6.M0(2131745659, null), tfVar);
                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                qdVar2.O = new ef(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, sye.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                pl.G3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: uf
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            qd qdVar3 = qdVar2;
                            if (qdVar3.isShowing()) {
                                tfVar.n(qdVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                qdVar2.j(wtb.w0(null, wtb.lh, false));
                qdVar2.show();
                qdVar2.o(wtb.w0(null, i8, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, oe2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = rj.a;
            if (vh3.D(j)) {
                TLRPC.User X12 = ah7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = ah7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743051;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743050;
            }
            String M02 = qf6.M0(i3, r15);
            qd qdVar3 = alertDialog$Builder3.a;
            qdVar3.S = M02;
            LinearLayout i11 = ep9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = wtb.Yg;
            uub.X(editText3, i12, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(qf6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743049;
            }
            editText3.setHint(qf6.M0(i4, str4));
            editText3.setBackground(wtb.T(context2));
            editText3.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                uub.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(qf6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(qf6.M0(2131748775, null));
                editText.setBackground(wtb.T(context2));
                editText.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            } else {
                editText = null;
            }
            pl.G3(editText3);
            i11.addView(editText3, sye.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, sye.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(i11);
            EditText editText4 = editText;
            of ofVar = new of(editText3, j, i10, editText4);
            alertDialog$Builder3.j(qf6.M0(2131745659, null), ofVar);
            alertDialog$Builder3.g(qf6.M0(2131752562, null), null);
            byte b3 = 0;
            qdVar3.O = new pf(editText3, editText4, b3);
            qdVar3.j(wtb.w0(null, wtb.lh, false));
            qdVar3.show();
            qdVar3.o(wtb.w0(null, i12, false));
            qf qfVar = new qf(qdVar3, ofVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(qfVar);
            } else {
                editText3.setOnEditorActionListener(qfVar);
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
    public final void n1(boolean z, vf5 vf5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        ge5 ge5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        ge5 ge5Var2;
        ge5 ge5Var3;
        float paddingLeft = this.b.getPaddingLeft() + pl.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + pl.M(14.0f);
        boolean z3 = this.M4;
        cb5 cb5Var = this.h1;
        nc5 nc5Var = this.F1;
        if (z3) {
            f2 = (nc5Var.getX() + (vf5Var.getX() + vf5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (nc5Var.getY() + (vf5Var.getY() + vf5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = vf5Var.getAvatarImageView().getMeasuredHeight() / nc5Var.getMeasuredWidth();
            i = (int) ((vf5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (cb5Var.E0.k(cb5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            md5 md5Var = this.J4;
            ab5 ab5Var = this.P3;
            if (md5Var == null || !z2) {
                kd5 kd5Var = this.L4;
                if (kd5Var != null) {
                    ge5 ge5Var4 = this.K4;
                    wa5 wa5Var = this.a4;
                    if (ge5Var4 == null) {
                        float x = (ab5Var.getX() + (wa5Var.getX() + (this.L4.getX() + kd5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ab5Var.getY() + (wa5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / nc5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (ge5Var = this.K4) != null) {
                            ge5Var.invalidate();
                            ab5Var.invalidate();
                            ge5 ge5Var5 = this.K4;
                            ge5Var5.h = false;
                            ge5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (ab5Var.getX() + (wa5Var.getX() + kd5Var.getX())) - paddingLeft;
                        f = (ab5Var.getY() + (wa5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    ge5Var.invalidate();
                    ab5Var.invalidate();
                    ge5 ge5Var52 = this.K4;
                    ge5Var52.h = false;
                    ge5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (nc5Var.getX() + md5Var.getX()) - paddingLeft;
                f = ((nc5Var.getY() + this.J4.getY()) + pl.M(2.0f)) - paddingTop;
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
        bb5 bb5Var = this.p4;
        if (z) {
            eb5 eb5Var = this.o4;
            eb5Var.setScaleX(f7);
            eb5Var.setScaleY(f7);
            eb5Var.setTranslationX(f2);
            eb5Var.setTranslationY(f6);
            bb5Var.setAlpha(0.0f);
        }
        cb5Var.N(i2, i2);
        if (this.V3) {
            gb5 gb5Var = this.Q3;
            if (z) {
                gb5Var.setAlpha(0.0f);
            }
            op8.s(gb5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        op8.s(bb5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (ge5Var3 = this.K4) != null) {
            ge5Var3.h = false;
            ge5Var3.j(true);
            if (cb5Var.E0.k(cb5Var.getCurrentItem()) != 0) {
                ce5 ce5Var = this.K4.a;
                ce5Var.F = false;
                c = 0;
                ce5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v95
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        fd5 fd5Var = fd5.this;
                        fd5Var.S3 = floatValue;
                        fd5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        eb5 eb5Var2 = fd5Var.o4;
                        eb5Var2.setScaleX(f8);
                        eb5Var2.setScaleY(f8);
                        eb5Var2.setTranslationX((1.0f - fd5Var.S3) * f2);
                        eb5Var2.setTranslationY((1.0f - fd5Var.S3) * f6);
                        if (!fd5Var.V3) {
                            fd5Var.H4.setAlpha((int) (fd5Var.S3 * 100.0f));
                        }
                        ge5 ge5Var6 = fd5Var.K4;
                        if (ge5Var6 != null) {
                            ge5Var6.a.setRoundCorners((1.0f - fd5Var.S3) * pl.M(8.0f));
                        }
                        eb5Var2.invalidate();
                        fd5Var.b.invalidate();
                        cb5 cb5Var2 = fd5Var.h1;
                        int i3 = (int) ((1.0f - fd5Var.S3) * i2);
                        cb5Var2.N(i3, i3);
                    }
                });
                this.O4 = es7.f(this.j1.a).p(new int[]{es7.b0, es7.Y1, es7.C}, this.O4, true);
                ge5Var2 = this.J4 != null ? this.K4 : null;
                if (ge5Var2 != null) {
                    ge5Var2.f = true;
                }
                ofFloat.addListener(new dx((Object) this, (Object) ge5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(k63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(k63.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    ce5 ce5Var2 = this.K4.a;
                    if (ce5Var2.F) {
                        ce5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v95
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd5 fd5Var = fd5.this;
                fd5Var.S3 = floatValue;
                fd5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                eb5 eb5Var2 = fd5Var.o4;
                eb5Var2.setScaleX(f8);
                eb5Var2.setScaleY(f8);
                eb5Var2.setTranslationX((1.0f - fd5Var.S3) * f2);
                eb5Var2.setTranslationY((1.0f - fd5Var.S3) * f6);
                if (!fd5Var.V3) {
                    fd5Var.H4.setAlpha((int) (fd5Var.S3 * 100.0f));
                }
                ge5 ge5Var6 = fd5Var.K4;
                if (ge5Var6 != null) {
                    ge5Var6.a.setRoundCorners((1.0f - fd5Var.S3) * pl.M(8.0f));
                }
                eb5Var2.invalidate();
                fd5Var.b.invalidate();
                cb5 cb5Var2 = fd5Var.h1;
                int i3 = (int) ((1.0f - fd5Var.S3) * i2);
                cb5Var2.N(i3, i3);
            }
        });
        this.O4 = es7.f(this.j1.a).p(new int[]{es7.b0, es7.Y1, es7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (ge5Var2 != null) {
        }
        ofFloat.addListener(new dx((Object) this, (Object) ge5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(k63.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        me2 me2Var = this.P2;
        if (me2Var == null || me2Var.b == null || (h = me2Var.h(me2Var.a)) == null) {
            return;
        }
        me2 me2Var2 = this.P2;
        long j = me2Var2.b.id;
        TLRPC.Peer peer = me2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? vh3.n(peer) : ygc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        nc5 nc5Var = this.F1;
        if (nc5Var.getVisibility() == 0) {
            pl.X3(nc5Var);
        }
        wa5 wa5Var = this.a4;
        if (wa5Var.getVisibility() == 0) {
            pl.X3(wa5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ge5) arrayList.get(i)).j(true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        wb5 wb5Var = this.p2;
        if (wb5Var != null) {
            wb5Var.a(false, false);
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
            ((ge5) arrayList.get(i)).j(true);
        }
        wb5 wb5Var = this.p2;
        if (wb5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        wb5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // ly0, android.app.Dialog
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
        ab5 ab5Var = this.P3;
        float max = Math.max(f, ab5Var == null ? 0.0f : ab5Var.c);
        int i = wtb.ah;
        int w0 = wtb.w0(null, i, false);
        int i2 = wtb.Xg;
        int S0 = pl.S0(f, 1.0f, w0, wtb.w0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = pl.S0(max, 1.0f, wtb.w0(null, i, false), wtb.w0(null, i2, false));
        int S02 = pl.S0(f, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.kh, false));
        tc5 tc5Var = this.e2;
        if (tc5Var != null) {
            tc5Var.j = S02;
            tb tbVar = tc5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        nc5 nc5Var = this.F1;
        nc5Var.setGlowColor(S02);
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
        int S03 = pl.S0(f, 1.0f, wtb.w0(null, wtb.uh, false), wtb.w0(null, wtb.vh, false));
        this.p1.a(S03, S03);
        int S04 = pl.S0(f, 1.0f, wtb.w0(null, wtb.ch, false), wtb.w0(null, wtb.fh, false));
        int S05 = pl.S0(f, 1.0f, wtb.w0(null, wtb.dh, false), wtb.w0(null, wtb.ih, false));
        int v0 = wtb.v0(wtb.Fi, this.H0);
        int childCount = nc5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = nc5Var.getChildAt(i4);
            if (childAt instanceof pf5) {
                pf5 pf5Var = (pf5) childAt;
                if (b1()) {
                    pf5Var.a(v0, v0);
                } else {
                    pf5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof vf5;
                yb5 yb5Var = this.D1;
                if (z) {
                    ((vf5) childAt).f(yb5Var.getTag() != null ? wtb.ih : wtb.dh, S05);
                } else if (childAt instanceof nd5) {
                    ((nd5) childAt).a(yb5Var.getTag() != null ? wtb.ih : wtb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        nc5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        me2 me2Var = this.P2;
        togglegroupcallsettings.call = me2Var.h(me2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new gg2(vq3Var, b), new ba5(this, b));
    }

    public final void r1(float f) {
        nc5 nc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        pd9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        me2 me2Var = this.P2;
        if (me2Var == null || (nc5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(u87.C1(this.q2))) == null) {
            return;
        }
        ab5 ab5Var = this.P3;
        if (ab5Var.b) {
            int i = 0;
            while (true) {
                wa5 wa5Var = this.a4;
                if (i >= wa5Var.getChildCount()) {
                    break;
                }
                kd5 kd5Var = (kd5) wa5Var.getChildAt(i);
                if (u87.C1(kd5Var.getParticipant().peer) == u87.C1(groupCallParticipant.peer)) {
                    kd5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = nc5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof vf5) {
                    ((vf5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ab5Var.i(groupCallParticipant, f * 15.0f);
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

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - pl.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        ab5 ab5Var = this.P3;
        ua5 ua5Var = this.U2;
        ra5 ra5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - pl.M(14.0f))));
            i = (int) (pl.M(pl.Q1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = dq1.v(min, 0.1f, 1.2f, 1.0f);
            ra5Var.setScaleX(Math.max(0.9f, v));
            ra5Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            ra5Var.setAlpha((1.0f - ab5Var.c) * Math.max(0.0f, f3));
            ua5Var.setScaleX(Math.max(0.9f, v));
            ua5Var.setScaleY(Math.max(0.9f, v));
            ua5Var.setAlpha((1.0f - ab5Var.c) * Math.max(0.0f, f3));
        } else {
            ra5Var.setScaleX(1.0f);
            ra5Var.setScaleY(1.0f);
            ra5Var.setAlpha(1.0f - ab5Var.c);
            ua5Var.setScaleX(1.0f);
            ua5Var.setScaleY(1.0f);
            ua5Var.setAlpha(1.0f - ab5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        tb5 tb5Var = this.G1;
        if (tb5Var != null) {
            tb5Var.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (oe2.w(2, r35.O2) != false) goto L183;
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
        vf5 vf5Var;
        dd5 dd5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        er5 m;
        er5 m2;
        boolean z2;
        pc5 pc5Var;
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
            ic5 ic5Var = this.Q4;
            if (ic5Var != null) {
                ic5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof md5) {
                md5 md5Var = (md5) view;
                if (md5Var.getParticipant() != this.P2.z) {
                    vf5Var = new vf5(md5Var.getContext());
                    vf5Var.e(this.j1, md5Var.getParticipant().a, this.P2, u87.C1(this.q2), null, false);
                    cm cmVar = vf5Var.s;
                    if (cmVar != null) {
                        cmVar.f();
                    }
                    this.M4 = false;
                    this.J4 = md5Var;
                    this.K4 = md5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(vf5Var, sye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (vf5Var != null) {
                        boolean z4 = (q5 || r5 || pl.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = vf5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new rq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new t95(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            hc5 hc5Var = new hc5(getContext(), linearLayout, linearLayout2);
                            hc5Var.setMinimumWidth(pl.M(240.0f));
                            hc5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = pl.S0(this.J3, 1.0f, wtb.w0(null, wtb.bh, false), wtb.w0(null, wtb.kh, false));
                            if (linearLayout2 == null || vf5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                dd5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                hc5Var.addView(linearLayout2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                dd5Var = new dd5(this, getContext(), participant);
                                linearLayout2.addView(dd5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(pl.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            hc5Var.addView(linearLayout, sye.k(0.0f, dd5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            gd gdVar = new gd(getContext(), hc5Var);
                            gdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(gdVar, sye.c(-2.0f, -2));
                            long C1 = u87.C1(participant.peer);
                            dd5 dd5Var2 = dd5Var;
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
                            } else if (oe2.T(this.O2)) {
                                ah7 s1 = ah7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                bm6 bm6Var = (bm6) s1.s1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = bm6Var == null ? null : (TLRPC.ChannelParticipant) bm6Var.f(j2);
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
                                TLRPC.ChatFull N0 = ah7.s1(k5Var.a).N0(U0());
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
                            if (vf5Var.c()) {
                                if (b1() && vf5Var.L) {
                                    str = null;
                                    a10.s(null, 2131743030, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(qf6.M0(vf5Var.b.getImageReceiver().E() ? 2131743141 : 2131742878, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743143;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743053;
                                    }
                                    arrayList.add(qf6.M0(i4, str3));
                                } else {
                                    arrayList.add(qf6.M0(TextUtils.isEmpty(str4) ? 2131743142 : 2131743052, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131743051;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743050;
                                }
                                arrayList.add(qf6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        a10.t(null, 2131742954, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    a10.t(null, 2131742995, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(qf6.M0(2131743036, null));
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
                                    if (j3 != 0 && !oe2.m0(this.a, j3)) {
                                        a10.s(null, 2131742989, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            me2 me2Var = this.P2;
                                            if (me2Var != null && (groupCall = me2Var.b) != null && groupCall.creator) {
                                                a10.s(null, 2131742947, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                a10.s(null, 2131742987, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    a10.t(null, 2131742954, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    a10.t(null, 2131742994, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !oe2.m0(this.a, j4)) {
                                        a10.t(null, 2131742989, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                a10.t(null, 2131742988, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = wtb.Yg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(wtb.w0(null, i8, false), wtb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = wtb.mh;
                                    a8Var.d(wtb.w0(null, i9, false), wtb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(wtb.w0(r52, wtb.Vg, z3));
                                a8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new rf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            gdVar.addView(hc5Var, sye.x(-2, -2, 51));
                            nc5 nc5Var = this.F1;
                            nc5Var.G0();
                            this.N1.X = false;
                            this.I4 = vf5Var;
                            vf5Var.setAboutVisible(true);
                            this.b.invalidate();
                            nc5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = ah7.s1(i10).X1(Long.valueOf(C1));
                                m = er5.m(i11, 0, X1);
                                m2 = er5.m(i11, 1, X1);
                                j = C1;
                                if (ah7.s1(this.a).Y1(j) == null) {
                                    ah7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = ah7.s1(i12).M0(Long.valueOf(-j));
                                m = er5.m(i13, 0, M0);
                                m2 = er5.m(i13, 1, M0);
                            }
                            ge5 ge5Var = this.K4;
                            boolean z7 = ge5Var != null && ge5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    bf0 avatarImageView = this.I4.getAvatarImageView();
                                    cb5 cb5Var = this.h1;
                                    cb5Var.setParentAvatarImage(avatarImageView);
                                    cb5Var.setHasActiveVideo(z7);
                                    cb5Var.M(j, true);
                                    cb5Var.setCreateThumbFromParent(true);
                                    cb5Var.H(null, m, m2, true);
                                    ge5 ge5Var2 = this.K4;
                                    if (ge5Var2 != null) {
                                        ge5Var2.h = true;
                                        ge5Var2.j(true);
                                    }
                                    if (u87.C1(this.q2) == j && this.W3 != null && (pc5Var = this.X3) != null && (fileLocation = pc5Var.c) != null) {
                                        cb5Var.A(pc5Var.d, er5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, sye.c(-2.0f, -2));
                                this.V3 = true;
                                gb5 gb5Var = this.Q3;
                                if (gb5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - pl.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -pl.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(mo2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -pl.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / es7.J2));
                                    gb5Var.setBackground(new BitmapDrawable(createBitmap));
                                    gb5Var.setAlpha(0.0f);
                                    gb5Var.setVisibility(0);
                                    gb5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (dd5Var2 != null) {
                                    dd5Var2.invalidate();
                                }
                                n1(z8, vf5Var);
                                kd5 kd5Var = this.L4;
                                if (kd5Var != null) {
                                    kd5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            ic5 ic5Var2 = new ic5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = ic5Var2;
                            ic5Var2.e = true;
                            ic5Var2.c = (short) 220;
                            ic5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            kd5 kd5Var2 = this.L4;
                            if (kd5Var2 != null) {
                                boolean z9 = q5;
                                ab5 ab5Var = this.P3;
                                wa5 wa5Var = this.a4;
                                if (z9) {
                                    x = pl.M(32.0f) + (((int) (ab5Var.getX() + (wa5Var.getX() + kd5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ab5Var.getY() + (wa5Var.getY() + this.L4.getY()))) - pl.M(6.0f);
                                } else {
                                    int x2 = ((int) (ab5Var.getX() + (wa5Var.getX() + kd5Var2.getX()))) - pl.M(14.0f);
                                    y = (int) ((ab5Var.getY() + (wa5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((nc5Var.getX() + nc5Var.getMeasuredWidth()) + pl.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = vf5Var.getY() + nc5Var.getY();
                                    measuredHeight = vf5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + nc5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) nc5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(nc5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, go.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof kd5) {
                    kd5 kd5Var3 = (kd5) view;
                    if (kd5Var3.getParticipant() != this.P2.z.a) {
                        vf5Var = new vf5(kd5Var3.getContext());
                        vf5Var.e(this.j1, kd5Var3.getParticipant(), this.P2, u87.C1(this.q2), null, false);
                        cm cmVar2 = vf5Var.s;
                        if (cmVar2 != null) {
                            cmVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = kd5Var3;
                        ge5 renderer = kd5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(vf5Var, sye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    vf5Var = (vf5) view;
                    this.M4 = true;
                }
                if (vf5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            hk5 hk5Var = new hk5(8, null, getContext(), true);
            this.b2 = hk5Var;
            hk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = oe2.W(this.O2);
            hk5 hk5Var2 = this.b2;
            if (W) {
                hk5Var2.setText(qf6.M0(2131743101, null));
            } else {
                hk5Var2.setText(qf6.M0(2131742983, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-pl.m);
        this.b2.c(view);
    }

    public final void x1() {
        me2 me2Var = this.P2;
        if (me2Var == null || me2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        me2 me2Var2 = this.P2;
        togglegroupcallsettings.call = me2Var2.h(me2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new gg2(vq3Var, (byte) 0), new ba5(this, (byte) 1));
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
        nc5 nc5Var;
        ad5 ad5Var;
        ab5 ab5Var;
        nc5 nc5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        nc5 nc5Var3;
        ab5 ab5Var2;
        boolean z3;
        wa5 wa5Var;
        ?? r0;
        ?? r8;
        me2 me2Var;
        boolean z4;
        ne2 ne2Var;
        ne2 ne2Var2;
        pd9 H;
        do4 do4Var;
        fd5 fd5Var = this;
        ad5 ad5Var2 = fd5Var.E1;
        ab5 ab5Var3 = fd5Var.P3;
        if (ab5Var3 == null || (nc5Var = fd5Var.F1) == null || fd5Var.P2 == null || fd5Var.h2) {
            return;
        }
        if (ab5Var3.b) {
            ab5Var3.setVisibleParticipant(true);
        }
        long C1 = u87.C1(fd5Var.P2.J);
        if (C1 != u87.C1(fd5Var.q2) && fd5Var.P2.d.f(C1) != null) {
            fd5Var.q2 = fd5Var.P2.J;
        }
        int childCount = nc5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = nc5Var.getChildAt(i8);
            pd9 H2 = nc5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = fd5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(fd5Var.P2.f);
        } else if (ab5Var3.b) {
            arrayList3.addAll(fd5Var.P2.f);
            ne2 ne2Var3 = ab5Var3.e;
            if (ne2Var3 != null) {
                arrayList3.remove(ne2Var3);
            }
        }
        if (nc5Var.getItemAnimator() != null && !z) {
            nc5Var.setItemAnimator(null);
        } else if (nc5Var.getItemAnimator() == null && z) {
            nc5Var.setItemAnimator(fd5Var.M1);
        }
        try {
            do4Var = new do4((Object) ad5Var2, (byte) 6);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    ad5Var = ad5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                ad5Var = ad5Var2;
                nc5Var2 = nc5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ab5Var = ab5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            ad5Var = ad5Var2;
            ab5Var = ab5Var3;
            nc5Var2 = nc5Var;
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
                        ab5Var = ab5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ab5Var = ab5Var3;
                    }
                    try {
                        nc5Var2 = nc5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        fd5Var = this;
                                        ad5Var = ad5Var2;
                                        try {
                                            fd5Var.s1(ad5Var2.L, ad5Var2.x, ad5Var2.d, ad5Var2.e, ad5Var2.f, ad5Var2.h, ad5Var2.n, ad5Var2.r, ad5Var2.s, ad5Var2.w, ad5Var2.H, ad5Var2.I, ad5Var2.J, ad5Var2.K, ad5Var2.y, ad5Var2.E);
                                            ad5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        fd5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        ad5Var = ad5Var2;
                                        ve4.g(e, z2);
                                        ad5Var.f();
                                        ArrayList arrayList4 = fd5Var.P2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = fd5Var.t2;
                                        arrayList5.clear();
                                        arrayList5.addAll(fd5Var.P2.g);
                                        ArrayList arrayList6 = fd5Var.u2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = fd5Var.v2;
                                        arrayList7.clear();
                                        arrayList7.addAll(fd5Var.P2.j);
                                        ArrayList arrayList8 = fd5Var.w2;
                                        arrayList8.clear();
                                        arrayList8.addAll(fd5Var.P2.m);
                                        ArrayList arrayList9 = fd5Var.x2;
                                        arrayList9.clear();
                                        arrayList9.addAll(fd5Var.P2.l);
                                        ad5 ad5Var3 = ad5Var;
                                        fd5Var.y2 = ad5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            nc5Var3 = nc5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            nc5Var2 = nc5Var3;
                                        }
                                        boolean c = ab5Var.c();
                                        ab5Var2 = ab5Var;
                                        if (ab5Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            ld5 ld5Var = fd5Var.d4;
                                            wa5Var = fd5Var.a4;
                                            ld5Var.G(wa5Var, z2);
                                            if (wa5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (nc5Var3.getVisibility() == 0) {
                                            }
                                            r0 = fd5Var.O3;
                                            r0.clear();
                                            r0.addAll(fd5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            me2Var = fd5Var.P2;
                                            if (me2Var != null) {
                                            }
                                            me2 me2Var2 = fd5Var.P2;
                                            if (me2Var2 != null) {
                                            }
                                            fd5Var.n5.a(z4, z);
                                            if (z4 == fd5Var.u4) {
                                            }
                                        }
                                        z3 = false;
                                        ld5 ld5Var2 = fd5Var.d4;
                                        wa5Var = fd5Var.a4;
                                        ld5Var2.G(wa5Var, z2);
                                        if (wa5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (nc5Var3.getVisibility() == 0) {
                                        }
                                        r0 = fd5Var.O3;
                                        r0.clear();
                                        r0.addAll(fd5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        me2Var = fd5Var.P2;
                                        if (me2Var != null) {
                                        }
                                        me2 me2Var22 = fd5Var.P2;
                                        if (me2Var22 != null) {
                                        }
                                        fd5Var.n5.a(z4, z);
                                        if (z4 == fd5Var.u4) {
                                        }
                                    }
                                    try {
                                        b38.a(fd5Var.h5, true).b(do4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        ve4.g(e, z2);
                                        ad5Var.f();
                                        ArrayList arrayList42 = fd5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = fd5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(fd5Var.P2.g);
                                        ArrayList arrayList62 = fd5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = fd5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(fd5Var.P2.j);
                                        ArrayList arrayList82 = fd5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(fd5Var.P2.m);
                                        ArrayList arrayList92 = fd5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(fd5Var.P2.l);
                                        ad5 ad5Var32 = ad5Var;
                                        fd5Var.y2 = ad5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            nc5Var3 = nc5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            nc5Var2 = nc5Var3;
                                        }
                                        boolean c2 = ab5Var.c();
                                        ab5Var2 = ab5Var;
                                        if (ab5Var2.b) {
                                        }
                                        z3 = false;
                                        ld5 ld5Var22 = fd5Var.d4;
                                        wa5Var = fd5Var.a4;
                                        ld5Var22.G(wa5Var, z2);
                                        if (wa5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (nc5Var3.getVisibility() == 0) {
                                        }
                                        r0 = fd5Var.O3;
                                        r0.clear();
                                        r0.addAll(fd5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        me2Var = fd5Var.P2;
                                        if (me2Var != null) {
                                        }
                                        me2 me2Var222 = fd5Var.P2;
                                        if (me2Var222 != null) {
                                        }
                                        fd5Var.n5.a(z4, z);
                                        if (z4 == fd5Var.u4) {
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
                            ad5Var = ad5Var2;
                            ve4.g(e, z2);
                            ad5Var.f();
                            ArrayList arrayList422 = fd5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = fd5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(fd5Var.P2.g);
                            ArrayList arrayList622 = fd5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = fd5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(fd5Var.P2.j);
                            ArrayList arrayList822 = fd5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(fd5Var.P2.m);
                            ArrayList arrayList922 = fd5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(fd5Var.P2.l);
                            ad5 ad5Var322 = ad5Var;
                            fd5Var.y2 = ad5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                nc5Var3 = nc5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                nc5Var2 = nc5Var3;
                            }
                            boolean c22 = ab5Var.c();
                            ab5Var2 = ab5Var;
                            if (ab5Var2.b) {
                            }
                            z3 = false;
                            ld5 ld5Var222 = fd5Var.d4;
                            wa5Var = fd5Var.a4;
                            ld5Var222.G(wa5Var, z2);
                            if (wa5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (nc5Var3.getVisibility() == 0) {
                            }
                            r0 = fd5Var.O3;
                            r0.clear();
                            r0.addAll(fd5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            me2Var = fd5Var.P2;
                            if (me2Var != null) {
                            }
                            me2 me2Var2222 = fd5Var.P2;
                            if (me2Var2222 != null) {
                            }
                            fd5Var.n5.a(z4, z);
                            if (z4 == fd5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        nc5Var2 = nc5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        ad5Var = ad5Var2;
                        ve4.g(e, z2);
                        ad5Var.f();
                        ArrayList arrayList4222 = fd5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = fd5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(fd5Var.P2.g);
                        ArrayList arrayList6222 = fd5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = fd5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(fd5Var.P2.j);
                        ArrayList arrayList8222 = fd5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(fd5Var.P2.m);
                        ArrayList arrayList9222 = fd5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(fd5Var.P2.l);
                        ad5 ad5Var3222 = ad5Var;
                        fd5Var.y2 = ad5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            nc5Var3 = nc5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            nc5Var2 = nc5Var3;
                        }
                        boolean c222 = ab5Var.c();
                        ab5Var2 = ab5Var;
                        if (ab5Var2.b) {
                        }
                        z3 = false;
                        ld5 ld5Var2222 = fd5Var.d4;
                        wa5Var = fd5Var.a4;
                        ld5Var2222.G(wa5Var, z2);
                        if (wa5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (nc5Var3.getVisibility() == 0) {
                        }
                        r0 = fd5Var.O3;
                        r0.clear();
                        r0.addAll(fd5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        me2Var = fd5Var.P2;
                        if (me2Var != null) {
                        }
                        me2 me2Var22222 = fd5Var.P2;
                        if (me2Var22222 != null) {
                        }
                        fd5Var.n5.a(z4, z);
                        if (z4 == fd5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    ab5Var = ab5Var3;
                    nc5Var2 = nc5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                ad5Var = ad5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ab5Var = ab5Var3;
                nc5Var2 = nc5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            ad5Var = ad5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ab5Var = ab5Var3;
            nc5Var2 = nc5Var;
            ve4.g(e, z2);
            ad5Var.f();
            ArrayList arrayList42222 = fd5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = fd5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(fd5Var.P2.g);
            ArrayList arrayList62222 = fd5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = fd5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(fd5Var.P2.j);
            ArrayList arrayList82222 = fd5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(fd5Var.P2.m);
            ArrayList arrayList92222 = fd5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(fd5Var.P2.l);
            ad5 ad5Var32222 = ad5Var;
            fd5Var.y2 = ad5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                nc5Var3 = nc5Var2;
                if (i5 < i4) {
                }
                i5++;
                nc5Var2 = nc5Var3;
            }
            boolean c2222 = ab5Var.c();
            ab5Var2 = ab5Var;
            if (ab5Var2.b) {
            }
            z3 = false;
            ld5 ld5Var22222 = fd5Var.d4;
            wa5Var = fd5Var.a4;
            ld5Var22222.G(wa5Var, z2);
            if (wa5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (nc5Var3.getVisibility() == 0) {
            }
            r0 = fd5Var.O3;
            r0.clear();
            r0.addAll(fd5Var.N3);
            while (r8 < r0.size()) {
            }
            me2Var = fd5Var.P2;
            if (me2Var != null) {
            }
            me2 me2Var222222 = fd5Var.P2;
            if (me2Var222222 != null) {
            }
            fd5Var.n5.a(z4, z);
            if (z4 == fd5Var.u4) {
            }
        }
        ArrayList arrayList422222 = fd5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            fd5Var.N1.g1(i2, view.getTop() - nc5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = fd5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(fd5Var.P2.g);
        ArrayList arrayList622222 = fd5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = fd5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(fd5Var.P2.j);
        ArrayList arrayList822222 = fd5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(fd5Var.P2.m);
        ArrayList arrayList922222 = fd5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(fd5Var.P2.l);
        ad5 ad5Var322222 = ad5Var;
        fd5Var.y2 = ad5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            nc5Var3 = nc5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = nc5Var3.getChildAt(i5);
            if (((childAt2 instanceof vf5) || (childAt2 instanceof nd5)) && (H = nc5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof vf5) {
                    ((vf5) childAt2).setDrawDivider(H.b() != ad5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((nd5) childAt2).setDrawDivider(H.b() != ad5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            nc5Var2 = nc5Var3;
        }
        boolean c22222 = ab5Var.c();
        ab5Var2 = ab5Var;
        if (ab5Var2.b && (ne2Var2 = ab5Var2.e) != null && !me2.E(ne2Var2.a, ne2Var2.b, fd5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                fd5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                fd5Var.Q0((ne2) arrayList2.get(0));
            }
            ld5 ld5Var222222 = fd5Var.d4;
            wa5Var = fd5Var.a4;
            ld5Var222222.G(wa5Var, z2);
            if (wa5Var.getVisibility() == 0) {
                pl.X3(wa5Var);
            }
            if (r5) {
                fd5Var.c4.I(fd5Var.b4, z2);
            }
            if (nc5Var3.getVisibility() == 0) {
                pl.X3(nc5Var3);
            }
            r0 = fd5Var.O3;
            r0.clear();
            r0.addAll(fd5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((ge5) r0.get(r8)).j(z2);
            }
            me2Var = fd5Var.P2;
            if (me2Var != null && ab5Var2.b && (ne2Var = ab5Var2.e) != null) {
                me2Var.d.f(u87.C1(ne2Var.a.peer));
            }
            me2 me2Var2222222 = fd5Var.P2;
            z4 = (me2Var2222222 != null || me2Var2222222.f.isEmpty()) ? z3 : z2;
            fd5Var.n5.a(z4, z);
            if (z4 == fd5Var.u4) {
                fd5Var.u4 = z4;
                if (r5) {
                    fd5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        ld5 ld5Var2222222 = fd5Var.d4;
        wa5Var = fd5Var.a4;
        ld5Var2222222.G(wa5Var, z2);
        if (wa5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (nc5Var3.getVisibility() == 0) {
        }
        r0 = fd5Var.O3;
        r0.clear();
        r0.addAll(fd5Var.N3);
        while (r8 < r0.size()) {
        }
        me2Var = fd5Var.P2;
        if (me2Var != null) {
            me2Var.d.f(u87.C1(ne2Var.a.peer));
        }
        me2 me2Var22222222 = fd5Var.P2;
        if (me2Var22222222 != null) {
        }
        fd5Var.n5.a(z4, z);
        if (z4 == fd5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        me2 me2Var = this.P2;
        nsc nscVar = this.q1;
        nsc nscVar2 = this.m1;
        nsc nscVar3 = this.o1;
        nsc nscVar4 = this.l1;
        nsc nscVar5 = this.n1;
        nsc nscVar6 = this.p1;
        nsc nscVar7 = this.r1;
        na5 na5Var = this.k1;
        boolean z7 = false;
        if (me2Var == null || me2Var.k()) {
            na5Var.c(nscVar7, this.K2 > 0.1f, z);
            na5Var.c(nscVar6, this.K2 > 0.1f, z);
            na5Var.c(nscVar3, this.K2 > 0.1f, z);
            na5Var.c(nscVar5, false, z);
            na5Var.c(nscVar4, false, z);
            na5Var.c(nscVar2, false, z);
            na5Var.c(nscVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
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
        na5Var.c(nscVar7, true, z);
        na5Var.c(nscVar6, true, z);
        na5Var.c(nscVar5, z4, z);
        na5Var.c(nscVar4, z7, z);
        na5Var.c(nscVar3, z3, z);
        na5Var.c(nscVar2, z5, z);
        na5Var.c(nscVar, z2, z);
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final void z0(md5 md5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (md5Var.getRenderer() != null) {
                md5Var.getRenderer().setPrimaryView(null);
                md5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (md5Var.getRenderer() == null) {
            md5Var.setRenderer(ge5.c(this.N3, this.P3, md5Var, null, null, md5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        me2 me2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        me2 me2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (me2Var2 == null || me2Var2.k()) {
            this.Y2.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.P2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M0 = ah7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = oe2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (y || (((!oe2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (oe2.t0(this.O2) || oe2.y(3, this.O2))) || (oe2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && oe2.t0(chat)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        me2 me2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (me2Var3 == null || (groupCall2 = me2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(u87.C1(this.q2));
        me2 me2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (me2Var4 == null || me2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(mka.D0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(qf6.M0(mka.D0 ? 2131742916 : 2131742917, null));
        me2 me2Var5 = this.P2;
        int i = (me2Var5 == null || me2Var5.k() || !DictationAsr.K()) ? 8 : 0;
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i);
        boolean a = uc6.a();
        this.f3.a(a, false);
        a8Var5.setSubtext(qf6.M0(a ? 2131744949 : 2131744950, null));
        B1();
        boolean B0 = B0();
        a8 a8Var6 = this.n3;
        a8 a8Var7 = this.b3;
        a8 a8Var8 = this.j3;
        a8 a8Var9 = this.k3;
        if (B0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (d1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (b1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (!this.P2.c() || this.P2.k()) {
                a8Var9.setVisibility(8);
            } else {
                a8Var9.setVisibility(0);
            }
            r7Var2.setVisibility(8);
            boolean z = this.P2.w;
            bd5 bd5Var = this.S2;
            bd5Var.f = z;
            bd5Var.d = 1.0f;
            bd5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            s95 s95Var = this.t3;
            if (z2) {
                if (s95Var == null) {
                    s95 s95Var2 = new s95(this, (byte) 6);
                    this.t3 = s95Var2;
                    pl.f3(s95Var2, 1000L);
                }
                a8Var8.setText(qf6.M0(2131742959, null));
            } else {
                if (s95Var != null) {
                    pl.r(s95Var);
                    this.t3 = null;
                }
                a8Var8.setText(qf6.M0(2131742984, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(qf6.M0(2131743072, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(qf6.M0(2131743070, null), R.drawable.msg_screencast_off, null);
            }
            D1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.P2.c() || z4) || this.P2.k())) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(8);
            } else if (z4) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
                a8Var9.j(qf6.M0(2131743070, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(qf6.M0(2131743070, null));
            } else {
                a8Var9.j(qf6.M0(2131743072, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(qf6.M0(2131743072, null));
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
            }
            a8Var6.setVisibility(8);
            a8Var7.setVisibility(8);
            a8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        a8 a8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        r7Var.Q(4, (b1() && ((me2Var = this.P2) == null || (groupCall = me2Var.b) == null || !groupCall.creator)) ? false : true);
        this.c3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility == 0 || a8Var10.getVisibility() == 0 || a8Var.getVisibility() == 0 || a8Var9.getVisibility() == 0 || a8Var8.getVisibility() == 0 || a8Var6.getVisibility() == 0) {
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
            long C1 = u87.C1(this.q2);
            boolean D = vh3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? ah7.s1(i2).X1(Long.valueOf(C1)) : ah7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || oe2.W(chat3) || !d1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != pl.M(96.0f)) {
            layoutParams.rightMargin = pl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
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

    @Override // ta4
    public final void G(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

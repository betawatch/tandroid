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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lb5 extends nx0 implements hq7, VoIPService.StateListener, d94 {
    public static lb5 s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public static boolean w5;
    public final r95 A1;
    public final ArrayList A2;
    public boolean A3;
    public final View A4;
    public final ImageView B1;
    public final ArrayList B2;
    public final Paint B3;
    public GradientDrawable B4;
    public final ImageView C1;
    public int C2;
    public final Paint C3;
    public final int[] C4;
    public w79 D1;
    public final p59 D2;
    public final kb5[] D3;
    public final e95 D4;
    public final sa5 E1;
    public final p59 E2;
    public float E3;
    public boolean E4;
    public final in F1;
    public boolean F2;
    public kb5 F3;
    public boolean F4;
    public final a95 G1;
    public final gk0 G2;
    public kb5 G3;
    public RenderNode G4;
    public final fa5 H1;
    public final gk0 H2;
    public long H3;
    public float H4;
    public final gb5 I1;
    public float I2;
    public float I3;
    public final String[] I4;
    public final ua5 J1;
    public float J2;
    public float J3;
    public ObjectAnimator J4;
    public final aa5 K1;
    public float K2;
    public boolean K3;
    public ObjectAnimator K4;
    public final TextView L1;
    public RadialGradient L2;
    public boolean L3;
    public final v95 L4;
    public final y95 M1;
    public final Matrix M2;
    public int M3;
    public be5 M4;
    public final xpa N1;
    public final Paint N2;
    public float N3;
    public sb5 N4;
    public final ta5 O1;
    public float O2;
    public int O3;
    public mc5 O4;
    public final xpa P1;
    public float P2;
    public boolean P3;
    public qb5 P4;
    public final bb5 Q1;
    public ValueAnimator Q2;
    public final int[] Q3;
    public boolean Q4;
    public final ue4 R1;
    public TLRPC.InputPeer R2;
    public final ArrayList R3;
    public boolean R4;
    public final ImageReceiver S1;
    public TLRPC.Chat S2;
    public final ArrayList S3;
    public int S4;
    public int T1;
    public ed2 T2;
    public final h95 T3;
    public AnimatorSet T4;
    public final ImageView U1;
    public final boolean U2;
    public final n95 U3;
    public pa5 U4;
    public final gc5 V1;
    public final String V2;
    public final ba5 V3;
    public int V4;
    public final int W1;
    public final hb5 W2;
    public float W3;
    public int W4;
    public final RadialProgressView X1;
    public final y85 X2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout X3;
    public int X4;
    public final Drawable Y1;
    public final b95 Y2;
    public boolean Y3;
    public int Y4;
    public final View Z1;
    public final Paint Z2;
    public boolean Z3;
    public int Z4;
    public AnimatorSet a2;
    public final LinearLayout a3;
    public cq5 a4;
    public int a5;
    public LaunchActivity b2;
    public final r7 b3;
    public wa5 b4;
    public int b5;
    public final UndoView[] c2;
    public final r7 c3;
    public int c4;
    public int c5;
    public final l5 d2;
    public final r7 d3;
    public boolean d4;
    public int d5;
    public boolean e2;
    public final a8 e3;
    public final d95 e4;
    public int e5;
    public oi5 f2;
    public final a8 f3;
    public final ra9 f4;
    public int f5;
    public oi5 g2;
    public final a8 g3;
    public final ud5 g4;
    public int g5;
    public int h2;
    public final a8 h3;
    public final rb5 h4;
    public int h5;
    public za5 i2;
    public final a8 i3;
    public ViewTreeObserver.OnPreDrawListener i4;
    public int i5;
    public final ArrayList j2;
    public final bb6 j3;
    public final he1 j4;
    public int j5;
    public ma5 k2;
    public final db6 k3;
    public boolean k4;
    public int k5;
    public final j95 l1;
    public boolean l2;
    public final ab6 l3;
    public final ArrayList l4;
    public final qa5 l5;
    public final o85 m1;
    public long m2;
    public final a8 m3;
    public boolean m4;
    public Boolean m5;
    public final k5 n1;
    public boolean n2;
    public final a8 n3;
    public final z75 n4;
    public Integer n5;
    public final u85 o1;
    public boolean o2;
    public final a8 o3;
    public final z85 o4;
    public final fm0 o5;
    public final nqc p1;
    public final RectF p2;
    public final a8 p3;
    public final wm3 p4;
    public final fm0 p5;
    public final nqc q1;
    public boolean q2;
    public final a8 q3;
    public final z75 q4;
    public final e94 q5;
    public final nqc r1;
    public boolean r2;
    public final a8 r3;
    public final LongSparseIntArray r4;
    public final fm0 r5;
    public final nqc s1;
    public float s2;
    public final a8 s3;
    public final l95 s4;
    public final nqc t1;
    public da5 t2;
    public final a8 t3;
    public final i95 t4;
    public final nqc u1;
    public TLRPC.Peer u2;
    public final LinearLayout u3;
    public LinearLayout u4;
    public final nqc v1;
    public TLObject v2;
    public final TextView v3;
    public boolean v4;
    public final v85 w1;
    public final Paint w2;
    public final k7d w3;
    public final p59 w4;
    public final Paint x1;
    public final ArrayList x2;
    public z75 x3;
    public byte x4;
    public final u95 y1;
    public final ArrayList y2;
    public uf5 y3;
    public boolean y4;
    public final t95 z1;
    public final ArrayList z2;
    public byte z3;
    public final View z4;

    public lb5(final LaunchActivity launchActivity, k5 k5Var, ed2 ed2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((trb) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.x1 = new Paint(1);
        this.c2 = new UndoView[2];
        this.j2 = new ArrayList();
        this.p2 = new RectF();
        this.w2 = new Paint(1);
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.B2 = new ArrayList();
        this.w3 = new k7d(new z75(this, (byte) 4));
        byte b = 0;
        this.z3 = (byte) 0;
        this.B3 = new Paint(7);
        this.C3 = new Paint(7);
        this.D3 = new kb5[8];
        this.E3 = 1.0f;
        this.P3 = true;
        this.Q3 = new int[4];
        this.R3 = new ArrayList();
        this.S3 = new ArrayList();
        this.j4 = new he1();
        this.l4 = new ArrayList();
        this.n4 = new z75(this, b);
        this.o4 = new z85(this);
        this.p4 = new wm3((byte) 13);
        this.q4 = new z75(this, (byte) 2);
        this.r4 = new LongSparseIntArray();
        this.C4 = new int[2];
        this.F4 = true;
        this.I4 = new String[2];
        this.S4 = -1;
        this.l5 = new qa5(this);
        v43 v43Var = v43.f;
        this.o5 = new fm0(2, this, v43Var, 350L);
        this.p5 = new fm0(3, this, v43Var, 220L, true);
        this.q5 = new e94(4, this, v43Var, 350L);
        final lb5 lb5Var = this;
        lb5Var.r5 = new fm0(5, this, v43Var, 350L);
        hl.T(lb5Var.getWindow());
        lb5Var.S0 = true;
        lb5Var.n1 = k5Var;
        lb5Var.T2 = ed2Var;
        lb5Var.R2 = inputPeer;
        lb5Var.S2 = chat;
        lb5Var.V2 = str;
        lb5Var.a = k5Var.a;
        lb5Var.U2 = z;
        lb5Var.J0 = new i63();
        lb5Var.Q0 = true;
        lb5Var.R0 = true;
        lb5Var.W1 = ef7.s1(lb5Var.a).l4.D.f();
        lb5Var.V = true;
        v5 = false;
        u5 = false;
        w5 = false;
        lb5Var.z0 = new k95(lb5Var);
        lb5Var.s = true;
        lb5Var.n = true;
        if (Build.VERSION.SDK_INT >= 30) {
            lb5Var.getWindow().setNavigationBarColor(-16777216);
        }
        lb5Var.w = true;
        lb5Var.G0 = -1;
        lb5Var.L4 = new v95(lb5Var);
        lb5Var.setOnDismissListener(new f85(lb5Var, b));
        lb5Var.q0 = (byte) 75;
        gb5 gb5Var = new gb5(lb5Var, launchActivity);
        lb5Var.I1 = gb5Var;
        qh2 qh2Var = new qh2(true);
        int i2 = xrb.hh;
        qh2Var.b(xrb.u0(i2));
        qh2Var.d();
        fa5 fa5Var = new fa5(lb5Var, launchActivity, qh2Var);
        lb5Var.H1 = fa5Var;
        fa5Var.setSubtitle("");
        fa5Var.getSubtitleTextView().setVisibility(0);
        fa5Var.r();
        fa5Var.getAdditionalSubtitleTextView().setPadding(hl.M(24.0f), 0, 0, 0);
        hl.R3(1.0f, fa5Var.getAdditionalSubtitleTextView(), lb5Var.m4, false);
        fa5Var.getAdditionalSubtitleTextView().setTextColor(xrb.u0(i2));
        int i3 = xrb.ch;
        vsb.l(fa5Var, 6, i3, null);
        fa5Var.setBackButtonImage(R.drawable.ic_ab_back);
        fa5Var.setOccupyStatusBar(false);
        fa5Var.setAllowOverlayTitle(false);
        int i4 = xrb.Yg;
        vsb.l(fa5Var, 1, i4, null);
        vsb.l(fa5Var, 3, xrb.z8, null);
        vsb.c(fa5Var, i4);
        vsb.l(fa5Var, 6, i3, null);
        fa5Var.setActionBarMenuOnItemClick(new na5(lb5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            lb5Var.u2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                lb5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                lb5Var.u2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                lb5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new a85(lb5Var, (byte) 2);
        k5Var.c().b(lb5Var, lq7.v2);
        k5Var.c().b(lb5Var, lq7.M0);
        k5Var.c().b(lb5Var, lq7.T);
        k5Var.c().b(lb5Var, lq7.u1);
        k5Var.c().b(lb5Var, lq7.A2);
        k5Var.c().b(lb5Var, lq7.E0);
        k5Var.c().b(lb5Var, lq7.j0);
        k5Var.c().b(lb5Var, 2);
        k5Var.c().b(lb5Var, lq7.y2);
        k5Var.c().b(lb5Var, lq7.x2);
        k5Var.c().b(lb5Var, lq7.T3);
        lq7.e().b(lb5Var, lq7.Q4);
        lq7.e().b(lb5Var, lq7.C2);
        lb5Var.Y1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        p59 p59Var = new p59(R.raw.voip_filled, hl.M(46.0f), hl.M(46.0f), true, null);
        lb5Var.D2 = p59Var;
        lb5Var.E2 = new p59(R.raw.hand_2, hl.M(46.0f), hl.M(46.0f), true, null);
        sa5 sa5Var = new sa5(lb5Var, launchActivity);
        lb5Var.E1 = sa5Var;
        lb5Var.b = sa5Var;
        sa5Var.setClipToPadding(false);
        lb5Var.b.setFocusable(true);
        lb5Var.b.setFocusableInTouchMode(true);
        lb5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = lb5Var.b;
        int i5 = lb5Var.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        lb5Var.b.setKeepScreenOn(true);
        lb5Var.b.setClipChildren(false);
        lb5Var.S1 = new ImageReceiver(lb5Var.b);
        if (inputPeer != null) {
            xpa xpaVar = new xpa(launchActivity);
            lb5Var.N1 = xpaVar;
            xpaVar.setGravity(17);
            xpaVar.setTextColor(-1);
            xpaVar.setTypeface(hl.o());
            xpaVar.setTextSize(18);
            xpaVar.k(xd6.L0(2131743079));
            lb5Var.b.addView(xpaVar, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ta5 ta5Var = new ta5(lb5Var, launchActivity);
            lb5Var.O1 = ta5Var;
            ta5Var.setGravity(17);
            ta5Var.setTextColor(-1);
            ta5Var.setTypeface(hl.o());
            ta5Var.setTextSize(60);
            lb5Var.b.addView(ta5Var, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            xpa xpaVar2 = new xpa(launchActivity);
            lb5Var.P1 = xpaVar2;
            xpaVar2.setGravity(17);
            xpaVar2.setTextColor(-1);
            xpaVar2.setTypeface(hl.o());
            xpaVar2.setTextSize(18);
            lb5Var.b.addView(xpaVar2, rwe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        ua5 ua5Var = new ua5(lb5Var, launchActivity);
        lb5Var.J1 = ua5Var;
        ua5Var.setClipToPadding(false);
        ua5Var.setClipChildren(false);
        bb5 bb5Var = new bb5(lb5Var);
        lb5Var.Q1 = bb5Var;
        bb5Var.o = v43Var;
        bb5Var.d = (short) 350;
        bb5Var.c = (short) 350;
        bb5Var.e = (short) 350;
        bb5Var.C = false;
        ua5Var.setItemAnimator(bb5Var);
        ua5Var.setOnScrollListener(new va5(lb5Var));
        ua5Var.setVerticalScrollBarEnabled(false);
        lb5Var.getContext();
        ue4 ue4Var = new ue4(u5 ? 6 : 2, ua5Var);
        lb5Var.R1 = ue4Var;
        ua5Var.setLayoutManager(ue4Var);
        o85 o85Var = new o85(lb5Var);
        lb5Var.m1 = o85Var;
        ue4Var.O = o85Var;
        ua5Var.i(new p85(lb5Var));
        ue4Var.W = false;
        lb5Var.b.addView(ua5Var, rwe.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        ua5Var.setAdapter(gb5Var);
        ua5Var.setTopBottomSelectorRadius(13);
        vsb.I(xrb.Vg, ua5Var);
        ua5Var.setOnItemClickListener(new pu2((Object) lb5Var, (Object) launchActivity, (Object) ed2Var, (byte) 13));
        ua5Var.setOnItemLongClickListener(new a85(lb5Var, (byte) 3));
        ra9 ra9Var = new ra9(launchActivity);
        lb5Var.f4 = ra9Var;
        lb5Var.b.addView(ra9Var, rwe.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ud5 ud5Var = new ud5(ed2Var, lb5Var.a, lb5Var);
        lb5Var.g4 = ud5Var;
        ra9Var.setAdapter(ud5Var);
        u75 u75Var = new u75(6, false);
        ra9Var.setLayoutManager(u75Var);
        u75Var.O = new r85(lb5Var);
        final byte b2 = 1;
        ra9Var.setOnItemClickListener(new fa9(lb5Var) { // from class: y75
            public final /* synthetic */ lb5 b;

            {
                this.b = lb5Var;
            }

            @Override // fa9
            public final void d(int i6, View view) {
                byte b3 = b2;
                lb5 lb5Var2 = this.b;
                switch (b3) {
                    case 0:
                        qb5 qb5Var = (qb5) view;
                        if (qb5Var.getVideoParticipant() != null) {
                            lb5Var2.W0(qb5Var.getVideoParticipant());
                            break;
                        } else {
                            lb5Var2.W0(new fd2(qb5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        sb5 sb5Var = (sb5) view;
                        if (sb5Var.getParticipant() != null) {
                            lb5Var2.W0(sb5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        lc3 lc3Var = new lc3();
        lc3Var.C = false;
        lc3Var.o = v43Var;
        lc3Var.d = (short) 350;
        lc3Var.c = (short) 350;
        lc3Var.e = (short) 350;
        ra9Var.setItemAnimator(new s85(lb5Var));
        ra9Var.setOnScrollListener(new t85(lb5Var));
        ud5Var.H(ra9Var, false, false);
        ra9Var.setVisibility(8);
        u85 u85Var = new u85(lb5Var, launchActivity);
        lb5Var.o1 = u85Var;
        int u0 = xrb.u0(xrb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        lb5Var.M2 = new Matrix();
        lb5Var.L2 = new RadialGradient(0.0f, 0.0f, hl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        lb5Var.N2 = paint;
        paint.setShader(lb5Var.L2);
        gk0 gk0Var = new gk0(9);
        lb5Var.G2 = gk0Var;
        gk0 gk0Var2 = new gk0(12);
        lb5Var.H2 = gk0Var2;
        gk0Var.a = hl.M(62.0f) * 0.45454547f;
        gk0Var.b = hl.M(72.0f) * 0.45454547f;
        gk0Var.b();
        gk0Var2.a = hl.M(65.0f) * 0.45454547f;
        gk0Var2.b = hl.M(75.0f) * 0.45454547f;
        gk0Var2.b();
        int i6 = xrb.zh;
        gk0Var.d.setColor(fn2.o(xrb.u0(i6), 38));
        gk0Var2.d.setColor(fn2.o(xrb.u0(i6), 76));
        nqc nqcVar = new nqc(launchActivity, 50.0f);
        lb5Var.s1 = nqcVar;
        nqcVar.setCheckable(true);
        nqcVar.setTextSize(12);
        u85Var.a(nqcVar);
        nqcVar.setOnClickListener(new x75(lb5Var, (byte) 6));
        nqc nqcVar2 = new nqc(launchActivity, 50.0f);
        lb5Var.r1 = nqcVar2;
        nqcVar2.setCheckable(true);
        nqcVar2.setTextSize(12);
        nqcVar2.d(false, false);
        nqcVar2.setCrossOffset(-hl.O(3.5f));
        nqcVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, xd6.L0(2131743133), false, false);
        nqc nqcVar3 = new nqc(launchActivity, 50.0f);
        lb5Var.p1 = nqcVar3;
        nqcVar3.setCheckable(true);
        nqcVar3.setTextSize(12);
        nqcVar3.d(false, false);
        s59 s59Var = new s59(launchActivity);
        nqcVar3.addView(s59Var, rwe.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        p59 p59Var2 = new p59(R.raw.camera_flip, hl.M(24.0f), hl.M(24.0f), true, null);
        lb5Var.w4 = p59Var2;
        s59Var.setAnimation(p59Var2);
        nqcVar3.setOnClickListener(new x75(lb5Var, (byte) 9));
        u85Var.a(nqcVar3);
        nqc nqcVar4 = new nqc(launchActivity, 50.0f);
        lb5Var.q1 = nqcVar4;
        nqcVar4.setCheckable(true);
        nqcVar4.setTextSize(12);
        nqcVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        lb5Var.U1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lb5Var.T1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        nqcVar4.addView(imageView, rwe.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nqcVar4.setOnClickListener(new x75(lb5Var, (byte) 10));
        u85Var.a(nqcVar4);
        u85Var.a(nqcVar2);
        nqc nqcVar5 = new nqc(launchActivity, 50.0f);
        lb5Var.t1 = nqcVar5;
        nqcVar5.setTextSize(12);
        nqcVar5.c(R.drawable.calls_decline, -1, xrb.u0(xrb.uh), 0.3f, false, xd6.L0(2131743008), false, false);
        final byte b3 = 1;
        nqcVar5.setOnClickListener(new View.OnClickListener(lb5Var) { // from class: e85
            public final /* synthetic */ lb5 b;

            {
                this.b = lb5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                lb5 lb5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = lb5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            lb5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, lq7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                lb5Var2.M1(true, false);
                                lb5Var2.L1(false);
                                lb5Var2.T2.B();
                                lb5Var2.E0(true);
                                lb5Var2.o1.requestLayout();
                                break;
                            } else {
                                lb5Var2.c2[0].d(1, false);
                                if (lb5Var2.t2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    da5 da5Var = new da5(lb5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    lb5Var2.t2 = da5Var;
                                    da5Var.setBottomPadding(lb5Var2.b.getPaddingBottom());
                                    lb5Var2.c.addView(lb5Var2.t2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        h95 h95Var = lb5Var2.T3;
                        l04 l04Var = h95Var.i0;
                        if (h95Var.h0) {
                            hl.r(l04Var);
                        }
                        hl.e3(l04Var, 3000L);
                        h95Var.h0 = true;
                        ed2 ed2Var2 = lb5Var2.T2;
                        if (ed2Var2 != null && !ed2Var2.k()) {
                            lb5Var2.F1();
                            lb5.m1(launchActivity3, new z75(lb5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            lb5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        nqc nqcVar6 = new nqc(launchActivity, 50.0f);
        lb5Var.u1 = nqcVar6;
        nqcVar6.setCheckable(true);
        nqcVar6.b(true, false);
        nqcVar6.setTextSize(12);
        nqcVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, xd6.L0(2131742938), false, false);
        v85 v85Var = new v85(lb5Var, launchActivity);
        lb5Var.w1 = v85Var;
        v85Var.setAnimation(p59Var);
        v85Var.setScaleType(ImageView.ScaleType.CENTER);
        nqc nqcVar7 = new nqc(launchActivity, 50.0f);
        lb5Var.v1 = nqcVar7;
        nqcVar7.setDrawBackground(false);
        nqcVar7.setTextSize(12);
        nqcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nqcVar7.addView(v85Var, rwe.e(50, 50, 49));
        u85Var.a(nqcVar7);
        nqcVar7.setOnClickListener(new x85(lb5Var));
        u85Var.a(nqcVar6);
        u85Var.a(nqcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        lb5Var.X1 = radialProgressView;
        radialProgressView.setSize(hl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(xrb.u0(xrb.Fh));
        fa5Var.setAlpha(0.0f);
        fa5Var.getBackButton().setScaleX(0.9f);
        fa5Var.getBackButton().setScaleY(0.9f);
        fa5Var.getBackButton().setTranslationX(-hl.M(14.0f));
        fa5Var.getTitleTextView().setTranslationY(hl.M(23.0f));
        fa5Var.getSubtitleTextView().setTranslationY(hl.M(20.0f));
        fa5Var.getAdditionalSubtitleTextView().setTranslationY(hl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.b3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(xd6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new a85(lb5Var, (byte) 5));
        int i7 = xrb.Zg;
        vsb.Q(r7Var, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var.setOnClickListener(new x75(lb5Var, (byte) 11));
        r7Var.O(xrb.u0(i), false);
        r7Var.O(xrb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.c3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(xd6.L0(2131754803));
        vsb.Q(r7Var2, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var2.setOnClickListener(new x75(lb5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, xrb.u0(i));
        lb5Var.d3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(xd6.L0(2131754803));
        vsb.Q(r7Var3, xrb.e0(xrb.u0(i7), 6), null, vsb.M(i7));
        r7Var3.setOnClickListener(new x75(lb5Var, b));
        y85 y85Var = new y85(lb5Var, launchActivity, launchActivity);
        lb5Var.X2 = y85Var;
        a95 a95Var = new a95(launchActivity);
        lb5Var.G1 = a95Var;
        a95Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        lb5Var.Z2 = paint2;
        paint2.setColor(-12761513);
        b95 b95Var = new b95(lb5Var, lb5Var.getContext());
        lb5Var.Y2 = b95Var;
        vsb.X(b95Var, i, lb5Var.J0);
        b95Var.setTextSize(1, 11.0f);
        b95Var.setText(xd6.L0(2131743118));
        b95Var.setMaxLines(1);
        b95Var.setGravity(17);
        b95Var.setTypeface(hl.o());
        b95Var.setPadding(hl.M(8.0f), hl.M(0.0f), hl.M(8.0f), hl.M(0.0f));
        if (!lb5Var.j1()) {
            b95Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(lb5Var.getContext());
        lb5Var.a3 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(y85Var, rwe.l(1.0f, 0, -2));
        linearLayout.addView(b95Var, rwe.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        lb5Var.b.addView(a95Var, rwe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.b.addView(linearLayout, rwe.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        lb5Var.b.addView(fa5Var, rwe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        lb5Var.u3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, rwe.o(48, 48));
        linearLayout2.addView(r7Var2, rwe.o(48, 48));
        linearLayout2.addView(r7Var, rwe.o(48, 48));
        lb5Var.b.addView(linearLayout2, rwe.e(-2, 48, 53));
        View view = new View(launchActivity);
        lb5Var.Z1 = view;
        view.setAlpha(0.0f);
        vsb.h(xrb.V5, null, view);
        lb5Var.b.addView(view, rwe.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            lb5Var.c2[i8] = new c95(lb5Var, launchActivity);
            lb5Var.c2[i8].setAdditionalTranslationY(hl.M(10.0f));
            lb5Var.c2[i8].setTranslationZ(hl.M(5.0f));
            lb5Var.b.addView(lb5Var.c2[i8], rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        lb5Var.d2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(lq7.O3));
        lb5Var.b3.h(l5Var, hl.M(48.0f));
        lb5Var.b3.setShowSubmenuByMove(false);
        int i9 = xrb.Vg;
        vsb.Q(l5Var, xrb.Y(xrb.u0(i9), 6, 6), null, vsb.M(i9));
        r7 r7Var4 = lb5Var.b3;
        a8 d = r7Var4.d(1, 0, null, xd6.L0(2131743045), true, true, r7Var4.n0);
        lb5Var.p3 = d;
        d.n(true, false);
        r7 r7Var5 = lb5Var.b3;
        a8 d2 = r7Var5.d(2, 0, null, xd6.L0(2131742998), true, true, r7Var5.n0);
        lb5Var.q3 = d2;
        d2.n(false, true);
        int i10 = xrb.nh;
        d.setCheckColor(i10);
        d.d(xrb.u0(i10), xrb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(xrb.u0(i10), xrb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(xrb.u0(xrb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = lb5Var.b3.f(null, xd6.L0(2131743043), 10, true, R.drawable.msg_voice_speaker);
        lb5Var.g3 = f;
        f.setItemHeight(56);
        a8 f2 = lb5Var.b3.f(null, xd6.L0(2131742926), 11, true, R.drawable.msg_noise_on);
        lb5Var.h3 = f2;
        f2.setItemHeight(56);
        bb6 bb6Var = new bb6(ab6.a());
        lb5Var.j3 = bb6Var;
        a8 f3 = lb5Var.b3.f(bb6Var, xd6.L0(2131744958), 14, false, 0);
        lb5Var.i3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(xd6.L0(ab6.a() ? 2131744956 : 2131744957));
        f3.getRightIcon().setBackground(xrb.e0(xrb.u0(i9), 1));
        int i11 = (xd6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = xd6.a0;
        rightIcon.setLayoutParams(rwe.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(fn2.f(0.3f, xrb.u0(xrb.Xg), -16777216));
        boolean z3 = xd6.a0;
        FrameLayout.LayoutParams d3 = rwe.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = xd6.a0 ? hl.M(60.0f) : 0;
                layoutParams.rightMargin = xd6.a0 ? 0 : hl.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        lb5Var.i3.getRightIcon().setContentDescription(xd6.L0(2131744932));
        lb5Var.i3.getRightIcon().setOnClickListener(new x75(lb5Var, (byte) 1));
        TextView b4 = lb5Var.b3.b(fn2.f(0.3f, xrb.u0(xrb.Xg), -16777216));
        lb5Var.v3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = lb5Var.b3.f(lb5Var.W2, xd6.L0(gd2.W(lb5Var.S2) ? 2131743129 : 2131743028), 6, true, R.drawable.msg_edit);
        lb5Var.f3 = f4;
        a8 f5 = lb5Var.b3.f(lb5Var.W2, xd6.L0(2131743029), 7, false, R.drawable.msg_permissions);
        lb5Var.m3 = f5;
        a8 e = lb5Var.b3.e(3, R.drawable.msg_link, xd6.L0(2131742981));
        lb5Var.e3 = e;
        hb5 hb5Var = new hb5();
        lb5Var.W2 = hb5Var;
        a8 e2 = lb5Var.b3.e(9, R.drawable.msg_screencast, xd6.L0(2131743080));
        lb5Var.o3 = e2;
        a8 f6 = lb5Var.b3.f(hb5Var, xd6.L0(2131742992), 5, true, 0);
        lb5Var.n3 = f6;
        hb5Var.g = f6.getImageView();
        a8 e3 = lb5Var.b3.e(12, R.drawable.menu_stream_comments_24, xd6.L0(2131743128));
        lb5Var.s3 = e3;
        a8 e4 = lb5Var.b3.e(13, R.drawable._menu_stream_comments_off_24, xd6.L0(2131743130));
        lb5Var.t3 = e4;
        a8 e5 = lb5Var.b3.e(4, R.drawable.msg_cancel, xd6.L0(lb5Var.h1() ? 2131743023 : gd2.W(lb5Var.S2) ? 2131743125 : 2131743024));
        lb5Var.r3 = e5;
        lb5Var.b3.setPopupItemsSelectorColor(xrb.u0(xrb.Vg));
        lb5Var.b3.getPopupLayout().setFitItems(true);
        int i13 = xrb.Yg;
        e3.d(xrb.u0(i13), xrb.u0(i13));
        e4.d(xrb.u0(i13), xrb.u0(i13));
        lb5Var.g3.d(xrb.u0(i13), xrb.u0(i13));
        lb5Var.h3.d(xrb.u0(i13), xrb.u0(i13));
        A1(lb5Var.i3, xrb.u0(i13));
        int i14 = xrb.mh;
        e5.d(xrb.u0(i14), xrb.u0(i14));
        e.d(xrb.u0(i13), xrb.u0(i13));
        f4.d(xrb.u0(i13), xrb.u0(i13));
        f5.d(xrb.u0(i13), xrb.u0(i13));
        f6.d(xrb.u0(i13), xrb.u0(i13));
        e2.d(xrb.u0(i13), xrb.u0(i13));
        if (lb5Var.T2 != null) {
            lb5Var.e1();
        }
        if (lb5Var.h1()) {
            lb5Var.i2 = new za5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            lb5Var.i2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        lb5Var.O1(false);
        lb5Var.H1.getTitleTextView().setOnClickListener(new x75(lb5Var, (byte) 2));
        d95 d95Var = new d95(lb5Var, launchActivity);
        lb5Var.e4 = d95Var;
        e95 e95Var = new e95(lb5Var);
        lb5Var.D4 = e95Var;
        final byte b5 = 0;
        d95Var.setClipToPadding(false);
        e95Var.C = false;
        e95Var.o = v43.f;
        e95Var.d = (short) 350;
        e95Var.c = (short) 350;
        e95Var.e = (short) 350;
        d95Var.setItemAnimator(e95Var);
        d95Var.setOnScrollListener(new f95(lb5Var));
        d95Var.setClipChildren(false);
        e76 e76Var = new e76();
        e76Var.i1(0);
        d95Var.setLayoutManager(e76Var);
        rb5 rb5Var = new rb5(ed2Var, lb5Var.a, lb5Var);
        lb5Var.h4 = rb5Var;
        d95Var.setAdapter(rb5Var);
        rb5Var.F(d95Var, false);
        d95Var.setOnItemClickListener(new fa9(lb5Var) { // from class: y75
            public final /* synthetic */ lb5 b;

            {
                this.b = lb5Var;
            }

            @Override // fa9
            public final void d(int i62, View view4) {
                byte b32 = b5;
                lb5 lb5Var2 = this.b;
                switch (b32) {
                    case 0:
                        qb5 qb5Var = (qb5) view4;
                        if (qb5Var.getVideoParticipant() != null) {
                            lb5Var2.W0(qb5Var.getVideoParticipant());
                            break;
                        } else {
                            lb5Var2.W0(new fd2(qb5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        sb5 sb5Var = (sb5) view4;
                        if (sb5Var.getParticipant() != null) {
                            lb5Var2.W0(sb5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        d95Var.setOnItemLongClickListener(new a85(lb5Var, b5));
        d95Var.setVisibility(8);
        d95Var.i(new g95());
        h95 h95Var = new h95(lb5Var, launchActivity, lb5Var.J1, d95Var, lb5Var.R3, lb5Var.T2, this);
        lb5Var.T3 = h95Var;
        h95Var.setClipChildren(false);
        rb5Var.E(lb5Var.R3, h95Var);
        if (lb5Var.f4 != null) {
            lb5Var.g4.G(lb5Var.R3, h95Var);
        }
        i95 i95Var = new i95(lb5Var, launchActivity);
        lb5Var.t4 = i95Var;
        j95 j95Var = new j95(lb5Var, launchActivity, lb5Var.H1, lb5Var.J1, i95Var);
        lb5Var.l1 = j95Var;
        j95Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        j95Var.setInvalidateWithParent(true);
        i95Var.setProfileGalleryView(j95Var);
        l95 l95Var = new l95(lb5Var, launchActivity);
        lb5Var.s4 = l95Var;
        l95Var.setVisibility(8);
        j95Var.setVisibility(0);
        j95Var.b(new m95(lb5Var));
        n95 n95Var = new n95(lb5Var, launchActivity);
        lb5Var.U3 = n95Var;
        lb5Var.b.addView(h95Var);
        h95Var.addView(d95Var, rwe.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        lb5Var.o1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        lb5Var.z4 = view4;
        int[] iArr = lb5Var.C4;
        iArr[0] = lb5Var.O3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, lb5Var.C4);
        lb5Var.B4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        lb5Var.b.addView(view4, rwe.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        lb5Var.A4 = view5;
        view5.setBackgroundColor(lb5Var.C4[0]);
        lb5Var.b.addView(view5, rwe.e(-1, 0, 83));
        gc5 gc5Var = new gc5(launchActivity);
        lb5Var.V1 = gc5Var;
        gc5Var.setDelegate(new o95(lb5Var));
        gc5Var.setClickCellDelegate(new p95(lb5Var));
        ed2 ed2Var2 = lb5Var.T2;
        if (ed2Var2 != null) {
            gc5Var.G0(lb5Var.n1.a, ed2Var2.h(false));
        }
        lb5Var.b.addView(gc5Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db6 db6Var = new db6(launchActivity);
        lb5Var.k3 = db6Var;
        db6Var.setOnContentHeightChanged(new z75(lb5Var, (byte) 1));
        lb5Var.b.addView(db6Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.l3 = new ab6(new q95(lb5Var));
        in inVar = new in(launchActivity, false, true, true);
        lb5Var.F1 = inVar;
        inVar.setGravity(17);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTextColor(-1);
        inVar.b(0.4f, 320L, v43.h);
        inVar.setTypeface(hl.o());
        lb5Var.b.addView(lb5Var.o1);
        r95 r95Var = new r95(lb5Var, launchActivity, lb5Var.E1, LaunchActivity.Q(), lb5Var.J0);
        lb5Var.A1 = r95Var;
        r95Var.K = true;
        r95Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lb5Var.W1)});
        r95Var.getEditText().setLinkTextColor(-11683585);
        r95Var.setHint(xd6.L0(2131743575));
        r95Var.getEditText().addTextChangedListener(new s95(lb5Var));
        r95Var.s();
        t95 t95Var = new t95(lb5Var, launchActivity);
        lb5Var.z1 = t95Var;
        lb5Var.b.addView(t95Var, rwe.c(-1.0f, -1));
        u95 u95Var = new u95(launchActivity);
        lb5Var.y1 = u95Var;
        u95Var.addView(r95Var, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        u95Var.addView(inVar, rwe.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        inVar.setTranslationY(-hl.M(20.0f));
        lb5Var.b.addView(u95Var, rwe.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        lb5Var.C1 = imageView2;
        int i15 = xrb.i6;
        vsb.R(imageView2, xrb.f0(lb5Var.T(i15), 1, -1), null, vsb.M(i15), lb5Var.J0);
        int i16 = xrb.f7;
        trb trbVar = lb5Var.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView2, i16, trbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new x75(lb5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        lb5Var.B1 = imageView3;
        vsb.R(imageView3, xrb.f0(lb5Var.T(i15), 1, -1), null, vsb.M(i15), lb5Var.J0);
        vsb.s(imageView3, xrb.v6, lb5Var.J0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new x75(lb5Var, (byte) 4));
        u95Var.addView(imageView2, rwe.e(48, 48, 85));
        u95Var.addView(imageView3, rwe.e(48, 48, 85));
        lb5Var.b.addView(n95Var);
        l95Var.addView(j95Var, rwe.c(-1.0f, -1));
        l95Var.addView(i95Var, rwe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        lb5Var.b.addView(l95Var, rwe.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        lb5Var.E0(false);
        lb5Var.I1.f();
        if (v5) {
            lb5Var.g4.I(lb5Var.f4, false);
        }
        lb5Var.C2 = lb5Var.I1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            lb5Var.L1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (gd2.T(lb5Var.S2) && (chat2 = lb5Var.S2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            lb5Var.b.addView(textView, rwe.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            kt7 kt7Var = new kt7(launchActivity);
            kt7Var.setTextColor(-1);
            kt7Var.setSelectorColor(-9598483);
            kt7Var.setTextOffset(hl.M(10.0f));
            kt7Var.setItemCount(5);
            w95 w95Var = new w95(launchActivity);
            w95Var.setItemCount(5);
            w95Var.setTextColor(-1);
            w95Var.setSelectorColor(-9598483);
            w95Var.setTextOffset(-hl.M(10.0f));
            x95 x95Var = new x95(launchActivity);
            x95Var.setItemCount(5);
            x95Var.setTextColor(-1);
            x95Var.setSelectorColor(-9598483);
            x95Var.setTextOffset(-hl.M(34.0f));
            y95 y95Var = new y95(launchActivity);
            lb5Var.M1 = y95Var;
            y95Var.setLines(1);
            y95Var.setSingleLine(true);
            y95Var.setEllipsize(TextUtils.TruncateAt.END);
            y95Var.setGravity(17);
            y95Var.setTextColor(-1);
            y95Var.setTypeface(hl.o());
            y95Var.setTextSize(1, 14.0f);
            lb5Var.b.addView(y95Var, rwe.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            y95Var.setOnClickListener(new b85(lb5Var, kt7Var, w95Var, x95Var, chat, k5Var, inputPeer2, (byte) 0));
            aa5 aa5Var = new aa5(launchActivity2, kt7Var, w95Var, x95Var);
            lb5Var.K1 = aa5Var;
            aa5Var.setWeightSum(1.0f);
            aa5Var.setOrientation(0);
            lb5Var.b.addView(aa5Var, rwe.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            aa5Var.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
            kt7Var.setMinValue(0);
            kt7Var.setMaxValue(365);
            kt7Var.setWrapSelectorWheel(false);
            kt7Var.setFormatter(new pm0(currentTimeMillis, calendar, i17, (byte) 1));
            ot otVar = new ot((Object) this, (Object) kt7Var, (Object) w95Var, (Object) x95Var, (byte) 12);
            kt7Var.setOnValueChangedListener(otVar);
            w95Var.setMinValue(0);
            w95Var.setMaxValue(23);
            aa5Var.addView(w95Var, rwe.l(0.2f, 0, lq7.s4));
            w95Var.setFormatter(new d85((byte) 0));
            w95Var.setOnValueChangedListener(otVar);
            x95Var.setMinValue(0);
            x95Var.setMaxValue(59);
            x95Var.setValue(0);
            x95Var.setFormatter(new d85((byte) 1));
            aa5Var.addView(x95Var, rwe.l(0.3f, 0, lq7.s4));
            x95Var.setOnValueChangedListener(otVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            kt7Var.setValue(i18 != i19 ? 1 : 0);
            x95Var.setValue(i20);
            w95Var.setValue(i21);
            lb5Var = this;
            jj.g(y95Var, textView, 0L, 604800L, 2, kt7Var, w95Var, x95Var);
        } else {
            launchActivity2 = launchActivity;
        }
        ba5 ba5Var = new ba5(lb5Var, (ViewGroup) lb5Var.getWindow().getDecorView(), lb5Var.b);
        lb5Var.V3 = ba5Var;
        ba5Var.E = new ca5(lb5Var);
        j95Var.setPinchToZoomHelper(ba5Var);
        final byte b6 = 0;
        lb5Var.r1.setOnClickListener(new View.OnClickListener(lb5Var) { // from class: e85
            public final /* synthetic */ lb5 b;

            {
                this.b = lb5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                lb5 lb5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = lb5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            lb5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, lq7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                lb5Var2.M1(true, false);
                                lb5Var2.L1(false);
                                lb5Var2.T2.B();
                                lb5Var2.E0(true);
                                lb5Var2.o1.requestLayout();
                                break;
                            } else {
                                lb5Var2.c2[0].d(1, false);
                                if (lb5Var2.t2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    da5 da5Var = new da5(lb5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    lb5Var2.t2 = da5Var;
                                    da5Var.setBottomPadding(lb5Var2.b.getPaddingBottom());
                                    lb5Var2.c.addView(lb5Var2.t2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        h95 h95Var2 = lb5Var2.T3;
                        l04 l04Var = h95Var2.i0;
                        if (h95Var2.h0) {
                            hl.r(l04Var);
                        }
                        hl.e3(l04Var, 3000L);
                        h95Var2.h0 = true;
                        ed2 ed2Var22 = lb5Var2.T2;
                        if (ed2Var22 != null && !ed2Var22.k()) {
                            lb5Var2.F1();
                            lb5.m1(launchActivity3, new z75(lb5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            lb5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        lb5Var.K1(false);
        lb5Var.F1();
        lb5Var.L1(false);
        lb5Var.M1(false, false);
        lb5Var.v1(0.0f);
        lb5Var.N1();
        lb5Var.b.addView(new FrameLayout(launchActivity2), rwe.e(-1, lq7.d3, 87));
        lb5Var.u1.setOnClickListener(new x75(lb5Var, (byte) 5));
        lb5Var.K0();
        c3f.a(lb5Var.r1);
        c3f.a(lb5Var.s1);
        c3f.a(lb5Var.p1);
        c3f.a(lb5Var.q1);
        c3f.a(lb5Var.v1);
        c3f.a(lb5Var.t1);
        c3f.a(lb5Var.u1);
        ViewGroup viewGroup2 = lb5Var.b;
        a85 a85Var = new a85(lb5Var, (byte) 1);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(viewGroup2, a85Var);
    }

    public static void A1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public static void T0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        lb5 lb5Var;
        TLRPC.GroupCall groupCall;
        ed2 ed2Var;
        if (s5 == null && vu9.Q0 == null) {
            if (inputPeer != null) {
                ed2 g1 = ef7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                lb5 lb5Var2 = new lb5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                s5 = lb5Var2;
                lb5Var = lb5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (ed2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = ed2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !ed2Var.k()) {
                    if (vu9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    vu9 vu9Var = new vu9(launchActivity, k5Var, ed2Var, ef7.s1(k5Var.a).M0(Long.valueOf(ed2Var.c)));
                    vu9.Q0 = vu9Var;
                    vu9Var.show();
                    return;
                }
                TLRPC.Chat M0 = ef7.s1(k5Var.a).M0(Long.valueOf(ed2Var.c));
                ed2Var.b(true);
                lb5Var = new lb5(launchActivity, k5Var, ed2Var, M0, null, z, str);
                s5 = lb5Var;
                launchActivity2 = launchActivity;
            }
            lb5Var.b2 = launchActivity2;
            hl.d3(new wm3((byte) 12));
        }
    }

    public static String X0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return xd6.M0(2131743143, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? xd6.M0(2131743144, null) : xd6.M0(2131743145, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? xd6.M0(2131743147, null) : str;
    }

    public static String Y0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? xd6.M0(2131743142, null) : xd6.a0(null, null, 2131743141, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? xd6.M0(2131743139, null) : xd6.M0(2131743140, null) : xd6.M0(2131743138, null);
    }

    public static String c1() {
        return vx3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean i1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void m1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            ed2 ed2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !gd2.w(14, chat)) {
                r1(ed2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            id idVar = alertDialog$Builder.a;
            if (isConference) {
                idVar.S = xd6.M0(2131743112, null);
                idVar.U = xd6.M0(2131743113, null);
            } else if (gd2.W(chat)) {
                idVar.S = xd6.M0(2131743115, null);
                idVar.U = xd6.M0(2131743116, null);
            } else {
                idVar.S = xd6.M0(2131743005, null);
                idVar.U = xd6.M0(2131743006, null);
            }
            sharedInstance.getAccount();
            ch2[] ch2VarArr = new ch2[1];
            LinearLayout i = jl9.i(context, 1);
            if (!sharedInstance.isConference() || (ed2Var != null && (groupCall = ed2Var.b) != null && groupCall.creator)) {
                ch2 ch2Var = new ch2(context, 1);
                ch2VarArr[0] = ch2Var;
                ch2Var.setBackground(xrb.L0(false));
                if (z) {
                    ch2VarArr[0].setTextColor(xrb.w0(null, xrb.j5, false));
                } else {
                    ch2VarArr[0].setTextColor(xrb.w0(null, xrb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ch2VarArr[0].getCheckBoxView();
                    int i2 = xrb.ih;
                    int i3 = xrb.gh;
                    int i4 = xrb.eh;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                ch2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ch2VarArr[0].e(xd6.M0(2131743114, null), "", false, false, false);
                } else if (gd2.W(chat)) {
                    ch2VarArr[0].e(xd6.M0(2131743117, null), "", false, false, false);
                } else {
                    ch2VarArr[0].e(xd6.M0(2131743007, null), "", false, false, false);
                }
                ch2VarArr[0].setPadding(xd6.a0 ? hl.M(16.0f) : hl.M(8.0f), 0, xd6.a0 ? hl.M(8.0f) : hl.M(16.0f), 0);
                i.addView(ch2VarArr[0], rwe.o(-1, -2));
                ch2VarArr[0].setOnClickListener(new je(ch2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            idVar.J = xrb.gh;
            alertDialog$Builder.j(xd6.M0(2131743008, null), new ln1((Object) ed2Var, (Object) ch2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            if (z) {
                idVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    idVar.getWindow().setType(2038);
                } else {
                    idVar.getWindow().setType(2003);
                }
                idVar.getWindow().clearFlags(2);
            }
            if (!z) {
                idVar.j(xrb.w0(null, xrb.lh, false));
            }
            idVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.mh, null);
            }
            idVar.o(xrb.w0(null, xrb.Yg, false));
        }
    }

    public static void r1(ed2 ed2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ed2Var != null) {
            ArrayList arrayList = ed2Var.f;
            ArrayList arrayList2 = ed2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(j);
            if (groupCallParticipant != null) {
                ed2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                ed2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (a77.B1(((fd2) arrayList.get(i)).a.peer) == a77.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = ed2Var.b;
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
        lq7.e().k(lq7.u2, new Object[0]);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 2) {
            P0();
            N0();
            O0();
            float f3 = 1.0f - this.o5.e;
            u85 u85Var = this.o1;
            u85Var.setAlpha(f3);
            this.T3.setProgressToHideUi(f);
            this.e4.invalidate();
            this.b.invalidate();
            u85Var.invalidate();
        }
        if (i == 3) {
            Q0();
            P0();
            R0();
            M0();
            this.b.invalidate();
        }
        if (i == 4) {
            P0();
            this.z1.invalidate();
            this.A1.invalidate();
        }
        if (i == 5) {
            P0();
            this.b.invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (gd2.w(2, r35.S2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0313, code lost:
    
        if (r12 == (-a1())) goto L101;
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
    public final boolean B1(View view) {
        be5 be5Var;
        jb5 jb5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        mp5 m;
        mp5 m2;
        boolean z2;
        wa5 wa5Var;
        TLRPC.FileLocation fileLocation;
        int x;
        int y;
        float y2;
        int measuredHeight;
        int i2;
        boolean z3;
        ?? r5;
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
        if (!this.Q1.k() && getContext() != null) {
            if (this.R4 || this.Y3) {
                U0(true);
                return false;
            }
            pa5 pa5Var = this.U4;
            if (pa5Var != null) {
                pa5Var.dismiss();
                this.U4 = null;
                return false;
            }
            S0();
            if (view instanceof sb5) {
                sb5 sb5Var = (sb5) view;
                if (sb5Var.getParticipant() != this.T2.z) {
                    be5Var = new be5(sb5Var.getContext());
                    be5Var.e(this.n1, sb5Var.getParticipant().a, this.T2, a77.B1(this.u2), null, false);
                    ul ulVar = be5Var.s;
                    if (ulVar != null) {
                        ulVar.f();
                    }
                    this.Q4 = false;
                    this.N4 = sb5Var;
                    this.O4 = sb5Var.getRenderer();
                    if (!v5 && !u5) {
                        this.b.addView(be5Var, rwe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (be5Var != null) {
                        boolean z4 = (u5 || v5 || hl.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = be5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new rp1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new a85(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.u4 = linearLayout;
                            oa5 oa5Var = new oa5(getContext(), linearLayout, linearLayout2);
                            oa5Var.setMinimumWidth(hl.M(240.0f));
                            oa5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, xrb.kh, false));
                            if (linearLayout2 == null || be5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                jb5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                oa5Var.addView(linearLayout2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                jb5Var = new jb5(this, getContext(), participant);
                                linearLayout2.addView(jb5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(hl.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            oa5Var.addView(linearLayout, rwe.k(0.0f, jb5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            yc ycVar = new yc(getContext(), oa5Var);
                            ycVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ycVar, rwe.c(-2.0f, -2));
                            long B1 = a77.B1(participant.peer);
                            jb5 jb5Var2 = jb5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof TLRPC.TL_peerUser;
                            k5 k5Var = this.n1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (gd2.T(this.S2)) {
                                ef7 s1 = ef7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                ik6 ik6Var = (ik6) s1.q1.f(a1());
                                TLRPC.ChannelParticipant channelParticipant = ik6Var == null ? null : (TLRPC.ChannelParticipant) ik6Var.f(j2);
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
                                TLRPC.ChatFull N0 = ef7.s1(k5Var.a).N0(a1());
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
                            if (be5Var.c()) {
                                if (h1() && be5Var.L) {
                                    str = null;
                                    b00.s(null, 2131743038, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(xd6.M0(be5Var.b.getImageReceiver().E() ? 2131743149 : 2131742886, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (B1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743151;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743061;
                                    }
                                    arrayList.add(xd6.M0(i4, str3));
                                } else {
                                    arrayList.add(xd6.M0(TextUtils.isEmpty(str4) ? 2131743150 : 2131743060, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (B1 > 0) {
                                    i3 = 2131743059;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743058;
                                }
                                arrayList.add(xd6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (H0()) {
                                if (!h1() && z && participant.muted) {
                                    if (h1() && participant.muted_by_you) {
                                        b00.t(null, 2131742962, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    b00.t(null, 2131743003, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(xd6.M0(2131743044, null));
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
                                    if (j3 != 0 && !gd2.m0(this.a, j3)) {
                                        b00.s(null, 2131742997, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (h1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            ed2 ed2Var = this.T2;
                                            if (ed2Var != null && (groupCall = ed2Var.b) != null && groupCall.creator) {
                                                b00.s(null, 2131742955, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                b00.s(null, 2131742995, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (h1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    b00.t(null, 2131742962, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    b00.t(null, 2131743002, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !gd2.m0(this.a, j4)) {
                                        b00.t(null, 2131742997, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                b00.t(null, 2131742996, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = xrb.Yg;
                                    z3 = false;
                                    r5 = 0;
                                    a8Var.d(xrb.w0(null, i8, false), xrb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r5 = 0;
                                    int i9 = xrb.mh;
                                    a8Var.d(xrb.w0(null, i9, false), xrb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(xrb.w0(r5, xrb.Vg, z3));
                                a8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r5);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new jf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            ycVar.addView(oa5Var, rwe.x(-2, -2, 51));
                            ua5 ua5Var = this.J1;
                            ua5Var.F0();
                            this.R1.X = false;
                            this.M4 = be5Var;
                            be5Var.setAboutVisible(true);
                            this.b.invalidate();
                            ua5Var.invalidate();
                            AnimatorSet animatorSet = this.T4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.X3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (B1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = ef7.s1(i10).X1(Long.valueOf(B1));
                                m = mp5.m(i11, 0, X1);
                                m2 = mp5.m(i11, 1, X1);
                                j = B1;
                                if (ef7.s1(this.a).Y1(j) == null) {
                                    ef7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = B1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = ef7.s1(i12).M0(Long.valueOf(-j));
                                m = mp5.m(i13, 0, M0);
                                m2 = mp5.m(i13, 1, M0);
                            }
                            mc5 mc5Var = this.O4;
                            boolean z7 = mc5Var != null && mc5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    de0 avatarImageView = this.M4.getAvatarImageView();
                                    j95 j95Var = this.l1;
                                    j95Var.setParentAvatarImage(avatarImageView);
                                    j95Var.setHasActiveVideo(z7);
                                    j95Var.M(j, true);
                                    j95Var.setCreateThumbFromParent(true);
                                    j95Var.H(null, m, m2, true);
                                    mc5 mc5Var2 = this.O4;
                                    if (mc5Var2 != null) {
                                        mc5Var2.h = true;
                                        mc5Var2.j(true);
                                    }
                                    if (a77.B1(this.u2) == j && this.a4 != null && (wa5Var = this.b4) != null && (fileLocation = wa5Var.c) != null) {
                                        j95Var.A(wa5Var.d, mp5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.Y3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.X3, rwe.c(-2.0f, -2));
                                this.Z3 = true;
                                n95 n95Var = this.U3;
                                if (n95Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.u0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - hl.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -hl.m);
                                    this.b2.N().getView().draw(canvas);
                                    canvas.drawColor(fn2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -hl.m);
                                    this.v4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.v4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / lq7.J2));
                                    n95Var.setBackground(new BitmapDrawable(createBitmap));
                                    n95Var.setAlpha(0.0f);
                                    n95Var.setVisibility(0);
                                    n95Var.bringToFront();
                                    z8 = true;
                                }
                                this.R4 = z8;
                                this.s4.setVisibility(i2);
                                if (jb5Var2 != null) {
                                    jb5Var2.invalidate();
                                }
                                t1(z8, be5Var);
                                qb5 qb5Var = this.P4;
                                if (qb5Var != null) {
                                    qb5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.Y3 = false;
                            pa5 pa5Var2 = new pa5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.U4 = pa5Var2;
                            pa5Var2.e = true;
                            pa5Var2.c = (short) 220;
                            pa5Var2.setOutsideTouchable(true);
                            this.U4.setClippingEnabled(true);
                            this.U4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.U4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                            this.U4.setInputMethodMode(2);
                            this.U4.setSoftInputMode(0);
                            this.U4.getContentView().setFocusableInTouchMode(true);
                            qb5 qb5Var2 = this.P4;
                            if (qb5Var2 != null) {
                                boolean z9 = u5;
                                h95 h95Var = this.T3;
                                d95 d95Var = this.e4;
                                if (z9) {
                                    x = hl.M(32.0f) + (((int) (h95Var.getX() + (d95Var.getX() + qb5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (h95Var.getY() + (d95Var.getY() + this.P4.getY()))) - hl.M(6.0f);
                                } else {
                                    int x2 = ((int) (h95Var.getX() + (d95Var.getX() + qb5Var2.getX()))) - hl.M(14.0f);
                                    y = (int) ((h95Var.getY() + (d95Var.getY() + this.P4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((ua5Var.getX() + ua5Var.getMeasuredWidth()) + hl.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.Q4) {
                                    y2 = be5Var.getY() + ua5Var.getY();
                                    measuredHeight = be5Var.getClipHeight();
                                } else if (this.N4 != null) {
                                    y2 = this.N4.getY() + ua5Var.getY();
                                    measuredHeight = this.N4.getMeasuredHeight();
                                } else {
                                    y = (int) ua5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.U4.showAtLocation(ua5Var, 51, x, y);
                            this.T4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.L4, sn.b, 0, 100));
                            this.T4.playTogether(arrayList5);
                            this.T4.setDuration(150L);
                            this.T4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof qb5) {
                    qb5 qb5Var3 = (qb5) view;
                    if (qb5Var3.getParticipant() != this.T2.z.a) {
                        be5Var = new be5(qb5Var3.getContext());
                        be5Var.e(this.n1, qb5Var3.getParticipant(), this.T2, a77.B1(this.u2), null, false);
                        ul ulVar2 = be5Var.s;
                        if (ulVar2 != null) {
                            ulVar2.f();
                        }
                        this.Q4 = false;
                        this.P4 = qb5Var3;
                        mc5 renderer = qb5Var3.getRenderer();
                        this.O4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.O4 = null;
                        }
                        this.b.addView(be5Var, rwe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    be5Var = (be5) view;
                    this.Q4 = true;
                }
                if (be5Var != null) {
                }
            }
        }
        return false;
    }

    public final void C1(View view) {
        if (this.f2 == null) {
            oi5 oi5Var = new oi5(8, null, getContext(), true);
            this.f2 = oi5Var;
            oi5Var.setAlpha(0.0f);
            this.f2.setVisibility(4);
            this.f2.setShowingDuration(3000L);
            this.b.addView(this.f2, rwe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = gd2.W(this.S2);
            oi5 oi5Var2 = this.f2;
            if (W) {
                oi5Var2.setText(xd6.M0(2131743109, null));
            } else {
                oi5Var2.setText(xd6.M0(2131742991, null));
            }
            this.f2.b();
        }
        this.f2.setExtraTranslationY(-hl.m);
        this.f2.c(view);
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void D1() {
        ed2 ed2Var = this.T2;
        if (ed2Var == null || ed2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ed2 ed2Var2 = this.T2;
        togglegroupcallsettings.call = ed2Var2.h(ed2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.T2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        gp3 gp3Var = Utilities.d;
        Objects.requireNonNull(gp3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ze2(gp3Var, (byte) 0), new i85(this, (byte) 1));
    }

    @Override // nx0
    public final boolean E() {
        return !this.T3.b;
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
    public final void E0(boolean z) {
        ua5 ua5Var;
        gb5 gb5Var;
        h95 h95Var;
        ua5 ua5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        ua5 ua5Var3;
        h95 h95Var2;
        boolean z3;
        d95 d95Var;
        ?? r0;
        ?? r8;
        ed2 ed2Var;
        boolean z4;
        fd2 fd2Var;
        fd2 fd2Var2;
        ub9 H;
        bj4 bj4Var;
        lb5 lb5Var = this;
        gb5 gb5Var2 = lb5Var.I1;
        h95 h95Var3 = lb5Var.T3;
        if (h95Var3 == null || (ua5Var = lb5Var.J1) == null || lb5Var.T2 == null || lb5Var.l2) {
            return;
        }
        if (h95Var3.b) {
            h95Var3.setVisibleParticipant(true);
        }
        long B1 = a77.B1(lb5Var.T2.J);
        if (B1 != a77.B1(lb5Var.u2) && lb5Var.T2.d.f(B1) != null) {
            lb5Var.u2 = lb5Var.T2.J;
        }
        int childCount = ua5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = ua5Var.getChildAt(i8);
            ub9 H2 = ua5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = lb5Var.j2;
        arrayList3.clear();
        if (!v5) {
            arrayList3.addAll(lb5Var.T2.f);
        } else if (h95Var3.b) {
            arrayList3.addAll(lb5Var.T2.f);
            fd2 fd2Var3 = h95Var3.e;
            if (fd2Var3 != null) {
                arrayList3.remove(fd2Var3);
            }
        }
        if (ua5Var.getItemAnimator() != null && !z) {
            ua5Var.setItemAnimator(null);
        } else if (ua5Var.getItemAnimator() == null && z) {
            ua5Var.setItemAnimator(lb5Var.Q1);
        }
        try {
            bj4Var = new bj4((Object) gb5Var2, (byte) 6);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    gb5Var = gb5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                gb5Var = gb5Var2;
                ua5Var2 = ua5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                h95Var = h95Var3;
            }
        } catch (Exception e3) {
            e = e3;
            gb5Var = gb5Var2;
            h95Var = h95Var3;
            ua5Var2 = ua5Var;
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
                        h95Var = h95Var3;
                    } catch (Exception e4) {
                        e = e4;
                        h95Var = h95Var3;
                    }
                    try {
                        ua5Var2 = ua5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        lb5Var = this;
                                        gb5Var = gb5Var2;
                                        try {
                                            lb5Var.y1(gb5Var2.L, gb5Var2.x, gb5Var2.d, gb5Var2.e, gb5Var2.f, gb5Var2.h, gb5Var2.n, gb5Var2.r, gb5Var2.s, gb5Var2.w, gb5Var2.H, gb5Var2.I, gb5Var2.J, gb5Var2.K, gb5Var2.y, gb5Var2.E);
                                            gb5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        lb5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        gb5Var = gb5Var2;
                                        ed4.g(e, z2);
                                        gb5Var.f();
                                        ArrayList arrayList4 = lb5Var.T2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = lb5Var.x2;
                                        arrayList5.clear();
                                        arrayList5.addAll(lb5Var.T2.g);
                                        ArrayList arrayList6 = lb5Var.y2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = lb5Var.z2;
                                        arrayList7.clear();
                                        arrayList7.addAll(lb5Var.T2.j);
                                        ArrayList arrayList8 = lb5Var.A2;
                                        arrayList8.clear();
                                        arrayList8.addAll(lb5Var.T2.m);
                                        ArrayList arrayList9 = lb5Var.B2;
                                        arrayList9.clear();
                                        arrayList9.addAll(lb5Var.T2.l);
                                        gb5 gb5Var3 = gb5Var;
                                        lb5Var.C2 = gb5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            ua5Var3 = ua5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            ua5Var2 = ua5Var3;
                                        }
                                        boolean c = h95Var.c();
                                        h95Var2 = h95Var;
                                        if (h95Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            rb5 rb5Var = lb5Var.h4;
                                            d95Var = lb5Var.e4;
                                            rb5Var.G(d95Var, z2);
                                            if (d95Var.getVisibility() == 0) {
                                            }
                                            if (v5) {
                                            }
                                            if (ua5Var3.getVisibility() == 0) {
                                            }
                                            r0 = lb5Var.S3;
                                            r0.clear();
                                            r0.addAll(lb5Var.R3);
                                            while (r8 < r0.size()) {
                                            }
                                            ed2Var = lb5Var.T2;
                                            if (ed2Var != null) {
                                            }
                                            ed2 ed2Var2 = lb5Var.T2;
                                            if (ed2Var2 != null) {
                                            }
                                            lb5Var.r5.a(z4, z);
                                            if (z4 == lb5Var.y4) {
                                            }
                                        }
                                        z3 = false;
                                        rb5 rb5Var2 = lb5Var.h4;
                                        d95Var = lb5Var.e4;
                                        rb5Var2.G(d95Var, z2);
                                        if (d95Var.getVisibility() == 0) {
                                        }
                                        if (v5) {
                                        }
                                        if (ua5Var3.getVisibility() == 0) {
                                        }
                                        r0 = lb5Var.S3;
                                        r0.clear();
                                        r0.addAll(lb5Var.R3);
                                        while (r8 < r0.size()) {
                                        }
                                        ed2Var = lb5Var.T2;
                                        if (ed2Var != null) {
                                        }
                                        ed2 ed2Var22 = lb5Var.T2;
                                        if (ed2Var22 != null) {
                                        }
                                        lb5Var.r5.a(z4, z);
                                        if (z4 == lb5Var.y4) {
                                        }
                                    }
                                    try {
                                        g18.a(lb5Var.l5, true).b(bj4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        ed4.g(e, z2);
                                        gb5Var.f();
                                        ArrayList arrayList42 = lb5Var.T2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = lb5Var.x2;
                                        arrayList52.clear();
                                        arrayList52.addAll(lb5Var.T2.g);
                                        ArrayList arrayList62 = lb5Var.y2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = lb5Var.z2;
                                        arrayList72.clear();
                                        arrayList72.addAll(lb5Var.T2.j);
                                        ArrayList arrayList82 = lb5Var.A2;
                                        arrayList82.clear();
                                        arrayList82.addAll(lb5Var.T2.m);
                                        ArrayList arrayList92 = lb5Var.B2;
                                        arrayList92.clear();
                                        arrayList92.addAll(lb5Var.T2.l);
                                        gb5 gb5Var32 = gb5Var;
                                        lb5Var.C2 = gb5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            ua5Var3 = ua5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            ua5Var2 = ua5Var3;
                                        }
                                        boolean c2 = h95Var.c();
                                        h95Var2 = h95Var;
                                        if (h95Var2.b) {
                                        }
                                        z3 = false;
                                        rb5 rb5Var22 = lb5Var.h4;
                                        d95Var = lb5Var.e4;
                                        rb5Var22.G(d95Var, z2);
                                        if (d95Var.getVisibility() == 0) {
                                        }
                                        if (v5) {
                                        }
                                        if (ua5Var3.getVisibility() == 0) {
                                        }
                                        r0 = lb5Var.S3;
                                        r0.clear();
                                        r0.addAll(lb5Var.R3);
                                        while (r8 < r0.size()) {
                                        }
                                        ed2Var = lb5Var.T2;
                                        if (ed2Var != null) {
                                        }
                                        ed2 ed2Var222 = lb5Var.T2;
                                        if (ed2Var222 != null) {
                                        }
                                        lb5Var.r5.a(z4, z);
                                        if (z4 == lb5Var.y4) {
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
                            gb5Var = gb5Var2;
                            ed4.g(e, z2);
                            gb5Var.f();
                            ArrayList arrayList422 = lb5Var.T2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = lb5Var.x2;
                            arrayList522.clear();
                            arrayList522.addAll(lb5Var.T2.g);
                            ArrayList arrayList622 = lb5Var.y2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = lb5Var.z2;
                            arrayList722.clear();
                            arrayList722.addAll(lb5Var.T2.j);
                            ArrayList arrayList822 = lb5Var.A2;
                            arrayList822.clear();
                            arrayList822.addAll(lb5Var.T2.m);
                            ArrayList arrayList922 = lb5Var.B2;
                            arrayList922.clear();
                            arrayList922.addAll(lb5Var.T2.l);
                            gb5 gb5Var322 = gb5Var;
                            lb5Var.C2 = gb5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                ua5Var3 = ua5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                ua5Var2 = ua5Var3;
                            }
                            boolean c22 = h95Var.c();
                            h95Var2 = h95Var;
                            if (h95Var2.b) {
                            }
                            z3 = false;
                            rb5 rb5Var222 = lb5Var.h4;
                            d95Var = lb5Var.e4;
                            rb5Var222.G(d95Var, z2);
                            if (d95Var.getVisibility() == 0) {
                            }
                            if (v5) {
                            }
                            if (ua5Var3.getVisibility() == 0) {
                            }
                            r0 = lb5Var.S3;
                            r0.clear();
                            r0.addAll(lb5Var.R3);
                            while (r8 < r0.size()) {
                            }
                            ed2Var = lb5Var.T2;
                            if (ed2Var != null) {
                            }
                            ed2 ed2Var2222 = lb5Var.T2;
                            if (ed2Var2222 != null) {
                            }
                            lb5Var.r5.a(z4, z);
                            if (z4 == lb5Var.y4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        ua5Var2 = ua5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        gb5Var = gb5Var2;
                        ed4.g(e, z2);
                        gb5Var.f();
                        ArrayList arrayList4222 = lb5Var.T2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = lb5Var.x2;
                        arrayList5222.clear();
                        arrayList5222.addAll(lb5Var.T2.g);
                        ArrayList arrayList6222 = lb5Var.y2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = lb5Var.z2;
                        arrayList7222.clear();
                        arrayList7222.addAll(lb5Var.T2.j);
                        ArrayList arrayList8222 = lb5Var.A2;
                        arrayList8222.clear();
                        arrayList8222.addAll(lb5Var.T2.m);
                        ArrayList arrayList9222 = lb5Var.B2;
                        arrayList9222.clear();
                        arrayList9222.addAll(lb5Var.T2.l);
                        gb5 gb5Var3222 = gb5Var;
                        lb5Var.C2 = gb5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            ua5Var3 = ua5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            ua5Var2 = ua5Var3;
                        }
                        boolean c222 = h95Var.c();
                        h95Var2 = h95Var;
                        if (h95Var2.b) {
                        }
                        z3 = false;
                        rb5 rb5Var2222 = lb5Var.h4;
                        d95Var = lb5Var.e4;
                        rb5Var2222.G(d95Var, z2);
                        if (d95Var.getVisibility() == 0) {
                        }
                        if (v5) {
                        }
                        if (ua5Var3.getVisibility() == 0) {
                        }
                        r0 = lb5Var.S3;
                        r0.clear();
                        r0.addAll(lb5Var.R3);
                        while (r8 < r0.size()) {
                        }
                        ed2Var = lb5Var.T2;
                        if (ed2Var != null) {
                        }
                        ed2 ed2Var22222 = lb5Var.T2;
                        if (ed2Var22222 != null) {
                        }
                        lb5Var.r5.a(z4, z);
                        if (z4 == lb5Var.y4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    h95Var = h95Var3;
                    ua5Var2 = ua5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                gb5Var = gb5Var2;
                arrayList = arrayList3;
                i2 = i7;
                h95Var = h95Var3;
                ua5Var2 = ua5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            gb5Var = gb5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            h95Var = h95Var3;
            ua5Var2 = ua5Var;
            ed4.g(e, z2);
            gb5Var.f();
            ArrayList arrayList42222 = lb5Var.T2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = lb5Var.x2;
            arrayList52222.clear();
            arrayList52222.addAll(lb5Var.T2.g);
            ArrayList arrayList62222 = lb5Var.y2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = lb5Var.z2;
            arrayList72222.clear();
            arrayList72222.addAll(lb5Var.T2.j);
            ArrayList arrayList82222 = lb5Var.A2;
            arrayList82222.clear();
            arrayList82222.addAll(lb5Var.T2.m);
            ArrayList arrayList92222 = lb5Var.B2;
            arrayList92222.clear();
            arrayList92222.addAll(lb5Var.T2.l);
            gb5 gb5Var32222 = gb5Var;
            lb5Var.C2 = gb5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                ua5Var3 = ua5Var2;
                if (i5 < i4) {
                }
                i5++;
                ua5Var2 = ua5Var3;
            }
            boolean c2222 = h95Var.c();
            h95Var2 = h95Var;
            if (h95Var2.b) {
            }
            z3 = false;
            rb5 rb5Var22222 = lb5Var.h4;
            d95Var = lb5Var.e4;
            rb5Var22222.G(d95Var, z2);
            if (d95Var.getVisibility() == 0) {
            }
            if (v5) {
            }
            if (ua5Var3.getVisibility() == 0) {
            }
            r0 = lb5Var.S3;
            r0.clear();
            r0.addAll(lb5Var.R3);
            while (r8 < r0.size()) {
            }
            ed2Var = lb5Var.T2;
            if (ed2Var != null) {
            }
            ed2 ed2Var222222 = lb5Var.T2;
            if (ed2Var222222 != null) {
            }
            lb5Var.r5.a(z4, z);
            if (z4 == lb5Var.y4) {
            }
        }
        ArrayList arrayList422222 = lb5Var.T2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            lb5Var.R1.g1(i2, view.getTop() - ua5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = lb5Var.x2;
        arrayList522222.clear();
        arrayList522222.addAll(lb5Var.T2.g);
        ArrayList arrayList622222 = lb5Var.y2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = lb5Var.z2;
        arrayList722222.clear();
        arrayList722222.addAll(lb5Var.T2.j);
        ArrayList arrayList822222 = lb5Var.A2;
        arrayList822222.clear();
        arrayList822222.addAll(lb5Var.T2.m);
        ArrayList arrayList922222 = lb5Var.B2;
        arrayList922222.clear();
        arrayList922222.addAll(lb5Var.T2.l);
        gb5 gb5Var322222 = gb5Var;
        lb5Var.C2 = gb5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            ua5Var3 = ua5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = ua5Var3.getChildAt(i5);
            if (((childAt2 instanceof be5) || (childAt2 instanceof tb5)) && (H = ua5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof be5) {
                    ((be5) childAt2).setDrawDivider(H.b() != gb5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((tb5) childAt2).setDrawDivider(H.b() != gb5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            ua5Var2 = ua5Var3;
        }
        boolean c22222 = h95Var.c();
        h95Var2 = h95Var;
        if (h95Var2.b && (fd2Var2 = h95Var2.e) != null && !ed2.E(fd2Var2.a, fd2Var2.b, lb5Var.T2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                lb5Var.W0(null);
            } else if (c22222) {
                z3 = false;
                lb5Var.W0((fd2) arrayList2.get(0));
            }
            rb5 rb5Var222222 = lb5Var.h4;
            d95Var = lb5Var.e4;
            rb5Var222222.G(d95Var, z2);
            if (d95Var.getVisibility() == 0) {
                hl.W3(d95Var);
            }
            if (v5) {
                lb5Var.g4.I(lb5Var.f4, z2);
            }
            if (ua5Var3.getVisibility() == 0) {
                hl.W3(ua5Var3);
            }
            r0 = lb5Var.S3;
            r0.clear();
            r0.addAll(lb5Var.R3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((mc5) r0.get(r8)).j(z2);
            }
            ed2Var = lb5Var.T2;
            if (ed2Var != null && h95Var2.b && (fd2Var = h95Var2.e) != null) {
                ed2Var.d.f(a77.B1(fd2Var.a.peer));
            }
            ed2 ed2Var2222222 = lb5Var.T2;
            z4 = (ed2Var2222222 != null || ed2Var2222222.f.isEmpty()) ? z3 : z2;
            lb5Var.r5.a(z4, z);
            if (z4 == lb5Var.y4) {
                lb5Var.y4 = z4;
                if (v5) {
                    lb5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        rb5 rb5Var2222222 = lb5Var.h4;
        d95Var = lb5Var.e4;
        rb5Var2222222.G(d95Var, z2);
        if (d95Var.getVisibility() == 0) {
        }
        if (v5) {
        }
        if (ua5Var3.getVisibility() == 0) {
        }
        r0 = lb5Var.S3;
        r0.clear();
        r0.addAll(lb5Var.R3);
        while (r8 < r0.size()) {
        }
        ed2Var = lb5Var.T2;
        if (ed2Var != null) {
            ed2Var.d.f(a77.B1(fd2Var.a.peer));
        }
        ed2 ed2Var22222222 = lb5Var.T2;
        if (ed2Var22222222 != null) {
        }
        lb5Var.r5.a(z4, z);
        if (z4 == lb5Var.y4) {
        }
    }

    public final void E1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ed2 ed2Var = this.T2;
        nqc nqcVar = this.u1;
        nqc nqcVar2 = this.q1;
        nqc nqcVar3 = this.s1;
        nqc nqcVar4 = this.p1;
        nqc nqcVar5 = this.r1;
        nqc nqcVar6 = this.t1;
        nqc nqcVar7 = this.v1;
        u85 u85Var = this.o1;
        boolean z7 = false;
        if (ed2Var == null || ed2Var.k()) {
            u85Var.c(nqcVar7, this.O2 > 0.1f, z);
            u85Var.c(nqcVar6, this.O2 > 0.1f, z);
            u85Var.c(nqcVar3, this.O2 > 0.1f, z);
            u85Var.c(nqcVar5, false, z);
            u85Var.c(nqcVar4, false, z);
            u85Var.c(nqcVar2, false, z);
            u85Var.c(nqcVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
        boolean z9 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || H0()) ? false : true;
        Boolean bool = this.m5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            TLRPC.GroupCall groupCall = this.T2.b;
            z2 = groupCall != null && groupCall.messages_enabled;
        }
        if ((z9 || !this.T2.c()) && !z8) {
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
        if (u5) {
            z5 = false;
        } else {
            z7 = z6;
        }
        u85Var.c(nqcVar7, true, z);
        u85Var.c(nqcVar6, true, z);
        u85Var.c(nqcVar5, z4, z);
        u85Var.c(nqcVar4, z7, z);
        u85Var.c(nqcVar3, z3, z);
        u85Var.c(nqcVar2, z5, z);
        u85Var.c(nqcVar, z2, z);
    }

    public final void F0(sb5 sb5Var, boolean z) {
        if (this.J) {
            return;
        }
        if (!z) {
            if (sb5Var.getRenderer() != null) {
                sb5Var.getRenderer().setPrimaryView(null);
                sb5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (sb5Var.getRenderer() == null) {
            sb5Var.setRenderer(mc5.c(this.R3, this.T3, sb5Var, null, null, sb5Var.getParticipant(), this.T2, this));
        }
    }

    public final void F1() {
        ed2 ed2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ed2 ed2Var2 = this.T2;
        r7 r7Var = this.b3;
        r7 r7Var2 = this.d3;
        if (ed2Var2 == null || ed2Var2.k()) {
            this.c3.setVisibility(4);
            r7Var2.setVisibility(8);
            if (this.T2 == null) {
                r7Var.setVisibility(8);
                return;
            }
        }
        if (this.e2) {
            return;
        }
        k5 k5Var = this.n1;
        TLRPC.Chat M0 = ef7.s1(k5Var.a).M0(Long.valueOf(a1()));
        if (M0 != null) {
            this.S2 = M0;
        }
        boolean y = gd2.y(3, this.S2);
        a8 a8Var = this.e3;
        if (y || (((!gd2.T(this.S2) || ((chat2 = this.S2) != null && chat2.megagroup)) && (gd2.t0(this.S2) || gd2.y(3, this.S2))) || (gd2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && gd2.t0(chat)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        ed2 ed2Var3 = this.T2;
        a8 a8Var2 = this.t3;
        a8 a8Var3 = this.s3;
        if (ed2Var3 == null || (groupCall2 = ed2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.T2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
        ed2 ed2Var4 = this.T2;
        a8 a8Var4 = this.h3;
        if (ed2Var4 == null || ed2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(qia.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(xd6.M0(qia.E0 ? 2131742924 : 2131742925, null));
        ed2 ed2Var5 = this.T2;
        int i = (ed2Var5 == null || ed2Var5.k() || !DictationAsr.G()) ? 8 : 0;
        a8 a8Var5 = this.i3;
        a8Var5.setVisibility(i);
        boolean a = ab6.a();
        this.j3.a(a, false);
        a8Var5.setSubtext(xd6.M0(a ? 2131744956 : 2131744957, null));
        H1();
        boolean H0 = H0();
        a8 a8Var6 = this.r3;
        a8 a8Var7 = this.f3;
        a8 a8Var8 = this.n3;
        a8 a8Var9 = this.o3;
        if (H0) {
            a8Var6.setVisibility(0);
            a8Var7.setVisibility(0);
            if (j1()) {
                a8Var8.setVisibility(0);
                a8Var9.setVisibility(8);
            } else if (this.T2.k()) {
                a8Var8.setVisibility(8);
                a8Var9.setVisibility(8);
            } else {
                a8Var8.setVisibility(0);
            }
            if (h1()) {
                a8Var8.setVisibility(8);
                a8Var7.setVisibility(8);
            }
            if (!this.T2.c() || this.T2.k()) {
                a8Var9.setVisibility(8);
            } else {
                a8Var9.setVisibility(0);
            }
            r7Var2.setVisibility(8);
            boolean z = this.T2.w;
            hb5 hb5Var = this.W2;
            hb5Var.f = z;
            hb5Var.d = 1.0f;
            hb5Var.invalidateSelf();
            boolean z2 = this.T2.w;
            z75 z75Var = this.x3;
            if (z2) {
                if (z75Var == null) {
                    z75 z75Var2 = new z75(this, (byte) 6);
                    this.x3 = z75Var2;
                    hl.e3(z75Var2, 1000L);
                }
                a8Var8.setText(xd6.M0(2131742967, null));
            } else {
                if (z75Var != null) {
                    hl.r(z75Var);
                    this.x3 = null;
                }
                a8Var8.setText(xd6.M0(2131742992, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(xd6.M0(2131743080, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(xd6.M0(2131743078, null), R.drawable.msg_screencast_off, null);
            }
            J1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || H0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.T2.c() || z4) || this.T2.k())) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(8);
            } else if (z4) {
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
                a8Var9.j(xd6.M0(2131743078, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(xd6.M0(2131743078, null));
            } else {
                a8Var9.j(xd6.M0(2131743080, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(xd6.M0(2131743080, null));
                r7Var2.setVisibility(8);
                a8Var9.setVisibility(0);
            }
            a8Var6.setVisibility(8);
            a8Var7.setVisibility(8);
            a8Var8.setVisibility(8);
        }
        boolean H02 = H0();
        a8 a8Var10 = this.m3;
        if (H02 && this.T2.b.can_change_join_muted && !h1()) {
            a8Var10.setVisibility(0);
        } else {
            a8Var10.setVisibility(8);
        }
        r7Var.Q(4, (h1() && ((ed2Var = this.T2) == null || (groupCall = ed2Var.b) == null || !groupCall.creator)) ? false : true);
        this.g3.setVisibility(0);
        int visibility = a8Var7.getVisibility();
        TextView textView = this.v3;
        if (visibility == 0 || a8Var10.getVisibility() == 0 || a8Var.getVisibility() == 0 || a8Var9.getVisibility() == 0 || a8Var8.getVisibility() == 0 || a8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.d2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.U2) || j1() || this.u2 == null) {
            l5Var.setVisibility(8);
        } else {
            l5Var.setVisibility(0);
            long B1 = a77.B1(this.u2);
            boolean D = ig3.D(B1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? ef7.s1(i2).X1(Long.valueOf(B1)) : ef7.s1(i2).M0(Long.valueOf(-B1)));
        }
        TLRPC.Chat chat3 = this.S2;
        if (chat3 == null || gd2.W(chat3) || !j1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.a3;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != hl.M(96.0f)) {
            layoutParams.rightMargin = hl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.u3.getLayoutParams()).rightMargin = 0;
        this.H1.setTitleRightMargin(hl.M(48.0f) << 1);
    }

    public final int G0() {
        ua5 ua5Var = this.J1;
        int childCount = ua5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ua5Var.getChildAt(i2);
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
    public final void G1() {
        Integer num;
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ua5 ua5Var = this.J1;
        int childCount = ua5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(ua5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : ua5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - hl.M(14.0f)));
        float M = f + hl.M(14.0f) + a.getCurrentActionBarHeight();
        fa5 fa5Var = this.H1;
        Object tag = fa5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                fa5Var.setTag(num);
                animatorSet = this.a2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.a2 = null;
                }
                A0(fa5Var.getTag() != null);
                ViewPropertyAnimator duration = fa5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -hl.M(14.0f)).setDuration(300L);
                v43 v43Var = v43.f;
                duration.setInterpolator(v43Var).start();
                fa5Var.getTitleTextView().animate().translationY(!z ? 0.0f : hl.M(23.0f)).setDuration(300L).setInterpolator(v43Var).start();
                objectAnimator = this.J4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.J4.cancel();
                }
                xpa subtitleTextView = fa5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<xpa, Float>) property, fa5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : hl.M(20.0f));
                this.J4 = ofFloat;
                ofFloat.setDuration(300L);
                this.J4.setInterpolator(v43Var);
                this.J4.addListener(new jg4((byte) 4, this, z));
                this.J4.start();
                objectAnimator2 = this.K4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fa5Var.getAdditionalSubtitleTextView(), (Property<xpa, Float>) property, !z ? 0.0f : hl.M(20.0f));
                this.K4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.K4.setInterpolator(v43Var);
                this.K4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.a2 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.a2;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fa5Var, (Property<fa5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.G1, (Property<a95, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Z1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.a2.addListener(new ka5(this, b));
                this.a2.start();
                this.T3.w.setClickable(z || u5);
            }
        } else if (tag != null) {
            num = null;
            fa5Var.setTag(num);
            animatorSet = this.a2;
            if (animatorSet != null) {
            }
            A0(fa5Var.getTag() != null);
            ViewPropertyAnimator duration2 = fa5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -hl.M(14.0f)).setDuration(300L);
            v43 v43Var2 = v43.f;
            duration2.setInterpolator(v43Var2).start();
            fa5Var.getTitleTextView().animate().translationY(!z ? 0.0f : hl.M(23.0f)).setDuration(300L).setInterpolator(v43Var2).start();
            objectAnimator = this.J4;
            if (objectAnimator != null) {
            }
            xpa subtitleTextView2 = fa5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<xpa, Float>) property3, fa5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : hl.M(20.0f));
            this.J4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.J4.setInterpolator(v43Var2);
            this.J4.addListener(new jg4((byte) 4, this, z));
            this.J4.start();
            objectAnimator2 = this.K4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(fa5Var.getAdditionalSubtitleTextView(), (Property<xpa, Float>) property3, !z ? 0.0f : hl.M(20.0f));
            this.K4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.K4.setInterpolator(v43Var2);
            this.K4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.a2 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.a2;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(fa5Var, (Property<fa5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.G1, (Property<a95, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Z1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.a2.addListener(new ka5(this, b));
            this.a2.start();
            this.T3.w.setClickable(z || u5);
        }
        if (this.s2 != M) {
            z1(M);
        }
    }

    @Override // nx0
    public final void H() {
        LaunchActivity launchActivity;
        ed2 ed2Var;
        ed2 ed2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.R3;
        ArrayList arrayList2 = this.S3;
        h95 h95Var = this.T3;
        if (h95Var != null) {
            if (this.i4 != null) {
                this.J1.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((mc5) arrayList2.get(i)).f();
                h95Var.removeView((View) arrayList2.get(i));
                ((mc5) arrayList2.get(i)).e();
                ((mc5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (h95Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(h95Var);
            }
        }
        ab6 ab6Var = this.l3;
        if (ab6Var.d) {
            ab6Var.d = false;
            Thread thread = ab6Var.e;
            if (thread != null) {
                thread.interrupt();
                ab6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.H();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (s5 == this) {
            s5 = null;
        }
        t5 = false;
        VoIPService.audioLevelsCallback = null;
        tc5.k(getContext());
        ed2 ed2Var3 = this.T2;
        if (ed2Var3 != null) {
            ArrayList arrayList3 = ed2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            ed2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.o2 || (launchActivity = this.b2) == null || launchActivity.isFinishing() || (ed2Var = this.T2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.b2;
        k5 k5Var = this.n1;
        long j = ed2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (ed2Var2 = sharedInstance.groupCall) == null || (groupCall = ed2Var2.b) == null || groupCall.id != j) {
            lq7.e().a(new la5(j, launchActivity2, k5Var), lq7.u2);
        } else {
            T0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final boolean H0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return gd2.w(14, this.S2);
        }
        ed2 ed2Var = this.T2;
        return (ed2Var == null || (groupCall = ed2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void H1() {
        ed2 ed2Var;
        if (this.l3 != null) {
            int i = 0;
            boolean z = ab6.a() && (ed2Var = this.T2) != null && !ed2Var.k() && s5 == this;
            ab6 ab6Var = this.l3;
            if (!z) {
                if (ab6Var.d) {
                    ab6 ab6Var2 = this.l3;
                    if (ab6Var2.d) {
                        ab6Var2.d = false;
                        Thread thread = ab6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            ab6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    db6 db6Var = this.k3;
                    db6Var.getClass();
                    ArrayList arrayList = new ArrayList(db6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        cb6 cb6Var = (cb6) obj;
                        db6Var.a.remove(cb6Var);
                        db6Var.removeView(cb6Var);
                    }
                    return;
                }
                return;
            }
            if (ab6Var.d) {
                return;
            }
            final ab6 ab6Var3 = this.l3;
            Context context = getContext();
            int i2 = this.n1.a;
            TLRPC.Chat chat = this.S2;
            long j = chat != null ? -chat.id : 0L;
            if (ab6Var3.d) {
                return;
            }
            ab6Var3.d = true;
            final cn3 Y = DictationAsr.Y(vn3.c(context, j));
            boolean y = DictationAsr.y();
            ab6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    DictationLid.a(context);
                }
            }
            StringBuilder sb = new StringBuilder("live captions: ");
            sb.append(Y);
            ls2.w(sb, ab6Var3.c ? ", tinylid" : "", "Dictation");
            DictationAsr.l0((an3) Y.b, false, new bn3() { // from class: xa6
                @Override // bn3
                public final void a(boolean z2) {
                    ab6 ab6Var4 = ab6.this;
                    cn3 cn3Var = Y;
                    if (ab6Var4.d) {
                        if (!z2) {
                            ab6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new f66(ab6Var4, cn3Var, (byte) 5), "LiveCaptions");
                        ab6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void I0() {
        if (this.K3) {
            this.K3 = false;
            hl.r(this.q4);
        }
        if (this.L3) {
            this.L3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.v1.onTouchEvent(obtain);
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
    public final void I1(int i, boolean z) {
        boolean K;
        boolean K2;
        String M0;
        boolean z2;
        String str;
        boolean K3;
        boolean K4;
        boolean K5;
        byte b;
        kb5[] kb5VarArr;
        boolean z3;
        kb5 kb5Var;
        kb5 kb5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!j1() && this.z3 == i && z) {
            return;
        }
        String str2 = "";
        p59 p59Var = this.D2;
        if (i == 7) {
            M0 = xd6.M0(2131743037, null);
            K5 = p59Var.K(lq7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = xd6.M0(2131742961, null);
                        str2 = xd6.M0(2131742945, null);
                        byte b2 = this.z3;
                        if (b2 == 3) {
                            int i3 = p59Var.f;
                            K3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? p59Var.K(99) : false;
                        } else if (b2 == 5) {
                            K3 = p59Var.K(404);
                        } else if (b2 == 7) {
                            K3 = p59Var.K(376);
                        } else if (b2 == 6) {
                            K3 = p59Var.K(lq7.L3);
                        } else if (b2 == 2) {
                            K4 = p59Var.K(36);
                        } else {
                            K3 = p59Var.K(99);
                        }
                    } else if (i == 1) {
                        M0 = xd6.M0(h1() ? 2131742876 : 2131742875, null);
                        K3 = p59Var.K(this.z3 == 4 ? 99 : 69);
                    } else if (h1() && i == 2) {
                        M0 = xd6.M0(2131742935, null);
                        K3 = p59Var.K(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || H0()) ? false : true;
                            byte b3 = this.z3;
                            if (z6) {
                                K2 = b3 == 7 ? p59Var.K(lq7.h5) : b3 == 6 ? p59Var.K(lq7.w4) : b3 == 1 ? p59Var.K(lq7.C2) : p59Var.K(lq7.R1);
                            } else if (b3 == 5) {
                                K2 = p59Var.K(404);
                            } else if (b3 == 7) {
                                K2 = p59Var.K(376);
                            } else {
                                if (b3 != 6) {
                                    K = (b3 == 2 || b3 == 4) ? p59Var.K(36) : p59Var.K(99);
                                    if (i != 3) {
                                        M0 = xd6.M0(2131751766, null);
                                    } else {
                                        M0 = xd6.M0(2131742935, null);
                                        str2 = xd6.M0(2131742934, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? uv6.o(M0, " ", str) : M0;
                                    nqc nqcVar = this.v1;
                                    nqcVar.setContentDescription(o);
                                    nqcVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    v85 v85Var = this.w1;
                                    if (z) {
                                        if (K) {
                                            if (i == 5) {
                                                p59Var.H(376);
                                            } else if (i == 7) {
                                                p59Var.H(lq7.C2);
                                            } else if (i == 6) {
                                                p59Var.H(lq7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.z3;
                                                if (b4 == 5) {
                                                    p59Var.H(376);
                                                } else if (b4 == 7) {
                                                    p59Var.H(lq7.O5);
                                                } else if (b4 == 6) {
                                                    p59Var.H(lq7.f3);
                                                } else if (b4 == 2) {
                                                    p59Var.H(0);
                                                    i2 = 0;
                                                    v85Var.d();
                                                    v85Var.setVisibility(i2);
                                                    this.z3 = i;
                                                } else {
                                                    p59Var.H(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.z3 == 2 && h1())) {
                                                    i2 = 0;
                                                    p59Var.H(this.z3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    p59Var.H(99);
                                                } else {
                                                    byte b5 = this.z3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            p59Var.H(lq7.w4);
                                                        } else if (b5 == 6) {
                                                            p59Var.H(lq7.L3);
                                                        } else if (b5 == 1) {
                                                            p59Var.H(lq7.R1);
                                                        } else {
                                                            p59Var.H(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        p59Var.H(376);
                                                    } else if (b5 == 7) {
                                                        p59Var.H(lq7.O5);
                                                    } else if (b5 == 6) {
                                                        p59Var.H(lq7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        p59Var.H(0);
                                                    } else {
                                                        p59Var.H(69);
                                                    }
                                                }
                                                v85Var.d();
                                                v85Var.setVisibility(i2);
                                                this.z3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        v85Var.d();
                                        v85Var.setVisibility(i2);
                                        this.z3 = i;
                                    } else {
                                        this.z3 = i;
                                        p59Var.I(p59Var.f - 1, false, true);
                                        v85Var.setVisibility(0);
                                    }
                                    nqcVar.invalidate();
                                    b = this.z3;
                                    kb5VarArr = this.D3;
                                    if (kb5VarArr[b] == null) {
                                        kb5VarArr[b] = new kb5(b);
                                        byte b6 = this.z3;
                                        if (b6 == 3) {
                                            kb5VarArr[b6].g = null;
                                        } else {
                                            boolean i1 = i1(b6);
                                            byte b7 = this.z3;
                                            if (i1) {
                                                kb5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{xrb.w0(null, xrb.Zh, false), xrb.w0(null, xrb.bi, false), xrb.w0(null, xrb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    kb5 kb5Var3 = kb5VarArr[b7];
                                                    z3 = false;
                                                    kb5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xrb.w0(null, xrb.Ah, false), xrb.w0(null, xrb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    kb5Var = kb5VarArr[this.z3];
                                                    kb5Var2 = this.G3;
                                                    if (kb5Var == kb5Var2) {
                                                        this.F3 = kb5Var2;
                                                        this.G3 = kb5Var;
                                                        if (kb5Var2 == null || !z) {
                                                            this.E3 = 1.0f;
                                                            this.F3 = null;
                                                        } else {
                                                            this.E3 = 0.0f;
                                                        }
                                                    } else {
                                                        kb5Var = kb5Var2;
                                                    }
                                                    if (!z) {
                                                        if (kb5Var != null) {
                                                            byte b8 = kb5Var.i;
                                                            boolean z7 = (b8 == 1 || b8 == 0) ? true : z3;
                                                            z4 = b8 != 3 ? true : z3;
                                                            z5 = z7;
                                                        } else {
                                                            z4 = z3;
                                                            z5 = z4;
                                                        }
                                                        this.I3 = z5 ? 1.0f : 0.0f;
                                                        this.J3 = z4 ? 1.0f : 0.0f;
                                                    }
                                                    this.o1.invalidate();
                                                }
                                                kb5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xrb.w0(null, xrb.wh, false), xrb.w0(null, xrb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    kb5Var = kb5VarArr[this.z3];
                                    kb5Var2 = this.G3;
                                    if (kb5Var == kb5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.o1.invalidate();
                                }
                                K2 = p59Var.K(lq7.L3);
                            }
                            K = K2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            nqc nqcVar2 = this.v1;
                            nqcVar2.setContentDescription(o);
                            nqcVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            v85 v85Var2 = this.w1;
                            if (z) {
                            }
                            nqcVar2.invalidate();
                            b = this.z3;
                            kb5VarArr = this.D3;
                            if (kb5VarArr[b] == null) {
                            }
                            z3 = false;
                            kb5Var = kb5VarArr[this.z3];
                            kb5Var2 = this.G3;
                            if (kb5Var == kb5Var2) {
                            }
                            if (!z) {
                            }
                            this.o1.invalidate();
                        }
                        M0 = xd6.M0(2131742931, null);
                        str2 = xd6.M0(2131742932, null);
                        K3 = p59Var.K(lq7.R1);
                    }
                    K = K3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    nqc nqcVar22 = this.v1;
                    nqcVar22.setContentDescription(o);
                    nqcVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    v85 v85Var22 = this.w1;
                    if (z) {
                    }
                    nqcVar22.invalidate();
                    b = this.z3;
                    kb5VarArr = this.D3;
                    if (kb5VarArr[b] == null) {
                    }
                    z3 = false;
                    kb5Var = kb5VarArr[this.z3];
                    kb5Var2 = this.G3;
                    if (kb5Var == kb5Var2) {
                    }
                    if (!z) {
                    }
                    this.o1.invalidate();
                }
                M0 = xd6.M0(2131742974, null);
                K4 = p59Var.K(377);
                K = K4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                nqc nqcVar222 = this.v1;
                nqcVar222.setContentDescription(o);
                nqcVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                v85 v85Var222 = this.w1;
                if (z) {
                }
                nqcVar222.invalidate();
                b = this.z3;
                kb5VarArr = this.D3;
                if (kb5VarArr[b] == null) {
                }
                z3 = false;
                kb5Var = kb5VarArr[this.z3];
                kb5Var2 = this.G3;
                if (kb5Var == kb5Var2) {
                }
                if (!z) {
                }
                this.o1.invalidate();
            }
            M0 = xd6.M0(2131742982, null);
            K5 = p59Var.K(lq7.O5);
        }
        str = "";
        K = K5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        nqc nqcVar2222 = this.v1;
        nqcVar2222.setContentDescription(o);
        nqcVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        v85 v85Var2222 = this.w1;
        if (z) {
        }
        nqcVar2222.invalidate();
        b = this.z3;
        kb5VarArr = this.D3;
        if (kb5VarArr[b] == null) {
        }
        z3 = false;
        kb5Var = kb5VarArr[this.z3];
        kb5Var2 = this.G3;
        if (kb5Var == kb5Var2) {
        }
        if (!z) {
        }
        this.o1.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        boolean z;
        if (!this.R4) {
            n95 n95Var = this.U3;
            if (n95Var.getVisibility() == 0 && n95Var.getAlpha() == 1.0f) {
                z = true;
                if (this.d4 == z) {
                    this.d4 = z;
                    this.o1.invalidate();
                    this.b.invalidate();
                    this.J1.invalidate();
                    return;
                }
                return;
            }
        }
        z = false;
        if (this.d4 == z) {
        }
    }

    public final void J1() {
        if (this.T2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.n1.a).getCurrentTime();
        ed2 ed2Var = this.T2;
        int i = currentTime - ed2Var.b.record_start_date;
        boolean z = ed2Var.w;
        a8 a8Var = this.n3;
        if (z) {
            a8Var.setSubtext(hl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    public final void K0() {
        this.y1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom());
        this.z1.invalidate();
        Q0();
        P0();
        N0();
        O0();
        R0();
        this.o1.setAlpha(1.0f - this.o5.e);
        L0();
        M0();
    }

    public final void K1(boolean z) {
        float interpolation;
        float f;
        aa5 aa5Var = this.K1;
        if ((aa5Var == null || this.T2 != null) && this.Q2 == null) {
            this.P2 = 1.0f;
            this.O2 = 1.0f;
            if (aa5Var == null) {
                return;
            }
        }
        if (!z) {
            z85 z85Var = this.o4;
            hl.r(z85Var);
            z85Var.run();
            ed2 ed2Var = this.T2;
            ua5 ua5Var = this.J1;
            if (ed2Var == null || ed2Var.k()) {
                ua5Var.setVisibility(4);
            } else {
                ua5Var.setVisibility(0);
            }
            boolean W = gd2.W(this.S2);
            a8 a8Var = this.r3;
            if (W) {
                a8Var.setText(xd6.M0(2131743132, null));
            } else {
                a8Var.setText(xd6.M0(2131743039, null));
            }
        }
        float f2 = this.O2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (v43.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.P2 = 1.0f;
            f = 1.0f;
        } else {
            v43 v43Var = v43.f;
            this.P2 = v43Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * v43Var.getInterpolation(this.O2 / 0.6f);
            f = this.O2 / 0.6f;
        }
        E1(true);
        float f3 = 1.0f - f;
        aa5Var.setAlpha(f3);
        this.N1.setAlpha(f);
        this.P1.setAlpha(f);
        ta5 ta5Var = this.O1;
        ta5Var.setAlpha(f);
        ta5Var.setScaleX(interpolation);
        ta5Var.setScaleY(interpolation);
        y95 y95Var = this.M1;
        y95Var.setScaleX(f3);
        y95Var.setScaleY(f3);
        y95Var.setAlpha(f3);
        this.L1.setAlpha(f3);
        this.b3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != aa5Var.getVisibility()) {
            aa5Var.setVisibility(i);
            y95Var.setVisibility(i);
        }
    }

    public final void L0() {
        float f = this.w3.b.a;
        int i = f > 0.0f ? 0 : 8;
        u95 u95Var = this.y1;
        u95Var.setAlpha(f);
        t95 t95Var = this.z1;
        t95Var.setAlpha(f);
        if (u95Var.getVisibility() != i) {
            u95Var.setVisibility(i);
            t95Var.setVisibility(i);
            if (i == 8) {
                r95 r95Var = this.A1;
                if (r95Var.isFocused()) {
                    r95Var.clearFocus();
                }
            }
        }
    }

    public final void L1(boolean z) {
        nqc nqcVar = this.s1;
        if (nqcVar == null || nqcVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        u85 u85Var = this.o1;
        if (sharedInstance == null) {
            nqcVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, xd6.M0(2131743081, null), false, z);
            boolean z2 = gd2.t0(this.S2) || (gd2.N(this.S2) && gd2.w(3, this.S2));
            mb5 mb5Var = (mb5) u85Var.c.get(nqcVar);
            if (mb5Var != null) {
                mb5Var.d.a(z2, z);
                nqcVar.setEnabled(z2);
            }
            nqcVar.b(true, false);
            return;
        }
        mb5 mb5Var2 = (mb5) u85Var.c.get(nqcVar);
        if (mb5Var2 != null) {
            mb5Var2.d.a(true, z);
            nqcVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            nqcVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, xd6.M0(2131743147, null), false, z);
        } else if (z4) {
            nqcVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, xd6.M0(2131742883, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            nqcVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, xd6.M0(2131743145, null), false, z);
        } else {
            nqcVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, xd6.M0(2131742883, null), false, z);
        }
        nqcVar.b(z4, z);
        Z0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.T1 != i) {
            this.T1 = i;
            hl.M3(this.U1, i);
        }
        nqc nqcVar2 = this.q1;
        if (nqcVar2.getVisibility() == 0) {
            nqcVar2.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
            nqcVar2.b(Z0() != 1, z);
        }
    }

    public final void M0() {
        w79 w79Var = this.D1;
        if (w79Var != null) {
            float f = this.w3.b.a * this.p5.e;
            w79Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.D1.getVisibility() != i) {
                this.D1.setVisibility(i);
                if (i == 8) {
                    this.D1.k();
                }
            }
            w79 w79Var2 = this.D1;
            if (w79Var2.O0 || f != 1.0f) {
                return;
            }
            w79Var2.O0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r28.m2) > 3000) goto L19;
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
    public final void M1(boolean z, boolean z2) {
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
        nqc nqcVar;
        nqc nqcVar2;
        nqc nqcVar3;
        boolean z10;
        ed2 ed2Var = this.T2;
        nqc nqcVar4 = this.t1;
        int i3 = 6;
        if (ed2Var == null || ed2Var.k()) {
            if (H0()) {
                i3 = 5;
            } else if (this.T2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            I1(i3, z);
            nqcVar4.c(R.drawable.calls_decline, -1, xrb.w0(null, xrb.uh, false), 0.3f, false, xd6.M0(2131751998, null), false, false);
            K1(false);
            return;
        }
        E1(z);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isConverting() || sharedInstance.isSwitchingStream()) {
            j = 0;
        } else {
            if (this.m2 != 0) {
                j = 0;
            } else {
                j = 0;
            }
            int i4 = this.M3;
            if (i4 == 1 || i4 == 2 || i4 == 6 || i4 == 5) {
                I0();
                I1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
                z4 = groupCallParticipant == null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !H0();
                if ((z4 && this.T2.c()) || z3) {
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
                if (u5) {
                    z8 = z7;
                    i2 = i;
                } else {
                    z8 = false;
                    i2 = 0;
                }
                int i5 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
                h95 h95Var = this.T3;
                int i6 = i5 + ((h95Var == null && h95Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.h2 | 2) == (i6 | 2);
                this.h2 = i6;
                boolean z11 = z3;
                nqc nqcVar5 = this.r1;
                if (z5) {
                    nqcVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, xd6.M0(2131743133, null), !z11, z);
                    nqcVar5.b(true, false);
                }
                nqc nqcVar6 = this.p1;
                if (i2 != 0) {
                    nqcVar6.c(0, -1, 0, 1.0f, true, xd6.M0(2131743050, null), false, false);
                    nqcVar6.b(true, false);
                }
                nqc nqcVar7 = this.q1;
                if (z8) {
                    nqcVar = nqcVar6;
                    nqcVar2 = nqcVar5;
                    nqcVar3 = nqcVar7;
                    z10 = z;
                } else {
                    Z0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.T1 != i7) {
                        this.T1 = i7;
                        hl.M3(this.U1, i7);
                    }
                    nqcVar2 = nqcVar5;
                    nqcVar = nqcVar6;
                    nqcVar7.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
                    nqcVar3 = nqcVar7;
                    z10 = z;
                    nqcVar3.b(Z0() != 1, z10);
                }
                nqc nqcVar8 = nqcVar3;
                nqcVar4.c(R.drawable.calls_decline, -1, xrb.w0(null, xrb.uh, false), 0.3f, false, xd6.M0(2131743008, null), false, false);
                if (z9 && z6) {
                    L1(false);
                }
                nqcVar2.d(true, z10);
                nqcVar.d(true, z10);
                nqcVar8.d(true, z10);
            }
        }
        if (this.v2 != null) {
            d1().k(0L, 37, this.v2, this.S2, null, null);
            this.v2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
        if (sharedInstance.micSwitching || groupCallParticipant2 == null || groupCallParticipant2.can_self_unmute || !groupCallParticipant2.muted || H0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && groupCallParticipant2 != null && groupCallParticipant2.muted && !isMicMute) {
                I0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                I1(0, z);
            } else {
                I1(1, z);
            }
        } else {
            I0();
            if (groupCallParticipant2.raise_hand_rating != j) {
                I1(4, z);
            } else {
                I1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.T2.d.f(a77.B1(this.u2));
        if (groupCallParticipant3 == null) {
        }
        if (z4) {
        }
        z5 = false;
        z6 = true;
        if (z3) {
        }
        if (u5) {
        }
        int i52 = i2 + (!z6 ? 2 : 0) + (z5 ? 4 : 0);
        h95 h95Var2 = this.T3;
        int i62 = i52 + ((h95Var2 == null && h95Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.h2 | 2) == (i62 | 2)) {
        }
        this.h2 = i62;
        boolean z112 = z3;
        nqc nqcVar52 = this.r1;
        if (z5) {
        }
        nqc nqcVar62 = this.p1;
        if (i2 != 0) {
        }
        nqc nqcVar72 = this.q1;
        if (z8) {
        }
        nqc nqcVar82 = nqcVar3;
        nqcVar4.c(R.drawable.calls_decline, -1, xrb.w0(null, xrb.uh, false), 0.3f, false, xd6.M0(2131743008, null), false, false);
        if (z9) {
            L1(false);
        }
        nqcVar2.d(true, z10);
        nqcVar.d(true, z10);
        nqcVar82.d(true, z10);
    }

    public final void N0() {
        boolean z = v5;
        u85 u85Var = this.o1;
        if (z) {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            u85Var.setTranslationX(fm0Var.e * hl.M(94.0f));
            u85Var.setTranslationY(0.0f);
        } else {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(fm0Var.e * hl.M(94.0f));
        }
    }

    public final void N1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        fa5 fa5Var = this.H1;
        if (fa5Var == null || this.T2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.T2.P.m(); i2++) {
            long j = this.T2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.P.f(j);
            if (!groupCallParticipant.self) {
                h95 h95Var = this.T3;
                h95Var.getClass();
                if (h95Var.x.get(a77.B1(groupCallParticipant.peer)) <= 0 && this.r4.get(j, 0) != 1) {
                    long B1 = a77.B1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (B1 > 0) {
                            user = ef7.s1(i3).X1(Long.valueOf(B1));
                            M0 = null;
                        } else {
                            M0 = ef7.s1(i3).M0(Long.valueOf(B1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(jfc.k(user, true), new xbc(hl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new xbc(hl.o()), 0);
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
            String J0 = xd6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            fa5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        fa5Var.getSubtitleTextView().k(xd6.G(this.T2.b.participants_count + ((this.I1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), j1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.m4) {
            this.m4 = z;
            fa5Var.invalidate();
            fa5Var.getSubtitleTextView().setPivotX(0.0f);
            fa5Var.getSubtitleTextView().setPivotY(fa5Var.getMeasuredHeight() >> 1);
            fa5Var.getSubtitleTextView().animate().scaleX(this.m4 ? 0.98f : 1.0f).scaleY(this.m4 ? 0.9f : 1.0f).alpha(this.m4 ? 0.0f : 1.0f).setDuration(150L);
            hl.S3(fa5Var.getAdditionalSubtitleTextView(), this.m4);
        }
    }

    public final void O0() {
        boolean z = v5;
        d95 d95Var = this.e4;
        if (z) {
            d95Var.setTranslationX(0.0f);
            d95Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fm0 fm0Var = this.o5;
        if (z2) {
            d95Var.setTranslationX(fm0Var.e * hl.M(94.0f));
            d95Var.setTranslationY(0.0f);
        } else {
            d95Var.setTranslationX(0.0f);
            d95Var.setTranslationY(fm0Var.e * hl.M(94.0f));
        }
    }

    public final void O1(boolean z) {
        ed2 ed2Var = this.T2;
        y85 y85Var = this.X2;
        if (ed2Var == null) {
            if (gd2.W(this.S2)) {
                y85Var.b(xd6.M0(2131743106, null), z);
                return;
            } else {
                y85Var.b(xd6.M0(2131742985, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ed2Var.b.title);
        fa5 fa5Var = this.H1;
        if (isEmpty) {
            TLRPC.Chat chat = this.S2;
            if (chat != null && !chat.title.equals(fa5Var.getTitle())) {
                TLRPC.Chat chat2 = this.S2;
                fa5 fa5Var2 = this.H1;
                if (z) {
                    fa5Var2.N(chat2.title, true, 180L, null);
                    fa5Var.getTitleTextView().setOnClickListener(new x75(this, (byte) 8));
                } else {
                    fa5Var2.setTitle(chat2.title);
                }
                if (!gd2.W(this.S2)) {
                    y85Var.b(xd6.M0(2131742950, null), z);
                } else if (j1()) {
                    y85Var.b(this.S2.title, z);
                } else {
                    y85Var.b(xd6.M0(2131743091, null), z);
                }
            } else if (this.S2 == null) {
                fa5Var.setTitle(xd6.M0(2131751780, null));
                y85Var.b(xd6.M0(2131751780, null), z);
            }
        } else if (!this.T2.b.title.equals(fa5Var.getTitle())) {
            ed2 ed2Var2 = this.T2;
            fa5 fa5Var3 = this.H1;
            if (z) {
                fa5Var3.N(ed2Var2.b.title, true, 180L, null);
                fa5Var.getTitleTextView().setOnClickListener(new x75(this, (byte) 7));
            } else {
                fa5Var3.setTitle(ed2Var2.b.title);
            }
            y85Var.b(this.T2.b.title, z);
        }
        xpa titleTextView = fa5Var.getTitleTextView();
        if (!this.T2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                y85Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                y85Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new ib5(titleTextView));
            TextView textView = y85Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ib5(textView), (Drawable) null);
            TextView nextTextView = y85Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ib5(nextTextView), (Drawable) null);
        }
    }

    public final void P0() {
        int i;
        float f = this.q5.f;
        k7d k7dVar = this.w3;
        float S1 = hl.S1(v5 ? (1.0f - this.r5.e) * hl.M(-91.0f) : u5 ? 0.0f : ((this.o5.e * hl.M(94.0f)) - (hl.M(104.0f) * this.T3.c)) - hl.M(91.0f), -((k7dVar.d() - this.b.getPaddingBottom()) + f + (hl.M(68.0f) * this.p5.e) + hl.M(10.0f)), k7dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.s2) + S1) - this.t0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - hl.M(250.0f));
        db6 db6Var = this.k3;
        if (db6Var != null) {
            i = db6Var.getContentHeight();
            db6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f2 = i;
        gc5 gc5Var = this.V1;
        gc5Var.setTranslationY(S1 - f2);
        gc5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void P1() {
        float f;
        a21 a21Var;
        if (this.F != null) {
            int M = hl.M(74.0f);
            float f2 = this.s2 - M;
            if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / ((M - this.t0) - hl.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.F.setTranslationY(hl.S1(((-r0.getTop()) - this.F.getHeight()) + f2 + this.b.getPaddingTop() + hl.M(10.0f), this.H1.getY() + (-this.F.getTop()) + r4.getHeight(), f));
            w21 w21Var = w21.x;
            if (w21Var == null || (a21Var = w21Var.e) == null || a21Var.getParent() == null || a21Var.getParent().getParent() != this.F) {
                return;
            }
            a21Var.setTop(f > 0.5f);
        }
    }

    public final void Q0() {
        if (this.D1 != null) {
            this.D1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom() + ((-this.p5.e) * hl.M(64.0f)));
        }
    }

    public final void R0() {
        float f = this.p5.e;
        float S1 = hl.S1(0.25f, 1.0f, f);
        ImageView imageView = this.C1;
        imageView.setScaleX(S1);
        imageView.setScaleY(hl.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float S12 = hl.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.B1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(hl.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    @Override // nx0
    public final ArrayList S() {
        return new ArrayList();
    }

    public final void S0() {
        mc5 mc5Var = this.O4;
        if (mc5Var != null) {
            mc5Var.a.setRoundCorners(hl.M(8.0f));
            mc5 mc5Var2 = this.O4;
            mc5Var2.h = false;
            mc5Var2.j(false);
            this.O4.invalidate();
            this.T3.invalidate();
        }
        be5 be5Var = this.M4;
        if (be5Var != null && !this.Q4 && be5Var.getParent() != null) {
            this.b.removeView(this.M4);
        }
        be5 be5Var2 = this.M4;
        if (be5Var2 != null) {
            be5Var2.setProgressToAvatarPreview(0.0f);
            this.M4.setAboutVisible(false);
            this.M4.getAvatarImageView().setAlpha(1.0f);
        }
        qb5 qb5Var = this.P4;
        if (qb5Var != null) {
            qb5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.M4 = null;
        this.N4 = null;
        this.P4 = null;
        this.O4 = null;
    }

    public final void U0(boolean z) {
        if (this.R4 || !this.Y3) {
            return;
        }
        if (z) {
            this.R4 = true;
            t1(false, this.M4);
            return;
        }
        S0();
        this.b.removeView(this.X3);
        this.X3 = null;
        this.s4.setVisibility(8);
        this.b.invalidate();
        this.Y3 = false;
        this.R1.X = true;
        this.J1.invalidate();
        this.U3.setVisibility(8);
        if (this.l2) {
            this.l2 = false;
            E0(true);
        }
        J0();
    }

    public final void V0(int[] iArr, int i) {
        if (j1()) {
            int i2 = xrb.Bh;
            iArr[0] = xrb.w0(null, i2, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.Ch, false), xrb.w0(null, xrb.qh, false));
            iArr[2] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = xrb.w0(null, xrb.Ah, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.ph, false), xrb.w0(null, xrb.qh, false));
            iArr[2] = xrb.w0(null, xrb.oh, false);
        } else if (i == 1) {
            iArr[0] = xrb.w0(null, xrb.xh, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.sh, false), xrb.w0(null, xrb.th, false));
            iArr[2] = xrb.w0(null, xrb.rh, false);
        } else if (i1(i)) {
            iArr[0] = xrb.w0(null, xrb.bi, false);
            iArr[1] = xrb.w0(null, xrb.ci, false);
            iArr[2] = xrb.w0(null, xrb.di, false);
        } else {
            int i3 = xrb.Bh;
            iArr[0] = xrb.w0(null, i3, false);
            iArr[1] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.Dh, false), xrb.w0(null, xrb.Eh, false));
            iArr[2] = hl.S0(this.N3, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, i3, false));
        }
        if (i1(i)) {
            iArr[3] = fn2.f(0.5f, xrb.w0(null, xrb.Zh, false), xrb.w0(null, xrb.bi, false));
        } else if (i == 1) {
            iArr[3] = fn2.f(0.75f, xrb.w0(null, xrb.sh, false), fn2.f(0.5f, xrb.w0(null, xrb.wh, false), xrb.w0(null, xrb.yh, false)));
        } else {
            iArr[3] = fn2.f(0.5f, xrb.w0(null, xrb.Ah, false), xrb.w0(null, xrb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(fd2 fd2Var) {
        fd2 fd2Var2;
        if (fd2Var == null) {
            this.b2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            h95 h95Var = this.T3;
            if (h95Var.r != null) {
                return;
            }
            boolean z = v5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.i4;
            ua5 ua5Var = this.J1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    ua5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                    this.i4 = null;
                }
                if (fd2Var == null) {
                    if (ua5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = ua5Var.getViewTreeObserver();
                        ja5 ja5Var = new ja5(this, b);
                        this.i4 = ja5Var;
                        viewTreeObserver.addOnPreDrawListener(ja5Var);
                        return;
                    }
                    ua5Var.setVisibility(0);
                    E0(false);
                    this.l2 = true;
                    ViewTreeObserver viewTreeObserver2 = ua5Var.getViewTreeObserver();
                    ja5 ja5Var2 = new ja5(this, objArr == true ? 1 : 0);
                    this.i4 = ja5Var2;
                    viewTreeObserver2.addOnPreDrawListener(ja5Var2);
                    return;
                }
                d95 d95Var = this.e4;
                if (d95Var.getVisibility() == 0) {
                    h95Var.h(fd2Var);
                    hl.W3(d95Var);
                    return;
                }
                d95Var.setVisibility(0);
                rb5 rb5Var = this.h4;
                rb5Var.G(d95Var, false);
                this.l2 = true;
                if (!h95Var.b) {
                    ArrayList arrayList = rb5Var.e;
                    e76 e76Var = (e76) d95Var.getLayoutManager();
                    if (e76Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((fd2) arrayList.get(i)).equals(fd2Var)) {
                                e76Var.g1(i, hl.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = ua5Var.getViewTreeObserver();
                z zVar = new z(this, fd2Var, (byte) 3);
                this.i4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                ua5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            ud5 ud5Var = this.g4;
            ArrayList arrayList3 = this.R3;
            ArrayList arrayList4 = this.S3;
            if (fd2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    mc5 mc5Var = (mc5) arrayList4.get(i2);
                    sb5 sb5Var = mc5Var.c;
                    if (sb5Var != null) {
                        sb5Var.setRenderer(null);
                        qb5 qb5Var = mc5Var.d;
                        if (qb5Var != null) {
                            qb5Var.setRenderer(null);
                        }
                        sb5 sb5Var2 = mc5Var.e;
                        if (sb5Var2 != null) {
                            sb5Var2.setRenderer(null);
                        }
                        arrayList2.add(mc5Var.x);
                        mc5Var.b(false);
                        mc5Var.animate().alpha(0.0f).setListener(new ea5(this, mc5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.F4 = false;
                ud5Var.H(this.f4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    mc5 mc5Var2 = (mc5) arrayList4.get(i3);
                    if (mc5Var2.e != null && ((fd2Var2 = mc5Var2.x) == null || !fd2Var2.equals(fd2Var))) {
                        arrayList2.add(mc5Var2.x);
                        mc5Var2.b(false);
                        qb5 qb5Var2 = mc5Var2.d;
                        if (qb5Var2 != null) {
                            qb5Var2.setRenderer(null);
                        }
                        sb5 sb5Var3 = mc5Var2.c;
                        if (sb5Var3 != null) {
                            sb5Var3.setRenderer(null);
                        }
                        mc5Var2.animate().alpha(0.0f).setListener(new ea5(this, mc5Var2, b));
                    }
                }
                this.F4 = true;
                ud5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    hl.d3(new vf4(this, arrayList2, (byte) 21));
                }
            }
            boolean z2 = !h95Var.b;
            ViewTreeObserver viewTreeObserver4 = ua5Var.getViewTreeObserver();
            ip1 ip1Var = new ip1(this, fd2Var, z2);
            this.i4 = ip1Var;
            viewTreeObserver4.addOnPreDrawListener(ip1Var);
        }
    }

    public final int Z0() {
        Integer num = this.n5;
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

    public final long a1() {
        TLRPC.Chat chat = this.S2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void b1(boolean z) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(a1()));
        byte b = 0;
        if (M0 != null && !gd2.t0(M0)) {
            TLRPC.ChatFull N0 = ef7.s1(i2).N0(a1());
            String K = gd2.K(this.S2, false);
            String p = !TextUtils.isEmpty(K) ? uv6.p(ef7.s1(i2).N2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(p)) {
                p1(null, p, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ef7.l1(this.S2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new xi1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.T2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                ed2 ed2Var = this.T2;
                exportgroupcallinvite.call = ed2Var.h(ed2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new g85(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView d1() {
        if (!v5) {
            h95 h95Var = this.T3;
            if (h95Var.b) {
                return h95Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.c2;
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        fd2 fd2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = lq7.v2;
        ua5 ua5Var = this.J1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            ed2 ed2Var = this.T2;
            if (ed2Var == null || ed2Var.b.id != l.longValue()) {
                return;
            }
            ed2 ed2Var2 = this.T2;
            if (ed2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.m2;
            byte b4 = 3;
            k5 k5Var = this.n1;
            if (j == 0 && (((b2 = this.z3) == 7 || b2 == 5 || b2 == 6) && !ed2Var2.k())) {
                try {
                    Intent intent = new Intent(this.b2, (Class<?>) VoIPService.class);
                    intent.putExtra("chat_id", a1());
                    intent.putExtra("createGroupCall", false);
                    intent.putExtra("hasFewPeers", this.U2);
                    intent.putExtra("peerChannelId", this.R2.channel_id);
                    intent.putExtra("peerChatId", this.R2.chat_id);
                    intent.putExtra("peerUserId", this.R2.user_id);
                    intent.putExtra("hash", this.V2);
                    intent.putExtra("peerAccessHash", this.R2.access_hash);
                    intent.putExtra("is_outgoing", true);
                    intent.putExtra("start_incall_activity", false);
                    intent.putExtra("account", k5Var.a);
                    intent.putExtra("scheduleDate", this.c4);
                    this.b2.startService(intent);
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
                this.m2 = SystemClock.elapsedRealtime();
                hl.e3(new z75(this, b4), 3000L);
            }
            if (j1() && !this.T2.k()) {
                if (this.o2) {
                    return;
                }
                this.o2 = true;
                dismiss();
                return;
            }
            if (!this.n2 && VoIPService.getSharedInstance() != null) {
                this.T2.b(false);
                e1();
                VoIPService.getSharedInstance().playConnectedSound();
            }
            F1();
            int childCount = ua5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = ua5Var.getChildAt(i5);
                if (childAt instanceof be5) {
                    ((be5) childAt).a(true, false);
                }
            }
            if (this.M4 != null) {
                this.l2 = true;
            } else {
                E0(true);
            }
            N1();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean z = this.z3 == 4;
            M1(true, booleanValue);
            O1(true);
            if (z && ((b = this.z3) == 1 || b == 0)) {
                d1().j(38, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playAllowTalkSound();
                }
            }
            if (objArr.length >= 4) {
                Long l2 = (Long) objArr[3];
                long longValue = l2.longValue();
                if (longValue != 0) {
                    if (h1() && (sharedInstance = VoIPService.getSharedInstance()) != null && longValue == sharedInstance.convertingFromCallWithUserId) {
                        return;
                    }
                    try {
                        ArrayList arrayList = ef7.s1(k5Var.a).y;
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
                    if (ig3.D(longValue)) {
                        TLRPC.User X1 = ef7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.T2.b.participants_count < 250 || jfc.y(X1) || X1.verified || i4 != 0) {
                                d1().k(0L, 44, X1, this.S2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = ef7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.T2.b.participants_count < 250 || !gd2.r0(M0) || M0.verified || i4 != 0) {
                            d1().k(0L, 44, M0, this.S2, null, null);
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
        if (i == lq7.x2) {
            h95 h95Var = this.T3;
            if (h95Var.b && this.T2 != null) {
                boolean c = h95Var.c();
                ed2 ed2Var3 = this.T2;
                if (ed2Var3 != null && h95Var.b && (fd2Var = h95Var.e) != null && ed2Var3.d.f(a77.B1(fd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    fd2 fd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.j2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        fd2 fd2Var3 = (fd2) arrayList2.get(i4);
                        if (this.T2.P.g(a77.B1(fd2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = fd2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && h95Var.d != a77.B1(groupCallParticipant3.peer)) {
                                fd2Var2 = fd2Var3;
                            }
                        }
                        i4++;
                    }
                    if (fd2Var2 != null) {
                        W0(fd2Var2);
                    }
                }
            }
            h95Var.setVisibleParticipant(true);
            N1();
            return;
        }
        if (i == lq7.Q4) {
            x1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == lq7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = jj.K(getContext(), xd6.M0(2131742950, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? gd2.W(this.S2) ? xd6.M0(2131743096, null) : xd6.M0(2131742963, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? gd2.W(this.S2) ? xd6.M0(2131743122, null) : xd6.M0(2131743014, null) : b00.k(new StringBuilder(xd6.M0(2131751062, null)), "\n", str));
                K.i(new f85(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == lq7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == a1()) {
                F1();
                M1(isShowing(), false);
            }
            long B1 = a77.B1(this.u2);
            ed2 ed2Var4 = this.T2;
            if (ed2Var4 == null || chatFull.id != (-B1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ed2Var4.d.f(B1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            E0(true);
            hl.W3(ua5Var);
            if (this.u4 != null) {
                while (i4 < this.u4.getChildCount()) {
                    View childAt2 = this.u4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(xd6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743150 : 2131743060, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == lq7.u1) {
            if (((Long) objArr[0]).longValue() == a1()) {
                F1();
                M1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == lq7.A2) {
            int childCount2 = ua5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                ub9 H = ua5Var.H(ua5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof be5) {
                        be5 be5Var = (be5) view;
                        if (be5Var.getParticipant() != null) {
                            be5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == lq7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = a77.B1(this.u2);
            if (this.T2 == null || B12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(B12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            E0(true);
            hl.W3(ua5Var);
            if (this.u4 != null) {
                while (i4 < this.u4.getChildCount()) {
                    View childAt3 = this.u4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(xd6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743151 : 2131743061, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == lq7.j0) {
            E0(true);
            hl.W3(ua5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = ef7.s5;
            if ((intValue & 16) != 0) {
                E0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            hl.W3(ua5Var);
            return;
        }
        if (i == lq7.y2) {
            da5 da5Var = this.t2;
            if (da5Var != null) {
                da5Var.a(true, true);
            }
            F1();
            return;
        }
        if (i == lq7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            za5 za5Var = this.i2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            za5Var.b(strArr);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.remove(this.n4);
        this.b2.setRequestedOrientation(-1);
        t5 = false;
        uf5 uf5Var = this.y3;
        if (uf5Var != null) {
            uf5Var.dismiss();
        }
        this.l2 = true;
        lq7.e().k(lq7.E2, new Object[0]);
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        lq7.f(i).n(this, lq7.M0);
        lq7.f(i2).n(this, lq7.v2);
        lq7.f(i2).n(this, lq7.T);
        lq7.f(i2).n(this, lq7.u1);
        lq7.f(i2).n(this, lq7.A2);
        lq7.f(i2).n(this, lq7.E0);
        lq7.f(i2).n(this, lq7.j0);
        lq7.f(i2).n(this, 2);
        lq7.f(i2).n(this, lq7.y2);
        lq7.f(i2).n(this, lq7.x2);
        lq7.f(i2).n(this, lq7.T3);
        lq7.e().n(this, lq7.Q4);
        lq7.e().n(this, lq7.C2);
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.b2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.b2.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                d1().j(z ? 42 : 43, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e1() {
        VoIPService sharedInstance;
        if (this.n2 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        this.n2 = true;
        this.x2.addAll(this.T2.g);
        this.y2.addAll(this.j2);
        this.z2.addAll(this.T2.j);
        this.A2.addAll(this.T2.m);
        this.B2.addAll(this.T2.l);
        this.M3 = sharedInstance.getCallState();
        ed2 ed2Var = this.T2;
        if (ed2Var == null) {
            ed2 ed2Var2 = sharedInstance.groupCall;
            this.T2 = ed2Var2;
            this.h4.c = ed2Var2;
            this.T3.setGroupCall(ed2Var2);
            ed2Var = this.T2;
            this.g4.c = ed2Var;
        }
        byte b = 0;
        gc5 gc5Var = this.V1;
        if (gc5Var != null) {
            gc5Var.G0(this.n1.a, ed2Var.h(false));
        }
        this.H1.setTitleRightMargin(hl.M(48.0f) << 1);
        ArrayList arrayList = this.T2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        ta5 ta5Var = this.O1;
        if (ta5Var == null || ta5Var.getVisibility() != 0) {
            return;
        }
        this.t1.c(R.drawable.calls_decline, -1, xrb.w0(null, xrb.uh, false), 0.3f, false, xd6.M0(2131743008, null), false, true);
        L1(true);
        this.r3.setText(xd6.M0(gd2.W(this.S2) ? 2131743125 : 2131743024, null));
        ua5 ua5Var = this.J1;
        ua5Var.setVisibility(0);
        r7 r7Var = this.c3;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ua5Var, (Property<ua5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ua5Var, (Property<ua5, Float>) View.TRANSLATION_Y, hl.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ta5Var, (Property<ta5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ta5Var, (Property<ta5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ta5Var, (Property<ta5, Float>) property, 0.0f);
        xpa xpaVar = this.N1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property, 0.0f);
        xpa xpaVar2 = this.P1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(xpaVar2, (Property<xpa, Float>) property2, 0.0f), ObjectAnimator.ofFloat(xpaVar2, (Property<xpa, Float>) property3, 0.0f), ObjectAnimator.ofFloat(xpaVar2, (Property<xpa, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(v43.g);
        animatorSet.addListener(new ka5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void f1(long j, boolean z) {
        if (this.T2 != null) {
            k5 k5Var = this.n1;
            TLRPC.User X1 = ef7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                id[] idVarArr = {new id(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ed2 ed2Var = this.T2;
                invitetogroupcall.call = ed2Var.h(ed2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new l85(this, j, idVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    hl.e3(new m85(this, idVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean g1() {
        int M = hl.M(74.0f);
        float f = this.s2 - M;
        return (((((float) this.t0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.t0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.t0)) / ((float) ((M - this.t0) - hl.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean h1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean j1() {
        ed2 ed2Var = this.T2;
        return ed2Var != null && ed2Var.b.rtmp_stream;
    }

    @Override // nx0
    public final boolean k0() {
        t5 = true;
        lq7.e().k(lq7.E2, new Object[0]);
        tc5.k(getContext());
        return false;
    }

    public final void k1(LaunchActivity launchActivity, ed2 ed2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final dd2 dd2Var;
        if (view instanceof sb5) {
            W0(((sb5) view).getParticipant());
            return;
        }
        if (view instanceof be5) {
            B1((be5) view);
            return;
        }
        boolean z2 = view instanceof tb5;
        final byte b = 0;
        final byte b2 = 1;
        gb5 gb5Var = this.I1;
        if (!z2) {
            if (i != gb5Var.x) {
                if (i != gb5Var.y) {
                    if (i == gb5Var.E) {
                        q1();
                        return;
                    }
                    return;
                }
                ed2 ed2Var2 = this.T2;
                if (ed2Var2 == null || ed2Var2.b == null) {
                    return;
                }
                qfc qfcVar = new qfc(launchActivity, this.a, new i63());
                ed2 ed2Var3 = this.T2;
                qfcVar.s2.addAll(ed2Var3 != null ? (Collection) Collection.-EL.stream(ed2Var3.e).map(new xz((byte) 8)).collect(Collectors.toSet()) : null);
                qfcVar.g1(false, true);
                qfcVar.r2 = new z75(this, (byte) 9);
                qfcVar.g1(false, true);
                qfcVar.t2 = new af2((Object) this, (Object) ed2Var, (byte) 25);
                qfcVar.show();
                return;
            }
            if (gd2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && gd2.t0(chat)) {
                b1(false);
                return;
            }
            k5 k5Var = this.n1;
            TLRPC.ChatFull N0 = ef7.s1(k5Var.a).N0(a1());
            if (N0 != null) {
                this.q2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.S2;
                ed2 ed2Var4 = this.T2;
                uf5 uf5Var = new uf5(context, i2, chat2, N0, ed2Var4.d, ed2Var4.n);
                this.y3 = uf5Var;
                uf5Var.setOnDismissListener(new f85(this, (byte) 3));
                uf5 uf5Var2 = this.y3;
                uf5Var2.a2 = new q85(this);
                uf5Var2.show();
                return;
            }
            return;
        }
        tb5 tb5Var = (tb5) view;
        if (tb5Var.getUser() != null) {
            if (!h1()) {
                this.b2.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tb5Var.getUser().id);
                if (tb5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.b2.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - gb5Var.n;
            if (i3 < 0 || i3 >= this.T2.m.size()) {
                int i4 = i - gb5Var.s;
                if (i4 < 0 || i4 >= this.T2.l.size()) {
                    int i5 = i - gb5Var.f;
                    if (this.l2) {
                        if (i5 >= 0) {
                            ArrayList arrayList = this.z2;
                            if (i5 < arrayList.size()) {
                                l = (Long) arrayList.get(i5);
                                z = false;
                            }
                        }
                        l = null;
                        z = false;
                    } else {
                        if (i5 >= 0 && i5 < this.T2.j.size()) {
                            l = (Long) this.T2.j.get(i5);
                            z = false;
                        }
                        l = null;
                        z = false;
                    }
                    if (!z || (dd2Var = (dd2) this.T2.k.get(l)) == null) {
                    }
                    jw5 I = jw5.I(this.c, this.J0, tb5Var);
                    I.l(R.drawable.msg_endcall, xd6.M0(2131749206, null), new Runnable(this) { // from class: j85
                        public final /* synthetic */ lb5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            dd2 dd2Var2 = dd2Var;
                            final lb5 lb5Var = this.b;
                            final byte b5 = 1;
                            lb5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: k85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            lb5 lb5Var2 = lb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ed2 ed2Var5 = lb5Var.T2;
                                    if (ed2Var5 != null) {
                                        dd2Var2.b = false;
                                        ed2Var5.k.put(l2, dd2Var2);
                                        lb5Var.E0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: k85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            lb5 lb5Var2 = lb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                    ef7.s1(lb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ed2 ed2Var6 = lb5Var.T2;
                                    if (ed2Var6 != null) {
                                        ed2Var6.j.remove(l2);
                                        lb5Var.T2.n.remove(l2);
                                        lb5Var.T2.k.remove(l2);
                                        lb5Var.E0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dd2Var.a());
                    I.b(R.drawable.msg_remove, xd6.M0(2131749217, null), new Runnable(this) { // from class: j85
                        public final /* synthetic */ lb5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            dd2 dd2Var2 = dd2Var;
                            final lb5 lb5Var = this.b;
                            final byte b5 = 1;
                            lb5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: k85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            lb5 lb5Var2 = lb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ed2 ed2Var5 = lb5Var.T2;
                                    if (ed2Var5 != null) {
                                        dd2Var2.b = false;
                                        ed2Var5.k.put(l2, dd2Var2);
                                        lb5Var.E0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(lb5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: k85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            lb5 lb5Var2 = lb5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        lb5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ef7.s1(lb5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                    ef7.s1(lb5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ed2 ed2Var6 = lb5Var.T2;
                                    if (ed2Var6 != null) {
                                        ed2Var6.j.remove(l2);
                                        lb5Var.T2.n.remove(l2);
                                        lb5Var.T2.k.remove(l2);
                                        lb5Var.E0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(xrb.c0(hl.M(8.0f), hl.M(8.0f), this.w2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.T2.l.get(i - gb5Var.s);
            } else {
                l = (Long) this.T2.m.get(i - gb5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void l1(nx0 nx0Var, id idVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.q2) {
            return;
        }
        e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
        if (eVar instanceof cv1) {
            boolean da = ((cv1) eVar).da();
            this.q2 = true;
            this.r2 = true;
            hl.e3(new lg((Object) nx0Var, (Object) editTextBoldCursor, z, (Object) idVar, (byte) 19), da ? 200L : 0L);
            return;
        }
        this.q2 = true;
        this.r2 = true;
        if (nx0Var != null) {
            nx0Var.w0(true);
        } else if (idVar != null) {
            idVar.k(true);
        }
        if (z) {
            hl.e3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void n1() {
        w5 = true;
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(false);
        }
        sa5 sa5Var = this.E1;
        c0d c0dVar = sa5Var.w;
        if (c0dVar != null) {
            c0dVar.b(false);
        }
        sa5Var.G = true;
        this.A1.r();
    }

    public final void o1() {
        w5 = false;
        this.I1.f();
        d95 d95Var = this.e4;
        if (d95Var.getVisibility() == 0) {
            this.h4.G(d95Var, false);
        }
        if (v5) {
            this.g4.I(this.f4, false);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
        sa5 sa5Var = this.E1;
        c0d c0dVar = sa5Var.w;
        if (c0dVar != null) {
            c0dVar.b(true);
        }
        sa5Var.G = false;
        this.A1.s();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        L1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            x1(0.0f);
        }
        ua5 ua5Var = this.J1;
        if (ua5Var.getVisibility() == 0) {
            hl.W3(ua5Var);
        }
        d95 d95Var = this.e4;
        if (d95Var.getVisibility() == 0) {
            hl.W3(d95Var);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        da5 da5Var = this.t2;
        if (da5Var != null) {
            da5Var.a(false, false);
            return;
        }
        if (this.Y3) {
            U0(true);
        } else if (this.T3.b) {
            W0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((mc5) arrayList.get(i)).j(true);
        }
        da5 da5Var = this.t2;
        if (da5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        da5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // nx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.add(this.n4);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        this.M3 = i;
        M1(isShowing(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1(String str, String str2, boolean z, boolean z2) {
        boolean z3;
        String str3;
        String str4;
        String str5;
        if (j1() && str != null) {
            str2 = null;
        }
        if (z2) {
            if (str == null) {
                str = str2;
            }
            hl.g(str);
            if (hl.D3()) {
                d1().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.b2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
            if (eVar instanceof cv1) {
                z3 = ((cv1) eVar).da();
                this.r2 = true;
                this.q2 = true;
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
                    str5 = gd2.W(this.S2) ? xd6.a0("VoipChannelInviteText", null, 2131743124, str4) : xd6.a0("VoipGroupInviteText", null, 2131743016, str4);
                }
                ma5 ma5Var = new ma5(this, getContext(), str5, str3, str4, str3);
                this.k2 = ma5Var;
                byte b = 7;
                ma5Var.n2 = new zh4(this, b);
                ma5Var.setOnDismissListener(new f85(this, (byte) 2));
                hl.e3(new z75(this, b), !z3 ? 200L : 0L);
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
        ma5 ma5Var2 = new ma5(this, getContext(), str5, str3, str4, str3);
        this.k2 = ma5Var2;
        byte b2 = 7;
        ma5Var2.n2 = new zh4(this, b2);
        ma5Var2.setOnDismissListener(new f85(this, (byte) 2));
        hl.e3(new z75(this, b2), !z3 ? 200L : 0L);
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
            RadialProgressView radialProgressView = this.X1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xrb.w0(null, xrb.Fh, false));
            }
            r7 r7Var = this.b3;
            if (r7Var != null) {
                int i = xrb.Yg;
                r7Var.O(xrb.w0(null, i, false), false);
                r7Var.O(xrb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(xrb.w0(null, xrb.Vg, false));
            }
            int w0 = xrb.w0(null, xrb.Yg, false);
            A1(this.s3, w0);
            A1(this.t3, w0);
            A1(this.g3, w0);
            A1(this.h3, w0);
            A1(this.i3, w0);
            A1(this.r3, xrb.w0(null, xrb.mh, false));
            A1(this.e3, w0);
            A1(this.f3, w0);
            A1(this.m3, w0);
            A1(this.n3, w0);
            A1(this.o3, w0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void q1() {
        ed2 ed2Var = this.T2;
        if (ed2Var == null || ed2Var.b == null) {
            return;
        }
        id idVar = new id(3, null, getContext());
        idVar.q(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.T2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new upc(this, idVar, exportgroupcallinvite, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], fd, java.lang.String, trb] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, trb] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void s1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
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
            k5 k5Var = this.n1;
            TLObject X1 = j > 0 ? ef7.s1(k5Var.a).X1(Long.valueOf(j)) : ef7.s1(k5Var.a).M0(Long.valueOf(-j));
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(X1, Boolean.TRUE, null, null, null, null);
                        d1().k(0L, 30, X1, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = xrb.gh;
                id idVar = alertDialog$Builder.a;
                idVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = xrb.Yg;
                vsb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((xd6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.s(hl.M(12.0f));
                de0 de0Var = new de0(getContext());
                de0Var.setRoundRadius(hl.M(20.0f));
                frameLayout2.addView(de0Var, rwe.d(40, 40.0f, (xd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                rb0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    de0Var.g(user, rb0Var);
                    str = jfc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    de0Var.g(chat, rb0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                se4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((xd6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.S2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(xd6.M0(2131743046, null));
                    jl9.q(null, null, 2131743047, new Object[]{str, str5}, textView2);
                } else if (h1()) {
                    textView3.setText(xd6.M0(2131743065, null));
                    jl9.q(null, null, 2131743066, new Object[]{str}, textView2);
                } else {
                    textView3.setText(xd6.M0(2131742989, null));
                    if (gd2.W(this.S2)) {
                        jl9.q(null, null, 2131743108, new Object[]{str, str5}, textView2);
                    } else {
                        jl9.q(null, null, 2131742990, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = xd6.a0;
                frameLayout2.addView(textView3, rwe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, rwe.d(-2, -2.0f, (xd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(xd6.M0(2131742955, null), new g44(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(xd6.M0(2131743048, null), new ps0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(xd6.M0(2131752562, r12), r12);
                idVar.j(xrb.w0(r12, xrb.lh, false));
                idVar.show();
                if (i != 2 || (textView = (TextView) idVar.c(-1)) == null) {
                    return;
                }
                vsb.X(textView, xrb.mh, r12);
                return;
            }
            byte b = 6;
            if (i == 6) {
                this.b2.N0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.b2.t0(new cv1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.b2.N0(this.a);
                e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
                if ((eVar instanceof cv1) && ((cv1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.b2.t0(new cv1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, Boolean.FALSE, null);
                I1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                cq5 cq5Var = this.a4;
                if (cq5Var == null || !cq5Var.g()) {
                    TLRPC.User f = wec.h(k5Var.a).f();
                    cq5 cq5Var2 = new cq5(0, true, true);
                    this.a4 = cq5Var2;
                    cq5Var2.I = true;
                    cq5Var2.S = true;
                    cq5Var2.H = true;
                    cq5Var2.K = true;
                    cq5Var2.T = true;
                    cq5Var2.a = this.b2.N().getLastFragment();
                    cq5 cq5Var3 = this.a4;
                    wa5 wa5Var = new wa5(this, j);
                    this.b4 = wa5Var;
                    cq5Var3.b = wa5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    cq5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new z75(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = jj.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? xd6.M0(2131743412, null) : xd6.M0(2131751416, null);
                final id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M0;
                idVar2.U = xd6.M0(j > 0 ? 2131743040 : 2131751419, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (ef7.s1(i7).N0(j2) == null) {
                        ef7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = xrb.Yg;
                vsb.X(editText2, i8, null);
                editText2.setHint(j > 0 ? xd6.M0(2131743412, null) : xd6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(xrb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : lq7.d4;
                wh whVar = new wh(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = whVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(xrb.w0(null, xrb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, rwe.d(20, 20.0f, xd6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(xd6.a0 ? hl.M(24.0f) : 0, hl.M(8.0f), xd6.a0 ? 0 : hl.M(24.0f), hl.M(8.0f));
                editText2.addTextChangedListener(new xh(i9, numberTextView));
                hl.U3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final lf lfVar = new lf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(xd6.M0(2131745666, null), lfVar);
                alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                idVar2.O = new we(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, rwe.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                hl.F3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: mf
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            id idVar3 = idVar2;
                            if (idVar3.isShowing()) {
                                lfVar.u(idVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                idVar2.j(xrb.w0(null, xrb.lh, false));
                idVar2.show();
                idVar2.o(xrb.w0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(X1, Boolean.TRUE, null, null, null, null);
                    d1().m(0L, X1, 35);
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
                sharedInstance.setParticipantVolume(groupCallParticipant, gd2.H(groupCallParticipant));
                d1().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = jj.a;
            if (ig3.D(j)) {
                TLRPC.User X12 = ef7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = ef7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743059;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743058;
            }
            String M02 = xd6.M0(i3, r15);
            id idVar3 = alertDialog$Builder3.a;
            idVar3.S = M02;
            LinearLayout i11 = jl9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = xrb.Yg;
            vsb.X(editText3, i12, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(xd6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743057;
            }
            editText3.setHint(xd6.M0(i4, str4));
            editText3.setBackground(xrb.T(context2));
            editText3.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                vsb.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(xd6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(xd6.M0(2131748778, null));
                editText.setBackground(xrb.T(context2));
                editText.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
            } else {
                editText = null;
            }
            hl.F3(editText3);
            i11.addView(editText3, rwe.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, rwe.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(i11);
            EditText editText4 = editText;
            ff ffVar = new ff(editText3, j, i10, editText4);
            alertDialog$Builder3.j(xd6.M0(2131745666, null), ffVar);
            alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
            byte b3 = 0;
            idVar3.O = new gf(editText3, editText4, b3);
            idVar3.j(xrb.w0(null, xrb.lh, false));
            idVar3.show();
            idVar3.o(xrb.w0(null, i12, false));
            hf hfVar = new hf(idVar3, ffVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(hfVar);
            } else {
                editText3.setOnEditorActionListener(hfVar);
            }
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        H1();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(boolean z, be5 be5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        mc5 mc5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        mc5 mc5Var2;
        mc5 mc5Var3;
        float paddingLeft = this.b.getPaddingLeft() + hl.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + hl.M(14.0f);
        boolean z3 = this.Q4;
        j95 j95Var = this.l1;
        ua5 ua5Var = this.J1;
        if (z3) {
            f2 = (ua5Var.getX() + (be5Var.getX() + be5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (ua5Var.getY() + (be5Var.getY() + be5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = be5Var.getAvatarImageView().getMeasuredHeight() / ua5Var.getMeasuredWidth();
            i = (int) ((be5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.O4 == null) {
                this.E4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (j95Var.E0.k(j95Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.E4 = z2;
                    }
                }
                z2 = true;
                this.E4 = z2;
            }
            sb5 sb5Var = this.N4;
            h95 h95Var = this.T3;
            if (sb5Var == null || !z2) {
                qb5 qb5Var = this.P4;
                if (qb5Var != null) {
                    mc5 mc5Var4 = this.O4;
                    d95 d95Var = this.e4;
                    if (mc5Var4 == null) {
                        float x = (h95Var.getX() + (d95Var.getX() + (this.P4.getX() + qb5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (h95Var.getY() + (d95Var.getY() + (this.P4.getY() + this.P4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.P4.getAvatarImageView().getMeasuredHeight() / ua5Var.getMeasuredWidth();
                        i = (int) ((this.P4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.E4 && (mc5Var = this.O4) != null) {
                            mc5Var.invalidate();
                            h95Var.invalidate();
                            mc5 mc5Var5 = this.O4;
                            mc5Var5.h = false;
                            mc5Var5.j(false);
                            this.O4 = null;
                        }
                    } else if (z2) {
                        f2 = (h95Var.getX() + (d95Var.getX() + qb5Var.getX())) - paddingLeft;
                        f = (h95Var.getY() + (d95Var.getY() + this.P4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.E4) {
                    mc5Var.invalidate();
                    h95Var.invalidate();
                    mc5 mc5Var52 = this.O4;
                    mc5Var52.h = false;
                    mc5Var52.j(false);
                    this.O4 = null;
                }
            } else {
                float x2 = (ua5Var.getX() + sb5Var.getX()) - paddingLeft;
                f = ((ua5Var.getY() + this.N4.getY()) + hl.M(2.0f)) - paddingTop;
                i = 0;
                f2 = x2;
            }
            f3 = 1.0f;
            if (!this.E4) {
            }
        }
        final float f6 = f;
        final float f7 = f3;
        final int i2 = i;
        i95 i95Var = this.t4;
        if (z) {
            l95 l95Var = this.s4;
            l95Var.setScaleX(f7);
            l95Var.setScaleY(f7);
            l95Var.setTranslationX(f2);
            l95Var.setTranslationY(f6);
            i95Var.setAlpha(0.0f);
        }
        j95Var.N(i2, i2);
        if (this.Z3) {
            n95 n95Var = this.U3;
            if (z) {
                n95Var.setAlpha(0.0f);
            }
            tn8.s(n95Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        tn8.s(i95Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (mc5Var3 = this.O4) != null) {
            mc5Var3.h = false;
            mc5Var3.j(true);
            if (j95Var.E0.k(j95Var.getCurrentItem()) != 0) {
                ic5 ic5Var = this.O4.a;
                ic5Var.F = false;
                c = 0;
                ic5Var.G = 0L;
                this.N4 = null;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c85
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        lb5 lb5Var = lb5.this;
                        lb5Var.W3 = floatValue;
                        lb5Var.T3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        l95 l95Var2 = lb5Var.s4;
                        l95Var2.setScaleX(f8);
                        l95Var2.setScaleY(f8);
                        l95Var2.setTranslationX((1.0f - lb5Var.W3) * f2);
                        l95Var2.setTranslationY((1.0f - lb5Var.W3) * f6);
                        if (!lb5Var.Z3) {
                            lb5Var.L4.setAlpha((int) (lb5Var.W3 * 100.0f));
                        }
                        mc5 mc5Var6 = lb5Var.O4;
                        if (mc5Var6 != null) {
                            mc5Var6.a.setRoundCorners((1.0f - lb5Var.W3) * hl.M(8.0f));
                        }
                        l95Var2.invalidate();
                        lb5Var.b.invalidate();
                        j95 j95Var2 = lb5Var.l1;
                        int i3 = (int) ((1.0f - lb5Var.W3) * i2);
                        j95Var2.N(i3, i3);
                    }
                });
                this.S4 = lq7.f(this.n1.a).p(new int[]{lq7.b0, lq7.Y1, lq7.C}, this.S4, true);
                mc5Var2 = this.N4 != null ? this.O4 : null;
                if (mc5Var2 != null) {
                    mc5Var2.f = true;
                }
                ofFloat.addListener(new qw((Object) this, (Object) mc5Var2, z, (byte) 4));
                if (!this.Q4 || this.O4 == null) {
                    ofFloat.setInterpolator(v43.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(v43.f);
                    ofFloat.setDuration(220L);
                    this.O4.a.setAnimateNextDuration(220L);
                    ic5 ic5Var2 = this.O4.a;
                    if (ic5Var2.F) {
                        ic5Var2.H.add(ofFloat);
                    } else {
                        ofFloat.start();
                    }
                }
                J0();
            }
        }
        c = 0;
        if (z) {
        }
        float[] fArr2 = new float[2];
        fArr2[c] = f4;
        fArr2[1] = f5;
        ofFloat = ValueAnimator.ofFloat(fArr2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c85
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lb5 lb5Var = lb5.this;
                lb5Var.W3 = floatValue;
                lb5Var.T3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                l95 l95Var2 = lb5Var.s4;
                l95Var2.setScaleX(f8);
                l95Var2.setScaleY(f8);
                l95Var2.setTranslationX((1.0f - lb5Var.W3) * f2);
                l95Var2.setTranslationY((1.0f - lb5Var.W3) * f6);
                if (!lb5Var.Z3) {
                    lb5Var.L4.setAlpha((int) (lb5Var.W3 * 100.0f));
                }
                mc5 mc5Var6 = lb5Var.O4;
                if (mc5Var6 != null) {
                    mc5Var6.a.setRoundCorners((1.0f - lb5Var.W3) * hl.M(8.0f));
                }
                l95Var2.invalidate();
                lb5Var.b.invalidate();
                j95 j95Var2 = lb5Var.l1;
                int i3 = (int) ((1.0f - lb5Var.W3) * i2);
                j95Var2.N(i3, i3);
            }
        });
        this.S4 = lq7.f(this.n1.a).p(new int[]{lq7.b0, lq7.Y1, lq7.C}, this.S4, true);
        if (this.N4 != null) {
        }
        if (mc5Var2 != null) {
        }
        ofFloat.addListener(new qw((Object) this, (Object) mc5Var2, z, (byte) 4));
        if (this.Q4) {
        }
        ofFloat.setInterpolator(v43.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        J0();
    }

    public final void u1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.A1.setText("");
        ed2 ed2Var = this.T2;
        if (ed2Var == null || ed2Var.b == null || (h = ed2Var.h(ed2Var.a)) == null) {
            return;
        }
        ed2 ed2Var2 = this.T2;
        long j = ed2Var2.b.id;
        TLRPC.Peer peer = ed2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? ig3.n(peer) : wec.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void v1(float f) {
        this.N3 = f;
        h95 h95Var = this.T3;
        float max = Math.max(f, h95Var == null ? 0.0f : h95Var.c);
        int i = xrb.ah;
        int w0 = xrb.w0(null, i, false);
        int i2 = xrb.Xg;
        int S0 = hl.S0(f, 1.0f, w0, xrb.w0(null, i2, false));
        this.O3 = S0;
        this.G1.setBackgroundColor(S0);
        this.b3.I(-14472653);
        this.Y1.setColorFilter(new PorterDuffColorFilter(this.O3, PorterDuff.Mode.MULTIPLY));
        this.H0 = hl.S0(max, 1.0f, xrb.w0(null, i, false), xrb.w0(null, i2, false));
        int S02 = hl.S0(f, 1.0f, xrb.w0(null, xrb.bh, false), xrb.w0(null, xrb.kh, false));
        za5 za5Var = this.i2;
        if (za5Var != null) {
            za5Var.j = S02;
            tb tbVar = za5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.w2.setColor(S02);
        this.x1.setColor(S02);
        this.y1.invalidate();
        ua5 ua5Var = this.J1;
        ua5Var.setGlowColor(S02);
        byte b = this.z3;
        if (b == 3 || i1(b)) {
            this.v1.invalidate();
        }
        View view = this.z4;
        if (view != null) {
            int i3 = this.O3;
            int[] iArr = this.C4;
            iArr[0] = i3;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.B4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.B4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.A4.setBackgroundColor(iArr[0]);
        }
        int S03 = hl.S0(f, 1.0f, xrb.w0(null, xrb.uh, false), xrb.w0(null, xrb.vh, false));
        this.t1.a(S03, S03);
        int S04 = hl.S0(f, 1.0f, xrb.w0(null, xrb.ch, false), xrb.w0(null, xrb.fh, false));
        int S05 = hl.S0(f, 1.0f, xrb.w0(null, xrb.dh, false), xrb.w0(null, xrb.ih, false));
        int v0 = xrb.v0(xrb.Fi, this.J0);
        int childCount = ua5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = ua5Var.getChildAt(i4);
            if (childAt instanceof vd5) {
                vd5 vd5Var = (vd5) childAt;
                if (h1()) {
                    vd5Var.a(v0, v0);
                } else {
                    vd5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof be5;
                fa5 fa5Var = this.H1;
                if (z) {
                    ((be5) childAt).f(fa5Var.getTag() != null ? xrb.ih : xrb.dh, S05);
                } else if (childAt instanceof tb5) {
                    ((tb5) childAt).a(fa5Var.getTag() != null ? xrb.ih : xrb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        ua5Var.invalidate();
        this.c.invalidate();
    }

    public final void w1(boolean z) {
        if (this.T2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ed2 ed2Var = this.T2;
        togglegroupcallsettings.call = ed2Var.h(ed2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.m5 = Boolean.valueOf(z);
        E1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        gp3 gp3Var = Utilities.d;
        Objects.requireNonNull(gp3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new ze2(gp3Var, b), new i85(this, b));
    }

    public final void x1(float f) {
        ua5 ua5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ub9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.J2 = min;
        this.K2 = (min - this.I2) / 265.0f;
        ed2 ed2Var = this.T2;
        if (ed2Var == null || (ua5Var = this.J1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(a77.B1(this.u2))) == null) {
            return;
        }
        h95 h95Var = this.T3;
        if (h95Var.b) {
            int i = 0;
            while (true) {
                d95 d95Var = this.e4;
                if (i >= d95Var.getChildCount()) {
                    break;
                }
                qb5 qb5Var = (qb5) d95Var.getChildAt(i);
                if (a77.B1(qb5Var.getParticipant().peer) == a77.B1(groupCallParticipant.peer)) {
                    qb5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.l2 ? this.x2 : this.T2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = ua5Var.L(indexOf + this.I1.d)) != null) {
                View view = L.a;
                if (view instanceof be5) {
                    ((be5) view).setAmplitude(f * 15.0f);
                    if (view == this.M4 && !this.d4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        h95Var.i(groupCallParticipant, f * 15.0f);
    }

    public final void y1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.V4 = i;
        this.W4 = i2;
        this.X4 = i3;
        this.Y4 = i4;
        this.Z4 = i5;
        this.a5 = i6;
        this.b5 = i7;
        this.c5 = i8;
        this.d5 = i9;
        this.e5 = i10;
        this.f5 = i11;
        this.g5 = i12;
        this.h5 = i13;
        this.i5 = i14;
        this.j5 = i15;
        this.k5 = i16;
    }

    public final void z1(float f) {
        int i;
        this.s2 = f;
        this.J1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - hl.M(74.0f);
        float f2 = this.t0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        h95 h95Var = this.T3;
        b95 b95Var = this.Y2;
        y85 y85Var = this.X2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.t0) / (a.getCurrentActionBarHeight() + ((r0 - this.t0) - hl.M(14.0f))));
            i = (int) (hl.M(hl.P1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.N3) > 1.0E-4f) {
                v1(Math.min(1.0f, min));
            }
            float v = dp1.v(min, 0.1f, 1.2f, 1.0f);
            y85Var.setScaleX(Math.max(0.9f, v));
            y85Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            y85Var.setAlpha((1.0f - h95Var.c) * Math.max(0.0f, f3));
            b95Var.setScaleX(Math.max(0.9f, v));
            b95Var.setScaleY(Math.max(0.9f, v));
            b95Var.setAlpha((1.0f - h95Var.c) * Math.max(0.0f, f3));
        } else {
            y85Var.setScaleX(1.0f);
            y85Var.setScaleY(1.0f);
            y85Var.setAlpha(1.0f - h95Var.c);
            b95Var.setScaleX(1.0f);
            b95Var.setScaleY(1.0f);
            b95Var.setAlpha(1.0f - h95Var.c);
            if (this.N3 > 1.0E-4f) {
                v1(0.0f);
            }
            i = 0;
        }
        P0();
        float f4 = i;
        this.u3.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(53.0f)) - f4));
        this.a3.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(44.0f)) - f4));
        aa5 aa5Var = this.K1;
        if (aa5Var != null) {
            aa5Var.setTranslationY(Math.max(hl.M(4.0f), (f - hl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        P1();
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

    @Override // d94
    public final void X(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

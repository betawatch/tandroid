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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jc5 extends yx0 implements jr7, VoIPService.StateListener, z94 {
    public static jc5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final qb5 A1;
    public final r69 A2;
    public float A3;
    public boolean A4;
    public final hn B1;
    public boolean B2;
    public ic5 B3;
    public boolean B4;
    public final y95 C1;
    public final rk0 C2;
    public ic5 C3;
    public RenderNode C4;
    public final db5 D1;
    public final rk0 D2;
    public long D3;
    public float D4;
    public final ec5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final sb5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final ya5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ta5 H4;
    public final wa5 I1;
    public final Matrix I2;
    public int I3;
    public af5 I4;
    public final dra J1;
    public final Paint J2;
    public float J3;
    public rc5 J4;
    public final rb5 K1;
    public float K2;
    public int K3;
    public ld5 K4;
    public final dra L1;
    public float L2;
    public boolean L3;
    public pc5 L4;
    public final zb5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final qf4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public yd2 P2;
    public final fa5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final la5 Q3;
    public nb5 Q4;
    public final ed5 R1;
    public final String R2;
    public final za5 R3;
    public int R4;
    public final int S1;
    public final fc5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final w95 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final z95 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public zq5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public ub5 X3;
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
    public final ba5 a4;
    public int a5;
    public mj5 b2;
    public final a8 b3;
    public final tb9 b4;
    public int b5;
    public mj5 c2;
    public final a8 c3;
    public final te5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final qc5 d4;
    public int d5;
    public xb5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final zb6 f3;
    public final te1 f4;
    public int f5;
    public kb5 g2;
    public final cc6 g3;
    public boolean g4;
    public int g5;
    public final ha5 h1;
    public boolean h2;
    public final yb6 h3;
    public final ArrayList h4;
    public final ob5 h5;
    public final m95 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final x85 j4;
    public Integer j5;
    public final s95 k1;
    public boolean k2;
    public final a8 k3;
    public final x95 k4;
    public final qm0 k5;
    public final qrc l1;
    public final RectF l2;
    public final a8 l3;
    public final pn3 l4;
    public final qm0 l5;
    public final qrc m1;
    public boolean m2;
    public final a8 m3;
    public final x85 m4;
    public final aa4 m5;
    public final qrc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final qm0 n5;
    public final qrc o1;
    public float o2;
    public final a8 o3;
    public final ja5 o4;
    public final qrc p1;
    public bb5 p2;
    public final a8 p3;
    public final ga5 p4;
    public final qrc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final qrc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final t95 s1;
    public final Paint s2;
    public final o8d s3;
    public final r69 s4;
    public final Paint t1;
    public final ArrayList t2;
    public x85 t3;
    public byte t4;
    public final sa5 u1;
    public final ArrayList u2;
    public sg5 u3;
    public boolean u4;
    public final ra5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final pa5 w1;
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
    public y89 z1;
    public final r69 z2;
    public final ic5[] z3;
    public final ca5 z4;

    public jc5(final LaunchActivity launchActivity, k5 k5Var, yd2 yd2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((ysb) null, (Context) launchActivity, true, true);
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
        this.s3 = new o8d(new x85(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new ic5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new te1();
        this.h4 = new ArrayList();
        this.j4 = new x85(this, b);
        this.k4 = new x95(this);
        this.l4 = new pn3((byte) 13);
        this.m4 = new x85(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ob5(this);
        q53 q53Var = q53.f;
        this.k5 = new qm0(2, this, q53Var, 350L);
        this.l5 = new qm0(3, this, q53Var, 220L, true);
        this.m5 = new aa4(4, this, q53Var, 350L);
        final jc5 jc5Var = this;
        jc5Var.n5 = new qm0(5, this, q53Var, 350L);
        gl.T(jc5Var.getWindow());
        jc5Var.Q0 = true;
        jc5Var.j1 = k5Var;
        jc5Var.P2 = yd2Var;
        jc5Var.N2 = inputPeer;
        jc5Var.O2 = chat;
        jc5Var.R2 = str;
        jc5Var.a = k5Var.a;
        jc5Var.Q2 = z;
        jc5Var.H0 = new c73();
        jc5Var.O0 = true;
        jc5Var.P0 = true;
        jc5Var.S1 = fg7.s1(jc5Var.a).l4.D.f();
        jc5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        jc5Var.x0 = new ia5(jc5Var);
        jc5Var.r = true;
        jc5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            jc5Var.getWindow().setNavigationBarColor(-16777216);
        }
        jc5Var.s = true;
        jc5Var.E0 = -1;
        jc5Var.H4 = new ta5(jc5Var);
        jc5Var.setOnDismissListener(new d95(jc5Var, b));
        jc5Var.o0 = (byte) 75;
        ec5 ec5Var = new ec5(jc5Var, launchActivity);
        jc5Var.E1 = ec5Var;
        ji2 ji2Var = new ji2(true);
        int i2 = ctb.hh;
        ji2Var.b(ctb.u0(i2));
        ji2Var.d();
        db5 db5Var = new db5(jc5Var, launchActivity, ji2Var);
        jc5Var.D1 = db5Var;
        db5Var.setSubtitle("");
        db5Var.getSubtitleTextView().setVisibility(0);
        db5Var.u();
        db5Var.getAdditionalSubtitleTextView().setPadding(gl.M(24.0f), 0, 0, 0);
        gl.R3(1.0f, db5Var.getAdditionalSubtitleTextView(), jc5Var.i4, false);
        db5Var.getAdditionalSubtitleTextView().setTextColor(ctb.u0(i2));
        int i3 = ctb.ch;
        aub.l(db5Var, 6, i3, null);
        db5Var.setBackButtonImage(R.drawable.ic_ab_back);
        db5Var.setOccupyStatusBar(false);
        db5Var.setAllowOverlayTitle(false);
        int i4 = ctb.Yg;
        aub.l(db5Var, 1, i4, null);
        aub.l(db5Var, 3, ctb.z8, null);
        aub.c(db5Var, i4);
        aub.l(db5Var, 6, i3, null);
        db5Var.setActionBarMenuOnItemClick(new lb5(jc5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            jc5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                jc5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                jc5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                jc5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new y85(jc5Var, (byte) 2);
        k5Var.c().b(jc5Var, nr7.v2);
        k5Var.c().b(jc5Var, nr7.M0);
        k5Var.c().b(jc5Var, nr7.T);
        k5Var.c().b(jc5Var, nr7.u1);
        k5Var.c().b(jc5Var, nr7.A2);
        k5Var.c().b(jc5Var, nr7.E0);
        k5Var.c().b(jc5Var, nr7.j0);
        k5Var.c().b(jc5Var, 2);
        k5Var.c().b(jc5Var, nr7.y2);
        k5Var.c().b(jc5Var, nr7.x2);
        k5Var.c().b(jc5Var, nr7.T3);
        nr7.e().b(jc5Var, nr7.Q4);
        nr7.e().b(jc5Var, nr7.C2);
        jc5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        r69 r69Var = new r69(R.raw.voip_filled, gl.M(46.0f), gl.M(46.0f), true, null);
        jc5Var.z2 = r69Var;
        jc5Var.A2 = new r69(R.raw.hand_2, gl.M(46.0f), gl.M(46.0f), true, null);
        qb5 qb5Var = new qb5(jc5Var, launchActivity);
        jc5Var.A1 = qb5Var;
        jc5Var.b = qb5Var;
        qb5Var.setClipToPadding(false);
        jc5Var.b.setFocusable(true);
        jc5Var.b.setFocusableInTouchMode(true);
        jc5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = jc5Var.b;
        int i5 = jc5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        jc5Var.b.setKeepScreenOn(true);
        jc5Var.b.setClipChildren(false);
        jc5Var.O1 = new ImageReceiver(jc5Var.b);
        if (inputPeer != null) {
            dra draVar = new dra(launchActivity);
            jc5Var.J1 = draVar;
            draVar.setGravity(17);
            draVar.setTextColor(-1);
            draVar.setTypeface(gl.o());
            draVar.setTextSize(18);
            draVar.k(ve6.L0(2131743079));
            jc5Var.b.addView(draVar, uxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            rb5 rb5Var = new rb5(jc5Var, launchActivity);
            jc5Var.K1 = rb5Var;
            rb5Var.setGravity(17);
            rb5Var.setTextColor(-1);
            rb5Var.setTypeface(gl.o());
            rb5Var.setTextSize(60);
            jc5Var.b.addView(rb5Var, uxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            dra draVar2 = new dra(launchActivity);
            jc5Var.L1 = draVar2;
            draVar2.setGravity(17);
            draVar2.setTextColor(-1);
            draVar2.setTypeface(gl.o());
            draVar2.setTextSize(18);
            jc5Var.b.addView(draVar2, uxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        sb5 sb5Var = new sb5(jc5Var, launchActivity);
        jc5Var.F1 = sb5Var;
        sb5Var.setClipToPadding(false);
        sb5Var.setClipChildren(false);
        zb5 zb5Var = new zb5(jc5Var);
        jc5Var.M1 = zb5Var;
        zb5Var.o = q53Var;
        zb5Var.d = (short) 350;
        zb5Var.c = (short) 350;
        zb5Var.e = (short) 350;
        zb5Var.C = false;
        sb5Var.setItemAnimator(zb5Var);
        sb5Var.setOnScrollListener(new tb5(jc5Var));
        sb5Var.setVerticalScrollBarEnabled(false);
        jc5Var.getContext();
        qf4 qf4Var = new qf4(q5 ? 6 : 2, sb5Var);
        jc5Var.N1 = qf4Var;
        sb5Var.setLayoutManager(qf4Var);
        m95 m95Var = new m95(jc5Var);
        jc5Var.i1 = m95Var;
        qf4Var.O = m95Var;
        sb5Var.i(new n95(jc5Var));
        qf4Var.W = false;
        jc5Var.b.addView(sb5Var, uxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        sb5Var.setAdapter(ec5Var);
        sb5Var.setTopBottomSelectorRadius(13);
        aub.I(ctb.Vg, sb5Var);
        sb5Var.setOnItemClickListener(new iv2((Object) jc5Var, (Object) launchActivity, (Object) yd2Var, (byte) 13));
        sb5Var.setOnItemLongClickListener(new y85(jc5Var, (byte) 3));
        tb9 tb9Var = new tb9(launchActivity);
        jc5Var.b4 = tb9Var;
        jc5Var.b.addView(tb9Var, uxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        te5 te5Var = new te5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.c4 = te5Var;
        tb9Var.setAdapter(te5Var);
        s85 s85Var = new s85(6, false);
        tb9Var.setLayoutManager(s85Var);
        s85Var.O = new p95(jc5Var);
        final byte b2 = 1;
        tb9Var.setOnItemClickListener(new hb9(jc5Var) { // from class: w85
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // hb9
            public final void c(int i6, View view) {
                byte b3 = b2;
                jc5 jc5Var2 = this.b;
                switch (b3) {
                    case 0:
                        pc5 pc5Var = (pc5) view;
                        if (pc5Var.getVideoParticipant() != null) {
                            jc5Var2.Q0(pc5Var.getVideoParticipant());
                            break;
                        } else {
                            jc5Var2.Q0(new zd2(pc5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        rc5 rc5Var = (rc5) view;
                        if (rc5Var.getParticipant() != null) {
                            jc5Var2.Q0(rc5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        fd3 fd3Var = new fd3();
        fd3Var.C = false;
        fd3Var.o = q53Var;
        fd3Var.d = (short) 350;
        fd3Var.c = (short) 350;
        fd3Var.e = (short) 350;
        tb9Var.setItemAnimator(new q95(jc5Var));
        tb9Var.setOnScrollListener(new r95(jc5Var));
        te5Var.H(tb9Var, false, false);
        tb9Var.setVisibility(8);
        s95 s95Var = new s95(jc5Var, launchActivity);
        jc5Var.k1 = s95Var;
        int u0 = ctb.u0(ctb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        jc5Var.I2 = new Matrix();
        jc5Var.H2 = new RadialGradient(0.0f, 0.0f, gl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        jc5Var.J2 = paint;
        paint.setShader(jc5Var.H2);
        rk0 rk0Var = new rk0(9);
        jc5Var.C2 = rk0Var;
        rk0 rk0Var2 = new rk0(12);
        jc5Var.D2 = rk0Var2;
        rk0Var.a = gl.M(62.0f) * 0.45454547f;
        rk0Var.b = gl.M(72.0f) * 0.45454547f;
        rk0Var.b();
        rk0Var2.a = gl.M(65.0f) * 0.45454547f;
        rk0Var2.b = gl.M(75.0f) * 0.45454547f;
        rk0Var2.b();
        int i6 = ctb.zh;
        rk0Var.d.setColor(yn2.o(ctb.u0(i6), 38));
        rk0Var2.d.setColor(yn2.o(ctb.u0(i6), 76));
        qrc qrcVar = new qrc(launchActivity, 50.0f);
        jc5Var.o1 = qrcVar;
        qrcVar.setCheckable(true);
        qrcVar.setTextSize(12);
        s95Var.a(qrcVar);
        qrcVar.setOnClickListener(new v85(jc5Var, (byte) 6));
        qrc qrcVar2 = new qrc(launchActivity, 50.0f);
        jc5Var.n1 = qrcVar2;
        qrcVar2.setCheckable(true);
        qrcVar2.setTextSize(12);
        qrcVar2.d(false, false);
        qrcVar2.setCrossOffset(-gl.O(3.5f));
        qrcVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, ve6.L0(2131743133), false, false);
        qrc qrcVar3 = new qrc(launchActivity, 50.0f);
        jc5Var.l1 = qrcVar3;
        qrcVar3.setCheckable(true);
        qrcVar3.setTextSize(12);
        qrcVar3.d(false, false);
        u69 u69Var = new u69(launchActivity);
        qrcVar3.addView(u69Var, uxe.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        r69 r69Var2 = new r69(R.raw.camera_flip, gl.M(24.0f), gl.M(24.0f), true, null);
        jc5Var.s4 = r69Var2;
        u69Var.setAnimation(r69Var2);
        qrcVar3.setOnClickListener(new v85(jc5Var, (byte) 9));
        s95Var.a(qrcVar3);
        qrc qrcVar4 = new qrc(launchActivity, 50.0f);
        jc5Var.m1 = qrcVar4;
        qrcVar4.setCheckable(true);
        qrcVar4.setTextSize(12);
        qrcVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        jc5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jc5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        qrcVar4.addView(imageView, uxe.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        qrcVar4.setOnClickListener(new v85(jc5Var, (byte) 10));
        s95Var.a(qrcVar4);
        s95Var.a(qrcVar2);
        qrc qrcVar5 = new qrc(launchActivity, 50.0f);
        jc5Var.p1 = qrcVar5;
        qrcVar5.setTextSize(12);
        qrcVar5.c(R.drawable.calls_decline, -1, ctb.u0(ctb.uh), 0.3f, false, ve6.L0(2131743008), false, false);
        final byte b3 = 1;
        qrcVar5.setOnClickListener(new View.OnClickListener(jc5Var) { // from class: c95
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                jc5 jc5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = jc5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, nr7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                jc5Var2.G1(true, false);
                                jc5Var2.F1(false);
                                jc5Var2.P2.B();
                                jc5Var2.y0(true);
                                jc5Var2.k1.requestLayout();
                                break;
                            } else {
                                jc5Var2.Y1[0].d(1, false);
                                if (jc5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    bb5 bb5Var = new bb5(jc5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jc5Var2.p2 = bb5Var;
                                    bb5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
                                    jc5Var2.c.addView(jc5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        fa5 fa5Var = jc5Var2.P3;
                        mv3 mv3Var = fa5Var.i0;
                        if (fa5Var.h0) {
                            gl.r(mv3Var);
                        }
                        gl.e3(mv3Var, 3000L);
                        fa5Var.h0 = true;
                        yd2 yd2Var2 = jc5Var2.P2;
                        if (yd2Var2 != null && !yd2Var2.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new x85(jc5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            jc5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        qrc qrcVar6 = new qrc(launchActivity, 50.0f);
        jc5Var.q1 = qrcVar6;
        qrcVar6.setCheckable(true);
        qrcVar6.b(true, false);
        qrcVar6.setTextSize(12);
        qrcVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, ve6.L0(2131742938), false, false);
        t95 t95Var = new t95(jc5Var, launchActivity);
        jc5Var.s1 = t95Var;
        t95Var.setAnimation(r69Var);
        t95Var.setScaleType(ImageView.ScaleType.CENTER);
        qrc qrcVar7 = new qrc(launchActivity, 50.0f);
        jc5Var.r1 = qrcVar7;
        qrcVar7.setDrawBackground(false);
        qrcVar7.setTextSize(12);
        qrcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        qrcVar7.addView(t95Var, uxe.e(50, 50, 49));
        s95Var.a(qrcVar7);
        qrcVar7.setOnClickListener(new v95(jc5Var));
        s95Var.a(qrcVar6);
        s95Var.a(qrcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        jc5Var.T1 = radialProgressView;
        radialProgressView.setSize(gl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(ctb.u0(ctb.Fh));
        db5Var.setAlpha(0.0f);
        db5Var.getBackButton().setScaleX(0.9f);
        db5Var.getBackButton().setScaleY(0.9f);
        db5Var.getBackButton().setTranslationX(-gl.M(14.0f));
        db5Var.getTitleTextView().setTranslationY(gl.M(23.0f));
        db5Var.getSubtitleTextView().setTranslationY(gl.M(20.0f));
        db5Var.getAdditionalSubtitleTextView().setTranslationY(gl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, ctb.u0(i));
        jc5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ve6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new y85(jc5Var, (byte) 5));
        int i7 = ctb.Zg;
        aub.Q(r7Var, ctb.e0(ctb.u0(i7), 6), null, aub.M(i7));
        r7Var.setOnClickListener(new v85(jc5Var, (byte) 11));
        r7Var.O(ctb.u0(i), false);
        r7Var.O(ctb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, ctb.u0(i));
        jc5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(ve6.L0(2131754803));
        aub.Q(r7Var2, ctb.e0(ctb.u0(i7), 6), null, aub.M(i7));
        r7Var2.setOnClickListener(new v85(jc5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, ctb.u0(i));
        jc5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(ve6.L0(2131754803));
        aub.Q(r7Var3, ctb.e0(ctb.u0(i7), 6), null, aub.M(i7));
        r7Var3.setOnClickListener(new v85(jc5Var, b));
        w95 w95Var = new w95(jc5Var, launchActivity, launchActivity);
        jc5Var.T2 = w95Var;
        y95 y95Var = new y95(launchActivity);
        jc5Var.C1 = y95Var;
        y95Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        jc5Var.V2 = paint2;
        paint2.setColor(-12761513);
        z95 z95Var = new z95(jc5Var, jc5Var.getContext());
        jc5Var.U2 = z95Var;
        aub.X(z95Var, i, jc5Var.H0);
        z95Var.setTextSize(1, 11.0f);
        z95Var.setText(ve6.L0(2131743118));
        z95Var.setMaxLines(1);
        z95Var.setGravity(17);
        z95Var.setTypeface(gl.o());
        z95Var.setPadding(gl.M(8.0f), gl.M(0.0f), gl.M(8.0f), gl.M(0.0f));
        if (!jc5Var.d1()) {
            z95Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(jc5Var.getContext());
        jc5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(w95Var, uxe.l(1.0f, 0, -2));
        linearLayout.addView(z95Var, uxe.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        jc5Var.b.addView(y95Var, uxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(linearLayout, uxe.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        jc5Var.b.addView(db5Var, uxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        jc5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, uxe.o(48, 48));
        linearLayout2.addView(r7Var2, uxe.o(48, 48));
        linearLayout2.addView(r7Var, uxe.o(48, 48));
        jc5Var.b.addView(linearLayout2, uxe.e(-2, 48, 53));
        View view = new View(launchActivity);
        jc5Var.V1 = view;
        view.setAlpha(0.0f);
        aub.h(ctb.V5, null, view);
        jc5Var.b.addView(view, uxe.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            jc5Var.Y1[i8] = new aa5(jc5Var, launchActivity);
            jc5Var.Y1[i8].setAdditionalTranslationY(gl.M(10.0f));
            jc5Var.Y1[i8].setTranslationZ(gl.M(5.0f));
            jc5Var.b.addView(jc5Var.Y1[i8], uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        jc5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(nr7.O3));
        jc5Var.X2.h(l5Var, gl.M(48.0f));
        jc5Var.X2.setShowSubmenuByMove(false);
        int i9 = ctb.Vg;
        aub.Q(l5Var, ctb.Y(ctb.u0(i9), 6, 6), null, aub.M(i9));
        r7 r7Var4 = jc5Var.X2;
        a8 d = r7Var4.d(1, 0, null, ve6.L0(2131743045), true, true, r7Var4.n0);
        jc5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = jc5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, ve6.L0(2131742998), true, true, r7Var5.n0);
        jc5Var.m3 = d2;
        d2.n(false, true);
        int i10 = ctb.nh;
        d.setCheckColor(i10);
        d.d(ctb.u0(i10), ctb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(ctb.u0(i10), ctb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(ctb.u0(ctb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = jc5Var.X2.f(null, ve6.L0(2131743043), 10, true, R.drawable.msg_voice_speaker);
        jc5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = jc5Var.X2.f(null, ve6.L0(2131742926), 11, true, R.drawable.msg_noise_on);
        jc5Var.d3 = f2;
        f2.setItemHeight(56);
        zb6 zb6Var = new zb6(yb6.a());
        jc5Var.f3 = zb6Var;
        a8 f3 = jc5Var.X2.f(zb6Var, ve6.L0(2131744958), 14, false, 0);
        jc5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(ve6.L0(yb6.a() ? 2131744956 : 2131744957));
        f3.getRightIcon().setBackground(ctb.e0(ctb.u0(i9), 1));
        int i11 = (ve6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ve6.a0;
        rightIcon.setLayoutParams(uxe.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(yn2.f(0.3f, ctb.u0(ctb.Xg), -16777216));
        boolean z3 = ve6.a0;
        FrameLayout.LayoutParams d3 = uxe.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = ve6.a0 ? gl.M(60.0f) : 0;
                layoutParams.rightMargin = ve6.a0 ? 0 : gl.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        jc5Var.e3.getRightIcon().setContentDescription(ve6.L0(2131744932));
        jc5Var.e3.getRightIcon().setOnClickListener(new v85(jc5Var, (byte) 1));
        TextView b4 = jc5Var.X2.b(yn2.f(0.3f, ctb.u0(ctb.Xg), -16777216));
        jc5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = jc5Var.X2.f(jc5Var.S2, ve6.L0(ae2.W(jc5Var.O2) ? 2131743129 : 2131743028), 6, true, R.drawable.msg_edit);
        jc5Var.b3 = f4;
        a8 f5 = jc5Var.X2.f(jc5Var.S2, ve6.L0(2131743029), 7, false, R.drawable.msg_permissions);
        jc5Var.i3 = f5;
        a8 e = jc5Var.X2.e(3, R.drawable.msg_link, ve6.L0(2131742981));
        jc5Var.a3 = e;
        fc5 fc5Var = new fc5();
        jc5Var.S2 = fc5Var;
        a8 e2 = jc5Var.X2.e(9, R.drawable.msg_screencast, ve6.L0(2131743080));
        jc5Var.k3 = e2;
        a8 f6 = jc5Var.X2.f(fc5Var, ve6.L0(2131742992), 5, true, 0);
        jc5Var.j3 = f6;
        fc5Var.g = f6.getImageView();
        a8 e3 = jc5Var.X2.e(12, R.drawable.menu_stream_comments_24, ve6.L0(2131743128));
        jc5Var.o3 = e3;
        a8 e4 = jc5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, ve6.L0(2131743130));
        jc5Var.p3 = e4;
        a8 e5 = jc5Var.X2.e(4, R.drawable.msg_cancel, ve6.L0(jc5Var.b1() ? 2131743023 : ae2.W(jc5Var.O2) ? 2131743125 : 2131743024));
        jc5Var.n3 = e5;
        jc5Var.X2.setPopupItemsSelectorColor(ctb.u0(ctb.Vg));
        jc5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = ctb.Yg;
        e3.d(ctb.u0(i13), ctb.u0(i13));
        e4.d(ctb.u0(i13), ctb.u0(i13));
        jc5Var.c3.d(ctb.u0(i13), ctb.u0(i13));
        jc5Var.d3.d(ctb.u0(i13), ctb.u0(i13));
        u1(jc5Var.e3, ctb.u0(i13));
        int i14 = ctb.mh;
        e5.d(ctb.u0(i14), ctb.u0(i14));
        e.d(ctb.u0(i13), ctb.u0(i13));
        f4.d(ctb.u0(i13), ctb.u0(i13));
        f5.d(ctb.u0(i13), ctb.u0(i13));
        f6.d(ctb.u0(i13), ctb.u0(i13));
        e2.d(ctb.u0(i13), ctb.u0(i13));
        if (jc5Var.P2 != null) {
            jc5Var.Y0();
        }
        if (jc5Var.b1()) {
            jc5Var.e2 = new xb5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            jc5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        jc5Var.I1(false);
        jc5Var.D1.getTitleTextView().setOnClickListener(new v85(jc5Var, (byte) 2));
        ba5 ba5Var = new ba5(jc5Var, launchActivity);
        jc5Var.a4 = ba5Var;
        ca5 ca5Var = new ca5(jc5Var);
        jc5Var.z4 = ca5Var;
        final byte b5 = 0;
        ba5Var.setClipToPadding(false);
        ca5Var.C = false;
        ca5Var.o = q53.f;
        ca5Var.d = (short) 350;
        ca5Var.c = (short) 350;
        ca5Var.e = (short) 350;
        ba5Var.setItemAnimator(ca5Var);
        ba5Var.setOnScrollListener(new da5(jc5Var));
        ba5Var.setClipChildren(false);
        b86 b86Var = new b86();
        b86Var.i1(0);
        ba5Var.setLayoutManager(b86Var);
        qc5 qc5Var = new qc5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.d4 = qc5Var;
        ba5Var.setAdapter(qc5Var);
        qc5Var.F(ba5Var, false);
        ba5Var.setOnItemClickListener(new hb9(jc5Var) { // from class: w85
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // hb9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                jc5 jc5Var2 = this.b;
                switch (b32) {
                    case 0:
                        pc5 pc5Var = (pc5) view4;
                        if (pc5Var.getVideoParticipant() != null) {
                            jc5Var2.Q0(pc5Var.getVideoParticipant());
                            break;
                        } else {
                            jc5Var2.Q0(new zd2(pc5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        rc5 rc5Var = (rc5) view4;
                        if (rc5Var.getParticipant() != null) {
                            jc5Var2.Q0(rc5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ba5Var.setOnItemLongClickListener(new y85(jc5Var, b5));
        ba5Var.setVisibility(8);
        ba5Var.i(new ea5());
        fa5 fa5Var = new fa5(jc5Var, launchActivity, jc5Var.F1, ba5Var, jc5Var.N3, jc5Var.P2, this);
        jc5Var.P3 = fa5Var;
        fa5Var.setClipChildren(false);
        qc5Var.E(jc5Var.N3, fa5Var);
        if (jc5Var.b4 != null) {
            jc5Var.c4.G(jc5Var.N3, fa5Var);
        }
        ga5 ga5Var = new ga5(jc5Var, launchActivity);
        jc5Var.p4 = ga5Var;
        ha5 ha5Var = new ha5(jc5Var, launchActivity, jc5Var.D1, jc5Var.F1, ga5Var);
        jc5Var.h1 = ha5Var;
        ha5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ha5Var.setInvalidateWithParent(true);
        ga5Var.setProfileGalleryView(ha5Var);
        ja5 ja5Var = new ja5(jc5Var, launchActivity);
        jc5Var.o4 = ja5Var;
        ja5Var.setVisibility(8);
        ha5Var.setVisibility(0);
        ha5Var.b(new ka5(jc5Var));
        la5 la5Var = new la5(jc5Var, launchActivity);
        jc5Var.Q3 = la5Var;
        jc5Var.b.addView(fa5Var);
        fa5Var.addView(ba5Var, uxe.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jc5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        jc5Var.v4 = view4;
        int[] iArr = jc5Var.y4;
        iArr[0] = jc5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, jc5Var.y4);
        jc5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        jc5Var.b.addView(view4, uxe.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        jc5Var.w4 = view5;
        view5.setBackgroundColor(jc5Var.y4[0]);
        jc5Var.b.addView(view5, uxe.e(-1, 0, 83));
        ed5 ed5Var = new ed5(launchActivity);
        jc5Var.R1 = ed5Var;
        ed5Var.setDelegate(new ma5(jc5Var));
        ed5Var.setClickCellDelegate(new na5(jc5Var));
        yd2 yd2Var2 = jc5Var.P2;
        if (yd2Var2 != null) {
            ed5Var.H0(jc5Var.j1.a, yd2Var2.h(false));
        }
        jc5Var.b.addView(ed5Var, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        cc6 cc6Var = new cc6(launchActivity);
        jc5Var.g3 = cc6Var;
        cc6Var.setOnContentHeightChanged(new x85(jc5Var, (byte) 1));
        jc5Var.b.addView(cc6Var, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.h3 = new yb6(new oa5(jc5Var));
        hn hnVar = new hn(launchActivity, false, true, true);
        jc5Var.B1 = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, q53.h);
        hnVar.setTypeface(gl.o());
        jc5Var.b.addView(jc5Var.k1);
        pa5 pa5Var = new pa5(jc5Var, launchActivity, jc5Var.A1, LaunchActivity.Q(), jc5Var.H0);
        jc5Var.w1 = pa5Var;
        pa5Var.K = true;
        pa5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jc5Var.S1)});
        pa5Var.getEditText().setLinkTextColor(-11683585);
        pa5Var.setHint(ve6.L0(2131743575));
        pa5Var.getEditText().addTextChangedListener(new qa5(jc5Var));
        pa5Var.v();
        ra5 ra5Var = new ra5(jc5Var, launchActivity);
        jc5Var.v1 = ra5Var;
        jc5Var.b.addView(ra5Var, uxe.c(-1.0f, -1));
        sa5 sa5Var = new sa5(launchActivity);
        jc5Var.u1 = sa5Var;
        sa5Var.addView(pa5Var, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        sa5Var.addView(hnVar, uxe.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        hnVar.setTranslationY(-gl.M(20.0f));
        jc5Var.b.addView(sa5Var, uxe.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        jc5Var.y1 = imageView2;
        int i15 = ctb.i6;
        aub.R(imageView2, ctb.f0(jc5Var.Q(i15), 1, -1), null, aub.M(i15), jc5Var.H0);
        int i16 = ctb.f7;
        ysb ysbVar = jc5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView2, i16, ysbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new v85(jc5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        jc5Var.x1 = imageView3;
        aub.R(imageView3, ctb.f0(jc5Var.Q(i15), 1, -1), null, aub.M(i15), jc5Var.H0);
        aub.s(imageView3, ctb.v6, jc5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new v85(jc5Var, (byte) 4));
        sa5Var.addView(imageView2, uxe.e(48, 48, 85));
        sa5Var.addView(imageView3, uxe.e(48, 48, 85));
        jc5Var.b.addView(la5Var);
        ja5Var.addView(ha5Var, uxe.c(-1.0f, -1));
        ja5Var.addView(ga5Var, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(ja5Var, uxe.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        jc5Var.y0(false);
        jc5Var.E1.f();
        if (r5) {
            jc5Var.c4.I(jc5Var.b4, false);
        }
        jc5Var.y2 = jc5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            jc5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ae2.T(jc5Var.O2) && (chat2 = jc5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            jc5Var.b.addView(textView, uxe.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ou7 ou7Var = new ou7(launchActivity);
            ou7Var.setTextColor(-1);
            ou7Var.setSelectorColor(-9598483);
            ou7Var.setTextOffset(gl.M(10.0f));
            ou7Var.setItemCount(5);
            ua5 ua5Var = new ua5(launchActivity);
            ua5Var.setItemCount(5);
            ua5Var.setTextColor(-1);
            ua5Var.setSelectorColor(-9598483);
            ua5Var.setTextOffset(-gl.M(10.0f));
            va5 va5Var = new va5(launchActivity);
            va5Var.setItemCount(5);
            va5Var.setTextColor(-1);
            va5Var.setSelectorColor(-9598483);
            va5Var.setTextOffset(-gl.M(34.0f));
            wa5 wa5Var = new wa5(launchActivity);
            jc5Var.I1 = wa5Var;
            wa5Var.setLines(1);
            wa5Var.setSingleLine(true);
            wa5Var.setEllipsize(TextUtils.TruncateAt.END);
            wa5Var.setGravity(17);
            wa5Var.setTextColor(-1);
            wa5Var.setTypeface(gl.o());
            wa5Var.setTextSize(1, 14.0f);
            jc5Var.b.addView(wa5Var, uxe.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            wa5Var.setOnClickListener(new z85(jc5Var, ou7Var, ua5Var, va5Var, chat, k5Var, inputPeer2, (byte) 0));
            ya5 ya5Var = new ya5(launchActivity2, ou7Var, ua5Var, va5Var);
            jc5Var.G1 = ya5Var;
            ya5Var.setWeightSum(1.0f);
            ya5Var.setOrientation(0);
            jc5Var.b.addView(ya5Var, uxe.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            ya5Var.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
            ou7Var.setMinValue(0);
            ou7Var.setMaxValue(365);
            ou7Var.setWrapSelectorWheel(false);
            ou7Var.setFormatter(new an0(currentTimeMillis, calendar, i17, (byte) 1));
            nt ntVar = new nt((Object) this, (Object) ou7Var, (Object) ua5Var, (Object) va5Var, (byte) 12);
            ou7Var.setOnValueChangedListener(ntVar);
            ua5Var.setMinValue(0);
            ua5Var.setMaxValue(23);
            ya5Var.addView(ua5Var, uxe.l(0.2f, 0, nr7.s4));
            ua5Var.setFormatter(new b95((byte) 0));
            ua5Var.setOnValueChangedListener(ntVar);
            va5Var.setMinValue(0);
            va5Var.setMaxValue(59);
            va5Var.setValue(0);
            va5Var.setFormatter(new b95((byte) 1));
            ya5Var.addView(va5Var, uxe.l(0.3f, 0, nr7.s4));
            va5Var.setOnValueChangedListener(ntVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ou7Var.setValue(i18 != i19 ? 1 : 0);
            va5Var.setValue(i20);
            ua5Var.setValue(i21);
            jc5Var = this;
            ij.g(wa5Var, textView, 0L, 604800L, 2, ou7Var, ua5Var, va5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        za5 za5Var = new za5(jc5Var, (ViewGroup) jc5Var.getWindow().getDecorView(), jc5Var.b);
        jc5Var.R3 = za5Var;
        za5Var.E = new ab5(jc5Var);
        ha5Var.setPinchToZoomHelper(za5Var);
        final byte b6 = 0;
        jc5Var.n1.setOnClickListener(new View.OnClickListener(jc5Var) { // from class: c95
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                jc5 jc5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = jc5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, nr7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                jc5Var2.G1(true, false);
                                jc5Var2.F1(false);
                                jc5Var2.P2.B();
                                jc5Var2.y0(true);
                                jc5Var2.k1.requestLayout();
                                break;
                            } else {
                                jc5Var2.Y1[0].d(1, false);
                                if (jc5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    bb5 bb5Var = new bb5(jc5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jc5Var2.p2 = bb5Var;
                                    bb5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
                                    jc5Var2.c.addView(jc5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        fa5 fa5Var2 = jc5Var2.P3;
                        mv3 mv3Var = fa5Var2.i0;
                        if (fa5Var2.h0) {
                            gl.r(mv3Var);
                        }
                        gl.e3(mv3Var, 3000L);
                        fa5Var2.h0 = true;
                        yd2 yd2Var22 = jc5Var2.P2;
                        if (yd2Var22 != null && !yd2Var22.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new x85(jc5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            jc5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        jc5Var.E1(false);
        jc5Var.z1();
        jc5Var.F1(false);
        jc5Var.G1(false, false);
        jc5Var.p1(0.0f);
        jc5Var.H1();
        jc5Var.b.addView(new FrameLayout(launchActivity2), uxe.e(-1, nr7.d3, 87));
        jc5Var.q1.setOnClickListener(new v85(jc5Var, (byte) 5));
        jc5Var.E0();
        f4f.a(jc5Var.n1);
        f4f.a(jc5Var.o1);
        f4f.a(jc5Var.l1);
        f4f.a(jc5Var.m1);
        f4f.a(jc5Var.r1);
        f4f.a(jc5Var.p1);
        f4f.a(jc5Var.q1);
        ViewGroup viewGroup2 = jc5Var.b;
        y85 y85Var = new y85(jc5Var, (byte) 1);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(viewGroup2, y85Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        jc5 jc5Var;
        TLRPC.GroupCall groupCall;
        yd2 yd2Var;
        if (o5 == null && xv9.Q0 == null) {
            if (inputPeer != null) {
                yd2 g1 = fg7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                jc5 jc5Var2 = new jc5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = jc5Var2;
                jc5Var = jc5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (yd2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = yd2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !yd2Var.k()) {
                    if (xv9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    xv9 xv9Var = new xv9(launchActivity, k5Var, yd2Var, fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c)));
                    xv9.Q0 = xv9Var;
                    xv9Var.show();
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c));
                yd2Var.b(true);
                jc5Var = new jc5(launchActivity, k5Var, yd2Var, M0, null, z, str);
                o5 = jc5Var;
                launchActivity2 = launchActivity;
            }
            jc5Var.X1 = launchActivity2;
            gl.d3(new pn3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return ve6.M0(2131743143, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ve6.M0(2131743144, null) : ve6.M0(2131743145, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ve6.M0(2131743147, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ve6.M0(2131743142, null) : ve6.a0(null, null, 2131743141, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ve6.M0(2131743139, null) : ve6.M0(2131743140, null) : ve6.M0(2131743138, null);
    }

    public static String W0() {
        return ty3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            yd2 yd2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !ae2.w(14, chat)) {
                l1(yd2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            hd hdVar = alertDialog$Builder.a;
            if (isConference) {
                hdVar.S = ve6.M0(2131743112, null);
                hdVar.U = ve6.M0(2131743113, null);
            } else if (ae2.W(chat)) {
                hdVar.S = ve6.M0(2131743115, null);
                hdVar.U = ve6.M0(2131743116, null);
            } else {
                hdVar.S = ve6.M0(2131743005, null);
                hdVar.U = ve6.M0(2131743006, null);
            }
            sharedInstance.getAccount();
            vh2[] vh2VarArr = new vh2[1];
            LinearLayout i = mm9.i(context, 1);
            if (!sharedInstance.isConference() || (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator)) {
                vh2 vh2Var = new vh2(context, 1);
                vh2VarArr[0] = vh2Var;
                vh2Var.setBackground(ctb.L0(false));
                if (z) {
                    vh2VarArr[0].setTextColor(ctb.w0(null, ctb.j5, false));
                } else {
                    vh2VarArr[0].setTextColor(ctb.w0(null, ctb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) vh2VarArr[0].getCheckBoxView();
                    int i2 = ctb.ih;
                    int i3 = ctb.gh;
                    int i4 = ctb.eh;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                vh2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    vh2VarArr[0].e(ve6.M0(2131743114, null), "", false, false, false);
                } else if (ae2.W(chat)) {
                    vh2VarArr[0].e(ve6.M0(2131743117, null), "", false, false, false);
                } else {
                    vh2VarArr[0].e(ve6.M0(2131743007, null), "", false, false, false);
                }
                vh2VarArr[0].setPadding(ve6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ve6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                i.addView(vh2VarArr[0], uxe.o(-1, -2));
                vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            hdVar.J = ctb.gh;
            alertDialog$Builder.j(ve6.M0(2131743008, null), new xn1((Object) yd2Var, (Object) vh2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            if (z) {
                hdVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    hdVar.getWindow().setType(2038);
                } else {
                    hdVar.getWindow().setType(2003);
                }
                hdVar.getWindow().clearFlags(2);
            }
            if (!z) {
                hdVar.j(ctb.w0(null, ctb.lh, false));
            }
            hdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.mh, null);
            }
            hdVar.o(ctb.w0(null, ctb.Yg, false));
        }
    }

    public static void l1(yd2 yd2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (yd2Var != null) {
            ArrayList arrayList = yd2Var.f;
            ArrayList arrayList2 = yd2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(j);
            if (groupCallParticipant != null) {
                yd2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                yd2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (a87.B1(((zd2) arrayList.get(i)).a.peer) == a87.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = yd2Var.b;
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
        nr7.e().k(nr7.u2, new Object[0]);
    }

    public static void u1(a8 a8Var, int i) {
        if (a8Var != null) {
            a8Var.d(i, i);
            if (a8Var.getRightIcon() != null) {
                a8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final int A0() {
        sb5 sb5Var = this.F1;
        int childCount = sb5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = sb5Var.getChildAt(i2);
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
        sb5 sb5Var = this.F1;
        int childCount = sb5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(sb5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : sb5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - gl.M(14.0f)));
        float M = f + gl.M(14.0f) + a.getCurrentActionBarHeight();
        db5 db5Var = this.D1;
        Object tag = db5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                db5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(db5Var.getTag() != null);
                ViewPropertyAnimator duration = db5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -gl.M(14.0f)).setDuration(300L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                db5Var.getTitleTextView().animate().translationY(!z ? 0.0f : gl.M(23.0f)).setDuration(300L).setInterpolator(q53Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                dra subtitleTextView = db5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<dra, Float>) property, db5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : gl.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(q53Var);
                this.F4.addListener(new fh4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(db5Var.getAdditionalSubtitleTextView(), (Property<dra, Float>) property, !z ? 0.0f : gl.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(q53Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(db5Var, (Property<db5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<y95, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new ib5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            db5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(db5Var.getTag() != null);
            ViewPropertyAnimator duration2 = db5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -gl.M(14.0f)).setDuration(300L);
            q53 q53Var2 = q53.f;
            duration2.setInterpolator(q53Var2).start();
            db5Var.getTitleTextView().animate().translationY(!z ? 0.0f : gl.M(23.0f)).setDuration(300L).setInterpolator(q53Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            dra subtitleTextView2 = db5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<dra, Float>) property3, db5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : gl.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(q53Var2);
            this.F4.addListener(new fh4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(db5Var.getAdditionalSubtitleTextView(), (Property<dra, Float>) property3, !z ? 0.0f : gl.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(q53Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(db5Var, (Property<db5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<y95, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new ib5(this, b));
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
            return ae2.w(14, this.O2);
        }
        yd2 yd2Var = this.P2;
        return (yd2Var == null || (groupCall = yd2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        yd2 yd2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z = yb6.a() && (yd2Var = this.P2) != null && !yd2Var.k() && o5 == this;
            yb6 yb6Var = this.h3;
            if (!z) {
                if (yb6Var.d) {
                    yb6 yb6Var2 = this.h3;
                    if (yb6Var2.d) {
                        yb6Var2.d = false;
                        Thread thread = yb6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            yb6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    cc6 cc6Var = this.g3;
                    cc6Var.getClass();
                    ArrayList arrayList = new ArrayList(cc6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        bc6 bc6Var = (bc6) obj;
                        cc6Var.a.remove(bc6Var);
                        cc6Var.removeView(bc6Var);
                    }
                    return;
                }
                return;
            }
            if (yb6Var.d) {
                return;
            }
            final yb6 yb6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (yb6Var3.d) {
                return;
            }
            yb6Var3.d = true;
            final vn3 Y = DictationAsr.Y(po3.c(context, j));
            boolean y = DictationAsr.y();
            yb6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    DictationLid.a(context);
                }
            }
            StringBuilder sb = new StringBuilder("live captions: ");
            sb.append(Y);
            et2.w(sb, yb6Var3.c ? ", tinylid" : "", "Dictation");
            DictationAsr.l0((tn3) Y.b, false, new un3() { // from class: vb6
                @Override // un3
                public final void a(boolean z2) {
                    yb6 yb6Var4 = yb6.this;
                    vn3 vn3Var = Y;
                    if (yb6Var4.d) {
                        if (!z2) {
                            yb6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new d96(yb6Var4, vn3Var, (byte) 4), "LiveCaptions");
                        yb6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    @Override // yx0
    public final boolean C() {
        return !this.P3.b;
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            gl.r(this.m4);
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
        boolean K;
        boolean K2;
        String M0;
        boolean z2;
        String str;
        boolean K3;
        boolean K4;
        boolean K5;
        byte b;
        ic5[] ic5VarArr;
        boolean z3;
        ic5 ic5Var;
        ic5 ic5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        r69 r69Var = this.z2;
        if (i == 7) {
            M0 = ve6.M0(2131743037, null);
            K5 = r69Var.K(nr7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = ve6.M0(2131742961, null);
                        str2 = ve6.M0(2131742945, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = r69Var.f;
                            K3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? r69Var.K(99) : false;
                        } else if (b2 == 5) {
                            K3 = r69Var.K(404);
                        } else if (b2 == 7) {
                            K3 = r69Var.K(376);
                        } else if (b2 == 6) {
                            K3 = r69Var.K(nr7.L3);
                        } else if (b2 == 2) {
                            K4 = r69Var.K(36);
                        } else {
                            K3 = r69Var.K(99);
                        }
                    } else if (i == 1) {
                        M0 = ve6.M0(b1() ? 2131742876 : 2131742875, null);
                        K3 = r69Var.K(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = ve6.M0(2131742935, null);
                        K3 = r69Var.K(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                K2 = b3 == 7 ? r69Var.K(nr7.h5) : b3 == 6 ? r69Var.K(nr7.w4) : b3 == 1 ? r69Var.K(nr7.C2) : r69Var.K(nr7.R1);
                            } else if (b3 == 5) {
                                K2 = r69Var.K(404);
                            } else if (b3 == 7) {
                                K2 = r69Var.K(376);
                            } else {
                                if (b3 != 6) {
                                    K = (b3 == 2 || b3 == 4) ? r69Var.K(36) : r69Var.K(99);
                                    if (i != 3) {
                                        M0 = ve6.M0(2131751766, null);
                                    } else {
                                        M0 = ve6.M0(2131742935, null);
                                        str2 = ve6.M0(2131742934, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? sw6.o(M0, " ", str) : M0;
                                    qrc qrcVar = this.r1;
                                    qrcVar.setContentDescription(o);
                                    qrcVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    t95 t95Var = this.s1;
                                    if (z) {
                                        if (K) {
                                            if (i == 5) {
                                                r69Var.H(376);
                                            } else if (i == 7) {
                                                r69Var.H(nr7.C2);
                                            } else if (i == 6) {
                                                r69Var.H(nr7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    r69Var.H(376);
                                                } else if (b4 == 7) {
                                                    r69Var.H(nr7.O5);
                                                } else if (b4 == 6) {
                                                    r69Var.H(nr7.f3);
                                                } else if (b4 == 2) {
                                                    r69Var.H(0);
                                                    i2 = 0;
                                                    t95Var.d();
                                                    t95Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    r69Var.H(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    r69Var.H(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    r69Var.H(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            r69Var.H(nr7.w4);
                                                        } else if (b5 == 6) {
                                                            r69Var.H(nr7.L3);
                                                        } else if (b5 == 1) {
                                                            r69Var.H(nr7.R1);
                                                        } else {
                                                            r69Var.H(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        r69Var.H(376);
                                                    } else if (b5 == 7) {
                                                        r69Var.H(nr7.O5);
                                                    } else if (b5 == 6) {
                                                        r69Var.H(nr7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        r69Var.H(0);
                                                    } else {
                                                        r69Var.H(69);
                                                    }
                                                }
                                                t95Var.d();
                                                t95Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        t95Var.d();
                                        t95Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        r69Var.I(r69Var.f - 1, false, true);
                                        t95Var.setVisibility(0);
                                    }
                                    qrcVar.invalidate();
                                    b = this.v3;
                                    ic5VarArr = this.z3;
                                    if (ic5VarArr[b] == null) {
                                        ic5VarArr[b] = new ic5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            ic5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                ic5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{ctb.w0(null, ctb.Zh, false), ctb.w0(null, ctb.bi, false), ctb.w0(null, ctb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ic5 ic5Var3 = ic5VarArr[b7];
                                                    z3 = false;
                                                    ic5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ctb.w0(null, ctb.Ah, false), ctb.w0(null, ctb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    ic5Var = ic5VarArr[this.v3];
                                                    ic5Var2 = this.C3;
                                                    if (ic5Var == ic5Var2) {
                                                        this.B3 = ic5Var2;
                                                        this.C3 = ic5Var;
                                                        if (ic5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        ic5Var = ic5Var2;
                                                    }
                                                    if (!z) {
                                                        if (ic5Var != null) {
                                                            byte b8 = ic5Var.i;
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
                                                ic5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ctb.w0(null, ctb.wh, false), ctb.w0(null, ctb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    ic5Var = ic5VarArr[this.v3];
                                    ic5Var2 = this.C3;
                                    if (ic5Var == ic5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                K2 = r69Var.K(nr7.L3);
                            }
                            K = K2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            qrc qrcVar2 = this.r1;
                            qrcVar2.setContentDescription(o);
                            qrcVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            t95 t95Var2 = this.s1;
                            if (z) {
                            }
                            qrcVar2.invalidate();
                            b = this.v3;
                            ic5VarArr = this.z3;
                            if (ic5VarArr[b] == null) {
                            }
                            z3 = false;
                            ic5Var = ic5VarArr[this.v3];
                            ic5Var2 = this.C3;
                            if (ic5Var == ic5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = ve6.M0(2131742931, null);
                        str2 = ve6.M0(2131742932, null);
                        K3 = r69Var.K(nr7.R1);
                    }
                    K = K3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    qrc qrcVar22 = this.r1;
                    qrcVar22.setContentDescription(o);
                    qrcVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    t95 t95Var22 = this.s1;
                    if (z) {
                    }
                    qrcVar22.invalidate();
                    b = this.v3;
                    ic5VarArr = this.z3;
                    if (ic5VarArr[b] == null) {
                    }
                    z3 = false;
                    ic5Var = ic5VarArr[this.v3];
                    ic5Var2 = this.C3;
                    if (ic5Var == ic5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = ve6.M0(2131742974, null);
                K4 = r69Var.K(377);
                K = K4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                qrc qrcVar222 = this.r1;
                qrcVar222.setContentDescription(o);
                qrcVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                t95 t95Var222 = this.s1;
                if (z) {
                }
                qrcVar222.invalidate();
                b = this.v3;
                ic5VarArr = this.z3;
                if (ic5VarArr[b] == null) {
                }
                z3 = false;
                ic5Var = ic5VarArr[this.v3];
                ic5Var2 = this.C3;
                if (ic5Var == ic5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = ve6.M0(2131742982, null);
            K5 = r69Var.K(nr7.O5);
        }
        str = "";
        K = K5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        qrc qrcVar2222 = this.r1;
        qrcVar2222.setContentDescription(o);
        qrcVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        t95 t95Var2222 = this.s1;
        if (z) {
        }
        qrcVar2222.invalidate();
        b = this.v3;
        ic5VarArr = this.z3;
        if (ic5VarArr[b] == null) {
        }
        z3 = false;
        ic5Var = ic5VarArr[this.v3];
        ic5Var2 = this.C3;
        if (ic5Var == ic5Var2) {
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
            la5 la5Var = this.Q3;
            if (la5Var.getVisibility() == 0 && la5Var.getAlpha() == 1.0f) {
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
        yd2 yd2Var = this.P2;
        int i = currentTime - yd2Var.b.record_start_date;
        boolean z = yd2Var.w;
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(gl.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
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
        ya5 ya5Var = this.G1;
        if ((ya5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (ya5Var == null) {
                return;
            }
        }
        if (!z) {
            x95 x95Var = this.k4;
            gl.r(x95Var);
            x95Var.run();
            yd2 yd2Var = this.P2;
            sb5 sb5Var = this.F1;
            if (yd2Var == null || yd2Var.k()) {
                sb5Var.setVisibility(4);
            } else {
                sb5Var.setVisibility(0);
            }
            boolean W = ae2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(ve6.M0(2131743132, null));
            } else {
                a8Var.setText(ve6.M0(2131743039, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (q53.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            q53 q53Var = q53.f;
            this.L2 = q53Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * q53Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        ya5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        rb5 rb5Var = this.K1;
        rb5Var.setAlpha(f);
        rb5Var.setScaleX(interpolation);
        rb5Var.setScaleY(interpolation);
        wa5 wa5Var = this.I1;
        wa5Var.setScaleX(f3);
        wa5Var.setScaleY(f3);
        wa5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != ya5Var.getVisibility()) {
            ya5Var.setVisibility(i);
            wa5Var.setVisibility(i);
        }
    }

    @Override // yx0
    public final void F() {
        LaunchActivity launchActivity;
        yd2 yd2Var;
        yd2 yd2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        fa5 fa5Var = this.P3;
        if (fa5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ld5) arrayList2.get(i)).f();
                fa5Var.removeView((View) arrayList2.get(i));
                ((ld5) arrayList2.get(i)).e();
                ((ld5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (fa5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(fa5Var);
            }
        }
        yb6 yb6Var = this.h3;
        if (yb6Var.d) {
            yb6Var.d = false;
            Thread thread = yb6Var.e;
            if (thread != null) {
                thread.interrupt();
                yb6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.F();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        sd5.k(getContext());
        yd2 yd2Var3 = this.P2;
        if (yd2Var3 != null) {
            ArrayList arrayList3 = yd2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            yd2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (yd2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = yd2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (yd2Var2 = sharedInstance.groupCall) == null || (groupCall = yd2Var2.b) == null || groupCall.id != j) {
            nr7.e().a(new jb5(j, launchActivity2, k5Var), nr7.u2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        sa5 sa5Var = this.u1;
        sa5Var.setAlpha(f);
        ra5 ra5Var = this.v1;
        ra5Var.setAlpha(f);
        if (sa5Var.getVisibility() != i) {
            sa5Var.setVisibility(i);
            ra5Var.setVisibility(i);
            if (i == 8) {
                pa5 pa5Var = this.w1;
                if (pa5Var.isFocused()) {
                    pa5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        qrc qrcVar = this.o1;
        if (qrcVar == null || qrcVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        s95 s95Var = this.k1;
        if (sharedInstance == null) {
            qrcVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, ve6.M0(2131743081, null), false, z);
            boolean z2 = ae2.t0(this.O2) || (ae2.N(this.O2) && ae2.w(3, this.O2));
            lc5 lc5Var = (lc5) s95Var.c.get(qrcVar);
            if (lc5Var != null) {
                lc5Var.d.a(z2, z);
                qrcVar.setEnabled(z2);
            }
            qrcVar.b(true, false);
            return;
        }
        lc5 lc5Var2 = (lc5) s95Var.c.get(qrcVar);
        if (lc5Var2 != null) {
            lc5Var2.d.a(true, z);
            qrcVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            qrcVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, ve6.M0(2131743147, null), false, z);
        } else if (z4) {
            qrcVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, ve6.M0(2131742883, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            qrcVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, ve6.M0(2131743145, null), false, z);
        } else {
            qrcVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, ve6.M0(2131742883, null), false, z);
        }
        qrcVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            gl.M3(this.Q1, i);
        }
        qrc qrcVar2 = this.m1;
        if (qrcVar2.getVisibility() == 0) {
            qrcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            qrcVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        y89 y89Var = this.z1;
        if (y89Var != null) {
            float f = this.s3.b.a * this.l5.e;
            y89Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            y89 y89Var2 = this.z1;
            if (y89Var2.O0 || f != 1.0f) {
                return;
            }
            y89Var2.O0 = true;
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
        qrc qrcVar;
        qrc qrcVar2;
        qrc qrcVar3;
        boolean z10;
        yd2 yd2Var = this.P2;
        qrc qrcVar4 = this.p1;
        int i3 = 6;
        if (yd2Var == null || yd2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            qrcVar4.c(R.drawable.calls_decline, -1, ctb.w0(null, ctb.uh, false), 0.3f, false, ve6.M0(2131751998, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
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
                fa5 fa5Var = this.P3;
                int i6 = i5 + ((fa5Var == null && fa5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                qrc qrcVar5 = this.n1;
                if (z5) {
                    qrcVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, ve6.M0(2131743133, null), !z11, z);
                    qrcVar5.b(true, false);
                }
                qrc qrcVar6 = this.l1;
                if (i2 != 0) {
                    qrcVar6.c(0, -1, 0, 1.0f, true, ve6.M0(2131743050, null), false, false);
                    qrcVar6.b(true, false);
                }
                qrc qrcVar7 = this.m1;
                if (z8) {
                    qrcVar = qrcVar6;
                    qrcVar2 = qrcVar5;
                    qrcVar3 = qrcVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        gl.M3(this.Q1, i7);
                    }
                    qrcVar2 = qrcVar5;
                    qrcVar = qrcVar6;
                    qrcVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    qrcVar3 = qrcVar7;
                    z10 = z;
                    qrcVar3.b(T0() != 1, z10);
                }
                qrc qrcVar8 = qrcVar3;
                qrcVar4.c(R.drawable.calls_decline, -1, ctb.w0(null, ctb.uh, false), 0.3f, false, ve6.M0(2131743008, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                qrcVar2.d(true, z10);
                qrcVar.d(true, z10);
                qrcVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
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
        fa5 fa5Var2 = this.P3;
        int i62 = i52 + ((fa5Var2 == null && fa5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        qrc qrcVar52 = this.n1;
        if (z5) {
        }
        qrc qrcVar62 = this.l1;
        if (i2 != 0) {
        }
        qrc qrcVar72 = this.m1;
        if (z8) {
        }
        qrc qrcVar82 = qrcVar3;
        qrcVar4.c(R.drawable.calls_decline, -1, ctb.w0(null, ctb.uh, false), 0.3f, false, ve6.M0(2131743008, null), false, false);
        if (z9) {
            F1(false);
        }
        qrcVar2.d(true, z10);
        qrcVar.d(true, z10);
        qrcVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        s95 s95Var = this.k1;
        if (z) {
            s95Var.setTranslationX(0.0f);
            s95Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            s95Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            s95Var.setTranslationY(0.0f);
        } else {
            s95Var.setTranslationX(0.0f);
            s95Var.setTranslationY(qm0Var.e * gl.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        db5 db5Var = this.D1;
        if (db5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                fa5 fa5Var = this.P3;
                fa5Var.getClass();
                if (fa5Var.x.get(a87.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long B1 = a87.B1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (B1 > 0) {
                            user = fg7.s1(i3).X1(Long.valueOf(B1));
                            M0 = null;
                        } else {
                            M0 = fg7.s1(i3).M0(Long.valueOf(B1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(ogc.k(user, true), new cdc(gl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new cdc(gl.o()), 0);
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
            String J0 = ve6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            db5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        db5Var.getSubtitleTextView().k(ve6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            db5Var.invalidate();
            db5Var.getSubtitleTextView().setPivotX(0.0f);
            db5Var.getSubtitleTextView().setPivotY(db5Var.getMeasuredHeight() >> 1);
            db5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            gl.S3(db5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        ba5 ba5Var = this.a4;
        if (z) {
            ba5Var.setTranslationX(0.0f);
            ba5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            ba5Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            ba5Var.setTranslationY(0.0f);
        } else {
            ba5Var.setTranslationX(0.0f);
            ba5Var.setTranslationY(qm0Var.e * gl.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        yd2 yd2Var = this.P2;
        w95 w95Var = this.T2;
        if (yd2Var == null) {
            if (ae2.W(this.O2)) {
                w95Var.b(ve6.M0(2131743106, null), z);
                return;
            } else {
                w95Var.b(ve6.M0(2131742985, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(yd2Var.b.title);
        db5 db5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(db5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                db5 db5Var2 = this.D1;
                if (z) {
                    db5Var2.R(chat2.title, true, 180L, null);
                    db5Var.getTitleTextView().setOnClickListener(new v85(this, (byte) 8));
                } else {
                    db5Var2.setTitle(chat2.title);
                }
                if (!ae2.W(this.O2)) {
                    w95Var.b(ve6.M0(2131742950, null), z);
                } else if (d1()) {
                    w95Var.b(this.O2.title, z);
                } else {
                    w95Var.b(ve6.M0(2131743091, null), z);
                }
            } else if (this.O2 == null) {
                db5Var.setTitle(ve6.M0(2131751780, null));
                w95Var.b(ve6.M0(2131751780, null), z);
            }
        } else if (!this.P2.b.title.equals(db5Var.getTitle())) {
            yd2 yd2Var2 = this.P2;
            db5 db5Var3 = this.D1;
            if (z) {
                db5Var3.R(yd2Var2.b.title, true, 180L, null);
                db5Var.getTitleTextView().setOnClickListener(new v85(this, (byte) 7));
            } else {
                db5Var3.setTitle(yd2Var2.b.title);
            }
            w95Var.b(this.P2.b.title, z);
        }
        dra titleTextView = db5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                w95Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                w95Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new gc5(titleTextView));
            TextView textView = w95Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(textView), (Drawable) null);
            TextView nextTextView = w95Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        o8d o8dVar = this.s3;
        float S1 = gl.S1(r5 ? (1.0f - this.n5.e) * gl.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * gl.M(94.0f)) - (gl.M(104.0f) * this.P3.c)) - gl.M(91.0f), -((o8dVar.d() - this.b.getPaddingBottom()) + f + (gl.M(68.0f) * this.l5.e) + gl.M(10.0f)), o8dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - gl.M(250.0f));
        cc6 cc6Var = this.g3;
        if (cc6Var != null) {
            i = cc6Var.getContentHeight();
            cc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f2 = i;
        ed5 ed5Var = this.R1;
        ed5Var.setTranslationY(S1 - f2);
        ed5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        l21 l21Var;
        if (this.E != null) {
            int M = gl.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - gl.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(gl.S1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + gl.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            h31 h31Var = h31.x;
            if (h31Var == null || (l21Var = h31Var.e) == null || l21Var.getParent() == null || l21Var.getParent().getParent() != this.E) {
                return;
            }
            l21Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * gl.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float S1 = gl.S1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(S1);
        imageView.setScaleY(gl.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float S12 = gl.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(gl.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        ld5 ld5Var = this.K4;
        if (ld5Var != null) {
            ld5Var.a.setRoundCorners(gl.M(8.0f));
            ld5 ld5Var2 = this.K4;
            ld5Var2.h = false;
            ld5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        af5 af5Var = this.I4;
        if (af5Var != null && !this.M4 && af5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        af5 af5Var2 = this.I4;
        if (af5Var2 != null) {
            af5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        pc5 pc5Var = this.L4;
        if (pc5Var != null) {
            pc5Var.getAvatarImageView().setAlpha(1.0f);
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

    @Override // yx0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = ctb.Bh;
            iArr[0] = ctb.w0(null, i2, false);
            iArr[1] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.Ch, false), ctb.w0(null, ctb.qh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.bh, false), ctb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = ctb.w0(null, ctb.Ah, false);
            iArr[1] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.ph, false), ctb.w0(null, ctb.qh, false));
            iArr[2] = ctb.w0(null, ctb.oh, false);
        } else if (i == 1) {
            iArr[0] = ctb.w0(null, ctb.xh, false);
            iArr[1] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.sh, false), ctb.w0(null, ctb.th, false));
            iArr[2] = ctb.w0(null, ctb.rh, false);
        } else if (c1(i)) {
            iArr[0] = ctb.w0(null, ctb.bi, false);
            iArr[1] = ctb.w0(null, ctb.ci, false);
            iArr[2] = ctb.w0(null, ctb.di, false);
        } else {
            int i3 = ctb.Bh;
            iArr[0] = ctb.w0(null, i3, false);
            iArr[1] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.Dh, false), ctb.w0(null, ctb.Eh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.bh, false), ctb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = yn2.f(0.5f, ctb.w0(null, ctb.Zh, false), ctb.w0(null, ctb.bi, false));
        } else if (i == 1) {
            iArr[3] = yn2.f(0.75f, ctb.w0(null, ctb.sh, false), yn2.f(0.5f, ctb.w0(null, ctb.wh, false), ctb.w0(null, ctb.yh, false)));
        } else {
            iArr[3] = yn2.f(0.5f, ctb.w0(null, ctb.Ah, false), ctb.w0(null, ctb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(zd2 zd2Var) {
        zd2 zd2Var2;
        if (zd2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            fa5 fa5Var = this.P3;
            if (fa5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            sb5 sb5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    sb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (zd2Var == null) {
                    if (sb5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = sb5Var.getViewTreeObserver();
                        hb5 hb5Var = new hb5(this, b);
                        this.e4 = hb5Var;
                        viewTreeObserver.addOnPreDrawListener(hb5Var);
                        return;
                    }
                    sb5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = sb5Var.getViewTreeObserver();
                    hb5 hb5Var2 = new hb5(this, objArr == true ? 1 : 0);
                    this.e4 = hb5Var2;
                    viewTreeObserver2.addOnPreDrawListener(hb5Var2);
                    return;
                }
                ba5 ba5Var = this.a4;
                if (ba5Var.getVisibility() == 0) {
                    fa5Var.h(zd2Var);
                    gl.W3(ba5Var);
                    return;
                }
                ba5Var.setVisibility(0);
                qc5 qc5Var = this.d4;
                qc5Var.G(ba5Var, false);
                this.h2 = true;
                if (!fa5Var.b) {
                    ArrayList arrayList = qc5Var.e;
                    b86 b86Var = (b86) ba5Var.getLayoutManager();
                    if (b86Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((zd2) arrayList.get(i)).equals(zd2Var)) {
                                b86Var.g1(i, gl.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = sb5Var.getViewTreeObserver();
                z zVar = new z(this, zd2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                sb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            te5 te5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (zd2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    ld5 ld5Var = (ld5) arrayList4.get(i2);
                    rc5 rc5Var = ld5Var.c;
                    if (rc5Var != null) {
                        rc5Var.setRenderer(null);
                        pc5 pc5Var = ld5Var.d;
                        if (pc5Var != null) {
                            pc5Var.setRenderer(null);
                        }
                        rc5 rc5Var2 = ld5Var.e;
                        if (rc5Var2 != null) {
                            rc5Var2.setRenderer(null);
                        }
                        arrayList2.add(ld5Var.x);
                        ld5Var.b(false);
                        ld5Var.animate().alpha(0.0f).setListener(new cb5(this, ld5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                te5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ld5 ld5Var2 = (ld5) arrayList4.get(i3);
                    if (ld5Var2.e != null && ((zd2Var2 = ld5Var2.x) == null || !zd2Var2.equals(zd2Var))) {
                        arrayList2.add(ld5Var2.x);
                        ld5Var2.b(false);
                        pc5 pc5Var2 = ld5Var2.d;
                        if (pc5Var2 != null) {
                            pc5Var2.setRenderer(null);
                        }
                        rc5 rc5Var3 = ld5Var2.c;
                        if (rc5Var3 != null) {
                            rc5Var3.setRenderer(null);
                        }
                        ld5Var2.animate().alpha(0.0f).setListener(new cb5(this, ld5Var2, b));
                    }
                }
                this.B4 = true;
                te5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    gl.d3(new oh4(this, arrayList2, (byte) 20));
                }
            }
            boolean z2 = !fa5Var.b;
            ViewTreeObserver viewTreeObserver4 = sb5Var.getViewTreeObserver();
            up1 up1Var = new up1(this, zd2Var, z2);
            this.e4 = up1Var;
            viewTreeObserver4.addOnPreDrawListener(up1Var);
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
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !ae2.t0(M0)) {
            TLRPC.ChatFull N0 = fg7.s1(i2).N0(U0());
            String K = ae2.K(this.O2, false);
            String p = !TextUtils.isEmpty(K) ? sw6.p(fg7.s1(i2).N2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(p)) {
                j1(null, p, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = fg7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new jj1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                yd2 yd2Var = this.P2;
                exportgroupcallinvite.call = yd2Var.h(yd2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new e95(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            fa5 fa5Var = this.P3;
            if (fa5Var.b) {
                return fa5Var.getUndoView();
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
        yd2 yd2Var = this.P2;
        if (yd2Var == null) {
            yd2 yd2Var2 = sharedInstance.groupCall;
            this.P2 = yd2Var2;
            this.d4.c = yd2Var2;
            this.P3.setGroupCall(yd2Var2);
            yd2Var = this.P2;
            this.c4.c = yd2Var;
        }
        byte b = 0;
        ed5 ed5Var = this.R1;
        if (ed5Var != null) {
            ed5Var.H0(this.j1.a, yd2Var.h(false));
        }
        this.D1.setTitleRightMargin(gl.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        rb5 rb5Var = this.K1;
        if (rb5Var == null || rb5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, ctb.w0(null, ctb.uh, false), 0.3f, false, ve6.M0(2131743008, null), false, true);
        F1(true);
        this.n3.setText(ve6.M0(ae2.W(this.O2) ? 2131743125 : 2131743024, null));
        sb5 sb5Var = this.F1;
        sb5Var.setVisibility(0);
        r7 r7Var = this.Y2;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sb5Var, (Property<sb5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sb5Var, (Property<sb5, Float>) View.TRANSLATION_Y, gl.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(rb5Var, (Property<rb5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rb5Var, (Property<rb5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rb5Var, (Property<rb5, Float>) property, 0.0f);
        dra draVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property, 0.0f);
        dra draVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(draVar2, (Property<dra, Float>) property2, 0.0f), ObjectAnimator.ofFloat(draVar2, (Property<dra, Float>) property3, 0.0f), ObjectAnimator.ofFloat(draVar2, (Property<dra, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(q53.g);
        animatorSet.addListener(new ib5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                hd[] hdVarArr = {new hd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                yd2 yd2Var = this.P2;
                invitetogroupcall.call = yd2Var.h(yd2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new j95(this, j, hdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    gl.e3(new k95(this, hdVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = gl.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - gl.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        yd2 yd2Var = this.P2;
        return yd2Var != null && yd2Var.b.rtmp_stream;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        zd2 zd2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = nr7.v2;
        sb5 sb5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            yd2 yd2Var = this.P2;
            if (yd2Var == null || yd2Var.b.id != l.longValue()) {
                return;
            }
            yd2 yd2Var2 = this.P2;
            if (yd2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !yd2Var2.k())) {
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
                    ae4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                gl.e3(new x85(this, b4), 3000L);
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
            int childCount = sb5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = sb5Var.getChildAt(i5);
                if (childAt instanceof af5) {
                    ((af5) childAt).a(true, false);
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
                        ArrayList arrayList = fg7.s1(k5Var.a).y;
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
                    if (bh3.D(longValue)) {
                        TLRPC.User X1 = fg7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || ogc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !ae2.r0(M0) || M0.verified || i4 != 0) {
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
        if (i == nr7.x2) {
            fa5 fa5Var = this.P3;
            if (fa5Var.b && this.P2 != null) {
                boolean c = fa5Var.c();
                yd2 yd2Var3 = this.P2;
                if (yd2Var3 != null && fa5Var.b && (zd2Var = fa5Var.e) != null && yd2Var3.d.f(a87.B1(zd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    zd2 zd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        zd2 zd2Var3 = (zd2) arrayList2.get(i4);
                        if (this.P2.P.g(a87.B1(zd2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = zd2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && fa5Var.d != a87.B1(groupCallParticipant3.peer)) {
                                zd2Var2 = zd2Var3;
                            }
                        }
                        i4++;
                    }
                    if (zd2Var2 != null) {
                        Q0(zd2Var2);
                    }
                }
            }
            fa5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == nr7.Q4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == nr7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = ij.K(getContext(), ve6.M0(2131742950, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? ae2.W(this.O2) ? ve6.M0(2131743096, null) : ve6.M0(2131742963, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? ae2.W(this.O2) ? ve6.M0(2131743122, null) : ve6.M0(2131743014, null) : m00.k(new StringBuilder(ve6.M0(2131751062, null)), "\n", str));
                K.i(new d95(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == nr7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == nr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long B1 = a87.B1(this.q2);
            yd2 yd2Var4 = this.P2;
            if (yd2Var4 == null || chatFull.id != (-B1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) yd2Var4.d.f(B1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            gl.W3(sb5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(ve6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743150 : 2131743060, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == nr7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == nr7.A2) {
            int childCount2 = sb5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                yc9 H = sb5Var.H(sb5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof af5) {
                        af5 af5Var = (af5) view;
                        if (af5Var.getParticipant() != null) {
                            af5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == nr7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = a87.B1(this.q2);
            if (this.P2 == null || B12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            gl.W3(sb5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(ve6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743151 : 2131743061, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == nr7.j0) {
            y0(true);
            gl.W3(sb5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = fg7.s5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            gl.W3(sb5Var);
            return;
        }
        if (i == nr7.y2) {
            bb5 bb5Var = this.p2;
            if (bb5Var != null) {
                bb5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == nr7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            xb5 xb5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            xb5Var.b(strArr);
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        sg5 sg5Var = this.u3;
        if (sg5Var != null) {
            sg5Var.dismiss();
        }
        this.h2 = true;
        nr7.e().k(nr7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        nr7.f(i).n(this, nr7.M0);
        nr7.f(i2).n(this, nr7.v2);
        nr7.f(i2).n(this, nr7.T);
        nr7.f(i2).n(this, nr7.u1);
        nr7.f(i2).n(this, nr7.A2);
        nr7.f(i2).n(this, nr7.E0);
        nr7.f(i2).n(this, nr7.j0);
        nr7.f(i2).n(this, 2);
        nr7.f(i2).n(this, nr7.y2);
        nr7.f(i2).n(this, nr7.x2);
        nr7.f(i2).n(this, nr7.T3);
        nr7.e().n(this, nr7.Q4);
        nr7.e().n(this, nr7.C2);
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

    public final void e1(LaunchActivity launchActivity, yd2 yd2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final xd2 xd2Var;
        if (view instanceof rc5) {
            Q0(((rc5) view).getParticipant());
            return;
        }
        if (view instanceof af5) {
            v1((af5) view);
            return;
        }
        boolean z2 = view instanceof sc5;
        final byte b = 0;
        final byte b2 = 1;
        ec5 ec5Var = this.E1;
        if (!z2) {
            if (i != ec5Var.x) {
                if (i != ec5Var.y) {
                    if (i == ec5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                yd2 yd2Var2 = this.P2;
                if (yd2Var2 == null || yd2Var2.b == null) {
                    return;
                }
                vgc vgcVar = new vgc(launchActivity, this.a, new c73());
                yd2 yd2Var3 = this.P2;
                vgcVar.o2.addAll(yd2Var3 != null ? (Collection) Collection.-EL.stream(yd2Var3.e).map(new j00((byte) 8)).collect(Collectors.toSet()) : null);
                vgcVar.a1(false, true);
                vgcVar.n2 = new x85(this, (byte) 9);
                vgcVar.a1(false, true);
                vgcVar.p2 = new tf2((Object) this, (Object) yd2Var, (byte) 25);
                vgcVar.show();
                return;
            }
            if (ae2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ae2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = fg7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                yd2 yd2Var4 = this.P2;
                sg5 sg5Var = new sg5(context, i2, chat2, N0, yd2Var4.d, yd2Var4.n);
                this.u3 = sg5Var;
                sg5Var.setOnDismissListener(new d95(this, (byte) 3));
                sg5 sg5Var2 = this.u3;
                sg5Var2.W1 = new o95(this);
                sg5Var2.show();
                return;
            }
            return;
        }
        sc5 sc5Var = (sc5) view;
        if (sc5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", sc5Var.getUser().id);
                if (sc5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - ec5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - ec5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - ec5Var.f;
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
                    if (!z || (xd2Var = (xd2) this.P2.k.get(l)) == null) {
                    }
                    ix5 I = ix5.I(this.c, this.H0, sc5Var);
                    I.l(R.drawable.msg_endcall, ve6.M0(2131749206, null), new Runnable(this) { // from class: h95
                        public final /* synthetic */ jc5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            xd2 xd2Var2 = xd2Var;
                            final jc5 jc5Var = this.b;
                            final byte b5 = 1;
                            jc5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = xd2Var2.a;
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: i95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            jc5 jc5Var2 = jc5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    yd2 yd2Var5 = jc5Var.P2;
                                    if (yd2Var5 != null) {
                                        xd2Var2.b = false;
                                        yd2Var5.k.put(l2, xd2Var2);
                                        jc5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = xd2Var2.a;
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: i95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            jc5 jc5Var2 = jc5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(xd2Var2.a));
                                    fg7.s1(jc5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    yd2 yd2Var6 = jc5Var.P2;
                                    if (yd2Var6 != null) {
                                        yd2Var6.j.remove(l2);
                                        jc5Var.P2.n.remove(l2);
                                        jc5Var.P2.k.remove(l2);
                                        jc5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xd2Var.a());
                    I.b(R.drawable.msg_remove, ve6.M0(2131749217, null), new Runnable(this) { // from class: h95
                        public final /* synthetic */ jc5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            xd2 xd2Var2 = xd2Var;
                            final jc5 jc5Var = this.b;
                            final byte b5 = 1;
                            jc5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = xd2Var2.a;
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: i95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            jc5 jc5Var2 = jc5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    yd2 yd2Var5 = jc5Var.P2;
                                    if (yd2Var5 != null) {
                                        xd2Var2.b = false;
                                        yd2Var5.k.put(l2, xd2Var2);
                                        jc5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = xd2Var2.a;
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: i95
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            jc5 jc5Var2 = jc5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        jc5Var2.getClass();
                                                        break;
                                                    } else {
                                                        fg7.s1(jc5Var2.a).Y3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(xd2Var2.a));
                                    fg7.s1(jc5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    yd2 yd2Var6 = jc5Var.P2;
                                    if (yd2Var6 != null) {
                                        yd2Var6.j.remove(l2);
                                        jc5Var.P2.n.remove(l2);
                                        jc5Var.P2.k.remove(l2);
                                        jc5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(ctb.c0(gl.M(8.0f), gl.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - ec5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - ec5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // yx0
    public final boolean f0() {
        p5 = true;
        nr7.e().k(nr7.E2, new Object[0]);
        sd5.k(getContext());
        return false;
    }

    public final void f1(yx0 yx0Var, hd hdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof ov1) {
            boolean da = ((ov1) eVar).da();
            this.m2 = true;
            this.n2 = true;
            gl.e3(new kg((Object) yx0Var, (Object) editTextBoldCursor, z, (Object) hdVar, (byte) 19), da ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (yx0Var != null) {
            yx0Var.r0(true);
        } else if (hdVar != null) {
            hdVar.k(true);
        }
        if (z) {
            gl.e3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ld5) arrayList.get(i)).j(false);
        }
        qb5 qb5Var = this.A1;
        f1d f1dVar = qb5Var.w;
        if (f1dVar != null) {
            f1dVar.b(false);
        }
        qb5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        ba5 ba5Var = this.a4;
        if (ba5Var.getVisibility() == 0) {
            this.d4.G(ba5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ld5) arrayList.get(i)).j(true);
        }
        qb5 qb5Var = this.A1;
        f1d f1dVar = qb5Var.w;
        if (f1dVar != null) {
            f1dVar.b(true);
        }
        qb5Var.G = false;
        this.w1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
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
            gl.g(str);
            if (gl.D3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof ov1) {
                z3 = ((ov1) eVar).da();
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
                    str5 = ae2.W(this.O2) ? ve6.a0("VoipChannelInviteText", null, 2131743124, str4) : ve6.a0("VoipGroupInviteText", null, 2131743016, str4);
                }
                kb5 kb5Var = new kb5(this, getContext(), str5, str3, str4, str3);
                this.g2 = kb5Var;
                kb5Var.j2 = new tq3(this);
                kb5Var.setOnDismissListener(new d95(this, (byte) 2));
                gl.e3(new x85(this, (byte) 7), !z3 ? 200L : 0L);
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
        kb5 kb5Var2 = new kb5(this, getContext(), str5, str3, str4, str3);
        this.g2 = kb5Var2;
        kb5Var2.j2 = new tq3(this);
        kb5Var2.setOnDismissListener(new d95(this, (byte) 2));
        gl.e3(new x85(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        yd2 yd2Var = this.P2;
        if (yd2Var == null || yd2Var.b == null) {
            return;
        }
        hd hdVar = new hd(3, null, getContext());
        hdVar.q(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new yqc(this, hdVar, exportgroupcallinvite, (byte) 1));
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ctb.w0(null, ctb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = ctb.Yg;
                r7Var.O(ctb.w0(null, i, false), false);
                r7Var.O(ctb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(ctb.w0(null, ctb.Vg, false));
            }
            int w0 = ctb.w0(null, ctb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, ctb.w0(null, ctb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], ed, java.lang.String, ysb] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, ysb] */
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
            TLObject X1 = j > 0 ? fg7.s1(k5Var.a).X1(Long.valueOf(j)) : fg7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                int i5 = ctb.gh;
                hd hdVar = alertDialog$Builder.a;
                hdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = ctb.Yg;
                aub.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ve6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                bc0 bc0Var = new bc0((ysb) null);
                bc0Var.s(gl.M(12.0f));
                ne0 ne0Var = new ne0(getContext());
                ne0Var.setRoundRadius(gl.M(20.0f));
                frameLayout2.addView(ne0Var, uxe.d(40, 40.0f, (ve6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                bc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    ne0Var.g(user, bc0Var);
                    str = ogc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    ne0Var.g(chat, bc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                of4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((ve6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(ve6.M0(2131743046, null));
                    mm9.q(null, null, 2131743047, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(ve6.M0(2131743065, null));
                    mm9.q(null, null, 2131743066, new Object[]{str}, textView2);
                } else {
                    textView3.setText(ve6.M0(2131742989, null));
                    if (ae2.W(this.O2)) {
                        mm9.q(null, null, 2131743108, new Object[]{str, str5}, textView2);
                    } else {
                        mm9.q(null, null, 2131742990, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = ve6.a0;
                frameLayout2.addView(textView3, uxe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, uxe.d(-2, -2.0f, (ve6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(ve6.M0(2131742955, null), new d54(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(ve6.M0(2131743048, null), new bt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(ve6.M0(2131752562, r12), r12);
                hdVar.j(ctb.w0(r12, ctb.lh, false));
                hdVar.show();
                if (i != 2 || (textView = (TextView) hdVar.c(-1)) == null) {
                    return;
                }
                aub.X(textView, ctb.mh, r12);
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
                this.X1.t0(new ov1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.N0(this.a);
                e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                if ((eVar instanceof ov1) && ((ov1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.t0(new ov1(bundle2));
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
                zq5 zq5Var = this.W3;
                if (zq5Var == null || !zq5Var.g()) {
                    TLRPC.User f = bgc.h(k5Var.a).f();
                    zq5 zq5Var2 = new zq5(0, true, true);
                    this.W3 = zq5Var2;
                    zq5Var2.I = true;
                    zq5Var2.S = true;
                    zq5Var2.H = true;
                    zq5Var2.K = true;
                    zq5Var2.T = true;
                    zq5Var2.a = this.X1.N().getLastFragment();
                    zq5 zq5Var3 = this.W3;
                    ub5 ub5Var = new ub5(this, j);
                    this.X3 = ub5Var;
                    zq5Var3.b = ub5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    zq5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new x85(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = ij.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? ve6.M0(2131743412, null) : ve6.M0(2131751416, null);
                final hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M0;
                hdVar2.U = ve6.M0(j > 0 ? 2131743040 : 2131751419, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (fg7.s1(i7).N0(j2) == null) {
                        fg7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = ctb.Yg;
                aub.X(editText2, i8, null);
                editText2.setHint(j > 0 ? ve6.M0(2131743412, null) : ve6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(ctb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : nr7.d4;
                vh vhVar = new vh(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = vhVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(ctb.w0(null, ctb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, uxe.d(20, 20.0f, ve6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(ve6.a0 ? gl.M(24.0f) : 0, gl.M(8.0f), ve6.a0 ? 0 : gl.M(24.0f), gl.M(8.0f));
                editText2.addTextChangedListener(new wh(i9, numberTextView));
                gl.U3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final kf kfVar = new kf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(ve6.M0(2131745666, null), kfVar);
                alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                hdVar2.O = new ve(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, uxe.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                gl.F3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: lf
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            hd hdVar3 = hdVar2;
                            if (hdVar3.isShowing()) {
                                kfVar.r(hdVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                hdVar2.j(ctb.w0(null, ctb.lh, false));
                hdVar2.show();
                hdVar2.o(ctb.w0(null, i8, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, ae2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = ij.a;
            if (bh3.D(j)) {
                TLRPC.User X12 = fg7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = fg7.s1(i10).M0(Long.valueOf(-j)).title;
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
            String M02 = ve6.M0(i3, r15);
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.S = M02;
            LinearLayout i11 = mm9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = ctb.Yg;
            aub.X(editText3, i12, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(ve6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743057;
            }
            editText3.setHint(ve6.M0(i4, str4));
            editText3.setBackground(ctb.T(context2));
            editText3.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                aub.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(ve6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(ve6.M0(2131748778, null));
                editText.setBackground(ctb.T(context2));
                editText.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            } else {
                editText = null;
            }
            gl.F3(editText3);
            i11.addView(editText3, uxe.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, uxe.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(i11);
            EditText editText4 = editText;
            ef efVar = new ef(editText3, j, i10, editText4);
            alertDialog$Builder3.j(ve6.M0(2131745666, null), efVar);
            alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
            byte b3 = 0;
            hdVar3.O = new ff(editText3, editText4, b3);
            hdVar3.j(ctb.w0(null, ctb.lh, false));
            hdVar3.show();
            hdVar3.o(ctb.w0(null, i12, false));
            gf gfVar = new gf(hdVar3, efVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(gfVar);
            } else {
                editText3.setOnEditorActionListener(gfVar);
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
    public final void n1(boolean z, af5 af5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        ld5 ld5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        ld5 ld5Var2;
        ld5 ld5Var3;
        float paddingLeft = this.b.getPaddingLeft() + gl.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + gl.M(14.0f);
        boolean z3 = this.M4;
        ha5 ha5Var = this.h1;
        sb5 sb5Var = this.F1;
        if (z3) {
            f2 = (sb5Var.getX() + (af5Var.getX() + af5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (sb5Var.getY() + (af5Var.getY() + af5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = af5Var.getAvatarImageView().getMeasuredHeight() / sb5Var.getMeasuredWidth();
            i = (int) ((af5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (ha5Var.E0.k(ha5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            rc5 rc5Var = this.J4;
            fa5 fa5Var = this.P3;
            if (rc5Var == null || !z2) {
                pc5 pc5Var = this.L4;
                if (pc5Var != null) {
                    ld5 ld5Var4 = this.K4;
                    ba5 ba5Var = this.a4;
                    if (ld5Var4 == null) {
                        float x = (fa5Var.getX() + (ba5Var.getX() + (this.L4.getX() + pc5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (fa5Var.getY() + (ba5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / sb5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (ld5Var = this.K4) != null) {
                            ld5Var.invalidate();
                            fa5Var.invalidate();
                            ld5 ld5Var5 = this.K4;
                            ld5Var5.h = false;
                            ld5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (fa5Var.getX() + (ba5Var.getX() + pc5Var.getX())) - paddingLeft;
                        f = (fa5Var.getY() + (ba5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    ld5Var.invalidate();
                    fa5Var.invalidate();
                    ld5 ld5Var52 = this.K4;
                    ld5Var52.h = false;
                    ld5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (sb5Var.getX() + rc5Var.getX()) - paddingLeft;
                f = ((sb5Var.getY() + this.J4.getY()) + gl.M(2.0f)) - paddingTop;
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
        ga5 ga5Var = this.p4;
        if (z) {
            ja5 ja5Var = this.o4;
            ja5Var.setScaleX(f7);
            ja5Var.setScaleY(f7);
            ja5Var.setTranslationX(f2);
            ja5Var.setTranslationY(f6);
            ga5Var.setAlpha(0.0f);
        }
        ha5Var.N(i2, i2);
        if (this.V3) {
            la5 la5Var = this.Q3;
            if (z) {
                la5Var.setAlpha(0.0f);
            }
            yo8.s(la5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        yo8.s(ga5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (ld5Var3 = this.K4) != null) {
            ld5Var3.h = false;
            ld5Var3.j(true);
            if (ha5Var.E0.k(ha5Var.getCurrentItem()) != 0) {
                hd5 hd5Var = this.K4.a;
                hd5Var.F = false;
                c = 0;
                hd5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a95
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jc5 jc5Var = jc5.this;
                        jc5Var.S3 = floatValue;
                        jc5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        ja5 ja5Var2 = jc5Var.o4;
                        ja5Var2.setScaleX(f8);
                        ja5Var2.setScaleY(f8);
                        ja5Var2.setTranslationX((1.0f - jc5Var.S3) * f2);
                        ja5Var2.setTranslationY((1.0f - jc5Var.S3) * f6);
                        if (!jc5Var.V3) {
                            jc5Var.H4.setAlpha((int) (jc5Var.S3 * 100.0f));
                        }
                        ld5 ld5Var6 = jc5Var.K4;
                        if (ld5Var6 != null) {
                            ld5Var6.a.setRoundCorners((1.0f - jc5Var.S3) * gl.M(8.0f));
                        }
                        ja5Var2.invalidate();
                        jc5Var.b.invalidate();
                        ha5 ha5Var2 = jc5Var.h1;
                        int i3 = (int) ((1.0f - jc5Var.S3) * i2);
                        ha5Var2.N(i3, i3);
                    }
                });
                this.O4 = nr7.f(this.j1.a).p(new int[]{nr7.b0, nr7.Y1, nr7.C}, this.O4, true);
                ld5Var2 = this.J4 != null ? this.K4 : null;
                if (ld5Var2 != null) {
                    ld5Var2.f = true;
                }
                ofFloat.addListener(new pw((Object) this, (Object) ld5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    hd5 hd5Var2 = this.K4.a;
                    if (hd5Var2.F) {
                        hd5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a95
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5 jc5Var = jc5.this;
                jc5Var.S3 = floatValue;
                jc5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                ja5 ja5Var2 = jc5Var.o4;
                ja5Var2.setScaleX(f8);
                ja5Var2.setScaleY(f8);
                ja5Var2.setTranslationX((1.0f - jc5Var.S3) * f2);
                ja5Var2.setTranslationY((1.0f - jc5Var.S3) * f6);
                if (!jc5Var.V3) {
                    jc5Var.H4.setAlpha((int) (jc5Var.S3 * 100.0f));
                }
                ld5 ld5Var6 = jc5Var.K4;
                if (ld5Var6 != null) {
                    ld5Var6.a.setRoundCorners((1.0f - jc5Var.S3) * gl.M(8.0f));
                }
                ja5Var2.invalidate();
                jc5Var.b.invalidate();
                ha5 ha5Var2 = jc5Var.h1;
                int i3 = (int) ((1.0f - jc5Var.S3) * i2);
                ha5Var2.N(i3, i3);
            }
        });
        this.O4 = nr7.f(this.j1.a).p(new int[]{nr7.b0, nr7.Y1, nr7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (ld5Var2 != null) {
        }
        ofFloat.addListener(new pw((Object) this, (Object) ld5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(q53.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        yd2 yd2Var = this.P2;
        if (yd2Var == null || yd2Var.b == null || (h = yd2Var.h(yd2Var.a)) == null) {
            return;
        }
        yd2 yd2Var2 = this.P2;
        long j = yd2Var2.b.id;
        TLRPC.Peer peer = yd2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? bh3.n(peer) : bgc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        sb5 sb5Var = this.F1;
        if (sb5Var.getVisibility() == 0) {
            gl.W3(sb5Var);
        }
        ba5 ba5Var = this.a4;
        if (ba5Var.getVisibility() == 0) {
            gl.W3(ba5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ld5) arrayList.get(i)).j(true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        bb5 bb5Var = this.p2;
        if (bb5Var != null) {
            bb5Var.a(false, false);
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
            ((ld5) arrayList.get(i)).j(true);
        }
        bb5 bb5Var = this.p2;
        if (bb5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        bb5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // yx0, android.app.Dialog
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
        fa5 fa5Var = this.P3;
        float max = Math.max(f, fa5Var == null ? 0.0f : fa5Var.c);
        int i = ctb.ah;
        int w0 = ctb.w0(null, i, false);
        int i2 = ctb.Xg;
        int S0 = gl.S0(f, 1.0f, w0, ctb.w0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = gl.S0(max, 1.0f, ctb.w0(null, i, false), ctb.w0(null, i2, false));
        int S02 = gl.S0(f, 1.0f, ctb.w0(null, ctb.bh, false), ctb.w0(null, ctb.kh, false));
        xb5 xb5Var = this.e2;
        if (xb5Var != null) {
            xb5Var.j = S02;
            sb sbVar = xb5Var.g;
            if (sbVar != null) {
                sbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        sb5 sb5Var = this.F1;
        sb5Var.setGlowColor(S02);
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
        int S03 = gl.S0(f, 1.0f, ctb.w0(null, ctb.uh, false), ctb.w0(null, ctb.vh, false));
        this.p1.a(S03, S03);
        int S04 = gl.S0(f, 1.0f, ctb.w0(null, ctb.ch, false), ctb.w0(null, ctb.fh, false));
        int S05 = gl.S0(f, 1.0f, ctb.w0(null, ctb.dh, false), ctb.w0(null, ctb.ih, false));
        int v0 = ctb.v0(ctb.Fi, this.H0);
        int childCount = sb5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = sb5Var.getChildAt(i4);
            if (childAt instanceof ue5) {
                ue5 ue5Var = (ue5) childAt;
                if (b1()) {
                    ue5Var.a(v0, v0);
                } else {
                    ue5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof af5;
                db5 db5Var = this.D1;
                if (z) {
                    ((af5) childAt).f(db5Var.getTag() != null ? ctb.ih : ctb.dh, S05);
                } else if (childAt instanceof sc5) {
                    ((sc5) childAt).a(db5Var.getTag() != null ? ctb.ih : ctb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        sb5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        yd2 yd2Var = this.P2;
        togglegroupcallsettings.call = yd2Var.h(yd2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        aq3 aq3Var = Utilities.d;
        Objects.requireNonNull(aq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(aq3Var, b), new g95(this, b));
    }

    public final void r1(float f) {
        sb5 sb5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        yc9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        yd2 yd2Var = this.P2;
        if (yd2Var == null || (sb5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(a87.B1(this.q2))) == null) {
            return;
        }
        fa5 fa5Var = this.P3;
        if (fa5Var.b) {
            int i = 0;
            while (true) {
                ba5 ba5Var = this.a4;
                if (i >= ba5Var.getChildCount()) {
                    break;
                }
                pc5 pc5Var = (pc5) ba5Var.getChildAt(i);
                if (a87.B1(pc5Var.getParticipant().peer) == a87.B1(groupCallParticipant.peer)) {
                    pc5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = sb5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof af5) {
                    ((af5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        fa5Var.i(groupCallParticipant, f * 15.0f);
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

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - gl.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        fa5 fa5Var = this.P3;
        z95 z95Var = this.U2;
        w95 w95Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - gl.M(14.0f))));
            i = (int) (gl.M(gl.P1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = pp1.v(min, 0.1f, 1.2f, 1.0f);
            w95Var.setScaleX(Math.max(0.9f, v));
            w95Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            w95Var.setAlpha((1.0f - fa5Var.c) * Math.max(0.0f, f3));
            z95Var.setScaleX(Math.max(0.9f, v));
            z95Var.setScaleY(Math.max(0.9f, v));
            z95Var.setAlpha((1.0f - fa5Var.c) * Math.max(0.0f, f3));
        } else {
            w95Var.setScaleX(1.0f);
            w95Var.setScaleY(1.0f);
            w95Var.setAlpha(1.0f - fa5Var.c);
            z95Var.setScaleX(1.0f);
            z95Var.setScaleY(1.0f);
            z95Var.setAlpha(1.0f - fa5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        ya5 ya5Var = this.G1;
        if (ya5Var != null) {
            ya5Var.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            s95 s95Var = this.k1;
            s95Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            s95Var.invalidate();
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

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (ae2.w(2, r35.O2) != false) goto L183;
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
        af5 af5Var;
        hc5 hc5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        jq5 m;
        jq5 m2;
        boolean z2;
        ub5 ub5Var;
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
            nb5 nb5Var = this.Q4;
            if (nb5Var != null) {
                nb5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof rc5) {
                rc5 rc5Var = (rc5) view;
                if (rc5Var.getParticipant() != this.P2.z) {
                    af5Var = new af5(rc5Var.getContext());
                    af5Var.e(this.j1, rc5Var.getParticipant().a, this.P2, a87.B1(this.q2), null, false);
                    tl tlVar = af5Var.s;
                    if (tlVar != null) {
                        tlVar.f();
                    }
                    this.M4 = false;
                    this.J4 = rc5Var;
                    this.K4 = rc5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(af5Var, uxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (af5Var != null) {
                        boolean z4 = (q5 || r5 || gl.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = af5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new dq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new y85(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            mb5 mb5Var = new mb5(getContext(), linearLayout, linearLayout2);
                            mb5Var.setMinimumWidth(gl.M(240.0f));
                            mb5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = gl.S0(this.J3, 1.0f, ctb.w0(null, ctb.bh, false), ctb.w0(null, ctb.kh, false));
                            if (linearLayout2 == null || af5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                hc5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                mb5Var.addView(linearLayout2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                hc5Var = new hc5(this, getContext(), participant);
                                linearLayout2.addView(hc5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(gl.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            mb5Var.addView(linearLayout, uxe.k(0.0f, hc5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            xc xcVar = new xc(getContext(), mb5Var);
                            xcVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(xcVar, uxe.c(-2.0f, -2));
                            long B1 = a87.B1(participant.peer);
                            hc5 hc5Var2 = hc5Var;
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
                            } else if (ae2.T(this.O2)) {
                                fg7 s1 = fg7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                gl6 gl6Var = (gl6) s1.q1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = gl6Var == null ? null : (TLRPC.ChannelParticipant) gl6Var.f(j2);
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
                                TLRPC.ChatFull N0 = fg7.s1(k5Var.a).N0(U0());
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
                            if (af5Var.c()) {
                                if (b1() && af5Var.L) {
                                    str = null;
                                    m00.s(null, 2131743038, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(ve6.M0(af5Var.b.getImageReceiver().E() ? 2131743149 : 2131742886, str));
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
                                    arrayList.add(ve6.M0(i4, str3));
                                } else {
                                    arrayList.add(ve6.M0(TextUtils.isEmpty(str4) ? 2131743150 : 2131743060, null));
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
                                arrayList.add(ve6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        m00.t(null, 2131742962, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    m00.t(null, 2131743003, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(ve6.M0(2131743044, null));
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
                                    if (j3 != 0 && !ae2.m0(this.a, j3)) {
                                        m00.s(null, 2131742997, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            yd2 yd2Var = this.P2;
                                            if (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator) {
                                                m00.s(null, 2131742955, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                m00.s(null, 2131742995, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    m00.t(null, 2131742962, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    m00.t(null, 2131743002, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !ae2.m0(this.a, j4)) {
                                        m00.t(null, 2131742997, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                m00.t(null, 2131742996, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = ctb.Yg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(ctb.w0(null, i8, false), ctb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = ctb.mh;
                                    a8Var.d(ctb.w0(null, i9, false), ctb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(ctb.w0(r52, ctb.Vg, z3));
                                a8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new hf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            xcVar.addView(mb5Var, uxe.x(-2, -2, 51));
                            sb5 sb5Var = this.F1;
                            sb5Var.G0();
                            this.N1.X = false;
                            this.I4 = af5Var;
                            af5Var.setAboutVisible(true);
                            this.b.invalidate();
                            sb5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (B1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = fg7.s1(i10).X1(Long.valueOf(B1));
                                m = jq5.m(i11, 0, X1);
                                m2 = jq5.m(i11, 1, X1);
                                j = B1;
                                if (fg7.s1(this.a).Y1(j) == null) {
                                    fg7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = B1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = fg7.s1(i12).M0(Long.valueOf(-j));
                                m = jq5.m(i13, 0, M0);
                                m2 = jq5.m(i13, 1, M0);
                            }
                            ld5 ld5Var = this.K4;
                            boolean z7 = ld5Var != null && ld5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    ne0 avatarImageView = this.I4.getAvatarImageView();
                                    ha5 ha5Var = this.h1;
                                    ha5Var.setParentAvatarImage(avatarImageView);
                                    ha5Var.setHasActiveVideo(z7);
                                    ha5Var.M(j, true);
                                    ha5Var.setCreateThumbFromParent(true);
                                    ha5Var.H(null, m, m2, true);
                                    ld5 ld5Var2 = this.K4;
                                    if (ld5Var2 != null) {
                                        ld5Var2.h = true;
                                        ld5Var2.j(true);
                                    }
                                    if (a87.B1(this.q2) == j && this.W3 != null && (ub5Var = this.X3) != null && (fileLocation = ub5Var.c) != null) {
                                        ha5Var.A(ub5Var.d, jq5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, uxe.c(-2.0f, -2));
                                this.V3 = true;
                                la5 la5Var = this.Q3;
                                if (la5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - gl.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -gl.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(yn2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -gl.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / nr7.J2));
                                    la5Var.setBackground(new BitmapDrawable(createBitmap));
                                    la5Var.setAlpha(0.0f);
                                    la5Var.setVisibility(0);
                                    la5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (hc5Var2 != null) {
                                    hc5Var2.invalidate();
                                }
                                n1(z8, af5Var);
                                pc5 pc5Var = this.L4;
                                if (pc5Var != null) {
                                    pc5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            nb5 nb5Var2 = new nb5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = nb5Var2;
                            nb5Var2.e = true;
                            nb5Var2.c = (short) 220;
                            nb5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            pc5 pc5Var2 = this.L4;
                            if (pc5Var2 != null) {
                                boolean z9 = q5;
                                fa5 fa5Var = this.P3;
                                ba5 ba5Var = this.a4;
                                if (z9) {
                                    x = gl.M(32.0f) + (((int) (fa5Var.getX() + (ba5Var.getX() + pc5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (fa5Var.getY() + (ba5Var.getY() + this.L4.getY()))) - gl.M(6.0f);
                                } else {
                                    int x2 = ((int) (fa5Var.getX() + (ba5Var.getX() + pc5Var2.getX()))) - gl.M(14.0f);
                                    y = (int) ((fa5Var.getY() + (ba5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((sb5Var.getX() + sb5Var.getMeasuredWidth()) + gl.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = af5Var.getY() + sb5Var.getY();
                                    measuredHeight = af5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + sb5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) sb5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(sb5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, rn.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof pc5) {
                    pc5 pc5Var3 = (pc5) view;
                    if (pc5Var3.getParticipant() != this.P2.z.a) {
                        af5Var = new af5(pc5Var3.getContext());
                        af5Var.e(this.j1, pc5Var3.getParticipant(), this.P2, a87.B1(this.q2), null, false);
                        tl tlVar2 = af5Var.s;
                        if (tlVar2 != null) {
                            tlVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = pc5Var3;
                        ld5 renderer = pc5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(af5Var, uxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    af5Var = (af5) view;
                    this.M4 = true;
                }
                if (af5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            mj5 mj5Var = new mj5(8, null, getContext(), true);
            this.b2 = mj5Var;
            mj5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, uxe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ae2.W(this.O2);
            mj5 mj5Var2 = this.b2;
            if (W) {
                mj5Var2.setText(ve6.M0(2131743109, null));
            } else {
                mj5Var2.setText(ve6.M0(2131742991, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-gl.m);
        this.b2.c(view);
    }

    public final void x1() {
        yd2 yd2Var = this.P2;
        if (yd2Var == null || yd2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        yd2 yd2Var2 = this.P2;
        togglegroupcallsettings.call = yd2Var2.h(yd2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        aq3 aq3Var = Utilities.d;
        Objects.requireNonNull(aq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(aq3Var, (byte) 0), new g95(this, (byte) 1));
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
    public final void y0(boolean z) {
        sb5 sb5Var;
        ec5 ec5Var;
        fa5 fa5Var;
        sb5 sb5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        sb5 sb5Var3;
        fa5 fa5Var2;
        boolean z3;
        ba5 ba5Var;
        ?? r0;
        ?? r8;
        yd2 yd2Var;
        boolean z4;
        zd2 zd2Var;
        zd2 zd2Var2;
        yc9 H;
        uh4 uh4Var;
        jc5 jc5Var = this;
        ec5 ec5Var2 = jc5Var.E1;
        fa5 fa5Var3 = jc5Var.P3;
        if (fa5Var3 == null || (sb5Var = jc5Var.F1) == null || jc5Var.P2 == null || jc5Var.h2) {
            return;
        }
        if (fa5Var3.b) {
            fa5Var3.setVisibleParticipant(true);
        }
        long B1 = a87.B1(jc5Var.P2.J);
        if (B1 != a87.B1(jc5Var.q2) && jc5Var.P2.d.f(B1) != null) {
            jc5Var.q2 = jc5Var.P2.J;
        }
        int childCount = sb5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = sb5Var.getChildAt(i8);
            yc9 H2 = sb5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = jc5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(jc5Var.P2.f);
        } else if (fa5Var3.b) {
            arrayList3.addAll(jc5Var.P2.f);
            zd2 zd2Var3 = fa5Var3.e;
            if (zd2Var3 != null) {
                arrayList3.remove(zd2Var3);
            }
        }
        if (sb5Var.getItemAnimator() != null && !z) {
            sb5Var.setItemAnimator(null);
        } else if (sb5Var.getItemAnimator() == null && z) {
            sb5Var.setItemAnimator(jc5Var.M1);
        }
        try {
            uh4Var = new uh4((Object) ec5Var2, (byte) 8);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    ec5Var = ec5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                ec5Var = ec5Var2;
                sb5Var2 = sb5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                fa5Var = fa5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            ec5Var = ec5Var2;
            fa5Var = fa5Var3;
            sb5Var2 = sb5Var;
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
                        fa5Var = fa5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        fa5Var = fa5Var3;
                    }
                    try {
                        sb5Var2 = sb5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        jc5Var = this;
                                        ec5Var = ec5Var2;
                                        try {
                                            jc5Var.s1(ec5Var2.L, ec5Var2.x, ec5Var2.d, ec5Var2.e, ec5Var2.f, ec5Var2.h, ec5Var2.n, ec5Var2.r, ec5Var2.s, ec5Var2.w, ec5Var2.H, ec5Var2.I, ec5Var2.J, ec5Var2.K, ec5Var2.y, ec5Var2.E);
                                            ec5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            k28.a(jc5Var.h5, true).b(uh4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            ae4.g(e, z2);
                                            ec5Var.f();
                                            ArrayList arrayList4 = jc5Var.P2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = jc5Var.t2;
                                            arrayList5.clear();
                                            arrayList5.addAll(jc5Var.P2.g);
                                            ArrayList arrayList6 = jc5Var.u2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = jc5Var.v2;
                                            arrayList7.clear();
                                            arrayList7.addAll(jc5Var.P2.j);
                                            ArrayList arrayList8 = jc5Var.w2;
                                            arrayList8.clear();
                                            arrayList8.addAll(jc5Var.P2.m);
                                            ArrayList arrayList9 = jc5Var.x2;
                                            arrayList9.clear();
                                            arrayList9.addAll(jc5Var.P2.l);
                                            ec5 ec5Var3 = ec5Var;
                                            jc5Var.y2 = ec5Var3.G;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                sb5Var3 = sb5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                sb5Var2 = sb5Var3;
                                            }
                                            boolean c = fa5Var.c();
                                            fa5Var2 = fa5Var;
                                            if (fa5Var2.b) {
                                            }
                                            z3 = false;
                                            qc5 qc5Var = jc5Var.d4;
                                            ba5Var = jc5Var.a4;
                                            qc5Var.G(ba5Var, z2);
                                            if (ba5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (sb5Var3.getVisibility() == 0) {
                                            }
                                            r0 = jc5Var.O3;
                                            r0.clear();
                                            r0.addAll(jc5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            yd2Var = jc5Var.P2;
                                            if (yd2Var != null) {
                                            }
                                            yd2 yd2Var2 = jc5Var.P2;
                                            if (yd2Var2 != null) {
                                            }
                                            jc5Var.n5.a(z4, z);
                                            if (z4 == jc5Var.u4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        jc5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        ec5Var = ec5Var2;
                                        ae4.g(e, z2);
                                        ec5Var.f();
                                        ArrayList arrayList42 = jc5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = jc5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(jc5Var.P2.g);
                                        ArrayList arrayList62 = jc5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = jc5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(jc5Var.P2.j);
                                        ArrayList arrayList82 = jc5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(jc5Var.P2.m);
                                        ArrayList arrayList92 = jc5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(jc5Var.P2.l);
                                        ec5 ec5Var32 = ec5Var;
                                        jc5Var.y2 = ec5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            sb5Var3 = sb5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            sb5Var2 = sb5Var3;
                                        }
                                        boolean c2 = fa5Var.c();
                                        fa5Var2 = fa5Var;
                                        if (fa5Var2.b) {
                                        }
                                        z3 = false;
                                        qc5 qc5Var2 = jc5Var.d4;
                                        ba5Var = jc5Var.a4;
                                        qc5Var2.G(ba5Var, z2);
                                        if (ba5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (sb5Var3.getVisibility() == 0) {
                                        }
                                        r0 = jc5Var.O3;
                                        r0.clear();
                                        r0.addAll(jc5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        yd2Var = jc5Var.P2;
                                        if (yd2Var != null) {
                                        }
                                        yd2 yd2Var22 = jc5Var.P2;
                                        if (yd2Var22 != null) {
                                        }
                                        jc5Var.n5.a(z4, z);
                                        if (z4 == jc5Var.u4) {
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
                            ec5Var = ec5Var2;
                            ae4.g(e, z2);
                            ec5Var.f();
                            ArrayList arrayList422 = jc5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = jc5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(jc5Var.P2.g);
                            ArrayList arrayList622 = jc5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = jc5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(jc5Var.P2.j);
                            ArrayList arrayList822 = jc5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(jc5Var.P2.m);
                            ArrayList arrayList922 = jc5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(jc5Var.P2.l);
                            ec5 ec5Var322 = ec5Var;
                            jc5Var.y2 = ec5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                sb5Var3 = sb5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                sb5Var2 = sb5Var3;
                            }
                            boolean c22 = fa5Var.c();
                            fa5Var2 = fa5Var;
                            if (fa5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                qc5 qc5Var22 = jc5Var.d4;
                                ba5Var = jc5Var.a4;
                                qc5Var22.G(ba5Var, z2);
                                if (ba5Var.getVisibility() == 0) {
                                }
                                if (r5) {
                                }
                                if (sb5Var3.getVisibility() == 0) {
                                }
                                r0 = jc5Var.O3;
                                r0.clear();
                                r0.addAll(jc5Var.N3);
                                while (r8 < r0.size()) {
                                }
                                yd2Var = jc5Var.P2;
                                if (yd2Var != null) {
                                }
                                yd2 yd2Var222 = jc5Var.P2;
                                if (yd2Var222 != null) {
                                }
                                jc5Var.n5.a(z4, z);
                                if (z4 == jc5Var.u4) {
                                }
                            }
                            z3 = false;
                            qc5 qc5Var222 = jc5Var.d4;
                            ba5Var = jc5Var.a4;
                            qc5Var222.G(ba5Var, z2);
                            if (ba5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (sb5Var3.getVisibility() == 0) {
                            }
                            r0 = jc5Var.O3;
                            r0.clear();
                            r0.addAll(jc5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            yd2Var = jc5Var.P2;
                            if (yd2Var != null) {
                            }
                            yd2 yd2Var2222 = jc5Var.P2;
                            if (yd2Var2222 != null) {
                            }
                            jc5Var.n5.a(z4, z);
                            if (z4 == jc5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        sb5Var2 = sb5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        ec5Var = ec5Var2;
                        ae4.g(e, z2);
                        ec5Var.f();
                        ArrayList arrayList4222 = jc5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = jc5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(jc5Var.P2.g);
                        ArrayList arrayList6222 = jc5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = jc5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(jc5Var.P2.j);
                        ArrayList arrayList8222 = jc5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(jc5Var.P2.m);
                        ArrayList arrayList9222 = jc5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(jc5Var.P2.l);
                        ec5 ec5Var3222 = ec5Var;
                        jc5Var.y2 = ec5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            sb5Var3 = sb5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            sb5Var2 = sb5Var3;
                        }
                        boolean c222 = fa5Var.c();
                        fa5Var2 = fa5Var;
                        if (fa5Var2.b) {
                        }
                        z3 = false;
                        qc5 qc5Var2222 = jc5Var.d4;
                        ba5Var = jc5Var.a4;
                        qc5Var2222.G(ba5Var, z2);
                        if (ba5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (sb5Var3.getVisibility() == 0) {
                        }
                        r0 = jc5Var.O3;
                        r0.clear();
                        r0.addAll(jc5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        yd2Var = jc5Var.P2;
                        if (yd2Var != null) {
                        }
                        yd2 yd2Var22222 = jc5Var.P2;
                        if (yd2Var22222 != null) {
                        }
                        jc5Var.n5.a(z4, z);
                        if (z4 == jc5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    fa5Var = fa5Var3;
                    sb5Var2 = sb5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                ec5Var = ec5Var2;
                arrayList = arrayList3;
                i2 = i7;
                fa5Var = fa5Var3;
                sb5Var2 = sb5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            ec5Var = ec5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            fa5Var = fa5Var3;
            sb5Var2 = sb5Var;
            ae4.g(e, z2);
            ec5Var.f();
            ArrayList arrayList42222 = jc5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = jc5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(jc5Var.P2.g);
            ArrayList arrayList62222 = jc5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = jc5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(jc5Var.P2.j);
            ArrayList arrayList82222 = jc5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(jc5Var.P2.m);
            ArrayList arrayList92222 = jc5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(jc5Var.P2.l);
            ec5 ec5Var32222 = ec5Var;
            jc5Var.y2 = ec5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                sb5Var3 = sb5Var2;
                if (i5 < i4) {
                }
                i5++;
                sb5Var2 = sb5Var3;
            }
            boolean c2222 = fa5Var.c();
            fa5Var2 = fa5Var;
            if (fa5Var2.b) {
            }
            z3 = false;
            qc5 qc5Var22222 = jc5Var.d4;
            ba5Var = jc5Var.a4;
            qc5Var22222.G(ba5Var, z2);
            if (ba5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (sb5Var3.getVisibility() == 0) {
            }
            r0 = jc5Var.O3;
            r0.clear();
            r0.addAll(jc5Var.N3);
            while (r8 < r0.size()) {
            }
            yd2Var = jc5Var.P2;
            if (yd2Var != null) {
            }
            yd2 yd2Var222222 = jc5Var.P2;
            if (yd2Var222222 != null) {
            }
            jc5Var.n5.a(z4, z);
            if (z4 == jc5Var.u4) {
            }
        }
        ArrayList arrayList422222 = jc5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            jc5Var.N1.g1(i2, view.getTop() - sb5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = jc5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(jc5Var.P2.g);
        ArrayList arrayList622222 = jc5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = jc5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(jc5Var.P2.j);
        ArrayList arrayList822222 = jc5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(jc5Var.P2.m);
        ArrayList arrayList922222 = jc5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(jc5Var.P2.l);
        ec5 ec5Var322222 = ec5Var;
        jc5Var.y2 = ec5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            sb5Var3 = sb5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = sb5Var3.getChildAt(i5);
            if (((childAt2 instanceof af5) || (childAt2 instanceof sc5)) && (H = sb5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof af5) {
                    ((af5) childAt2).setDrawDivider(H.b() != ec5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((sc5) childAt2).setDrawDivider(H.b() != ec5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            sb5Var2 = sb5Var3;
        }
        boolean c22222 = fa5Var.c();
        fa5Var2 = fa5Var;
        if (fa5Var2.b && (zd2Var2 = fa5Var2.e) != null && !yd2.E(zd2Var2.a, zd2Var2.b, jc5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                jc5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                jc5Var.Q0((zd2) arrayList2.get(0));
            }
            qc5 qc5Var222222 = jc5Var.d4;
            ba5Var = jc5Var.a4;
            qc5Var222222.G(ba5Var, z2);
            if (ba5Var.getVisibility() == 0) {
                gl.W3(ba5Var);
            }
            if (r5) {
                jc5Var.c4.I(jc5Var.b4, z2);
            }
            if (sb5Var3.getVisibility() == 0) {
                gl.W3(sb5Var3);
            }
            r0 = jc5Var.O3;
            r0.clear();
            r0.addAll(jc5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((ld5) r0.get(r8)).j(z2);
            }
            yd2Var = jc5Var.P2;
            if (yd2Var != null && fa5Var2.b && (zd2Var = fa5Var2.e) != null) {
                yd2Var.d.f(a87.B1(zd2Var.a.peer));
            }
            yd2 yd2Var2222222 = jc5Var.P2;
            z4 = (yd2Var2222222 != null || yd2Var2222222.f.isEmpty()) ? z3 : z2;
            jc5Var.n5.a(z4, z);
            if (z4 == jc5Var.u4) {
                jc5Var.u4 = z4;
                if (r5) {
                    jc5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        qc5 qc5Var2222222 = jc5Var.d4;
        ba5Var = jc5Var.a4;
        qc5Var2222222.G(ba5Var, z2);
        if (ba5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (sb5Var3.getVisibility() == 0) {
        }
        r0 = jc5Var.O3;
        r0.clear();
        r0.addAll(jc5Var.N3);
        while (r8 < r0.size()) {
        }
        yd2Var = jc5Var.P2;
        if (yd2Var != null) {
            yd2Var.d.f(a87.B1(zd2Var.a.peer));
        }
        yd2 yd2Var22222222 = jc5Var.P2;
        if (yd2Var22222222 != null) {
        }
        jc5Var.n5.a(z4, z);
        if (z4 == jc5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        yd2 yd2Var = this.P2;
        qrc qrcVar = this.q1;
        qrc qrcVar2 = this.m1;
        qrc qrcVar3 = this.o1;
        qrc qrcVar4 = this.l1;
        qrc qrcVar5 = this.n1;
        qrc qrcVar6 = this.p1;
        qrc qrcVar7 = this.r1;
        s95 s95Var = this.k1;
        boolean z7 = false;
        if (yd2Var == null || yd2Var.k()) {
            s95Var.c(qrcVar7, this.K2 > 0.1f, z);
            s95Var.c(qrcVar6, this.K2 > 0.1f, z);
            s95Var.c(qrcVar3, this.K2 > 0.1f, z);
            s95Var.c(qrcVar5, false, z);
            s95Var.c(qrcVar4, false, z);
            s95Var.c(qrcVar2, false, z);
            s95Var.c(qrcVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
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
        s95Var.c(qrcVar7, true, z);
        s95Var.c(qrcVar6, true, z);
        s95Var.c(qrcVar5, z4, z);
        s95Var.c(qrcVar4, z7, z);
        s95Var.c(qrcVar3, z3, z);
        s95Var.c(qrcVar2, z5, z);
        s95Var.c(qrcVar, z2, z);
    }

    public final void z0(rc5 rc5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (rc5Var.getRenderer() != null) {
                rc5Var.getRenderer().setPrimaryView(null);
                rc5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (rc5Var.getRenderer() == null) {
            rc5Var.setRenderer(ld5.c(this.N3, this.P3, rc5Var, null, null, rc5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        yd2 yd2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        yd2 yd2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (yd2Var2 == null || yd2Var2.k()) {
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
        TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = ae2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (y || (((!ae2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (ae2.t0(this.O2) || ae2.y(3, this.O2))) || (ae2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ae2.t0(chat)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        yd2 yd2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (yd2Var3 == null || (groupCall2 = yd2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(a87.B1(this.q2));
        yd2 yd2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (yd2Var4 == null || yd2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(vja.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(ve6.M0(vja.E0 ? 2131742924 : 2131742925, null));
        yd2 yd2Var5 = this.P2;
        int i = (yd2Var5 == null || yd2Var5.k() || !DictationAsr.G()) ? 8 : 0;
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i);
        boolean a = yb6.a();
        this.f3.a(a, false);
        a8Var5.setSubtext(ve6.M0(a ? 2131744956 : 2131744957, null));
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
            fc5 fc5Var = this.S2;
            fc5Var.f = z;
            fc5Var.d = 1.0f;
            fc5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            x85 x85Var = this.t3;
            if (z2) {
                if (x85Var == null) {
                    x85 x85Var2 = new x85(this, (byte) 6);
                    this.t3 = x85Var2;
                    gl.e3(x85Var2, 1000L);
                }
                a8Var8.setText(ve6.M0(2131742967, null));
            } else {
                if (x85Var != null) {
                    gl.r(x85Var);
                    this.t3 = null;
                }
                a8Var8.setText(ve6.M0(2131742992, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(ve6.M0(2131743080, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(ve6.M0(2131743078, null), R.drawable.msg_screencast_off, null);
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
                a8Var9.j(ve6.M0(2131743078, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(ve6.M0(2131743078, null));
            } else {
                a8Var9.j(ve6.M0(2131743080, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(ve6.M0(2131743080, null));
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
        r7Var.Q(4, (b1() && ((yd2Var = this.P2) == null || (groupCall = yd2Var.b) == null || !groupCall.creator)) ? false : true);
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
            long B1 = a87.B1(this.q2);
            boolean D = bh3.D(B1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? fg7.s1(i2).X1(Long.valueOf(B1)) : fg7.s1(i2).M0(Long.valueOf(-B1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || ae2.W(chat3) || !d1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != gl.M(96.0f)) {
            layoutParams.rightMargin = gl.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(gl.M(48.0f) << 1);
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

    @Override // z94
    public final void D(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

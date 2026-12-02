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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jc5 extends yx0 implements kr7, VoIPService.StateListener, y94 {
    public static jc5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final pb5 A1;
    public final t69 A2;
    public float A3;
    public boolean A4;
    public final hn B1;
    public boolean B2;
    public ic5 B3;
    public boolean B4;
    public final x95 C1;
    public final rk0 C2;
    public ic5 C3;
    public RenderNode C4;
    public final cb5 D1;
    public final rk0 D2;
    public long D3;
    public float D4;
    public final ec5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final rb5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final xa5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final sa5 H4;
    public final va5 I1;
    public final Matrix I2;
    public int I3;
    public ze5 I4;
    public final era J1;
    public final Paint J2;
    public float J3;
    public qc5 J4;
    public final qb5 K1;
    public float K2;
    public int K3;
    public kd5 K4;
    public final era L1;
    public float L2;
    public boolean L3;
    public oc5 L4;
    public final zb5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final pf4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public yd2 P2;
    public final ea5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ka5 Q3;
    public mb5 Q4;
    public final dd5 R1;
    public final String R2;
    public final ya5 R3;
    public int R4;
    public final int S1;
    public final fc5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final v95 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final y95 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public yq5 W3;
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
    public final aa5 a4;
    public int a5;
    public lj5 b2;
    public final a8 b3;
    public final ub9 b4;
    public int b5;
    public lj5 c2;
    public final a8 c3;
    public final se5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final pc5 d4;
    public int d5;
    public xb5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final zb6 f3;
    public final te1 f4;
    public int f5;
    public jb5 g2;
    public final bc6 g3;
    public boolean g4;
    public int g5;
    public final ga5 h1;
    public boolean h2;
    public final yb6 h3;
    public final ArrayList h4;
    public final nb5 h5;
    public final l95 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final w85 j4;
    public Integer j5;
    public final r95 k1;
    public boolean k2;
    public final a8 k3;
    public final w95 k4;
    public final qm0 k5;
    public final src l1;
    public final RectF l2;
    public final a8 l3;
    public final nn3 l4;
    public final qm0 l5;
    public final src m1;
    public boolean m2;
    public final a8 m3;
    public final w85 m4;
    public final z94 m5;
    public final src n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final qm0 n5;
    public final src o1;
    public float o2;
    public final a8 o3;
    public final ia5 o4;
    public final src p1;
    public ab5 p2;
    public final a8 p3;
    public final fa5 p4;
    public final src q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final src r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final s95 s1;
    public final Paint s2;
    public final p8d s3;
    public final t69 s4;
    public final Paint t1;
    public final ArrayList t2;
    public w85 t3;
    public byte t4;
    public final ra5 u1;
    public final ArrayList u2;
    public rg5 u3;
    public boolean u4;
    public final qa5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final oa5 w1;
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
    public a99 z1;
    public final t69 z2;
    public final ic5[] z3;
    public final ba5 z4;

    public jc5(final LaunchActivity launchActivity, k5 k5Var, yd2 yd2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((atb) null, (Context) launchActivity, true, true);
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
        this.s3 = new p8d(new w85(this, (byte) 4));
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
        this.j4 = new w85(this, b);
        this.k4 = new w95(this);
        this.l4 = new nn3((byte) 13);
        this.m4 = new w85(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new nb5(this);
        q53 q53Var = q53.f;
        this.k5 = new qm0(2, this, q53Var, 350L);
        this.l5 = new qm0(3, this, q53Var, 220L, true);
        this.m5 = new z94(4, this, q53Var, 350L);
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
        jc5Var.x0 = new ha5(jc5Var);
        jc5Var.r = true;
        jc5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            jc5Var.getWindow().setNavigationBarColor(-16777216);
        }
        jc5Var.s = true;
        jc5Var.E0 = -1;
        jc5Var.H4 = new sa5(jc5Var);
        jc5Var.setOnDismissListener(new c95(jc5Var, b));
        jc5Var.o0 = (byte) 75;
        ec5 ec5Var = new ec5(jc5Var, launchActivity);
        jc5Var.E1 = ec5Var;
        ji2 ji2Var = new ji2(true);
        int i2 = etb.hh;
        ji2Var.b(etb.u0(i2));
        ji2Var.d();
        cb5 cb5Var = new cb5(jc5Var, launchActivity, ji2Var);
        jc5Var.D1 = cb5Var;
        cb5Var.setSubtitle("");
        cb5Var.getSubtitleTextView().setVisibility(0);
        cb5Var.u();
        cb5Var.getAdditionalSubtitleTextView().setPadding(gl.M(24.0f), 0, 0, 0);
        gl.R3(1.0f, cb5Var.getAdditionalSubtitleTextView(), jc5Var.i4, false);
        cb5Var.getAdditionalSubtitleTextView().setTextColor(etb.u0(i2));
        int i3 = etb.ch;
        cub.l(cb5Var, 6, i3, null);
        cb5Var.setBackButtonImage(R.drawable.ic_ab_back);
        cb5Var.setOccupyStatusBar(false);
        cb5Var.setAllowOverlayTitle(false);
        int i4 = etb.Yg;
        cub.l(cb5Var, 1, i4, null);
        cub.l(cb5Var, 3, etb.z8, null);
        cub.c(cb5Var, i4);
        cub.l(cb5Var, 6, i3, null);
        cb5Var.setActionBarMenuOnItemClick(new kb5(jc5Var, launchActivity));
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
        VoIPService.audioLevelsCallback = new x85(jc5Var, (byte) 2);
        k5Var.c().b(jc5Var, or7.v2);
        k5Var.c().b(jc5Var, or7.M0);
        k5Var.c().b(jc5Var, or7.T);
        k5Var.c().b(jc5Var, or7.u1);
        k5Var.c().b(jc5Var, or7.A2);
        k5Var.c().b(jc5Var, or7.E0);
        k5Var.c().b(jc5Var, or7.j0);
        k5Var.c().b(jc5Var, 2);
        k5Var.c().b(jc5Var, or7.y2);
        k5Var.c().b(jc5Var, or7.x2);
        k5Var.c().b(jc5Var, or7.T3);
        or7.e().b(jc5Var, or7.Q4);
        or7.e().b(jc5Var, or7.C2);
        jc5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        t69 t69Var = new t69(R.raw.voip_filled, gl.M(46.0f), gl.M(46.0f), true, null);
        jc5Var.z2 = t69Var;
        jc5Var.A2 = new t69(R.raw.hand_2, gl.M(46.0f), gl.M(46.0f), true, null);
        pb5 pb5Var = new pb5(jc5Var, launchActivity);
        jc5Var.A1 = pb5Var;
        jc5Var.b = pb5Var;
        pb5Var.setClipToPadding(false);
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
            era eraVar = new era(launchActivity);
            jc5Var.J1 = eraVar;
            eraVar.setGravity(17);
            eraVar.setTextColor(-1);
            eraVar.setTypeface(gl.o());
            eraVar.setTextSize(18);
            eraVar.k(ue6.L0(2131743074));
            jc5Var.b.addView(eraVar, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            qb5 qb5Var = new qb5(jc5Var, launchActivity);
            jc5Var.K1 = qb5Var;
            qb5Var.setGravity(17);
            qb5Var.setTextColor(-1);
            qb5Var.setTypeface(gl.o());
            qb5Var.setTextSize(60);
            jc5Var.b.addView(qb5Var, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            era eraVar2 = new era(launchActivity);
            jc5Var.L1 = eraVar2;
            eraVar2.setGravity(17);
            eraVar2.setTextColor(-1);
            eraVar2.setTypeface(gl.o());
            eraVar2.setTextSize(18);
            jc5Var.b.addView(eraVar2, vxe.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        rb5 rb5Var = new rb5(jc5Var, launchActivity);
        jc5Var.F1 = rb5Var;
        rb5Var.setClipToPadding(false);
        rb5Var.setClipChildren(false);
        zb5 zb5Var = new zb5(jc5Var);
        jc5Var.M1 = zb5Var;
        zb5Var.o = q53Var;
        zb5Var.d = (short) 350;
        zb5Var.c = (short) 350;
        zb5Var.e = (short) 350;
        zb5Var.C = false;
        rb5Var.setItemAnimator(zb5Var);
        rb5Var.setOnScrollListener(new sb5(jc5Var));
        rb5Var.setVerticalScrollBarEnabled(false);
        jc5Var.getContext();
        pf4 pf4Var = new pf4(q5 ? 6 : 2, rb5Var);
        jc5Var.N1 = pf4Var;
        rb5Var.setLayoutManager(pf4Var);
        l95 l95Var = new l95(jc5Var);
        jc5Var.i1 = l95Var;
        pf4Var.O = l95Var;
        rb5Var.i(new m95(jc5Var));
        pf4Var.W = false;
        jc5Var.b.addView(rb5Var, vxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        rb5Var.setAdapter(ec5Var);
        rb5Var.setTopBottomSelectorRadius(13);
        cub.I(etb.Vg, rb5Var);
        rb5Var.setOnItemClickListener(new iv2((Object) jc5Var, (Object) launchActivity, (Object) yd2Var, (byte) 13));
        rb5Var.setOnItemLongClickListener(new x85(jc5Var, (byte) 3));
        ub9 ub9Var = new ub9(launchActivity);
        jc5Var.b4 = ub9Var;
        jc5Var.b.addView(ub9Var, vxe.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        se5 se5Var = new se5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.c4 = se5Var;
        ub9Var.setAdapter(se5Var);
        r85 r85Var = new r85(6, false);
        ub9Var.setLayoutManager(r85Var);
        r85Var.O = new o95(jc5Var);
        final byte b2 = 1;
        ub9Var.setOnItemClickListener(new ib9(jc5Var) { // from class: v85
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // ib9
            public final void c(int i6, View view) {
                byte b3 = b2;
                jc5 jc5Var2 = this.b;
                switch (b3) {
                    case 0:
                        oc5 oc5Var = (oc5) view;
                        if (oc5Var.getVideoParticipant() != null) {
                            jc5Var2.Q0(oc5Var.getVideoParticipant());
                            break;
                        } else {
                            jc5Var2.Q0(new zd2(oc5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        qc5 qc5Var = (qc5) view;
                        if (qc5Var.getParticipant() != null) {
                            jc5Var2.Q0(qc5Var.getParticipant());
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
        ub9Var.setItemAnimator(new p95(jc5Var));
        ub9Var.setOnScrollListener(new q95(jc5Var));
        se5Var.H(ub9Var, false, false);
        ub9Var.setVisibility(8);
        r95 r95Var = new r95(jc5Var, launchActivity);
        jc5Var.k1 = r95Var;
        int u0 = etb.u0(etb.Ah);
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
        int i6 = etb.zh;
        rk0Var.d.setColor(yn2.o(etb.u0(i6), 38));
        rk0Var2.d.setColor(yn2.o(etb.u0(i6), 76));
        src srcVar = new src(launchActivity, 50.0f);
        jc5Var.o1 = srcVar;
        srcVar.setCheckable(true);
        srcVar.setTextSize(12);
        r95Var.a(srcVar);
        srcVar.setOnClickListener(new u85(jc5Var, (byte) 6));
        src srcVar2 = new src(launchActivity, 50.0f);
        jc5Var.n1 = srcVar2;
        srcVar2.setCheckable(true);
        srcVar2.setTextSize(12);
        srcVar2.d(false, false);
        srcVar2.setCrossOffset(-gl.O(3.5f));
        srcVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, ue6.L0(2131743128), false, false);
        src srcVar3 = new src(launchActivity, 50.0f);
        jc5Var.l1 = srcVar3;
        srcVar3.setCheckable(true);
        srcVar3.setTextSize(12);
        srcVar3.d(false, false);
        w69 w69Var = new w69(launchActivity);
        srcVar3.addView(w69Var, vxe.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        t69 t69Var2 = new t69(R.raw.camera_flip, gl.M(24.0f), gl.M(24.0f), true, null);
        jc5Var.s4 = t69Var2;
        w69Var.setAnimation(t69Var2);
        srcVar3.setOnClickListener(new u85(jc5Var, (byte) 9));
        r95Var.a(srcVar3);
        src srcVar4 = new src(launchActivity, 50.0f);
        jc5Var.m1 = srcVar4;
        srcVar4.setCheckable(true);
        srcVar4.setTextSize(12);
        srcVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        jc5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jc5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        srcVar4.addView(imageView, vxe.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        srcVar4.setOnClickListener(new u85(jc5Var, (byte) 10));
        r95Var.a(srcVar4);
        r95Var.a(srcVar2);
        src srcVar5 = new src(launchActivity, 50.0f);
        jc5Var.p1 = srcVar5;
        srcVar5.setTextSize(12);
        srcVar5.c(R.drawable.calls_decline, -1, etb.u0(etb.uh), 0.3f, false, ue6.L0(2131743003), false, false);
        final byte b3 = 1;
        srcVar5.setOnClickListener(new View.OnClickListener(jc5Var) { // from class: b95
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
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, or7.o1);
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
                                    ab5 ab5Var = new ab5(jc5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jc5Var2.p2 = ab5Var;
                                    ab5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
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
                        ea5 ea5Var = jc5Var2.P3;
                        lv3 lv3Var = ea5Var.i0;
                        if (ea5Var.h0) {
                            gl.r(lv3Var);
                        }
                        gl.e3(lv3Var, 3000L);
                        ea5Var.h0 = true;
                        yd2 yd2Var2 = jc5Var2.P2;
                        if (yd2Var2 != null && !yd2Var2.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new w85(jc5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            jc5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        src srcVar6 = new src(launchActivity, 50.0f);
        jc5Var.q1 = srcVar6;
        srcVar6.setCheckable(true);
        srcVar6.b(true, false);
        srcVar6.setTextSize(12);
        srcVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, ue6.L0(2131742933), false, false);
        s95 s95Var = new s95(jc5Var, launchActivity);
        jc5Var.s1 = s95Var;
        s95Var.setAnimation(t69Var);
        s95Var.setScaleType(ImageView.ScaleType.CENTER);
        src srcVar7 = new src(launchActivity, 50.0f);
        jc5Var.r1 = srcVar7;
        srcVar7.setDrawBackground(false);
        srcVar7.setTextSize(12);
        srcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        srcVar7.addView(s95Var, vxe.e(50, 50, 49));
        r95Var.a(srcVar7);
        srcVar7.setOnClickListener(new u95(jc5Var));
        r95Var.a(srcVar6);
        r95Var.a(srcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        jc5Var.T1 = radialProgressView;
        radialProgressView.setSize(gl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(etb.u0(etb.Fh));
        cb5Var.setAlpha(0.0f);
        cb5Var.getBackButton().setScaleX(0.9f);
        cb5Var.getBackButton().setScaleY(0.9f);
        cb5Var.getBackButton().setTranslationX(-gl.M(14.0f));
        cb5Var.getTitleTextView().setTranslationY(gl.M(23.0f));
        cb5Var.getSubtitleTextView().setTranslationY(gl.M(20.0f));
        cb5Var.getAdditionalSubtitleTextView().setTranslationY(gl.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ue6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new x85(jc5Var, (byte) 5));
        int i7 = etb.Zg;
        cub.Q(r7Var, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var.setOnClickListener(new u85(jc5Var, (byte) 11));
        r7Var.O(etb.u0(i), false);
        r7Var.O(etb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(ue6.L0(2131754803));
        cub.Q(r7Var2, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var2.setOnClickListener(new u85(jc5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, etb.u0(i));
        jc5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(ue6.L0(2131754803));
        cub.Q(r7Var3, etb.e0(etb.u0(i7), 6), null, cub.M(i7));
        r7Var3.setOnClickListener(new u85(jc5Var, b));
        v95 v95Var = new v95(jc5Var, launchActivity, launchActivity);
        jc5Var.T2 = v95Var;
        x95 x95Var = new x95(launchActivity);
        jc5Var.C1 = x95Var;
        x95Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        jc5Var.V2 = paint2;
        paint2.setColor(-12761513);
        y95 y95Var = new y95(jc5Var, jc5Var.getContext());
        jc5Var.U2 = y95Var;
        cub.X(y95Var, i, jc5Var.H0);
        y95Var.setTextSize(1, 11.0f);
        y95Var.setText(ue6.L0(2131743113));
        y95Var.setMaxLines(1);
        y95Var.setGravity(17);
        y95Var.setTypeface(gl.o());
        y95Var.setPadding(gl.M(8.0f), gl.M(0.0f), gl.M(8.0f), gl.M(0.0f));
        if (!jc5Var.d1()) {
            y95Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(jc5Var.getContext());
        jc5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(v95Var, vxe.l(1.0f, 0, -2));
        linearLayout.addView(y95Var, vxe.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        jc5Var.b.addView(x95Var, vxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(linearLayout, vxe.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        jc5Var.b.addView(cb5Var, vxe.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        jc5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, vxe.o(48, 48));
        linearLayout2.addView(r7Var2, vxe.o(48, 48));
        linearLayout2.addView(r7Var, vxe.o(48, 48));
        jc5Var.b.addView(linearLayout2, vxe.e(-2, 48, 53));
        View view = new View(launchActivity);
        jc5Var.V1 = view;
        view.setAlpha(0.0f);
        cub.h(etb.V5, null, view);
        jc5Var.b.addView(view, vxe.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            jc5Var.Y1[i8] = new z95(jc5Var, launchActivity);
            jc5Var.Y1[i8].setAdditionalTranslationY(gl.M(10.0f));
            jc5Var.Y1[i8].setTranslationZ(gl.M(5.0f));
            jc5Var.b.addView(jc5Var.Y1[i8], vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        jc5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(or7.O3));
        jc5Var.X2.h(l5Var, gl.M(48.0f));
        jc5Var.X2.setShowSubmenuByMove(false);
        int i9 = etb.Vg;
        cub.Q(l5Var, etb.Y(etb.u0(i9), 6, 6), null, cub.M(i9));
        r7 r7Var4 = jc5Var.X2;
        a8 d = r7Var4.d(1, 0, null, ue6.L0(2131743040), true, true, r7Var4.n0);
        jc5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = jc5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, ue6.L0(2131742993), true, true, r7Var5.n0);
        jc5Var.m3 = d2;
        d2.n(false, true);
        int i10 = etb.nh;
        d.setCheckColor(i10);
        d.d(etb.u0(i10), etb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(etb.u0(i10), etb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(etb.u0(etb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = jc5Var.X2.f(null, ue6.L0(2131743038), 10, true, R.drawable.msg_voice_speaker);
        jc5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = jc5Var.X2.f(null, ue6.L0(2131742921), 11, true, R.drawable.msg_noise_on);
        jc5Var.d3 = f2;
        f2.setItemHeight(56);
        zb6 zb6Var = new zb6(yb6.a());
        jc5Var.f3 = zb6Var;
        a8 f3 = jc5Var.X2.f(zb6Var, ue6.L0(2131744953), 14, false, 0);
        jc5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(ue6.L0(yb6.a() ? 2131744951 : 2131744952));
        f3.getRightIcon().setBackground(etb.e0(etb.u0(i9), 1));
        int i11 = (ue6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ue6.a0;
        rightIcon.setLayoutParams(vxe.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(yn2.f(0.3f, etb.u0(etb.Xg), -16777216));
        boolean z3 = ue6.a0;
        FrameLayout.LayoutParams d3 = vxe.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = ue6.a0 ? gl.M(60.0f) : 0;
                layoutParams.rightMargin = ue6.a0 ? 0 : gl.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        jc5Var.e3.getRightIcon().setContentDescription(ue6.L0(2131744927));
        jc5Var.e3.getRightIcon().setOnClickListener(new u85(jc5Var, (byte) 1));
        TextView b4 = jc5Var.X2.b(yn2.f(0.3f, etb.u0(etb.Xg), -16777216));
        jc5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = jc5Var.X2.f(jc5Var.S2, ue6.L0(ae2.W(jc5Var.O2) ? 2131743124 : 2131743023), 6, true, R.drawable.msg_edit);
        jc5Var.b3 = f4;
        a8 f5 = jc5Var.X2.f(jc5Var.S2, ue6.L0(2131743024), 7, false, R.drawable.msg_permissions);
        jc5Var.i3 = f5;
        a8 e = jc5Var.X2.e(3, R.drawable.msg_link, ue6.L0(2131742976));
        jc5Var.a3 = e;
        fc5 fc5Var = new fc5();
        jc5Var.S2 = fc5Var;
        a8 e2 = jc5Var.X2.e(9, R.drawable.msg_screencast, ue6.L0(2131743075));
        jc5Var.k3 = e2;
        a8 f6 = jc5Var.X2.f(fc5Var, ue6.L0(2131742987), 5, true, 0);
        jc5Var.j3 = f6;
        fc5Var.g = f6.getImageView();
        a8 e3 = jc5Var.X2.e(12, R.drawable.menu_stream_comments_24, ue6.L0(2131743123));
        jc5Var.o3 = e3;
        a8 e4 = jc5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, ue6.L0(2131743125));
        jc5Var.p3 = e4;
        a8 e5 = jc5Var.X2.e(4, R.drawable.msg_cancel, ue6.L0(jc5Var.b1() ? 2131743018 : ae2.W(jc5Var.O2) ? 2131743120 : 2131743019));
        jc5Var.n3 = e5;
        jc5Var.X2.setPopupItemsSelectorColor(etb.u0(etb.Vg));
        jc5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = etb.Yg;
        e3.d(etb.u0(i13), etb.u0(i13));
        e4.d(etb.u0(i13), etb.u0(i13));
        jc5Var.c3.d(etb.u0(i13), etb.u0(i13));
        jc5Var.d3.d(etb.u0(i13), etb.u0(i13));
        u1(jc5Var.e3, etb.u0(i13));
        int i14 = etb.mh;
        e5.d(etb.u0(i14), etb.u0(i14));
        e.d(etb.u0(i13), etb.u0(i13));
        f4.d(etb.u0(i13), etb.u0(i13));
        f5.d(etb.u0(i13), etb.u0(i13));
        f6.d(etb.u0(i13), etb.u0(i13));
        e2.d(etb.u0(i13), etb.u0(i13));
        if (jc5Var.P2 != null) {
            jc5Var.Y0();
        }
        if (jc5Var.b1()) {
            jc5Var.e2 = new xb5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            jc5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        jc5Var.I1(false);
        jc5Var.D1.getTitleTextView().setOnClickListener(new u85(jc5Var, (byte) 2));
        aa5 aa5Var = new aa5(jc5Var, launchActivity);
        jc5Var.a4 = aa5Var;
        ba5 ba5Var = new ba5(jc5Var);
        jc5Var.z4 = ba5Var;
        final byte b5 = 0;
        aa5Var.setClipToPadding(false);
        ba5Var.C = false;
        ba5Var.o = q53.f;
        ba5Var.d = (short) 350;
        ba5Var.c = (short) 350;
        ba5Var.e = (short) 350;
        aa5Var.setItemAnimator(ba5Var);
        aa5Var.setOnScrollListener(new ca5(jc5Var));
        aa5Var.setClipChildren(false);
        a86 a86Var = new a86();
        a86Var.i1(0);
        aa5Var.setLayoutManager(a86Var);
        pc5 pc5Var = new pc5(yd2Var, jc5Var.a, jc5Var);
        jc5Var.d4 = pc5Var;
        aa5Var.setAdapter(pc5Var);
        pc5Var.F(aa5Var, false);
        aa5Var.setOnItemClickListener(new ib9(jc5Var) { // from class: v85
            public final /* synthetic */ jc5 b;

            {
                this.b = jc5Var;
            }

            @Override // ib9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                jc5 jc5Var2 = this.b;
                switch (b32) {
                    case 0:
                        oc5 oc5Var = (oc5) view4;
                        if (oc5Var.getVideoParticipant() != null) {
                            jc5Var2.Q0(oc5Var.getVideoParticipant());
                            break;
                        } else {
                            jc5Var2.Q0(new zd2(oc5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        qc5 qc5Var = (qc5) view4;
                        if (qc5Var.getParticipant() != null) {
                            jc5Var2.Q0(qc5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        aa5Var.setOnItemLongClickListener(new x85(jc5Var, b5));
        aa5Var.setVisibility(8);
        aa5Var.i(new da5());
        ea5 ea5Var = new ea5(jc5Var, launchActivity, jc5Var.F1, aa5Var, jc5Var.N3, jc5Var.P2, this);
        jc5Var.P3 = ea5Var;
        ea5Var.setClipChildren(false);
        pc5Var.E(jc5Var.N3, ea5Var);
        if (jc5Var.b4 != null) {
            jc5Var.c4.G(jc5Var.N3, ea5Var);
        }
        fa5 fa5Var = new fa5(jc5Var, launchActivity);
        jc5Var.p4 = fa5Var;
        ga5 ga5Var = new ga5(jc5Var, launchActivity, jc5Var.D1, jc5Var.F1, fa5Var);
        jc5Var.h1 = ga5Var;
        ga5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ga5Var.setInvalidateWithParent(true);
        fa5Var.setProfileGalleryView(ga5Var);
        ia5 ia5Var = new ia5(jc5Var, launchActivity);
        jc5Var.o4 = ia5Var;
        ia5Var.setVisibility(8);
        ga5Var.setVisibility(0);
        ga5Var.b(new ja5(jc5Var));
        ka5 ka5Var = new ka5(jc5Var, launchActivity);
        jc5Var.Q3 = ka5Var;
        jc5Var.b.addView(ea5Var);
        ea5Var.addView(aa5Var, vxe.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jc5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        jc5Var.v4 = view4;
        int[] iArr = jc5Var.y4;
        iArr[0] = jc5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, jc5Var.y4);
        jc5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        jc5Var.b.addView(view4, vxe.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        jc5Var.w4 = view5;
        view5.setBackgroundColor(jc5Var.y4[0]);
        jc5Var.b.addView(view5, vxe.e(-1, 0, 83));
        dd5 dd5Var = new dd5(launchActivity);
        jc5Var.R1 = dd5Var;
        dd5Var.setDelegate(new la5(jc5Var));
        dd5Var.setClickCellDelegate(new ma5(jc5Var));
        yd2 yd2Var2 = jc5Var.P2;
        if (yd2Var2 != null) {
            dd5Var.H0(jc5Var.j1.a, yd2Var2.h(false));
        }
        jc5Var.b.addView(dd5Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        bc6 bc6Var = new bc6(launchActivity);
        jc5Var.g3 = bc6Var;
        bc6Var.setOnContentHeightChanged(new w85(jc5Var, (byte) 1));
        jc5Var.b.addView(bc6Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.h3 = new yb6(new na5(jc5Var));
        hn hnVar = new hn(launchActivity, false, true, true);
        jc5Var.B1 = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, q53.h);
        hnVar.setTypeface(gl.o());
        jc5Var.b.addView(jc5Var.k1);
        oa5 oa5Var = new oa5(jc5Var, launchActivity, jc5Var.A1, LaunchActivity.Q(), jc5Var.H0);
        jc5Var.w1 = oa5Var;
        oa5Var.K = true;
        oa5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jc5Var.S1)});
        oa5Var.getEditText().setLinkTextColor(-11683585);
        oa5Var.setHint(ue6.L0(2131743570));
        oa5Var.getEditText().addTextChangedListener(new pa5(jc5Var));
        oa5Var.v();
        qa5 qa5Var = new qa5(jc5Var, launchActivity);
        jc5Var.v1 = qa5Var;
        jc5Var.b.addView(qa5Var, vxe.c(-1.0f, -1));
        ra5 ra5Var = new ra5(launchActivity);
        jc5Var.u1 = ra5Var;
        ra5Var.addView(oa5Var, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        ra5Var.addView(hnVar, vxe.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        hnVar.setTranslationY(-gl.M(20.0f));
        jc5Var.b.addView(ra5Var, vxe.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        jc5Var.y1 = imageView2;
        int i15 = etb.i6;
        cub.R(imageView2, etb.f0(jc5Var.Q(i15), 1, -1), null, cub.M(i15), jc5Var.H0);
        int i16 = etb.f7;
        atb atbVar = jc5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView2, i16, atbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new u85(jc5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        jc5Var.x1 = imageView3;
        cub.R(imageView3, etb.f0(jc5Var.Q(i15), 1, -1), null, cub.M(i15), jc5Var.H0);
        cub.s(imageView3, etb.v6, jc5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new u85(jc5Var, (byte) 4));
        ra5Var.addView(imageView2, vxe.e(48, 48, 85));
        ra5Var.addView(imageView3, vxe.e(48, 48, 85));
        jc5Var.b.addView(ka5Var);
        ia5Var.addView(ga5Var, vxe.c(-1.0f, -1));
        ia5Var.addView(fa5Var, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        jc5Var.b.addView(ia5Var, vxe.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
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
            jc5Var.b.addView(textView, vxe.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            pu7 pu7Var = new pu7(launchActivity);
            pu7Var.setTextColor(-1);
            pu7Var.setSelectorColor(-9598483);
            pu7Var.setTextOffset(gl.M(10.0f));
            pu7Var.setItemCount(5);
            ta5 ta5Var = new ta5(launchActivity);
            ta5Var.setItemCount(5);
            ta5Var.setTextColor(-1);
            ta5Var.setSelectorColor(-9598483);
            ta5Var.setTextOffset(-gl.M(10.0f));
            ua5 ua5Var = new ua5(launchActivity);
            ua5Var.setItemCount(5);
            ua5Var.setTextColor(-1);
            ua5Var.setSelectorColor(-9598483);
            ua5Var.setTextOffset(-gl.M(34.0f));
            va5 va5Var = new va5(launchActivity);
            jc5Var.I1 = va5Var;
            va5Var.setLines(1);
            va5Var.setSingleLine(true);
            va5Var.setEllipsize(TextUtils.TruncateAt.END);
            va5Var.setGravity(17);
            va5Var.setTextColor(-1);
            va5Var.setTypeface(gl.o());
            va5Var.setTextSize(1, 14.0f);
            jc5Var.b.addView(va5Var, vxe.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            va5Var.setOnClickListener(new y85(jc5Var, pu7Var, ta5Var, ua5Var, chat, k5Var, inputPeer2, (byte) 0));
            xa5 xa5Var = new xa5(launchActivity2, pu7Var, ta5Var, ua5Var);
            jc5Var.G1 = xa5Var;
            xa5Var.setWeightSum(1.0f);
            xa5Var.setOrientation(0);
            jc5Var.b.addView(xa5Var, vxe.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            xa5Var.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
            pu7Var.setMinValue(0);
            pu7Var.setMaxValue(365);
            pu7Var.setWrapSelectorWheel(false);
            pu7Var.setFormatter(new an0(currentTimeMillis, calendar, i17, (byte) 1));
            nt ntVar = new nt((Object) this, (Object) pu7Var, (Object) ta5Var, (Object) ua5Var, (byte) 12);
            pu7Var.setOnValueChangedListener(ntVar);
            ta5Var.setMinValue(0);
            ta5Var.setMaxValue(23);
            xa5Var.addView(ta5Var, vxe.l(0.2f, 0, or7.s4));
            ta5Var.setFormatter(new a95((byte) 0));
            ta5Var.setOnValueChangedListener(ntVar);
            ua5Var.setMinValue(0);
            ua5Var.setMaxValue(59);
            ua5Var.setValue(0);
            ua5Var.setFormatter(new a95((byte) 1));
            xa5Var.addView(ua5Var, vxe.l(0.3f, 0, or7.s4));
            ua5Var.setOnValueChangedListener(ntVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            pu7Var.setValue(i18 != i19 ? 1 : 0);
            ua5Var.setValue(i20);
            ta5Var.setValue(i21);
            jc5Var = this;
            ij.g(va5Var, textView, 0L, 604800L, 2, pu7Var, ta5Var, ua5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        ya5 ya5Var = new ya5(jc5Var, (ViewGroup) jc5Var.getWindow().getDecorView(), jc5Var.b);
        jc5Var.R3 = ya5Var;
        ya5Var.E = new za5(jc5Var);
        ga5Var.setPinchToZoomHelper(ya5Var);
        final byte b6 = 0;
        jc5Var.n1.setOnClickListener(new View.OnClickListener(jc5Var) { // from class: b95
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
                            jc5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, or7.o1);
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
                                    ab5 ab5Var = new ab5(jc5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    jc5Var2.p2 = ab5Var;
                                    ab5Var.setBottomPadding(jc5Var2.b.getPaddingBottom());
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
                        ea5 ea5Var2 = jc5Var2.P3;
                        lv3 lv3Var = ea5Var2.i0;
                        if (ea5Var2.h0) {
                            gl.r(lv3Var);
                        }
                        gl.e3(lv3Var, 3000L);
                        ea5Var2.h0 = true;
                        yd2 yd2Var22 = jc5Var2.P2;
                        if (yd2Var22 != null && !yd2Var22.k()) {
                            jc5Var2.z1();
                            jc5.g1(launchActivity3, new w85(jc5Var2, (byte) 5), false, false);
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
        jc5Var.b.addView(new FrameLayout(launchActivity2), vxe.e(-1, or7.d3, 87));
        jc5Var.q1.setOnClickListener(new u85(jc5Var, (byte) 5));
        jc5Var.E0();
        g4f.a(jc5Var.n1);
        g4f.a(jc5Var.o1);
        g4f.a(jc5Var.l1);
        g4f.a(jc5Var.m1);
        g4f.a(jc5Var.r1);
        g4f.a(jc5Var.p1);
        g4f.a(jc5Var.q1);
        ViewGroup viewGroup2 = jc5Var.b;
        x85 x85Var = new x85(jc5Var, (byte) 1);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(viewGroup2, x85Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        jc5 jc5Var;
        TLRPC.GroupCall groupCall;
        yd2 yd2Var;
        if (o5 == null && yv9.Q0 == null) {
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
                    if (yv9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    yv9 yv9Var = new yv9(launchActivity, k5Var, yd2Var, fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c)));
                    yv9.Q0 = yv9Var;
                    yv9Var.show();
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(yd2Var.c));
                yd2Var.b(true);
                jc5Var = new jc5(launchActivity, k5Var, yd2Var, M0, null, z, str);
                o5 = jc5Var;
                launchActivity2 = launchActivity;
            }
            jc5Var.X1 = launchActivity2;
            gl.d3(new nn3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return ue6.M0(2131743138, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ue6.M0(2131743139, null) : ue6.M0(2131743140, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ue6.M0(2131743142, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ue6.M0(2131743137, null) : ue6.a0(null, null, 2131743136, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ue6.M0(2131743134, null) : ue6.M0(2131743135, null) : ue6.M0(2131743133, null);
    }

    public static String W0() {
        return sy3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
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
                hdVar.S = ue6.M0(2131743107, null);
                hdVar.U = ue6.M0(2131743108, null);
            } else if (ae2.W(chat)) {
                hdVar.S = ue6.M0(2131743110, null);
                hdVar.U = ue6.M0(2131743111, null);
            } else {
                hdVar.S = ue6.M0(2131743000, null);
                hdVar.U = ue6.M0(2131743001, null);
            }
            sharedInstance.getAccount();
            vh2[] vh2VarArr = new vh2[1];
            LinearLayout i = nm9.i(context, 1);
            if (!sharedInstance.isConference() || (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator)) {
                vh2 vh2Var = new vh2(context, 1);
                vh2VarArr[0] = vh2Var;
                vh2Var.setBackground(etb.L0(false));
                if (z) {
                    vh2VarArr[0].setTextColor(etb.w0(null, etb.j5, false));
                } else {
                    vh2VarArr[0].setTextColor(etb.w0(null, etb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) vh2VarArr[0].getCheckBoxView();
                    int i2 = etb.ih;
                    int i3 = etb.gh;
                    int i4 = etb.eh;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                vh2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    vh2VarArr[0].e(ue6.M0(2131743109, null), "", false, false, false);
                } else if (ae2.W(chat)) {
                    vh2VarArr[0].e(ue6.M0(2131743112, null), "", false, false, false);
                } else {
                    vh2VarArr[0].e(ue6.M0(2131743002, null), "", false, false, false);
                }
                vh2VarArr[0].setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                i.addView(vh2VarArr[0], vxe.o(-1, -2));
                vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            hdVar.J = etb.gh;
            alertDialog$Builder.j(ue6.M0(2131743003, null), new xn1((Object) yd2Var, (Object) vh2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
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
                hdVar.j(etb.w0(null, etb.lh, false));
            }
            hdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.mh, null);
            }
            hdVar.o(etb.w0(null, etb.Yg, false));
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
                    if (z77.B1(((zd2) arrayList.get(i)).a.peer) == z77.B1(groupCallParticipant.peer)) {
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
        or7.e().k(or7.u2, new Object[0]);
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
        rb5 rb5Var = this.F1;
        int childCount = rb5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rb5Var.getChildAt(i2);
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
        rb5 rb5Var = this.F1;
        int childCount = rb5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(rb5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : rb5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - gl.M(14.0f)));
        float M = f + gl.M(14.0f) + a.getCurrentActionBarHeight();
        cb5 cb5Var = this.D1;
        Object tag = cb5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                cb5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(cb5Var.getTag() != null);
                ViewPropertyAnimator duration = cb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -gl.M(14.0f)).setDuration(300L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                cb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : gl.M(23.0f)).setDuration(300L).setInterpolator(q53Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                era subtitleTextView = cb5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<era, Float>) property, cb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : gl.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(q53Var);
                this.F4.addListener(new eh4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cb5Var.getAdditionalSubtitleTextView(), (Property<era, Float>) property, !z ? 0.0f : gl.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(q53Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(cb5Var, (Property<cb5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<x95, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new hb5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            cb5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(cb5Var.getTag() != null);
            ViewPropertyAnimator duration2 = cb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -gl.M(14.0f)).setDuration(300L);
            q53 q53Var2 = q53.f;
            duration2.setInterpolator(q53Var2).start();
            cb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : gl.M(23.0f)).setDuration(300L).setInterpolator(q53Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            era subtitleTextView2 = cb5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<era, Float>) property3, cb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : gl.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(q53Var2);
            this.F4.addListener(new eh4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(cb5Var.getAdditionalSubtitleTextView(), (Property<era, Float>) property3, !z ? 0.0f : gl.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(q53Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(cb5Var, (Property<cb5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<x95, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new hb5(this, b));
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
        boolean z;
        yd2 yd2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = yb6.a() && (yd2Var = this.P2) != null && !yd2Var.k() && o5 == this;
            yb6 yb6Var = this.h3;
            if (!z2) {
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
                    bc6 bc6Var = this.g3;
                    bc6Var.getClass();
                    ArrayList arrayList = new ArrayList(bc6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ac6 ac6Var = (ac6) obj;
                        bc6Var.a.remove(ac6Var);
                        bc6Var.removeView(ac6Var);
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
            final un3 Y = DictationAsr.Y(oo3.c(context, j));
            boolean y = DictationAsr.y();
            yb6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    sn3[] O = DictationAsr.O();
                    int length = O.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        sn3 sn3Var = O[i3];
                        if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("live captions: ");
            sb.append(Y);
            et2.w(sb, yb6Var3.c ? ", tinylid" : "", "Dictation");
            DictationAsr.l0((sn3) Y.b, false, new tn3() { // from class: vb6
                @Override // tn3
                public final void a(boolean z3) {
                    yb6 yb6Var4 = yb6.this;
                    un3 un3Var = Y;
                    if (yb6Var4.d) {
                        if (!z3) {
                            yb6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new c96(yb6Var4, un3Var, (byte) 4), "LiveCaptions");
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
        t69 t69Var = this.z2;
        if (i == 7) {
            M0 = ue6.M0(2131743032, null);
            K5 = t69Var.K(or7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = ue6.M0(2131742956, null);
                        str2 = ue6.M0(2131742940, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = t69Var.f;
                            K3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? t69Var.K(99) : false;
                        } else if (b2 == 5) {
                            K3 = t69Var.K(404);
                        } else if (b2 == 7) {
                            K3 = t69Var.K(376);
                        } else if (b2 == 6) {
                            K3 = t69Var.K(or7.L3);
                        } else if (b2 == 2) {
                            K4 = t69Var.K(36);
                        } else {
                            K3 = t69Var.K(99);
                        }
                    } else if (i == 1) {
                        M0 = ue6.M0(b1() ? 2131742871 : 2131742870, null);
                        K3 = t69Var.K(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = ue6.M0(2131742930, null);
                        K3 = t69Var.K(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                K2 = b3 == 7 ? t69Var.K(or7.h5) : b3 == 6 ? t69Var.K(or7.w4) : b3 == 1 ? t69Var.K(or7.C2) : t69Var.K(or7.R1);
                            } else if (b3 == 5) {
                                K2 = t69Var.K(404);
                            } else if (b3 == 7) {
                                K2 = t69Var.K(376);
                            } else {
                                if (b3 != 6) {
                                    K = (b3 == 2 || b3 == 4) ? t69Var.K(36) : t69Var.K(99);
                                    if (i != 3) {
                                        M0 = ue6.M0(2131751766, null);
                                    } else {
                                        M0 = ue6.M0(2131742930, null);
                                        str2 = ue6.M0(2131742929, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? rw6.o(M0, " ", str) : M0;
                                    src srcVar = this.r1;
                                    srcVar.setContentDescription(o);
                                    srcVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    s95 s95Var = this.s1;
                                    if (z) {
                                        if (K) {
                                            if (i == 5) {
                                                t69Var.H(376);
                                            } else if (i == 7) {
                                                t69Var.H(or7.C2);
                                            } else if (i == 6) {
                                                t69Var.H(or7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    t69Var.H(376);
                                                } else if (b4 == 7) {
                                                    t69Var.H(or7.O5);
                                                } else if (b4 == 6) {
                                                    t69Var.H(or7.f3);
                                                } else if (b4 == 2) {
                                                    t69Var.H(0);
                                                    i2 = 0;
                                                    s95Var.d();
                                                    s95Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    t69Var.H(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    t69Var.H(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    t69Var.H(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            t69Var.H(or7.w4);
                                                        } else if (b5 == 6) {
                                                            t69Var.H(or7.L3);
                                                        } else if (b5 == 1) {
                                                            t69Var.H(or7.R1);
                                                        } else {
                                                            t69Var.H(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        t69Var.H(376);
                                                    } else if (b5 == 7) {
                                                        t69Var.H(or7.O5);
                                                    } else if (b5 == 6) {
                                                        t69Var.H(or7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        t69Var.H(0);
                                                    } else {
                                                        t69Var.H(69);
                                                    }
                                                }
                                                s95Var.d();
                                                s95Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        s95Var.d();
                                        s95Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        t69Var.I(t69Var.f - 1, false, true);
                                        s95Var.setVisibility(0);
                                    }
                                    srcVar.invalidate();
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
                                                ic5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{etb.w0(null, etb.Zh, false), etb.w0(null, etb.bi, false), etb.w0(null, etb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    ic5 ic5Var3 = ic5VarArr[b7];
                                                    z3 = false;
                                                    ic5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{etb.w0(null, etb.Ah, false), etb.w0(null, etb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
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
                                                ic5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{etb.w0(null, etb.wh, false), etb.w0(null, etb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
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
                                K2 = t69Var.K(or7.L3);
                            }
                            K = K2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            src srcVar2 = this.r1;
                            srcVar2.setContentDescription(o);
                            srcVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            s95 s95Var2 = this.s1;
                            if (z) {
                            }
                            srcVar2.invalidate();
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
                        M0 = ue6.M0(2131742926, null);
                        str2 = ue6.M0(2131742927, null);
                        K3 = t69Var.K(or7.R1);
                    }
                    K = K3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    src srcVar22 = this.r1;
                    srcVar22.setContentDescription(o);
                    srcVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    s95 s95Var22 = this.s1;
                    if (z) {
                    }
                    srcVar22.invalidate();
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
                M0 = ue6.M0(2131742969, null);
                K4 = t69Var.K(377);
                K = K4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                src srcVar222 = this.r1;
                srcVar222.setContentDescription(o);
                srcVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                s95 s95Var222 = this.s1;
                if (z) {
                }
                srcVar222.invalidate();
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
            M0 = ue6.M0(2131742977, null);
            K5 = t69Var.K(or7.O5);
        }
        str = "";
        K = K5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        src srcVar2222 = this.r1;
        srcVar2222.setContentDescription(o);
        srcVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        s95 s95Var2222 = this.s1;
        if (z) {
        }
        srcVar2222.invalidate();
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
            ka5 ka5Var = this.Q3;
            if (ka5Var.getVisibility() == 0 && ka5Var.getAlpha() == 1.0f) {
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
        xa5 xa5Var = this.G1;
        if ((xa5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (xa5Var == null) {
                return;
            }
        }
        if (!z) {
            w95 w95Var = this.k4;
            gl.r(w95Var);
            w95Var.run();
            yd2 yd2Var = this.P2;
            rb5 rb5Var = this.F1;
            if (yd2Var == null || yd2Var.k()) {
                rb5Var.setVisibility(4);
            } else {
                rb5Var.setVisibility(0);
            }
            boolean W = ae2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(ue6.M0(2131743127, null));
            } else {
                a8Var.setText(ue6.M0(2131743034, null));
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
        xa5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        qb5 qb5Var = this.K1;
        qb5Var.setAlpha(f);
        qb5Var.setScaleX(interpolation);
        qb5Var.setScaleY(interpolation);
        va5 va5Var = this.I1;
        va5Var.setScaleX(f3);
        va5Var.setScaleY(f3);
        va5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != xa5Var.getVisibility()) {
            xa5Var.setVisibility(i);
            va5Var.setVisibility(i);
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
        ea5 ea5Var = this.P3;
        if (ea5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((kd5) arrayList2.get(i)).f();
                ea5Var.removeView((View) arrayList2.get(i));
                ((kd5) arrayList2.get(i)).e();
                ((kd5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ea5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ea5Var);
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
        rd5.k(getContext());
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
            or7.e().a(new ib5(j, launchActivity2, k5Var), or7.u2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        ra5 ra5Var = this.u1;
        ra5Var.setAlpha(f);
        qa5 qa5Var = this.v1;
        qa5Var.setAlpha(f);
        if (ra5Var.getVisibility() != i) {
            ra5Var.setVisibility(i);
            qa5Var.setVisibility(i);
            if (i == 8) {
                oa5 oa5Var = this.w1;
                if (oa5Var.isFocused()) {
                    oa5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        src srcVar = this.o1;
        if (srcVar == null || srcVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        r95 r95Var = this.k1;
        if (sharedInstance == null) {
            srcVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, ue6.M0(2131743076, null), false, z);
            boolean z2 = ae2.t0(this.O2) || (ae2.N(this.O2) && ae2.w(3, this.O2));
            kc5 kc5Var = (kc5) r95Var.c.get(srcVar);
            if (kc5Var != null) {
                kc5Var.d.a(z2, z);
                srcVar.setEnabled(z2);
            }
            srcVar.b(true, false);
            return;
        }
        kc5 kc5Var2 = (kc5) r95Var.c.get(srcVar);
        if (kc5Var2 != null) {
            kc5Var2.d.a(true, z);
            srcVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            srcVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, ue6.M0(2131743142, null), false, z);
        } else if (z4) {
            srcVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, ue6.M0(2131742878, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            srcVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, ue6.M0(2131743140, null), false, z);
        } else {
            srcVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, ue6.M0(2131742878, null), false, z);
        }
        srcVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            gl.M3(this.Q1, i);
        }
        src srcVar2 = this.m1;
        if (srcVar2.getVisibility() == 0) {
            srcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            srcVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        a99 a99Var = this.z1;
        if (a99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            a99Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            a99 a99Var2 = this.z1;
            if (a99Var2.O0 || f != 1.0f) {
                return;
            }
            a99Var2.O0 = true;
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
        src srcVar;
        src srcVar2;
        src srcVar3;
        boolean z10;
        yd2 yd2Var = this.P2;
        src srcVar4 = this.p1;
        int i3 = 6;
        if (yd2Var == null || yd2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            srcVar4.c(R.drawable.calls_decline, -1, etb.w0(null, etb.uh, false), 0.3f, false, ue6.M0(2131751998, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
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
                ea5 ea5Var = this.P3;
                int i6 = i5 + ((ea5Var == null && ea5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                src srcVar5 = this.n1;
                if (z5) {
                    srcVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, ue6.M0(2131743128, null), !z11, z);
                    srcVar5.b(true, false);
                }
                src srcVar6 = this.l1;
                if (i2 != 0) {
                    srcVar6.c(0, -1, 0, 1.0f, true, ue6.M0(2131743045, null), false, false);
                    srcVar6.b(true, false);
                }
                src srcVar7 = this.m1;
                if (z8) {
                    srcVar = srcVar6;
                    srcVar2 = srcVar5;
                    srcVar3 = srcVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        gl.M3(this.Q1, i7);
                    }
                    srcVar2 = srcVar5;
                    srcVar = srcVar6;
                    srcVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    srcVar3 = srcVar7;
                    z10 = z;
                    srcVar3.b(T0() != 1, z10);
                }
                src srcVar8 = srcVar3;
                srcVar4.c(R.drawable.calls_decline, -1, etb.w0(null, etb.uh, false), 0.3f, false, ue6.M0(2131743003, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                srcVar2.d(true, z10);
                srcVar.d(true, z10);
                srcVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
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
        ea5 ea5Var2 = this.P3;
        int i62 = i52 + ((ea5Var2 == null && ea5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        src srcVar52 = this.n1;
        if (z5) {
        }
        src srcVar62 = this.l1;
        if (i2 != 0) {
        }
        src srcVar72 = this.m1;
        if (z8) {
        }
        src srcVar82 = srcVar3;
        srcVar4.c(R.drawable.calls_decline, -1, etb.w0(null, etb.uh, false), 0.3f, false, ue6.M0(2131743003, null), false, false);
        if (z9) {
            F1(false);
        }
        srcVar2.d(true, z10);
        srcVar.d(true, z10);
        srcVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        r95 r95Var = this.k1;
        if (z) {
            r95Var.setTranslationX(0.0f);
            r95Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            r95Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            r95Var.setTranslationY(0.0f);
        } else {
            r95Var.setTranslationX(0.0f);
            r95Var.setTranslationY(qm0Var.e * gl.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        cb5 cb5Var = this.D1;
        if (cb5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                ea5 ea5Var = this.P3;
                ea5Var.getClass();
                if (ea5Var.x.get(z77.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long B1 = z77.B1(groupCallParticipant.peer);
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
                                spannableStringBuilder.append(rgc.k(user, true), new edc(gl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new edc(gl.o()), 0);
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
            String J0 = ue6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            cb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        cb5Var.getSubtitleTextView().k(ue6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            cb5Var.invalidate();
            cb5Var.getSubtitleTextView().setPivotX(0.0f);
            cb5Var.getSubtitleTextView().setPivotY(cb5Var.getMeasuredHeight() >> 1);
            cb5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            gl.S3(cb5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        aa5 aa5Var = this.a4;
        if (z) {
            aa5Var.setTranslationX(0.0f);
            aa5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        qm0 qm0Var = this.k5;
        if (z2) {
            aa5Var.setTranslationX(qm0Var.e * gl.M(94.0f));
            aa5Var.setTranslationY(0.0f);
        } else {
            aa5Var.setTranslationX(0.0f);
            aa5Var.setTranslationY(qm0Var.e * gl.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        yd2 yd2Var = this.P2;
        v95 v95Var = this.T2;
        if (yd2Var == null) {
            if (ae2.W(this.O2)) {
                v95Var.b(ue6.M0(2131743101, null), z);
                return;
            } else {
                v95Var.b(ue6.M0(2131742980, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(yd2Var.b.title);
        cb5 cb5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(cb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                cb5 cb5Var2 = this.D1;
                if (z) {
                    cb5Var2.R(chat2.title, true, 180L, null);
                    cb5Var.getTitleTextView().setOnClickListener(new u85(this, (byte) 8));
                } else {
                    cb5Var2.setTitle(chat2.title);
                }
                if (!ae2.W(this.O2)) {
                    v95Var.b(ue6.M0(2131742945, null), z);
                } else if (d1()) {
                    v95Var.b(this.O2.title, z);
                } else {
                    v95Var.b(ue6.M0(2131743086, null), z);
                }
            } else if (this.O2 == null) {
                cb5Var.setTitle(ue6.M0(2131751780, null));
                v95Var.b(ue6.M0(2131751780, null), z);
            }
        } else if (!this.P2.b.title.equals(cb5Var.getTitle())) {
            yd2 yd2Var2 = this.P2;
            cb5 cb5Var3 = this.D1;
            if (z) {
                cb5Var3.R(yd2Var2.b.title, true, 180L, null);
                cb5Var.getTitleTextView().setOnClickListener(new u85(this, (byte) 7));
            } else {
                cb5Var3.setTitle(yd2Var2.b.title);
            }
            v95Var.b(this.P2.b.title, z);
        }
        era titleTextView = cb5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                v95Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                v95Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new gc5(titleTextView));
            TextView textView = v95Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(textView), (Drawable) null);
            TextView nextTextView = v95Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new gc5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        p8d p8dVar = this.s3;
        float S1 = gl.S1(r5 ? (1.0f - this.n5.e) * gl.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * gl.M(94.0f)) - (gl.M(104.0f) * this.P3.c)) - gl.M(91.0f), -((p8dVar.d() - this.b.getPaddingBottom()) + f + (gl.M(68.0f) * this.l5.e) + gl.M(10.0f)), p8dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - gl.M(250.0f));
        bc6 bc6Var = this.g3;
        if (bc6Var != null) {
            i = bc6Var.getContentHeight();
            bc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f2 = i;
        dd5 dd5Var = this.R1;
        dd5Var.setTranslationY(S1 - f2);
        dd5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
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
        kd5 kd5Var = this.K4;
        if (kd5Var != null) {
            kd5Var.a.setRoundCorners(gl.M(8.0f));
            kd5 kd5Var2 = this.K4;
            kd5Var2.h = false;
            kd5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ze5 ze5Var = this.I4;
        if (ze5Var != null && !this.M4 && ze5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ze5 ze5Var2 = this.I4;
        if (ze5Var2 != null) {
            ze5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        oc5 oc5Var = this.L4;
        if (oc5Var != null) {
            oc5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = etb.Bh;
            iArr[0] = etb.w0(null, i2, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.Ch, false), etb.w0(null, etb.qh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = etb.w0(null, etb.Ah, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.ph, false), etb.w0(null, etb.qh, false));
            iArr[2] = etb.w0(null, etb.oh, false);
        } else if (i == 1) {
            iArr[0] = etb.w0(null, etb.xh, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.sh, false), etb.w0(null, etb.th, false));
            iArr[2] = etb.w0(null, etb.rh, false);
        } else if (c1(i)) {
            iArr[0] = etb.w0(null, etb.bi, false);
            iArr[1] = etb.w0(null, etb.ci, false);
            iArr[2] = etb.w0(null, etb.di, false);
        } else {
            int i3 = etb.Bh;
            iArr[0] = etb.w0(null, i3, false);
            iArr[1] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.Dh, false), etb.w0(null, etb.Eh, false));
            iArr[2] = gl.S0(this.J3, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = yn2.f(0.5f, etb.w0(null, etb.Zh, false), etb.w0(null, etb.bi, false));
        } else if (i == 1) {
            iArr[3] = yn2.f(0.75f, etb.w0(null, etb.sh, false), yn2.f(0.5f, etb.w0(null, etb.wh, false), etb.w0(null, etb.yh, false)));
        } else {
            iArr[3] = yn2.f(0.5f, etb.w0(null, etb.Ah, false), etb.w0(null, etb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(zd2 zd2Var) {
        zd2 zd2Var2;
        if (zd2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ea5 ea5Var = this.P3;
            if (ea5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            rb5 rb5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    rb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (zd2Var == null) {
                    if (rb5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = rb5Var.getViewTreeObserver();
                        gb5 gb5Var = new gb5(this, b);
                        this.e4 = gb5Var;
                        viewTreeObserver.addOnPreDrawListener(gb5Var);
                        return;
                    }
                    rb5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = rb5Var.getViewTreeObserver();
                    gb5 gb5Var2 = new gb5(this, objArr == true ? 1 : 0);
                    this.e4 = gb5Var2;
                    viewTreeObserver2.addOnPreDrawListener(gb5Var2);
                    return;
                }
                aa5 aa5Var = this.a4;
                if (aa5Var.getVisibility() == 0) {
                    ea5Var.h(zd2Var);
                    gl.W3(aa5Var);
                    return;
                }
                aa5Var.setVisibility(0);
                pc5 pc5Var = this.d4;
                pc5Var.G(aa5Var, false);
                this.h2 = true;
                if (!ea5Var.b) {
                    ArrayList arrayList = pc5Var.e;
                    a86 a86Var = (a86) aa5Var.getLayoutManager();
                    if (a86Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((zd2) arrayList.get(i)).equals(zd2Var)) {
                                a86Var.g1(i, gl.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = rb5Var.getViewTreeObserver();
                z zVar = new z(this, zd2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                rb5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            se5 se5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (zd2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    kd5 kd5Var = (kd5) arrayList4.get(i2);
                    qc5 qc5Var = kd5Var.c;
                    if (qc5Var != null) {
                        qc5Var.setRenderer(null);
                        oc5 oc5Var = kd5Var.d;
                        if (oc5Var != null) {
                            oc5Var.setRenderer(null);
                        }
                        qc5 qc5Var2 = kd5Var.e;
                        if (qc5Var2 != null) {
                            qc5Var2.setRenderer(null);
                        }
                        arrayList2.add(kd5Var.x);
                        kd5Var.b(false);
                        kd5Var.animate().alpha(0.0f).setListener(new bb5(this, kd5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                se5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    kd5 kd5Var2 = (kd5) arrayList4.get(i3);
                    if (kd5Var2.e != null && ((zd2Var2 = kd5Var2.x) == null || !zd2Var2.equals(zd2Var))) {
                        arrayList2.add(kd5Var2.x);
                        kd5Var2.b(false);
                        oc5 oc5Var2 = kd5Var2.d;
                        if (oc5Var2 != null) {
                            oc5Var2.setRenderer(null);
                        }
                        qc5 qc5Var3 = kd5Var2.c;
                        if (qc5Var3 != null) {
                            qc5Var3.setRenderer(null);
                        }
                        kd5Var2.animate().alpha(0.0f).setListener(new bb5(this, kd5Var2, b));
                    }
                }
                this.B4 = true;
                se5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    gl.d3(new nh4(this, arrayList2, (byte) 20));
                }
            }
            boolean z2 = !ea5Var.b;
            ViewTreeObserver viewTreeObserver4 = rb5Var.getViewTreeObserver();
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
            String p = !TextUtils.isEmpty(K) ? rw6.p(fg7.s1(i2).N2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new d95(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ea5 ea5Var = this.P3;
            if (ea5Var.b) {
                return ea5Var.getUndoView();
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
        dd5 dd5Var = this.R1;
        if (dd5Var != null) {
            dd5Var.H0(this.j1.a, yd2Var.h(false));
        }
        this.D1.setTitleRightMargin(gl.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        qb5 qb5Var = this.K1;
        if (qb5Var == null || qb5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, etb.w0(null, etb.uh, false), 0.3f, false, ue6.M0(2131743003, null), false, true);
        F1(true);
        this.n3.setText(ue6.M0(ae2.W(this.O2) ? 2131743120 : 2131743019, null));
        rb5 rb5Var = this.F1;
        rb5Var.setVisibility(0);
        r7 r7Var = this.Y2;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rb5Var, (Property<rb5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rb5Var, (Property<rb5, Float>) View.TRANSLATION_Y, gl.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qb5Var, (Property<qb5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qb5Var, (Property<qb5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(qb5Var, (Property<qb5, Float>) property, 0.0f);
        era eraVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property, 0.0f);
        era eraVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(eraVar2, (Property<era, Float>) property2, 0.0f), ObjectAnimator.ofFloat(eraVar2, (Property<era, Float>) property3, 0.0f), ObjectAnimator.ofFloat(eraVar2, (Property<era, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(q53.g);
        animatorSet.addListener(new hb5(this, b));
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
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new i95(this, j, hdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    gl.e3(new j95(this, hdVarArr, sendRequest, b), 500L);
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        zd2 zd2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = or7.v2;
        rb5 rb5Var = this.F1;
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
                    zd4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                gl.e3(new w85(this, b4), 3000L);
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
            int childCount = rb5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = rb5Var.getChildAt(i5);
                if (childAt instanceof ze5) {
                    ((ze5) childAt).a(true, false);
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
                            if (this.P2.b.participants_count < 250 || rgc.y(X1) || X1.verified || i4 != 0) {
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
        if (i == or7.x2) {
            ea5 ea5Var = this.P3;
            if (ea5Var.b && this.P2 != null) {
                boolean c = ea5Var.c();
                yd2 yd2Var3 = this.P2;
                if (yd2Var3 != null && ea5Var.b && (zd2Var = ea5Var.e) != null && yd2Var3.d.f(z77.B1(zd2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(z77.B1(zd2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = zd2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ea5Var.d != z77.B1(groupCallParticipant3.peer)) {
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
            ea5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == or7.Q4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == or7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = ij.K(getContext(), ue6.M0(2131742945, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? ae2.W(this.O2) ? ue6.M0(2131743091, null) : ue6.M0(2131742958, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? ae2.W(this.O2) ? ue6.M0(2131743117, null) : ue6.M0(2131743009, null) : m00.k(new StringBuilder(ue6.M0(2131751062, null)), "\n", str));
                K.i(new c95(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == or7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == or7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long B1 = z77.B1(this.q2);
            yd2 yd2Var4 = this.P2;
            if (yd2Var4 == null || chatFull.id != (-B1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) yd2Var4.d.f(B1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            gl.W3(rb5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(ue6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743145 : 2131743055, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == or7.u1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == or7.A2) {
            int childCount2 = rb5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                zc9 H = rb5Var.H(rb5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof ze5) {
                        ze5 ze5Var = (ze5) view;
                        if (ze5Var.getParticipant() != null) {
                            ze5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == or7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = z77.B1(this.q2);
            if (this.P2 == null || B12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            gl.W3(rb5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(ue6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743146 : 2131743056, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == or7.j0) {
            y0(true);
            gl.W3(rb5Var);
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
            gl.W3(rb5Var);
            return;
        }
        if (i == or7.y2) {
            ab5 ab5Var = this.p2;
            if (ab5Var != null) {
                ab5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == or7.T3) {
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
        rg5 rg5Var = this.u3;
        if (rg5Var != null) {
            rg5Var.dismiss();
        }
        this.h2 = true;
        or7.e().k(or7.E2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        or7.f(i).n(this, or7.M0);
        or7.f(i2).n(this, or7.v2);
        or7.f(i2).n(this, or7.T);
        or7.f(i2).n(this, or7.u1);
        or7.f(i2).n(this, or7.A2);
        or7.f(i2).n(this, or7.E0);
        or7.f(i2).n(this, or7.j0);
        or7.f(i2).n(this, 2);
        or7.f(i2).n(this, or7.y2);
        or7.f(i2).n(this, or7.x2);
        or7.f(i2).n(this, or7.T3);
        or7.e().n(this, or7.Q4);
        or7.e().n(this, or7.C2);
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
        if (view instanceof qc5) {
            Q0(((qc5) view).getParticipant());
            return;
        }
        if (view instanceof ze5) {
            v1((ze5) view);
            return;
        }
        boolean z2 = view instanceof rc5;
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
                ygc ygcVar = new ygc(launchActivity, this.a, new c73());
                yd2 yd2Var3 = this.P2;
                ygcVar.o2.addAll(yd2Var3 != null ? (Collection) Collection.-EL.stream(yd2Var3.e).map(new j00((byte) 8)).collect(Collectors.toSet()) : null);
                ygcVar.a1(false, true);
                ygcVar.n2 = new w85(this, (byte) 9);
                ygcVar.a1(false, true);
                ygcVar.p2 = new tf2((Object) this, (Object) yd2Var, (byte) 25);
                ygcVar.show();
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
                rg5 rg5Var = new rg5(context, i2, chat2, N0, yd2Var4.d, yd2Var4.n);
                this.u3 = rg5Var;
                rg5Var.setOnDismissListener(new c95(this, (byte) 3));
                rg5 rg5Var2 = this.u3;
                rg5Var2.W1 = new n95(this);
                rg5Var2.show();
                return;
            }
            return;
        }
        rc5 rc5Var = (rc5) view;
        if (rc5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", rc5Var.getUser().id);
                if (rc5Var.a.getImageReceiver().E()) {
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
                    hx5 I = hx5.I(this.c, this.H0, rc5Var);
                    I.l(R.drawable.msg_endcall, ue6.M0(2131749206, null), new Runnable(this) { // from class: g95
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
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: h95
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
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: h95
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
                    I.b(R.drawable.msg_remove, ue6.M0(2131749217, null), new Runnable(this) { // from class: g95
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
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: h95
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
                                    ConnectionsManager.getInstance(jc5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: h95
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
                    I.Z(etb.c0(gl.M(8.0f), gl.M(8.0f), this.s2.getColor()));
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
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(getContext());
        return false;
    }

    public final void f1(yx0 yx0Var, hd hdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof ov1) {
            boolean ea = ((ov1) eVar).ea();
            this.m2 = true;
            this.n2 = true;
            gl.e3(new kg((Object) yx0Var, (Object) editTextBoldCursor, z, (Object) hdVar, (byte) 19), ea ? 200L : 0L);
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
            ((kd5) arrayList.get(i)).j(false);
        }
        pb5 pb5Var = this.A1;
        g1d g1dVar = pb5Var.w;
        if (g1dVar != null) {
            g1dVar.b(false);
        }
        pb5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        aa5 aa5Var = this.a4;
        if (aa5Var.getVisibility() == 0) {
            this.d4.G(aa5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((kd5) arrayList.get(i)).j(true);
        }
        pb5 pb5Var = this.A1;
        g1d g1dVar = pb5Var.w;
        if (g1dVar != null) {
            g1dVar.b(true);
        }
        pb5Var.G = false;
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
                z3 = ((ov1) eVar).ea();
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
                    str5 = ae2.W(this.O2) ? ue6.a0("VoipChannelInviteText", null, 2131743119, str4) : ue6.a0("VoipGroupInviteText", null, 2131743011, str4);
                }
                jb5 jb5Var = new jb5(this, getContext(), str5, str3, str4, str3);
                this.g2 = jb5Var;
                jb5Var.j2 = new sq3(this);
                jb5Var.setOnDismissListener(new c95(this, (byte) 2));
                gl.e3(new w85(this, (byte) 7), !z3 ? 200L : 0L);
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
        jb5 jb5Var2 = new jb5(this, getContext(), str5, str3, str4, str3);
        this.g2 = jb5Var2;
        jb5Var2.j2 = new sq3(this);
        jb5Var2.setOnDismissListener(new c95(this, (byte) 2));
        gl.e3(new w85(this, (byte) 7), !z3 ? 200L : 0L);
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
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new brc(this, hdVar, exportgroupcallinvite, (byte) 1));
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(etb.w0(null, etb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = etb.Yg;
                r7Var.O(etb.w0(null, i, false), false);
                r7Var.O(etb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(etb.w0(null, etb.Vg, false));
            }
            int w0 = etb.w0(null, etb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, etb.w0(null, etb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [atb, boolean[], ed, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [atb, java.lang.String] */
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
                int i5 = etb.gh;
                hd hdVar = alertDialog$Builder.a;
                hdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = etb.Yg;
                cub.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ue6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.s(gl.M(12.0f));
                ne0 ne0Var = new ne0(getContext());
                ne0Var.setRoundRadius(gl.M(20.0f));
                frameLayout2.addView(ne0Var, vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                bc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    ne0Var.g(user, bc0Var);
                    str = rgc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    ne0Var.g(chat, bc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                nf4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((ue6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(ue6.M0(2131743041, null));
                    nm9.q(null, null, 2131743042, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(ue6.M0(2131743060, null));
                    nm9.q(null, null, 2131743061, new Object[]{str}, textView2);
                } else {
                    textView3.setText(ue6.M0(2131742984, null));
                    if (ae2.W(this.O2)) {
                        nm9.q(null, null, 2131743103, new Object[]{str, str5}, textView2);
                    } else {
                        nm9.q(null, null, 2131742985, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = ue6.a0;
                frameLayout2.addView(textView3, vxe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(ue6.M0(2131742950, null), new c54(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(ue6.M0(2131743043, null), new bt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(ue6.M0(2131752562, r12), r12);
                hdVar.j(etb.w0(r12, etb.lh, false));
                hdVar.show();
                if (i != 2 || (textView = (TextView) hdVar.c(-1)) == null) {
                    return;
                }
                cub.X(textView, etb.mh, r12);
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
                yq5 yq5Var = this.W3;
                if (yq5Var == null || !yq5Var.g()) {
                    TLRPC.User f = dgc.h(k5Var.a).f();
                    yq5 yq5Var2 = new yq5(0, true, true);
                    this.W3 = yq5Var2;
                    yq5Var2.I = true;
                    yq5Var2.S = true;
                    yq5Var2.H = true;
                    yq5Var2.K = true;
                    yq5Var2.T = true;
                    yq5Var2.a = this.X1.N().getLastFragment();
                    yq5 yq5Var3 = this.W3;
                    ub5 ub5Var = new ub5(this, j);
                    this.X3 = ub5Var;
                    yq5Var3.b = ub5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    yq5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new w85(this, b2), new h5(b), 0);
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
                String M0 = j > 0 ? ue6.M0(2131743407, null) : ue6.M0(2131751416, null);
                final hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M0;
                hdVar2.U = ue6.M0(j > 0 ? 2131743035 : 2131751419, null);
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
                int i8 = etb.Yg;
                cub.X(editText2, i8, null);
                editText2.setHint(j > 0 ? ue6.M0(2131743407, null) : ue6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(etb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : or7.d4;
                vh vhVar = new vh(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = vhVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(etb.w0(null, etb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, vxe.d(20, 20.0f, ue6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(ue6.a0 ? gl.M(24.0f) : 0, gl.M(8.0f), ue6.a0 ? 0 : gl.M(24.0f), gl.M(8.0f));
                editText2.addTextChangedListener(new wh(i9, numberTextView));
                gl.U3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final kf kfVar = new kf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(ue6.M0(2131745661, null), kfVar);
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                hdVar2.O = new ve(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, vxe.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                hdVar2.j(etb.w0(null, etb.lh, false));
                hdVar2.show();
                hdVar2.o(etb.w0(null, i8, false));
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
                i3 = 2131743054;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743053;
            }
            String M02 = ue6.M0(i3, r15);
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.S = M02;
            LinearLayout i11 = nm9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = etb.Yg;
            cub.X(editText3, i12, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(ue6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743052;
            }
            editText3.setHint(ue6.M0(i4, str4));
            editText3.setBackground(etb.T(context2));
            editText3.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                cub.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(ue6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(ue6.M0(2131748775, null));
                editText.setBackground(etb.T(context2));
                editText.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            } else {
                editText = null;
            }
            gl.F3(editText3);
            i11.addView(editText3, vxe.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, vxe.t(-1, -2, 0, 23, 12, 23, 21));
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
            alertDialog$Builder3.j(ue6.M0(2131745661, null), efVar);
            alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
            byte b3 = 0;
            hdVar3.O = new ff(editText3, editText4, b3);
            hdVar3.j(etb.w0(null, etb.lh, false));
            hdVar3.show();
            hdVar3.o(etb.w0(null, i12, false));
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
    public final void n1(boolean z, ze5 ze5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        kd5 kd5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        kd5 kd5Var2;
        kd5 kd5Var3;
        float paddingLeft = this.b.getPaddingLeft() + gl.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + gl.M(14.0f);
        boolean z3 = this.M4;
        ga5 ga5Var = this.h1;
        rb5 rb5Var = this.F1;
        if (z3) {
            f2 = (rb5Var.getX() + (ze5Var.getX() + ze5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (rb5Var.getY() + (ze5Var.getY() + ze5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = ze5Var.getAvatarImageView().getMeasuredHeight() / rb5Var.getMeasuredWidth();
            i = (int) ((ze5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (ga5Var.E0.k(ga5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            qc5 qc5Var = this.J4;
            ea5 ea5Var = this.P3;
            if (qc5Var == null || !z2) {
                oc5 oc5Var = this.L4;
                if (oc5Var != null) {
                    kd5 kd5Var4 = this.K4;
                    aa5 aa5Var = this.a4;
                    if (kd5Var4 == null) {
                        float x = (ea5Var.getX() + (aa5Var.getX() + (this.L4.getX() + oc5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ea5Var.getY() + (aa5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / rb5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (kd5Var = this.K4) != null) {
                            kd5Var.invalidate();
                            ea5Var.invalidate();
                            kd5 kd5Var5 = this.K4;
                            kd5Var5.h = false;
                            kd5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (ea5Var.getX() + (aa5Var.getX() + oc5Var.getX())) - paddingLeft;
                        f = (ea5Var.getY() + (aa5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    kd5Var.invalidate();
                    ea5Var.invalidate();
                    kd5 kd5Var52 = this.K4;
                    kd5Var52.h = false;
                    kd5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (rb5Var.getX() + qc5Var.getX()) - paddingLeft;
                f = ((rb5Var.getY() + this.J4.getY()) + gl.M(2.0f)) - paddingTop;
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
        fa5 fa5Var = this.p4;
        if (z) {
            ia5 ia5Var = this.o4;
            ia5Var.setScaleX(f7);
            ia5Var.setScaleY(f7);
            ia5Var.setTranslationX(f2);
            ia5Var.setTranslationY(f6);
            fa5Var.setAlpha(0.0f);
        }
        ga5Var.N(i2, i2);
        if (this.V3) {
            ka5 ka5Var = this.Q3;
            if (z) {
                ka5Var.setAlpha(0.0f);
            }
            zo8.s(ka5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        zo8.s(fa5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (kd5Var3 = this.K4) != null) {
            kd5Var3.h = false;
            kd5Var3.j(true);
            if (ga5Var.E0.k(ga5Var.getCurrentItem()) != 0) {
                gd5 gd5Var = this.K4.a;
                gd5Var.F = false;
                c = 0;
                gd5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z85
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jc5 jc5Var = jc5.this;
                        jc5Var.S3 = floatValue;
                        jc5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        ia5 ia5Var2 = jc5Var.o4;
                        ia5Var2.setScaleX(f8);
                        ia5Var2.setScaleY(f8);
                        ia5Var2.setTranslationX((1.0f - jc5Var.S3) * f2);
                        ia5Var2.setTranslationY((1.0f - jc5Var.S3) * f6);
                        if (!jc5Var.V3) {
                            jc5Var.H4.setAlpha((int) (jc5Var.S3 * 100.0f));
                        }
                        kd5 kd5Var6 = jc5Var.K4;
                        if (kd5Var6 != null) {
                            kd5Var6.a.setRoundCorners((1.0f - jc5Var.S3) * gl.M(8.0f));
                        }
                        ia5Var2.invalidate();
                        jc5Var.b.invalidate();
                        ga5 ga5Var2 = jc5Var.h1;
                        int i3 = (int) ((1.0f - jc5Var.S3) * i2);
                        ga5Var2.N(i3, i3);
                    }
                });
                this.O4 = or7.f(this.j1.a).p(new int[]{or7.b0, or7.Y1, or7.C}, this.O4, true);
                kd5Var2 = this.J4 != null ? this.K4 : null;
                if (kd5Var2 != null) {
                    kd5Var2.f = true;
                }
                ofFloat.addListener(new pw((Object) this, (Object) kd5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    gd5 gd5Var2 = this.K4.a;
                    if (gd5Var2.F) {
                        gd5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z85
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5 jc5Var = jc5.this;
                jc5Var.S3 = floatValue;
                jc5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                ia5 ia5Var2 = jc5Var.o4;
                ia5Var2.setScaleX(f8);
                ia5Var2.setScaleY(f8);
                ia5Var2.setTranslationX((1.0f - jc5Var.S3) * f2);
                ia5Var2.setTranslationY((1.0f - jc5Var.S3) * f6);
                if (!jc5Var.V3) {
                    jc5Var.H4.setAlpha((int) (jc5Var.S3 * 100.0f));
                }
                kd5 kd5Var6 = jc5Var.K4;
                if (kd5Var6 != null) {
                    kd5Var6.a.setRoundCorners((1.0f - jc5Var.S3) * gl.M(8.0f));
                }
                ia5Var2.invalidate();
                jc5Var.b.invalidate();
                ga5 ga5Var2 = jc5Var.h1;
                int i3 = (int) ((1.0f - jc5Var.S3) * i2);
                ga5Var2.N(i3, i3);
            }
        });
        this.O4 = or7.f(this.j1.a).p(new int[]{or7.b0, or7.Y1, or7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (kd5Var2 != null) {
        }
        ofFloat.addListener(new pw((Object) this, (Object) kd5Var2, z, (byte) 4));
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
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? bh3.n(peer) : dgc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        rb5 rb5Var = this.F1;
        if (rb5Var.getVisibility() == 0) {
            gl.W3(rb5Var);
        }
        aa5 aa5Var = this.a4;
        if (aa5Var.getVisibility() == 0) {
            gl.W3(aa5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((kd5) arrayList.get(i)).j(true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        ab5 ab5Var = this.p2;
        if (ab5Var != null) {
            ab5Var.a(false, false);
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
            ((kd5) arrayList.get(i)).j(true);
        }
        ab5 ab5Var = this.p2;
        if (ab5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        ab5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ea5 ea5Var = this.P3;
        float max = Math.max(f, ea5Var == null ? 0.0f : ea5Var.c);
        int i = etb.ah;
        int w0 = etb.w0(null, i, false);
        int i2 = etb.Xg;
        int S0 = gl.S0(f, 1.0f, w0, etb.w0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = gl.S0(max, 1.0f, etb.w0(null, i, false), etb.w0(null, i2, false));
        int S02 = gl.S0(f, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, etb.kh, false));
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
        rb5 rb5Var = this.F1;
        rb5Var.setGlowColor(S02);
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
        int S03 = gl.S0(f, 1.0f, etb.w0(null, etb.uh, false), etb.w0(null, etb.vh, false));
        this.p1.a(S03, S03);
        int S04 = gl.S0(f, 1.0f, etb.w0(null, etb.ch, false), etb.w0(null, etb.fh, false));
        int S05 = gl.S0(f, 1.0f, etb.w0(null, etb.dh, false), etb.w0(null, etb.ih, false));
        int v0 = etb.v0(etb.Fi, this.H0);
        int childCount = rb5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = rb5Var.getChildAt(i4);
            if (childAt instanceof te5) {
                te5 te5Var = (te5) childAt;
                if (b1()) {
                    te5Var.a(v0, v0);
                } else {
                    te5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof ze5;
                cb5 cb5Var = this.D1;
                if (z) {
                    ((ze5) childAt).f(cb5Var.getTag() != null ? etb.ih : etb.dh, S05);
                } else if (childAt instanceof rc5) {
                    ((rc5) childAt).a(cb5Var.getTag() != null ? etb.ih : etb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        rb5Var.invalidate();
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
        zp3 zp3Var = Utilities.d;
        Objects.requireNonNull(zp3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(zp3Var, b), new f95(this, b));
    }

    public final void r1(float f) {
        rb5 rb5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        zc9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        yd2 yd2Var = this.P2;
        if (yd2Var == null || (rb5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(z77.B1(this.q2))) == null) {
            return;
        }
        ea5 ea5Var = this.P3;
        if (ea5Var.b) {
            int i = 0;
            while (true) {
                aa5 aa5Var = this.a4;
                if (i >= aa5Var.getChildCount()) {
                    break;
                }
                oc5 oc5Var = (oc5) aa5Var.getChildAt(i);
                if (z77.B1(oc5Var.getParticipant().peer) == z77.B1(groupCallParticipant.peer)) {
                    oc5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = rb5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof ze5) {
                    ((ze5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ea5Var.i(groupCallParticipant, f * 15.0f);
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
        ea5 ea5Var = this.P3;
        y95 y95Var = this.U2;
        v95 v95Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - gl.M(14.0f))));
            i = (int) (gl.M(gl.P1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = pp1.v(min, 0.1f, 1.2f, 1.0f);
            v95Var.setScaleX(Math.max(0.9f, v));
            v95Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            v95Var.setAlpha((1.0f - ea5Var.c) * Math.max(0.0f, f3));
            y95Var.setScaleX(Math.max(0.9f, v));
            y95Var.setScaleY(Math.max(0.9f, v));
            y95Var.setAlpha((1.0f - ea5Var.c) * Math.max(0.0f, f3));
        } else {
            v95Var.setScaleX(1.0f);
            v95Var.setScaleY(1.0f);
            v95Var.setAlpha(1.0f - ea5Var.c);
            y95Var.setScaleX(1.0f);
            y95Var.setScaleY(1.0f);
            y95Var.setAlpha(1.0f - ea5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        xa5 xa5Var = this.G1;
        if (xa5Var != null) {
            xa5Var.setTranslationY(Math.max(gl.M(4.0f), (f - gl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            r95 r95Var = this.k1;
            r95Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            r95Var.invalidate();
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
        ze5 ze5Var;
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
        iq5 m;
        iq5 m2;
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
            mb5 mb5Var = this.Q4;
            if (mb5Var != null) {
                mb5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof qc5) {
                qc5 qc5Var = (qc5) view;
                if (qc5Var.getParticipant() != this.P2.z) {
                    ze5Var = new ze5(qc5Var.getContext());
                    ze5Var.e(this.j1, qc5Var.getParticipant().a, this.P2, z77.B1(this.q2), null, false);
                    tl tlVar = ze5Var.s;
                    if (tlVar != null) {
                        tlVar.f();
                    }
                    this.M4 = false;
                    this.J4 = qc5Var;
                    this.K4 = qc5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(ze5Var, vxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (ze5Var != null) {
                        boolean z4 = (q5 || r5 || gl.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = ze5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new dq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new x85(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            lb5 lb5Var = new lb5(getContext(), linearLayout, linearLayout2);
                            lb5Var.setMinimumWidth(gl.M(240.0f));
                            lb5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = gl.S0(this.J3, 1.0f, etb.w0(null, etb.bh, false), etb.w0(null, etb.kh, false));
                            if (linearLayout2 == null || ze5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                hc5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                lb5Var.addView(linearLayout2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                hc5Var = new hc5(this, getContext(), participant);
                                linearLayout2.addView(hc5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(gl.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            lb5Var.addView(linearLayout, vxe.k(0.0f, hc5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            xc xcVar = new xc(getContext(), lb5Var);
                            xcVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(xcVar, vxe.c(-2.0f, -2));
                            long B1 = z77.B1(participant.peer);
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
                                fl6 fl6Var = (fl6) s1.q1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = fl6Var == null ? null : (TLRPC.ChannelParticipant) fl6Var.f(j2);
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
                            if (ze5Var.c()) {
                                if (b1() && ze5Var.L) {
                                    str = null;
                                    m00.s(null, 2131743033, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(ue6.M0(ze5Var.b.getImageReceiver().E() ? 2131743144 : 2131742881, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (B1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743146;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743056;
                                    }
                                    arrayList.add(ue6.M0(i4, str3));
                                } else {
                                    arrayList.add(ue6.M0(TextUtils.isEmpty(str4) ? 2131743145 : 2131743055, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (B1 > 0) {
                                    i3 = 2131743054;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743053;
                                }
                                arrayList.add(ue6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        m00.t(null, 2131742957, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    m00.t(null, 2131742998, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(ue6.M0(2131743039, null));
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
                                        m00.s(null, 2131742992, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            yd2 yd2Var = this.P2;
                                            if (yd2Var != null && (groupCall = yd2Var.b) != null && groupCall.creator) {
                                                m00.s(null, 2131742950, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                m00.s(null, 2131742990, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    m00.t(null, 2131742957, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    m00.t(null, 2131742997, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !ae2.m0(this.a, j4)) {
                                        m00.t(null, 2131742992, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                m00.t(null, 2131742991, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = etb.Yg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(etb.w0(null, i8, false), etb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = etb.mh;
                                    a8Var.d(etb.w0(null, i9, false), etb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(etb.w0(r52, etb.Vg, z3));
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
                            xcVar.addView(lb5Var, vxe.x(-2, -2, 51));
                            rb5 rb5Var = this.F1;
                            rb5Var.G0();
                            this.N1.X = false;
                            this.I4 = ze5Var;
                            ze5Var.setAboutVisible(true);
                            this.b.invalidate();
                            rb5Var.invalidate();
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
                                m = iq5.m(i11, 0, X1);
                                m2 = iq5.m(i11, 1, X1);
                                j = B1;
                                if (fg7.s1(this.a).Y1(j) == null) {
                                    fg7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = B1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = fg7.s1(i12).M0(Long.valueOf(-j));
                                m = iq5.m(i13, 0, M0);
                                m2 = iq5.m(i13, 1, M0);
                            }
                            kd5 kd5Var = this.K4;
                            boolean z7 = kd5Var != null && kd5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    ne0 avatarImageView = this.I4.getAvatarImageView();
                                    ga5 ga5Var = this.h1;
                                    ga5Var.setParentAvatarImage(avatarImageView);
                                    ga5Var.setHasActiveVideo(z7);
                                    ga5Var.M(j, true);
                                    ga5Var.setCreateThumbFromParent(true);
                                    ga5Var.H(null, m, m2, true);
                                    kd5 kd5Var2 = this.K4;
                                    if (kd5Var2 != null) {
                                        kd5Var2.h = true;
                                        kd5Var2.j(true);
                                    }
                                    if (z77.B1(this.q2) == j && this.W3 != null && (ub5Var = this.X3) != null && (fileLocation = ub5Var.c) != null) {
                                        ga5Var.A(ub5Var.d, iq5.e(fileLocation));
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
                                this.b.addView(this.T3, vxe.c(-2.0f, -2));
                                this.V3 = true;
                                ka5 ka5Var = this.Q3;
                                if (ka5Var == null) {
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
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / or7.J2));
                                    ka5Var.setBackground(new BitmapDrawable(createBitmap));
                                    ka5Var.setAlpha(0.0f);
                                    ka5Var.setVisibility(0);
                                    ka5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (hc5Var2 != null) {
                                    hc5Var2.invalidate();
                                }
                                n1(z8, ze5Var);
                                oc5 oc5Var = this.L4;
                                if (oc5Var != null) {
                                    oc5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            mb5 mb5Var2 = new mb5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = mb5Var2;
                            mb5Var2.e = true;
                            mb5Var2.c = (short) 220;
                            mb5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            oc5 oc5Var2 = this.L4;
                            if (oc5Var2 != null) {
                                boolean z9 = q5;
                                ea5 ea5Var = this.P3;
                                aa5 aa5Var = this.a4;
                                if (z9) {
                                    x = gl.M(32.0f) + (((int) (ea5Var.getX() + (aa5Var.getX() + oc5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ea5Var.getY() + (aa5Var.getY() + this.L4.getY()))) - gl.M(6.0f);
                                } else {
                                    int x2 = ((int) (ea5Var.getX() + (aa5Var.getX() + oc5Var2.getX()))) - gl.M(14.0f);
                                    y = (int) ((ea5Var.getY() + (aa5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((rb5Var.getX() + rb5Var.getMeasuredWidth()) + gl.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = ze5Var.getY() + rb5Var.getY();
                                    measuredHeight = ze5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + rb5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) rb5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(rb5Var, 51, x, y);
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
                if (view instanceof oc5) {
                    oc5 oc5Var3 = (oc5) view;
                    if (oc5Var3.getParticipant() != this.P2.z.a) {
                        ze5Var = new ze5(oc5Var3.getContext());
                        ze5Var.e(this.j1, oc5Var3.getParticipant(), this.P2, z77.B1(this.q2), null, false);
                        tl tlVar2 = ze5Var.s;
                        if (tlVar2 != null) {
                            tlVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = oc5Var3;
                        kd5 renderer = oc5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(ze5Var, vxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    ze5Var = (ze5) view;
                    this.M4 = true;
                }
                if (ze5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            lj5 lj5Var = new lj5(8, null, getContext(), true);
            this.b2 = lj5Var;
            lj5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, vxe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ae2.W(this.O2);
            lj5 lj5Var2 = this.b2;
            if (W) {
                lj5Var2.setText(ue6.M0(2131743104, null));
            } else {
                lj5Var2.setText(ue6.M0(2131742986, null));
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
        zp3 zp3Var = Utilities.d;
        Objects.requireNonNull(zp3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new sf2(zp3Var, (byte) 0), new f95(this, (byte) 1));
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
        rb5 rb5Var;
        ec5 ec5Var;
        ea5 ea5Var;
        rb5 rb5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        rb5 rb5Var3;
        ea5 ea5Var2;
        boolean z3;
        aa5 aa5Var;
        ?? r0;
        ?? r8;
        yd2 yd2Var;
        boolean z4;
        zd2 zd2Var;
        zd2 zd2Var2;
        zc9 H;
        th4 th4Var;
        jc5 jc5Var = this;
        ec5 ec5Var2 = jc5Var.E1;
        ea5 ea5Var3 = jc5Var.P3;
        if (ea5Var3 == null || (rb5Var = jc5Var.F1) == null || jc5Var.P2 == null || jc5Var.h2) {
            return;
        }
        if (ea5Var3.b) {
            ea5Var3.setVisibleParticipant(true);
        }
        long B1 = z77.B1(jc5Var.P2.J);
        if (B1 != z77.B1(jc5Var.q2) && jc5Var.P2.d.f(B1) != null) {
            jc5Var.q2 = jc5Var.P2.J;
        }
        int childCount = rb5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = rb5Var.getChildAt(i8);
            zc9 H2 = rb5Var.H(childAt);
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
        } else if (ea5Var3.b) {
            arrayList3.addAll(jc5Var.P2.f);
            zd2 zd2Var3 = ea5Var3.e;
            if (zd2Var3 != null) {
                arrayList3.remove(zd2Var3);
            }
        }
        if (rb5Var.getItemAnimator() != null && !z) {
            rb5Var.setItemAnimator(null);
        } else if (rb5Var.getItemAnimator() == null && z) {
            rb5Var.setItemAnimator(jc5Var.M1);
        }
        try {
            th4Var = new th4((Object) ec5Var2, (byte) 8);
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
                rb5Var2 = rb5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ea5Var = ea5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            ec5Var = ec5Var2;
            ea5Var = ea5Var3;
            rb5Var2 = rb5Var;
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
                        ea5Var = ea5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ea5Var = ea5Var3;
                    }
                    try {
                        rb5Var2 = rb5Var;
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
                                            l28.a(jc5Var.h5, true).b(th4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            zd4.g(e, z2);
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
                                                rb5Var3 = rb5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                rb5Var2 = rb5Var3;
                                            }
                                            boolean c = ea5Var.c();
                                            ea5Var2 = ea5Var;
                                            if (ea5Var2.b) {
                                            }
                                            z3 = false;
                                            pc5 pc5Var = jc5Var.d4;
                                            aa5Var = jc5Var.a4;
                                            pc5Var.G(aa5Var, z2);
                                            if (aa5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (rb5Var3.getVisibility() == 0) {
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
                                        zd4.g(e, z2);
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
                                            rb5Var3 = rb5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            rb5Var2 = rb5Var3;
                                        }
                                        boolean c2 = ea5Var.c();
                                        ea5Var2 = ea5Var;
                                        if (ea5Var2.b) {
                                        }
                                        z3 = false;
                                        pc5 pc5Var2 = jc5Var.d4;
                                        aa5Var = jc5Var.a4;
                                        pc5Var2.G(aa5Var, z2);
                                        if (aa5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (rb5Var3.getVisibility() == 0) {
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
                            zd4.g(e, z2);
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
                                rb5Var3 = rb5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                rb5Var2 = rb5Var3;
                            }
                            boolean c22 = ea5Var.c();
                            ea5Var2 = ea5Var;
                            if (ea5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                pc5 pc5Var22 = jc5Var.d4;
                                aa5Var = jc5Var.a4;
                                pc5Var22.G(aa5Var, z2);
                                if (aa5Var.getVisibility() == 0) {
                                }
                                if (r5) {
                                }
                                if (rb5Var3.getVisibility() == 0) {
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
                            pc5 pc5Var222 = jc5Var.d4;
                            aa5Var = jc5Var.a4;
                            pc5Var222.G(aa5Var, z2);
                            if (aa5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (rb5Var3.getVisibility() == 0) {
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
                        rb5Var2 = rb5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        ec5Var = ec5Var2;
                        zd4.g(e, z2);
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
                            rb5Var3 = rb5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            rb5Var2 = rb5Var3;
                        }
                        boolean c222 = ea5Var.c();
                        ea5Var2 = ea5Var;
                        if (ea5Var2.b) {
                        }
                        z3 = false;
                        pc5 pc5Var2222 = jc5Var.d4;
                        aa5Var = jc5Var.a4;
                        pc5Var2222.G(aa5Var, z2);
                        if (aa5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (rb5Var3.getVisibility() == 0) {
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
                    ea5Var = ea5Var3;
                    rb5Var2 = rb5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                ec5Var = ec5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ea5Var = ea5Var3;
                rb5Var2 = rb5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            ec5Var = ec5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ea5Var = ea5Var3;
            rb5Var2 = rb5Var;
            zd4.g(e, z2);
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
                rb5Var3 = rb5Var2;
                if (i5 < i4) {
                }
                i5++;
                rb5Var2 = rb5Var3;
            }
            boolean c2222 = ea5Var.c();
            ea5Var2 = ea5Var;
            if (ea5Var2.b) {
            }
            z3 = false;
            pc5 pc5Var22222 = jc5Var.d4;
            aa5Var = jc5Var.a4;
            pc5Var22222.G(aa5Var, z2);
            if (aa5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (rb5Var3.getVisibility() == 0) {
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
            jc5Var.N1.g1(i2, view.getTop() - rb5Var2.getPaddingTop());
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
            rb5Var3 = rb5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = rb5Var3.getChildAt(i5);
            if (((childAt2 instanceof ze5) || (childAt2 instanceof rc5)) && (H = rb5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof ze5) {
                    ((ze5) childAt2).setDrawDivider(H.b() != ec5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((rc5) childAt2).setDrawDivider(H.b() != ec5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            rb5Var2 = rb5Var3;
        }
        boolean c22222 = ea5Var.c();
        ea5Var2 = ea5Var;
        if (ea5Var2.b && (zd2Var2 = ea5Var2.e) != null && !yd2.E(zd2Var2.a, zd2Var2.b, jc5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                jc5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                jc5Var.Q0((zd2) arrayList2.get(0));
            }
            pc5 pc5Var222222 = jc5Var.d4;
            aa5Var = jc5Var.a4;
            pc5Var222222.G(aa5Var, z2);
            if (aa5Var.getVisibility() == 0) {
                gl.W3(aa5Var);
            }
            if (r5) {
                jc5Var.c4.I(jc5Var.b4, z2);
            }
            if (rb5Var3.getVisibility() == 0) {
                gl.W3(rb5Var3);
            }
            r0 = jc5Var.O3;
            r0.clear();
            r0.addAll(jc5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((kd5) r0.get(r8)).j(z2);
            }
            yd2Var = jc5Var.P2;
            if (yd2Var != null && ea5Var2.b && (zd2Var = ea5Var2.e) != null) {
                yd2Var.d.f(z77.B1(zd2Var.a.peer));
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
        pc5 pc5Var2222222 = jc5Var.d4;
        aa5Var = jc5Var.a4;
        pc5Var2222222.G(aa5Var, z2);
        if (aa5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (rb5Var3.getVisibility() == 0) {
        }
        r0 = jc5Var.O3;
        r0.clear();
        r0.addAll(jc5Var.N3);
        while (r8 < r0.size()) {
        }
        yd2Var = jc5Var.P2;
        if (yd2Var != null) {
            yd2Var.d.f(z77.B1(zd2Var.a.peer));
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
        src srcVar = this.q1;
        src srcVar2 = this.m1;
        src srcVar3 = this.o1;
        src srcVar4 = this.l1;
        src srcVar5 = this.n1;
        src srcVar6 = this.p1;
        src srcVar7 = this.r1;
        r95 r95Var = this.k1;
        boolean z7 = false;
        if (yd2Var == null || yd2Var.k()) {
            r95Var.c(srcVar7, this.K2 > 0.1f, z);
            r95Var.c(srcVar6, this.K2 > 0.1f, z);
            r95Var.c(srcVar3, this.K2 > 0.1f, z);
            r95Var.c(srcVar5, false, z);
            r95Var.c(srcVar4, false, z);
            r95Var.c(srcVar2, false, z);
            r95Var.c(srcVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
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
        r95Var.c(srcVar7, true, z);
        r95Var.c(srcVar6, true, z);
        r95Var.c(srcVar5, z4, z);
        r95Var.c(srcVar4, z7, z);
        r95Var.c(srcVar3, z3, z);
        r95Var.c(srcVar2, z5, z);
        r95Var.c(srcVar, z2, z);
    }

    public final void z0(qc5 qc5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (qc5Var.getRenderer() != null) {
                qc5Var.getRenderer().setPrimaryView(null);
                qc5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (qc5Var.getRenderer() == null) {
            qc5Var.setRenderer(kd5.c(this.N3, this.P3, qc5Var, null, null, qc5Var.getParticipant(), this.P2, this));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(z77.B1(this.q2));
        yd2 yd2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (yd2Var4 == null || yd2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(wja.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(ue6.M0(wja.E0 ? 2131742919 : 2131742920, null));
        yd2 yd2Var5 = this.P2;
        int i = (yd2Var5 == null || yd2Var5.k() || !DictationAsr.G()) ? 8 : 0;
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i);
        boolean a = yb6.a();
        this.f3.a(a, false);
        a8Var5.setSubtext(ue6.M0(a ? 2131744951 : 2131744952, null));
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
            w85 w85Var = this.t3;
            if (z2) {
                if (w85Var == null) {
                    w85 w85Var2 = new w85(this, (byte) 6);
                    this.t3 = w85Var2;
                    gl.e3(w85Var2, 1000L);
                }
                a8Var8.setText(ue6.M0(2131742962, null));
            } else {
                if (w85Var != null) {
                    gl.r(w85Var);
                    this.t3 = null;
                }
                a8Var8.setText(ue6.M0(2131742987, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(ue6.M0(2131743075, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(ue6.M0(2131743073, null), R.drawable.msg_screencast_off, null);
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
                a8Var9.j(ue6.M0(2131743073, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(ue6.M0(2131743073, null));
            } else {
                a8Var9.j(ue6.M0(2131743075, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(ue6.M0(2131743075, null));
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
            long B1 = z77.B1(this.q2);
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

    @Override // y94
    public final void D(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class db5 extends my0 implements kp7, VoIPService.StateListener, v94 {
    public static db5 s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public static boolean w5;
    public final i95 A1;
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
    public x69 D1;
    public final q49 D2;
    public final cb5[] D3;
    public final v85 D4;
    public final ja5 E1;
    public final q49 E2;
    public float E3;
    public boolean E4;
    public final jo F1;
    public boolean F2;
    public cb5 F3;
    public boolean F4;
    public final r85 G1;
    public final gl0 G2;
    public cb5 G3;
    public RenderNode G4;
    public final w95 H1;
    public final gl0 H2;
    public long H3;
    public float H4;
    public final ya5 I1;
    public float I2;
    public float I3;
    public final String[] I4;
    public final la5 J1;
    public float J2;
    public float J3;
    public ObjectAnimator J4;
    public final r95 K1;
    public float K2;
    public boolean K3;
    public ObjectAnimator K4;
    public final TextView L1;
    public RadialGradient L2;
    public boolean L3;
    public final m95 L4;
    public final p95 M1;
    public final Matrix M2;
    public int M3;
    public td5 M4;
    public final yoa N1;
    public final Paint N2;
    public float N3;
    public kb5 N4;
    public final ka5 O1;
    public float O2;
    public int O3;
    public ec5 O4;
    public final yoa P1;
    public float P2;
    public boolean P3;
    public ib5 P4;
    public final ta5 Q1;
    public ValueAnimator Q2;
    public final int[] Q3;
    public boolean Q4;
    public final ve4 R1;
    public TLRPC.InputPeer R2;
    public final ArrayList R3;
    public boolean R4;
    public final ImageReceiver S1;
    public TLRPC.Chat S2;
    public final ArrayList S3;
    public int S4;
    public int T1;
    public be2 T2;
    public final y85 T3;
    public AnimatorSet T4;
    public final ImageView U1;
    public final boolean U2;
    public final e95 U3;
    public ga5 U4;
    public final xb5 V1;
    public final String V2;
    public final s95 V3;
    public int V4;
    public final int W1;
    public final za5 W2;
    public float W3;
    public int W4;
    public final RadialProgressView X1;
    public final p85 X2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout X3;
    public int X4;
    public final Drawable Y1;
    public final s85 Y2;
    public boolean Y3;
    public int Y4;
    public final View Z1;
    public final Paint Z2;
    public boolean Z3;
    public int Z4;
    public AnimatorSet a2;
    public final LinearLayout a3;
    public up5 a4;
    public int a5;
    public LaunchActivity b2;
    public final r7 b3;
    public oa5 b4;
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
    public final u85 e4;
    public int e5;
    public fi5 f2;
    public final a8 f3;
    public final u99 f4;
    public int f5;
    public fi5 g2;
    public final a8 g3;
    public final md5 g4;
    public int g5;
    public int h2;
    public final a8 h3;
    public final jb5 h4;
    public int h5;
    public ra5 i2;
    public final a8 i3;
    public ViewTreeObserver.OnPreDrawListener i4;
    public int i5;
    public final ArrayList j2;
    public final ta6 j3;
    public final ff1 j4;
    public int j5;
    public da5 k2;
    public final va6 k3;
    public boolean k4;
    public int k5;
    public final a95 l1;
    public boolean l2;
    public final sa6 l3;
    public final ArrayList l4;
    public final ha5 l5;
    public final f85 m1;
    public long m2;
    public final a8 m3;
    public boolean m4;
    public Boolean m5;
    public final k5 n1;
    public boolean n2;
    public final a8 n3;
    public final r75 n4;
    public Integer n5;
    public final l85 o1;
    public boolean o2;
    public final a8 o3;
    public final q85 o4;
    public final fn0 o5;
    public final npc p1;
    public final RectF p2;
    public final a8 p3;
    public final qn3 p4;
    public final fn0 p5;
    public final npc q1;
    public boolean q2;
    public final a8 q3;
    public final r75 q4;
    public final w94 q5;
    public final npc r1;
    public boolean r2;
    public final a8 r3;
    public final LongSparseIntArray r4;
    public final fn0 r5;
    public final npc s1;
    public float s2;
    public final a8 s3;
    public final c95 s4;
    public final npc t1;
    public u95 t2;
    public final a8 t3;
    public final z85 t4;
    public final npc u1;
    public TLRPC.Peer u2;
    public final LinearLayout u3;
    public LinearLayout u4;
    public final npc v1;
    public TLObject v2;
    public final TextView v3;
    public boolean v4;
    public final m85 w1;
    public final Paint w2;
    public final d6d w3;
    public final q49 w4;
    public final Paint x1;
    public final ArrayList x2;
    public r75 x3;
    public byte x4;
    public final l95 y1;
    public final ArrayList y2;
    public lf5 y3;
    public boolean y4;
    public final k95 z1;
    public final ArrayList z2;
    public byte z3;
    public final View z4;

    public db5(final LaunchActivity launchActivity, k5 k5Var, be2 be2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((wqb) null, (Context) launchActivity, true, true);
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
        this.w3 = new d6d(new r75(this, (byte) 4));
        byte b = 0;
        this.z3 = (byte) 0;
        this.B3 = new Paint(7);
        this.C3 = new Paint(7);
        this.D3 = new cb5[8];
        this.E3 = 1.0f;
        this.P3 = true;
        this.Q3 = new int[4];
        this.R3 = new ArrayList();
        this.S3 = new ArrayList();
        this.j4 = new ff1();
        this.l4 = new ArrayList();
        this.n4 = new r75(this, b);
        this.o4 = new q85(this);
        this.p4 = new qn3((byte) 13);
        this.q4 = new r75(this, (byte) 2);
        this.r4 = new LongSparseIntArray();
        this.C4 = new int[2];
        this.F4 = true;
        this.I4 = new String[2];
        this.S4 = -1;
        this.l5 = new ha5(this);
        r53 r53Var = r53.f;
        this.o5 = new fn0(2, this, r53Var, 350L);
        this.p5 = new fn0(3, this, r53Var, 220L, true);
        this.q5 = new w94(4, this, r53Var, 350L);
        final db5 db5Var = this;
        db5Var.r5 = new fn0(5, this, r53Var, 350L);
        hm.S(db5Var.getWindow());
        db5Var.S0 = true;
        db5Var.n1 = k5Var;
        db5Var.T2 = be2Var;
        db5Var.R2 = inputPeer;
        db5Var.S2 = chat;
        db5Var.V2 = str;
        db5Var.a = k5Var.a;
        db5Var.U2 = z;
        db5Var.J0 = new e73();
        db5Var.Q0 = true;
        db5Var.R0 = true;
        db5Var.W1 = ye7.t1(db5Var.a).m4.D.f();
        db5Var.V = true;
        v5 = false;
        u5 = false;
        w5 = false;
        db5Var.z0 = new b95(db5Var);
        db5Var.s = true;
        db5Var.n = true;
        if (Build.VERSION.SDK_INT >= 30) {
            db5Var.getWindow().setNavigationBarColor(-16777216);
        }
        db5Var.w = true;
        db5Var.G0 = -1;
        db5Var.L4 = new m95(db5Var);
        db5Var.setOnDismissListener(new w75(db5Var, b));
        db5Var.q0 = (byte) 75;
        ya5 ya5Var = new ya5(db5Var, launchActivity);
        db5Var.I1 = ya5Var;
        oi2 oi2Var = new oi2(true);
        int i2 = brb.hh;
        oi2Var.b(brb.u0(i2));
        oi2Var.d();
        w95 w95Var = new w95(db5Var, launchActivity, oi2Var);
        db5Var.H1 = w95Var;
        w95Var.setSubtitle("");
        w95Var.getSubtitleTextView().setVisibility(0);
        w95Var.s();
        w95Var.getAdditionalSubtitleTextView().setPadding(hm.L(24.0f), 0, 0, 0);
        hm.Q3(1.0f, w95Var.getAdditionalSubtitleTextView(), db5Var.m4, false);
        w95Var.getAdditionalSubtitleTextView().setTextColor(brb.u0(i2));
        int i3 = brb.ch;
        asb.l(w95Var, 6, i3, null);
        w95Var.setBackButtonImage(R.drawable.ic_ab_back);
        w95Var.setOccupyStatusBar(false);
        w95Var.setAllowOverlayTitle(false);
        int i4 = brb.Yg;
        asb.l(w95Var, 1, i4, null);
        asb.l(w95Var, 3, brb.z8, null);
        asb.c(w95Var, i4);
        asb.l(w95Var, 6, i3, null);
        w95Var.setActionBarMenuOnItemClick(new ea5(db5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            db5Var.u2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                db5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                db5Var.u2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                db5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new s75(db5Var, (byte) 2);
        k5Var.c().b(db5Var, op7.v2);
        k5Var.c().b(db5Var, op7.M0);
        k5Var.c().b(db5Var, op7.T);
        k5Var.c().b(db5Var, op7.u1);
        k5Var.c().b(db5Var, op7.A2);
        k5Var.c().b(db5Var, op7.E0);
        k5Var.c().b(db5Var, op7.j0);
        k5Var.c().b(db5Var, 2);
        k5Var.c().b(db5Var, op7.y2);
        k5Var.c().b(db5Var, op7.x2);
        k5Var.c().b(db5Var, op7.T3);
        op7.e().b(db5Var, op7.Q4);
        op7.e().b(db5Var, op7.C2);
        db5Var.Y1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        q49 q49Var = new q49(R.raw.voip_filled, hm.L(46.0f), hm.L(46.0f), true, null);
        db5Var.D2 = q49Var;
        db5Var.E2 = new q49(R.raw.hand_2, hm.L(46.0f), hm.L(46.0f), true, null);
        ja5 ja5Var = new ja5(db5Var, launchActivity);
        db5Var.E1 = ja5Var;
        db5Var.b = ja5Var;
        ja5Var.setClipToPadding(false);
        db5Var.b.setFocusable(true);
        db5Var.b.setFocusableInTouchMode(true);
        db5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = db5Var.b;
        int i5 = db5Var.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        db5Var.b.setKeepScreenOn(true);
        db5Var.b.setClipChildren(false);
        db5Var.S1 = new ImageReceiver(db5Var.b);
        if (inputPeer != null) {
            yoa yoaVar = new yoa(launchActivity);
            db5Var.N1 = yoaVar;
            yoaVar.setGravity(17);
            yoaVar.setTextColor(-1);
            yoaVar.setTypeface(hm.o());
            yoaVar.setTextSize(18);
            yoaVar.k(nd6.L0(2131743055));
            db5Var.b.addView(yoaVar, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            ka5 ka5Var = new ka5(db5Var, launchActivity);
            db5Var.O1 = ka5Var;
            ka5Var.setGravity(17);
            ka5Var.setTextColor(-1);
            ka5Var.setTypeface(hm.o());
            ka5Var.setTextSize(60);
            db5Var.b.addView(ka5Var, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            yoa yoaVar2 = new yoa(launchActivity);
            db5Var.P1 = yoaVar2;
            yoaVar2.setGravity(17);
            yoaVar2.setTextColor(-1);
            yoaVar2.setTypeface(hm.o());
            yoaVar2.setTextSize(18);
            db5Var.b.addView(yoaVar2, dve.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        la5 la5Var = new la5(db5Var, launchActivity);
        db5Var.J1 = la5Var;
        la5Var.setClipToPadding(false);
        la5Var.setClipChildren(false);
        ta5 ta5Var = new ta5(db5Var);
        db5Var.Q1 = ta5Var;
        ta5Var.o = r53Var;
        ta5Var.d = (short) 350;
        ta5Var.c = (short) 350;
        ta5Var.e = (short) 350;
        ta5Var.C = false;
        la5Var.setItemAnimator(ta5Var);
        la5Var.setOnScrollListener(new ma5(db5Var));
        la5Var.setVerticalScrollBarEnabled(false);
        db5Var.getContext();
        ve4 ve4Var = new ve4(u5 ? 6 : 2, la5Var);
        db5Var.R1 = ve4Var;
        la5Var.setLayoutManager(ve4Var);
        f85 f85Var = new f85(db5Var);
        db5Var.m1 = f85Var;
        ve4Var.O = f85Var;
        la5Var.i(new g85(db5Var));
        ve4Var.W = false;
        db5Var.b.addView(la5Var, dve.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        la5Var.setAdapter(ya5Var);
        la5Var.setTopBottomSelectorRadius(13);
        asb.I(brb.Vg, la5Var);
        la5Var.setOnItemClickListener(new kv2((Object) db5Var, (Object) launchActivity, (Object) be2Var, (byte) 13));
        la5Var.setOnItemLongClickListener(new s75(db5Var, (byte) 3));
        u99 u99Var = new u99(launchActivity);
        db5Var.f4 = u99Var;
        db5Var.b.addView(u99Var, dve.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        md5 md5Var = new md5(be2Var, db5Var.a, db5Var);
        db5Var.g4 = md5Var;
        u99Var.setAdapter(md5Var);
        m75 m75Var = new m75(6, false);
        u99Var.setLayoutManager(m75Var);
        m75Var.O = new i85(db5Var);
        final byte b2 = 1;
        u99Var.setOnItemClickListener(new i99(db5Var) { // from class: q75
            public final /* synthetic */ db5 b;

            {
                this.b = db5Var;
            }

            @Override // i99
            public final void d(int i6, View view) {
                byte b3 = b2;
                db5 db5Var2 = this.b;
                switch (b3) {
                    case 0:
                        ib5 ib5Var = (ib5) view;
                        if (ib5Var.getVideoParticipant() != null) {
                            db5Var2.W0(ib5Var.getVideoParticipant());
                            break;
                        } else {
                            db5Var2.W0(new ce2(ib5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        kb5 kb5Var = (kb5) view;
                        if (kb5Var.getParticipant() != null) {
                            db5Var2.W0(kb5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        hd3 hd3Var = new hd3();
        hd3Var.C = false;
        hd3Var.o = r53Var;
        hd3Var.d = (short) 350;
        hd3Var.c = (short) 350;
        hd3Var.e = (short) 350;
        u99Var.setItemAnimator(new j85(db5Var));
        u99Var.setOnScrollListener(new k85(db5Var));
        md5Var.H(u99Var, false, false);
        u99Var.setVisibility(8);
        l85 l85Var = new l85(db5Var, launchActivity);
        db5Var.o1 = l85Var;
        int u0 = brb.u0(brb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        db5Var.M2 = new Matrix();
        db5Var.L2 = new RadialGradient(0.0f, 0.0f, hm.L(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        db5Var.N2 = paint;
        paint.setShader(db5Var.L2);
        gl0 gl0Var = new gl0(9);
        db5Var.G2 = gl0Var;
        gl0 gl0Var2 = new gl0(12);
        db5Var.H2 = gl0Var2;
        gl0Var.a = hm.L(62.0f) * 0.45454547f;
        gl0Var.b = hm.L(72.0f) * 0.45454547f;
        gl0Var.b();
        gl0Var2.a = hm.L(65.0f) * 0.45454547f;
        gl0Var2.b = hm.L(75.0f) * 0.45454547f;
        gl0Var2.b();
        int i6 = brb.zh;
        gl0Var.d.setColor(co2.p(brb.u0(i6), 38));
        gl0Var2.d.setColor(co2.p(brb.u0(i6), 76));
        npc npcVar = new npc(launchActivity, 50.0f);
        db5Var.s1 = npcVar;
        npcVar.setCheckable(true);
        npcVar.setTextSize(12);
        l85Var.a(npcVar);
        npcVar.setOnClickListener(new p75(db5Var, (byte) 6));
        npc npcVar2 = new npc(launchActivity, 50.0f);
        db5Var.r1 = npcVar2;
        npcVar2.setCheckable(true);
        npcVar2.setTextSize(12);
        npcVar2.d(false, false);
        npcVar2.setCrossOffset(-hm.N(3.5f));
        npcVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, nd6.L0(2131743109), false, false);
        npc npcVar3 = new npc(launchActivity, 50.0f);
        db5Var.p1 = npcVar3;
        npcVar3.setCheckable(true);
        npcVar3.setTextSize(12);
        npcVar3.d(false, false);
        t49 t49Var = new t49(launchActivity);
        npcVar3.addView(t49Var, dve.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        q49 q49Var2 = new q49(R.raw.camera_flip, hm.L(24.0f), hm.L(24.0f), true, null);
        db5Var.w4 = q49Var2;
        t49Var.setAnimation(q49Var2);
        npcVar3.setOnClickListener(new p75(db5Var, (byte) 9));
        l85Var.a(npcVar3);
        npc npcVar4 = new npc(launchActivity, 50.0f);
        db5Var.q1 = npcVar4;
        npcVar4.setCheckable(true);
        npcVar4.setTextSize(12);
        npcVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        db5Var.U1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        db5Var.T1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        npcVar4.addView(imageView, dve.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        npcVar4.setOnClickListener(new p75(db5Var, (byte) 10));
        l85Var.a(npcVar4);
        l85Var.a(npcVar2);
        npc npcVar5 = new npc(launchActivity, 50.0f);
        db5Var.t1 = npcVar5;
        npcVar5.setTextSize(12);
        npcVar5.c(R.drawable.calls_decline, -1, brb.u0(brb.uh), 0.3f, false, nd6.L0(2131742984), false, false);
        final byte b3 = 1;
        npcVar5.setOnClickListener(new View.OnClickListener(db5Var) { // from class: v75
            public final /* synthetic */ db5 b;

            {
                this.b = db5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                db5 db5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = db5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            db5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, op7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                db5Var2.M1(true, false);
                                db5Var2.L1(false);
                                db5Var2.T2.B();
                                db5Var2.E0(true);
                                db5Var2.o1.requestLayout();
                                break;
                            } else {
                                db5Var2.c2[0].d(1, false);
                                if (db5Var2.t2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    u95 u95Var = new u95(db5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    db5Var2.t2 = u95Var;
                                    u95Var.setBottomPadding(db5Var2.b.getPaddingBottom());
                                    db5Var2.c.addView(db5Var2.t2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        y85 y85Var = db5Var2.T3;
                        e14 e14Var = y85Var.i0;
                        if (y85Var.h0) {
                            hm.r(e14Var);
                        }
                        hm.d3(e14Var, 3000L);
                        y85Var.h0 = true;
                        be2 be2Var2 = db5Var2.T2;
                        if (be2Var2 != null && !be2Var2.k()) {
                            db5Var2.F1();
                            db5.m1(launchActivity3, new r75(db5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            db5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        npc npcVar6 = new npc(launchActivity, 50.0f);
        db5Var.u1 = npcVar6;
        npcVar6.setCheckable(true);
        npcVar6.b(true, false);
        npcVar6.setTextSize(12);
        npcVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, nd6.L0(2131742914), false, false);
        m85 m85Var = new m85(db5Var, launchActivity);
        db5Var.w1 = m85Var;
        m85Var.setAnimation(q49Var);
        m85Var.setScaleType(ImageView.ScaleType.CENTER);
        npc npcVar7 = new npc(launchActivity, 50.0f);
        db5Var.v1 = npcVar7;
        npcVar7.setDrawBackground(false);
        npcVar7.setTextSize(12);
        npcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        npcVar7.addView(m85Var, dve.e(50, 50, 49));
        l85Var.a(npcVar7);
        npcVar7.setOnClickListener(new o85(db5Var));
        l85Var.a(npcVar6);
        l85Var.a(npcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        db5Var.X1 = radialProgressView;
        radialProgressView.setSize(hm.L(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(brb.u0(brb.Fh));
        w95Var.setAlpha(0.0f);
        w95Var.getBackButton().setScaleX(0.9f);
        w95Var.getBackButton().setScaleY(0.9f);
        w95Var.getBackButton().setTranslationX(-hm.L(14.0f));
        w95Var.getTitleTextView().setTranslationY(hm.L(23.0f));
        w95Var.getSubtitleTextView().setTranslationY(hm.L(20.0f));
        w95Var.getAdditionalSubtitleTextView().setTranslationY(hm.L(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.b3 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(nd6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new s75(db5Var, (byte) 5));
        int i7 = brb.Zg;
        asb.Q(r7Var, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var.setOnClickListener(new p75(db5Var, (byte) 11));
        r7Var.O(brb.u0(i), false);
        r7Var.O(brb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.c3 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(nd6.L0(2131754803));
        asb.Q(r7Var2, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var2.setOnClickListener(new p75(db5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, brb.u0(i));
        db5Var.d3 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(nd6.L0(2131754803));
        asb.Q(r7Var3, brb.e0(brb.u0(i7), 6), null, asb.M(i7));
        r7Var3.setOnClickListener(new p75(db5Var, b));
        p85 p85Var = new p85(db5Var, launchActivity, launchActivity);
        db5Var.X2 = p85Var;
        r85 r85Var = new r85(launchActivity);
        db5Var.G1 = r85Var;
        r85Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        db5Var.Z2 = paint2;
        paint2.setColor(-12761513);
        s85 s85Var = new s85(db5Var, db5Var.getContext());
        db5Var.Y2 = s85Var;
        asb.X(s85Var, i, db5Var.J0);
        s85Var.setTextSize(1, 11.0f);
        s85Var.setText(nd6.L0(2131743094));
        s85Var.setMaxLines(1);
        s85Var.setGravity(17);
        s85Var.setTypeface(hm.o());
        s85Var.setPadding(hm.L(8.0f), hm.L(0.0f), hm.L(8.0f), hm.L(0.0f));
        if (!db5Var.j1()) {
            s85Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(db5Var.getContext());
        db5Var.a3 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(p85Var, dve.l(1.0f, 0, -2));
        linearLayout.addView(s85Var, dve.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        db5Var.b.addView(r85Var, dve.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.b.addView(linearLayout, dve.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        db5Var.b.addView(w95Var, dve.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        db5Var.u3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, dve.o(48, 48));
        linearLayout2.addView(r7Var2, dve.o(48, 48));
        linearLayout2.addView(r7Var, dve.o(48, 48));
        db5Var.b.addView(linearLayout2, dve.e(-2, 48, 53));
        View view = new View(launchActivity);
        db5Var.Z1 = view;
        view.setAlpha(0.0f);
        asb.h(brb.V5, null, view);
        db5Var.b.addView(view, dve.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            db5Var.c2[i8] = new t85(db5Var, launchActivity);
            db5Var.c2[i8].setAdditionalTranslationY(hm.L(10.0f));
            db5Var.c2[i8].setTranslationZ(hm.L(5.0f));
            db5Var.b.addView(db5Var.c2[i8], dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        db5Var.d2 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(op7.O3));
        db5Var.b3.h(l5Var, hm.L(48.0f));
        db5Var.b3.setShowSubmenuByMove(false);
        int i9 = brb.Vg;
        asb.Q(l5Var, brb.Y(brb.u0(i9), 6, 6), null, asb.M(i9));
        r7 r7Var4 = db5Var.b3;
        a8 d = r7Var4.d(1, 0, null, nd6.L0(2131743021), true, true, r7Var4.n0);
        db5Var.p3 = d;
        d.m(true, false);
        r7 r7Var5 = db5Var.b3;
        a8 d2 = r7Var5.d(2, 0, null, nd6.L0(2131742974), true, true, r7Var5.n0);
        db5Var.q3 = d2;
        d2.m(false, true);
        int i10 = brb.nh;
        d.setCheckColor(i10);
        d.d(brb.u0(i10), brb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(brb.u0(i10), brb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(brb.u0(brb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hm.L(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = db5Var.b3.f(null, nd6.L0(2131743019), 10, true, R.drawable.msg_voice_speaker);
        db5Var.g3 = f;
        f.setItemHeight(56);
        a8 f2 = db5Var.b3.f(null, nd6.L0(2131742902), 11, true, R.drawable.msg_noise_on);
        db5Var.h3 = f2;
        f2.setItemHeight(56);
        ta6 ta6Var = new ta6(sa6.a());
        db5Var.j3 = ta6Var;
        a8 f3 = db5Var.b3.f(ta6Var, nd6.L0(2131744934), 14, false, 0);
        db5Var.i3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(nd6.L0(sa6.a() ? 2131744932 : 2131744933));
        f3.getRightIcon().setBackground(brb.e0(brb.u0(i9), 1));
        int i11 = (nd6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = nd6.a0;
        rightIcon.setLayoutParams(dve.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(co2.f(0.3f, brb.u0(brb.Xg), -16777216));
        boolean z3 = nd6.a0;
        FrameLayout.LayoutParams d3 = dve.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = nd6.a0 ? hm.L(60.0f) : 0;
                layoutParams.rightMargin = nd6.a0 ? 0 : hm.L(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        db5Var.i3.getRightIcon().setContentDescription(nd6.L0(2131744908));
        db5Var.i3.getRightIcon().setOnClickListener(new p75(db5Var, (byte) 1));
        TextView b4 = db5Var.b3.b(co2.f(0.3f, brb.u0(brb.Xg), -16777216));
        db5Var.v3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = db5Var.b3.f(db5Var.W2, nd6.L0(de2.W(db5Var.S2) ? 2131743105 : 2131743004), 6, true, R.drawable.msg_edit);
        db5Var.f3 = f4;
        a8 f5 = db5Var.b3.f(db5Var.W2, nd6.L0(2131743005), 7, false, R.drawable.msg_permissions);
        db5Var.m3 = f5;
        a8 e = db5Var.b3.e(3, R.drawable.msg_link, nd6.L0(2131742957));
        db5Var.e3 = e;
        za5 za5Var = new za5();
        db5Var.W2 = za5Var;
        a8 e2 = db5Var.b3.e(9, R.drawable.msg_screencast, nd6.L0(2131743056));
        db5Var.o3 = e2;
        a8 f6 = db5Var.b3.f(za5Var, nd6.L0(2131742968), 5, true, 0);
        db5Var.n3 = f6;
        za5Var.g = f6.getImageView();
        a8 e3 = db5Var.b3.e(12, R.drawable.menu_stream_comments_24, nd6.L0(2131743104));
        db5Var.s3 = e3;
        a8 e4 = db5Var.b3.e(13, R.drawable._menu_stream_comments_off_24, nd6.L0(2131743106));
        db5Var.t3 = e4;
        a8 e5 = db5Var.b3.e(4, R.drawable.msg_cancel, nd6.L0(db5Var.h1() ? 2131742999 : de2.W(db5Var.S2) ? 2131743101 : 2131743000));
        db5Var.r3 = e5;
        db5Var.b3.setPopupItemsSelectorColor(brb.u0(brb.Vg));
        db5Var.b3.getPopupLayout().setFitItems(true);
        int i13 = brb.Yg;
        e3.d(brb.u0(i13), brb.u0(i13));
        e4.d(brb.u0(i13), brb.u0(i13));
        db5Var.g3.d(brb.u0(i13), brb.u0(i13));
        db5Var.h3.d(brb.u0(i13), brb.u0(i13));
        A1(db5Var.i3, brb.u0(i13));
        int i14 = brb.mh;
        e5.d(brb.u0(i14), brb.u0(i14));
        e.d(brb.u0(i13), brb.u0(i13));
        f4.d(brb.u0(i13), brb.u0(i13));
        f5.d(brb.u0(i13), brb.u0(i13));
        f6.d(brb.u0(i13), brb.u0(i13));
        e2.d(brb.u0(i13), brb.u0(i13));
        if (db5Var.T2 != null) {
            db5Var.e1();
        }
        if (db5Var.h1()) {
            db5Var.i2 = new ra5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            db5Var.i2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        db5Var.O1(false);
        db5Var.H1.getTitleTextView().setOnClickListener(new p75(db5Var, (byte) 2));
        u85 u85Var = new u85(db5Var, launchActivity);
        db5Var.e4 = u85Var;
        v85 v85Var = new v85(db5Var);
        db5Var.D4 = v85Var;
        final byte b5 = 0;
        u85Var.setClipToPadding(false);
        v85Var.C = false;
        v85Var.o = r53.f;
        v85Var.d = (short) 350;
        v85Var.c = (short) 350;
        v85Var.e = (short) 350;
        u85Var.setItemAnimator(v85Var);
        u85Var.setOnScrollListener(new w85(db5Var));
        u85Var.setClipChildren(false);
        v66 v66Var = new v66();
        v66Var.i1(0);
        u85Var.setLayoutManager(v66Var);
        jb5 jb5Var = new jb5(be2Var, db5Var.a, db5Var);
        db5Var.h4 = jb5Var;
        u85Var.setAdapter(jb5Var);
        jb5Var.F(u85Var, false);
        u85Var.setOnItemClickListener(new i99(db5Var) { // from class: q75
            public final /* synthetic */ db5 b;

            {
                this.b = db5Var;
            }

            @Override // i99
            public final void d(int i62, View view4) {
                byte b32 = b5;
                db5 db5Var2 = this.b;
                switch (b32) {
                    case 0:
                        ib5 ib5Var = (ib5) view4;
                        if (ib5Var.getVideoParticipant() != null) {
                            db5Var2.W0(ib5Var.getVideoParticipant());
                            break;
                        } else {
                            db5Var2.W0(new ce2(ib5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        kb5 kb5Var = (kb5) view4;
                        if (kb5Var.getParticipant() != null) {
                            db5Var2.W0(kb5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        u85Var.setOnItemLongClickListener(new s75(db5Var, b5));
        u85Var.setVisibility(8);
        u85Var.i(new x85());
        y85 y85Var = new y85(db5Var, launchActivity, db5Var.J1, u85Var, db5Var.R3, db5Var.T2, this);
        db5Var.T3 = y85Var;
        y85Var.setClipChildren(false);
        jb5Var.E(db5Var.R3, y85Var);
        if (db5Var.f4 != null) {
            db5Var.g4.G(db5Var.R3, y85Var);
        }
        z85 z85Var = new z85(db5Var, launchActivity);
        db5Var.t4 = z85Var;
        a95 a95Var = new a95(db5Var, launchActivity, db5Var.H1, db5Var.J1, z85Var);
        db5Var.l1 = a95Var;
        a95Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        a95Var.setInvalidateWithParent(true);
        z85Var.setProfileGalleryView(a95Var);
        c95 c95Var = new c95(db5Var, launchActivity);
        db5Var.s4 = c95Var;
        c95Var.setVisibility(8);
        a95Var.setVisibility(0);
        a95Var.b(new d95(db5Var));
        e95 e95Var = new e95(db5Var, launchActivity);
        db5Var.U3 = e95Var;
        db5Var.b.addView(y85Var);
        y85Var.addView(u85Var, dve.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        db5Var.o1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        db5Var.z4 = view4;
        int[] iArr = db5Var.C4;
        iArr[0] = db5Var.O3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, db5Var.C4);
        db5Var.B4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        db5Var.b.addView(view4, dve.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        db5Var.A4 = view5;
        view5.setBackgroundColor(db5Var.C4[0]);
        db5Var.b.addView(view5, dve.e(-1, 0, 83));
        xb5 xb5Var = new xb5(launchActivity);
        db5Var.V1 = xb5Var;
        xb5Var.setDelegate(new f95(db5Var));
        xb5Var.setClickCellDelegate(new g95(db5Var));
        be2 be2Var2 = db5Var.T2;
        if (be2Var2 != null) {
            xb5Var.F0(db5Var.n1.a, be2Var2.h(false));
        }
        db5Var.b.addView(xb5Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        va6 va6Var = new va6(launchActivity);
        db5Var.k3 = va6Var;
        va6Var.setOnContentHeightChanged(new r75(db5Var, (byte) 1));
        db5Var.b.addView(va6Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.l3 = new sa6(new h95(db5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        db5Var.F1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, r53.h);
        joVar.setTypeface(hm.o());
        db5Var.b.addView(db5Var.o1);
        i95 i95Var = new i95(db5Var, launchActivity, db5Var.E1, LaunchActivity.Q(), db5Var.J0);
        db5Var.A1 = i95Var;
        i95Var.K = true;
        i95Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(db5Var.W1)});
        i95Var.getEditText().setLinkTextColor(-11683585);
        i95Var.setHint(nd6.L0(2131743551));
        i95Var.getEditText().addTextChangedListener(new j95(db5Var));
        i95Var.s();
        k95 k95Var = new k95(db5Var, launchActivity);
        db5Var.z1 = k95Var;
        db5Var.b.addView(k95Var, dve.c(-1.0f, -1));
        l95 l95Var = new l95(launchActivity);
        db5Var.y1 = l95Var;
        l95Var.addView(i95Var, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        l95Var.addView(joVar, dve.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-hm.L(20.0f));
        db5Var.b.addView(l95Var, dve.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        db5Var.C1 = imageView2;
        int i15 = brb.i6;
        asb.R(imageView2, brb.f0(db5Var.T(i15), 1, -1), null, asb.M(i15), db5Var.J0);
        int i16 = brb.f7;
        wqb wqbVar = db5Var.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView2, i16, wqbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new p75(db5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        db5Var.B1 = imageView3;
        asb.R(imageView3, brb.f0(db5Var.T(i15), 1, -1), null, asb.M(i15), db5Var.J0);
        asb.s(imageView3, brb.v6, db5Var.J0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new p75(db5Var, (byte) 4));
        l95Var.addView(imageView2, dve.e(48, 48, 85));
        l95Var.addView(imageView3, dve.e(48, 48, 85));
        db5Var.b.addView(e95Var);
        c95Var.addView(a95Var, dve.c(-1.0f, -1));
        c95Var.addView(z85Var, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        db5Var.b.addView(c95Var, dve.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        db5Var.E0(false);
        db5Var.I1.f();
        if (v5) {
            db5Var.g4.I(db5Var.f4, false);
        }
        db5Var.C2 = db5Var.I1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            db5Var.L1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (de2.T(db5Var.S2) && (chat2 = db5Var.S2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            db5Var.b.addView(textView, dve.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            ns7 ns7Var = new ns7(launchActivity);
            ns7Var.setTextColor(-1);
            ns7Var.setSelectorColor(-9598483);
            ns7Var.setTextOffset(hm.L(10.0f));
            ns7Var.setItemCount(5);
            n95 n95Var = new n95(launchActivity);
            n95Var.setItemCount(5);
            n95Var.setTextColor(-1);
            n95Var.setSelectorColor(-9598483);
            n95Var.setTextOffset(-hm.L(10.0f));
            o95 o95Var = new o95(launchActivity);
            o95Var.setItemCount(5);
            o95Var.setTextColor(-1);
            o95Var.setSelectorColor(-9598483);
            o95Var.setTextOffset(-hm.L(34.0f));
            p95 p95Var = new p95(launchActivity);
            db5Var.M1 = p95Var;
            p95Var.setLines(1);
            p95Var.setSingleLine(true);
            p95Var.setEllipsize(TextUtils.TruncateAt.END);
            p95Var.setGravity(17);
            p95Var.setTextColor(-1);
            p95Var.setTypeface(hm.o());
            p95Var.setTextSize(1, 14.0f);
            db5Var.b.addView(p95Var, dve.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            p95Var.setOnClickListener(new t75(db5Var, ns7Var, n95Var, o95Var, chat, k5Var, inputPeer2, (byte) 0));
            r95 r95Var = new r95(launchActivity2, ns7Var, n95Var, o95Var);
            db5Var.K1 = r95Var;
            r95Var.setWeightSum(1.0f);
            r95Var.setOrientation(0);
            db5Var.b.addView(r95Var, dve.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            r95Var.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
            ns7Var.setMinValue(0);
            ns7Var.setMaxValue(365);
            ns7Var.setWrapSelectorWheel(false);
            ns7Var.setFormatter(new pn0(currentTimeMillis, calendar, i17, (byte) 1));
            ou ouVar = new ou((Object) this, (Object) ns7Var, (Object) n95Var, (Object) o95Var, (byte) 12);
            ns7Var.setOnValueChangedListener(ouVar);
            n95Var.setMinValue(0);
            n95Var.setMaxValue(23);
            r95Var.addView(n95Var, dve.l(0.2f, 0, op7.s4));
            n95Var.setFormatter(new qj4((byte) 25));
            n95Var.setOnValueChangedListener(ouVar);
            o95Var.setMinValue(0);
            o95Var.setMaxValue(59);
            o95Var.setValue(0);
            o95Var.setFormatter(new qj4((byte) 26));
            r95Var.addView(o95Var, dve.l(0.3f, 0, op7.s4));
            o95Var.setOnValueChangedListener(ouVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            ns7Var.setValue(i18 != i19 ? 1 : 0);
            o95Var.setValue(i20);
            n95Var.setValue(i21);
            db5Var = this;
            jk.g(p95Var, textView, 0L, 604800L, 2, ns7Var, n95Var, o95Var);
        } else {
            launchActivity2 = launchActivity;
        }
        s95 s95Var = new s95(db5Var, (ViewGroup) db5Var.getWindow().getDecorView(), db5Var.b);
        db5Var.V3 = s95Var;
        s95Var.E = new t95(db5Var);
        a95Var.setPinchToZoomHelper(s95Var);
        final byte b6 = 0;
        db5Var.r1.setOnClickListener(new View.OnClickListener(db5Var) { // from class: v75
            public final /* synthetic */ db5 b;

            {
                this.b = db5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                db5 db5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = db5Var2.b2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            db5Var2.b2.requestPermissions(new String[]{"android.permission.CAMERA"}, op7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                db5Var2.M1(true, false);
                                db5Var2.L1(false);
                                db5Var2.T2.B();
                                db5Var2.E0(true);
                                db5Var2.o1.requestLayout();
                                break;
                            } else {
                                db5Var2.c2[0].d(1, false);
                                if (db5Var2.t2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    u95 u95Var = new u95(db5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    db5Var2.t2 = u95Var;
                                    u95Var.setBottomPadding(db5Var2.b.getPaddingBottom());
                                    db5Var2.c.addView(db5Var2.t2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        y85 y85Var2 = db5Var2.T3;
                        e14 e14Var = y85Var2.i0;
                        if (y85Var2.h0) {
                            hm.r(e14Var);
                        }
                        hm.d3(e14Var, 3000L);
                        y85Var2.h0 = true;
                        be2 be2Var22 = db5Var2.T2;
                        if (be2Var22 != null && !be2Var22.k()) {
                            db5Var2.F1();
                            db5.m1(launchActivity3, new r75(db5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            db5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        db5Var.K1(false);
        db5Var.F1();
        db5Var.L1(false);
        db5Var.M1(false, false);
        db5Var.v1(0.0f);
        db5Var.N1();
        db5Var.b.addView(new FrameLayout(launchActivity2), dve.e(-1, op7.d3, 87));
        db5Var.u1.setOnClickListener(new p75(db5Var, (byte) 5));
        db5Var.K0();
        s1f.a(db5Var.r1);
        s1f.a(db5Var.s1);
        s1f.a(db5Var.p1);
        s1f.a(db5Var.q1);
        s1f.a(db5Var.v1);
        s1f.a(db5Var.t1);
        s1f.a(db5Var.u1);
        ViewGroup viewGroup2 = db5Var.b;
        s75 s75Var = new s75(db5Var, (byte) 1);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(viewGroup2, s75Var);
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
        db5 db5Var;
        TLRPC.GroupCall groupCall;
        be2 be2Var;
        if (s5 == null && wt9.Q0 == null) {
            if (inputPeer != null) {
                be2 h1 = ye7.t1(k5Var.a).h1(chat.id, false, null);
                if (h1 != null && (groupCall = h1.b) != null && groupCall.rtmp_stream && !h1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                db5 db5Var2 = new db5(launchActivity2, k5Var, h1, chat, inputPeer, z, str);
                s5 = db5Var2;
                db5Var = db5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (be2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = be2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !be2Var.k()) {
                    if (wt9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    wt9 wt9Var = new wt9(launchActivity, k5Var, be2Var, ye7.t1(k5Var.a).N0(Long.valueOf(be2Var.c)));
                    wt9.Q0 = wt9Var;
                    wt9Var.show();
                    return;
                }
                TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(be2Var.c));
                be2Var.b(true);
                db5Var = new db5(launchActivity, k5Var, be2Var, N0, null, z, str);
                s5 = db5Var;
                launchActivity2 = launchActivity;
            }
            db5Var.b2 = launchActivity2;
            hm.c3(new qn3((byte) 12));
        }
    }

    public static String X0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return nd6.M0(2131743119, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? nd6.M0(2131743120, null) : nd6.M0(2131743121, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? nd6.M0(2131743123, null) : str;
    }

    public static String Y0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? nd6.M0(2131743118, null) : nd6.a0(null, null, 2131743117, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? nd6.M0(2131743115, null) : nd6.M0(2131743116, null) : nd6.M0(2131743114, null);
    }

    public static String c1() {
        return py3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean i1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void m1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            be2 be2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !de2.w(14, chat)) {
                r1(be2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            ie ieVar = alertDialog$Builder.a;
            if (isConference) {
                ieVar.S = nd6.M0(2131743088, null);
                ieVar.U = nd6.M0(2131743089, null);
            } else if (de2.W(chat)) {
                ieVar.S = nd6.M0(2131743091, null);
                ieVar.U = nd6.M0(2131743092, null);
            } else {
                ieVar.S = nd6.M0(2131742981, null);
                ieVar.U = nd6.M0(2131742982, null);
            }
            sharedInstance.getAccount();
            ai2[] ai2VarArr = new ai2[1];
            LinearLayout j = mk9.j(context, 1);
            if (!sharedInstance.isConference() || (be2Var != null && (groupCall = be2Var.b) != null && groupCall.creator)) {
                ai2 ai2Var = new ai2(context, 1);
                ai2VarArr[0] = ai2Var;
                ai2Var.setBackground(brb.L0(false));
                if (z) {
                    ai2VarArr[0].setTextColor(brb.w0(null, brb.j5, false));
                } else {
                    ai2VarArr[0].setTextColor(brb.w0(null, brb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ai2VarArr[0].getCheckBoxView();
                    int i = brb.ih;
                    int i2 = brb.gh;
                    int i3 = brb.eh;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                ai2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ai2VarArr[0].e(nd6.M0(2131743090, null), "", false, false, false);
                } else if (de2.W(chat)) {
                    ai2VarArr[0].e(nd6.M0(2131743093, null), "", false, false, false);
                } else {
                    ai2VarArr[0].e(nd6.M0(2131742983, null), "", false, false, false);
                }
                ai2VarArr[0].setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                j.addView(ai2VarArr[0], dve.o(-1, -2));
                ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            ieVar.J = brb.gh;
            alertDialog$Builder.j(nd6.M0(2131742984, null), new jo1((Object) be2Var, (Object) ai2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            if (z) {
                ieVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    ieVar.getWindow().setType(2038);
                } else {
                    ieVar.getWindow().setType(2003);
                }
                ieVar.getWindow().clearFlags(2);
            }
            if (!z) {
                ieVar.j(brb.w0(null, brb.lh, false));
            }
            ieVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.mh, null);
            }
            ieVar.o(brb.w0(null, brb.Yg, false));
        }
    }

    public static void r1(be2 be2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (be2Var != null) {
            ArrayList arrayList = be2Var.f;
            ArrayList arrayList2 = be2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(j);
            if (groupCallParticipant != null) {
                be2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                be2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (s67.B1(((ce2) arrayList.get(i)).a.peer) == s67.B1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = be2Var.b;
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
        op7.e().k(op7.u2, new Object[0]);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 2) {
            P0();
            N0();
            O0();
            float f3 = 1.0f - this.o5.e;
            l85 l85Var = this.o1;
            l85Var.setAlpha(f3);
            this.T3.setProgressToHideUi(f);
            this.e4.invalidate();
            this.b.invalidate();
            l85Var.invalidate();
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
    
        if (de2.w(2, r35.S2) != false) goto L183;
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
        td5 td5Var;
        bb5 bb5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        ep5 m;
        ep5 m2;
        boolean z2;
        oa5 oa5Var;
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
            ga5 ga5Var = this.U4;
            if (ga5Var != null) {
                ga5Var.dismiss();
                this.U4 = null;
                return false;
            }
            S0();
            if (view instanceof kb5) {
                kb5 kb5Var = (kb5) view;
                if (kb5Var.getParticipant() != this.T2.z) {
                    td5Var = new td5(kb5Var.getContext());
                    td5Var.e(this.n1, kb5Var.getParticipant().a, this.T2, s67.B1(this.u2), null, false);
                    um umVar = td5Var.s;
                    if (umVar != null) {
                        umVar.f();
                    }
                    this.Q4 = false;
                    this.N4 = kb5Var;
                    this.O4 = kb5Var.getRenderer();
                    if (!v5 && !u5) {
                        this.b.addView(td5Var, dve.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (td5Var != null) {
                        boolean z4 = (u5 || v5 || hm.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = td5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new pq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new s75(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.u4 = linearLayout;
                            fa5 fa5Var = new fa5(getContext(), linearLayout, linearLayout2);
                            fa5Var.setMinimumWidth(hm.L(240.0f));
                            fa5Var.setOrientation(1);
                            boolean z5 = z4;
                            int R0 = hm.R0(this.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, brb.kh, false));
                            if (linearLayout2 == null || td5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                bb5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(R0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                fa5Var.addView(linearLayout2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                bb5Var = new bb5(this, getContext(), participant);
                                linearLayout2.addView(bb5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(hm.L(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(R0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            fa5Var.addView(linearLayout, dve.k(0.0f, bb5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            yd ydVar = new yd(getContext(), fa5Var);
                            ydVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ydVar, dve.c(-2.0f, -2));
                            long B1 = s67.B1(participant.peer);
                            bb5 bb5Var2 = bb5Var;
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
                            } else if (de2.T(this.S2)) {
                                ye7 t1 = ye7.t1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                zj6 zj6Var = (zj6) t1.q1.f(a1());
                                TLRPC.ChannelParticipant channelParticipant = zj6Var == null ? null : (TLRPC.ChannelParticipant) zj6Var.f(j2);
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
                                TLRPC.ChatFull O0 = ye7.t1(k5Var.a).O0(a1());
                                if (O0 != null && (chatParticipants = O0.participants) != null) {
                                    int size = chatParticipants.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i5);
                                        TLRPC.ChatFull chatFull = O0;
                                        int i6 = size;
                                        if (chatParticipant.user_id != participant.peer.user_id) {
                                            i5++;
                                            O0 = chatFull;
                                            size = i6;
                                        } else if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (td5Var.c()) {
                                if (h1() && td5Var.L) {
                                    str = null;
                                    b10.s(null, 2131743014, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(nd6.M0(td5Var.b.getImageReceiver().E() ? 2131743125 : 2131742862, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (B1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743127;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743037;
                                    }
                                    arrayList.add(nd6.M0(i4, str3));
                                } else {
                                    arrayList.add(nd6.M0(TextUtils.isEmpty(str4) ? 2131743126 : 2131743036, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (B1 > 0) {
                                    i3 = 2131743035;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743034;
                                }
                                arrayList.add(nd6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (H0()) {
                                if (!h1() && z && participant.muted) {
                                    if (h1() && participant.muted_by_you) {
                                        b10.t(null, 2131742938, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    b10.t(null, 2131742979, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(nd6.M0(2131743020, null));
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
                                    if (j3 != 0 && !de2.m0(this.a, j3)) {
                                        b10.s(null, 2131742973, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (h1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            be2 be2Var = this.T2;
                                            if (be2Var != null && (groupCall = be2Var.b) != null && groupCall.creator) {
                                                b10.s(null, 2131742931, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                b10.s(null, 2131742971, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (h1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    b10.t(null, 2131742938, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    b10.t(null, 2131742978, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !de2.m0(this.a, j4)) {
                                        b10.t(null, 2131742973, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                b10.t(null, 2131742972, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = brb.Yg;
                                    z3 = false;
                                    r5 = 0;
                                    a8Var.d(brb.w0(null, i8, false), brb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r5 = 0;
                                    int i9 = brb.mh;
                                    a8Var.d(brb.w0(null, i9, false), brb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(brb.w0(r5, brb.Vg, z3));
                                a8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r5);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new jg((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            ydVar.addView(fa5Var, dve.x(-2, -2, 51));
                            la5 la5Var = this.J1;
                            la5Var.E0();
                            this.R1.X = false;
                            this.M4 = td5Var;
                            td5Var.setAboutVisible(true);
                            this.b.invalidate();
                            la5Var.invalidate();
                            AnimatorSet animatorSet = this.T4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.X3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (B1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User Y1 = ye7.t1(i10).Y1(Long.valueOf(B1));
                                m = ep5.m(i11, 0, Y1);
                                m2 = ep5.m(i11, 1, Y1);
                                j = B1;
                                if (ye7.t1(this.a).Z1(j) == null) {
                                    ye7.t1(this.a).p3(0, Y1, false);
                                }
                            } else {
                                j = B1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat N0 = ye7.t1(i12).N0(Long.valueOf(-j));
                                m = ep5.m(i13, 0, N0);
                                m2 = ep5.m(i13, 1, N0);
                            }
                            ec5 ec5Var = this.O4;
                            boolean z7 = ec5Var != null && ec5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    df0 avatarImageView = this.M4.getAvatarImageView();
                                    a95 a95Var = this.l1;
                                    a95Var.setParentAvatarImage(avatarImageView);
                                    a95Var.setHasActiveVideo(z7);
                                    a95Var.M(j, true);
                                    a95Var.setCreateThumbFromParent(true);
                                    a95Var.H(null, m, m2, true);
                                    ec5 ec5Var2 = this.O4;
                                    if (ec5Var2 != null) {
                                        ec5Var2.h = true;
                                        ec5Var2.j(true);
                                    }
                                    if (s67.B1(this.u2) == j && this.a4 != null && (oa5Var = this.b4) != null && (fileLocation = oa5Var.c) != null) {
                                        a95Var.A(oa5Var.d, ep5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.Y3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.X3, dve.c(-2.0f, -2));
                                this.Z3 = true;
                                e95 e95Var = this.U3;
                                if (e95Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.u0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - hm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -hm.m);
                                    this.b2.N().getView().draw(canvas);
                                    canvas.drawColor(co2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -hm.m);
                                    this.v4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.v4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / op7.J2));
                                    e95Var.setBackground(new BitmapDrawable(createBitmap));
                                    e95Var.setAlpha(0.0f);
                                    e95Var.setVisibility(0);
                                    e95Var.bringToFront();
                                    z8 = true;
                                }
                                this.R4 = z8;
                                this.s4.setVisibility(i2);
                                if (bb5Var2 != null) {
                                    bb5Var2.invalidate();
                                }
                                t1(z8, td5Var);
                                ib5 ib5Var = this.P4;
                                if (ib5Var != null) {
                                    ib5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.Y3 = false;
                            ga5 ga5Var2 = new ga5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.U4 = ga5Var2;
                            ga5Var2.e = true;
                            ga5Var2.c = (short) 220;
                            ga5Var2.setOutsideTouchable(true);
                            this.U4.setClippingEnabled(true);
                            this.U4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.U4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                            this.U4.setInputMethodMode(2);
                            this.U4.setSoftInputMode(0);
                            this.U4.getContentView().setFocusableInTouchMode(true);
                            ib5 ib5Var2 = this.P4;
                            if (ib5Var2 != null) {
                                boolean z9 = u5;
                                y85 y85Var = this.T3;
                                u85 u85Var = this.e4;
                                if (z9) {
                                    x = hm.L(32.0f) + (((int) (y85Var.getX() + (u85Var.getX() + ib5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (y85Var.getY() + (u85Var.getY() + this.P4.getY()))) - hm.L(6.0f);
                                } else {
                                    int x2 = ((int) (y85Var.getX() + (u85Var.getX() + ib5Var2.getX()))) - hm.L(14.0f);
                                    y = (int) ((y85Var.getY() + (u85Var.getY() + this.P4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((la5Var.getX() + la5Var.getMeasuredWidth()) + hm.L(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.Q4) {
                                    y2 = td5Var.getY() + la5Var.getY();
                                    measuredHeight = td5Var.getClipHeight();
                                } else if (this.N4 != null) {
                                    y2 = this.N4.getY() + la5Var.getY();
                                    measuredHeight = this.N4.getMeasuredHeight();
                                } else {
                                    y = (int) la5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.U4.showAtLocation(la5Var, 51, x, y);
                            this.T4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.L4, to.b, 0, 100));
                            this.T4.playTogether(arrayList5);
                            this.T4.setDuration(150L);
                            this.T4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof ib5) {
                    ib5 ib5Var3 = (ib5) view;
                    if (ib5Var3.getParticipant() != this.T2.z.a) {
                        td5Var = new td5(ib5Var3.getContext());
                        td5Var.e(this.n1, ib5Var3.getParticipant(), this.T2, s67.B1(this.u2), null, false);
                        um umVar2 = td5Var.s;
                        if (umVar2 != null) {
                            umVar2.f();
                        }
                        this.Q4 = false;
                        this.P4 = ib5Var3;
                        ec5 renderer = ib5Var3.getRenderer();
                        this.O4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.O4 = null;
                        }
                        this.b.addView(td5Var, dve.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    td5Var = (td5) view;
                    this.Q4 = true;
                }
                if (td5Var != null) {
                }
            }
        }
        return false;
    }

    public final void C1(View view) {
        if (this.f2 == null) {
            fi5 fi5Var = new fi5(8, null, getContext(), true);
            this.f2 = fi5Var;
            fi5Var.setAlpha(0.0f);
            this.f2.setVisibility(4);
            this.f2.setShowingDuration(3000L);
            this.b.addView(this.f2, dve.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = de2.W(this.S2);
            fi5 fi5Var2 = this.f2;
            if (W) {
                fi5Var2.setText(nd6.M0(2131743085, null));
            } else {
                fi5Var2.setText(nd6.M0(2131742967, null));
            }
            this.f2.b();
        }
        this.f2.setExtraTranslationY(-hm.m);
        this.f2.c(view);
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    public final void D1() {
        be2 be2Var = this.T2;
        if (be2Var == null || be2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        be2 be2Var2 = this.T2;
        togglegroupcallsettings.call = be2Var2.h(be2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.T2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        aq3 aq3Var = Utilities.d;
        Objects.requireNonNull(aq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new vf2(aq3Var, (byte) 0), new z75(this, (byte) 1));
    }

    @Override // my0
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
        la5 la5Var;
        ya5 ya5Var;
        y85 y85Var;
        la5 la5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        la5 la5Var3;
        y85 y85Var2;
        boolean z3;
        u85 u85Var;
        ?? r0;
        ?? r8;
        be2 be2Var;
        boolean z4;
        ce2 ce2Var;
        ce2 ce2Var2;
        xa9 H;
        dj4 dj4Var;
        db5 db5Var = this;
        ya5 ya5Var2 = db5Var.I1;
        y85 y85Var3 = db5Var.T3;
        if (y85Var3 == null || (la5Var = db5Var.J1) == null || db5Var.T2 == null || db5Var.l2) {
            return;
        }
        if (y85Var3.b) {
            y85Var3.setVisibleParticipant(true);
        }
        long B1 = s67.B1(db5Var.T2.J);
        if (B1 != s67.B1(db5Var.u2) && db5Var.T2.d.f(B1) != null) {
            db5Var.u2 = db5Var.T2.J;
        }
        int childCount = la5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = la5Var.getChildAt(i8);
            xa9 H2 = la5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = db5Var.j2;
        arrayList3.clear();
        if (!v5) {
            arrayList3.addAll(db5Var.T2.f);
        } else if (y85Var3.b) {
            arrayList3.addAll(db5Var.T2.f);
            ce2 ce2Var3 = y85Var3.e;
            if (ce2Var3 != null) {
                arrayList3.remove(ce2Var3);
            }
        }
        if (la5Var.getItemAnimator() != null && !z) {
            la5Var.setItemAnimator(null);
        } else if (la5Var.getItemAnimator() == null && z) {
            la5Var.setItemAnimator(db5Var.Q1);
        }
        try {
            dj4Var = new dj4((Object) ya5Var2, (byte) 6);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    ya5Var = ya5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                ya5Var = ya5Var2;
                la5Var2 = la5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                y85Var = y85Var3;
            }
        } catch (Exception e3) {
            e = e3;
            ya5Var = ya5Var2;
            y85Var = y85Var3;
            la5Var2 = la5Var;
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
                        y85Var = y85Var3;
                    } catch (Exception e4) {
                        e = e4;
                        y85Var = y85Var3;
                    }
                    try {
                        la5Var2 = la5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        db5Var = this;
                                        ya5Var = ya5Var2;
                                        try {
                                            db5Var.y1(ya5Var2.L, ya5Var2.x, ya5Var2.d, ya5Var2.e, ya5Var2.f, ya5Var2.h, ya5Var2.n, ya5Var2.r, ya5Var2.s, ya5Var2.w, ya5Var2.H, ya5Var2.I, ya5Var2.J, ya5Var2.K, ya5Var2.y, ya5Var2.E);
                                            ya5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        db5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        ya5Var = ya5Var2;
                                        fd4.g(e, z2);
                                        ya5Var.f();
                                        ArrayList arrayList4 = db5Var.T2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = db5Var.x2;
                                        arrayList5.clear();
                                        arrayList5.addAll(db5Var.T2.g);
                                        ArrayList arrayList6 = db5Var.y2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = db5Var.z2;
                                        arrayList7.clear();
                                        arrayList7.addAll(db5Var.T2.j);
                                        ArrayList arrayList8 = db5Var.A2;
                                        arrayList8.clear();
                                        arrayList8.addAll(db5Var.T2.m);
                                        ArrayList arrayList9 = db5Var.B2;
                                        arrayList9.clear();
                                        arrayList9.addAll(db5Var.T2.l);
                                        ya5 ya5Var3 = ya5Var;
                                        db5Var.C2 = ya5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            la5Var3 = la5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            la5Var2 = la5Var3;
                                        }
                                        boolean c = y85Var.c();
                                        y85Var2 = y85Var;
                                        if (y85Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            jb5 jb5Var = db5Var.h4;
                                            u85Var = db5Var.e4;
                                            jb5Var.G(u85Var, z2);
                                            if (u85Var.getVisibility() == 0) {
                                            }
                                            if (v5) {
                                            }
                                            if (la5Var3.getVisibility() == 0) {
                                            }
                                            r0 = db5Var.S3;
                                            r0.clear();
                                            r0.addAll(db5Var.R3);
                                            while (r8 < r0.size()) {
                                            }
                                            be2Var = db5Var.T2;
                                            if (be2Var != null) {
                                            }
                                            be2 be2Var2 = db5Var.T2;
                                            if (be2Var2 != null) {
                                            }
                                            db5Var.r5.a(z4, z);
                                            if (z4 == db5Var.y4) {
                                            }
                                        }
                                        z3 = false;
                                        jb5 jb5Var2 = db5Var.h4;
                                        u85Var = db5Var.e4;
                                        jb5Var2.G(u85Var, z2);
                                        if (u85Var.getVisibility() == 0) {
                                        }
                                        if (v5) {
                                        }
                                        if (la5Var3.getVisibility() == 0) {
                                        }
                                        r0 = db5Var.S3;
                                        r0.clear();
                                        r0.addAll(db5Var.R3);
                                        while (r8 < r0.size()) {
                                        }
                                        be2Var = db5Var.T2;
                                        if (be2Var != null) {
                                        }
                                        be2 be2Var22 = db5Var.T2;
                                        if (be2Var22 != null) {
                                        }
                                        db5Var.r5.a(z4, z);
                                        if (z4 == db5Var.y4) {
                                        }
                                    }
                                    try {
                                        l08.a(db5Var.l5, true).b(dj4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        fd4.g(e, z2);
                                        ya5Var.f();
                                        ArrayList arrayList42 = db5Var.T2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = db5Var.x2;
                                        arrayList52.clear();
                                        arrayList52.addAll(db5Var.T2.g);
                                        ArrayList arrayList62 = db5Var.y2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = db5Var.z2;
                                        arrayList72.clear();
                                        arrayList72.addAll(db5Var.T2.j);
                                        ArrayList arrayList82 = db5Var.A2;
                                        arrayList82.clear();
                                        arrayList82.addAll(db5Var.T2.m);
                                        ArrayList arrayList92 = db5Var.B2;
                                        arrayList92.clear();
                                        arrayList92.addAll(db5Var.T2.l);
                                        ya5 ya5Var32 = ya5Var;
                                        db5Var.C2 = ya5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            la5Var3 = la5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            la5Var2 = la5Var3;
                                        }
                                        boolean c2 = y85Var.c();
                                        y85Var2 = y85Var;
                                        if (y85Var2.b) {
                                        }
                                        z3 = false;
                                        jb5 jb5Var22 = db5Var.h4;
                                        u85Var = db5Var.e4;
                                        jb5Var22.G(u85Var, z2);
                                        if (u85Var.getVisibility() == 0) {
                                        }
                                        if (v5) {
                                        }
                                        if (la5Var3.getVisibility() == 0) {
                                        }
                                        r0 = db5Var.S3;
                                        r0.clear();
                                        r0.addAll(db5Var.R3);
                                        while (r8 < r0.size()) {
                                        }
                                        be2Var = db5Var.T2;
                                        if (be2Var != null) {
                                        }
                                        be2 be2Var222 = db5Var.T2;
                                        if (be2Var222 != null) {
                                        }
                                        db5Var.r5.a(z4, z);
                                        if (z4 == db5Var.y4) {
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
                            ya5Var = ya5Var2;
                            fd4.g(e, z2);
                            ya5Var.f();
                            ArrayList arrayList422 = db5Var.T2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = db5Var.x2;
                            arrayList522.clear();
                            arrayList522.addAll(db5Var.T2.g);
                            ArrayList arrayList622 = db5Var.y2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = db5Var.z2;
                            arrayList722.clear();
                            arrayList722.addAll(db5Var.T2.j);
                            ArrayList arrayList822 = db5Var.A2;
                            arrayList822.clear();
                            arrayList822.addAll(db5Var.T2.m);
                            ArrayList arrayList922 = db5Var.B2;
                            arrayList922.clear();
                            arrayList922.addAll(db5Var.T2.l);
                            ya5 ya5Var322 = ya5Var;
                            db5Var.C2 = ya5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                la5Var3 = la5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                la5Var2 = la5Var3;
                            }
                            boolean c22 = y85Var.c();
                            y85Var2 = y85Var;
                            if (y85Var2.b) {
                            }
                            z3 = false;
                            jb5 jb5Var222 = db5Var.h4;
                            u85Var = db5Var.e4;
                            jb5Var222.G(u85Var, z2);
                            if (u85Var.getVisibility() == 0) {
                            }
                            if (v5) {
                            }
                            if (la5Var3.getVisibility() == 0) {
                            }
                            r0 = db5Var.S3;
                            r0.clear();
                            r0.addAll(db5Var.R3);
                            while (r8 < r0.size()) {
                            }
                            be2Var = db5Var.T2;
                            if (be2Var != null) {
                            }
                            be2 be2Var2222 = db5Var.T2;
                            if (be2Var2222 != null) {
                            }
                            db5Var.r5.a(z4, z);
                            if (z4 == db5Var.y4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        la5Var2 = la5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        ya5Var = ya5Var2;
                        fd4.g(e, z2);
                        ya5Var.f();
                        ArrayList arrayList4222 = db5Var.T2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = db5Var.x2;
                        arrayList5222.clear();
                        arrayList5222.addAll(db5Var.T2.g);
                        ArrayList arrayList6222 = db5Var.y2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = db5Var.z2;
                        arrayList7222.clear();
                        arrayList7222.addAll(db5Var.T2.j);
                        ArrayList arrayList8222 = db5Var.A2;
                        arrayList8222.clear();
                        arrayList8222.addAll(db5Var.T2.m);
                        ArrayList arrayList9222 = db5Var.B2;
                        arrayList9222.clear();
                        arrayList9222.addAll(db5Var.T2.l);
                        ya5 ya5Var3222 = ya5Var;
                        db5Var.C2 = ya5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            la5Var3 = la5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            la5Var2 = la5Var3;
                        }
                        boolean c222 = y85Var.c();
                        y85Var2 = y85Var;
                        if (y85Var2.b) {
                        }
                        z3 = false;
                        jb5 jb5Var2222 = db5Var.h4;
                        u85Var = db5Var.e4;
                        jb5Var2222.G(u85Var, z2);
                        if (u85Var.getVisibility() == 0) {
                        }
                        if (v5) {
                        }
                        if (la5Var3.getVisibility() == 0) {
                        }
                        r0 = db5Var.S3;
                        r0.clear();
                        r0.addAll(db5Var.R3);
                        while (r8 < r0.size()) {
                        }
                        be2Var = db5Var.T2;
                        if (be2Var != null) {
                        }
                        be2 be2Var22222 = db5Var.T2;
                        if (be2Var22222 != null) {
                        }
                        db5Var.r5.a(z4, z);
                        if (z4 == db5Var.y4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    y85Var = y85Var3;
                    la5Var2 = la5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                ya5Var = ya5Var2;
                arrayList = arrayList3;
                i2 = i7;
                y85Var = y85Var3;
                la5Var2 = la5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            ya5Var = ya5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            y85Var = y85Var3;
            la5Var2 = la5Var;
            fd4.g(e, z2);
            ya5Var.f();
            ArrayList arrayList42222 = db5Var.T2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = db5Var.x2;
            arrayList52222.clear();
            arrayList52222.addAll(db5Var.T2.g);
            ArrayList arrayList62222 = db5Var.y2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = db5Var.z2;
            arrayList72222.clear();
            arrayList72222.addAll(db5Var.T2.j);
            ArrayList arrayList82222 = db5Var.A2;
            arrayList82222.clear();
            arrayList82222.addAll(db5Var.T2.m);
            ArrayList arrayList92222 = db5Var.B2;
            arrayList92222.clear();
            arrayList92222.addAll(db5Var.T2.l);
            ya5 ya5Var32222 = ya5Var;
            db5Var.C2 = ya5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                la5Var3 = la5Var2;
                if (i5 < i4) {
                }
                i5++;
                la5Var2 = la5Var3;
            }
            boolean c2222 = y85Var.c();
            y85Var2 = y85Var;
            if (y85Var2.b) {
            }
            z3 = false;
            jb5 jb5Var22222 = db5Var.h4;
            u85Var = db5Var.e4;
            jb5Var22222.G(u85Var, z2);
            if (u85Var.getVisibility() == 0) {
            }
            if (v5) {
            }
            if (la5Var3.getVisibility() == 0) {
            }
            r0 = db5Var.S3;
            r0.clear();
            r0.addAll(db5Var.R3);
            while (r8 < r0.size()) {
            }
            be2Var = db5Var.T2;
            if (be2Var != null) {
            }
            be2 be2Var222222 = db5Var.T2;
            if (be2Var222222 != null) {
            }
            db5Var.r5.a(z4, z);
            if (z4 == db5Var.y4) {
            }
        }
        ArrayList arrayList422222 = db5Var.T2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            db5Var.R1.g1(i2, view.getTop() - la5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = db5Var.x2;
        arrayList522222.clear();
        arrayList522222.addAll(db5Var.T2.g);
        ArrayList arrayList622222 = db5Var.y2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = db5Var.z2;
        arrayList722222.clear();
        arrayList722222.addAll(db5Var.T2.j);
        ArrayList arrayList822222 = db5Var.A2;
        arrayList822222.clear();
        arrayList822222.addAll(db5Var.T2.m);
        ArrayList arrayList922222 = db5Var.B2;
        arrayList922222.clear();
        arrayList922222.addAll(db5Var.T2.l);
        ya5 ya5Var322222 = ya5Var;
        db5Var.C2 = ya5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            la5Var3 = la5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = la5Var3.getChildAt(i5);
            if (((childAt2 instanceof td5) || (childAt2 instanceof lb5)) && (H = la5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof td5) {
                    ((td5) childAt2).setDrawDivider(H.b() != ya5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((lb5) childAt2).setDrawDivider(H.b() != ya5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            la5Var2 = la5Var3;
        }
        boolean c22222 = y85Var.c();
        y85Var2 = y85Var;
        if (y85Var2.b && (ce2Var2 = y85Var2.e) != null && !be2.E(ce2Var2.a, ce2Var2.b, db5Var.T2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                db5Var.W0(null);
            } else if (c22222) {
                z3 = false;
                db5Var.W0((ce2) arrayList2.get(0));
            }
            jb5 jb5Var222222 = db5Var.h4;
            u85Var = db5Var.e4;
            jb5Var222222.G(u85Var, z2);
            if (u85Var.getVisibility() == 0) {
                hm.V3(u85Var);
            }
            if (v5) {
                db5Var.g4.I(db5Var.f4, z2);
            }
            if (la5Var3.getVisibility() == 0) {
                hm.V3(la5Var3);
            }
            r0 = db5Var.S3;
            r0.clear();
            r0.addAll(db5Var.R3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((ec5) r0.get(r8)).j(z2);
            }
            be2Var = db5Var.T2;
            if (be2Var != null && y85Var2.b && (ce2Var = y85Var2.e) != null) {
                be2Var.d.f(s67.B1(ce2Var.a.peer));
            }
            be2 be2Var2222222 = db5Var.T2;
            z4 = (be2Var2222222 != null || be2Var2222222.f.isEmpty()) ? z3 : z2;
            db5Var.r5.a(z4, z);
            if (z4 == db5Var.y4) {
                db5Var.y4 = z4;
                if (v5) {
                    db5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        jb5 jb5Var2222222 = db5Var.h4;
        u85Var = db5Var.e4;
        jb5Var2222222.G(u85Var, z2);
        if (u85Var.getVisibility() == 0) {
        }
        if (v5) {
        }
        if (la5Var3.getVisibility() == 0) {
        }
        r0 = db5Var.S3;
        r0.clear();
        r0.addAll(db5Var.R3);
        while (r8 < r0.size()) {
        }
        be2Var = db5Var.T2;
        if (be2Var != null) {
            be2Var.d.f(s67.B1(ce2Var.a.peer));
        }
        be2 be2Var22222222 = db5Var.T2;
        if (be2Var22222222 != null) {
        }
        db5Var.r5.a(z4, z);
        if (z4 == db5Var.y4) {
        }
    }

    public final void E1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        be2 be2Var = this.T2;
        npc npcVar = this.u1;
        npc npcVar2 = this.q1;
        npc npcVar3 = this.s1;
        npc npcVar4 = this.p1;
        npc npcVar5 = this.r1;
        npc npcVar6 = this.t1;
        npc npcVar7 = this.v1;
        l85 l85Var = this.o1;
        boolean z7 = false;
        if (be2Var == null || be2Var.k()) {
            l85Var.c(npcVar7, this.O2 > 0.1f, z);
            l85Var.c(npcVar6, this.O2 > 0.1f, z);
            l85Var.c(npcVar3, this.O2 > 0.1f, z);
            l85Var.c(npcVar5, false, z);
            l85Var.c(npcVar4, false, z);
            l85Var.c(npcVar2, false, z);
            l85Var.c(npcVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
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
        l85Var.c(npcVar7, true, z);
        l85Var.c(npcVar6, true, z);
        l85Var.c(npcVar5, z4, z);
        l85Var.c(npcVar4, z7, z);
        l85Var.c(npcVar3, z3, z);
        l85Var.c(npcVar2, z5, z);
        l85Var.c(npcVar, z2, z);
    }

    public final void F0(kb5 kb5Var, boolean z) {
        if (this.J) {
            return;
        }
        if (!z) {
            if (kb5Var.getRenderer() != null) {
                kb5Var.getRenderer().setPrimaryView(null);
                kb5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (kb5Var.getRenderer() == null) {
            kb5Var.setRenderer(ec5.c(this.R3, this.T3, kb5Var, null, null, kb5Var.getParticipant(), this.T2, this));
        }
    }

    public final void F1() {
        be2 be2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        be2 be2Var2 = this.T2;
        r7 r7Var = this.b3;
        r7 r7Var2 = this.d3;
        if (be2Var2 == null || be2Var2.k()) {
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
        TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(a1()));
        if (N0 != null) {
            this.S2 = N0;
        }
        boolean y = de2.y(3, this.S2);
        a8 a8Var = this.e3;
        if (y || (((!de2.T(this.S2) || ((chat2 = this.S2) != null && chat2.megagroup)) && (de2.t0(this.S2) || de2.y(3, this.S2))) || (de2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && de2.t0(chat)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        be2 be2Var3 = this.T2;
        a8 a8Var2 = this.t3;
        a8 a8Var3 = this.s3;
        if (be2Var3 == null || (groupCall2 = be2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.T2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
        be2 be2Var4 = this.T2;
        a8 a8Var4 = this.h3;
        if (be2Var4 == null || be2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(rha.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(nd6.M0(rha.E0 ? 2131742900 : 2131742901, null));
        be2 be2Var5 = this.T2;
        int i = (be2Var5 == null || be2Var5.k() || !DictationAsr.G()) ? 8 : 0;
        a8 a8Var5 = this.i3;
        a8Var5.setVisibility(i);
        boolean a = sa6.a();
        this.j3.a(a, false);
        a8Var5.setSubtext(nd6.M0(a ? 2131744932 : 2131744933, null));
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
            za5 za5Var = this.W2;
            za5Var.f = z;
            za5Var.d = 1.0f;
            za5Var.invalidateSelf();
            boolean z2 = this.T2.w;
            r75 r75Var = this.x3;
            if (z2) {
                if (r75Var == null) {
                    r75 r75Var2 = new r75(this, (byte) 6);
                    this.x3 = r75Var2;
                    hm.d3(r75Var2, 1000L);
                }
                a8Var8.setText(nd6.M0(2131742943, null));
            } else {
                if (r75Var != null) {
                    hm.r(r75Var);
                    this.x3 = null;
                }
                a8Var8.setText(nd6.M0(2131742968, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(nd6.M0(2131743056, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(nd6.M0(2131743054, null), R.drawable.msg_screencast_off, null);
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
                a8Var9.j(nd6.M0(2131743054, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(nd6.M0(2131743054, null));
            } else {
                a8Var9.j(nd6.M0(2131743056, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(nd6.M0(2131743056, null));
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
        r7Var.Q(4, (h1() && ((be2Var = this.T2) == null || (groupCall = be2Var.b) == null || !groupCall.creator)) ? false : true);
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
            long B1 = s67.B1(this.u2);
            boolean D = fh3.D(B1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? ye7.t1(i2).Y1(Long.valueOf(B1)) : ye7.t1(i2).N0(Long.valueOf(-B1)));
        }
        TLRPC.Chat chat3 = this.S2;
        if (chat3 == null || de2.W(chat3) || !j1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.a3;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != hm.L(96.0f)) {
            layoutParams.rightMargin = hm.L(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.u3.getLayoutParams()).rightMargin = 0;
        this.H1.setTitleRightMargin(hm.L(48.0f) << 1);
    }

    public final int G0() {
        la5 la5Var = this.J1;
        int childCount = la5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = la5Var.getChildAt(i2);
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
        la5 la5Var = this.J1;
        int childCount = la5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(la5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : la5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - hm.L(14.0f)));
        float L = f + hm.L(14.0f) + a.getCurrentActionBarHeight();
        w95 w95Var = this.H1;
        Object tag = w95Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                w95Var.setTag(num);
                animatorSet = this.a2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.a2 = null;
                }
                A0(w95Var.getTag() != null);
                ViewPropertyAnimator duration = w95Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -hm.L(14.0f)).setDuration(300L);
                r53 r53Var = r53.f;
                duration.setInterpolator(r53Var).start();
                w95Var.getTitleTextView().animate().translationY(!z ? 0.0f : hm.L(23.0f)).setDuration(300L).setInterpolator(r53Var).start();
                objectAnimator = this.J4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.J4.cancel();
                }
                yoa subtitleTextView = w95Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<yoa, Float>) property, w95Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : hm.L(20.0f));
                this.J4 = ofFloat;
                ofFloat.setDuration(300L);
                this.J4.setInterpolator(r53Var);
                this.J4.addListener(new kg4((byte) 4, this, z));
                this.J4.start();
                objectAnimator2 = this.K4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w95Var.getAdditionalSubtitleTextView(), (Property<yoa, Float>) property, !z ? 0.0f : hm.L(20.0f));
                this.K4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.K4.setInterpolator(r53Var);
                this.K4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.a2 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.a2;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(w95Var, (Property<w95, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.G1, (Property<r85, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Z1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.a2.addListener(new ba5(this, b));
                this.a2.start();
                this.T3.w.setClickable(z || u5);
            }
        } else if (tag != null) {
            num = null;
            w95Var.setTag(num);
            animatorSet = this.a2;
            if (animatorSet != null) {
            }
            A0(w95Var.getTag() != null);
            ViewPropertyAnimator duration2 = w95Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -hm.L(14.0f)).setDuration(300L);
            r53 r53Var2 = r53.f;
            duration2.setInterpolator(r53Var2).start();
            w95Var.getTitleTextView().animate().translationY(!z ? 0.0f : hm.L(23.0f)).setDuration(300L).setInterpolator(r53Var2).start();
            objectAnimator = this.J4;
            if (objectAnimator != null) {
            }
            yoa subtitleTextView2 = w95Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<yoa, Float>) property3, w95Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : hm.L(20.0f));
            this.J4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.J4.setInterpolator(r53Var2);
            this.J4.addListener(new kg4((byte) 4, this, z));
            this.J4.start();
            objectAnimator2 = this.K4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(w95Var.getAdditionalSubtitleTextView(), (Property<yoa, Float>) property3, !z ? 0.0f : hm.L(20.0f));
            this.K4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.K4.setInterpolator(r53Var2);
            this.K4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.a2 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.a2;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(w95Var, (Property<w95, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.G1, (Property<r85, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Z1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.a2.addListener(new ba5(this, b));
            this.a2.start();
            this.T3.w.setClickable(z || u5);
        }
        if (this.s2 != L) {
            z1(L);
        }
    }

    @Override // my0
    public final void H() {
        LaunchActivity launchActivity;
        be2 be2Var;
        be2 be2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.R3;
        ArrayList arrayList2 = this.S3;
        y85 y85Var = this.T3;
        if (y85Var != null) {
            if (this.i4 != null) {
                this.J1.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ec5) arrayList2.get(i)).f();
                y85Var.removeView((View) arrayList2.get(i));
                ((ec5) arrayList2.get(i)).e();
                ((ec5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (y85Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(y85Var);
            }
        }
        sa6 sa6Var = this.l3;
        if (sa6Var.d) {
            sa6Var.d = false;
            Thread thread = sa6Var.e;
            if (thread != null) {
                thread.interrupt();
                sa6Var.e = null;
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
        mc5.k(getContext());
        be2 be2Var3 = this.T2;
        if (be2Var3 != null) {
            ArrayList arrayList3 = be2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            be2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.o2 || (launchActivity = this.b2) == null || launchActivity.isFinishing() || (be2Var = this.T2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.b2;
        k5 k5Var = this.n1;
        long j = be2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (be2Var2 = sharedInstance.groupCall) == null || (groupCall = be2Var2.b) == null || groupCall.id != j) {
            op7.e().a(new ca5(j, launchActivity2, k5Var), op7.u2);
        } else {
            T0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final boolean H0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return de2.w(14, this.S2);
        }
        be2 be2Var = this.T2;
        return (be2Var == null || (groupCall = be2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void H1() {
        be2 be2Var;
        if (this.l3 != null) {
            int i = 0;
            boolean z = sa6.a() && (be2Var = this.T2) != null && !be2Var.k() && s5 == this;
            sa6 sa6Var = this.l3;
            if (!z) {
                if (sa6Var.d) {
                    sa6 sa6Var2 = this.l3;
                    if (sa6Var2.d) {
                        sa6Var2.d = false;
                        Thread thread = sa6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            sa6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    va6 va6Var = this.k3;
                    va6Var.getClass();
                    ArrayList arrayList = new ArrayList(va6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ua6 ua6Var = (ua6) obj;
                        va6Var.a.remove(ua6Var);
                        va6Var.removeView(ua6Var);
                    }
                    return;
                }
                return;
            }
            if (sa6Var.d) {
                return;
            }
            final sa6 sa6Var3 = this.l3;
            Context context = getContext();
            int i2 = this.n1.a;
            TLRPC.Chat chat = this.S2;
            long j = chat != null ? -chat.id : 0L;
            if (sa6Var3.d) {
                return;
            }
            sa6Var3.d = true;
            final wn3 X = DictationAsr.X(po3.c(context, j));
            boolean y = DictationAsr.y();
            sa6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    DictationLid.a(context);
                }
            }
            StringBuilder sb = new StringBuilder("live captions: ");
            sb.append(X);
            ht2.x(sb, sa6Var3.c ? ", tinylid" : "", "Dictation");
            DictationAsr.k0((un3) X.b, false, new vn3() { // from class: pa6
                @Override // vn3
                public final void a(boolean z2) {
                    sa6 sa6Var4 = sa6.this;
                    wn3 wn3Var = X;
                    if (sa6Var4.d) {
                        if (!z2) {
                            sa6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new x56(sa6Var4, wn3Var, (byte) 5), "LiveCaptions");
                        sa6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void I0() {
        if (this.K3) {
            this.K3 = false;
            hm.r(this.q4);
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
        cb5[] cb5VarArr;
        boolean z3;
        cb5 cb5Var;
        cb5 cb5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!j1() && this.z3 == i && z) {
            return;
        }
        String str2 = "";
        q49 q49Var = this.D2;
        if (i == 7) {
            M0 = nd6.M0(2131743013, null);
            K5 = q49Var.K(op7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = nd6.M0(2131742937, null);
                        str2 = nd6.M0(2131742921, null);
                        byte b2 = this.z3;
                        if (b2 == 3) {
                            int i3 = q49Var.f;
                            K3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? q49Var.K(99) : false;
                        } else if (b2 == 5) {
                            K3 = q49Var.K(404);
                        } else if (b2 == 7) {
                            K3 = q49Var.K(376);
                        } else if (b2 == 6) {
                            K3 = q49Var.K(op7.L3);
                        } else if (b2 == 2) {
                            K4 = q49Var.K(36);
                        } else {
                            K3 = q49Var.K(99);
                        }
                    } else if (i == 1) {
                        M0 = nd6.M0(h1() ? 2131742852 : 2131742851, null);
                        K3 = q49Var.K(this.z3 == 4 ? 99 : 69);
                    } else if (h1() && i == 2) {
                        M0 = nd6.M0(2131742911, null);
                        K3 = q49Var.K(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || H0()) ? false : true;
                            byte b3 = this.z3;
                            if (z6) {
                                K2 = b3 == 7 ? q49Var.K(op7.h5) : b3 == 6 ? q49Var.K(op7.w4) : b3 == 1 ? q49Var.K(op7.C2) : q49Var.K(op7.R1);
                            } else if (b3 == 5) {
                                K2 = q49Var.K(404);
                            } else if (b3 == 7) {
                                K2 = q49Var.K(376);
                            } else {
                                if (b3 != 6) {
                                    K = (b3 == 2 || b3 == 4) ? q49Var.K(36) : q49Var.K(99);
                                    if (i != 3) {
                                        M0 = nd6.M0(2131751742, null);
                                    } else {
                                        M0 = nd6.M0(2131742911, null);
                                        str2 = nd6.M0(2131742910, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String y = !TextUtils.isEmpty(str) ? te4.y(M0, " ", str) : M0;
                                    npc npcVar = this.v1;
                                    npcVar.setContentDescription(y);
                                    npcVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    m85 m85Var = this.w1;
                                    if (z) {
                                        if (K) {
                                            if (i == 5) {
                                                q49Var.H(376);
                                            } else if (i == 7) {
                                                q49Var.H(op7.C2);
                                            } else if (i == 6) {
                                                q49Var.H(op7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.z3;
                                                if (b4 == 5) {
                                                    q49Var.H(376);
                                                } else if (b4 == 7) {
                                                    q49Var.H(op7.O5);
                                                } else if (b4 == 6) {
                                                    q49Var.H(op7.f3);
                                                } else if (b4 == 2) {
                                                    q49Var.H(0);
                                                    i2 = 0;
                                                    m85Var.d();
                                                    m85Var.setVisibility(i2);
                                                    this.z3 = i;
                                                } else {
                                                    q49Var.H(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.z3 == 2 && h1())) {
                                                    i2 = 0;
                                                    q49Var.H(this.z3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    q49Var.H(99);
                                                } else {
                                                    byte b5 = this.z3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            q49Var.H(op7.w4);
                                                        } else if (b5 == 6) {
                                                            q49Var.H(op7.L3);
                                                        } else if (b5 == 1) {
                                                            q49Var.H(op7.R1);
                                                        } else {
                                                            q49Var.H(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        q49Var.H(376);
                                                    } else if (b5 == 7) {
                                                        q49Var.H(op7.O5);
                                                    } else if (b5 == 6) {
                                                        q49Var.H(op7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        q49Var.H(0);
                                                    } else {
                                                        q49Var.H(69);
                                                    }
                                                }
                                                m85Var.d();
                                                m85Var.setVisibility(i2);
                                                this.z3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        m85Var.d();
                                        m85Var.setVisibility(i2);
                                        this.z3 = i;
                                    } else {
                                        this.z3 = i;
                                        q49Var.I(q49Var.f - 1, false, true);
                                        m85Var.setVisibility(0);
                                    }
                                    npcVar.invalidate();
                                    b = this.z3;
                                    cb5VarArr = this.D3;
                                    if (cb5VarArr[b] == null) {
                                        cb5VarArr[b] = new cb5(b);
                                        byte b6 = this.z3;
                                        if (b6 == 3) {
                                            cb5VarArr[b6].g = null;
                                        } else {
                                            boolean i1 = i1(b6);
                                            byte b7 = this.z3;
                                            if (i1) {
                                                cb5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{brb.w0(null, brb.Zh, false), brb.w0(null, brb.bi, false), brb.w0(null, brb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    cb5 cb5Var3 = cb5VarArr[b7];
                                                    z3 = false;
                                                    cb5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{brb.w0(null, brb.Ah, false), brb.w0(null, brb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    cb5Var = cb5VarArr[this.z3];
                                                    cb5Var2 = this.G3;
                                                    if (cb5Var == cb5Var2) {
                                                        this.F3 = cb5Var2;
                                                        this.G3 = cb5Var;
                                                        if (cb5Var2 == null || !z) {
                                                            this.E3 = 1.0f;
                                                            this.F3 = null;
                                                        } else {
                                                            this.E3 = 0.0f;
                                                        }
                                                    } else {
                                                        cb5Var = cb5Var2;
                                                    }
                                                    if (!z) {
                                                        if (cb5Var != null) {
                                                            byte b8 = cb5Var.i;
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
                                                cb5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{brb.w0(null, brb.wh, false), brb.w0(null, brb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    cb5Var = cb5VarArr[this.z3];
                                    cb5Var2 = this.G3;
                                    if (cb5Var == cb5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.o1.invalidate();
                                }
                                K2 = q49Var.K(op7.L3);
                            }
                            K = K2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            npc npcVar2 = this.v1;
                            npcVar2.setContentDescription(y);
                            npcVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            m85 m85Var2 = this.w1;
                            if (z) {
                            }
                            npcVar2.invalidate();
                            b = this.z3;
                            cb5VarArr = this.D3;
                            if (cb5VarArr[b] == null) {
                            }
                            z3 = false;
                            cb5Var = cb5VarArr[this.z3];
                            cb5Var2 = this.G3;
                            if (cb5Var == cb5Var2) {
                            }
                            if (!z) {
                            }
                            this.o1.invalidate();
                        }
                        M0 = nd6.M0(2131742907, null);
                        str2 = nd6.M0(2131742908, null);
                        K3 = q49Var.K(op7.R1);
                    }
                    K = K3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    npc npcVar22 = this.v1;
                    npcVar22.setContentDescription(y);
                    npcVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    m85 m85Var22 = this.w1;
                    if (z) {
                    }
                    npcVar22.invalidate();
                    b = this.z3;
                    cb5VarArr = this.D3;
                    if (cb5VarArr[b] == null) {
                    }
                    z3 = false;
                    cb5Var = cb5VarArr[this.z3];
                    cb5Var2 = this.G3;
                    if (cb5Var == cb5Var2) {
                    }
                    if (!z) {
                    }
                    this.o1.invalidate();
                }
                M0 = nd6.M0(2131742950, null);
                K4 = q49Var.K(377);
                K = K4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                npc npcVar222 = this.v1;
                npcVar222.setContentDescription(y);
                npcVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                m85 m85Var222 = this.w1;
                if (z) {
                }
                npcVar222.invalidate();
                b = this.z3;
                cb5VarArr = this.D3;
                if (cb5VarArr[b] == null) {
                }
                z3 = false;
                cb5Var = cb5VarArr[this.z3];
                cb5Var2 = this.G3;
                if (cb5Var == cb5Var2) {
                }
                if (!z) {
                }
                this.o1.invalidate();
            }
            M0 = nd6.M0(2131742958, null);
            K5 = q49Var.K(op7.O5);
        }
        str = "";
        K = K5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        npc npcVar2222 = this.v1;
        npcVar2222.setContentDescription(y);
        npcVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        m85 m85Var2222 = this.w1;
        if (z) {
        }
        npcVar2222.invalidate();
        b = this.z3;
        cb5VarArr = this.D3;
        if (cb5VarArr[b] == null) {
        }
        z3 = false;
        cb5Var = cb5VarArr[this.z3];
        cb5Var2 = this.G3;
        if (cb5Var == cb5Var2) {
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
            e95 e95Var = this.U3;
            if (e95Var.getVisibility() == 0 && e95Var.getAlpha() == 1.0f) {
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
        be2 be2Var = this.T2;
        int i = currentTime - be2Var.b.record_start_date;
        boolean z = be2Var.w;
        a8 a8Var = this.n3;
        if (z) {
            a8Var.setSubtext(hm.g0(i, false, false));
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
        r95 r95Var = this.K1;
        if ((r95Var == null || this.T2 != null) && this.Q2 == null) {
            this.P2 = 1.0f;
            this.O2 = 1.0f;
            if (r95Var == null) {
                return;
            }
        }
        if (!z) {
            q85 q85Var = this.o4;
            hm.r(q85Var);
            q85Var.run();
            be2 be2Var = this.T2;
            la5 la5Var = this.J1;
            if (be2Var == null || be2Var.k()) {
                la5Var.setVisibility(4);
            } else {
                la5Var.setVisibility(0);
            }
            boolean W = de2.W(this.S2);
            a8 a8Var = this.r3;
            if (W) {
                a8Var.setText(nd6.M0(2131743108, null));
            } else {
                a8Var.setText(nd6.M0(2131743015, null));
            }
        }
        float f2 = this.O2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (r53.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.P2 = 1.0f;
            f = 1.0f;
        } else {
            r53 r53Var = r53.f;
            this.P2 = r53Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * r53Var.getInterpolation(this.O2 / 0.6f);
            f = this.O2 / 0.6f;
        }
        E1(true);
        float f3 = 1.0f - f;
        r95Var.setAlpha(f3);
        this.N1.setAlpha(f);
        this.P1.setAlpha(f);
        ka5 ka5Var = this.O1;
        ka5Var.setAlpha(f);
        ka5Var.setScaleX(interpolation);
        ka5Var.setScaleY(interpolation);
        p95 p95Var = this.M1;
        p95Var.setScaleX(f3);
        p95Var.setScaleY(f3);
        p95Var.setAlpha(f3);
        this.L1.setAlpha(f3);
        this.b3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != r95Var.getVisibility()) {
            r95Var.setVisibility(i);
            p95Var.setVisibility(i);
        }
    }

    public final void L0() {
        float f = this.w3.b.a;
        int i = f > 0.0f ? 0 : 8;
        l95 l95Var = this.y1;
        l95Var.setAlpha(f);
        k95 k95Var = this.z1;
        k95Var.setAlpha(f);
        if (l95Var.getVisibility() != i) {
            l95Var.setVisibility(i);
            k95Var.setVisibility(i);
            if (i == 8) {
                i95 i95Var = this.A1;
                if (i95Var.isFocused()) {
                    i95Var.clearFocus();
                }
            }
        }
    }

    public final void L1(boolean z) {
        npc npcVar = this.s1;
        if (npcVar == null || npcVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l85 l85Var = this.o1;
        if (sharedInstance == null) {
            npcVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, nd6.M0(2131743057, null), false, z);
            boolean z2 = de2.t0(this.S2) || (de2.N(this.S2) && de2.w(3, this.S2));
            eb5 eb5Var = (eb5) l85Var.c.get(npcVar);
            if (eb5Var != null) {
                eb5Var.d.a(z2, z);
                npcVar.setEnabled(z2);
            }
            npcVar.b(true, false);
            return;
        }
        eb5 eb5Var2 = (eb5) l85Var.c.get(npcVar);
        if (eb5Var2 != null) {
            eb5Var2.d.a(true, z);
            npcVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            npcVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, nd6.M0(2131743123, null), false, z);
        } else if (z4) {
            npcVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, nd6.M0(2131742859, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            npcVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, nd6.M0(2131743121, null), false, z);
        } else {
            npcVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, nd6.M0(2131742859, null), false, z);
        }
        npcVar.b(z4, z);
        Z0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.T1 != i) {
            this.T1 = i;
            hm.L3(this.U1, i);
        }
        npc npcVar2 = this.q1;
        if (npcVar2.getVisibility() == 0) {
            npcVar2.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
            npcVar2.b(Z0() != 1, z);
        }
    }

    public final void M0() {
        x69 x69Var = this.D1;
        if (x69Var != null) {
            float f = this.w3.b.a * this.p5.e;
            x69Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.D1.getVisibility() != i) {
                this.D1.setVisibility(i);
                if (i == 8) {
                    this.D1.k();
                }
            }
            x69 x69Var2 = this.D1;
            if (x69Var2.O0 || f != 1.0f) {
                return;
            }
            x69Var2.O0 = true;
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
        npc npcVar;
        npc npcVar2;
        npc npcVar3;
        boolean z10;
        be2 be2Var = this.T2;
        npc npcVar4 = this.t1;
        int i3 = 6;
        if (be2Var == null || be2Var.k()) {
            if (H0()) {
                i3 = 5;
            } else if (this.T2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            I1(i3, z);
            npcVar4.c(R.drawable.calls_decline, -1, brb.w0(null, brb.uh, false), 0.3f, false, nd6.M0(2131751974, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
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
                y85 y85Var = this.T3;
                int i6 = i5 + ((y85Var == null && y85Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.h2 | 2) == (i6 | 2);
                this.h2 = i6;
                boolean z11 = z3;
                npc npcVar5 = this.r1;
                if (z5) {
                    npcVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, nd6.M0(2131743109, null), !z11, z);
                    npcVar5.b(true, false);
                }
                npc npcVar6 = this.p1;
                if (i2 != 0) {
                    npcVar6.c(0, -1, 0, 1.0f, true, nd6.M0(2131743026, null), false, false);
                    npcVar6.b(true, false);
                }
                npc npcVar7 = this.q1;
                if (z8) {
                    npcVar = npcVar6;
                    npcVar2 = npcVar5;
                    npcVar3 = npcVar7;
                    z10 = z;
                } else {
                    Z0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.T1 != i7) {
                        this.T1 = i7;
                        hm.L3(this.U1, i7);
                    }
                    npcVar2 = npcVar5;
                    npcVar = npcVar6;
                    npcVar7.c(0, -1, 0, 1.0f, true, X0(Z0()), false, z);
                    npcVar3 = npcVar7;
                    z10 = z;
                    npcVar3.b(Z0() != 1, z10);
                }
                npc npcVar8 = npcVar3;
                npcVar4.c(R.drawable.calls_decline, -1, brb.w0(null, brb.uh, false), 0.3f, false, nd6.M0(2131742984, null), false, false);
                if (z9 && z6) {
                    L1(false);
                }
                npcVar2.d(true, z10);
                npcVar.d(true, z10);
                npcVar8.d(true, z10);
            }
        }
        if (this.v2 != null) {
            d1().k(0L, 37, this.v2, this.S2, null, null);
            this.v2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.T2.d.f(s67.B1(this.u2));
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
        y85 y85Var2 = this.T3;
        int i62 = i52 + ((y85Var2 == null && y85Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.h2 | 2) == (i62 | 2)) {
        }
        this.h2 = i62;
        boolean z112 = z3;
        npc npcVar52 = this.r1;
        if (z5) {
        }
        npc npcVar62 = this.p1;
        if (i2 != 0) {
        }
        npc npcVar72 = this.q1;
        if (z8) {
        }
        npc npcVar82 = npcVar3;
        npcVar4.c(R.drawable.calls_decline, -1, brb.w0(null, brb.uh, false), 0.3f, false, nd6.M0(2131742984, null), false, false);
        if (z9) {
            L1(false);
        }
        npcVar2.d(true, z10);
        npcVar.d(true, z10);
        npcVar82.d(true, z10);
    }

    public final void N0() {
        boolean z = v5;
        l85 l85Var = this.o1;
        if (z) {
            l85Var.setTranslationX(0.0f);
            l85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fn0 fn0Var = this.o5;
        if (z2) {
            l85Var.setTranslationX(fn0Var.e * hm.L(94.0f));
            l85Var.setTranslationY(0.0f);
        } else {
            l85Var.setTranslationX(0.0f);
            l85Var.setTranslationY(fn0Var.e * hm.L(94.0f));
        }
    }

    public final void N1() {
        boolean z;
        TLRPC.Chat N0;
        TLRPC.User user;
        w95 w95Var = this.H1;
        if (w95Var == null || this.T2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.T2.P.m(); i2++) {
            long j = this.T2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.P.f(j);
            if (!groupCallParticipant.self) {
                y85 y85Var = this.T3;
                y85Var.getClass();
                if (y85Var.x.get(s67.B1(groupCallParticipant.peer)) <= 0 && this.r4.get(j, 0) != 1) {
                    long B1 = s67.B1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (B1 > 0) {
                            user = ye7.t1(i3).Y1(Long.valueOf(B1));
                            N0 = null;
                        } else {
                            N0 = ye7.t1(i3).N0(Long.valueOf(B1));
                            user = null;
                        }
                        if (user != null || N0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(nec.k(user, true), new bbc(hm.o()), 0);
                            } else {
                                spannableStringBuilder.append(N0.title, new bbc(hm.o()), 0);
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
            String J0 = nd6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            w95Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        w95Var.getSubtitleTextView().k(nd6.G(this.T2.b.participants_count + ((this.I1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), j1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.m4) {
            this.m4 = z;
            w95Var.invalidate();
            w95Var.getSubtitleTextView().setPivotX(0.0f);
            w95Var.getSubtitleTextView().setPivotY(w95Var.getMeasuredHeight() >> 1);
            w95Var.getSubtitleTextView().animate().scaleX(this.m4 ? 0.98f : 1.0f).scaleY(this.m4 ? 0.9f : 1.0f).alpha(this.m4 ? 0.0f : 1.0f).setDuration(150L);
            hm.R3(w95Var.getAdditionalSubtitleTextView(), this.m4);
        }
    }

    public final void O0() {
        boolean z = v5;
        u85 u85Var = this.e4;
        if (z) {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = u5;
        fn0 fn0Var = this.o5;
        if (z2) {
            u85Var.setTranslationX(fn0Var.e * hm.L(94.0f));
            u85Var.setTranslationY(0.0f);
        } else {
            u85Var.setTranslationX(0.0f);
            u85Var.setTranslationY(fn0Var.e * hm.L(94.0f));
        }
    }

    public final void O1(boolean z) {
        be2 be2Var = this.T2;
        p85 p85Var = this.X2;
        if (be2Var == null) {
            if (de2.W(this.S2)) {
                p85Var.b(nd6.M0(2131743082, null), z);
                return;
            } else {
                p85Var.b(nd6.M0(2131742961, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(be2Var.b.title);
        w95 w95Var = this.H1;
        if (isEmpty) {
            TLRPC.Chat chat = this.S2;
            if (chat != null && !chat.title.equals(w95Var.getTitle())) {
                TLRPC.Chat chat2 = this.S2;
                w95 w95Var2 = this.H1;
                if (z) {
                    w95Var2.O(chat2.title, true, 180L, null);
                    w95Var.getTitleTextView().setOnClickListener(new p75(this, (byte) 8));
                } else {
                    w95Var2.setTitle(chat2.title);
                }
                if (!de2.W(this.S2)) {
                    p85Var.b(nd6.M0(2131742926, null), z);
                } else if (j1()) {
                    p85Var.b(this.S2.title, z);
                } else {
                    p85Var.b(nd6.M0(2131743067, null), z);
                }
            } else if (this.S2 == null) {
                w95Var.setTitle(nd6.M0(2131751756, null));
                p85Var.b(nd6.M0(2131751756, null), z);
            }
        } else if (!this.T2.b.title.equals(w95Var.getTitle())) {
            be2 be2Var2 = this.T2;
            w95 w95Var3 = this.H1;
            if (z) {
                w95Var3.O(be2Var2.b.title, true, 180L, null);
                w95Var.getTitleTextView().setOnClickListener(new p75(this, (byte) 7));
            } else {
                w95Var3.setTitle(be2Var2.b.title);
            }
            p85Var.b(this.T2.b.title, z);
        }
        yoa titleTextView = w95Var.getTitleTextView();
        if (!this.T2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                p85Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                p85Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new ab5(titleTextView));
            TextView textView = p85Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ab5(textView), (Drawable) null);
            TextView nextTextView = p85Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ab5(nextTextView), (Drawable) null);
        }
    }

    public final void P0() {
        int i;
        float f = this.q5.f;
        d6d d6dVar = this.w3;
        float R1 = hm.R1(v5 ? (1.0f - this.r5.e) * hm.L(-91.0f) : u5 ? 0.0f : ((this.o5.e * hm.L(94.0f)) - (hm.L(104.0f) * this.T3.c)) - hm.L(91.0f), -((d6dVar.d() - this.b.getPaddingBottom()) + f + (hm.L(68.0f) * this.p5.e) + hm.L(10.0f)), d6dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.s2) + R1) - this.t0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - hm.L(250.0f));
        va6 va6Var = this.k3;
        if (va6Var != null) {
            i = va6Var.getContentHeight();
            va6Var.setTranslationY(R1);
        } else {
            i = 0;
        }
        float f2 = i;
        xb5 xb5Var = this.V1;
        xb5Var.setTranslationY(R1 - f2);
        xb5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void P1() {
        float f;
        z21 z21Var;
        if (this.F != null) {
            int L = hm.L(74.0f);
            float f2 = this.s2 - L;
            if (this.t0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.t0) / ((L - this.t0) - hm.L(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.F.setTranslationY(hm.R1(((-r0.getTop()) - this.F.getHeight()) + f2 + this.b.getPaddingTop() + hm.L(10.0f), this.H1.getY() + (-this.F.getTop()) + r4.getHeight(), f));
            v31 v31Var = v31.x;
            if (v31Var == null || (z21Var = v31Var.e) == null || z21Var.getParent() == null || z21Var.getParent().getParent() != this.F) {
                return;
            }
            z21Var.setTop(f > 0.5f);
        }
    }

    public final void Q0() {
        if (this.D1 != null) {
            this.D1.setTranslationY((-this.w3.d()) + this.b.getPaddingBottom() + ((-this.p5.e) * hm.L(64.0f)));
        }
    }

    public final void R0() {
        float f = this.p5.e;
        float R1 = hm.R1(0.25f, 1.0f, f);
        ImageView imageView = this.C1;
        imageView.setScaleX(R1);
        imageView.setScaleY(hm.R1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float R12 = hm.R1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.B1;
        imageView2.setScaleX(R12);
        imageView2.setScaleY(hm.R1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    @Override // my0
    public final ArrayList S() {
        return new ArrayList();
    }

    public final void S0() {
        ec5 ec5Var = this.O4;
        if (ec5Var != null) {
            ec5Var.a.setRoundCorners(hm.L(8.0f));
            ec5 ec5Var2 = this.O4;
            ec5Var2.h = false;
            ec5Var2.j(false);
            this.O4.invalidate();
            this.T3.invalidate();
        }
        td5 td5Var = this.M4;
        if (td5Var != null && !this.Q4 && td5Var.getParent() != null) {
            this.b.removeView(this.M4);
        }
        td5 td5Var2 = this.M4;
        if (td5Var2 != null) {
            td5Var2.setProgressToAvatarPreview(0.0f);
            this.M4.setAboutVisible(false);
            this.M4.getAvatarImageView().setAlpha(1.0f);
        }
        ib5 ib5Var = this.P4;
        if (ib5Var != null) {
            ib5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = brb.Bh;
            iArr[0] = brb.w0(null, i2, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.Ch, false), brb.w0(null, brb.qh, false));
            iArr[2] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = brb.w0(null, brb.Ah, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.ph, false), brb.w0(null, brb.qh, false));
            iArr[2] = brb.w0(null, brb.oh, false);
        } else if (i == 1) {
            iArr[0] = brb.w0(null, brb.xh, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.sh, false), brb.w0(null, brb.th, false));
            iArr[2] = brb.w0(null, brb.rh, false);
        } else if (i1(i)) {
            iArr[0] = brb.w0(null, brb.bi, false);
            iArr[1] = brb.w0(null, brb.ci, false);
            iArr[2] = brb.w0(null, brb.di, false);
        } else {
            int i3 = brb.Bh;
            iArr[0] = brb.w0(null, i3, false);
            iArr[1] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.Dh, false), brb.w0(null, brb.Eh, false));
            iArr[2] = hm.R0(this.N3, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, i3, false));
        }
        if (i1(i)) {
            iArr[3] = co2.f(0.5f, brb.w0(null, brb.Zh, false), brb.w0(null, brb.bi, false));
        } else if (i == 1) {
            iArr[3] = co2.f(0.75f, brb.w0(null, brb.sh, false), co2.f(0.5f, brb.w0(null, brb.wh, false), brb.w0(null, brb.yh, false)));
        } else {
            iArr[3] = co2.f(0.5f, brb.w0(null, brb.Ah, false), brb.w0(null, brb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(ce2 ce2Var) {
        ce2 ce2Var2;
        if (ce2Var == null) {
            this.b2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            y85 y85Var = this.T3;
            if (y85Var.r != null) {
                return;
            }
            boolean z = v5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.i4;
            la5 la5Var = this.J1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    la5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                    this.i4 = null;
                }
                if (ce2Var == null) {
                    if (la5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = la5Var.getViewTreeObserver();
                        aa5 aa5Var = new aa5(this, b);
                        this.i4 = aa5Var;
                        viewTreeObserver.addOnPreDrawListener(aa5Var);
                        return;
                    }
                    la5Var.setVisibility(0);
                    E0(false);
                    this.l2 = true;
                    ViewTreeObserver viewTreeObserver2 = la5Var.getViewTreeObserver();
                    aa5 aa5Var2 = new aa5(this, objArr == true ? 1 : 0);
                    this.i4 = aa5Var2;
                    viewTreeObserver2.addOnPreDrawListener(aa5Var2);
                    return;
                }
                u85 u85Var = this.e4;
                if (u85Var.getVisibility() == 0) {
                    y85Var.h(ce2Var);
                    hm.V3(u85Var);
                    return;
                }
                u85Var.setVisibility(0);
                jb5 jb5Var = this.h4;
                jb5Var.G(u85Var, false);
                this.l2 = true;
                if (!y85Var.b) {
                    ArrayList arrayList = jb5Var.e;
                    v66 v66Var = (v66) u85Var.getLayoutManager();
                    if (v66Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((ce2) arrayList.get(i)).equals(ce2Var)) {
                                v66Var.g1(i, hm.L(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = la5Var.getViewTreeObserver();
                z zVar = new z(this, ce2Var, (byte) 3);
                this.i4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                la5Var.getViewTreeObserver().removeOnPreDrawListener(this.i4);
                this.i4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            md5 md5Var = this.g4;
            ArrayList arrayList3 = this.R3;
            ArrayList arrayList4 = this.S3;
            if (ce2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    ec5 ec5Var = (ec5) arrayList4.get(i2);
                    kb5 kb5Var = ec5Var.c;
                    if (kb5Var != null) {
                        kb5Var.setRenderer(null);
                        ib5 ib5Var = ec5Var.d;
                        if (ib5Var != null) {
                            ib5Var.setRenderer(null);
                        }
                        kb5 kb5Var2 = ec5Var.e;
                        if (kb5Var2 != null) {
                            kb5Var2.setRenderer(null);
                        }
                        arrayList2.add(ec5Var.x);
                        ec5Var.b(false);
                        ec5Var.animate().alpha(0.0f).setListener(new v95(this, ec5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.F4 = false;
                md5Var.H(this.f4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ec5 ec5Var2 = (ec5) arrayList4.get(i3);
                    if (ec5Var2.e != null && ((ce2Var2 = ec5Var2.x) == null || !ce2Var2.equals(ce2Var))) {
                        arrayList2.add(ec5Var2.x);
                        ec5Var2.b(false);
                        ib5 ib5Var2 = ec5Var2.d;
                        if (ib5Var2 != null) {
                            ib5Var2.setRenderer(null);
                        }
                        kb5 kb5Var3 = ec5Var2.c;
                        if (kb5Var3 != null) {
                            kb5Var3.setRenderer(null);
                        }
                        ec5Var2.animate().alpha(0.0f).setListener(new v95(this, ec5Var2, b));
                    }
                }
                this.F4 = true;
                md5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    hm.c3(new vf4(this, arrayList2, (byte) 21));
                }
            }
            boolean z2 = !y85Var.b;
            ViewTreeObserver viewTreeObserver4 = la5Var.getViewTreeObserver();
            gq1 gq1Var = new gq1(this, ce2Var, z2);
            this.i4 = gq1Var;
            viewTreeObserver4.addOnPreDrawListener(gq1Var);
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
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(a1()));
        byte b = 0;
        if (N0 != null && !de2.t0(N0)) {
            TLRPC.ChatFull O0 = ye7.t1(i2).O0(a1());
            String K = de2.K(this.S2, false);
            String o = !TextUtils.isEmpty(K) ? ow6.o(ye7.t1(i2).N2, "/", K, new StringBuilder()) : (O0 == null || (tL_chatInviteExported = O0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                p1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ye7.m1(this.S2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new wj1((Object) this, (Object) O0, z, (byte) 4));
            return;
        }
        if (this.T2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                be2 be2Var = this.T2;
                exportgroupcallinvite.call = be2Var.h(be2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new x75(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView d1() {
        if (!v5) {
            y85 y85Var = this.T3;
            if (y85Var.b) {
                return y85Var.getUndoView();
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        ce2 ce2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = op7.v2;
        la5 la5Var = this.J1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            be2 be2Var = this.T2;
            if (be2Var == null || be2Var.b.id != l.longValue()) {
                return;
            }
            be2 be2Var2 = this.T2;
            if (be2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.m2;
            byte b4 = 3;
            k5 k5Var = this.n1;
            if (j == 0 && (((b2 = this.z3) == 7 || b2 == 5 || b2 == 6) && !be2Var2.k())) {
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
                    fd4.g(th, true);
                }
                this.m2 = SystemClock.elapsedRealtime();
                hm.d3(new r75(this, b4), 3000L);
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
            int childCount = la5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = la5Var.getChildAt(i5);
                if (childAt instanceof td5) {
                    ((td5) childAt).a(true, false);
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
                        ArrayList arrayList = ye7.t1(k5Var.a).y;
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
                    if (fh3.D(longValue)) {
                        TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(l2);
                        if (Y1 != null) {
                            if (this.T2.b.participants_count < 250 || nec.y(Y1) || Y1.verified || i4 != 0) {
                                d1().k(0L, 44, Y1, this.S2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-longValue));
                    if (N0 != null) {
                        if (this.T2.b.participants_count < 250 || !de2.r0(N0) || N0.verified || i4 != 0) {
                            d1().k(0L, 44, N0, this.S2, null, null);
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
        if (i == op7.x2) {
            y85 y85Var = this.T3;
            if (y85Var.b && this.T2 != null) {
                boolean c = y85Var.c();
                be2 be2Var3 = this.T2;
                if (be2Var3 != null && y85Var.b && (ce2Var = y85Var.e) != null && be2Var3.d.f(s67.B1(ce2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ce2 ce2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.j2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        ce2 ce2Var3 = (ce2) arrayList2.get(i4);
                        if (this.T2.P.g(s67.B1(ce2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ce2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && y85Var.d != s67.B1(groupCallParticipant3.peer)) {
                                ce2Var2 = ce2Var3;
                            }
                        }
                        i4++;
                    }
                    if (ce2Var2 != null) {
                        W0(ce2Var2);
                    }
                }
            }
            y85Var.setVisibleParticipant(true);
            N1();
            return;
        }
        if (i == op7.Q4) {
            x1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == op7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = jk.K(getContext(), nd6.M0(2131742926, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? de2.W(this.S2) ? nd6.M0(2131743072, null) : nd6.M0(2131742939, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? de2.W(this.S2) ? nd6.M0(2131743098, null) : nd6.M0(2131742990, null) : b10.k(new StringBuilder(nd6.M0(2131751038, null)), "\n", str));
                K.i(new w75(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == op7.C2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == a1()) {
                F1();
                M1(isShowing(), false);
            }
            long B1 = s67.B1(this.u2);
            be2 be2Var4 = this.T2;
            if (be2Var4 == null || chatFull.id != (-B1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) be2Var4.d.f(B1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            E0(true);
            hm.V3(la5Var);
            if (this.u4 != null) {
                while (i4 < this.u4.getChildCount()) {
                    View childAt2 = this.u4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(nd6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743126 : 2131743036, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == op7.u1) {
            if (((Long) objArr[0]).longValue() == a1()) {
                F1();
                M1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == op7.A2) {
            int childCount2 = la5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                xa9 H = la5Var.H(la5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof td5) {
                        td5 td5Var = (td5) view;
                        if (td5Var.getParticipant() != null) {
                            td5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == op7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = s67.B1(this.u2);
            if (this.T2 == null || B12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.T2.d.f(B12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            E0(true);
            hm.V3(la5Var);
            if (this.u4 != null) {
                while (i4 < this.u4.getChildCount()) {
                    View childAt3 = this.u4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(nd6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743127 : 2131743037, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == op7.j0) {
            E0(true);
            hm.V3(la5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = ye7.t5;
            if ((intValue & 16) != 0) {
                E0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            hm.V3(la5Var);
            return;
        }
        if (i == op7.y2) {
            u95 u95Var = this.t2;
            if (u95Var != null) {
                u95Var.a(true, true);
            }
            F1();
            return;
        }
        if (i == op7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ra5 ra5Var = this.i2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ra5Var.b(strArr);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.b2;
        launchActivity.a1.remove(this.n4);
        this.b2.setRequestedOrientation(-1);
        t5 = false;
        lf5 lf5Var = this.y3;
        if (lf5Var != null) {
            lf5Var.dismiss();
        }
        this.l2 = true;
        op7.e().k(op7.E2, new Object[0]);
        k5 k5Var = this.n1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        op7.f(i).n(this, op7.M0);
        op7.f(i2).n(this, op7.v2);
        op7.f(i2).n(this, op7.T);
        op7.f(i2).n(this, op7.u1);
        op7.f(i2).n(this, op7.A2);
        op7.f(i2).n(this, op7.E0);
        op7.f(i2).n(this, op7.j0);
        op7.f(i2).n(this, 2);
        op7.f(i2).n(this, op7.y2);
        op7.f(i2).n(this, op7.x2);
        op7.f(i2).n(this, op7.T3);
        op7.e().n(this, op7.Q4);
        op7.e().n(this, op7.C2);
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
        be2 be2Var = this.T2;
        if (be2Var == null) {
            be2 be2Var2 = sharedInstance.groupCall;
            this.T2 = be2Var2;
            this.h4.c = be2Var2;
            this.T3.setGroupCall(be2Var2);
            be2Var = this.T2;
            this.g4.c = be2Var;
        }
        byte b = 0;
        xb5 xb5Var = this.V1;
        if (xb5Var != null) {
            xb5Var.F0(this.n1.a, be2Var.h(false));
        }
        this.H1.setTitleRightMargin(hm.L(48.0f) << 1);
        ArrayList arrayList = this.T2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        ka5 ka5Var = this.O1;
        if (ka5Var == null || ka5Var.getVisibility() != 0) {
            return;
        }
        this.t1.c(R.drawable.calls_decline, -1, brb.w0(null, brb.uh, false), 0.3f, false, nd6.M0(2131742984, null), false, true);
        L1(true);
        this.r3.setText(nd6.M0(de2.W(this.S2) ? 2131743101 : 2131743000, null));
        la5 la5Var = this.J1;
        la5Var.setVisibility(0);
        r7 r7Var = this.c3;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(la5Var, (Property<la5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(la5Var, (Property<la5, Float>) View.TRANSLATION_Y, hm.L(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ka5Var, (Property<ka5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ka5Var, (Property<ka5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ka5Var, (Property<ka5, Float>) property, 0.0f);
        yoa yoaVar = this.N1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property, 0.0f);
        yoa yoaVar2 = this.P1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(yoaVar2, (Property<yoa, Float>) property2, 0.0f), ObjectAnimator.ofFloat(yoaVar2, (Property<yoa, Float>) property3, 0.0f), ObjectAnimator.ofFloat(yoaVar2, (Property<yoa, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(r53.g);
        animatorSet.addListener(new ba5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void f1(long j, boolean z) {
        if (this.T2 != null) {
            k5 k5Var = this.n1;
            TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(j));
            if (Y1 != null) {
                byte b = 0;
                ie[] ieVarArr = {new ie(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                be2 be2Var = this.T2;
                invitetogroupcall.call = be2Var.h(be2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = Y1.id;
                tL_inputUser.access_hash = Y1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new c85(this, j, ieVarArr, Y1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    hm.d3(new d85(this, ieVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean g1() {
        int L = hm.L(74.0f);
        float f = this.s2 - L;
        return (((((float) this.t0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.t0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.t0)) / ((float) ((L - this.t0) - hm.L(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean h1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean j1() {
        be2 be2Var = this.T2;
        return be2Var != null && be2Var.b.rtmp_stream;
    }

    @Override // my0
    public final boolean k0() {
        t5 = true;
        op7.e().k(op7.E2, new Object[0]);
        mc5.k(getContext());
        return false;
    }

    public final void k1(LaunchActivity launchActivity, be2 be2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ae2 ae2Var;
        if (view instanceof kb5) {
            W0(((kb5) view).getParticipant());
            return;
        }
        if (view instanceof td5) {
            B1((td5) view);
            return;
        }
        boolean z2 = view instanceof lb5;
        final byte b = 0;
        final byte b2 = 1;
        ya5 ya5Var = this.I1;
        if (!z2) {
            if (i != ya5Var.x) {
                if (i != ya5Var.y) {
                    if (i == ya5Var.E) {
                        q1();
                        return;
                    }
                    return;
                }
                be2 be2Var2 = this.T2;
                if (be2Var2 == null || be2Var2.b == null) {
                    return;
                }
                uec uecVar = new uec(launchActivity, this.a, new e73());
                be2 be2Var3 = this.T2;
                uecVar.s2.addAll(be2Var3 != null ? (Collection) Collection.-EL.stream(be2Var3.e).map(new x00((byte) 8)).collect(Collectors.toSet()) : null);
                uecVar.g1(false, true);
                uecVar.r2 = new r75(this, (byte) 9);
                uecVar.g1(false, true);
                uecVar.t2 = new wf2((Object) this, (Object) be2Var, (byte) 27);
                uecVar.show();
                return;
            }
            if (de2.T(this.S2) && (chat = this.S2) != null && !chat.megagroup && de2.t0(chat)) {
                b1(false);
                return;
            }
            k5 k5Var = this.n1;
            TLRPC.ChatFull O0 = ye7.t1(k5Var.a).O0(a1());
            if (O0 != null) {
                this.q2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.S2;
                be2 be2Var4 = this.T2;
                lf5 lf5Var = new lf5(context, i2, chat2, O0, be2Var4.d, be2Var4.n);
                this.y3 = lf5Var;
                lf5Var.setOnDismissListener(new w75(this, (byte) 3));
                lf5 lf5Var2 = this.y3;
                lf5Var2.a2 = new h85(this);
                lf5Var2.show();
                return;
            }
            return;
        }
        lb5 lb5Var = (lb5) view;
        if (lb5Var.getUser() != null) {
            if (!h1()) {
                this.b2.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", lb5Var.getUser().id);
                if (lb5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.b2.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - ya5Var.n;
            if (i3 < 0 || i3 >= this.T2.m.size()) {
                int i4 = i - ya5Var.s;
                if (i4 < 0 || i4 >= this.T2.l.size()) {
                    int i5 = i - ya5Var.f;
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
                    if (!z || (ae2Var = (ae2) this.T2.k.get(l)) == null) {
                    }
                    bw5 G = bw5.G(this.c, this.J0, lb5Var);
                    G.k(R.drawable.msg_endcall, nd6.M0(2131749182, null), new Runnable(this) { // from class: a85
                        public final /* synthetic */ db5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ae2 ae2Var2 = ae2Var;
                            final db5 db5Var = this.b;
                            final byte b5 = 1;
                            db5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ae2Var2.a;
                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: b85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            db5 db5Var2 = db5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    be2 be2Var5 = db5Var.T2;
                                    if (be2Var5 != null) {
                                        ae2Var2.b = false;
                                        be2Var5.k.put(l2, ae2Var2);
                                        db5Var.E0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ae2Var2.a;
                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: b85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            db5 db5Var2 = db5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ae2Var2.a));
                                    ye7.t1(db5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    be2 be2Var6 = db5Var.T2;
                                    if (be2Var6 != null) {
                                        be2Var6.j.remove(l2);
                                        db5Var.T2.n.remove(l2);
                                        db5Var.T2.k.remove(l2);
                                        db5Var.E0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ae2Var.a());
                    G.b(R.drawable.msg_remove, nd6.M0(2131749193, null), new Runnable(this) { // from class: a85
                        public final /* synthetic */ db5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ae2 ae2Var2 = ae2Var;
                            final db5 db5Var = this.b;
                            final byte b5 = 1;
                            db5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ae2Var2.a;
                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: b85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            db5 db5Var2 = db5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    be2 be2Var5 = db5Var.T2;
                                    if (be2Var5 != null) {
                                        ae2Var2.b = false;
                                        be2Var5.k.put(l2, ae2Var2);
                                        db5Var.E0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ae2Var2.a;
                                    ConnectionsManager.getInstance(db5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: b85
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            db5 db5Var2 = db5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        db5Var2.getClass();
                                                        break;
                                                    } else {
                                                        ye7.t1(db5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ae2Var2.a));
                                    ye7.t1(db5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    be2 be2Var6 = db5Var.T2;
                                    if (be2Var6 != null) {
                                        be2Var6.j.remove(l2);
                                        db5Var.T2.n.remove(l2);
                                        db5Var.T2.k.remove(l2);
                                        db5Var.E0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    G.X(brb.c0(hm.L(8.0f), hm.L(8.0f), this.w2.getColor()));
                    G.s = (short) 96;
                    G.a0();
                    return;
                }
                l = (Long) this.T2.l.get(i - ya5Var.s);
            } else {
                l = (Long) this.T2.m.get(i - ya5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void l1(my0 my0Var, ie ieVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.q2) {
            return;
        }
        e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
        if (eVar instanceof zv1) {
            boolean fa = ((zv1) eVar).fa();
            this.q2 = true;
            this.r2 = true;
            hm.d3(new lh((Object) my0Var, (Object) editTextBoldCursor, z, (Object) ieVar, (byte) 19), fa ? 200L : 0L);
            return;
        }
        this.q2 = true;
        this.r2 = true;
        if (my0Var != null) {
            my0Var.w0(true);
        } else if (ieVar != null) {
            ieVar.k(true);
        }
        if (z) {
            hm.d3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void n1() {
        w5 = true;
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(false);
        }
        ja5 ja5Var = this.E1;
        uyc uycVar = ja5Var.w;
        if (uycVar != null) {
            uycVar.b(false);
        }
        ja5Var.G = true;
        this.A1.r();
    }

    public final void o1() {
        w5 = false;
        this.I1.f();
        u85 u85Var = this.e4;
        if (u85Var.getVisibility() == 0) {
            this.h4.G(u85Var, false);
        }
        if (v5) {
            this.g4.I(this.f4, false);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(true);
        }
        ja5 ja5Var = this.E1;
        uyc uycVar = ja5Var.w;
        if (uycVar != null) {
            uycVar.b(true);
        }
        ja5Var.G = false;
        this.A1.s();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        L1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            x1(0.0f);
        }
        la5 la5Var = this.J1;
        if (la5Var.getVisibility() == 0) {
            hm.V3(la5Var);
        }
        u85 u85Var = this.e4;
        if (u85Var.getVisibility() == 0) {
            hm.V3(u85Var);
        }
        ArrayList arrayList = this.S3;
        arrayList.clear();
        arrayList.addAll(this.R3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ec5) arrayList.get(i)).j(true);
        }
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        u95 u95Var = this.t2;
        if (u95Var != null) {
            u95Var.a(false, false);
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
            ((ec5) arrayList.get(i)).j(true);
        }
        u95 u95Var = this.t2;
        if (u95Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        u95Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // my0, android.app.Dialog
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
            hm.g(str);
            if (hm.C3()) {
                d1().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.b2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
            if (eVar instanceof zv1) {
                z3 = ((zv1) eVar).fa();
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
                    str5 = de2.W(this.S2) ? nd6.a0("VoipChannelInviteText", null, 2131743100, str4) : nd6.a0("VoipGroupInviteText", null, 2131742992, str4);
                }
                da5 da5Var = new da5(this, getContext(), str5, str3, str4, str3);
                this.k2 = da5Var;
                byte b = 7;
                da5Var.n2 = new ci4(this, b);
                da5Var.setOnDismissListener(new w75(this, (byte) 2));
                hm.d3(new r75(this, b), !z3 ? 200L : 0L);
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
        da5 da5Var2 = new da5(this, getContext(), str5, str3, str4, str3);
        this.k2 = da5Var2;
        byte b2 = 7;
        da5Var2.n2 = new ci4(this, b2);
        da5Var2.setOnDismissListener(new w75(this, (byte) 2));
        hm.d3(new r75(this, b2), !z3 ? 200L : 0L);
    }

    @Override // my0
    public final void q0() {
        try {
            super.q0();
            RadialProgressView radialProgressView = this.X1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(brb.w0(null, brb.Fh, false));
            }
            r7 r7Var = this.b3;
            if (r7Var != null) {
                int i = brb.Yg;
                r7Var.O(brb.w0(null, i, false), false);
                r7Var.O(brb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(brb.w0(null, brb.Vg, false));
            }
            int w0 = brb.w0(null, brb.Yg, false);
            A1(this.s3, w0);
            A1(this.t3, w0);
            A1(this.g3, w0);
            A1(this.h3, w0);
            A1(this.i3, w0);
            A1(this.r3, brb.w0(null, brb.mh, false));
            A1(this.e3, w0);
            A1(this.f3, w0);
            A1(this.m3, w0);
            A1(this.n3, w0);
            A1(this.o3, w0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void q1() {
        be2 be2Var = this.T2;
        if (be2Var == null || be2Var.b == null) {
            return;
        }
        ie ieVar = new ie(3, null, getContext());
        ieVar.q(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.T2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new fo0((Object) this, (Object) ieVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], fe, java.lang.String, wqb] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, wqb] */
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
            TLObject Y1 = j > 0 ? ye7.t1(k5Var.a).Y1(Long.valueOf(j)) : ye7.t1(k5Var.a).N0(Long.valueOf(-j));
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(Y1, Boolean.TRUE, null, null, null, null);
                        d1().k(0L, 30, Y1, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = brb.gh;
                ie ieVar = alertDialog$Builder.a;
                ieVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = brb.Yg;
                asb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.s(hm.L(12.0f));
                df0 df0Var = new df0(getContext());
                df0Var.setRoundRadius(hm.L(20.0f));
                frameLayout2.addView(df0Var, dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                rc0Var.o(Y1);
                boolean z2 = Y1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) Y1;
                    df0Var.g(user, rc0Var);
                    str = nec.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) Y1;
                    df0Var.g(chat, rc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                te4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((nd6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.S2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(nd6.M0(2131743022, null));
                    mk9.r(null, null, 2131743023, new Object[]{str, str5}, textView2);
                } else if (h1()) {
                    textView3.setText(nd6.M0(2131743041, null));
                    mk9.r(null, null, 2131743042, new Object[]{str}, textView2);
                } else {
                    textView3.setText(nd6.M0(2131742965, null));
                    if (de2.W(this.S2)) {
                        mk9.r(null, null, 2131743084, new Object[]{str, str5}, textView2);
                    } else {
                        mk9.r(null, null, 2131742966, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = nd6.a0;
                frameLayout2.addView(textView3, dve.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(nd6.M0(2131742931, null), new z44(this, Y1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(nd6.M0(2131743024, null), new qt0((Object) this, Y1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(nd6.M0(2131752538, r12), r12);
                ieVar.j(brb.w0(r12, brb.lh, false));
                ieVar.show();
                if (i != 2 || (textView = (TextView) ieVar.c(-1)) == null) {
                    return;
                }
                asb.X(textView, brb.mh, r12);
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
                this.b2.t0(new zv1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.b2.N0(this.a);
                e eVar = (e) this.b2.N().getFragmentStack().get(this.b2.N().getFragmentStack().size() - 1);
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
                this.b2.t0(new zv1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(Y1, Boolean.TRUE, null, null, Boolean.FALSE, null);
                I1(2, true);
                return;
            }
            byte b2 = 10;
            if (i == 9) {
                up5 up5Var = this.a4;
                if (up5Var == null || !up5Var.g()) {
                    TLRPC.User f = aec.h(k5Var.a).f();
                    up5 up5Var2 = new up5(0, true, true);
                    this.a4 = up5Var2;
                    up5Var2.I = true;
                    up5Var2.S = true;
                    up5Var2.H = true;
                    up5Var2.K = true;
                    up5Var2.T = true;
                    up5Var2.a = this.b2.N().getLastFragment();
                    up5 up5Var3 = this.a4;
                    oa5 oa5Var = new oa5(this, j);
                    this.b4 = oa5Var;
                    up5Var3.b = oa5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    up5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new r75(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = jk.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? nd6.M0(2131743388, null) : nd6.M0(2131751392, null);
                final ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M0;
                ieVar2.U = nd6.M0(j > 0 ? 2131743016 : 2131751395, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (ye7.t1(i7).O0(j2) == null) {
                        ye7.t1(i7).f3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = brb.Yg;
                asb.X(editText2, i8, null);
                editText2.setHint(j > 0 ? nd6.M0(2131743388, null) : nd6.M0(2131751392, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(brb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : op7.d4;
                wi wiVar = new wi(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = wiVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(brb.w0(null, brb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, dve.d(20, 20.0f, nd6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(nd6.a0 ? hm.L(24.0f) : 0, hm.L(8.0f), nd6.a0 ? 0 : hm.L(24.0f), hm.L(8.0f));
                editText2.addTextChangedListener(new xi(i9, numberTextView));
                hm.T3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final lg lgVar = new lg(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(nd6.M0(2131745642, null), lgVar);
                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                ieVar2.O = new xf(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, dve.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                hm.E3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: mg
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            ie ieVar3 = ieVar2;
                            if (ieVar3.isShowing()) {
                                lgVar.v(ieVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                ieVar2.j(brb.w0(null, brb.lh, false));
                ieVar2.show();
                ieVar2.o(brb.w0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(Y1, Boolean.TRUE, null, null, null, null);
                    d1().m(0L, Y1, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                    return;
                }
                if ((groupCallParticipant.flags & 128) == 0 || groupCallParticipant.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(Y1, Boolean.FALSE, null, null, null, null);
                } else {
                    groupCallParticipant.volume = 10000;
                    groupCallParticipant.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(Y1, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(groupCallParticipant, de2.H(groupCallParticipant));
                d1().k(0L, i == i2 ? 31 : 36, Y1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = jk.a;
            if (fh3.D(j)) {
                TLRPC.User Y12 = ye7.t1(i10).Y1(Long.valueOf(j));
                str2 = Y12.first_name;
                str3 = Y12.last_name;
            } else {
                str2 = ye7.t1(i10).N0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743035;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743034;
            }
            String M02 = nd6.M0(i3, r15);
            ie ieVar3 = alertDialog$Builder3.a;
            ieVar3.S = M02;
            LinearLayout j3 = mk9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = brb.Yg;
            asb.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(nd6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750622;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743033;
            }
            editText3.setHint(nd6.M0(i4, str4));
            editText3.setBackground(brb.T(context2));
            editText3.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                asb.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(nd6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(nd6.M0(2131748754, null));
                editText.setBackground(brb.T(context2));
                editText.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
            } else {
                editText = null;
            }
            hm.E3(editText3);
            j3.addView(editText3, dve.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, dve.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            gg ggVar = new gg(editText3, j, i10, editText4);
            alertDialog$Builder3.j(nd6.M0(2131745642, null), ggVar);
            alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
            byte b3 = 0;
            ieVar3.O = new hg(editText3, editText4, b3);
            ieVar3.j(brb.w0(null, brb.lh, false));
            ieVar3.show();
            ieVar3.o(brb.w0(null, i11, false));
            ig igVar = new ig(ieVar3, ggVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(igVar);
            } else {
                editText3.setOnEditorActionListener(igVar);
            }
        }
    }

    @Override // my0, android.app.Dialog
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
    public final void t1(boolean z, td5 td5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        ec5 ec5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        ec5 ec5Var2;
        ec5 ec5Var3;
        float paddingLeft = this.b.getPaddingLeft() + hm.L(14.0f);
        float paddingTop = this.b.getPaddingTop() + hm.L(14.0f);
        boolean z3 = this.Q4;
        a95 a95Var = this.l1;
        la5 la5Var = this.J1;
        if (z3) {
            f2 = (la5Var.getX() + (td5Var.getX() + td5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (la5Var.getY() + (td5Var.getY() + td5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = td5Var.getAvatarImageView().getMeasuredHeight() / la5Var.getMeasuredWidth();
            i = (int) ((td5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.O4 == null) {
                this.E4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (a95Var.E0.k(a95Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.E4 = z2;
                    }
                }
                z2 = true;
                this.E4 = z2;
            }
            kb5 kb5Var = this.N4;
            y85 y85Var = this.T3;
            if (kb5Var == null || !z2) {
                ib5 ib5Var = this.P4;
                if (ib5Var != null) {
                    ec5 ec5Var4 = this.O4;
                    u85 u85Var = this.e4;
                    if (ec5Var4 == null) {
                        float x = (y85Var.getX() + (u85Var.getX() + (this.P4.getX() + ib5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (y85Var.getY() + (u85Var.getY() + (this.P4.getY() + this.P4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.P4.getAvatarImageView().getMeasuredHeight() / la5Var.getMeasuredWidth();
                        i = (int) ((this.P4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.E4 && (ec5Var = this.O4) != null) {
                            ec5Var.invalidate();
                            y85Var.invalidate();
                            ec5 ec5Var5 = this.O4;
                            ec5Var5.h = false;
                            ec5Var5.j(false);
                            this.O4 = null;
                        }
                    } else if (z2) {
                        f2 = (y85Var.getX() + (u85Var.getX() + ib5Var.getX())) - paddingLeft;
                        f = (y85Var.getY() + (u85Var.getY() + this.P4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.E4) {
                    ec5Var.invalidate();
                    y85Var.invalidate();
                    ec5 ec5Var52 = this.O4;
                    ec5Var52.h = false;
                    ec5Var52.j(false);
                    this.O4 = null;
                }
            } else {
                float x2 = (la5Var.getX() + kb5Var.getX()) - paddingLeft;
                f = ((la5Var.getY() + this.N4.getY()) + hm.L(2.0f)) - paddingTop;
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
        z85 z85Var = this.t4;
        if (z) {
            c95 c95Var = this.s4;
            c95Var.setScaleX(f7);
            c95Var.setScaleY(f7);
            c95Var.setTranslationX(f2);
            c95Var.setTranslationY(f6);
            z85Var.setAlpha(0.0f);
        }
        a95Var.N(i2, i2);
        if (this.Z3) {
            e95 e95Var = this.U3;
            if (z) {
                e95Var.setAlpha(0.0f);
            }
            um8.s(e95Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        um8.s(z85Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (ec5Var3 = this.O4) != null) {
            ec5Var3.h = false;
            ec5Var3.j(true);
            if (a95Var.E0.k(a95Var.getCurrentItem()) != 0) {
                ac5 ac5Var = this.O4.a;
                ac5Var.F = false;
                c = 0;
                ac5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u75
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        db5 db5Var = db5.this;
                        db5Var.W3 = floatValue;
                        db5Var.T3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        c95 c95Var2 = db5Var.s4;
                        c95Var2.setScaleX(f8);
                        c95Var2.setScaleY(f8);
                        c95Var2.setTranslationX((1.0f - db5Var.W3) * f2);
                        c95Var2.setTranslationY((1.0f - db5Var.W3) * f6);
                        if (!db5Var.Z3) {
                            db5Var.L4.setAlpha((int) (db5Var.W3 * 100.0f));
                        }
                        ec5 ec5Var6 = db5Var.O4;
                        if (ec5Var6 != null) {
                            ec5Var6.a.setRoundCorners((1.0f - db5Var.W3) * hm.L(8.0f));
                        }
                        c95Var2.invalidate();
                        db5Var.b.invalidate();
                        a95 a95Var2 = db5Var.l1;
                        int i3 = (int) ((1.0f - db5Var.W3) * i2);
                        a95Var2.N(i3, i3);
                    }
                });
                this.S4 = op7.f(this.n1.a).p(new int[]{op7.b0, op7.Y1, op7.C}, this.S4, true);
                ec5Var2 = this.N4 != null ? this.O4 : null;
                if (ec5Var2 != null) {
                    ec5Var2.f = true;
                }
                ofFloat.addListener(new qx((Object) this, (Object) ec5Var2, z, (byte) 4));
                if (!this.Q4 || this.O4 == null) {
                    ofFloat.setInterpolator(r53.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(r53.f);
                    ofFloat.setDuration(220L);
                    this.O4.a.setAnimateNextDuration(220L);
                    ac5 ac5Var2 = this.O4.a;
                    if (ac5Var2.F) {
                        ac5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u75
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db5 db5Var = db5.this;
                db5Var.W3 = floatValue;
                db5Var.T3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                c95 c95Var2 = db5Var.s4;
                c95Var2.setScaleX(f8);
                c95Var2.setScaleY(f8);
                c95Var2.setTranslationX((1.0f - db5Var.W3) * f2);
                c95Var2.setTranslationY((1.0f - db5Var.W3) * f6);
                if (!db5Var.Z3) {
                    db5Var.L4.setAlpha((int) (db5Var.W3 * 100.0f));
                }
                ec5 ec5Var6 = db5Var.O4;
                if (ec5Var6 != null) {
                    ec5Var6.a.setRoundCorners((1.0f - db5Var.W3) * hm.L(8.0f));
                }
                c95Var2.invalidate();
                db5Var.b.invalidate();
                a95 a95Var2 = db5Var.l1;
                int i3 = (int) ((1.0f - db5Var.W3) * i2);
                a95Var2.N(i3, i3);
            }
        });
        this.S4 = op7.f(this.n1.a).p(new int[]{op7.b0, op7.Y1, op7.C}, this.S4, true);
        if (this.N4 != null) {
        }
        if (ec5Var2 != null) {
        }
        ofFloat.addListener(new qx((Object) this, (Object) ec5Var2, z, (byte) 4));
        if (this.Q4) {
        }
        ofFloat.setInterpolator(r53.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        J0();
    }

    public final void u1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.A1.setText("");
        be2 be2Var = this.T2;
        if (be2Var == null || be2Var.b == null || (h = be2Var.h(be2Var.a)) == null) {
            return;
        }
        be2 be2Var2 = this.T2;
        long j = be2Var2.b.id;
        TLRPC.Peer peer = be2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? fh3.n(peer) : aec.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void v1(float f) {
        this.N3 = f;
        y85 y85Var = this.T3;
        float max = Math.max(f, y85Var == null ? 0.0f : y85Var.c);
        int i = brb.ah;
        int w0 = brb.w0(null, i, false);
        int i2 = brb.Xg;
        int R0 = hm.R0(f, 1.0f, w0, brb.w0(null, i2, false));
        this.O3 = R0;
        this.G1.setBackgroundColor(R0);
        this.b3.I(-14472653);
        this.Y1.setColorFilter(new PorterDuffColorFilter(this.O3, PorterDuff.Mode.MULTIPLY));
        this.H0 = hm.R0(max, 1.0f, brb.w0(null, i, false), brb.w0(null, i2, false));
        int R02 = hm.R0(f, 1.0f, brb.w0(null, brb.bh, false), brb.w0(null, brb.kh, false));
        ra5 ra5Var = this.i2;
        if (ra5Var != null) {
            ra5Var.j = R02;
            tb tbVar = ra5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.w2.setColor(R02);
        this.x1.setColor(R02);
        this.y1.invalidate();
        la5 la5Var = this.J1;
        la5Var.setGlowColor(R02);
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
        int R03 = hm.R0(f, 1.0f, brb.w0(null, brb.uh, false), brb.w0(null, brb.vh, false));
        this.t1.a(R03, R03);
        int R04 = hm.R0(f, 1.0f, brb.w0(null, brb.ch, false), brb.w0(null, brb.fh, false));
        int R05 = hm.R0(f, 1.0f, brb.w0(null, brb.dh, false), brb.w0(null, brb.ih, false));
        int v0 = brb.v0(brb.Fi, this.J0);
        int childCount = la5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = la5Var.getChildAt(i4);
            if (childAt instanceof nd5) {
                nd5 nd5Var = (nd5) childAt;
                if (h1()) {
                    nd5Var.a(v0, v0);
                } else {
                    nd5Var.a(R05, R04);
                }
            } else {
                boolean z = childAt instanceof td5;
                w95 w95Var = this.H1;
                if (z) {
                    ((td5) childAt).f(w95Var.getTag() != null ? brb.ih : brb.dh, R05);
                } else if (childAt instanceof lb5) {
                    ((lb5) childAt).a(w95Var.getTag() != null ? brb.ih : brb.dh, R05);
                }
            }
        }
        this.b.invalidate();
        la5Var.invalidate();
        this.c.invalidate();
    }

    public final void w1(boolean z) {
        if (this.T2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        be2 be2Var = this.T2;
        togglegroupcallsettings.call = be2Var.h(be2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.m5 = Boolean.valueOf(z);
        E1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.n1.a);
        aq3 aq3Var = Utilities.d;
        Objects.requireNonNull(aq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new vf2(aq3Var, b), new z75(this, b));
    }

    public final void x1(float f) {
        la5 la5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        xa9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.J2 = min;
        this.K2 = (min - this.I2) / 265.0f;
        be2 be2Var = this.T2;
        if (be2Var == null || (la5Var = this.J1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(s67.B1(this.u2))) == null) {
            return;
        }
        y85 y85Var = this.T3;
        if (y85Var.b) {
            int i = 0;
            while (true) {
                u85 u85Var = this.e4;
                if (i >= u85Var.getChildCount()) {
                    break;
                }
                ib5 ib5Var = (ib5) u85Var.getChildAt(i);
                if (s67.B1(ib5Var.getParticipant().peer) == s67.B1(groupCallParticipant.peer)) {
                    ib5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.l2 ? this.x2 : this.T2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = la5Var.L(indexOf + this.I1.d)) != null) {
                View view = L.a;
                if (view instanceof td5) {
                    ((td5) view).setAmplitude(f * 15.0f);
                    if (view == this.M4 && !this.d4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        y85Var.i(groupCallParticipant, f * 15.0f);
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
        float L = f - hm.L(74.0f);
        float f2 = this.t0 + L;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        y85 y85Var = this.T3;
        s85 s85Var = this.Y2;
        p85 p85Var = this.X2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - L) - this.t0) / (a.getCurrentActionBarHeight() + ((r0 - this.t0) - hm.L(14.0f))));
            i = (int) (hm.L(hm.O1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.N3) > 1.0E-4f) {
                v1(Math.min(1.0f, min));
            }
            float v = bq1.v(min, 0.1f, 1.2f, 1.0f);
            p85Var.setScaleX(Math.max(0.9f, v));
            p85Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            p85Var.setAlpha((1.0f - y85Var.c) * Math.max(0.0f, f3));
            s85Var.setScaleX(Math.max(0.9f, v));
            s85Var.setScaleY(Math.max(0.9f, v));
            s85Var.setAlpha((1.0f - y85Var.c) * Math.max(0.0f, f3));
        } else {
            p85Var.setScaleX(1.0f);
            p85Var.setScaleY(1.0f);
            p85Var.setAlpha(1.0f - y85Var.c);
            s85Var.setScaleX(1.0f);
            s85Var.setScaleY(1.0f);
            s85Var.setAlpha(1.0f - y85Var.c);
            if (this.N3 > 1.0E-4f) {
                v1(0.0f);
            }
            i = 0;
        }
        P0();
        float f4 = i;
        this.u3.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(53.0f)) - f4));
        this.a3.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(44.0f)) - f4));
        r95 r95Var = this.K1;
        if (r95Var != null) {
            r95Var.setTranslationY(Math.max(hm.L(4.0f), (f - hm.L(44.0f)) - f4));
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

    @Override // v94
    public final void X(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uf5 extends vy0 implements nv7, VoIPService.StateListener, pb4 {
    public static uf5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final bf5 A1;
    public final db9 A2;
    public float A3;
    public boolean A4;
    public final jo B1;
    public boolean B2;
    public tf5 B3;
    public boolean B4;
    public final jd5 C1;
    public final ql0 C2;
    public tf5 C3;
    public RenderNode C4;
    public final oe5 D1;
    public final ql0 D2;
    public long D3;
    public float D4;
    public final pf5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final df5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final je5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final ee5 H4;
    public final he5 I1;
    public final Matrix I2;
    public int I3;
    public ji5 I4;
    public final vva J1;
    public final Paint J2;
    public float J3;
    public bg5 J4;
    public final cf5 K1;
    public float K2;
    public int K3;
    public vg5 K4;
    public final vva L1;
    public float L2;
    public boolean L3;
    public zf5 L4;
    public final kf5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final rh4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ze2 P2;
    public final qd5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final wd5 Q3;
    public ye5 Q4;
    public final og5 R1;
    public final String R2;
    public final ke5 R3;
    public int R4;
    public final int S1;
    public final qf5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final hd5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final kd5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public iu5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ff5 X3;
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
    public final md5 a4;
    public int a5;
    public vm5 b2;
    public final c8 b3;
    public final dg9 b4;
    public int b5;
    public vm5 c2;
    public final c8 c3;
    public final ci5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final ag5 d4;
    public int d5;
    public if5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final lf6 f3;
    public final tf1 f4;
    public int f5;
    public ve5 g2;
    public final nf6 g3;
    public boolean g4;
    public int g5;
    public final sd5 h1;
    public boolean h2;
    public final kf6 h3;
    public final ArrayList h4;
    public final ze5 h5;
    public final xc5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final kc5 j4;
    public Integer j5;
    public final dd5 k1;
    public boolean k2;
    public final c8 k3;
    public final id5 k4;
    public final on0 k5;
    public final twc l1;
    public final RectF l2;
    public final c8 l3;
    public final fp3 l4;
    public final on0 l5;
    public final twc m1;
    public boolean m2;
    public final c8 m3;
    public final kc5 m4;
    public final qb4 m5;
    public final twc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final on0 n5;
    public final twc o1;
    public float o2;
    public final c8 o3;
    public final ud5 o4;
    public final twc p1;
    public me5 p2;
    public final c8 p3;
    public final rd5 p4;
    public final twc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final twc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final ed5 s1;
    public final Paint s2;
    public final vdd s3;
    public final db9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public kc5 t3;
    public byte t4;
    public final de5 u1;
    public final ArrayList u2;
    public bk5 u3;
    public boolean u4;
    public final ce5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final ae5 w1;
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
    public jd9 z1;
    public final db9 z2;
    public final tf5[] z3;
    public final nd5 z4;

    public uf5(final LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((yxb) null, (Context) launchActivity, true, true);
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
        this.s3 = new vdd(new kc5(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new tf5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new tf1();
        this.h4 = new ArrayList();
        this.j4 = new kc5(this, b);
        this.k4 = new id5(this);
        this.l4 = new fp3((byte) 12);
        this.m4 = new kc5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ze5(this);
        f73 f73Var = f73.f;
        this.k5 = new on0(2, this, f73Var, 350L);
        this.l5 = new on0(3, this, f73Var, 220L, true);
        this.m5 = new qb4(4, this, f73Var, 350L);
        final uf5 uf5Var = this;
        uf5Var.n5 = new on0(5, this, f73Var, 350L);
        bm.T(uf5Var.getWindow());
        uf5Var.Q0 = true;
        uf5Var.j1 = k5Var;
        uf5Var.P2 = ze2Var;
        uf5Var.N2 = inputPeer;
        uf5Var.O2 = chat;
        uf5Var.R2 = str;
        uf5Var.a = k5Var.a;
        uf5Var.Q2 = z;
        uf5Var.H0 = new r83();
        uf5Var.O0 = true;
        uf5Var.P0 = true;
        uf5Var.S1 = lj7.s1(uf5Var.a).n4.F.f();
        uf5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        uf5Var.x0 = new td5(uf5Var);
        uf5Var.r = true;
        uf5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            uf5Var.getWindow().setNavigationBarColor(-16777216);
        }
        uf5Var.s = true;
        uf5Var.E0 = -1;
        uf5Var.H4 = new ee5(uf5Var);
        uf5Var.setOnDismissListener(new pc5(uf5Var, b));
        uf5Var.o0 = (byte) 75;
        pf5 pf5Var = new pf5(uf5Var, launchActivity);
        uf5Var.E1 = pf5Var;
        rj2 rj2Var = new rj2(true);
        int i2 = cyb.Zg;
        rj2Var.b(cyb.t0(i2));
        rj2Var.d();
        oe5 oe5Var = new oe5(uf5Var, launchActivity, rj2Var);
        uf5Var.D1 = oe5Var;
        oe5Var.setSubtitle("");
        oe5Var.getSubtitleTextView().setVisibility(0);
        oe5Var.v();
        oe5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.T3(1.0f, oe5Var.getAdditionalSubtitleTextView(), uf5Var.i4, false);
        oe5Var.getAdditionalSubtitleTextView().setTextColor(cyb.t0(i2));
        int i3 = cyb.Ug;
        ezb.l(oe5Var, 6, i3, null);
        oe5Var.setBackButtonImage(R.drawable.ic_ab_back);
        oe5Var.setOccupyStatusBar(false);
        oe5Var.setAllowOverlayTitle(false);
        int i4 = cyb.Qg;
        ezb.l(oe5Var, 1, i4, null);
        ezb.l(oe5Var, 3, cyb.t8, null);
        ezb.c(oe5Var, i4);
        ezb.l(oe5Var, 6, i3, null);
        oe5Var.setActionBarMenuOnItemClick(new we5(uf5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            uf5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                uf5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                uf5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                uf5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new lc5(uf5Var, (byte) 2);
        k5Var.c().b(uf5Var, rv7.x2);
        k5Var.c().b(uf5Var, rv7.O0);
        k5Var.c().b(uf5Var, rv7.V);
        k5Var.c().b(uf5Var, rv7.w1);
        k5Var.c().b(uf5Var, rv7.C2);
        k5Var.c().b(uf5Var, rv7.G0);
        k5Var.c().b(uf5Var, rv7.l0);
        k5Var.c().b(uf5Var, 2);
        k5Var.c().b(uf5Var, rv7.A2);
        k5Var.c().b(uf5Var, rv7.z2);
        k5Var.c().b(uf5Var, rv7.V3);
        rv7.e().b(uf5Var, rv7.S4);
        rv7.e().b(uf5Var, rv7.E2);
        uf5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        db9 db9Var = new db9(R.raw.voip_filled, bm.M(46.0f), bm.M(46.0f), true, null);
        uf5Var.z2 = db9Var;
        uf5Var.A2 = new db9(R.raw.hand_2, bm.M(46.0f), bm.M(46.0f), true, null);
        bf5 bf5Var = new bf5(uf5Var, launchActivity);
        uf5Var.A1 = bf5Var;
        uf5Var.b = bf5Var;
        bf5Var.setClipToPadding(false);
        uf5Var.b.setFocusable(true);
        uf5Var.b.setFocusableInTouchMode(true);
        uf5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = uf5Var.b;
        int i5 = uf5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        uf5Var.b.setKeepScreenOn(true);
        uf5Var.b.setClipChildren(false);
        uf5Var.O1 = new ImageReceiver(uf5Var.b);
        if (inputPeer != null) {
            vva vvaVar = new vva(launchActivity);
            uf5Var.J1 = vvaVar;
            vvaVar.setGravity(17);
            vvaVar.setTextColor(-1);
            vvaVar.setTypeface(bm.o());
            vvaVar.setTextSize(18);
            vvaVar.k(hi6.L0(2131742989));
            uf5Var.b.addView(vvaVar, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            cf5 cf5Var = new cf5(uf5Var, launchActivity);
            uf5Var.K1 = cf5Var;
            cf5Var.setGravity(17);
            cf5Var.setTextColor(-1);
            cf5Var.setTypeface(bm.o());
            cf5Var.setTextSize(60);
            uf5Var.b.addView(cf5Var, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            vva vvaVar2 = new vva(launchActivity);
            uf5Var.L1 = vvaVar2;
            vvaVar2.setGravity(17);
            vvaVar2.setTextColor(-1);
            vvaVar2.setTypeface(bm.o());
            vvaVar2.setTextSize(18);
            uf5Var.b.addView(vvaVar2, h3f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        df5 df5Var = new df5(uf5Var, launchActivity);
        uf5Var.F1 = df5Var;
        df5Var.setClipToPadding(false);
        df5Var.setClipChildren(false);
        kf5 kf5Var = new kf5(uf5Var);
        uf5Var.M1 = kf5Var;
        kf5Var.o = f73Var;
        kf5Var.d = (short) 350;
        kf5Var.c = (short) 350;
        kf5Var.e = (short) 350;
        kf5Var.C = false;
        df5Var.setItemAnimator(kf5Var);
        df5Var.setOnScrollListener(new ef5(uf5Var));
        df5Var.setVerticalScrollBarEnabled(false);
        uf5Var.getContext();
        rh4 rh4Var = new rh4(q5 ? 6 : 2, df5Var);
        uf5Var.N1 = rh4Var;
        df5Var.setLayoutManager(rh4Var);
        xc5 xc5Var = new xc5(uf5Var);
        uf5Var.i1 = xc5Var;
        rh4Var.O = xc5Var;
        df5Var.i(new yc5(uf5Var));
        rh4Var.W = false;
        uf5Var.b.addView(df5Var, h3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        df5Var.setAdapter(pf5Var);
        df5Var.setTopBottomSelectorRadius(13);
        ezb.I(cyb.Ng, df5Var);
        df5Var.setOnItemClickListener(new ww2((Object) uf5Var, (Object) launchActivity, (Object) ze2Var, (byte) 13));
        df5Var.setOnItemLongClickListener(new lc5(uf5Var, (byte) 3));
        dg9 dg9Var = new dg9(launchActivity);
        uf5Var.b4 = dg9Var;
        uf5Var.b.addView(dg9Var, h3f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        ci5 ci5Var = new ci5(ze2Var, uf5Var.a, uf5Var);
        uf5Var.c4 = ci5Var;
        dg9Var.setAdapter(ci5Var);
        ac5 ac5Var = new ac5(6, false);
        dg9Var.setLayoutManager(ac5Var);
        ac5Var.O = new ad5(uf5Var);
        final byte b2 = 1;
        dg9Var.setOnItemClickListener(new rf9(uf5Var) { // from class: jc5
            public final /* synthetic */ uf5 b;

            {
                this.b = uf5Var;
            }

            @Override // rf9
            public final void c(int i6, View view) {
                byte b3 = b2;
                uf5 uf5Var2 = this.b;
                switch (b3) {
                    case 0:
                        zf5 zf5Var = (zf5) view;
                        if (zf5Var.getVideoParticipant() != null) {
                            uf5Var2.Q0(zf5Var.getVideoParticipant());
                            break;
                        } else {
                            uf5Var2.Q0(new af2(zf5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bg5 bg5Var = (bg5) view;
                        if (bg5Var.getParticipant() != null) {
                            uf5Var2.Q0(bg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.o = f73Var;
        ve3Var.d = (short) 350;
        ve3Var.c = (short) 350;
        ve3Var.e = (short) 350;
        dg9Var.setItemAnimator(new bd5(uf5Var));
        dg9Var.setOnScrollListener(new cd5(uf5Var));
        ci5Var.H(dg9Var, false, false);
        dg9Var.setVisibility(8);
        dd5 dd5Var = new dd5(uf5Var, launchActivity);
        uf5Var.k1 = dd5Var;
        int t0 = cyb.t0(cyb.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        uf5Var.I2 = new Matrix();
        uf5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        uf5Var.J2 = paint;
        paint.setShader(uf5Var.H2);
        ql0 ql0Var = new ql0(9);
        uf5Var.C2 = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        uf5Var.D2 = ql0Var2;
        ql0Var.a = bm.M(62.0f) * 0.45454547f;
        ql0Var.b = bm.M(72.0f) * 0.45454547f;
        ql0Var.b();
        ql0Var2.a = bm.M(65.0f) * 0.45454547f;
        ql0Var2.b = bm.M(75.0f) * 0.45454547f;
        ql0Var2.b();
        int i6 = cyb.rh;
        ql0Var.d.setColor(hp2.o(cyb.t0(i6), 38));
        ql0Var2.d.setColor(hp2.o(cyb.t0(i6), 76));
        twc twcVar = new twc(launchActivity, 50.0f);
        uf5Var.o1 = twcVar;
        twcVar.setCheckable(true);
        twcVar.setTextSize(12);
        dd5Var.a(twcVar);
        twcVar.setOnClickListener(new ic5(uf5Var, (byte) 6));
        twc twcVar2 = new twc(launchActivity, 50.0f);
        uf5Var.n1 = twcVar2;
        twcVar2.setCheckable(true);
        twcVar2.setTextSize(12);
        twcVar2.d(false, false);
        twcVar2.setCrossOffset(-bm.O(3.5f));
        twcVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, hi6.L0(2131743043), false, false);
        twc twcVar3 = new twc(launchActivity, 50.0f);
        uf5Var.l1 = twcVar3;
        twcVar3.setCheckable(true);
        twcVar3.setTextSize(12);
        twcVar3.d(false, false);
        gb9 gb9Var = new gb9(launchActivity);
        twcVar3.addView(gb9Var, h3f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        db9 db9Var2 = new db9(R.raw.camera_flip, bm.M(24.0f), bm.M(24.0f), true, null);
        uf5Var.s4 = db9Var2;
        gb9Var.setAnimation(db9Var2);
        twcVar3.setOnClickListener(new ic5(uf5Var, (byte) 9));
        dd5Var.a(twcVar3);
        twc twcVar4 = new twc(launchActivity, 50.0f);
        uf5Var.m1 = twcVar4;
        twcVar4.setCheckable(true);
        twcVar4.setTextSize(12);
        twcVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        uf5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uf5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        twcVar4.addView(imageView, h3f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        twcVar4.setOnClickListener(new ic5(uf5Var, (byte) 10));
        dd5Var.a(twcVar4);
        dd5Var.a(twcVar2);
        twc twcVar5 = new twc(launchActivity, 50.0f);
        uf5Var.p1 = twcVar5;
        twcVar5.setTextSize(12);
        twcVar5.c(R.drawable.calls_decline, -1, cyb.t0(cyb.mh), 0.3f, false, hi6.L0(2131742918), false, false);
        final byte b3 = 1;
        twcVar5.setOnClickListener(new View.OnClickListener(uf5Var) { // from class: oc5
            public final /* synthetic */ uf5 b;

            {
                this.b = uf5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                uf5 uf5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = uf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            uf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, rv7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                uf5Var2.G1(true, false);
                                uf5Var2.F1(false);
                                uf5Var2.P2.B();
                                uf5Var2.y0(true);
                                uf5Var2.k1.requestLayout();
                                break;
                            } else {
                                uf5Var2.Y1[0].d(1, false);
                                if (uf5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    me5 me5Var = new me5(uf5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    uf5Var2.p2 = me5Var;
                                    me5Var.setBottomPadding(uf5Var2.b.getPaddingBottom());
                                    uf5Var2.c.addView(uf5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        qd5 qd5Var = uf5Var2.P3;
                        dx3 dx3Var = qd5Var.i0;
                        if (qd5Var.h0) {
                            bm.r(dx3Var);
                        }
                        bm.g3(dx3Var, 3000L);
                        qd5Var.h0 = true;
                        ze2 ze2Var2 = uf5Var2.P2;
                        if (ze2Var2 != null && !ze2Var2.k()) {
                            uf5Var2.z1();
                            uf5.g1(launchActivity3, new kc5(uf5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            uf5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        twc twcVar6 = new twc(launchActivity, 50.0f);
        uf5Var.q1 = twcVar6;
        twcVar6.setCheckable(true);
        twcVar6.b(true, false);
        twcVar6.setTextSize(12);
        twcVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, hi6.L0(2131742848), false, false);
        ed5 ed5Var = new ed5(uf5Var, launchActivity);
        uf5Var.s1 = ed5Var;
        ed5Var.setAnimation(db9Var);
        ed5Var.setScaleType(ImageView.ScaleType.CENTER);
        twc twcVar7 = new twc(launchActivity, 50.0f);
        uf5Var.r1 = twcVar7;
        twcVar7.setDrawBackground(false);
        twcVar7.setTextSize(12);
        twcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        twcVar7.addView(ed5Var, h3f.e(50, 50, 49));
        dd5Var.a(twcVar7);
        twcVar7.setOnClickListener(new gd5(uf5Var));
        dd5Var.a(twcVar6);
        dd5Var.a(twcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        uf5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(cyb.t0(cyb.xh));
        oe5Var.setAlpha(0.0f);
        oe5Var.getBackButton().setScaleX(0.9f);
        oe5Var.getBackButton().setScaleY(0.9f);
        oe5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        oe5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        oe5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        oe5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(hi6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new lc5(uf5Var, (byte) 5));
        int i7 = cyb.Rg;
        ezb.Q(t7Var, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var.setOnClickListener(new ic5(uf5Var, (byte) 11));
        t7Var.O(cyb.t0(i), false);
        t7Var.O(cyb.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(hi6.L0(2131754803));
        ezb.Q(t7Var2, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var2.setOnClickListener(new ic5(uf5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, cyb.t0(i));
        uf5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(hi6.L0(2131754803));
        ezb.Q(t7Var3, cyb.b0(cyb.t0(i7), 6), null, ezb.M(i7));
        t7Var3.setOnClickListener(new ic5(uf5Var, b));
        hd5 hd5Var = new hd5(uf5Var, launchActivity, launchActivity);
        uf5Var.T2 = hd5Var;
        jd5 jd5Var = new jd5(launchActivity);
        uf5Var.C1 = jd5Var;
        jd5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        uf5Var.V2 = paint2;
        paint2.setColor(-12761513);
        kd5 kd5Var = new kd5(uf5Var, uf5Var.getContext());
        uf5Var.U2 = kd5Var;
        ezb.X(kd5Var, i, uf5Var.H0);
        kd5Var.setTextSize(1, 11.0f);
        kd5Var.setText(hi6.L0(2131743028));
        kd5Var.setMaxLines(1);
        kd5Var.setGravity(17);
        kd5Var.setTypeface(bm.o());
        kd5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!uf5Var.d1()) {
            kd5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(uf5Var.getContext());
        uf5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(hd5Var, h3f.l(1.0f, 0, -2));
        linearLayout.addView(kd5Var, h3f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        uf5Var.b.addView(jd5Var, h3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.b.addView(linearLayout, h3f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        uf5Var.b.addView(oe5Var, h3f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        uf5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, h3f.o(48, 48));
        linearLayout2.addView(t7Var2, h3f.o(48, 48));
        linearLayout2.addView(t7Var, h3f.o(48, 48));
        uf5Var.b.addView(linearLayout2, h3f.e(-2, 48, 53));
        View view = new View(launchActivity);
        uf5Var.V1 = view;
        view.setAlpha(0.0f);
        ezb.h(cyb.P5, null, view);
        uf5Var.b.addView(view, h3f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            uf5Var.Y1[i8] = new ld5(uf5Var, launchActivity);
            uf5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            uf5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            uf5Var.b.addView(uf5Var.Y1[i8], h3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        uf5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(rv7.O3));
        uf5Var.X2.h(l5Var, bm.M(48.0f));
        uf5Var.X2.setShowSubmenuByMove(false);
        int i9 = cyb.Ng;
        ezb.Q(l5Var, cyb.V(cyb.t0(i9), 6, 6), null, ezb.M(i9));
        t7 t7Var4 = uf5Var.X2;
        c8 d = t7Var4.d(1, 0, null, hi6.L0(2131742955), true, true, t7Var4.n0);
        uf5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = uf5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, hi6.L0(2131742908), true, true, t7Var5.n0);
        uf5Var.m3 = d2;
        d2.o(false, true);
        int i10 = cyb.fh;
        d.setCheckColor(i10);
        d.d(cyb.t0(i10), cyb.t0(i10));
        d2.setCheckColor(i10);
        d2.d(cyb.t0(i10), cyb.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(cyb.t0(cyb.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = uf5Var.X2.f(null, hi6.L0(2131742953), 10, true, R.drawable.msg_voice_speaker);
        uf5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = uf5Var.X2.f(null, hi6.L0(2131742836), 11, true, R.drawable.msg_noise_on);
        uf5Var.d3 = f2;
        f2.setItemHeight(56);
        lf6 lf6Var = new lf6(kf6.a());
        uf5Var.f3 = lf6Var;
        c8 f3 = uf5Var.X2.f(lf6Var, hi6.L0(2131744872), 14, false, 0);
        uf5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(hi6.L0(kf6.a() ? 2131744870 : 2131744871));
        f3.getRightIcon().setBackground(cyb.b0(cyb.t0(i9), 1));
        int i11 = (hi6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = hi6.a0;
        rightIcon.setLayoutParams(h3f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(hp2.f(0.3f, cyb.t0(cyb.Pg), -16777216));
        boolean z3 = hi6.a0;
        FrameLayout.LayoutParams d3 = h3f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = hi6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = hi6.a0 ? 0 : bm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        uf5Var.e3.getRightIcon().setContentDescription(hi6.L0(2131744843));
        uf5Var.e3.getRightIcon().setOnClickListener(new ic5(uf5Var, (byte) 1));
        TextView b4 = uf5Var.X2.b(hp2.f(0.3f, cyb.t0(cyb.Pg), -16777216));
        uf5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        c8 f4 = uf5Var.X2.f(uf5Var.S2, hi6.L0(bf2.W(uf5Var.O2) ? 2131743039 : 2131742938), 6, true, R.drawable.msg_edit);
        uf5Var.b3 = f4;
        c8 f5 = uf5Var.X2.f(uf5Var.S2, hi6.L0(2131742939), 7, false, R.drawable.msg_permissions);
        uf5Var.i3 = f5;
        c8 e = uf5Var.X2.e(3, R.drawable.msg_link, hi6.L0(2131742891));
        uf5Var.a3 = e;
        qf5 qf5Var = new qf5();
        uf5Var.S2 = qf5Var;
        c8 e2 = uf5Var.X2.e(9, R.drawable.msg_screencast, hi6.L0(2131742990));
        uf5Var.k3 = e2;
        c8 f6 = uf5Var.X2.f(qf5Var, hi6.L0(2131742902), 5, true, 0);
        uf5Var.j3 = f6;
        qf5Var.g = f6.getImageView();
        c8 e3 = uf5Var.X2.e(12, R.drawable.menu_stream_comments_24, hi6.L0(2131743038));
        uf5Var.o3 = e3;
        c8 e4 = uf5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, hi6.L0(2131743040));
        uf5Var.p3 = e4;
        c8 e5 = uf5Var.X2.e(4, R.drawable.msg_cancel, hi6.L0(uf5Var.b1() ? 2131742933 : bf2.W(uf5Var.O2) ? 2131743035 : 2131742934));
        uf5Var.n3 = e5;
        uf5Var.X2.setPopupItemsSelectorColor(cyb.t0(cyb.Ng));
        uf5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = cyb.Qg;
        e3.d(cyb.t0(i13), cyb.t0(i13));
        e4.d(cyb.t0(i13), cyb.t0(i13));
        uf5Var.c3.d(cyb.t0(i13), cyb.t0(i13));
        uf5Var.d3.d(cyb.t0(i13), cyb.t0(i13));
        u1(uf5Var.e3, cyb.t0(i13));
        int i14 = cyb.eh;
        e5.d(cyb.t0(i14), cyb.t0(i14));
        e.d(cyb.t0(i13), cyb.t0(i13));
        f4.d(cyb.t0(i13), cyb.t0(i13));
        f5.d(cyb.t0(i13), cyb.t0(i13));
        f6.d(cyb.t0(i13), cyb.t0(i13));
        e2.d(cyb.t0(i13), cyb.t0(i13));
        if (uf5Var.P2 != null) {
            uf5Var.Y0();
        }
        if (uf5Var.b1()) {
            uf5Var.e2 = new if5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            uf5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        uf5Var.I1(false);
        uf5Var.D1.getTitleTextView().setOnClickListener(new ic5(uf5Var, (byte) 2));
        md5 md5Var = new md5(uf5Var, launchActivity);
        uf5Var.a4 = md5Var;
        nd5 nd5Var = new nd5(uf5Var);
        uf5Var.z4 = nd5Var;
        final byte b5 = 0;
        md5Var.setClipToPadding(false);
        nd5Var.C = false;
        nd5Var.o = f73.f;
        nd5Var.d = (short) 350;
        nd5Var.c = (short) 350;
        nd5Var.e = (short) 350;
        md5Var.setItemAnimator(nd5Var);
        md5Var.setOnScrollListener(new od5(uf5Var));
        md5Var.setClipChildren(false);
        nb6 nb6Var = new nb6();
        nb6Var.i1(0);
        md5Var.setLayoutManager(nb6Var);
        ag5 ag5Var = new ag5(ze2Var, uf5Var.a, uf5Var);
        uf5Var.d4 = ag5Var;
        md5Var.setAdapter(ag5Var);
        ag5Var.F(md5Var, false);
        md5Var.setOnItemClickListener(new rf9(uf5Var) { // from class: jc5
            public final /* synthetic */ uf5 b;

            {
                this.b = uf5Var;
            }

            @Override // rf9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                uf5 uf5Var2 = this.b;
                switch (b32) {
                    case 0:
                        zf5 zf5Var = (zf5) view4;
                        if (zf5Var.getVideoParticipant() != null) {
                            uf5Var2.Q0(zf5Var.getVideoParticipant());
                            break;
                        } else {
                            uf5Var2.Q0(new af2(zf5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        bg5 bg5Var = (bg5) view4;
                        if (bg5Var.getParticipant() != null) {
                            uf5Var2.Q0(bg5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        md5Var.setOnItemLongClickListener(new lc5(uf5Var, b5));
        md5Var.setVisibility(8);
        md5Var.i(new pd5());
        qd5 qd5Var = new qd5(uf5Var, launchActivity, uf5Var.F1, md5Var, uf5Var.N3, uf5Var.P2, this);
        uf5Var.P3 = qd5Var;
        qd5Var.setClipChildren(false);
        ag5Var.E(uf5Var.N3, qd5Var);
        if (uf5Var.b4 != null) {
            uf5Var.c4.G(uf5Var.N3, qd5Var);
        }
        rd5 rd5Var = new rd5(uf5Var, launchActivity);
        uf5Var.p4 = rd5Var;
        sd5 sd5Var = new sd5(uf5Var, launchActivity, uf5Var.D1, uf5Var.F1, rd5Var);
        uf5Var.h1 = sd5Var;
        sd5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        sd5Var.setInvalidateWithParent(true);
        rd5Var.setProfileGalleryView(sd5Var);
        ud5 ud5Var = new ud5(uf5Var, launchActivity);
        uf5Var.o4 = ud5Var;
        ud5Var.setVisibility(8);
        sd5Var.setVisibility(0);
        sd5Var.b(new vd5(uf5Var));
        wd5 wd5Var = new wd5(uf5Var, launchActivity);
        uf5Var.Q3 = wd5Var;
        uf5Var.b.addView(qd5Var);
        qd5Var.addView(md5Var, h3f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        uf5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        uf5Var.v4 = view4;
        int[] iArr = uf5Var.y4;
        iArr[0] = uf5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, uf5Var.y4);
        uf5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        uf5Var.b.addView(view4, h3f.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        uf5Var.w4 = view5;
        view5.setBackgroundColor(uf5Var.y4[0]);
        uf5Var.b.addView(view5, h3f.e(-1, 0, 83));
        og5 og5Var = new og5(launchActivity);
        uf5Var.R1 = og5Var;
        og5Var.setDelegate(new xd5(uf5Var));
        og5Var.setClickCellDelegate(new yd5(uf5Var));
        ze2 ze2Var2 = uf5Var.P2;
        if (ze2Var2 != null) {
            og5Var.I0(uf5Var.j1.a, ze2Var2.h(false));
        }
        uf5Var.b.addView(og5Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nf6 nf6Var = new nf6(launchActivity);
        uf5Var.g3 = nf6Var;
        nf6Var.setOnContentHeightChanged(new kc5(uf5Var, (byte) 1));
        uf5Var.b.addView(nf6Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.h3 = new kf6(new zd5(uf5Var));
        jo joVar = new jo(launchActivity, false, true, true);
        uf5Var.B1 = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTypeface(bm.o());
        uf5Var.b.addView(uf5Var.k1);
        ae5 ae5Var = new ae5(uf5Var, launchActivity, uf5Var.A1, LaunchActivity.Q(), uf5Var.H0);
        uf5Var.w1 = ae5Var;
        ae5Var.K = true;
        ae5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(uf5Var.S1)});
        ae5Var.getEditText().setLinkTextColor(-11683585);
        ae5Var.setHint(hi6.L0(2131743486));
        ae5Var.getEditText().addTextChangedListener(new be5(uf5Var));
        ae5Var.v();
        ce5 ce5Var = new ce5(uf5Var, launchActivity);
        uf5Var.v1 = ce5Var;
        uf5Var.b.addView(ce5Var, h3f.c(-1.0f, -1));
        de5 de5Var = new de5(launchActivity);
        uf5Var.u1 = de5Var;
        de5Var.addView(ae5Var, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        de5Var.addView(joVar, h3f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        joVar.setTranslationY(-bm.M(20.0f));
        uf5Var.b.addView(de5Var, h3f.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        uf5Var.y1 = imageView2;
        int i15 = cyb.c6;
        ezb.R(imageView2, cyb.c0(uf5Var.Q(i15), 1, -1), null, ezb.M(i15), uf5Var.H0);
        int i16 = cyb.Z6;
        yxb yxbVar = uf5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView2, i16, yxbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new ic5(uf5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        uf5Var.x1 = imageView3;
        ezb.R(imageView3, cyb.c0(uf5Var.Q(i15), 1, -1), null, ezb.M(i15), uf5Var.H0);
        ezb.s(imageView3, cyb.p6, uf5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new ic5(uf5Var, (byte) 4));
        de5Var.addView(imageView2, h3f.e(48, 48, 85));
        de5Var.addView(imageView3, h3f.e(48, 48, 85));
        uf5Var.b.addView(wd5Var);
        ud5Var.addView(sd5Var, h3f.c(-1.0f, -1));
        ud5Var.addView(rd5Var, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        uf5Var.b.addView(ud5Var, h3f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        uf5Var.y0(false);
        uf5Var.E1.f();
        if (r5) {
            uf5Var.c4.I(uf5Var.b4, false);
        }
        uf5Var.y2 = uf5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            uf5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (bf2.T(uf5Var.O2) && (chat2 = uf5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            uf5Var.b.addView(textView, h3f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            oy7 oy7Var = new oy7(launchActivity);
            oy7Var.setTextColor(-1);
            oy7Var.setSelectorColor(-9598483);
            oy7Var.setTextOffset(bm.M(10.0f));
            oy7Var.setItemCount(5);
            fe5 fe5Var = new fe5(launchActivity);
            fe5Var.setItemCount(5);
            fe5Var.setTextColor(-1);
            fe5Var.setSelectorColor(-9598483);
            fe5Var.setTextOffset(-bm.M(10.0f));
            ge5 ge5Var = new ge5(launchActivity);
            ge5Var.setItemCount(5);
            ge5Var.setTextColor(-1);
            ge5Var.setSelectorColor(-9598483);
            ge5Var.setTextOffset(-bm.M(34.0f));
            he5 he5Var = new he5(launchActivity);
            uf5Var.I1 = he5Var;
            he5Var.setLines(1);
            he5Var.setSingleLine(true);
            he5Var.setEllipsize(TextUtils.TruncateAt.END);
            he5Var.setGravity(17);
            he5Var.setTextColor(-1);
            he5Var.setTypeface(bm.o());
            he5Var.setTextSize(1, 14.0f);
            uf5Var.b.addView(he5Var, h3f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            he5Var.setOnClickListener(new mc5(uf5Var, oy7Var, fe5Var, ge5Var, chat, k5Var, inputPeer2, (byte) 0));
            je5 je5Var = new je5(launchActivity2, oy7Var, fe5Var, ge5Var);
            uf5Var.G1 = je5Var;
            je5Var.setWeightSum(1.0f);
            je5Var.setOrientation(0);
            uf5Var.b.addView(je5Var, h3f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            je5Var.addView(oy7Var, h3f.l(0.5f, 0, rv7.s4));
            oy7Var.setMinValue(0);
            oy7Var.setMaxValue(365);
            oy7Var.setWrapSelectorWheel(false);
            oy7Var.setFormatter(new yn0(currentTimeMillis, calendar, i17, (byte) 1));
            mu muVar = new mu((Object) this, (Object) oy7Var, (Object) fe5Var, (Object) ge5Var, (byte) 12);
            oy7Var.setOnValueChangedListener(muVar);
            fe5Var.setMinValue(0);
            fe5Var.setMaxValue(23);
            je5Var.addView(fe5Var, h3f.l(0.2f, 0, rv7.s4));
            fe5Var.setFormatter(new g95((byte) 1));
            fe5Var.setOnValueChangedListener(muVar);
            ge5Var.setMinValue(0);
            ge5Var.setMaxValue(59);
            ge5Var.setValue(0);
            ge5Var.setFormatter(new g95((byte) 2));
            je5Var.addView(ge5Var, h3f.l(0.3f, 0, rv7.s4));
            ge5Var.setOnValueChangedListener(muVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            oy7Var.setValue(i18 != i19 ? 1 : 0);
            ge5Var.setValue(i20);
            fe5Var.setValue(i21);
            uf5Var = this;
            dk.g(he5Var, textView, 0L, 604800L, 2, oy7Var, fe5Var, ge5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        ke5 ke5Var = new ke5(uf5Var, (ViewGroup) uf5Var.getWindow().getDecorView(), uf5Var.b);
        uf5Var.R3 = ke5Var;
        ke5Var.E = new le5(uf5Var);
        sd5Var.setPinchToZoomHelper(ke5Var);
        final byte b6 = 0;
        uf5Var.n1.setOnClickListener(new View.OnClickListener(uf5Var) { // from class: oc5
            public final /* synthetic */ uf5 b;

            {
                this.b = uf5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                uf5 uf5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = uf5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            uf5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, rv7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                uf5Var2.G1(true, false);
                                uf5Var2.F1(false);
                                uf5Var2.P2.B();
                                uf5Var2.y0(true);
                                uf5Var2.k1.requestLayout();
                                break;
                            } else {
                                uf5Var2.Y1[0].d(1, false);
                                if (uf5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    me5 me5Var = new me5(uf5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    uf5Var2.p2 = me5Var;
                                    me5Var.setBottomPadding(uf5Var2.b.getPaddingBottom());
                                    uf5Var2.c.addView(uf5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        qd5 qd5Var2 = uf5Var2.P3;
                        dx3 dx3Var = qd5Var2.i0;
                        if (qd5Var2.h0) {
                            bm.r(dx3Var);
                        }
                        bm.g3(dx3Var, 3000L);
                        qd5Var2.h0 = true;
                        ze2 ze2Var22 = uf5Var2.P2;
                        if (ze2Var22 != null && !ze2Var22.k()) {
                            uf5Var2.z1();
                            uf5.g1(launchActivity3, new kc5(uf5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            uf5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        uf5Var.E1(false);
        uf5Var.z1();
        uf5Var.F1(false);
        uf5Var.G1(false, false);
        uf5Var.p1(0.0f);
        uf5Var.H1();
        uf5Var.b.addView(new FrameLayout(launchActivity2), h3f.e(-1, rv7.d3, 87));
        uf5Var.q1.setOnClickListener(new ic5(uf5Var, (byte) 5));
        uf5Var.E0();
        r9f.a(uf5Var.n1);
        r9f.a(uf5Var.o1);
        r9f.a(uf5Var.l1);
        r9f.a(uf5Var.m1);
        r9f.a(uf5Var.r1);
        r9f.a(uf5Var.p1);
        r9f.a(uf5Var.q1);
        ViewGroup viewGroup2 = uf5Var.b;
        lc5 lc5Var = new lc5(uf5Var, (byte) 1);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(viewGroup2, lc5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        uf5 uf5Var;
        TLRPC.GroupCall groupCall;
        ze2 ze2Var;
        if (o5 == null && c0a.Q0 == null) {
            if (inputPeer != null) {
                ze2 g1 = lj7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                uf5 uf5Var2 = new uf5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = uf5Var2;
                uf5Var = uf5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (ze2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = ze2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !ze2Var.k()) {
                    if (c0a.Q0 != null || launchActivity == null) {
                        return;
                    }
                    c0a c0aVar = new c0a(launchActivity, k5Var, ze2Var, lj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c)));
                    c0a.Q0 = c0aVar;
                    c0aVar.show();
                    return;
                }
                TLRPC.Chat M0 = lj7.s1(k5Var.a).M0(Long.valueOf(ze2Var.c));
                ze2Var.b(true);
                uf5Var = new uf5(launchActivity, k5Var, ze2Var, M0, null, z, str);
                o5 = uf5Var;
                launchActivity2 = launchActivity;
            }
            uf5Var.X1 = launchActivity2;
            bm.f3(new fp3((byte) 11));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return hi6.M0(2131743053, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? hi6.M0(2131743054, null) : hi6.M0(2131743055, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? hi6.M0(2131743057, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? hi6.M0(2131743052, null) : hi6.a0(null, null, 2131743051, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? hi6.M0(2131743049, null) : hi6.M0(2131743050, null) : hi6.M0(2131743048, null);
    }

    public static String W0() {
        return k04.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            ze2 ze2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !bf2.w(14, chat)) {
                l1(ze2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            de deVar = alertDialog$Builder.a;
            if (isConference) {
                deVar.S = hi6.M0(2131743022, null);
                deVar.U = hi6.M0(2131743023, null);
            } else if (bf2.W(chat)) {
                deVar.S = hi6.M0(2131743025, null);
                deVar.U = hi6.M0(2131743026, null);
            } else {
                deVar.S = hi6.M0(2131742915, null);
                deVar.U = hi6.M0(2131742916, null);
            }
            sharedInstance.getAccount();
            dj2[] dj2VarArr = new dj2[1];
            LinearLayout i = ps9.i(context, 1);
            if (!sharedInstance.isConference() || (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator)) {
                dj2 dj2Var = new dj2(context, 1);
                dj2VarArr[0] = dj2Var;
                dj2Var.setBackground(cyb.K0(false));
                if (z) {
                    dj2VarArr[0].setTextColor(cyb.v0(null, cyb.d5, false));
                } else {
                    dj2VarArr[0].setTextColor(cyb.v0(null, cyb.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) dj2VarArr[0].getCheckBoxView();
                    int i2 = cyb.ah;
                    int i3 = cyb.Yg;
                    int i4 = cyb.Wg;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                dj2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    dj2VarArr[0].e(hi6.M0(2131743024, null), "", false, false, false);
                } else if (bf2.W(chat)) {
                    dj2VarArr[0].e(hi6.M0(2131743027, null), "", false, false, false);
                } else {
                    dj2VarArr[0].e(hi6.M0(2131742917, null), "", false, false, false);
                }
                dj2VarArr[0].setPadding(hi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, hi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                i.addView(dj2VarArr[0], h3f.o(-1, -2));
                dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            deVar.J = cyb.Yg;
            alertDialog$Builder.j(hi6.M0(2131742918, null), new fp1((Object) ze2Var, (Object) dj2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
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
                deVar.k(cyb.v0(null, cyb.dh, false));
            }
            deVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.eh, null);
            }
            deVar.p(cyb.v0(null, cyb.Qg, false));
        }
    }

    public static void l1(ze2 ze2Var, boolean z, long j, Runnable runnable) {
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
                    if (ab7.C1(((af2) arrayList.get(i)).a.peer) == ab7.C1(groupCallParticipant.peer)) {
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
        rv7.e().k(rv7.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final int A0() {
        df5 df5Var = this.F1;
        int childCount = df5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = df5Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0) {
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
        df5 df5Var = this.F1;
        int childCount = df5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.T(df5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : df5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - bm.M(14.0f)));
        float M = f + bm.M(14.0f) + a.getCurrentActionBarHeight();
        oe5 oe5Var = this.D1;
        Object tag = oe5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                oe5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(oe5Var.getTag() != null);
                ViewPropertyAnimator duration = oe5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -bm.M(14.0f)).setDuration(300L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                oe5Var.getTitleTextView().animate().translationY(!z ? 0.0f : bm.M(23.0f)).setDuration(300L).setInterpolator(f73Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                vva subtitleTextView = oe5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<vva, Float>) property, oe5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : bm.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(f73Var);
                this.F4.addListener(new fj4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(oe5Var.getAdditionalSubtitleTextView(), (Property<vva, Float>) property, !z ? 0.0f : bm.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(f73Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(oe5Var, (Property<oe5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<jd5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new te5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            oe5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(oe5Var.getTag() != null);
            ViewPropertyAnimator duration2 = oe5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -bm.M(14.0f)).setDuration(300L);
            f73 f73Var2 = f73.f;
            duration2.setInterpolator(f73Var2).start();
            oe5Var.getTitleTextView().animate().translationY(!z ? 0.0f : bm.M(23.0f)).setDuration(300L).setInterpolator(f73Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            vva subtitleTextView2 = oe5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<vva, Float>) property3, oe5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : bm.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(f73Var2);
            this.F4.addListener(new fj4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(oe5Var.getAdditionalSubtitleTextView(), (Property<vva, Float>) property3, !z ? 0.0f : bm.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(f73Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(oe5Var, (Property<oe5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<jd5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new te5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            t1(M);
        }
    }

    @Override // vy0
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return bf2.w(14, this.O2);
        }
        ze2 ze2Var = this.P2;
        return (ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        ze2 ze2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = kf6.a() && (ze2Var = this.P2) != null && !ze2Var.k() && o5 == this;
            kf6 kf6Var = this.h3;
            if (!z2) {
                if (kf6Var.d) {
                    kf6 kf6Var2 = this.h3;
                    if (kf6Var2.d) {
                        kf6Var2.d = false;
                        Thread thread = kf6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            kf6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    nf6 nf6Var = this.g3;
                    nf6Var.getClass();
                    ArrayList arrayList = new ArrayList(nf6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        mf6 mf6Var = (mf6) obj;
                        nf6Var.a.remove(mf6Var);
                        nf6Var.removeView(mf6Var);
                    }
                    return;
                }
                return;
            }
            if (kf6Var.d) {
                return;
            }
            final kf6 kf6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (kf6Var3.d) {
                return;
            }
            kf6Var3.d = true;
            final lp3 k0 = DictationAsr.k0(fq3.f(context, i2, j));
            boolean B = DictationAsr.B();
            kf6Var3.c = B;
            if (B) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.G()) {
                    jp3[] Z = DictationAsr.Z();
                    int length = Z.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        jp3 jp3Var = Z[i3];
                        if (DictationAsr.C(jp3Var) && DictationAsr.K(jp3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(k0);
            ps9.r(kf6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.B0((jp3) k0.b, false, new kp3() { // from class: hf6
                @Override // kp3
                public final void a(boolean z3) {
                    kf6 kf6Var4 = kf6.this;
                    lp3 lp3Var = k0;
                    if (kf6Var4.d) {
                        if (!z3) {
                            kf6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new z76(kf6Var4, lp3Var, (byte) 9), "LiveCaptions");
                        kf6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void C0() {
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
        tf5[] tf5VarArr;
        boolean z3;
        tf5 tf5Var;
        tf5 tf5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        db9 db9Var = this.z2;
        if (i == 7) {
            M0 = hi6.M0(2131742947, null);
            L5 = db9Var.L(rv7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = hi6.M0(2131742871, null);
                        str2 = hi6.M0(2131742855, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = db9Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? db9Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = db9Var.L(404);
                        } else if (b2 == 7) {
                            L3 = db9Var.L(376);
                        } else if (b2 == 6) {
                            L3 = db9Var.L(rv7.M3);
                        } else if (b2 == 2) {
                            L4 = db9Var.L(36);
                        } else {
                            L3 = db9Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = hi6.M0(b1() ? 2131742786 : 2131742785, null);
                        L3 = db9Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = hi6.M0(2131742845, null);
                        L3 = db9Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? db9Var.L(rv7.h5) : b3 == 6 ? db9Var.L(rv7.w4) : b3 == 1 ? db9Var.L(rv7.C2) : db9Var.L(136);
                            } else if (b3 == 5) {
                                L2 = db9Var.L(404);
                            } else if (b3 == 7) {
                                L2 = db9Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? db9Var.L(36) : db9Var.L(99);
                                    if (i != 3) {
                                        M0 = hi6.M0(2131751768, null);
                                    } else {
                                        M0 = hi6.M0(2131742845, null);
                                        str2 = hi6.M0(2131742844, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String x = !TextUtils.isEmpty(str) ? io4.x(M0, " ", str) : M0;
                                    twc twcVar = this.r1;
                                    twcVar.setContentDescription(x);
                                    twcVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    ed5 ed5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                db9Var.I(376);
                                            } else if (i == 7) {
                                                db9Var.I(rv7.C2);
                                            } else if (i == 6) {
                                                db9Var.I(rv7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    db9Var.I(376);
                                                } else if (b4 == 7) {
                                                    db9Var.I(rv7.O5);
                                                } else if (b4 == 6) {
                                                    db9Var.I(rv7.f3);
                                                } else if (b4 == 2) {
                                                    db9Var.I(0);
                                                    i2 = 0;
                                                    ed5Var.d();
                                                    ed5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    db9Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    db9Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    db9Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            db9Var.I(rv7.w4);
                                                        } else if (b5 == 6) {
                                                            db9Var.I(rv7.M3);
                                                        } else if (b5 == 1) {
                                                            db9Var.I(136);
                                                        } else {
                                                            db9Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        db9Var.I(376);
                                                    } else if (b5 == 7) {
                                                        db9Var.I(rv7.O5);
                                                    } else if (b5 == 6) {
                                                        db9Var.I(rv7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        db9Var.I(0);
                                                    } else {
                                                        db9Var.I(69);
                                                    }
                                                }
                                                ed5Var.d();
                                                ed5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        ed5Var.d();
                                        ed5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        db9Var.J(db9Var.f - 1, false, true);
                                        ed5Var.setVisibility(0);
                                    }
                                    twcVar.invalidate();
                                    b = this.v3;
                                    tf5VarArr = this.z3;
                                    if (tf5VarArr[b] == null) {
                                        tf5VarArr[b] = new tf5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            tf5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                tf5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{cyb.v0(null, cyb.Rh, false), cyb.v0(null, cyb.Th, false), cyb.v0(null, cyb.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    tf5 tf5Var3 = tf5VarArr[b7];
                                                    z3 = false;
                                                    tf5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{cyb.v0(null, cyb.sh, false), cyb.v0(null, cyb.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    tf5Var = tf5VarArr[this.v3];
                                                    tf5Var2 = this.C3;
                                                    if (tf5Var == tf5Var2) {
                                                        this.B3 = tf5Var2;
                                                        this.C3 = tf5Var;
                                                        if (tf5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        tf5Var = tf5Var2;
                                                    }
                                                    if (!z) {
                                                        if (tf5Var != null) {
                                                            byte b8 = tf5Var.i;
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
                                                tf5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{cyb.v0(null, cyb.oh, false), cyb.v0(null, cyb.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    tf5Var = tf5VarArr[this.v3];
                                    tf5Var2 = this.C3;
                                    if (tf5Var == tf5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = db9Var.L(rv7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            twc twcVar2 = this.r1;
                            twcVar2.setContentDescription(x);
                            twcVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            ed5 ed5Var2 = this.s1;
                            if (z) {
                            }
                            twcVar2.invalidate();
                            b = this.v3;
                            tf5VarArr = this.z3;
                            if (tf5VarArr[b] == null) {
                            }
                            z3 = false;
                            tf5Var = tf5VarArr[this.v3];
                            tf5Var2 = this.C3;
                            if (tf5Var == tf5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = hi6.M0(2131742841, null);
                        str2 = hi6.M0(2131742842, null);
                        L3 = db9Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    twc twcVar22 = this.r1;
                    twcVar22.setContentDescription(x);
                    twcVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    ed5 ed5Var22 = this.s1;
                    if (z) {
                    }
                    twcVar22.invalidate();
                    b = this.v3;
                    tf5VarArr = this.z3;
                    if (tf5VarArr[b] == null) {
                    }
                    z3 = false;
                    tf5Var = tf5VarArr[this.v3];
                    tf5Var2 = this.C3;
                    if (tf5Var == tf5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = hi6.M0(2131742884, null);
                L4 = db9Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                twc twcVar222 = this.r1;
                twcVar222.setContentDescription(x);
                twcVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                ed5 ed5Var222 = this.s1;
                if (z) {
                }
                twcVar222.invalidate();
                b = this.v3;
                tf5VarArr = this.z3;
                if (tf5VarArr[b] == null) {
                }
                z3 = false;
                tf5Var = tf5VarArr[this.v3];
                tf5Var2 = this.C3;
                if (tf5Var == tf5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = hi6.M0(2131742892, null);
            L5 = db9Var.L(rv7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        twc twcVar2222 = this.r1;
        twcVar2222.setContentDescription(x);
        twcVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        ed5 ed5Var2222 = this.s1;
        if (z) {
        }
        twcVar2222.invalidate();
        b = this.v3;
        tf5VarArr = this.z3;
        if (tf5VarArr[b] == null) {
        }
        z3 = false;
        tf5Var = tf5VarArr[this.v3];
        tf5Var2 = this.C3;
        if (tf5Var == tf5Var2) {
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
            wd5 wd5Var = this.Q3;
            if (wd5Var.getVisibility() == 0 && wd5Var.getAlpha() == 1.0f) {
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
        je5 je5Var = this.G1;
        if ((je5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (je5Var == null) {
                return;
            }
        }
        if (!z) {
            id5 id5Var = this.k4;
            bm.r(id5Var);
            id5Var.run();
            ze2 ze2Var = this.P2;
            df5 df5Var = this.F1;
            if (ze2Var == null || ze2Var.k()) {
                df5Var.setVisibility(4);
            } else {
                df5Var.setVisibility(0);
            }
            boolean W = bf2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(hi6.M0(2131743042, null));
            } else {
                c8Var.setText(hi6.M0(2131742949, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (f73.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            f73 f73Var = f73.f;
            this.L2 = f73Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * f73Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        je5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        cf5 cf5Var = this.K1;
        cf5Var.setAlpha(f);
        cf5Var.setScaleX(interpolation);
        cf5Var.setScaleY(interpolation);
        he5 he5Var = this.I1;
        he5Var.setScaleX(f3);
        he5Var.setScaleY(f3);
        he5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != je5Var.getVisibility()) {
            je5Var.setVisibility(i);
            he5Var.setVisibility(i);
        }
    }

    @Override // vy0
    public final void F() {
        LaunchActivity launchActivity;
        ze2 ze2Var;
        ze2 ze2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        qd5 qd5Var = this.P3;
        if (qd5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((vg5) arrayList2.get(i)).f();
                qd5Var.removeView((View) arrayList2.get(i));
                ((vg5) arrayList2.get(i)).e();
                ((vg5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (qd5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(qd5Var);
            }
        }
        kf6 kf6Var = this.h3;
        if (kf6Var.d) {
            kf6Var.d = false;
            Thread thread = kf6Var.e;
            if (thread != null) {
                thread.interrupt();
                kf6Var.e = null;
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
        ch5.k(getContext());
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
            rv7.e().a(new ue5(j, launchActivity2, k5Var), rv7.w2);
        } else {
            N0(launchActivity2, k5Var, null, null, false, null);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        de5 de5Var = this.u1;
        de5Var.setAlpha(f);
        ce5 ce5Var = this.v1;
        ce5Var.setAlpha(f);
        if (de5Var.getVisibility() != i) {
            de5Var.setVisibility(i);
            ce5Var.setVisibility(i);
            if (i == 8) {
                ae5 ae5Var = this.w1;
                if (ae5Var.isFocused()) {
                    ae5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        twc twcVar = this.o1;
        if (twcVar == null || twcVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dd5 dd5Var = this.k1;
        if (sharedInstance == null) {
            twcVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, hi6.M0(2131742991, null), false, z);
            boolean z2 = bf2.t0(this.O2) || (bf2.N(this.O2) && bf2.w(3, this.O2));
            vf5 vf5Var = (vf5) dd5Var.c.get(twcVar);
            if (vf5Var != null) {
                vf5Var.d.a(z2, z);
                twcVar.setEnabled(z2);
            }
            twcVar.b(true, false);
            return;
        }
        vf5 vf5Var2 = (vf5) dd5Var.c.get(twcVar);
        if (vf5Var2 != null) {
            vf5Var2.d.a(true, z);
            twcVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            twcVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, hi6.M0(2131743057, null), false, z);
        } else if (z4) {
            twcVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, hi6.M0(2131742793, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            twcVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, hi6.M0(2131743055, null), false, z);
        } else {
            twcVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, hi6.M0(2131742793, null), false, z);
        }
        twcVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            bm.O3(this.Q1, i);
        }
        twc twcVar2 = this.m1;
        if (twcVar2.getVisibility() == 0) {
            twcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            twcVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        jd9 jd9Var = this.z1;
        if (jd9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            jd9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            jd9 jd9Var2 = this.z1;
            if (jd9Var2.O0 || f != 1.0f) {
                return;
            }
            jd9Var2.O0 = true;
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
        twc twcVar;
        twc twcVar2;
        twc twcVar3;
        boolean z10;
        ze2 ze2Var = this.P2;
        twc twcVar4 = this.p1;
        int i3 = 6;
        if (ze2Var == null || ze2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            twcVar4.c(R.drawable.calls_decline, -1, cyb.v0(null, cyb.mh, false), 0.3f, false, hi6.M0(2131752000, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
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
                qd5 qd5Var = this.P3;
                int i6 = i5 + ((qd5Var == null && qd5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                twc twcVar5 = this.n1;
                if (z5) {
                    twcVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, hi6.M0(2131743043, null), !z11, z);
                    twcVar5.b(true, false);
                }
                twc twcVar6 = this.l1;
                if (i2 != 0) {
                    twcVar6.c(0, -1, 0, 1.0f, true, hi6.M0(2131742960, null), false, false);
                    twcVar6.b(true, false);
                }
                twc twcVar7 = this.m1;
                if (z8) {
                    twcVar = twcVar6;
                    twcVar2 = twcVar5;
                    twcVar3 = twcVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        bm.O3(this.Q1, i7);
                    }
                    twcVar2 = twcVar5;
                    twcVar = twcVar6;
                    twcVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    twcVar3 = twcVar7;
                    z10 = z;
                    twcVar3.b(T0() != 1, z10);
                }
                twc twcVar8 = twcVar3;
                twcVar4.c(R.drawable.calls_decline, -1, cyb.v0(null, cyb.mh, false), 0.3f, false, hi6.M0(2131742918, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                twcVar2.d(true, z10);
                twcVar.d(true, z10);
                twcVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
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
        qd5 qd5Var2 = this.P3;
        int i62 = i52 + ((qd5Var2 == null && qd5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        twc twcVar52 = this.n1;
        if (z5) {
        }
        twc twcVar62 = this.l1;
        if (i2 != 0) {
        }
        twc twcVar72 = this.m1;
        if (z8) {
        }
        twc twcVar82 = twcVar3;
        twcVar4.c(R.drawable.calls_decline, -1, cyb.v0(null, cyb.mh, false), 0.3f, false, hi6.M0(2131742918, null), false, false);
        if (z9) {
            F1(false);
        }
        twcVar2.d(true, z10);
        twcVar.d(true, z10);
        twcVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        dd5 dd5Var = this.k1;
        if (z) {
            dd5Var.setTranslationX(0.0f);
            dd5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            dd5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            dd5Var.setTranslationY(0.0f);
        } else {
            dd5Var.setTranslationX(0.0f);
            dd5Var.setTranslationY(on0Var.e * bm.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        oe5 oe5Var = this.D1;
        if (oe5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                qd5 qd5Var = this.P3;
                qd5Var.getClass();
                if (qd5Var.x.get(ab7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long C1 = ab7.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = lj7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = lj7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(rlc.k(user, true), new dic(bm.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new dic(bm.o()), 0);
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
            String J0 = hi6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            oe5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        oe5Var.getSubtitleTextView().k(hi6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            oe5Var.invalidate();
            oe5Var.getSubtitleTextView().setPivotX(0.0f);
            oe5Var.getSubtitleTextView().setPivotY(oe5Var.getMeasuredHeight() >> 1);
            oe5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            bm.U3(oe5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        md5 md5Var = this.a4;
        if (z) {
            md5Var.setTranslationX(0.0f);
            md5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        on0 on0Var = this.k5;
        if (z2) {
            md5Var.setTranslationX(on0Var.e * bm.M(94.0f));
            md5Var.setTranslationY(0.0f);
        } else {
            md5Var.setTranslationX(0.0f);
            md5Var.setTranslationY(on0Var.e * bm.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        ze2 ze2Var = this.P2;
        hd5 hd5Var = this.T2;
        if (ze2Var == null) {
            if (bf2.W(this.O2)) {
                hd5Var.b(hi6.M0(2131743016, null), z);
                return;
            } else {
                hd5Var.b(hi6.M0(2131742895, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ze2Var.b.title);
        oe5 oe5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(oe5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                oe5 oe5Var2 = this.D1;
                if (z) {
                    oe5Var2.R(chat2.title, true, 180L, null);
                    oe5Var.getTitleTextView().setOnClickListener(new ic5(this, (byte) 8));
                } else {
                    oe5Var2.setTitle(chat2.title);
                }
                if (!bf2.W(this.O2)) {
                    hd5Var.b(hi6.M0(2131742860, null), z);
                } else if (d1()) {
                    hd5Var.b(this.O2.title, z);
                } else {
                    hd5Var.b(hi6.M0(2131743001, null), z);
                }
            } else if (this.O2 == null) {
                oe5Var.setTitle(hi6.M0(2131751782, null));
                hd5Var.b(hi6.M0(2131751782, null), z);
            }
        } else if (!this.P2.b.title.equals(oe5Var.getTitle())) {
            ze2 ze2Var2 = this.P2;
            oe5 oe5Var3 = this.D1;
            if (z) {
                oe5Var3.R(ze2Var2.b.title, true, 180L, null);
                oe5Var.getTitleTextView().setOnClickListener(new ic5(this, (byte) 7));
            } else {
                oe5Var3.setTitle(ze2Var2.b.title);
            }
            hd5Var.b(this.P2.b.title, z);
        }
        vva titleTextView = oe5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                hd5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                hd5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new rf5(titleTextView));
            TextView textView = hd5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rf5(textView), (Drawable) null);
            TextView nextTextView = hd5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new rf5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        vdd vddVar = this.s3;
        float U1 = bm.U1(r5 ? (1.0f - this.n5.e) * bm.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f), -((vddVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f)), vddVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        nf6 nf6Var = this.g3;
        if (nf6Var != null) {
            i = nf6Var.getContentHeight();
            nf6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f2 = i;
        og5 og5Var = this.R1;
        og5Var.setTranslationY(U1 - f2);
        og5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        i31 i31Var;
        if (this.E != null) {
            int M = bm.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - bm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(bm.U1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + bm.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            e41 e41Var = e41.x;
            if (e41Var == null || (i31Var = e41Var.e) == null || i31Var.getParent() == null || i31Var.getParent().getParent() != this.E) {
                return;
            }
            i31Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * bm.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float U1 = bm.U1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(U1);
        imageView.setScaleY(bm.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float U12 = bm.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(bm.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        vg5 vg5Var = this.K4;
        if (vg5Var != null) {
            vg5Var.a.setRoundCorners(bm.M(8.0f));
            vg5 vg5Var2 = this.K4;
            vg5Var2.h = false;
            vg5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        ji5 ji5Var = this.I4;
        if (ji5Var != null && !this.M4 && ji5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        ji5 ji5Var2 = this.I4;
        if (ji5Var2 != null) {
            ji5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        zf5 zf5Var = this.L4;
        if (zf5Var != null) {
            zf5Var.getAvatarImageView().setAlpha(1.0f);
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

    @Override // vy0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = cyb.th;
            iArr[0] = cyb.v0(null, i2, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.uh, false), cyb.v0(null, cyb.ih, false));
            iArr[2] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = cyb.v0(null, cyb.sh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.hh, false), cyb.v0(null, cyb.ih, false));
            iArr[2] = cyb.v0(null, cyb.gh, false);
        } else if (i == 1) {
            iArr[0] = cyb.v0(null, cyb.ph, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.kh, false), cyb.v0(null, cyb.lh, false));
            iArr[2] = cyb.v0(null, cyb.jh, false);
        } else if (c1(i)) {
            iArr[0] = cyb.v0(null, cyb.Th, false);
            iArr[1] = cyb.v0(null, cyb.Uh, false);
            iArr[2] = cyb.v0(null, cyb.Vh, false);
        } else {
            int i3 = cyb.th;
            iArr[0] = cyb.v0(null, i3, false);
            iArr[1] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.vh, false), cyb.v0(null, cyb.wh, false));
            iArr[2] = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = hp2.f(0.5f, cyb.v0(null, cyb.Rh, false), cyb.v0(null, cyb.Th, false));
        } else if (i == 1) {
            iArr[3] = hp2.f(0.75f, cyb.v0(null, cyb.kh, false), hp2.f(0.5f, cyb.v0(null, cyb.oh, false), cyb.v0(null, cyb.qh, false)));
        } else {
            iArr[3] = hp2.f(0.5f, cyb.v0(null, cyb.sh, false), cyb.v0(null, cyb.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(af2 af2Var) {
        af2 af2Var2;
        if (af2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            qd5 qd5Var = this.P3;
            if (qd5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            df5 df5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    df5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (af2Var == null) {
                    if (df5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = df5Var.getViewTreeObserver();
                        se5 se5Var = new se5(this, b);
                        this.e4 = se5Var;
                        viewTreeObserver.addOnPreDrawListener(se5Var);
                        return;
                    }
                    df5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = df5Var.getViewTreeObserver();
                    se5 se5Var2 = new se5(this, objArr == true ? 1 : 0);
                    this.e4 = se5Var2;
                    viewTreeObserver2.addOnPreDrawListener(se5Var2);
                    return;
                }
                md5 md5Var = this.a4;
                if (md5Var.getVisibility() == 0) {
                    qd5Var.h(af2Var);
                    bm.Y3(md5Var);
                    return;
                }
                md5Var.setVisibility(0);
                ag5 ag5Var = this.d4;
                ag5Var.G(md5Var, false);
                this.h2 = true;
                if (!qd5Var.b) {
                    ArrayList arrayList = ag5Var.e;
                    nb6 nb6Var = (nb6) md5Var.getLayoutManager();
                    if (nb6Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((af2) arrayList.get(i)).equals(af2Var)) {
                                nb6Var.g1(i, bm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = df5Var.getViewTreeObserver();
                z zVar = new z(this, af2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                df5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            ci5 ci5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (af2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    vg5 vg5Var = (vg5) arrayList4.get(i2);
                    bg5 bg5Var = vg5Var.c;
                    if (bg5Var != null) {
                        bg5Var.setRenderer(null);
                        zf5 zf5Var = vg5Var.d;
                        if (zf5Var != null) {
                            zf5Var.setRenderer(null);
                        }
                        bg5 bg5Var2 = vg5Var.e;
                        if (bg5Var2 != null) {
                            bg5Var2.setRenderer(null);
                        }
                        arrayList2.add(vg5Var.x);
                        vg5Var.b(false);
                        vg5Var.animate().alpha(0.0f).setListener(new ne5(this, vg5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                ci5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    vg5 vg5Var2 = (vg5) arrayList4.get(i3);
                    if (vg5Var2.e != null && ((af2Var2 = vg5Var2.x) == null || !af2Var2.equals(af2Var))) {
                        arrayList2.add(vg5Var2.x);
                        vg5Var2.b(false);
                        zf5 zf5Var2 = vg5Var2.d;
                        if (zf5Var2 != null) {
                            zf5Var2.setRenderer(null);
                        }
                        bg5 bg5Var3 = vg5Var2.c;
                        if (bg5Var3 != null) {
                            bg5Var3.setRenderer(null);
                        }
                        vg5Var2.animate().alpha(0.0f).setListener(new ne5(this, vg5Var2, b));
                    }
                }
                this.B4 = true;
                ci5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    bm.f3(new ri4(this, arrayList2, (byte) 24));
                }
            }
            boolean z2 = !qd5Var.b;
            ViewTreeObserver viewTreeObserver4 = df5Var.getViewTreeObserver();
            oq1 oq1Var = new oq1(this, af2Var, z2);
            this.e4 = oq1Var;
            viewTreeObserver4.addOnPreDrawListener(oq1Var);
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
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !bf2.t0(M0)) {
            TLRPC.ChatFull N0 = lj7.s1(i2).N0(U0());
            String K = bf2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? d37.o(lj7.s1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = lj7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ik1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                ze2 ze2Var = this.P2;
                exportgroupcallinvite.call = ze2Var.h(ze2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new qc5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            qd5 qd5Var = this.P3;
            if (qd5Var.b) {
                return qd5Var.getUndoView();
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
        og5 og5Var = this.R1;
        if (og5Var != null) {
            og5Var.I0(this.j1.a, ze2Var.h(false));
        }
        this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        cf5 cf5Var = this.K1;
        if (cf5Var == null || cf5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, cyb.v0(null, cyb.mh, false), 0.3f, false, hi6.M0(2131742918, null), false, true);
        F1(true);
        this.n3.setText(hi6.M0(bf2.W(this.O2) ? 2131743035 : 2131742934, null));
        df5 df5Var = this.F1;
        df5Var.setVisibility(0);
        t7 t7Var = this.Y2;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(df5Var, (Property<df5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(df5Var, (Property<df5, Float>) View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cf5Var, (Property<cf5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cf5Var, (Property<cf5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cf5Var, (Property<cf5, Float>) property, 0.0f);
        vva vvaVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property, 0.0f);
        vva vvaVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(vvaVar2, (Property<vva, Float>) property2, 0.0f), ObjectAnimator.ofFloat(vvaVar2, (Property<vva, Float>) property3, 0.0f), ObjectAnimator.ofFloat(vvaVar2, (Property<vva, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(f73.g);
        animatorSet.addListener(new te5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = lj7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                de[] deVarArr = {new de(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ze2 ze2Var = this.P2;
                invitetogroupcall.call = ze2Var.h(ze2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new uc5(this, j, deVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    bm.g3(new vc5(this, deVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = bm.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - bm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        ze2 ze2Var = this.P2;
        return ze2Var != null && ze2Var.b.rtmp_stream;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        af2 af2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = rv7.x2;
        df5 df5Var = this.F1;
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
                    bg4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                bm.g3(new kc5(this, b4), 3000L);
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
            int childCount = df5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = df5Var.getChildAt(i5);
                if (childAt instanceof ji5) {
                    ((ji5) childAt).a(true, false);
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
                        ArrayList arrayList = lj7.s1(k5Var.a).y;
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
                    if (si3.D(longValue)) {
                        TLRPC.User X1 = lj7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || rlc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = lj7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !bf2.r0(M0) || M0.verified || i4 != 0) {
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
        if (i == rv7.z2) {
            qd5 qd5Var = this.P3;
            if (qd5Var.b && this.P2 != null) {
                boolean c = qd5Var.c();
                ze2 ze2Var3 = this.P2;
                if (ze2Var3 != null && qd5Var.b && (af2Var = qd5Var.e) != null && ze2Var3.d.f(ab7.C1(af2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(ab7.C1(af2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = af2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && qd5Var.d != ab7.C1(groupCallParticipant3.peer)) {
                                af2Var2 = af2Var3;
                            }
                        }
                        i4++;
                    }
                    if (af2Var2 != null) {
                        Q0(af2Var2);
                    }
                }
            }
            qd5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == rv7.S4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == rv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = dk.K(getContext(), hi6.M0(2131742860, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? bf2.W(this.O2) ? hi6.M0(2131743006, null) : hi6.M0(2131742873, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? bf2.W(this.O2) ? hi6.M0(2131743032, null) : hi6.M0(2131742924, null) : o40.l(new StringBuilder(hi6.M0(2131751064, null)), "\n", str));
                K.i(new pc5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == rv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == rv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = ab7.C1(this.q2);
            ze2 ze2Var4 = this.P2;
            if (ze2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            bm.Y3(df5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(hi6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743060 : 2131742970, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == rv7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == rv7.C2) {
            int childCount2 = df5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                eh9 I = df5Var.I(df5Var.getChildAt(i4));
                if (I != null) {
                    View view = I.a;
                    if (view instanceof ji5) {
                        ji5 ji5Var = (ji5) view;
                        if (ji5Var.getParticipant() != null) {
                            ji5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == rv7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = ab7.C1(this.q2);
            if (this.P2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            bm.Y3(df5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(hi6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743061 : 2131742971, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == rv7.l0) {
            y0(true);
            bm.Y3(df5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = lj7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            bm.Y3(df5Var);
            return;
        }
        if (i == rv7.A2) {
            me5 me5Var = this.p2;
            if (me5Var != null) {
                me5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == rv7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if5 if5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            if5Var.b(strArr);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        bk5 bk5Var = this.u3;
        if (bk5Var != null) {
            bk5Var.dismiss();
        }
        this.h2 = true;
        rv7.e().k(rv7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        rv7.f(i).n(this, rv7.O0);
        rv7.f(i2).n(this, rv7.x2);
        rv7.f(i2).n(this, rv7.V);
        rv7.f(i2).n(this, rv7.w1);
        rv7.f(i2).n(this, rv7.C2);
        rv7.f(i2).n(this, rv7.G0);
        rv7.f(i2).n(this, rv7.l0);
        rv7.f(i2).n(this, 2);
        rv7.f(i2).n(this, rv7.A2);
        rv7.f(i2).n(this, rv7.z2);
        rv7.f(i2).n(this, rv7.V3);
        rv7.e().n(this, rv7.S4);
        rv7.e().n(this, rv7.E2);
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

    public final void e1(LaunchActivity launchActivity, ze2 ze2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ye2 ye2Var;
        if (view instanceof bg5) {
            Q0(((bg5) view).getParticipant());
            return;
        }
        if (view instanceof ji5) {
            v1((ji5) view);
            return;
        }
        boolean z2 = view instanceof cg5;
        final byte b = 0;
        final byte b2 = 1;
        pf5 pf5Var = this.E1;
        if (!z2) {
            if (i != pf5Var.x) {
                if (i != pf5Var.y) {
                    if (i == pf5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                ze2 ze2Var2 = this.P2;
                if (ze2Var2 == null || ze2Var2.b == null) {
                    return;
                }
                ylc ylcVar = new ylc(launchActivity, this.a, new r83());
                ze2 ze2Var3 = this.P2;
                ylcVar.o2.addAll(ze2Var3 != null ? (Collection) Collection.-EL.stream(ze2Var3.e).map(new h10((byte) 8)).collect(Collectors.toSet()) : null);
                ylcVar.a1(false, true);
                ylcVar.n2 = new kc5(this, (byte) 9);
                ylcVar.a1(false, true);
                ylcVar.p2 = new xg2((Object) this, (Object) ze2Var, (byte) 24);
                ylcVar.show();
                return;
            }
            if (bf2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && bf2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = lj7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                ze2 ze2Var4 = this.P2;
                bk5 bk5Var = new bk5(context, i2, chat2, N0, ze2Var4.d, ze2Var4.n);
                this.u3 = bk5Var;
                bk5Var.setOnDismissListener(new pc5(this, (byte) 3));
                bk5 bk5Var2 = this.u3;
                bk5Var2.W1 = new zc5(this);
                bk5Var2.show();
                return;
            }
            return;
        }
        cg5 cg5Var = (cg5) view;
        if (cg5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", cg5Var.getUser().id);
                if (cg5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - pf5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - pf5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - pf5Var.f;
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
                    s06 I = s06.I(this.c, this.H0, cg5Var);
                    I.l(R.drawable.msg_endcall, hi6.M0(2131749181, null), new Runnable(this) { // from class: sc5
                        public final /* synthetic */ uf5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ye2 ye2Var2 = ye2Var;
                            final uf5 uf5Var = this.b;
                            final byte b5 = 1;
                            uf5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: tc5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            uf5 uf5Var2 = uf5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ze2 ze2Var5 = uf5Var.P2;
                                    if (ze2Var5 != null) {
                                        ye2Var2.b = false;
                                        ze2Var5.k.put(l2, ye2Var2);
                                        uf5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: tc5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            uf5 uf5Var2 = uf5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                    lj7.s1(uf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ze2 ze2Var6 = uf5Var.P2;
                                    if (ze2Var6 != null) {
                                        ze2Var6.j.remove(l2);
                                        uf5Var.P2.n.remove(l2);
                                        uf5Var.P2.k.remove(l2);
                                        uf5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ye2Var.a());
                    I.b(R.drawable.msg_remove, hi6.M0(2131749192, null), new Runnable(this) { // from class: sc5
                        public final /* synthetic */ uf5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ye2 ye2Var2 = ye2Var;
                            final uf5 uf5Var = this.b;
                            final byte b5 = 1;
                            uf5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: tc5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            uf5 uf5Var2 = uf5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ze2 ze2Var5 = uf5Var.P2;
                                    if (ze2Var5 != null) {
                                        ye2Var2.b = false;
                                        ze2Var5.k.put(l2, ye2Var2);
                                        uf5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ye2Var2.a;
                                    ConnectionsManager.getInstance(uf5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: tc5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            uf5 uf5Var2 = uf5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        uf5Var2.getClass();
                                                        break;
                                                    } else {
                                                        lj7.s1(uf5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ye2Var2.a));
                                    lj7.s1(uf5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ze2 ze2Var6 = uf5Var.P2;
                                    if (ze2Var6 != null) {
                                        ze2Var6.j.remove(l2);
                                        uf5Var.P2.n.remove(l2);
                                        uf5Var.P2.k.remove(l2);
                                        uf5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(cyb.Z(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - pf5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - pf5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // vy0
    public final boolean f0() {
        p5 = true;
        rv7.e().k(rv7.G2, new Object[0]);
        ch5.k(getContext());
        return false;
    }

    public final void f1(vy0 vy0Var, de deVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof gw1) {
            boolean ba = ((gw1) eVar).ba();
            this.m2 = true;
            this.n2 = true;
            bm.g3(new fh((Object) vy0Var, (Object) editTextBoldCursor, z, (Object) deVar, (byte) 19), ba ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (vy0Var != null) {
            vy0Var.r0(true);
        } else if (deVar != null) {
            deVar.l(true);
        }
        if (z) {
            bm.g3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((vg5) arrayList.get(i)).j(false);
        }
        bf5 bf5Var = this.A1;
        p6d p6dVar = bf5Var.w;
        if (p6dVar != null) {
            p6dVar.b(false);
        }
        bf5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        md5 md5Var = this.a4;
        if (md5Var.getVisibility() == 0) {
            this.d4.G(md5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((vg5) arrayList.get(i)).j(true);
        }
        bf5 bf5Var = this.A1;
        p6d p6dVar = bf5Var.w;
        if (p6dVar != null) {
            p6dVar.b(true);
        }
        bf5Var.G = false;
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
            bm.g(str);
            if (bm.F3()) {
                X0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.X1;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof gw1) {
                z3 = ((gw1) eVar).ba();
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
                    str5 = bf2.W(this.O2) ? hi6.a0("VoipChannelInviteText", null, 2131743034, str4) : hi6.a0("VoipGroupInviteText", null, 2131742926, str4);
                }
                ve5 ve5Var = new ve5(this, getContext(), str5, str3, str4, str3);
                this.g2 = ve5Var;
                ve5Var.j2 = new pd3(this, (byte) 13);
                ve5Var.setOnDismissListener(new pc5(this, (byte) 2));
                bm.g3(new kc5(this, (byte) 7), !z3 ? 200L : 0L);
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
        ve5 ve5Var2 = new ve5(this, getContext(), str5, str3, str4, str3);
        this.g2 = ve5Var2;
        ve5Var2.j2 = new pd3(this, (byte) 13);
        ve5Var2.setOnDismissListener(new pc5(this, (byte) 2));
        bm.g3(new kc5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null) {
            return;
        }
        de deVar = new de(3, null, getContext());
        deVar.r(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new oo0((Object) this, (Object) deVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(cyb.v0(null, cyb.xh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = cyb.Qg;
                t7Var.O(cyb.v0(null, i, false), false);
                t7Var.O(cyb.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(cyb.v0(null, cyb.Ng, false));
            }
            int v0 = cyb.v0(null, cyb.Qg, false);
            u1(this.o3, v0);
            u1(this.p3, v0);
            u1(this.c3, v0);
            u1(this.d3, v0);
            u1(this.e3, v0);
            u1(this.n3, cyb.v0(null, cyb.eh, false));
            u1(this.a3, v0);
            u1(this.b3, v0);
            u1(this.i3, v0);
            u1(this.j3, v0);
            u1(this.k3, v0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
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
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean[], java.lang.String, vd, yxb] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.lang.String, yxb] */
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
    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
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
            TLObject X1 = j > 0 ? lj7.s1(k5Var.a).X1(Long.valueOf(j)) : lj7.s1(k5Var.a).M0(Long.valueOf(-j));
            byte b = 6;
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
                int i5 = cyb.Yg;
                de deVar = alertDialog$Builder.a;
                deVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = cyb.Qg;
                ezb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((hi6.a0 ? 5 : 3) | 48);
                ?? frameLayout = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout);
                ad0 ad0Var = new ad0((yxb) null);
                ad0Var.s(bm.M(12.0f));
                ?? mf0Var = new mf0(getContext());
                mf0Var.setRoundRadius(bm.M(20.0f));
                frameLayout.addView(mf0Var, h3f.d(40, 40.0f, (hi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                ad0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    mf0Var.g(user, ad0Var);
                    str = rlc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    mf0Var.g(chat, ad0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                zu2.s(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((hi6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(hi6.M0(2131742956, null));
                    ps9.q(null, null, 2131742957, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(hi6.M0(2131742975, null));
                    ps9.q(null, null, 2131742976, new Object[]{str}, textView2);
                } else {
                    textView3.setText(hi6.M0(2131742899, null));
                    if (bf2.W(this.O2)) {
                        ps9.q(null, null, 2131743018, new Object[]{str, str5}, textView2);
                    } else {
                        ps9.q(null, null, 2131742900, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = hi6.a0;
                frameLayout.addView(textView3, h3f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout.addView(textView2, h3f.d(-2, -2.0f, (hi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r13 = 0;
                    alertDialog$Builder.j(hi6.M0(2131742865, null), new u64(this, X1, (byte) 6));
                } else {
                    r13 = 0;
                    r13 = 0;
                    if (z2) {
                        alertDialog$Builder.j(hi6.M0(2131742958, null), new yt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(hi6.M0(2131752564, r13), r13);
                deVar.k(cyb.v0(r13, cyb.dh, false));
                deVar.show();
                if (i != 2 || (textView = (TextView) deVar.d(-1)) == null) {
                    return;
                }
                ezb.X(textView, cyb.eh, r13);
                return;
            }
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
                iu5 iu5Var = this.W3;
                if (iu5Var == null || !iu5Var.g()) {
                    TLRPC.User f = dlc.h(k5Var.a).f();
                    iu5 iu5Var2 = new iu5(0, true, true);
                    this.W3 = iu5Var2;
                    iu5Var2.I = true;
                    iu5Var2.S = true;
                    iu5Var2.H = true;
                    iu5Var2.K = true;
                    iu5Var2.T = true;
                    iu5Var2.a = this.X1.N().getLastFragment();
                    iu5 iu5Var3 = this.W3;
                    ff5 ff5Var = new ff5(this, j);
                    this.X3 = ff5Var;
                    iu5Var3.b = ff5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    iu5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new kc5(this, b2), new h5(b), 0);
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
                String M0 = j > 0 ? hi6.M0(2131743323, null) : hi6.M0(2131751418, null);
                final de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M0;
                deVar2.U = hi6.M0(j > 0 ? 2131742950 : 2131751421, null);
                ?? frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                if (j < 0) {
                    long j2 = -j;
                    if (lj7.s1(i7).N0(j2) == null) {
                        z = 0;
                        lj7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        NumberTextView numberTextView = new NumberTextView(context);
                        EditText editText2 = new EditText(context);
                        int i8 = cyb.Qg;
                        ezb.X(editText2, i8, null);
                        editText2.setHint(j <= 0 ? hi6.M0(2131743323, null) : hi6.M0(2131751418, null));
                        editText2.setTextSize(1, 16.0f);
                        editText2.setBackground(cyb.Q(context));
                        editText2.setMaxLines(4);
                        editText2.setRawInputType(147457);
                        editText2.setImeOptions(6);
                        int i9 = j <= 0 ? 70 : rv7.d4;
                        qi qiVar = new qi(i9, context, numberTextView);
                        InputFilter[] inputFilterArr = new InputFilter[1];
                        inputFilterArr[z] = qiVar;
                        editText2.setFilters(inputFilterArr);
                        numberTextView.setCenterAlign(true);
                        numberTextView.setTextSize(15);
                        numberTextView.setTextColor(cyb.v0(null, cyb.v6, z));
                        numberTextView.setImportantForAccessibility(2);
                        frameLayout2.addView(numberTextView, h3f.d(20, 20.0f, !hi6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                        editText2.setPadding(!hi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), !hi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
                        editText2.addTextChangedListener(new ri(i9, numberTextView));
                        bm.W3(numberTextView, false, 0.0f, true, false);
                        editText2.setText(str6);
                        editText2.setSelection(editText2.getText().toString().length());
                        alertDialog$Builder2.n(frameLayout2);
                        final fg fgVar = new fg(j, i7, (Object) editText2, (byte) 0);
                        alertDialog$Builder2.j(hi6.M0(2131745586, null), fgVar);
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                        deVar2.O = new rf(editText2, 1 == true ? 1 : 0);
                        frameLayout2.addView(editText2, h3f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                        editText2.requestFocus();
                        bm.H3(editText2);
                        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                                if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                    de deVar3 = deVar2;
                                    if (deVar3.isShowing()) {
                                        fgVar.o(deVar3, 0);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        deVar2.k(cyb.v0(null, cyb.dh, false));
                        deVar2.show();
                        deVar2.p(cyb.v0(null, i8, false));
                        return;
                    }
                }
                z = 0;
                NumberTextView numberTextView2 = new NumberTextView(context);
                EditText editText22 = new EditText(context);
                int i82 = cyb.Qg;
                ezb.X(editText22, i82, null);
                editText22.setHint(j <= 0 ? hi6.M0(2131743323, null) : hi6.M0(2131751418, null));
                editText22.setTextSize(1, 16.0f);
                editText22.setBackground(cyb.Q(context));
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
                numberTextView2.setTextColor(cyb.v0(null, cyb.v6, z));
                numberTextView2.setImportantForAccessibility(2);
                frameLayout2.addView(numberTextView2, h3f.d(20, 20.0f, !hi6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText22.setPadding(!hi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), !hi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
                editText22.addTextChangedListener(new ri(i9, numberTextView2));
                bm.W3(numberTextView2, false, 0.0f, true, false);
                editText22.setText(str6);
                editText22.setSelection(editText22.getText().toString().length());
                alertDialog$Builder2.n(frameLayout2);
                final fg fgVar2 = new fg(j, i7, (Object) editText22, (byte) 0);
                alertDialog$Builder2.j(hi6.M0(2131745586, null), fgVar2);
                alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                deVar2.O = new rf(editText22, 1 == true ? 1 : 0);
                frameLayout2.addView(editText22, h3f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText22.requestFocus();
                bm.H3(editText22);
                editText22.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: gg
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            de deVar3 = deVar2;
                            if (deVar3.isShowing()) {
                                fgVar2.o(deVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                deVar2.k(cyb.v0(null, cyb.dh, false));
                deVar2.show();
                deVar2.p(cyb.v0(null, i82, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, bf2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = dk.a;
            if (si3.D(j)) {
                TLRPC.User X12 = lj7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = lj7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742969;
                r132 = 0;
            } else {
                r132 = 0;
                i3 = 2131742968;
            }
            String M02 = hi6.M0(i3, r132);
            de deVar3 = alertDialog$Builder3.a;
            deVar3.S = M02;
            ?? i11 = ps9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = cyb.Qg;
            ezb.X(editText3, i12, r132);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(hi6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750648;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742967;
            }
            editText3.setHint(hi6.M0(i4, str4));
            editText3.setBackground(cyb.Q(context2));
            editText3.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                ezb.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(hi6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(hi6.M0(2131748750, null));
                editText.setBackground(cyb.Q(context2));
                editText.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            } else {
                editText = null;
            }
            bm.H3(editText3);
            i11.addView(editText3, h3f.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, h3f.t(-1, -2, 0, 23, 12, 23, 21));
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
            alertDialog$Builder3.j(hi6.M0(2131745586, null), agVar);
            alertDialog$Builder3.g(hi6.M0(2131752564, null), null);
            byte b3 = 0;
            deVar3.O = new bg(editText3, editText4, b3);
            deVar3.k(cyb.v0(null, cyb.dh, false));
            deVar3.show();
            deVar3.p(cyb.v0(null, i12, false));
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
    public final void n1(boolean z, ji5 ji5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        vg5 vg5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        vg5 vg5Var2;
        vg5 vg5Var3;
        float paddingLeft = this.b.getPaddingLeft() + bm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + bm.M(14.0f);
        boolean z3 = this.M4;
        sd5 sd5Var = this.h1;
        df5 df5Var = this.F1;
        if (z3) {
            f2 = (df5Var.getX() + (ji5Var.getX() + ji5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (df5Var.getY() + (ji5Var.getY() + ji5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = ji5Var.getAvatarImageView().getMeasuredHeight() / df5Var.getMeasuredWidth();
            i = (int) ((ji5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (sd5Var.E0.k(sd5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            bg5 bg5Var = this.J4;
            qd5 qd5Var = this.P3;
            if (bg5Var == null || !z2) {
                zf5 zf5Var = this.L4;
                if (zf5Var != null) {
                    vg5 vg5Var4 = this.K4;
                    md5 md5Var = this.a4;
                    if (vg5Var4 == null) {
                        float x = (qd5Var.getX() + (md5Var.getX() + (this.L4.getX() + zf5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (qd5Var.getY() + (md5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / df5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (vg5Var = this.K4) != null) {
                            vg5Var.invalidate();
                            qd5Var.invalidate();
                            vg5 vg5Var5 = this.K4;
                            vg5Var5.h = false;
                            vg5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (qd5Var.getX() + (md5Var.getX() + zf5Var.getX())) - paddingLeft;
                        f = (qd5Var.getY() + (md5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    vg5Var.invalidate();
                    qd5Var.invalidate();
                    vg5 vg5Var52 = this.K4;
                    vg5Var52.h = false;
                    vg5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (df5Var.getX() + bg5Var.getX()) - paddingLeft;
                f = ((df5Var.getY() + this.J4.getY()) + bm.M(2.0f)) - paddingTop;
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
        rd5 rd5Var = this.p4;
        if (z) {
            ud5 ud5Var = this.o4;
            ud5Var.setScaleX(f7);
            ud5Var.setScaleY(f7);
            ud5Var.setTranslationX(f2);
            ud5Var.setTranslationY(f6);
            rd5Var.setAlpha(0.0f);
        }
        sd5Var.N(i2, i2);
        if (this.V3) {
            wd5 wd5Var = this.Q3;
            if (z) {
                wd5Var.setAlpha(0.0f);
            }
            ct8.t(wd5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        ct8.t(rd5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (vg5Var3 = this.K4) != null) {
            vg5Var3.h = false;
            vg5Var3.j(true);
            if (sd5Var.E0.k(sd5Var.getCurrentItem()) != 0) {
                rg5 rg5Var = this.K4.a;
                rg5Var.F = false;
                c = 0;
                rg5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nc5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        uf5 uf5Var = uf5.this;
                        uf5Var.S3 = floatValue;
                        uf5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        ud5 ud5Var2 = uf5Var.o4;
                        ud5Var2.setScaleX(f8);
                        ud5Var2.setScaleY(f8);
                        ud5Var2.setTranslationX((1.0f - uf5Var.S3) * f2);
                        ud5Var2.setTranslationY((1.0f - uf5Var.S3) * f6);
                        if (!uf5Var.V3) {
                            uf5Var.H4.setAlpha((int) (uf5Var.S3 * 100.0f));
                        }
                        vg5 vg5Var6 = uf5Var.K4;
                        if (vg5Var6 != null) {
                            vg5Var6.a.setRoundCorners((1.0f - uf5Var.S3) * bm.M(8.0f));
                        }
                        ud5Var2.invalidate();
                        uf5Var.b.invalidate();
                        sd5 sd5Var2 = uf5Var.h1;
                        int i3 = (int) ((1.0f - uf5Var.S3) * i2);
                        sd5Var2.N(i3, i3);
                    }
                });
                this.O4 = rv7.f(this.j1.a).p(new int[]{rv7.d0, rv7.a2, rv7.C}, this.O4, true);
                vg5Var2 = this.J4 != null ? this.K4 : null;
                if (vg5Var2 != null) {
                    vg5Var2.f = true;
                }
                ofFloat.addListener(new nx((Object) this, (Object) vg5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(f73.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(f73.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    rg5 rg5Var2 = this.K4.a;
                    if (rg5Var2.F) {
                        rg5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nc5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf5 uf5Var = uf5.this;
                uf5Var.S3 = floatValue;
                uf5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                ud5 ud5Var2 = uf5Var.o4;
                ud5Var2.setScaleX(f8);
                ud5Var2.setScaleY(f8);
                ud5Var2.setTranslationX((1.0f - uf5Var.S3) * f2);
                ud5Var2.setTranslationY((1.0f - uf5Var.S3) * f6);
                if (!uf5Var.V3) {
                    uf5Var.H4.setAlpha((int) (uf5Var.S3 * 100.0f));
                }
                vg5 vg5Var6 = uf5Var.K4;
                if (vg5Var6 != null) {
                    vg5Var6.a.setRoundCorners((1.0f - uf5Var.S3) * bm.M(8.0f));
                }
                ud5Var2.invalidate();
                uf5Var.b.invalidate();
                sd5 sd5Var2 = uf5Var.h1;
                int i3 = (int) ((1.0f - uf5Var.S3) * i2);
                sd5Var2.N(i3, i3);
            }
        });
        this.O4 = rv7.f(this.j1.a).p(new int[]{rv7.d0, rv7.a2, rv7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (vg5Var2 != null) {
        }
        ofFloat.addListener(new nx((Object) this, (Object) vg5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(f73.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null || (h = ze2Var.h(ze2Var.a)) == null) {
            return;
        }
        ze2 ze2Var2 = this.P2;
        long j = ze2Var2.b.id;
        TLRPC.Peer peer = ze2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? si3.n(peer) : dlc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        df5 df5Var = this.F1;
        if (df5Var.getVisibility() == 0) {
            bm.Y3(df5Var);
        }
        md5 md5Var = this.a4;
        if (md5Var.getVisibility() == 0) {
            bm.Y3(md5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((vg5) arrayList.get(i)).j(true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        me5 me5Var = this.p2;
        if (me5Var != null) {
            me5Var.a(false, false);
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
            ((vg5) arrayList.get(i)).j(true);
        }
        me5 me5Var = this.p2;
        if (me5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        me5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // vy0, android.app.Dialog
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
        qd5 qd5Var = this.P3;
        float max = Math.max(f, qd5Var == null ? 0.0f : qd5Var.c);
        int i = cyb.Sg;
        int v0 = cyb.v0(null, i, false);
        int i2 = cyb.Pg;
        int T0 = bm.T0(f, 1.0f, v0, cyb.v0(null, i2, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.T0(max, 1.0f, cyb.v0(null, i, false), cyb.v0(null, i2, false));
        int T02 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, cyb.ch, false));
        if5 if5Var = this.e2;
        if (if5Var != null) {
            if5Var.j = T02;
            wb wbVar = if5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        df5 df5Var = this.F1;
        df5Var.setGlowColor(T02);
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
        int T03 = bm.T0(f, 1.0f, cyb.v0(null, cyb.mh, false), cyb.v0(null, cyb.nh, false));
        this.p1.a(T03, T03);
        int T04 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Ug, false), cyb.v0(null, cyb.Xg, false));
        int T05 = bm.T0(f, 1.0f, cyb.v0(null, cyb.Vg, false), cyb.v0(null, cyb.ah, false));
        int u0 = cyb.u0(cyb.xi, this.H0);
        int childCount = df5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = df5Var.getChildAt(i4);
            if (childAt instanceof di5) {
                di5 di5Var = (di5) childAt;
                if (b1()) {
                    di5Var.a(u0, u0);
                } else {
                    di5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof ji5;
                oe5 oe5Var = this.D1;
                if (z) {
                    ((ji5) childAt).f(oe5Var.getTag() != null ? cyb.ah : cyb.Vg, T05);
                } else if (childAt instanceof cg5) {
                    ((cg5) childAt).a(oe5Var.getTag() != null ? cyb.ah : cyb.Vg, T05);
                }
            }
        }
        this.b.invalidate();
        df5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var = this.P2;
        togglegroupcallsettings.call = ze2Var.h(ze2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        sr3 sr3Var = Utilities.d;
        Objects.requireNonNull(sr3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(sr3Var, b), new rc5(this, b));
    }

    public final void r1(float f) {
        df5 df5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        eh9 M;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ze2 ze2Var = this.P2;
        if (ze2Var == null || (df5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(ab7.C1(this.q2))) == null) {
            return;
        }
        qd5 qd5Var = this.P3;
        if (qd5Var.b) {
            int i = 0;
            while (true) {
                md5 md5Var = this.a4;
                if (i >= md5Var.getChildCount()) {
                    break;
                }
                zf5 zf5Var = (zf5) md5Var.getChildAt(i);
                if (ab7.C1(zf5Var.getParticipant().peer) == ab7.C1(groupCallParticipant.peer)) {
                    zf5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (M = df5Var.M(indexOf + this.E1.d)) != null) {
                View view = M.a;
                if (view instanceof ji5) {
                    ((ji5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        qd5Var.i(groupCallParticipant, f * 15.0f);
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

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - bm.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        qd5 qd5Var = this.P3;
        kd5 kd5Var = this.U2;
        hd5 hd5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - bm.M(14.0f))));
            i = (int) (bm.M(bm.R1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float i2 = ds1.i(min, 0.1f, 1.2f, 1.0f);
            hd5Var.setScaleX(Math.max(0.9f, i2));
            hd5Var.setScaleY(Math.max(0.9f, i2));
            float f3 = 1.0f - (min * 1.2f);
            hd5Var.setAlpha((1.0f - qd5Var.c) * Math.max(0.0f, f3));
            kd5Var.setScaleX(Math.max(0.9f, i2));
            kd5Var.setScaleY(Math.max(0.9f, i2));
            kd5Var.setAlpha((1.0f - qd5Var.c) * Math.max(0.0f, f3));
        } else {
            hd5Var.setScaleX(1.0f);
            hd5Var.setScaleY(1.0f);
            hd5Var.setAlpha(1.0f - qd5Var.c);
            kd5Var.setScaleX(1.0f);
            kd5Var.setScaleY(1.0f);
            kd5Var.setAlpha(1.0f - qd5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        je5 je5Var = this.G1;
        if (je5Var != null) {
            je5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            dd5 dd5Var = this.k1;
            dd5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            dd5Var.invalidate();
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
    
        if (bf2.w(2, r35.O2) != false) goto L183;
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
        ji5 ji5Var;
        sf5 sf5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        st5 m;
        st5 m2;
        boolean z2;
        ff5 ff5Var;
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
            ye5 ye5Var = this.Q4;
            if (ye5Var != null) {
                ye5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof bg5) {
                bg5 bg5Var = (bg5) view;
                if (bg5Var.getParticipant() != this.P2.z) {
                    ji5Var = new ji5(bg5Var.getContext());
                    ji5Var.e(this.j1, bg5Var.getParticipant().a, this.P2, ab7.C1(this.q2), null, false);
                    om omVar = ji5Var.s;
                    if (omVar != null) {
                        omVar.f();
                    }
                    this.M4 = false;
                    this.J4 = bg5Var;
                    this.K4 = bg5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(ji5Var, h3f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (ji5Var != null) {
                        boolean z4 = (q5 || r5 || bm.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = ji5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new xq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new lc5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            xe5 xe5Var = new xe5(getContext(), linearLayout, linearLayout2);
                            xe5Var.setMinimumWidth(bm.M(240.0f));
                            xe5Var.setOrientation(1);
                            boolean z5 = z4;
                            int T0 = bm.T0(this.J3, 1.0f, cyb.v0(null, cyb.Tg, false), cyb.v0(null, cyb.ch, false));
                            if (linearLayout2 == null || ji5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                sf5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                xe5Var.addView(linearLayout2, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                sf5Var = new sf5(this, getContext(), participant);
                                linearLayout2.addView(sf5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(bm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            xe5Var.addView(linearLayout, h3f.k(0.0f, sf5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            jd jdVar = new jd(getContext(), xe5Var);
                            jdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jdVar, h3f.c(-2.0f, -2));
                            long C1 = ab7.C1(participant.peer);
                            sf5 sf5Var2 = sf5Var;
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
                                lj7 s1 = lj7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                to6 to6Var = (to6) s1.s1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = to6Var == null ? null : (TLRPC.ChannelParticipant) to6Var.f(j2);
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
                                TLRPC.ChatFull N0 = lj7.s1(k5Var.a).N0(U0());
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
                            if (ji5Var.c()) {
                                if (b1() && ji5Var.L) {
                                    str = null;
                                    o40.t(null, 2131742948, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(hi6.M0(ji5Var.b.getImageReceiver().E() ? 2131743059 : 2131742796, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743061;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742971;
                                    }
                                    arrayList.add(hi6.M0(i4, str3));
                                } else {
                                    arrayList.add(hi6.M0(TextUtils.isEmpty(str4) ? 2131743060 : 2131742970, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131742969;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742968;
                                }
                                arrayList.add(hi6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        o40.u(null, 2131742872, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    o40.u(null, 2131742913, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(hi6.M0(2131742954, null));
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
                                        o40.t(null, 2131742907, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            ze2 ze2Var = this.P2;
                                            if (ze2Var != null && (groupCall = ze2Var.b) != null && groupCall.creator) {
                                                o40.t(null, 2131742865, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                o40.t(null, 2131742905, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    o40.u(null, 2131742872, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    o40.u(null, 2131742912, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !bf2.m0(this.a, j4)) {
                                        o40.u(null, 2131742907, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                o40.u(null, 2131742906, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = cyb.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(cyb.v0(null, i8, false), cyb.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = cyb.eh;
                                    c8Var.d(cyb.v0(null, i9, false), cyb.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(cyb.v0(r52, cyb.Ng, z3));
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
                            jdVar.addView(xe5Var, h3f.x(-2, -2, 51));
                            df5 df5Var = this.F1;
                            df5Var.H0();
                            this.N1.X = false;
                            this.I4 = ji5Var;
                            ji5Var.setAboutVisible(true);
                            this.b.invalidate();
                            df5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = lj7.s1(i10).X1(Long.valueOf(C1));
                                m = st5.m(i11, 0, X1);
                                m2 = st5.m(i11, 1, X1);
                                j = C1;
                                if (lj7.s1(this.a).Y1(j) == null) {
                                    lj7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = lj7.s1(i12).M0(Long.valueOf(-j));
                                m = st5.m(i13, 0, M0);
                                m2 = st5.m(i13, 1, M0);
                            }
                            vg5 vg5Var = this.K4;
                            boolean z7 = vg5Var != null && vg5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    mf0 avatarImageView = this.I4.getAvatarImageView();
                                    sd5 sd5Var = this.h1;
                                    sd5Var.setParentAvatarImage(avatarImageView);
                                    sd5Var.setHasActiveVideo(z7);
                                    sd5Var.M(j, true);
                                    sd5Var.setCreateThumbFromParent(true);
                                    sd5Var.H(null, m, m2, true);
                                    vg5 vg5Var2 = this.K4;
                                    if (vg5Var2 != null) {
                                        vg5Var2.h = true;
                                        vg5Var2.j(true);
                                    }
                                    if (ab7.C1(this.q2) == j && this.W3 != null && (ff5Var = this.X3) != null && (fileLocation = ff5Var.c) != null) {
                                        sd5Var.A(ff5Var.d, st5.e(fileLocation));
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
                                this.b.addView(this.T3, h3f.c(-2.0f, -2));
                                this.V3 = true;
                                wd5 wd5Var = this.Q3;
                                if (wd5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - bm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -bm.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(hp2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -bm.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / rv7.J2));
                                    wd5Var.setBackground(new BitmapDrawable(createBitmap));
                                    wd5Var.setAlpha(0.0f);
                                    wd5Var.setVisibility(0);
                                    wd5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (sf5Var2 != null) {
                                    sf5Var2.invalidate();
                                }
                                n1(z8, ji5Var);
                                zf5 zf5Var = this.L4;
                                if (zf5Var != null) {
                                    zf5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            ye5 ye5Var2 = new ye5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = ye5Var2;
                            ye5Var2.e = true;
                            ye5Var2.c = (short) 220;
                            ye5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            zf5 zf5Var2 = this.L4;
                            if (zf5Var2 != null) {
                                boolean z9 = q5;
                                qd5 qd5Var = this.P3;
                                md5 md5Var = this.a4;
                                if (z9) {
                                    x = bm.M(32.0f) + (((int) (qd5Var.getX() + (md5Var.getX() + zf5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (qd5Var.getY() + (md5Var.getY() + this.L4.getY()))) - bm.M(6.0f);
                                } else {
                                    int x2 = ((int) (qd5Var.getX() + (md5Var.getX() + zf5Var2.getX()))) - bm.M(14.0f);
                                    y = (int) ((qd5Var.getY() + (md5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((df5Var.getX() + df5Var.getMeasuredWidth()) + bm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = ji5Var.getY() + df5Var.getY();
                                    measuredHeight = ji5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + df5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) df5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(df5Var, 51, x, y);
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
                if (view instanceof zf5) {
                    zf5 zf5Var3 = (zf5) view;
                    if (zf5Var3.getParticipant() != this.P2.z.a) {
                        ji5Var = new ji5(zf5Var3.getContext());
                        ji5Var.e(this.j1, zf5Var3.getParticipant(), this.P2, ab7.C1(this.q2), null, false);
                        om omVar2 = ji5Var.s;
                        if (omVar2 != null) {
                            omVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = zf5Var3;
                        vg5 renderer = zf5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(ji5Var, h3f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    ji5Var = (ji5) view;
                    this.M4 = true;
                }
                if (ji5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            vm5 vm5Var = new vm5(8, null, getContext(), true);
            this.b2 = vm5Var;
            vm5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, h3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = bf2.W(this.O2);
            vm5 vm5Var2 = this.b2;
            if (W) {
                vm5Var2.setText(hi6.M0(2131743019, null));
            } else {
                vm5Var2.setText(hi6.M0(2131742901, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-bm.m);
        this.b2.c(view);
    }

    public final void x1() {
        ze2 ze2Var = this.P2;
        if (ze2Var == null || ze2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ze2 ze2Var2 = this.P2;
        togglegroupcallsettings.call = ze2Var2.h(ze2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        sr3 sr3Var = Utilities.d;
        Objects.requireNonNull(sr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new wg2(sr3Var, (byte) 0), new rc5(this, (byte) 1));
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
        df5 df5Var;
        pf5 pf5Var;
        qd5 qd5Var;
        df5 df5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        df5 df5Var3;
        qd5 qd5Var2;
        boolean z3;
        md5 md5Var;
        ?? r0;
        ?? r8;
        ze2 ze2Var;
        boolean z4;
        af2 af2Var;
        af2 af2Var2;
        eh9 I;
        wl4 wl4Var;
        uf5 uf5Var = this;
        pf5 pf5Var2 = uf5Var.E1;
        qd5 qd5Var3 = uf5Var.P3;
        if (qd5Var3 == null || (df5Var = uf5Var.F1) == null || uf5Var.P2 == null || uf5Var.h2) {
            return;
        }
        if (qd5Var3.b) {
            qd5Var3.setVisibleParticipant(true);
        }
        long C1 = ab7.C1(uf5Var.P2.J);
        if (C1 != ab7.C1(uf5Var.q2) && uf5Var.P2.d.f(C1) != null) {
            uf5Var.q2 = uf5Var.P2.J;
        }
        int childCount = df5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = df5Var.getChildAt(i8);
            eh9 I2 = df5Var.I(childAt);
            if (I2 != null && I2.b() != -1 && I2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = I2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = uf5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(uf5Var.P2.f);
        } else if (qd5Var3.b) {
            arrayList3.addAll(uf5Var.P2.f);
            af2 af2Var3 = qd5Var3.e;
            if (af2Var3 != null) {
                arrayList3.remove(af2Var3);
            }
        }
        if (df5Var.getItemAnimator() != null && !z) {
            df5Var.setItemAnimator(null);
        } else if (df5Var.getItemAnimator() == null && z) {
            df5Var.setItemAnimator(uf5Var.M1);
        }
        try {
            wl4Var = new wl4((Object) pf5Var2, (byte) 8);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    pf5Var = pf5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                pf5Var = pf5Var2;
                df5Var2 = df5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                qd5Var = qd5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            pf5Var = pf5Var2;
            qd5Var = qd5Var3;
            df5Var2 = df5Var;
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
                        qd5Var = qd5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        qd5Var = qd5Var3;
                    }
                    try {
                        df5Var2 = df5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        uf5Var = this;
                                        pf5Var = pf5Var2;
                                        try {
                                            uf5Var.s1(pf5Var2.L, pf5Var2.x, pf5Var2.d, pf5Var2.e, pf5Var2.f, pf5Var2.h, pf5Var2.n, pf5Var2.r, pf5Var2.s, pf5Var2.w, pf5Var2.H, pf5Var2.I, pf5Var2.J, pf5Var2.K, pf5Var2.y, pf5Var2.E);
                                            pf5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            q68.a(uf5Var.h5, true).b(wl4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            bg4.g(e, z2);
                                            pf5Var.f();
                                            ArrayList arrayList4 = uf5Var.P2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = uf5Var.t2;
                                            arrayList5.clear();
                                            arrayList5.addAll(uf5Var.P2.g);
                                            ArrayList arrayList6 = uf5Var.u2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = uf5Var.v2;
                                            arrayList7.clear();
                                            arrayList7.addAll(uf5Var.P2.j);
                                            ArrayList arrayList8 = uf5Var.w2;
                                            arrayList8.clear();
                                            arrayList8.addAll(uf5Var.P2.m);
                                            ArrayList arrayList9 = uf5Var.x2;
                                            arrayList9.clear();
                                            arrayList9.addAll(uf5Var.P2.l);
                                            pf5 pf5Var3 = pf5Var;
                                            uf5Var.y2 = pf5Var3.G;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                df5Var3 = df5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                df5Var2 = df5Var3;
                                            }
                                            boolean c = qd5Var.c();
                                            qd5Var2 = qd5Var;
                                            if (qd5Var2.b) {
                                            }
                                            z3 = false;
                                            ag5 ag5Var = uf5Var.d4;
                                            md5Var = uf5Var.a4;
                                            ag5Var.G(md5Var, z2);
                                            if (md5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (df5Var3.getVisibility() == 0) {
                                            }
                                            r0 = uf5Var.O3;
                                            r0.clear();
                                            r0.addAll(uf5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            ze2Var = uf5Var.P2;
                                            if (ze2Var != null) {
                                            }
                                            ze2 ze2Var2 = uf5Var.P2;
                                            if (ze2Var2 != null) {
                                            }
                                            uf5Var.n5.a(z4, z);
                                            if (z4 == uf5Var.u4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        uf5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        pf5Var = pf5Var2;
                                        bg4.g(e, z2);
                                        pf5Var.f();
                                        ArrayList arrayList42 = uf5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = uf5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(uf5Var.P2.g);
                                        ArrayList arrayList62 = uf5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = uf5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(uf5Var.P2.j);
                                        ArrayList arrayList82 = uf5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(uf5Var.P2.m);
                                        ArrayList arrayList92 = uf5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(uf5Var.P2.l);
                                        pf5 pf5Var32 = pf5Var;
                                        uf5Var.y2 = pf5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            df5Var3 = df5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            df5Var2 = df5Var3;
                                        }
                                        boolean c2 = qd5Var.c();
                                        qd5Var2 = qd5Var;
                                        if (qd5Var2.b) {
                                        }
                                        z3 = false;
                                        ag5 ag5Var2 = uf5Var.d4;
                                        md5Var = uf5Var.a4;
                                        ag5Var2.G(md5Var, z2);
                                        if (md5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (df5Var3.getVisibility() == 0) {
                                        }
                                        r0 = uf5Var.O3;
                                        r0.clear();
                                        r0.addAll(uf5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        ze2Var = uf5Var.P2;
                                        if (ze2Var != null) {
                                        }
                                        ze2 ze2Var22 = uf5Var.P2;
                                        if (ze2Var22 != null) {
                                        }
                                        uf5Var.n5.a(z4, z);
                                        if (z4 == uf5Var.u4) {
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
                            pf5Var = pf5Var2;
                            bg4.g(e, z2);
                            pf5Var.f();
                            ArrayList arrayList422 = uf5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = uf5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(uf5Var.P2.g);
                            ArrayList arrayList622 = uf5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = uf5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(uf5Var.P2.j);
                            ArrayList arrayList822 = uf5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(uf5Var.P2.m);
                            ArrayList arrayList922 = uf5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(uf5Var.P2.l);
                            pf5 pf5Var322 = pf5Var;
                            uf5Var.y2 = pf5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                df5Var3 = df5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                df5Var2 = df5Var3;
                            }
                            boolean c22 = qd5Var.c();
                            qd5Var2 = qd5Var;
                            if (qd5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                ag5 ag5Var22 = uf5Var.d4;
                                md5Var = uf5Var.a4;
                                ag5Var22.G(md5Var, z2);
                                if (md5Var.getVisibility() == 0) {
                                }
                                if (r5) {
                                }
                                if (df5Var3.getVisibility() == 0) {
                                }
                                r0 = uf5Var.O3;
                                r0.clear();
                                r0.addAll(uf5Var.N3);
                                while (r8 < r0.size()) {
                                }
                                ze2Var = uf5Var.P2;
                                if (ze2Var != null) {
                                }
                                ze2 ze2Var222 = uf5Var.P2;
                                if (ze2Var222 != null) {
                                }
                                uf5Var.n5.a(z4, z);
                                if (z4 == uf5Var.u4) {
                                }
                            }
                            z3 = false;
                            ag5 ag5Var222 = uf5Var.d4;
                            md5Var = uf5Var.a4;
                            ag5Var222.G(md5Var, z2);
                            if (md5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (df5Var3.getVisibility() == 0) {
                            }
                            r0 = uf5Var.O3;
                            r0.clear();
                            r0.addAll(uf5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            ze2Var = uf5Var.P2;
                            if (ze2Var != null) {
                            }
                            ze2 ze2Var2222 = uf5Var.P2;
                            if (ze2Var2222 != null) {
                            }
                            uf5Var.n5.a(z4, z);
                            if (z4 == uf5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        df5Var2 = df5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        pf5Var = pf5Var2;
                        bg4.g(e, z2);
                        pf5Var.f();
                        ArrayList arrayList4222 = uf5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = uf5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(uf5Var.P2.g);
                        ArrayList arrayList6222 = uf5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = uf5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(uf5Var.P2.j);
                        ArrayList arrayList8222 = uf5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(uf5Var.P2.m);
                        ArrayList arrayList9222 = uf5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(uf5Var.P2.l);
                        pf5 pf5Var3222 = pf5Var;
                        uf5Var.y2 = pf5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            df5Var3 = df5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            df5Var2 = df5Var3;
                        }
                        boolean c222 = qd5Var.c();
                        qd5Var2 = qd5Var;
                        if (qd5Var2.b) {
                        }
                        z3 = false;
                        ag5 ag5Var2222 = uf5Var.d4;
                        md5Var = uf5Var.a4;
                        ag5Var2222.G(md5Var, z2);
                        if (md5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (df5Var3.getVisibility() == 0) {
                        }
                        r0 = uf5Var.O3;
                        r0.clear();
                        r0.addAll(uf5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        ze2Var = uf5Var.P2;
                        if (ze2Var != null) {
                        }
                        ze2 ze2Var22222 = uf5Var.P2;
                        if (ze2Var22222 != null) {
                        }
                        uf5Var.n5.a(z4, z);
                        if (z4 == uf5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    qd5Var = qd5Var3;
                    df5Var2 = df5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                pf5Var = pf5Var2;
                arrayList = arrayList3;
                i2 = i7;
                qd5Var = qd5Var3;
                df5Var2 = df5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            pf5Var = pf5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            qd5Var = qd5Var3;
            df5Var2 = df5Var;
            bg4.g(e, z2);
            pf5Var.f();
            ArrayList arrayList42222 = uf5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = uf5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(uf5Var.P2.g);
            ArrayList arrayList62222 = uf5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = uf5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(uf5Var.P2.j);
            ArrayList arrayList82222 = uf5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(uf5Var.P2.m);
            ArrayList arrayList92222 = uf5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(uf5Var.P2.l);
            pf5 pf5Var32222 = pf5Var;
            uf5Var.y2 = pf5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                df5Var3 = df5Var2;
                if (i5 < i4) {
                }
                i5++;
                df5Var2 = df5Var3;
            }
            boolean c2222 = qd5Var.c();
            qd5Var2 = qd5Var;
            if (qd5Var2.b) {
            }
            z3 = false;
            ag5 ag5Var22222 = uf5Var.d4;
            md5Var = uf5Var.a4;
            ag5Var22222.G(md5Var, z2);
            if (md5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (df5Var3.getVisibility() == 0) {
            }
            r0 = uf5Var.O3;
            r0.clear();
            r0.addAll(uf5Var.N3);
            while (r8 < r0.size()) {
            }
            ze2Var = uf5Var.P2;
            if (ze2Var != null) {
            }
            ze2 ze2Var222222 = uf5Var.P2;
            if (ze2Var222222 != null) {
            }
            uf5Var.n5.a(z4, z);
            if (z4 == uf5Var.u4) {
            }
        }
        ArrayList arrayList422222 = uf5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            uf5Var.N1.g1(i2, view.getTop() - df5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = uf5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(uf5Var.P2.g);
        ArrayList arrayList622222 = uf5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = uf5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(uf5Var.P2.j);
        ArrayList arrayList822222 = uf5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(uf5Var.P2.m);
        ArrayList arrayList922222 = uf5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(uf5Var.P2.l);
        pf5 pf5Var322222 = pf5Var;
        uf5Var.y2 = pf5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            df5Var3 = df5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = df5Var3.getChildAt(i5);
            if (((childAt2 instanceof ji5) || (childAt2 instanceof cg5)) && (I = df5Var3.I(childAt2)) != null) {
                if (childAt2 instanceof ji5) {
                    ((ji5) childAt2).setDrawDivider(I.b() != pf5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((cg5) childAt2).setDrawDivider(I.b() != pf5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            df5Var2 = df5Var3;
        }
        boolean c22222 = qd5Var.c();
        qd5Var2 = qd5Var;
        if (qd5Var2.b && (af2Var2 = qd5Var2.e) != null && !ze2.E(af2Var2.a, af2Var2.b, uf5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                uf5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                uf5Var.Q0((af2) arrayList2.get(0));
            }
            ag5 ag5Var222222 = uf5Var.d4;
            md5Var = uf5Var.a4;
            ag5Var222222.G(md5Var, z2);
            if (md5Var.getVisibility() == 0) {
                bm.Y3(md5Var);
            }
            if (r5) {
                uf5Var.c4.I(uf5Var.b4, z2);
            }
            if (df5Var3.getVisibility() == 0) {
                bm.Y3(df5Var3);
            }
            r0 = uf5Var.O3;
            r0.clear();
            r0.addAll(uf5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((vg5) r0.get(r8)).j(z2);
            }
            ze2Var = uf5Var.P2;
            if (ze2Var != null && qd5Var2.b && (af2Var = qd5Var2.e) != null) {
                ze2Var.d.f(ab7.C1(af2Var.a.peer));
            }
            ze2 ze2Var2222222 = uf5Var.P2;
            z4 = (ze2Var2222222 != null || ze2Var2222222.f.isEmpty()) ? z3 : z2;
            uf5Var.n5.a(z4, z);
            if (z4 == uf5Var.u4) {
                uf5Var.u4 = z4;
                if (r5) {
                    uf5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        ag5 ag5Var2222222 = uf5Var.d4;
        md5Var = uf5Var.a4;
        ag5Var2222222.G(md5Var, z2);
        if (md5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (df5Var3.getVisibility() == 0) {
        }
        r0 = uf5Var.O3;
        r0.clear();
        r0.addAll(uf5Var.N3);
        while (r8 < r0.size()) {
        }
        ze2Var = uf5Var.P2;
        if (ze2Var != null) {
            ze2Var.d.f(ab7.C1(af2Var.a.peer));
        }
        ze2 ze2Var22222222 = uf5Var.P2;
        if (ze2Var22222222 != null) {
        }
        uf5Var.n5.a(z4, z);
        if (z4 == uf5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ze2 ze2Var = this.P2;
        twc twcVar = this.q1;
        twc twcVar2 = this.m1;
        twc twcVar3 = this.o1;
        twc twcVar4 = this.l1;
        twc twcVar5 = this.n1;
        twc twcVar6 = this.p1;
        twc twcVar7 = this.r1;
        dd5 dd5Var = this.k1;
        boolean z7 = false;
        if (ze2Var == null || ze2Var.k()) {
            dd5Var.c(twcVar7, this.K2 > 0.1f, z);
            dd5Var.c(twcVar6, this.K2 > 0.1f, z);
            dd5Var.c(twcVar3, this.K2 > 0.1f, z);
            dd5Var.c(twcVar5, false, z);
            dd5Var.c(twcVar4, false, z);
            dd5Var.c(twcVar2, false, z);
            dd5Var.c(twcVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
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
        dd5Var.c(twcVar7, true, z);
        dd5Var.c(twcVar6, true, z);
        dd5Var.c(twcVar5, z4, z);
        dd5Var.c(twcVar4, z7, z);
        dd5Var.c(twcVar3, z3, z);
        dd5Var.c(twcVar2, z5, z);
        dd5Var.c(twcVar, z2, z);
    }

    public final void z0(bg5 bg5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (bg5Var.getRenderer() != null) {
                bg5Var.getRenderer().setPrimaryView(null);
                bg5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (bg5Var.getRenderer() == null) {
            bg5Var.setRenderer(vg5.c(this.N3, this.P3, bg5Var, null, null, bg5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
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
        TLRPC.Chat M0 = lj7.s1(k5Var.a).M0(Long.valueOf(U0()));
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
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(ab7.C1(this.q2));
        ze2 ze2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ze2Var4 == null || ze2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(goa.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(hi6.M0(goa.E0 ? 2131742834 : 2131742835, null));
        ze2 ze2Var5 = this.P2;
        int i = (ze2Var5 == null || ze2Var5.k() || !DictationAsr.P()) ? 8 : 0;
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i);
        boolean a = kf6.a();
        this.f3.a(a, false);
        c8Var5.setSubtext(hi6.M0(a ? 2131744870 : 2131744871, null));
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
            qf5 qf5Var = this.S2;
            qf5Var.f = z;
            qf5Var.d = 1.0f;
            qf5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            kc5 kc5Var = this.t3;
            if (z2) {
                if (kc5Var == null) {
                    kc5 kc5Var2 = new kc5(this, (byte) 6);
                    this.t3 = kc5Var2;
                    bm.g3(kc5Var2, 1000L);
                }
                c8Var8.setText(hi6.M0(2131742877, null));
            } else {
                if (kc5Var != null) {
                    bm.r(kc5Var);
                    this.t3 = null;
                }
                c8Var8.setText(hi6.M0(2131742902, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(hi6.M0(2131742990, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(hi6.M0(2131742988, null), R.drawable.msg_screencast_off, null);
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
                c8Var9.k(hi6.M0(2131742988, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(hi6.M0(2131742988, null));
            } else {
                c8Var9.k(hi6.M0(2131742990, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(hi6.M0(2131742990, null));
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
        t7Var.Q(4, (b1() && ((ze2Var = this.P2) == null || (groupCall = ze2Var.b) == null || !groupCall.creator)) ? false : true);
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
            long C1 = ab7.C1(this.q2);
            boolean D = si3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? lj7.s1(i2).X1(Long.valueOf(C1)) : lj7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || bf2.W(chat3) || !d1() || c8Var.getVisibility() != 8) {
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

    @Override // pb4
    public final void E(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

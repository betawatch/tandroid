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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nd5 extends ly0 implements nt7, VoIPService.StateListener, sa4 {
    public static nd5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final tc5 A1;
    public final u89 A2;
    public float A3;
    public boolean A4;
    public final vn B1;
    public boolean B2;
    public md5 B3;
    public boolean B4;
    public final bb5 C1;
    public final el0 C2;
    public md5 C3;
    public RenderNode C4;
    public final gc5 D1;
    public final el0 D2;
    public long D3;
    public float D4;
    public final id5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final vc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final bc5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final wb5 H4;
    public final zb5 I1;
    public final Matrix I2;
    public int I3;
    public cg5 I4;
    public final gta J1;
    public final Paint J2;
    public float J3;
    public ud5 J4;
    public final uc5 K1;
    public float K2;
    public int K3;
    public ne5 K4;
    public final gta L1;
    public float L2;
    public boolean L3;
    public sd5 L4;
    public final dd5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final vg4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public le2 P2;
    public final ib5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final ob5 Q3;
    public qc5 Q4;
    public final he5 R1;
    public final String R2;
    public final cc5 R3;
    public int R4;
    public final int S1;
    public final jd5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final za5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final cb5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public bs5 W3;
    public int W4;
    public LaunchActivity X1;
    public final s7 X2;
    public yc5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final s7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final s7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final b8 a3;
    public final eb5 a4;
    public int a5;
    public pk5 b2;
    public final b8 b3;
    public final td9 b4;
    public int b5;
    public pk5 c2;
    public final b8 c3;
    public final vf5 c4;
    public int c5;
    public int d2;
    public final b8 d3;
    public final td5 d4;
    public int d5;
    public bd5 e2;
    public final b8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final ed6 f3;
    public final gf1 f4;
    public int f5;
    public nc5 g2;
    public final gd6 g3;
    public boolean g4;
    public int g5;
    public final kb5 h1;
    public boolean h2;
    public final dd6 h3;
    public final ArrayList h4;
    public final rc5 h5;
    public final pa5 i1;
    public long i2;
    public final b8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final b8 j3;
    public final aa5 j4;
    public Integer j5;
    public final va5 k1;
    public boolean k2;
    public final b8 k3;
    public final ab5 k4;
    public final dn0 k5;
    public final cuc l1;
    public final RectF l2;
    public final b8 l3;
    public final ho3 l4;
    public final dn0 l5;
    public final cuc m1;
    public boolean m2;
    public final b8 m3;
    public final aa5 m4;
    public final ta4 m5;
    public final cuc n1;
    public boolean n2;
    public final b8 n3;
    public final LongSparseIntArray n4;
    public final dn0 n5;
    public final cuc o1;
    public float o2;
    public final b8 o3;
    public final mb5 o4;
    public final cuc p1;
    public ec5 p2;
    public final b8 p3;
    public final jb5 p4;
    public final cuc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final cuc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final wa5 s1;
    public final Paint s2;
    public final cbd s3;
    public final u89 s4;
    public final Paint t1;
    public final ArrayList t2;
    public aa5 t3;
    public byte t4;
    public final vb5 u1;
    public final ArrayList u2;
    public vh5 u3;
    public boolean u4;
    public final ub5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final sb5 w1;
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
    public za9 z1;
    public final u89 z2;
    public final md5[] z3;
    public final fb5 z4;

    public nd5(final LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((hvb) null, (Context) launchActivity, true, true);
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
        this.s3 = new cbd(new aa5(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new md5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new gf1();
        this.h4 = new ArrayList();
        this.j4 = new aa5(this, b);
        this.k4 = new ab5(this);
        this.l4 = new ho3((byte) 13);
        this.m4 = new aa5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new rc5(this);
        j63 j63Var = j63.f;
        this.k5 = new dn0(2, this, j63Var, 350L);
        this.l5 = new dn0(3, this, j63Var, 220L, true);
        this.m5 = new ta4(4, this, j63Var, 350L);
        final nd5 nd5Var = this;
        nd5Var.n5 = new dn0(5, this, j63Var, 350L);
        pl.T(nd5Var.getWindow());
        nd5Var.Q0 = true;
        nd5Var.j1 = k5Var;
        nd5Var.P2 = le2Var;
        nd5Var.N2 = inputPeer;
        nd5Var.O2 = chat;
        nd5Var.R2 = str;
        nd5Var.a = k5Var.a;
        nd5Var.Q2 = z;
        nd5Var.H0 = new v73();
        nd5Var.O0 = true;
        nd5Var.P0 = true;
        nd5Var.S1 = kh7.s1(nd5Var.a).n4.F.f();
        nd5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        nd5Var.x0 = new lb5(nd5Var);
        nd5Var.r = true;
        nd5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            nd5Var.getWindow().setNavigationBarColor(-16777216);
        }
        nd5Var.s = true;
        nd5Var.E0 = -1;
        nd5Var.H4 = new wb5(nd5Var);
        nd5Var.setOnDismissListener(new ga5(nd5Var, b));
        nd5Var.o0 = (byte) 75;
        id5 id5Var = new id5(nd5Var, launchActivity);
        nd5Var.E1 = id5Var;
        wi2 wi2Var = new wi2(true);
        int i2 = lvb.hh;
        wi2Var.b(lvb.u0(i2));
        wi2Var.d();
        gc5 gc5Var = new gc5(nd5Var, launchActivity, wi2Var);
        nd5Var.D1 = gc5Var;
        gc5Var.setSubtitle("");
        gc5Var.getSubtitleTextView().setVisibility(0);
        gc5Var.u();
        gc5Var.getAdditionalSubtitleTextView().setPadding(pl.M(24.0f), 0, 0, 0);
        pl.S3(1.0f, gc5Var.getAdditionalSubtitleTextView(), nd5Var.i4, false);
        gc5Var.getAdditionalSubtitleTextView().setTextColor(lvb.u0(i2));
        int i3 = lvb.ch;
        jwb.l(gc5Var, 6, i3, null);
        gc5Var.setBackButtonImage(R.drawable.ic_ab_back);
        gc5Var.setOccupyStatusBar(false);
        gc5Var.setAllowOverlayTitle(false);
        int i4 = lvb.Yg;
        jwb.l(gc5Var, 1, i4, null);
        jwb.l(gc5Var, 3, lvb.z8, null);
        jwb.c(gc5Var, i4);
        jwb.l(gc5Var, 6, i3, null);
        gc5Var.setActionBarMenuOnItemClick(new oc5(nd5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            nd5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                nd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                nd5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                nd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new ba5(nd5Var, (byte) 2);
        k5Var.c().b(nd5Var, rt7.x2);
        k5Var.c().b(nd5Var, rt7.O0);
        k5Var.c().b(nd5Var, rt7.V);
        k5Var.c().b(nd5Var, rt7.w1);
        k5Var.c().b(nd5Var, rt7.C2);
        k5Var.c().b(nd5Var, rt7.G0);
        k5Var.c().b(nd5Var, rt7.l0);
        k5Var.c().b(nd5Var, 2);
        k5Var.c().b(nd5Var, rt7.A2);
        k5Var.c().b(nd5Var, rt7.z2);
        k5Var.c().b(nd5Var, rt7.V3);
        rt7.e().b(nd5Var, rt7.S4);
        rt7.e().b(nd5Var, rt7.E2);
        nd5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        u89 u89Var = new u89(R.raw.voip_filled, pl.M(46.0f), pl.M(46.0f), true, null);
        nd5Var.z2 = u89Var;
        nd5Var.A2 = new u89(R.raw.hand_2, pl.M(46.0f), pl.M(46.0f), true, null);
        tc5 tc5Var = new tc5(nd5Var, launchActivity);
        nd5Var.A1 = tc5Var;
        nd5Var.b = tc5Var;
        tc5Var.setClipToPadding(false);
        nd5Var.b.setFocusable(true);
        nd5Var.b.setFocusableInTouchMode(true);
        nd5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = nd5Var.b;
        int i5 = nd5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        nd5Var.b.setKeepScreenOn(true);
        nd5Var.b.setClipChildren(false);
        nd5Var.O1 = new ImageReceiver(nd5Var.b);
        if (inputPeer != null) {
            gta gtaVar = new gta(launchActivity);
            nd5Var.J1 = gtaVar;
            gtaVar.setGravity(17);
            gtaVar.setTextColor(-1);
            gtaVar.setTypeface(pl.o());
            gtaVar.setTextSize(18);
            gtaVar.k(ag6.L0(2131743028));
            nd5Var.b.addView(gtaVar, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            uc5 uc5Var = new uc5(nd5Var, launchActivity);
            nd5Var.K1 = uc5Var;
            uc5Var.setGravity(17);
            uc5Var.setTextColor(-1);
            uc5Var.setTypeface(pl.o());
            uc5Var.setTextSize(60);
            nd5Var.b.addView(uc5Var, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            gta gtaVar2 = new gta(launchActivity);
            nd5Var.L1 = gtaVar2;
            gtaVar2.setGravity(17);
            gtaVar2.setTextColor(-1);
            gtaVar2.setTypeface(pl.o());
            gtaVar2.setTextSize(18);
            nd5Var.b.addView(gtaVar2, j0f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        vc5 vc5Var = new vc5(nd5Var, launchActivity);
        nd5Var.F1 = vc5Var;
        vc5Var.setClipToPadding(false);
        vc5Var.setClipChildren(false);
        dd5 dd5Var = new dd5(nd5Var);
        nd5Var.M1 = dd5Var;
        dd5Var.o = j63Var;
        dd5Var.d = (short) 350;
        dd5Var.c = (short) 350;
        dd5Var.e = (short) 350;
        dd5Var.C = false;
        vc5Var.setItemAnimator(dd5Var);
        vc5Var.setOnScrollListener(new wc5(nd5Var));
        vc5Var.setVerticalScrollBarEnabled(false);
        nd5Var.getContext();
        vg4 vg4Var = new vg4(q5 ? 6 : 2, vc5Var);
        nd5Var.N1 = vg4Var;
        vc5Var.setLayoutManager(vg4Var);
        pa5 pa5Var = new pa5(nd5Var);
        nd5Var.i1 = pa5Var;
        vg4Var.O = pa5Var;
        vc5Var.i(new qa5(nd5Var));
        vg4Var.W = false;
        nd5Var.b.addView(vc5Var, j0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        vc5Var.setAdapter(id5Var);
        vc5Var.setTopBottomSelectorRadius(13);
        jwb.I(lvb.Vg, vc5Var);
        vc5Var.setOnItemClickListener(new bw2((Object) nd5Var, (Object) launchActivity, (Object) le2Var, (byte) 13));
        vc5Var.setOnItemLongClickListener(new ba5(nd5Var, (byte) 3));
        td9 td9Var = new td9(launchActivity);
        nd5Var.b4 = td9Var;
        nd5Var.b.addView(td9Var, j0f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        vf5 vf5Var = new vf5(le2Var, nd5Var.a, nd5Var);
        nd5Var.c4 = vf5Var;
        td9Var.setAdapter(vf5Var);
        v95 v95Var = new v95(6, false);
        td9Var.setLayoutManager(v95Var);
        v95Var.O = new sa5(nd5Var);
        final byte b2 = 1;
        td9Var.setOnItemClickListener(new hd9(nd5Var) { // from class: z95
            public final /* synthetic */ nd5 b;

            {
                this.b = nd5Var;
            }

            @Override // hd9
            public final void c(int i6, View view) {
                byte b3 = b2;
                nd5 nd5Var2 = this.b;
                switch (b3) {
                    case 0:
                        sd5 sd5Var = (sd5) view;
                        if (sd5Var.getVideoParticipant() != null) {
                            nd5Var2.Q0(sd5Var.getVideoParticipant());
                            break;
                        } else {
                            nd5Var2.Q0(new me2(sd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ud5 ud5Var = (ud5) view;
                        if (ud5Var.getParticipant() != null) {
                            nd5Var2.Q0(ud5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.o = j63Var;
        yd3Var.d = (short) 350;
        yd3Var.c = (short) 350;
        yd3Var.e = (short) 350;
        td9Var.setItemAnimator(new ta5(nd5Var));
        td9Var.setOnScrollListener(new ua5(nd5Var));
        vf5Var.H(td9Var, false, false);
        td9Var.setVisibility(8);
        va5 va5Var = new va5(nd5Var, launchActivity);
        nd5Var.k1 = va5Var;
        int u0 = lvb.u0(lvb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        nd5Var.I2 = new Matrix();
        nd5Var.H2 = new RadialGradient(0.0f, 0.0f, pl.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        nd5Var.J2 = paint;
        paint.setShader(nd5Var.H2);
        el0 el0Var = new el0(9);
        nd5Var.C2 = el0Var;
        el0 el0Var2 = new el0(12);
        nd5Var.D2 = el0Var2;
        el0Var.a = pl.M(62.0f) * 0.45454547f;
        el0Var.b = pl.M(72.0f) * 0.45454547f;
        el0Var.b();
        el0Var2.a = pl.M(65.0f) * 0.45454547f;
        el0Var2.b = pl.M(75.0f) * 0.45454547f;
        el0Var2.b();
        int i6 = lvb.zh;
        el0Var.d.setColor(mo2.o(lvb.u0(i6), 38));
        el0Var2.d.setColor(mo2.o(lvb.u0(i6), 76));
        cuc cucVar = new cuc(launchActivity, 50.0f);
        nd5Var.o1 = cucVar;
        cucVar.setCheckable(true);
        cucVar.setTextSize(12);
        va5Var.a(cucVar);
        cucVar.setOnClickListener(new y95(nd5Var, (byte) 6));
        cuc cucVar2 = new cuc(launchActivity, 50.0f);
        nd5Var.n1 = cucVar2;
        cucVar2.setCheckable(true);
        cucVar2.setTextSize(12);
        cucVar2.d(false, false);
        cucVar2.setCrossOffset(-pl.O(3.5f));
        cucVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, ag6.L0(2131743082), false, false);
        cuc cucVar3 = new cuc(launchActivity, 50.0f);
        nd5Var.l1 = cucVar3;
        cucVar3.setCheckable(true);
        cucVar3.setTextSize(12);
        cucVar3.d(false, false);
        x89 x89Var = new x89(launchActivity);
        cucVar3.addView(x89Var, j0f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        u89 u89Var2 = new u89(R.raw.camera_flip, pl.M(24.0f), pl.M(24.0f), true, null);
        nd5Var.s4 = u89Var2;
        x89Var.setAnimation(u89Var2);
        cucVar3.setOnClickListener(new y95(nd5Var, (byte) 9));
        va5Var.a(cucVar3);
        cuc cucVar4 = new cuc(launchActivity, 50.0f);
        nd5Var.m1 = cucVar4;
        cucVar4.setCheckable(true);
        cucVar4.setTextSize(12);
        cucVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        nd5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        nd5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        cucVar4.addView(imageView, j0f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        cucVar4.setOnClickListener(new y95(nd5Var, (byte) 10));
        va5Var.a(cucVar4);
        va5Var.a(cucVar2);
        cuc cucVar5 = new cuc(launchActivity, 50.0f);
        nd5Var.p1 = cucVar5;
        cucVar5.setTextSize(12);
        cucVar5.c(R.drawable.calls_decline, -1, lvb.u0(lvb.uh), 0.3f, false, ag6.L0(2131742957), false, false);
        final byte b3 = 1;
        cucVar5.setOnClickListener(new View.OnClickListener(nd5Var) { // from class: fa5
            public final /* synthetic */ nd5 b;

            {
                this.b = nd5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                nd5 nd5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = nd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            nd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, rt7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                nd5Var2.G1(true, false);
                                nd5Var2.F1(false);
                                nd5Var2.P2.B();
                                nd5Var2.y0(true);
                                nd5Var2.k1.requestLayout();
                                break;
                            } else {
                                nd5Var2.Y1[0].d(1, false);
                                if (nd5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    ec5 ec5Var = new ec5(nd5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    nd5Var2.p2 = ec5Var;
                                    ec5Var.setBottomPadding(nd5Var2.b.getPaddingBottom());
                                    nd5Var2.c.addView(nd5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ib5 ib5Var = nd5Var2.P3;
                        hw3 hw3Var = ib5Var.i0;
                        if (ib5Var.h0) {
                            pl.r(hw3Var);
                        }
                        pl.f3(hw3Var, 3000L);
                        ib5Var.h0 = true;
                        le2 le2Var2 = nd5Var2.P2;
                        if (le2Var2 != null && !le2Var2.k()) {
                            nd5Var2.z1();
                            nd5.g1(launchActivity3, new aa5(nd5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            nd5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        cuc cucVar6 = new cuc(launchActivity, 50.0f);
        nd5Var.q1 = cucVar6;
        cucVar6.setCheckable(true);
        cucVar6.b(true, false);
        cucVar6.setTextSize(12);
        cucVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, ag6.L0(2131742887), false, false);
        wa5 wa5Var = new wa5(nd5Var, launchActivity);
        nd5Var.s1 = wa5Var;
        wa5Var.setAnimation(u89Var);
        wa5Var.setScaleType(ImageView.ScaleType.CENTER);
        cuc cucVar7 = new cuc(launchActivity, 50.0f);
        nd5Var.r1 = cucVar7;
        cucVar7.setDrawBackground(false);
        cucVar7.setTextSize(12);
        cucVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        cucVar7.addView(wa5Var, j0f.e(50, 50, 49));
        va5Var.a(cucVar7);
        cucVar7.setOnClickListener(new ya5(nd5Var));
        va5Var.a(cucVar6);
        va5Var.a(cucVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        nd5Var.T1 = radialProgressView;
        radialProgressView.setSize(pl.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(lvb.u0(lvb.Fh));
        gc5Var.setAlpha(0.0f);
        gc5Var.getBackButton().setScaleX(0.9f);
        gc5Var.getBackButton().setScaleY(0.9f);
        gc5Var.getBackButton().setTranslationX(-pl.M(14.0f));
        gc5Var.getTitleTextView().setTranslationY(pl.M(23.0f));
        gc5Var.getSubtitleTextView().setTranslationY(pl.M(20.0f));
        gc5Var.getAdditionalSubtitleTextView().setTranslationY(pl.M(20.0f));
        s7 s7Var = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.X2 = s7Var;
        s7Var.setLongClickEnabled(false);
        s7Var.setIcon(R.drawable.ic_ab_other);
        s7Var.setContentDescription(ag6.L0(2131754834));
        s7Var.setSubMenuOpenSide(2);
        s7Var.setDelegate(new ba5(nd5Var, (byte) 5));
        int i7 = lvb.Zg;
        jwb.Q(s7Var, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var.setOnClickListener(new y95(nd5Var, (byte) 11));
        s7Var.O(lvb.u0(i), false);
        s7Var.O(lvb.u0(i), true);
        s7 s7Var2 = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.Y2 = s7Var2;
        s7Var2.setLongClickEnabled(false);
        s7Var2.setIcon(R.drawable.msg_voice_pip);
        s7Var2.setContentDescription(ag6.L0(2131754803));
        jwb.Q(s7Var2, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var2.setOnClickListener(new y95(nd5Var, (byte) 12));
        s7 s7Var3 = new s7(launchActivity, (r6) null, lvb.u0(i));
        nd5Var.Z2 = s7Var3;
        s7Var3.setLongClickEnabled(false);
        s7Var3.setIcon(R.drawable.msg_screencast);
        s7Var3.setContentDescription(ag6.L0(2131754803));
        jwb.Q(s7Var3, lvb.e0(lvb.u0(i7), 6), null, jwb.M(i7));
        s7Var3.setOnClickListener(new y95(nd5Var, b));
        za5 za5Var = new za5(nd5Var, launchActivity, launchActivity);
        nd5Var.T2 = za5Var;
        bb5 bb5Var = new bb5(launchActivity);
        nd5Var.C1 = bb5Var;
        bb5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        nd5Var.V2 = paint2;
        paint2.setColor(-12761513);
        cb5 cb5Var = new cb5(nd5Var, nd5Var.getContext());
        nd5Var.U2 = cb5Var;
        jwb.X(cb5Var, i, nd5Var.H0);
        cb5Var.setTextSize(1, 11.0f);
        cb5Var.setText(ag6.L0(2131743067));
        cb5Var.setMaxLines(1);
        cb5Var.setGravity(17);
        cb5Var.setTypeface(pl.o());
        cb5Var.setPadding(pl.M(8.0f), pl.M(0.0f), pl.M(8.0f), pl.M(0.0f));
        if (!nd5Var.d1()) {
            cb5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(nd5Var.getContext());
        nd5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(za5Var, j0f.l(1.0f, 0, -2));
        linearLayout.addView(cb5Var, j0f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        nd5Var.b.addView(bb5Var, j0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.b.addView(linearLayout, j0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        nd5Var.b.addView(gc5Var, j0f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        nd5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(s7Var3, j0f.o(48, 48));
        linearLayout2.addView(s7Var2, j0f.o(48, 48));
        linearLayout2.addView(s7Var, j0f.o(48, 48));
        nd5Var.b.addView(linearLayout2, j0f.e(-2, 48, 53));
        View view = new View(launchActivity);
        nd5Var.V1 = view;
        view.setAlpha(0.0f);
        jwb.h(lvb.V5, null, view);
        nd5Var.b.addView(view, j0f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            nd5Var.Y1[i8] = new db5(nd5Var, launchActivity);
            nd5Var.Y1[i8].setAdditionalTranslationY(pl.M(10.0f));
            nd5Var.Y1[i8].setTranslationZ(pl.M(5.0f));
            nd5Var.b.addView(nd5Var.Y1[i8], j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        nd5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(rt7.O3));
        nd5Var.X2.h(l5Var, pl.M(48.0f));
        nd5Var.X2.setShowSubmenuByMove(false);
        int i9 = lvb.Vg;
        jwb.Q(l5Var, lvb.Y(lvb.u0(i9), 6, 6), null, jwb.M(i9));
        s7 s7Var4 = nd5Var.X2;
        b8 d = s7Var4.d(1, 0, null, ag6.L0(2131742994), true, true, s7Var4.n0);
        nd5Var.l3 = d;
        d.n(true, false);
        s7 s7Var5 = nd5Var.X2;
        b8 d2 = s7Var5.d(2, 0, null, ag6.L0(2131742947), true, true, s7Var5.n0);
        nd5Var.m3 = d2;
        d2.n(false, true);
        int i10 = lvb.nh;
        d.setCheckColor(i10);
        d.d(lvb.u0(i10), lvb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(lvb.u0(i10), lvb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(lvb.u0(lvb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        b8 f = nd5Var.X2.f(null, ag6.L0(2131742992), 10, true, R.drawable.msg_voice_speaker);
        nd5Var.c3 = f;
        f.setItemHeight(56);
        b8 f2 = nd5Var.X2.f(null, ag6.L0(2131742875), 11, true, R.drawable.msg_noise_on);
        nd5Var.d3 = f2;
        f2.setItemHeight(56);
        ed6 ed6Var = new ed6(dd6.a());
        nd5Var.f3 = ed6Var;
        b8 f3 = nd5Var.X2.f(ed6Var, ag6.L0(2131744910), 14, false, 0);
        nd5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(ag6.L0(dd6.a() ? 2131744908 : 2131744909));
        f3.getRightIcon().setBackground(lvb.e0(lvb.u0(i9), 1));
        int i11 = (ag6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = ag6.a0;
        rightIcon.setLayoutParams(j0f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(mo2.f(0.3f, lvb.u0(lvb.Xg), -16777216));
        boolean z3 = ag6.a0;
        FrameLayout.LayoutParams d3 = j0f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = ag6.a0 ? pl.M(60.0f) : 0;
                layoutParams.rightMargin = ag6.a0 ? 0 : pl.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        nd5Var.e3.getRightIcon().setContentDescription(ag6.L0(2131744881));
        nd5Var.e3.getRightIcon().setOnClickListener(new y95(nd5Var, (byte) 1));
        TextView b4 = nd5Var.X2.b(mo2.f(0.3f, lvb.u0(lvb.Xg), -16777216));
        nd5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        b8 f4 = nd5Var.X2.f(nd5Var.S2, ag6.L0(ne2.W(nd5Var.O2) ? 2131743078 : 2131742977), 6, true, R.drawable.msg_edit);
        nd5Var.b3 = f4;
        b8 f5 = nd5Var.X2.f(nd5Var.S2, ag6.L0(2131742978), 7, false, R.drawable.msg_permissions);
        nd5Var.i3 = f5;
        b8 e = nd5Var.X2.e(3, R.drawable.msg_link, ag6.L0(2131742930));
        nd5Var.a3 = e;
        jd5 jd5Var = new jd5();
        nd5Var.S2 = jd5Var;
        b8 e2 = nd5Var.X2.e(9, R.drawable.msg_screencast, ag6.L0(2131743029));
        nd5Var.k3 = e2;
        b8 f6 = nd5Var.X2.f(jd5Var, ag6.L0(2131742941), 5, true, 0);
        nd5Var.j3 = f6;
        jd5Var.g = f6.getImageView();
        b8 e3 = nd5Var.X2.e(12, R.drawable.menu_stream_comments_24, ag6.L0(2131743077));
        nd5Var.o3 = e3;
        b8 e4 = nd5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, ag6.L0(2131743079));
        nd5Var.p3 = e4;
        b8 e5 = nd5Var.X2.e(4, R.drawable.msg_cancel, ag6.L0(nd5Var.b1() ? 2131742972 : ne2.W(nd5Var.O2) ? 2131743074 : 2131742973));
        nd5Var.n3 = e5;
        nd5Var.X2.setPopupItemsSelectorColor(lvb.u0(lvb.Vg));
        nd5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = lvb.Yg;
        e3.d(lvb.u0(i13), lvb.u0(i13));
        e4.d(lvb.u0(i13), lvb.u0(i13));
        nd5Var.c3.d(lvb.u0(i13), lvb.u0(i13));
        nd5Var.d3.d(lvb.u0(i13), lvb.u0(i13));
        u1(nd5Var.e3, lvb.u0(i13));
        int i14 = lvb.mh;
        e5.d(lvb.u0(i14), lvb.u0(i14));
        e.d(lvb.u0(i13), lvb.u0(i13));
        f4.d(lvb.u0(i13), lvb.u0(i13));
        f5.d(lvb.u0(i13), lvb.u0(i13));
        f6.d(lvb.u0(i13), lvb.u0(i13));
        e2.d(lvb.u0(i13), lvb.u0(i13));
        if (nd5Var.P2 != null) {
            nd5Var.Y0();
        }
        if (nd5Var.b1()) {
            nd5Var.e2 = new bd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            nd5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        nd5Var.I1(false);
        nd5Var.D1.getTitleTextView().setOnClickListener(new y95(nd5Var, (byte) 2));
        eb5 eb5Var = new eb5(nd5Var, launchActivity);
        nd5Var.a4 = eb5Var;
        fb5 fb5Var = new fb5(nd5Var);
        nd5Var.z4 = fb5Var;
        final byte b5 = 0;
        eb5Var.setClipToPadding(false);
        fb5Var.C = false;
        fb5Var.o = j63.f;
        fb5Var.d = (short) 350;
        fb5Var.c = (short) 350;
        fb5Var.e = (short) 350;
        eb5Var.setItemAnimator(fb5Var);
        eb5Var.setOnScrollListener(new gb5(nd5Var));
        eb5Var.setClipChildren(false);
        g96 g96Var = new g96();
        g96Var.i1(0);
        eb5Var.setLayoutManager(g96Var);
        td5 td5Var = new td5(le2Var, nd5Var.a, nd5Var);
        nd5Var.d4 = td5Var;
        eb5Var.setAdapter(td5Var);
        td5Var.F(eb5Var, false);
        eb5Var.setOnItemClickListener(new hd9(nd5Var) { // from class: z95
            public final /* synthetic */ nd5 b;

            {
                this.b = nd5Var;
            }

            @Override // hd9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                nd5 nd5Var2 = this.b;
                switch (b32) {
                    case 0:
                        sd5 sd5Var = (sd5) view4;
                        if (sd5Var.getVideoParticipant() != null) {
                            nd5Var2.Q0(sd5Var.getVideoParticipant());
                            break;
                        } else {
                            nd5Var2.Q0(new me2(sd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ud5 ud5Var = (ud5) view4;
                        if (ud5Var.getParticipant() != null) {
                            nd5Var2.Q0(ud5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        eb5Var.setOnItemLongClickListener(new ba5(nd5Var, b5));
        eb5Var.setVisibility(8);
        eb5Var.i(new hb5());
        ib5 ib5Var = new ib5(nd5Var, launchActivity, nd5Var.F1, eb5Var, nd5Var.N3, nd5Var.P2, this);
        nd5Var.P3 = ib5Var;
        ib5Var.setClipChildren(false);
        td5Var.E(nd5Var.N3, ib5Var);
        if (nd5Var.b4 != null) {
            nd5Var.c4.G(nd5Var.N3, ib5Var);
        }
        jb5 jb5Var = new jb5(nd5Var, launchActivity);
        nd5Var.p4 = jb5Var;
        kb5 kb5Var = new kb5(nd5Var, launchActivity, nd5Var.D1, nd5Var.F1, jb5Var);
        nd5Var.h1 = kb5Var;
        kb5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        kb5Var.setInvalidateWithParent(true);
        jb5Var.setProfileGalleryView(kb5Var);
        mb5 mb5Var = new mb5(nd5Var, launchActivity);
        nd5Var.o4 = mb5Var;
        mb5Var.setVisibility(8);
        kb5Var.setVisibility(0);
        kb5Var.b(new nb5(nd5Var));
        ob5 ob5Var = new ob5(nd5Var, launchActivity);
        nd5Var.Q3 = ob5Var;
        nd5Var.b.addView(ib5Var);
        ib5Var.addView(eb5Var, j0f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        nd5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        nd5Var.v4 = view4;
        int[] iArr = nd5Var.y4;
        iArr[0] = nd5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, nd5Var.y4);
        nd5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        nd5Var.b.addView(view4, j0f.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        nd5Var.w4 = view5;
        view5.setBackgroundColor(nd5Var.y4[0]);
        nd5Var.b.addView(view5, j0f.e(-1, 0, 83));
        he5 he5Var = new he5(launchActivity);
        nd5Var.R1 = he5Var;
        he5Var.setDelegate(new pb5(nd5Var));
        he5Var.setClickCellDelegate(new qb5(nd5Var));
        le2 le2Var2 = nd5Var.P2;
        if (le2Var2 != null) {
            he5Var.H0(nd5Var.j1.a, le2Var2.h(false));
        }
        nd5Var.b.addView(he5Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        gd6 gd6Var = new gd6(launchActivity);
        nd5Var.g3 = gd6Var;
        gd6Var.setOnContentHeightChanged(new aa5(nd5Var, (byte) 1));
        nd5Var.b.addView(gd6Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.h3 = new dd6(new rb5(nd5Var));
        vn vnVar = new vn(launchActivity, false, true, true);
        nd5Var.B1 = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, j63.h);
        vnVar.setTypeface(pl.o());
        nd5Var.b.addView(nd5Var.k1);
        sb5 sb5Var = new sb5(nd5Var, launchActivity, nd5Var.A1, LaunchActivity.Q(), nd5Var.H0);
        nd5Var.w1 = sb5Var;
        sb5Var.K = true;
        sb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(nd5Var.S1)});
        sb5Var.getEditText().setLinkTextColor(-11683585);
        sb5Var.setHint(ag6.L0(2131743524));
        sb5Var.getEditText().addTextChangedListener(new tb5(nd5Var));
        sb5Var.v();
        ub5 ub5Var = new ub5(nd5Var, launchActivity);
        nd5Var.v1 = ub5Var;
        nd5Var.b.addView(ub5Var, j0f.c(-1.0f, -1));
        vb5 vb5Var = new vb5(launchActivity);
        nd5Var.u1 = vb5Var;
        vb5Var.addView(sb5Var, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        vb5Var.addView(vnVar, j0f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        vnVar.setTranslationY(-pl.M(20.0f));
        nd5Var.b.addView(vb5Var, j0f.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        nd5Var.y1 = imageView2;
        int i15 = lvb.i6;
        jwb.R(imageView2, lvb.f0(nd5Var.Q(i15), 1, -1), null, jwb.M(i15), nd5Var.H0);
        int i16 = lvb.f7;
        hvb hvbVar = nd5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView2, i16, hvbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new y95(nd5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        nd5Var.x1 = imageView3;
        jwb.R(imageView3, lvb.f0(nd5Var.Q(i15), 1, -1), null, jwb.M(i15), nd5Var.H0);
        jwb.s(imageView3, lvb.v6, nd5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new y95(nd5Var, (byte) 4));
        vb5Var.addView(imageView2, j0f.e(48, 48, 85));
        vb5Var.addView(imageView3, j0f.e(48, 48, 85));
        nd5Var.b.addView(ob5Var);
        mb5Var.addView(kb5Var, j0f.c(-1.0f, -1));
        mb5Var.addView(jb5Var, j0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        nd5Var.b.addView(mb5Var, j0f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        nd5Var.y0(false);
        nd5Var.E1.f();
        if (r5) {
            nd5Var.c4.I(nd5Var.b4, false);
        }
        nd5Var.y2 = nd5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            nd5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ne2.T(nd5Var.O2) && (chat2 = nd5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            nd5Var.b.addView(textView, j0f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            pw7 pw7Var = new pw7(launchActivity);
            pw7Var.setTextColor(-1);
            pw7Var.setSelectorColor(-9598483);
            pw7Var.setTextOffset(pl.M(10.0f));
            pw7Var.setItemCount(5);
            xb5 xb5Var = new xb5(launchActivity);
            xb5Var.setItemCount(5);
            xb5Var.setTextColor(-1);
            xb5Var.setSelectorColor(-9598483);
            xb5Var.setTextOffset(-pl.M(10.0f));
            yb5 yb5Var = new yb5(launchActivity);
            yb5Var.setItemCount(5);
            yb5Var.setTextColor(-1);
            yb5Var.setSelectorColor(-9598483);
            yb5Var.setTextOffset(-pl.M(34.0f));
            zb5 zb5Var = new zb5(launchActivity);
            nd5Var.I1 = zb5Var;
            zb5Var.setLines(1);
            zb5Var.setSingleLine(true);
            zb5Var.setEllipsize(TextUtils.TruncateAt.END);
            zb5Var.setGravity(17);
            zb5Var.setTextColor(-1);
            zb5Var.setTypeface(pl.o());
            zb5Var.setTextSize(1, 14.0f);
            nd5Var.b.addView(zb5Var, j0f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            zb5Var.setOnClickListener(new ca5(nd5Var, pw7Var, xb5Var, yb5Var, chat, k5Var, inputPeer2, (byte) 0));
            bc5 bc5Var = new bc5(launchActivity2, pw7Var, xb5Var, yb5Var);
            nd5Var.G1 = bc5Var;
            bc5Var.setWeightSum(1.0f);
            bc5Var.setOrientation(0);
            nd5Var.b.addView(bc5Var, j0f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            bc5Var.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
            pw7Var.setMinValue(0);
            pw7Var.setMaxValue(365);
            pw7Var.setWrapSelectorWheel(false);
            pw7Var.setFormatter(new nn0(currentTimeMillis, calendar, i17, (byte) 1));
            bu buVar = new bu((Object) this, (Object) pw7Var, (Object) xb5Var, (Object) yb5Var, (byte) 12);
            pw7Var.setOnValueChangedListener(buVar);
            xb5Var.setMinValue(0);
            xb5Var.setMaxValue(23);
            bc5Var.addView(xb5Var, j0f.l(0.2f, 0, rt7.s4));
            xb5Var.setFormatter(new ea5((byte) 0));
            xb5Var.setOnValueChangedListener(buVar);
            yb5Var.setMinValue(0);
            yb5Var.setMaxValue(59);
            yb5Var.setValue(0);
            yb5Var.setFormatter(new ea5((byte) 1));
            bc5Var.addView(yb5Var, j0f.l(0.3f, 0, rt7.s4));
            yb5Var.setOnValueChangedListener(buVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            pw7Var.setValue(i18 != i19 ? 1 : 0);
            yb5Var.setValue(i20);
            xb5Var.setValue(i21);
            nd5Var = this;
            rj.g(zb5Var, textView, 0L, 604800L, 2, pw7Var, xb5Var, yb5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        cc5 cc5Var = new cc5(nd5Var, (ViewGroup) nd5Var.getWindow().getDecorView(), nd5Var.b);
        nd5Var.R3 = cc5Var;
        cc5Var.E = new dc5(nd5Var);
        kb5Var.setPinchToZoomHelper(cc5Var);
        final byte b6 = 0;
        nd5Var.n1.setOnClickListener(new View.OnClickListener(nd5Var) { // from class: fa5
            public final /* synthetic */ nd5 b;

            {
                this.b = nd5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                nd5 nd5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = nd5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            nd5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, rt7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                nd5Var2.G1(true, false);
                                nd5Var2.F1(false);
                                nd5Var2.P2.B();
                                nd5Var2.y0(true);
                                nd5Var2.k1.requestLayout();
                                break;
                            } else {
                                nd5Var2.Y1[0].d(1, false);
                                if (nd5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    ec5 ec5Var = new ec5(nd5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    nd5Var2.p2 = ec5Var;
                                    ec5Var.setBottomPadding(nd5Var2.b.getPaddingBottom());
                                    nd5Var2.c.addView(nd5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        ib5 ib5Var2 = nd5Var2.P3;
                        hw3 hw3Var = ib5Var2.i0;
                        if (ib5Var2.h0) {
                            pl.r(hw3Var);
                        }
                        pl.f3(hw3Var, 3000L);
                        ib5Var2.h0 = true;
                        le2 le2Var22 = nd5Var2.P2;
                        if (le2Var22 != null && !le2Var22.k()) {
                            nd5Var2.z1();
                            nd5.g1(launchActivity3, new aa5(nd5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            nd5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        nd5Var.E1(false);
        nd5Var.z1();
        nd5Var.F1(false);
        nd5Var.G1(false, false);
        nd5Var.p1(0.0f);
        nd5Var.H1();
        nd5Var.b.addView(new FrameLayout(launchActivity2), j0f.e(-1, rt7.d3, 87));
        nd5Var.q1.setOnClickListener(new y95(nd5Var, (byte) 5));
        nd5Var.E0();
        x6f.a(nd5Var.n1);
        x6f.a(nd5Var.o1);
        x6f.a(nd5Var.l1);
        x6f.a(nd5Var.m1);
        x6f.a(nd5Var.r1);
        x6f.a(nd5Var.p1);
        x6f.a(nd5Var.q1);
        ViewGroup viewGroup2 = nd5Var.b;
        ba5 ba5Var = new ba5(nd5Var, (byte) 1);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(viewGroup2, ba5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        nd5 nd5Var;
        TLRPC.GroupCall groupCall;
        le2 le2Var;
        if (o5 == null && wx9.Q0 == null) {
            if (inputPeer != null) {
                le2 g1 = kh7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                nd5 nd5Var2 = new nd5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = nd5Var2;
                nd5Var = nd5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (le2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = le2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !le2Var.k()) {
                    if (wx9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    wx9 wx9Var = new wx9(launchActivity, k5Var, le2Var, kh7.s1(k5Var.a).M0(Long.valueOf(le2Var.c)));
                    wx9.Q0 = wx9Var;
                    wx9Var.show();
                    return;
                }
                TLRPC.Chat M0 = kh7.s1(k5Var.a).M0(Long.valueOf(le2Var.c));
                le2Var.b(true);
                nd5Var = new nd5(launchActivity, k5Var, le2Var, M0, null, z, str);
                o5 = nd5Var;
                launchActivity2 = launchActivity;
            }
            nd5Var.X1 = launchActivity2;
            pl.e3(new ho3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return ag6.M0(2131743092, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ag6.M0(2131743093, null) : ag6.M0(2131743094, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ag6.M0(2131743096, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? ag6.M0(2131743091, null) : ag6.a0(null, null, 2131743090, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? ag6.M0(2131743088, null) : ag6.M0(2131743089, null) : ag6.M0(2131743087, null);
    }

    public static String W0() {
        return oz3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean c1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            le2 le2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !ne2.w(14, chat)) {
                l1(le2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            qd qdVar = alertDialog$Builder.a;
            if (isConference) {
                qdVar.S = ag6.M0(2131743061, null);
                qdVar.U = ag6.M0(2131743062, null);
            } else if (ne2.W(chat)) {
                qdVar.S = ag6.M0(2131743064, null);
                qdVar.U = ag6.M0(2131743065, null);
            } else {
                qdVar.S = ag6.M0(2131742954, null);
                qdVar.U = ag6.M0(2131742955, null);
            }
            sharedInstance.getAccount();
            ii2[] ii2VarArr = new ii2[1];
            LinearLayout i = io9.i(context, 1);
            if (!sharedInstance.isConference() || (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator)) {
                ii2 ii2Var = new ii2(context, 1);
                ii2VarArr[0] = ii2Var;
                ii2Var.setBackground(lvb.L0(false));
                if (z) {
                    ii2VarArr[0].setTextColor(lvb.w0(null, lvb.j5, false));
                } else {
                    ii2VarArr[0].setTextColor(lvb.w0(null, lvb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ii2VarArr[0].getCheckBoxView();
                    int i2 = lvb.ih;
                    int i3 = lvb.gh;
                    int i4 = lvb.eh;
                    checkBoxSquare.s = i2;
                    checkBoxSquare.w = i3;
                    checkBoxSquare.x = i4;
                    checkBoxSquare.invalidate();
                }
                ii2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ii2VarArr[0].e(ag6.M0(2131743063, null), "", false, false, false);
                } else if (ne2.W(chat)) {
                    ii2VarArr[0].e(ag6.M0(2131743066, null), "", false, false, false);
                } else {
                    ii2VarArr[0].e(ag6.M0(2131742956, null), "", false, false, false);
                }
                ii2VarArr[0].setPadding(ag6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, ag6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                i.addView(ii2VarArr[0], j0f.o(-1, -2));
                ii2VarArr[0].setOnClickListener(new re(ii2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(i);
            qdVar.J = lvb.gh;
            alertDialog$Builder.j(ag6.M0(2131742957, null), new zo1((Object) le2Var, (Object) ii2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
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
                qdVar.j(lvb.w0(null, lvb.lh, false));
            }
            qdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.mh, null);
            }
            qdVar.o(lvb.w0(null, lvb.Yg, false));
        }
    }

    public static void l1(le2 le2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (le2Var != null) {
            ArrayList arrayList = le2Var.f;
            ArrayList arrayList2 = le2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(j);
            if (groupCallParticipant != null) {
                le2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                le2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (e97.C1(((me2) arrayList.get(i)).a.peer) == e97.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = le2Var.b;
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
        rt7.e().k(rt7.w2, new Object[0]);
    }

    public static void u1(b8 b8Var, int i) {
        if (b8Var != null) {
            b8Var.d(i, i);
            if (b8Var.getRightIcon() != null) {
                b8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            va5 va5Var = this.k1;
            va5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            va5Var.invalidate();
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

    public final int A0() {
        vc5 vc5Var = this.F1;
        int childCount = vc5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = vc5Var.getChildAt(i2);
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
        vc5 vc5Var = this.F1;
        int childCount = vc5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(vc5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : vc5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - pl.M(14.0f)));
        float M = f + pl.M(14.0f) + a.getCurrentActionBarHeight();
        gc5 gc5Var = this.D1;
        Object tag = gc5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                gc5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(gc5Var.getTag() != null);
                ViewPropertyAnimator duration = gc5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pl.M(14.0f)).setDuration(300L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                gc5Var.getTitleTextView().animate().translationY(!z ? 0.0f : pl.M(23.0f)).setDuration(300L).setInterpolator(j63Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                gta subtitleTextView = gc5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<gta, Float>) property, gc5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pl.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(j63Var);
                this.F4.addListener(new ki4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(gc5Var.getAdditionalSubtitleTextView(), (Property<gta, Float>) property, !z ? 0.0f : pl.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(j63Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(gc5Var, (Property<gc5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<bb5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new lc5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            gc5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(gc5Var.getTag() != null);
            ViewPropertyAnimator duration2 = gc5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pl.M(14.0f)).setDuration(300L);
            j63 j63Var2 = j63.f;
            duration2.setInterpolator(j63Var2).start();
            gc5Var.getTitleTextView().animate().translationY(!z ? 0.0f : pl.M(23.0f)).setDuration(300L).setInterpolator(j63Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            gta subtitleTextView2 = gc5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<gta, Float>) property3, gc5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pl.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(j63Var2);
            this.F4.addListener(new ki4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(gc5Var.getAdditionalSubtitleTextView(), (Property<gta, Float>) property3, !z ? 0.0f : pl.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(j63Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(gc5Var, (Property<gc5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<bb5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new lc5(this, b));
            this.W1.start();
            this.P3.w.setClickable(z || q5);
        }
        if (this.o2 != M) {
            t1(M);
        }
    }

    @Override // ly0
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return ne2.w(14, this.O2);
        }
        le2 le2Var = this.P2;
        return (le2Var == null || (groupCall = le2Var.b) == null || !groupCall.creator) ? false : true;
    }

    public final void B1() {
        boolean z;
        le2 le2Var;
        if (this.h3 != null) {
            int i = 0;
            boolean z2 = dd6.a() && (le2Var = this.P2) != null && !le2Var.k() && o5 == this;
            dd6 dd6Var = this.h3;
            if (!z2) {
                if (dd6Var.d) {
                    dd6 dd6Var2 = this.h3;
                    if (dd6Var2.d) {
                        dd6Var2.d = false;
                        Thread thread = dd6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            dd6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    gd6 gd6Var = this.g3;
                    gd6Var.getClass();
                    ArrayList arrayList = new ArrayList(gd6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        fd6 fd6Var = (fd6) obj;
                        gd6Var.a.remove(fd6Var);
                        gd6Var.removeView(fd6Var);
                    }
                    return;
                }
                return;
            }
            if (dd6Var.d) {
                return;
            }
            final dd6 dd6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (dd6Var3.d) {
                return;
            }
            dd6Var3.d = true;
            final oo3 h0 = DictationAsr.h0(jp3.d(context, i2, j));
            boolean A = DictationAsr.A();
            dd6Var3.c = A;
            if (A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.A()) {
                    mo3[] W = DictationAsr.W();
                    int length = W.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        mo3 mo3Var = W[i3];
                        if (DictationAsr.B(mo3Var) && DictationAsr.I(mo3Var)) {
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
            io9.r(dd6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.x0((mo3) h0.b, false, new no3() { // from class: ad6
                @Override // no3
                public final void a(boolean z3) {
                    dd6 dd6Var4 = dd6.this;
                    oo3 oo3Var = h0;
                    if (dd6Var4.d) {
                        if (!z3) {
                            dd6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new e86(dd6Var4, oo3Var, (byte) 6), "LiveCaptions");
                        dd6Var4.e = thread2;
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
        md5[] md5VarArr;
        boolean z3;
        md5 md5Var;
        md5 md5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        u89 u89Var = this.z2;
        if (i == 7) {
            M0 = ag6.M0(2131742986, null);
            L5 = u89Var.L(rt7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = ag6.M0(2131742910, null);
                        str2 = ag6.M0(2131742894, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = u89Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? u89Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = u89Var.L(404);
                        } else if (b2 == 7) {
                            L3 = u89Var.L(376);
                        } else if (b2 == 6) {
                            L3 = u89Var.L(237);
                        } else if (b2 == 2) {
                            L4 = u89Var.L(36);
                        } else {
                            L3 = u89Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = ag6.M0(b1() ? 2131742825 : 2131742824, null);
                        L3 = u89Var.L(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = ag6.M0(2131742884, null);
                        L3 = u89Var.L(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                L2 = b3 == 7 ? u89Var.L(rt7.h5) : b3 == 6 ? u89Var.L(rt7.w4) : b3 == 1 ? u89Var.L(rt7.C2) : u89Var.L(136);
                            } else if (b3 == 5) {
                                L2 = u89Var.L(404);
                            } else if (b3 == 7) {
                                L2 = u89Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? u89Var.L(36) : u89Var.L(99);
                                    if (i != 3) {
                                        M0 = ag6.M0(2131751766, null);
                                    } else {
                                        M0 = ag6.M0(2131742884, null);
                                        str2 = ag6.M0(2131742883, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? wx6.o(M0, " ", str) : M0;
                                    cuc cucVar = this.r1;
                                    cucVar.setContentDescription(o);
                                    cucVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    wa5 wa5Var = this.s1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                u89Var.I(376);
                                            } else if (i == 7) {
                                                u89Var.I(rt7.C2);
                                            } else if (i == 6) {
                                                u89Var.I(rt7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    u89Var.I(376);
                                                } else if (b4 == 7) {
                                                    u89Var.I(rt7.O5);
                                                } else if (b4 == 6) {
                                                    u89Var.I(rt7.f3);
                                                } else if (b4 == 2) {
                                                    u89Var.I(0);
                                                    i2 = 0;
                                                    wa5Var.d();
                                                    wa5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    u89Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    u89Var.I(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    u89Var.I(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            u89Var.I(rt7.w4);
                                                        } else if (b5 == 6) {
                                                            u89Var.I(237);
                                                        } else if (b5 == 1) {
                                                            u89Var.I(136);
                                                        } else {
                                                            u89Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        u89Var.I(376);
                                                    } else if (b5 == 7) {
                                                        u89Var.I(rt7.O5);
                                                    } else if (b5 == 6) {
                                                        u89Var.I(rt7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        u89Var.I(0);
                                                    } else {
                                                        u89Var.I(69);
                                                    }
                                                }
                                                wa5Var.d();
                                                wa5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        wa5Var.d();
                                        wa5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        u89Var.J(u89Var.f - 1, false, true);
                                        wa5Var.setVisibility(0);
                                    }
                                    cucVar.invalidate();
                                    b = this.v3;
                                    md5VarArr = this.z3;
                                    if (md5VarArr[b] == null) {
                                        md5VarArr[b] = new md5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            md5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                md5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{lvb.w0(null, lvb.Zh, false), lvb.w0(null, lvb.bi, false), lvb.w0(null, lvb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    md5 md5Var3 = md5VarArr[b7];
                                                    z3 = false;
                                                    md5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{lvb.w0(null, lvb.Ah, false), lvb.w0(null, lvb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    md5Var = md5VarArr[this.v3];
                                                    md5Var2 = this.C3;
                                                    if (md5Var == md5Var2) {
                                                        this.B3 = md5Var2;
                                                        this.C3 = md5Var;
                                                        if (md5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        md5Var = md5Var2;
                                                    }
                                                    if (!z) {
                                                        if (md5Var != null) {
                                                            byte b8 = md5Var.i;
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
                                                md5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{lvb.w0(null, lvb.wh, false), lvb.w0(null, lvb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    md5Var = md5VarArr[this.v3];
                                    md5Var2 = this.C3;
                                    if (md5Var == md5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                L2 = u89Var.L(237);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            cuc cucVar2 = this.r1;
                            cucVar2.setContentDescription(o);
                            cucVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            wa5 wa5Var2 = this.s1;
                            if (z) {
                            }
                            cucVar2.invalidate();
                            b = this.v3;
                            md5VarArr = this.z3;
                            if (md5VarArr[b] == null) {
                            }
                            z3 = false;
                            md5Var = md5VarArr[this.v3];
                            md5Var2 = this.C3;
                            if (md5Var == md5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = ag6.M0(2131742880, null);
                        str2 = ag6.M0(2131742881, null);
                        L3 = u89Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    cuc cucVar22 = this.r1;
                    cucVar22.setContentDescription(o);
                    cucVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    wa5 wa5Var22 = this.s1;
                    if (z) {
                    }
                    cucVar22.invalidate();
                    b = this.v3;
                    md5VarArr = this.z3;
                    if (md5VarArr[b] == null) {
                    }
                    z3 = false;
                    md5Var = md5VarArr[this.v3];
                    md5Var2 = this.C3;
                    if (md5Var == md5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = ag6.M0(2131742923, null);
                L4 = u89Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                cuc cucVar222 = this.r1;
                cucVar222.setContentDescription(o);
                cucVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                wa5 wa5Var222 = this.s1;
                if (z) {
                }
                cucVar222.invalidate();
                b = this.v3;
                md5VarArr = this.z3;
                if (md5VarArr[b] == null) {
                }
                z3 = false;
                md5Var = md5VarArr[this.v3];
                md5Var2 = this.C3;
                if (md5Var == md5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = ag6.M0(2131742931, null);
            L5 = u89Var.L(rt7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        cuc cucVar2222 = this.r1;
        cucVar2222.setContentDescription(o);
        cucVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        wa5 wa5Var2222 = this.s1;
        if (z) {
        }
        cucVar2222.invalidate();
        b = this.v3;
        md5VarArr = this.z3;
        if (md5VarArr[b] == null) {
        }
        z3 = false;
        md5Var = md5VarArr[this.v3];
        md5Var2 = this.C3;
        if (md5Var == md5Var2) {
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
            ob5 ob5Var = this.Q3;
            if (ob5Var.getVisibility() == 0 && ob5Var.getAlpha() == 1.0f) {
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
        le2 le2Var = this.P2;
        int i = currentTime - le2Var.b.record_start_date;
        boolean z = le2Var.w;
        b8 b8Var = this.j3;
        if (z) {
            b8Var.setSubtext(pl.h0(i, false, false));
        } else {
            b8Var.setSubtext(null);
        }
    }

    @Override // ly0
    public final void E() {
        LaunchActivity launchActivity;
        le2 le2Var;
        le2 le2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        ib5 ib5Var = this.P3;
        if (ib5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ne5) arrayList2.get(i)).f();
                ib5Var.removeView((View) arrayList2.get(i));
                ((ne5) arrayList2.get(i)).e();
                ((ne5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (ib5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(ib5Var);
            }
        }
        dd6 dd6Var = this.h3;
        if (dd6Var.d) {
            dd6Var.d = false;
            Thread thread = dd6Var.e;
            if (thread != null) {
                thread.interrupt();
                dd6Var.e = null;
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
        ue5.k(getContext());
        le2 le2Var3 = this.P2;
        if (le2Var3 != null) {
            ArrayList arrayList3 = le2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            le2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.k2 || (launchActivity = this.X1) == null || launchActivity.isFinishing() || (le2Var = this.P2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.X1;
        k5 k5Var = this.j1;
        long j = le2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (le2Var2 = sharedInstance.groupCall) == null || (groupCall = le2Var2.b) == null || groupCall.id != j) {
            rt7.e().a(new mc5(j, launchActivity2, k5Var), rt7.w2);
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
        bc5 bc5Var = this.G1;
        if ((bc5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (bc5Var == null) {
                return;
            }
        }
        if (!z) {
            ab5 ab5Var = this.k4;
            pl.r(ab5Var);
            ab5Var.run();
            le2 le2Var = this.P2;
            vc5 vc5Var = this.F1;
            if (le2Var == null || le2Var.k()) {
                vc5Var.setVisibility(4);
            } else {
                vc5Var.setVisibility(0);
            }
            boolean W = ne2.W(this.O2);
            b8 b8Var = this.n3;
            if (W) {
                b8Var.setText(ag6.M0(2131743081, null));
            } else {
                b8Var.setText(ag6.M0(2131742988, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (j63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            j63 j63Var = j63.f;
            this.L2 = j63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * j63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        bc5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        uc5 uc5Var = this.K1;
        uc5Var.setAlpha(f);
        uc5Var.setScaleX(interpolation);
        uc5Var.setScaleY(interpolation);
        zb5 zb5Var = this.I1;
        zb5Var.setScaleX(f3);
        zb5Var.setScaleY(f3);
        zb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != bc5Var.getVisibility()) {
            bc5Var.setVisibility(i);
            zb5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        vb5 vb5Var = this.u1;
        vb5Var.setAlpha(f);
        ub5 ub5Var = this.v1;
        ub5Var.setAlpha(f);
        if (vb5Var.getVisibility() != i) {
            vb5Var.setVisibility(i);
            ub5Var.setVisibility(i);
            if (i == 8) {
                sb5 sb5Var = this.w1;
                if (sb5Var.isFocused()) {
                    sb5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        cuc cucVar = this.o1;
        if (cucVar == null || cucVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        va5 va5Var = this.k1;
        if (sharedInstance == null) {
            cucVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, ag6.M0(2131743030, null), false, z);
            boolean z2 = ne2.t0(this.O2) || (ne2.N(this.O2) && ne2.w(3, this.O2));
            od5 od5Var = (od5) va5Var.c.get(cucVar);
            if (od5Var != null) {
                od5Var.d.a(z2, z);
                cucVar.setEnabled(z2);
            }
            cucVar.b(true, false);
            return;
        }
        od5 od5Var2 = (od5) va5Var.c.get(cucVar);
        if (od5Var2 != null) {
            od5Var2.d.a(true, z);
            cucVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            cucVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, ag6.M0(2131743096, null), false, z);
        } else if (z4) {
            cucVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, ag6.M0(2131742832, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            cucVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, ag6.M0(2131743094, null), false, z);
        } else {
            cucVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, ag6.M0(2131742832, null), false, z);
        }
        cucVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            pl.N3(this.Q1, i);
        }
        cuc cucVar2 = this.m1;
        if (cucVar2.getVisibility() == 0) {
            cucVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            cucVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        za9 za9Var = this.z1;
        if (za9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            za9Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            za9 za9Var2 = this.z1;
            if (za9Var2.O0 || f != 1.0f) {
                return;
            }
            za9Var2.O0 = true;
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
        cuc cucVar;
        cuc cucVar2;
        cuc cucVar3;
        boolean z10;
        le2 le2Var = this.P2;
        cuc cucVar4 = this.p1;
        int i3 = 6;
        if (le2Var == null || le2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            cucVar4.c(R.drawable.calls_decline, -1, lvb.w0(null, lvb.uh, false), 0.3f, false, ag6.M0(2131751998, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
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
                ib5 ib5Var = this.P3;
                int i6 = i5 + ((ib5Var == null && ib5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                cuc cucVar5 = this.n1;
                if (z5) {
                    cucVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, ag6.M0(2131743082, null), !z11, z);
                    cucVar5.b(true, false);
                }
                cuc cucVar6 = this.l1;
                if (i2 != 0) {
                    cucVar6.c(0, -1, 0, 1.0f, true, ag6.M0(2131742999, null), false, false);
                    cucVar6.b(true, false);
                }
                cuc cucVar7 = this.m1;
                if (z8) {
                    cucVar = cucVar6;
                    cucVar2 = cucVar5;
                    cucVar3 = cucVar7;
                    z10 = z;
                } else {
                    T0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.P1 != i7) {
                        this.P1 = i7;
                        pl.N3(this.Q1, i7);
                    }
                    cucVar2 = cucVar5;
                    cucVar = cucVar6;
                    cucVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    cucVar3 = cucVar7;
                    z10 = z;
                    cucVar3.b(T0() != 1, z10);
                }
                cuc cucVar8 = cucVar3;
                cucVar4.c(R.drawable.calls_decline, -1, lvb.w0(null, lvb.uh, false), 0.3f, false, ag6.M0(2131742957, null), false, false);
                if (z9 && z6) {
                    F1(false);
                }
                cucVar2.d(true, z10);
                cucVar.d(true, z10);
                cucVar8.d(true, z10);
            }
        }
        if (this.r2 != null) {
            X0().k(0L, 37, this.r2, this.O2, null, null);
            this.r2 = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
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
        ib5 ib5Var2 = this.P3;
        int i62 = i52 + ((ib5Var2 == null && ib5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.d2 | 2) == (i62 | 2)) {
        }
        this.d2 = i62;
        boolean z112 = z3;
        cuc cucVar52 = this.n1;
        if (z5) {
        }
        cuc cucVar62 = this.l1;
        if (i2 != 0) {
        }
        cuc cucVar72 = this.m1;
        if (z8) {
        }
        cuc cucVar82 = cucVar3;
        cucVar4.c(R.drawable.calls_decline, -1, lvb.w0(null, lvb.uh, false), 0.3f, false, ag6.M0(2131742957, null), false, false);
        if (z9) {
            F1(false);
        }
        cucVar2.d(true, z10);
        cucVar.d(true, z10);
        cucVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        va5 va5Var = this.k1;
        if (z) {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            va5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            va5Var.setTranslationY(0.0f);
        } else {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        gc5 gc5Var = this.D1;
        if (gc5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                ib5 ib5Var = this.P3;
                ib5Var.getClass();
                if (ib5Var.x.get(e97.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long C1 = e97.C1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (C1 > 0) {
                            user = kh7.s1(i3).X1(Long.valueOf(C1));
                            M0 = null;
                        } else {
                            M0 = kh7.s1(i3).M0(Long.valueOf(C1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(bjc.k(user, true), new ofc(pl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new ofc(pl.o()), 0);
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
            String J0 = ag6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            gc5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        gc5Var.getSubtitleTextView().k(ag6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            gc5Var.invalidate();
            gc5Var.getSubtitleTextView().setPivotX(0.0f);
            gc5Var.getSubtitleTextView().setPivotY(gc5Var.getMeasuredHeight() >> 1);
            gc5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            pl.T3(gc5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        eb5 eb5Var = this.a4;
        if (z) {
            eb5Var.setTranslationX(0.0f);
            eb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        dn0 dn0Var = this.k5;
        if (z2) {
            eb5Var.setTranslationX(dn0Var.e * pl.M(94.0f));
            eb5Var.setTranslationY(0.0f);
        } else {
            eb5Var.setTranslationX(0.0f);
            eb5Var.setTranslationY(dn0Var.e * pl.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        le2 le2Var = this.P2;
        za5 za5Var = this.T2;
        if (le2Var == null) {
            if (ne2.W(this.O2)) {
                za5Var.b(ag6.M0(2131743055, null), z);
                return;
            } else {
                za5Var.b(ag6.M0(2131742934, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(le2Var.b.title);
        gc5 gc5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(gc5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                gc5 gc5Var2 = this.D1;
                if (z) {
                    gc5Var2.R(chat2.title, true, 180L, null);
                    gc5Var.getTitleTextView().setOnClickListener(new y95(this, (byte) 8));
                } else {
                    gc5Var2.setTitle(chat2.title);
                }
                if (!ne2.W(this.O2)) {
                    za5Var.b(ag6.M0(2131742899, null), z);
                } else if (d1()) {
                    za5Var.b(this.O2.title, z);
                } else {
                    za5Var.b(ag6.M0(2131743040, null), z);
                }
            } else if (this.O2 == null) {
                gc5Var.setTitle(ag6.M0(2131751780, null));
                za5Var.b(ag6.M0(2131751780, null), z);
            }
        } else if (!this.P2.b.title.equals(gc5Var.getTitle())) {
            le2 le2Var2 = this.P2;
            gc5 gc5Var3 = this.D1;
            if (z) {
                gc5Var3.R(le2Var2.b.title, true, 180L, null);
                gc5Var.getTitleTextView().setOnClickListener(new y95(this, (byte) 7));
            } else {
                gc5Var3.setTitle(le2Var2.b.title);
            }
            za5Var.b(this.P2.b.title, z);
        }
        gta titleTextView = gc5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                za5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                za5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new kd5(titleTextView));
            TextView textView = za5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new kd5(textView), (Drawable) null);
            TextView nextTextView = za5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new kd5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        cbd cbdVar = this.s3;
        float T1 = pl.T1(r5 ? (1.0f - this.n5.e) * pl.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * pl.M(94.0f)) - (pl.M(104.0f) * this.P3.c)) - pl.M(91.0f), -((cbdVar.d() - this.b.getPaddingBottom()) + f + (pl.M(68.0f) * this.l5.e) + pl.M(10.0f)), cbdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + T1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pl.M(250.0f));
        gd6 gd6Var = this.g3;
        if (gd6Var != null) {
            i = gd6Var.getContentHeight();
            gd6Var.setTranslationY(T1);
        } else {
            i = 0;
        }
        float f2 = i;
        he5 he5Var = this.R1;
        he5Var.setTranslationY(T1 - f2);
        he5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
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
        ne5 ne5Var = this.K4;
        if (ne5Var != null) {
            ne5Var.a.setRoundCorners(pl.M(8.0f));
            ne5 ne5Var2 = this.K4;
            ne5Var2.h = false;
            ne5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        cg5 cg5Var = this.I4;
        if (cg5Var != null && !this.M4 && cg5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        cg5 cg5Var2 = this.I4;
        if (cg5Var2 != null) {
            cg5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        sd5 sd5Var = this.L4;
        if (sd5Var != null) {
            sd5Var.getAvatarImageView().setAlpha(1.0f);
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
            int i2 = lvb.Bh;
            iArr[0] = lvb.w0(null, i2, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.Ch, false), lvb.w0(null, lvb.qh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = lvb.w0(null, lvb.Ah, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.ph, false), lvb.w0(null, lvb.qh, false));
            iArr[2] = lvb.w0(null, lvb.oh, false);
        } else if (i == 1) {
            iArr[0] = lvb.w0(null, lvb.xh, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.sh, false), lvb.w0(null, lvb.th, false));
            iArr[2] = lvb.w0(null, lvb.rh, false);
        } else if (c1(i)) {
            iArr[0] = lvb.w0(null, lvb.bi, false);
            iArr[1] = lvb.w0(null, lvb.ci, false);
            iArr[2] = lvb.w0(null, lvb.di, false);
        } else {
            int i3 = lvb.Bh;
            iArr[0] = lvb.w0(null, i3, false);
            iArr[1] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.Dh, false), lvb.w0(null, lvb.Eh, false));
            iArr[2] = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = mo2.f(0.5f, lvb.w0(null, lvb.Zh, false), lvb.w0(null, lvb.bi, false));
        } else if (i == 1) {
            iArr[3] = mo2.f(0.75f, lvb.w0(null, lvb.sh, false), mo2.f(0.5f, lvb.w0(null, lvb.wh, false), lvb.w0(null, lvb.yh, false)));
        } else {
            iArr[3] = mo2.f(0.5f, lvb.w0(null, lvb.Ah, false), lvb.w0(null, lvb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(me2 me2Var) {
        me2 me2Var2;
        if (me2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            ib5 ib5Var = this.P3;
            if (ib5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            vc5 vc5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    vc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (me2Var == null) {
                    if (vc5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = vc5Var.getViewTreeObserver();
                        kc5 kc5Var = new kc5(this, b);
                        this.e4 = kc5Var;
                        viewTreeObserver.addOnPreDrawListener(kc5Var);
                        return;
                    }
                    vc5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = vc5Var.getViewTreeObserver();
                    kc5 kc5Var2 = new kc5(this, objArr == true ? 1 : 0);
                    this.e4 = kc5Var2;
                    viewTreeObserver2.addOnPreDrawListener(kc5Var2);
                    return;
                }
                eb5 eb5Var = this.a4;
                if (eb5Var.getVisibility() == 0) {
                    ib5Var.h(me2Var);
                    pl.X3(eb5Var);
                    return;
                }
                eb5Var.setVisibility(0);
                td5 td5Var = this.d4;
                td5Var.G(eb5Var, false);
                this.h2 = true;
                if (!ib5Var.b) {
                    ArrayList arrayList = td5Var.e;
                    g96 g96Var = (g96) eb5Var.getLayoutManager();
                    if (g96Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((me2) arrayList.get(i)).equals(me2Var)) {
                                g96Var.g1(i, pl.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = vc5Var.getViewTreeObserver();
                z zVar = new z(this, me2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                vc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            vf5 vf5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (me2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    ne5 ne5Var = (ne5) arrayList4.get(i2);
                    ud5 ud5Var = ne5Var.c;
                    if (ud5Var != null) {
                        ud5Var.setRenderer(null);
                        sd5 sd5Var = ne5Var.d;
                        if (sd5Var != null) {
                            sd5Var.setRenderer(null);
                        }
                        ud5 ud5Var2 = ne5Var.e;
                        if (ud5Var2 != null) {
                            ud5Var2.setRenderer(null);
                        }
                        arrayList2.add(ne5Var.x);
                        ne5Var.b(false);
                        ne5Var.animate().alpha(0.0f).setListener(new fc5(this, ne5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                vf5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ne5 ne5Var2 = (ne5) arrayList4.get(i3);
                    if (ne5Var2.e != null && ((me2Var2 = ne5Var2.x) == null || !me2Var2.equals(me2Var))) {
                        arrayList2.add(ne5Var2.x);
                        ne5Var2.b(false);
                        sd5 sd5Var2 = ne5Var2.d;
                        if (sd5Var2 != null) {
                            sd5Var2.setRenderer(null);
                        }
                        ud5 ud5Var3 = ne5Var2.c;
                        if (ud5Var3 != null) {
                            ud5Var3.setRenderer(null);
                        }
                        ne5Var2.animate().alpha(0.0f).setListener(new fc5(this, ne5Var2, b));
                    }
                }
                this.B4 = true;
                vf5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    pl.e3(new vh4(this, arrayList2, (byte) 22));
                }
            }
            boolean z2 = !ib5Var.b;
            ViewTreeObserver viewTreeObserver4 = vc5Var.getViewTreeObserver();
            hq1 hq1Var = new hq1(this, me2Var, z2);
            this.e4 = hq1Var;
            viewTreeObserver4.addOnPreDrawListener(hq1Var);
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
        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !ne2.t0(M0)) {
            TLRPC.ChatFull N0 = kh7.s1(i2).N0(U0());
            String K = ne2.K(this.O2, false);
            String p = !TextUtils.isEmpty(K) ? wx6.p(kh7.s1(i2).P2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(p)) {
                j1(null, p, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = kh7.l1(this.O2);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new wj1((Object) this, (Object) N0, z, (byte) 4));
            return;
        }
        if (this.P2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                le2 le2Var = this.P2;
                exportgroupcallinvite.call = le2Var.h(le2Var.a);
                exportgroupcallinvite.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ha5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            ib5 ib5Var = this.P3;
            if (ib5Var.b) {
                return ib5Var.getUndoView();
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
        le2 le2Var = this.P2;
        if (le2Var == null) {
            le2 le2Var2 = sharedInstance.groupCall;
            this.P2 = le2Var2;
            this.d4.c = le2Var2;
            this.P3.setGroupCall(le2Var2);
            le2Var = this.P2;
            this.c4.c = le2Var;
        }
        byte b = 0;
        he5 he5Var = this.R1;
        if (he5Var != null) {
            he5Var.H0(this.j1.a, le2Var.h(false));
        }
        this.D1.setTitleRightMargin(pl.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        uc5 uc5Var = this.K1;
        if (uc5Var == null || uc5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, lvb.w0(null, lvb.uh, false), 0.3f, false, ag6.M0(2131742957, null), false, true);
        F1(true);
        this.n3.setText(ag6.M0(ne2.W(this.O2) ? 2131743074 : 2131742973, null));
        vc5 vc5Var = this.F1;
        vc5Var.setVisibility(0);
        s7 s7Var = this.Y2;
        s7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vc5Var, (Property<vc5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vc5Var, (Property<vc5, Float>) View.TRANSLATION_Y, pl.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(uc5Var, (Property<uc5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(uc5Var, (Property<uc5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(uc5Var, (Property<uc5, Float>) property, 0.0f);
        gta gtaVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property, 0.0f);
        gta gtaVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(gtaVar2, (Property<gta, Float>) property2, 0.0f), ObjectAnimator.ofFloat(gtaVar2, (Property<gta, Float>) property3, 0.0f), ObjectAnimator.ofFloat(gtaVar2, (Property<gta, Float>) property, 0.0f), ObjectAnimator.ofFloat(s7Var, (Property<s7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(s7Var, (Property<s7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(s7Var, (Property<s7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(j63.g);
        animatorSet.addListener(new lc5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = kh7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                qd[] qdVarArr = {new qd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                le2 le2Var = this.P2;
                invitetogroupcall.call = le2Var.h(le2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new ma5(this, j, qdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    pl.f3(new na5(this, qdVarArr, sendRequest, b), 500L);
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
        le2 le2Var = this.P2;
        return le2Var != null && le2Var.b.rtmp_stream;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        me2 me2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = rt7.x2;
        vc5 vc5Var = this.F1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            le2 le2Var = this.P2;
            if (le2Var == null || le2Var.b.id != l.longValue()) {
                return;
            }
            le2 le2Var2 = this.P2;
            if (le2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                dismiss();
                return;
            }
            long j = this.i2;
            byte b4 = 3;
            k5 k5Var = this.j1;
            if (j == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !le2Var2.k())) {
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
                    ef4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                pl.f3(new aa5(this, b4), 3000L);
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
            int childCount = vc5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = vc5Var.getChildAt(i5);
                if (childAt instanceof cg5) {
                    ((cg5) childAt).a(true, false);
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
                        ArrayList arrayList = kh7.s1(k5Var.a).y;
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
                    if (uh3.D(longValue)) {
                        TLRPC.User X1 = kh7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || bjc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = kh7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                    if (M0 != null) {
                        if (this.P2.b.participants_count < 250 || !ne2.r0(M0) || M0.verified || i4 != 0) {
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
        if (i == rt7.z2) {
            ib5 ib5Var = this.P3;
            if (ib5Var.b && this.P2 != null) {
                boolean c = ib5Var.c();
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && ib5Var.b && (me2Var = ib5Var.e) != null && le2Var3.d.f(e97.C1(me2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    me2 me2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        me2 me2Var3 = (me2) arrayList2.get(i4);
                        if (this.P2.P.g(e97.C1(me2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = me2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && ib5Var.d != e97.C1(groupCallParticipant3.peer)) {
                                me2Var2 = me2Var3;
                            }
                        }
                        i4++;
                    }
                    if (me2Var2 != null) {
                        Q0(me2Var2);
                    }
                }
            }
            ib5Var.setVisibleParticipant(true);
            H1();
            return;
        }
        if (i == rt7.S4) {
            r1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == rt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = rj.K(getContext(), ag6.M0(2131742899, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? ne2.W(this.O2) ? ag6.M0(2131743045, null) : ag6.M0(2131742912, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? ne2.W(this.O2) ? ag6.M0(2131743071, null) : ag6.M0(2131742963, null) : a10.k(new StringBuilder(ag6.M0(2131751062, null)), "\n", str));
                K.i(new ga5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == rt7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == rt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = e97.C1(this.q2);
            le2 le2Var4 = this.P2;
            if (le2Var4 == null || chatFull.id != (-C1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var4.d.f(C1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            pl.X3(vc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof b8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((b8) childAt2).j(ag6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743099 : 2131743009, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == rt7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == rt7.C2) {
            int childCount2 = vc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                ue9 H = vc5Var.H(vc5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof cg5) {
                        cg5 cg5Var = (cg5) view;
                        if (cg5Var.getParticipant() != null) {
                            cg5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == rt7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = e97.C1(this.q2);
            if (this.P2 == null || C12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            pl.X3(vc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof b8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((b8) childAt3).j(ag6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743100 : 2131743010, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == rt7.l0) {
            y0(true);
            pl.X3(vc5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = kh7.u5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            pl.X3(vc5Var);
            return;
        }
        if (i == rt7.A2) {
            ec5 ec5Var = this.p2;
            if (ec5Var != null) {
                ec5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == rt7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            bd5 bd5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            bd5Var.b(strArr);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        vh5 vh5Var = this.u3;
        if (vh5Var != null) {
            vh5Var.dismiss();
        }
        this.h2 = true;
        rt7.e().k(rt7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        rt7.f(i).n(this, rt7.O0);
        rt7.f(i2).n(this, rt7.x2);
        rt7.f(i2).n(this, rt7.V);
        rt7.f(i2).n(this, rt7.w1);
        rt7.f(i2).n(this, rt7.C2);
        rt7.f(i2).n(this, rt7.G0);
        rt7.f(i2).n(this, rt7.l0);
        rt7.f(i2).n(this, 2);
        rt7.f(i2).n(this, rt7.A2);
        rt7.f(i2).n(this, rt7.z2);
        rt7.f(i2).n(this, rt7.V3);
        rt7.e().n(this, rt7.S4);
        rt7.e().n(this, rt7.E2);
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

    public final void e1(LaunchActivity launchActivity, le2 le2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ke2 ke2Var;
        if (view instanceof ud5) {
            Q0(((ud5) view).getParticipant());
            return;
        }
        if (view instanceof cg5) {
            v1((cg5) view);
            return;
        }
        boolean z2 = view instanceof vd5;
        final byte b = 0;
        final byte b2 = 1;
        id5 id5Var = this.E1;
        if (!z2) {
            if (i != id5Var.x) {
                if (i != id5Var.y) {
                    if (i == id5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                le2 le2Var2 = this.P2;
                if (le2Var2 == null || le2Var2.b == null) {
                    return;
                }
                ijc ijcVar = new ijc(launchActivity, this.a, new v73());
                le2 le2Var3 = this.P2;
                ijcVar.o2.addAll(le2Var3 != null ? (Collection) Collection.-EL.stream(le2Var3.e).map(new x00((byte) 8)).collect(Collectors.toSet()) : null);
                ijcVar.a1(false, true);
                ijcVar.n2 = new aa5(this, (byte) 9);
                ijcVar.a1(false, true);
                ijcVar.p2 = new gg2((Object) this, (Object) le2Var, (byte) 25);
                ijcVar.show();
                return;
            }
            if (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = kh7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                le2 le2Var4 = this.P2;
                vh5 vh5Var = new vh5(context, i2, chat2, N0, le2Var4.d, le2Var4.n);
                this.u3 = vh5Var;
                vh5Var.setOnDismissListener(new ga5(this, (byte) 3));
                vh5 vh5Var2 = this.u3;
                vh5Var2.W1 = new ra5(this);
                vh5Var2.show();
                return;
            }
            return;
        }
        vd5 vd5Var = (vd5) view;
        if (vd5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", vd5Var.getUser().id);
                if (vd5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - id5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - id5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - id5Var.f;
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
                    if (!z || (ke2Var = (ke2) this.P2.k.get(l)) == null) {
                    }
                    ny5 I = ny5.I(this.c, this.H0, vd5Var);
                    I.l(R.drawable.msg_endcall, ag6.M0(2131749206, null), new Runnable(this) { // from class: ka5
                        public final /* synthetic */ nd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ke2 ke2Var2 = ke2Var;
                            final nd5 nd5Var = this.b;
                            final byte b5 = 1;
                            nd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: la5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            nd5 nd5Var2 = nd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    le2 le2Var5 = nd5Var.P2;
                                    if (le2Var5 != null) {
                                        ke2Var2.b = false;
                                        le2Var5.k.put(l2, ke2Var2);
                                        nd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: la5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            nd5 nd5Var2 = nd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                    kh7.s1(nd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    le2 le2Var6 = nd5Var.P2;
                                    if (le2Var6 != null) {
                                        le2Var6.j.remove(l2);
                                        nd5Var.P2.n.remove(l2);
                                        nd5Var.P2.k.remove(l2);
                                        nd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ke2Var.a());
                    I.b(R.drawable.msg_remove, ag6.M0(2131749217, null), new Runnable(this) { // from class: ka5
                        public final /* synthetic */ nd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ke2 ke2Var2 = ke2Var;
                            final nd5 nd5Var = this.b;
                            final byte b5 = 1;
                            nd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: la5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            nd5 nd5Var2 = nd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    le2 le2Var5 = nd5Var.P2;
                                    if (le2Var5 != null) {
                                        ke2Var2.b = false;
                                        le2Var5.k.put(l2, ke2Var2);
                                        nd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(nd5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: la5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            nd5 nd5Var2 = nd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        nd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        kh7.s1(nd5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                    kh7.s1(nd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    le2 le2Var6 = nd5Var.P2;
                                    if (le2Var6 != null) {
                                        le2Var6.j.remove(l2);
                                        nd5Var.P2.n.remove(l2);
                                        nd5Var.P2.k.remove(l2);
                                        nd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(lvb.c0(pl.M(8.0f), pl.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - id5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - id5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // ly0
    public final boolean f0() {
        p5 = true;
        rt7.e().k(rt7.G2, new Object[0]);
        ue5.k(getContext());
        return false;
    }

    public final void f1(ly0 ly0Var, qd qdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof bw1) {
            boolean ea = ((bw1) eVar).ea();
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
            ((ne5) arrayList.get(i)).j(false);
        }
        tc5 tc5Var = this.A1;
        u3d u3dVar = tc5Var.w;
        if (u3dVar != null) {
            u3dVar.b(false);
        }
        tc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        eb5 eb5Var = this.a4;
        if (eb5Var.getVisibility() == 0) {
            this.d4.G(eb5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ne5) arrayList.get(i)).j(true);
        }
        tc5 tc5Var = this.A1;
        u3d u3dVar = tc5Var.w;
        if (u3dVar != null) {
            u3dVar.b(true);
        }
        tc5Var.G = false;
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
            if (eVar instanceof bw1) {
                z3 = ((bw1) eVar).ea();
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
                    str5 = ne2.W(this.O2) ? ag6.a0("VoipChannelInviteText", null, 2131743073, str4) : ag6.a0("VoipGroupInviteText", null, 2131742965, str4);
                }
                nc5 nc5Var = new nc5(this, getContext(), str5, str3, str4, str3);
                this.g2 = nc5Var;
                nc5Var.j2 = new or3(this);
                nc5Var.setOnDismissListener(new ga5(this, (byte) 2));
                pl.f3(new aa5(this, (byte) 7), !z3 ? 200L : 0L);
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
        nc5 nc5Var2 = new nc5(this, getContext(), str5, str3, str4, str3);
        this.g2 = nc5Var2;
        nc5Var2.j2 = new or3(this);
        nc5Var2.setOnDismissListener(new ga5(this, (byte) 2));
        pl.f3(new aa5(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        le2 le2Var = this.P2;
        if (le2Var == null || le2Var.b == null) {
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
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new do0((Object) this, (Object) qdVar, (Object) exportgroupcallinvite, (byte) 29));
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(lvb.w0(null, lvb.Fh, false));
            }
            s7 s7Var = this.X2;
            if (s7Var != null) {
                int i = lvb.Yg;
                s7Var.O(lvb.w0(null, i, false), false);
                s7Var.O(lvb.w0(null, i, false), true);
                s7Var.setPopupItemsSelectorColor(lvb.w0(null, lvb.Vg, false));
            }
            int w0 = lvb.w0(null, lvb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, lvb.w0(null, lvb.mh, false));
            u1(this.a3, w0);
            u1(this.b3, w0);
            u1(this.i3, w0);
            u1(this.j3, w0);
            u1(this.k3, w0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], hvb, java.lang.String, nd] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [hvb, java.lang.String] */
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
            TLObject X1 = j > 0 ? kh7.s1(k5Var.a).X1(Long.valueOf(j)) : kh7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                int i5 = lvb.gh;
                qd qdVar = alertDialog$Builder.a;
                qdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = lvb.Yg;
                jwb.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((ag6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.s(pl.M(12.0f));
                bf0 bf0Var = new bf0(getContext());
                bf0Var.setRoundRadius(pl.M(20.0f));
                frameLayout2.addView(bf0Var, j0f.d(40, 40.0f, (ag6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                pc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    bf0Var.g(user, pc0Var);
                    str = bjc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                tg4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((ag6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(ag6.M0(2131742995, null));
                    io9.q(null, null, 2131742996, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(ag6.M0(2131743014, null));
                    io9.q(null, null, 2131743015, new Object[]{str}, textView2);
                } else {
                    textView3.setText(ag6.M0(2131742938, null));
                    if (ne2.W(this.O2)) {
                        io9.q(null, null, 2131743057, new Object[]{str, str5}, textView2);
                    } else {
                        io9.q(null, null, 2131742939, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = ag6.a0;
                frameLayout2.addView(textView3, j0f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, j0f.d(-2, -2.0f, (ag6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(ag6.M0(2131742904, null), new y54(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(ag6.M0(2131742997, null), new ot0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(ag6.M0(2131752562, r12), r12);
                qdVar.j(lvb.w0(r12, lvb.lh, false));
                qdVar.show();
                if (i != 2 || (textView = (TextView) qdVar.c(-1)) == null) {
                    return;
                }
                jwb.X(textView, lvb.mh, r12);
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
                this.X1.t0(new bw1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.X1.N0(this.a);
                e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                if ((eVar instanceof bw1) && ((bw1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.X1.t0(new bw1(bundle2));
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
                bs5 bs5Var = this.W3;
                if (bs5Var == null || !bs5Var.g()) {
                    TLRPC.User f = nic.h(k5Var.a).f();
                    bs5 bs5Var2 = new bs5(0, true, true);
                    this.W3 = bs5Var2;
                    bs5Var2.I = true;
                    bs5Var2.S = true;
                    bs5Var2.H = true;
                    bs5Var2.K = true;
                    bs5Var2.T = true;
                    bs5Var2.a = this.X1.N().getLastFragment();
                    bs5 bs5Var3 = this.W3;
                    yc5 yc5Var = new yc5(this, j);
                    this.X3 = yc5Var;
                    bs5Var3.b = yc5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    bs5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new aa5(this, b2), new h5(b), 0);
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
                String M0 = j > 0 ? ag6.M0(2131743361, null) : ag6.M0(2131751416, null);
                final qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M0;
                qdVar2.U = ag6.M0(j > 0 ? 2131742989 : 2131751419, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (kh7.s1(i7).N0(j2) == null) {
                        kh7.s1(i7).e3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = lvb.Yg;
                jwb.X(editText2, i8, null);
                editText2.setHint(j > 0 ? ag6.M0(2131743361, null) : ag6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(lvb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : rt7.d4;
                ei eiVar = new ei(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = eiVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(lvb.w0(null, lvb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, j0f.d(20, 20.0f, ag6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(ag6.a0 ? pl.M(24.0f) : 0, pl.M(8.0f), ag6.a0 ? 0 : pl.M(24.0f), pl.M(8.0f));
                editText2.addTextChangedListener(new fi(i9, numberTextView));
                pl.V3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final tf tfVar = new tf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(ag6.M0(2131745618, null), tfVar);
                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                qdVar2.O = new ef(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, j0f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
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
                qdVar2.j(lvb.w0(null, lvb.lh, false));
                qdVar2.show();
                qdVar2.o(lvb.w0(null, i8, false));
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
                sharedInstance.setParticipantVolume(groupCallParticipant, ne2.H(groupCallParticipant));
                X0().k(0L, i == i2 ? 31 : 36, X1, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = rj.a;
            if (uh3.D(j)) {
                TLRPC.User X12 = kh7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = kh7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743008;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743007;
            }
            String M02 = ag6.M0(i3, r15);
            qd qdVar3 = alertDialog$Builder3.a;
            qdVar3.S = M02;
            LinearLayout i11 = io9.i(context2, 1);
            EditText editText3 = new EditText(context2);
            int i12 = lvb.Yg;
            jwb.X(editText3, i12, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(ag6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743006;
            }
            editText3.setHint(ag6.M0(i4, str4));
            editText3.setBackground(lvb.T(context2));
            editText3.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                jwb.X(editText, i12, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(ag6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(ag6.M0(2131748775, null));
                editText.setBackground(lvb.T(context2));
                editText.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            } else {
                editText = null;
            }
            pl.G3(editText3);
            i11.addView(editText3, j0f.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                i11.addView(editText, j0f.t(-1, -2, 0, 23, 12, 23, 21));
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
            alertDialog$Builder3.j(ag6.M0(2131745618, null), ofVar);
            alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
            byte b3 = 0;
            qdVar3.O = new pf(editText3, editText4, b3);
            qdVar3.j(lvb.w0(null, lvb.lh, false));
            qdVar3.show();
            qdVar3.o(lvb.w0(null, i12, false));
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
    public final void n1(boolean z, cg5 cg5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        ne5 ne5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        ne5 ne5Var2;
        ne5 ne5Var3;
        float paddingLeft = this.b.getPaddingLeft() + pl.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + pl.M(14.0f);
        boolean z3 = this.M4;
        kb5 kb5Var = this.h1;
        vc5 vc5Var = this.F1;
        if (z3) {
            f2 = (vc5Var.getX() + (cg5Var.getX() + cg5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (vc5Var.getY() + (cg5Var.getY() + cg5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = cg5Var.getAvatarImageView().getMeasuredHeight() / vc5Var.getMeasuredWidth();
            i = (int) ((cg5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (kb5Var.E0.k(kb5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            ud5 ud5Var = this.J4;
            ib5 ib5Var = this.P3;
            if (ud5Var == null || !z2) {
                sd5 sd5Var = this.L4;
                if (sd5Var != null) {
                    ne5 ne5Var4 = this.K4;
                    eb5 eb5Var = this.a4;
                    if (ne5Var4 == null) {
                        float x = (ib5Var.getX() + (eb5Var.getX() + (this.L4.getX() + sd5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (ib5Var.getY() + (eb5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / vc5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (ne5Var = this.K4) != null) {
                            ne5Var.invalidate();
                            ib5Var.invalidate();
                            ne5 ne5Var5 = this.K4;
                            ne5Var5.h = false;
                            ne5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (ib5Var.getX() + (eb5Var.getX() + sd5Var.getX())) - paddingLeft;
                        f = (ib5Var.getY() + (eb5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    ne5Var.invalidate();
                    ib5Var.invalidate();
                    ne5 ne5Var52 = this.K4;
                    ne5Var52.h = false;
                    ne5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (vc5Var.getX() + ud5Var.getX()) - paddingLeft;
                f = ((vc5Var.getY() + this.J4.getY()) + pl.M(2.0f)) - paddingTop;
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
        jb5 jb5Var = this.p4;
        if (z) {
            mb5 mb5Var = this.o4;
            mb5Var.setScaleX(f7);
            mb5Var.setScaleY(f7);
            mb5Var.setTranslationX(f2);
            mb5Var.setTranslationY(f6);
            jb5Var.setAlpha(0.0f);
        }
        kb5Var.N(i2, i2);
        if (this.V3) {
            ob5 ob5Var = this.Q3;
            if (z) {
                ob5Var.setAlpha(0.0f);
            }
            xq8.s(ob5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        xq8.s(jb5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (ne5Var3 = this.K4) != null) {
            ne5Var3.h = false;
            ne5Var3.j(true);
            if (kb5Var.E0.k(kb5Var.getCurrentItem()) != 0) {
                je5 je5Var = this.K4.a;
                je5Var.F = false;
                c = 0;
                je5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: da5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nd5 nd5Var = nd5.this;
                        nd5Var.S3 = floatValue;
                        nd5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        mb5 mb5Var2 = nd5Var.o4;
                        mb5Var2.setScaleX(f8);
                        mb5Var2.setScaleY(f8);
                        mb5Var2.setTranslationX((1.0f - nd5Var.S3) * f2);
                        mb5Var2.setTranslationY((1.0f - nd5Var.S3) * f6);
                        if (!nd5Var.V3) {
                            nd5Var.H4.setAlpha((int) (nd5Var.S3 * 100.0f));
                        }
                        ne5 ne5Var6 = nd5Var.K4;
                        if (ne5Var6 != null) {
                            ne5Var6.a.setRoundCorners((1.0f - nd5Var.S3) * pl.M(8.0f));
                        }
                        mb5Var2.invalidate();
                        nd5Var.b.invalidate();
                        kb5 kb5Var2 = nd5Var.h1;
                        int i3 = (int) ((1.0f - nd5Var.S3) * i2);
                        kb5Var2.N(i3, i3);
                    }
                });
                this.O4 = rt7.f(this.j1.a).p(new int[]{rt7.d0, rt7.a2, rt7.C}, this.O4, true);
                ne5Var2 = this.J4 != null ? this.K4 : null;
                if (ne5Var2 != null) {
                    ne5Var2.f = true;
                }
                ofFloat.addListener(new dx((Object) this, (Object) ne5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    je5 je5Var2 = this.K4.a;
                    if (je5Var2.F) {
                        je5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: da5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5 nd5Var = nd5.this;
                nd5Var.S3 = floatValue;
                nd5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                mb5 mb5Var2 = nd5Var.o4;
                mb5Var2.setScaleX(f8);
                mb5Var2.setScaleY(f8);
                mb5Var2.setTranslationX((1.0f - nd5Var.S3) * f2);
                mb5Var2.setTranslationY((1.0f - nd5Var.S3) * f6);
                if (!nd5Var.V3) {
                    nd5Var.H4.setAlpha((int) (nd5Var.S3 * 100.0f));
                }
                ne5 ne5Var6 = nd5Var.K4;
                if (ne5Var6 != null) {
                    ne5Var6.a.setRoundCorners((1.0f - nd5Var.S3) * pl.M(8.0f));
                }
                mb5Var2.invalidate();
                nd5Var.b.invalidate();
                kb5 kb5Var2 = nd5Var.h1;
                int i3 = (int) ((1.0f - nd5Var.S3) * i2);
                kb5Var2.N(i3, i3);
            }
        });
        this.O4 = rt7.f(this.j1.a).p(new int[]{rt7.d0, rt7.a2, rt7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (ne5Var2 != null) {
        }
        ofFloat.addListener(new dx((Object) this, (Object) ne5Var2, z, (byte) 4));
        if (this.M4) {
        }
        ofFloat.setInterpolator(j63.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        this.w1.setText("");
        le2 le2Var = this.P2;
        if (le2Var == null || le2Var.b == null || (h = le2Var.h(le2Var.a)) == null) {
            return;
        }
        le2 le2Var2 = this.P2;
        long j = le2Var2.b.id;
        TLRPC.Peer peer = le2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? uh3.n(peer) : nic.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        vc5 vc5Var = this.F1;
        if (vc5Var.getVisibility() == 0) {
            pl.X3(vc5Var);
        }
        eb5 eb5Var = this.a4;
        if (eb5Var.getVisibility() == 0) {
            pl.X3(eb5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ne5) arrayList.get(i)).j(true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        ec5 ec5Var = this.p2;
        if (ec5Var != null) {
            ec5Var.a(false, false);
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
            ((ne5) arrayList.get(i)).j(true);
        }
        ec5 ec5Var = this.p2;
        if (ec5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        ec5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        ib5 ib5Var = this.P3;
        float max = Math.max(f, ib5Var == null ? 0.0f : ib5Var.c);
        int i = lvb.ah;
        int w0 = lvb.w0(null, i, false);
        int i2 = lvb.Xg;
        int S0 = pl.S0(f, 1.0f, w0, lvb.w0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = pl.S0(max, 1.0f, lvb.w0(null, i, false), lvb.w0(null, i2, false));
        int S02 = pl.S0(f, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, lvb.kh, false));
        bd5 bd5Var = this.e2;
        if (bd5Var != null) {
            bd5Var.j = S02;
            tb tbVar = bd5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        vc5 vc5Var = this.F1;
        vc5Var.setGlowColor(S02);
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
        int S03 = pl.S0(f, 1.0f, lvb.w0(null, lvb.uh, false), lvb.w0(null, lvb.vh, false));
        this.p1.a(S03, S03);
        int S04 = pl.S0(f, 1.0f, lvb.w0(null, lvb.ch, false), lvb.w0(null, lvb.fh, false));
        int S05 = pl.S0(f, 1.0f, lvb.w0(null, lvb.dh, false), lvb.w0(null, lvb.ih, false));
        int v0 = lvb.v0(lvb.Fi, this.H0);
        int childCount = vc5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = vc5Var.getChildAt(i4);
            if (childAt instanceof wf5) {
                wf5 wf5Var = (wf5) childAt;
                if (b1()) {
                    wf5Var.a(v0, v0);
                } else {
                    wf5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof cg5;
                gc5 gc5Var = this.D1;
                if (z) {
                    ((cg5) childAt).f(gc5Var.getTag() != null ? lvb.ih : lvb.dh, S05);
                } else if (childAt instanceof vd5) {
                    ((vd5) childAt).a(gc5Var.getTag() != null ? lvb.ih : lvb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        vc5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        le2 le2Var = this.P2;
        togglegroupcallsettings.call = le2Var.h(le2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(vq3Var, b), new ja5(this, b));
    }

    public final void r1(float f) {
        vc5 vc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ue9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        le2 le2Var = this.P2;
        if (le2Var == null || (vc5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(e97.C1(this.q2))) == null) {
            return;
        }
        ib5 ib5Var = this.P3;
        if (ib5Var.b) {
            int i = 0;
            while (true) {
                eb5 eb5Var = this.a4;
                if (i >= eb5Var.getChildCount()) {
                    break;
                }
                sd5 sd5Var = (sd5) eb5Var.getChildAt(i);
                if (e97.C1(sd5Var.getParticipant().peer) == e97.C1(groupCallParticipant.peer)) {
                    sd5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = vc5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof cg5) {
                    ((cg5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        ib5Var.i(groupCallParticipant, f * 15.0f);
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
        ib5 ib5Var = this.P3;
        cb5 cb5Var = this.U2;
        za5 za5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - pl.M(14.0f))));
            i = (int) (pl.M(pl.Q1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float g = cq1.g(min, 0.1f, 1.2f, 1.0f);
            za5Var.setScaleX(Math.max(0.9f, g));
            za5Var.setScaleY(Math.max(0.9f, g));
            float f3 = 1.0f - (min * 1.2f);
            za5Var.setAlpha((1.0f - ib5Var.c) * Math.max(0.0f, f3));
            cb5Var.setScaleX(Math.max(0.9f, g));
            cb5Var.setScaleY(Math.max(0.9f, g));
            cb5Var.setAlpha((1.0f - ib5Var.c) * Math.max(0.0f, f3));
        } else {
            za5Var.setScaleX(1.0f);
            za5Var.setScaleY(1.0f);
            za5Var.setAlpha(1.0f - ib5Var.c);
            cb5Var.setScaleX(1.0f);
            cb5Var.setScaleY(1.0f);
            cb5Var.setAlpha(1.0f - ib5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        bc5 bc5Var = this.G1;
        if (bc5Var != null) {
            bc5Var.setTranslationY(Math.max(pl.M(4.0f), (f - pl.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (ne2.w(2, r35.O2) != false) goto L183;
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
        cg5 cg5Var;
        ld5 ld5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        lr5 m;
        lr5 m2;
        boolean z2;
        yc5 yc5Var;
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
            qc5 qc5Var = this.Q4;
            if (qc5Var != null) {
                qc5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof ud5) {
                ud5 ud5Var = (ud5) view;
                if (ud5Var.getParticipant() != this.P2.z) {
                    cg5Var = new cg5(ud5Var.getContext());
                    cg5Var.e(this.j1, ud5Var.getParticipant().a, this.P2, e97.C1(this.q2), null, false);
                    cm cmVar = cg5Var.s;
                    if (cmVar != null) {
                        cmVar.f();
                    }
                    this.M4 = false;
                    this.J4 = ud5Var;
                    this.K4 = ud5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(cg5Var, j0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (cg5Var != null) {
                        boolean z4 = (q5 || r5 || pl.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = cg5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new qq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ba5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            pc5 pc5Var = new pc5(getContext(), linearLayout, linearLayout2);
                            pc5Var.setMinimumWidth(pl.M(240.0f));
                            pc5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = pl.S0(this.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, lvb.kh, false));
                            if (linearLayout2 == null || cg5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                ld5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                pc5Var.addView(linearLayout2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                ld5Var = new ld5(this, getContext(), participant);
                                linearLayout2.addView(ld5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(pl.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            pc5Var.addView(linearLayout, j0f.k(0.0f, ld5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            gd gdVar = new gd(getContext(), pc5Var);
                            gdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(gdVar, j0f.c(-2.0f, -2));
                            long C1 = e97.C1(participant.peer);
                            ld5 ld5Var2 = ld5Var;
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
                            } else if (ne2.T(this.O2)) {
                                kh7 s1 = kh7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                lm6 lm6Var = (lm6) s1.s1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = lm6Var == null ? null : (TLRPC.ChannelParticipant) lm6Var.f(j2);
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
                                TLRPC.ChatFull N0 = kh7.s1(k5Var.a).N0(U0());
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
                            if (cg5Var.c()) {
                                if (b1() && cg5Var.L) {
                                    str = null;
                                    a10.s(null, 2131742987, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(ag6.M0(cg5Var.b.getImageReceiver().E() ? 2131743098 : 2131742835, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (C1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743100;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743010;
                                    }
                                    arrayList.add(ag6.M0(i4, str3));
                                } else {
                                    arrayList.add(ag6.M0(TextUtils.isEmpty(str4) ? 2131743099 : 2131743009, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (C1 > 0) {
                                    i3 = 2131743008;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743007;
                                }
                                arrayList.add(ag6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        a10.t(null, 2131742911, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    a10.t(null, 2131742952, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(ag6.M0(2131742993, null));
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
                                    if (j3 != 0 && !ne2.m0(this.a, j3)) {
                                        a10.s(null, 2131742946, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            le2 le2Var = this.P2;
                                            if (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator) {
                                                a10.s(null, 2131742904, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                a10.s(null, 2131742944, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    a10.t(null, 2131742911, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    a10.t(null, 2131742951, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !ne2.m0(this.a, j4)) {
                                        a10.t(null, 2131742946, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                a10.t(null, 2131742945, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                b8 b8Var = new b8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = lvb.Yg;
                                    z3 = false;
                                    r52 = 0;
                                    b8Var.d(lvb.w0(null, i8, false), lvb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = lvb.mh;
                                    b8Var.d(lvb.w0(null, i9, false), lvb.w0(null, i9, false));
                                }
                                b8Var.setSelectorColor(lvb.w0(r52, lvb.Vg, z3));
                                b8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(b8Var);
                                b8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                b8Var.setOnClickListener(new rf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            gdVar.addView(pc5Var, j0f.x(-2, -2, 51));
                            vc5 vc5Var = this.F1;
                            vc5Var.G0();
                            this.N1.X = false;
                            this.I4 = cg5Var;
                            cg5Var.setAboutVisible(true);
                            this.b.invalidate();
                            vc5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (C1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = kh7.s1(i10).X1(Long.valueOf(C1));
                                m = lr5.m(i11, 0, X1);
                                m2 = lr5.m(i11, 1, X1);
                                j = C1;
                                if (kh7.s1(this.a).Y1(j) == null) {
                                    kh7.s1(this.a).o3(0, X1, false);
                                }
                            } else {
                                j = C1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = kh7.s1(i12).M0(Long.valueOf(-j));
                                m = lr5.m(i13, 0, M0);
                                m2 = lr5.m(i13, 1, M0);
                            }
                            ne5 ne5Var = this.K4;
                            boolean z7 = ne5Var != null && ne5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    bf0 avatarImageView = this.I4.getAvatarImageView();
                                    kb5 kb5Var = this.h1;
                                    kb5Var.setParentAvatarImage(avatarImageView);
                                    kb5Var.setHasActiveVideo(z7);
                                    kb5Var.M(j, true);
                                    kb5Var.setCreateThumbFromParent(true);
                                    kb5Var.H(null, m, m2, true);
                                    ne5 ne5Var2 = this.K4;
                                    if (ne5Var2 != null) {
                                        ne5Var2.h = true;
                                        ne5Var2.j(true);
                                    }
                                    if (e97.C1(this.q2) == j && this.W3 != null && (yc5Var = this.X3) != null && (fileLocation = yc5Var.c) != null) {
                                        kb5Var.A(yc5Var.d, lr5.e(fileLocation));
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
                                this.b.addView(this.T3, j0f.c(-2.0f, -2));
                                this.V3 = true;
                                ob5 ob5Var = this.Q3;
                                if (ob5Var == null) {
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
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / rt7.J2));
                                    ob5Var.setBackground(new BitmapDrawable(createBitmap));
                                    ob5Var.setAlpha(0.0f);
                                    ob5Var.setVisibility(0);
                                    ob5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (ld5Var2 != null) {
                                    ld5Var2.invalidate();
                                }
                                n1(z8, cg5Var);
                                sd5 sd5Var = this.L4;
                                if (sd5Var != null) {
                                    sd5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            qc5 qc5Var2 = new qc5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = qc5Var2;
                            qc5Var2.e = true;
                            qc5Var2.c = (short) 220;
                            qc5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            sd5 sd5Var2 = this.L4;
                            if (sd5Var2 != null) {
                                boolean z9 = q5;
                                ib5 ib5Var = this.P3;
                                eb5 eb5Var = this.a4;
                                if (z9) {
                                    x = pl.M(32.0f) + (((int) (ib5Var.getX() + (eb5Var.getX() + sd5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (ib5Var.getY() + (eb5Var.getY() + this.L4.getY()))) - pl.M(6.0f);
                                } else {
                                    int x2 = ((int) (ib5Var.getX() + (eb5Var.getX() + sd5Var2.getX()))) - pl.M(14.0f);
                                    y = (int) ((ib5Var.getY() + (eb5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((vc5Var.getX() + vc5Var.getMeasuredWidth()) + pl.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = cg5Var.getY() + vc5Var.getY();
                                    measuredHeight = cg5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + vc5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) vc5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(vc5Var, 51, x, y);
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
                if (view instanceof sd5) {
                    sd5 sd5Var3 = (sd5) view;
                    if (sd5Var3.getParticipant() != this.P2.z.a) {
                        cg5Var = new cg5(sd5Var3.getContext());
                        cg5Var.e(this.j1, sd5Var3.getParticipant(), this.P2, e97.C1(this.q2), null, false);
                        cm cmVar2 = cg5Var.s;
                        if (cmVar2 != null) {
                            cmVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = sd5Var3;
                        ne5 renderer = sd5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(cg5Var, j0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    cg5Var = (cg5) view;
                    this.M4 = true;
                }
                if (cg5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            pk5 pk5Var = new pk5(8, null, getContext(), true);
            this.b2 = pk5Var;
            pk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, j0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ne2.W(this.O2);
            pk5 pk5Var2 = this.b2;
            if (W) {
                pk5Var2.setText(ag6.M0(2131743058, null));
            } else {
                pk5Var2.setText(ag6.M0(2131742940, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-pl.m);
        this.b2.c(view);
    }

    public final void x1() {
        le2 le2Var = this.P2;
        if (le2Var == null || le2Var.b == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        le2 le2Var2 = this.P2;
        togglegroupcallsettings.call = le2Var2.h(le2Var2.a);
        togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        vq3 vq3Var = Utilities.d;
        Objects.requireNonNull(vq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(vq3Var, (byte) 0), new ja5(this, (byte) 1));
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
        vc5 vc5Var;
        id5 id5Var;
        ib5 ib5Var;
        vc5 vc5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        vc5 vc5Var3;
        ib5 ib5Var2;
        boolean z3;
        eb5 eb5Var;
        ?? r0;
        ?? r8;
        le2 le2Var;
        boolean z4;
        me2 me2Var;
        me2 me2Var2;
        ue9 H;
        yi4 yi4Var;
        nd5 nd5Var = this;
        id5 id5Var2 = nd5Var.E1;
        ib5 ib5Var3 = nd5Var.P3;
        if (ib5Var3 == null || (vc5Var = nd5Var.F1) == null || nd5Var.P2 == null || nd5Var.h2) {
            return;
        }
        if (ib5Var3.b) {
            ib5Var3.setVisibleParticipant(true);
        }
        long C1 = e97.C1(nd5Var.P2.J);
        if (C1 != e97.C1(nd5Var.q2) && nd5Var.P2.d.f(C1) != null) {
            nd5Var.q2 = nd5Var.P2.J;
        }
        int childCount = vc5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = vc5Var.getChildAt(i8);
            ue9 H2 = vc5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = nd5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(nd5Var.P2.f);
        } else if (ib5Var3.b) {
            arrayList3.addAll(nd5Var.P2.f);
            me2 me2Var3 = ib5Var3.e;
            if (me2Var3 != null) {
                arrayList3.remove(me2Var3);
            }
        }
        if (vc5Var.getItemAnimator() != null && !z) {
            vc5Var.setItemAnimator(null);
        } else if (vc5Var.getItemAnimator() == null && z) {
            vc5Var.setItemAnimator(nd5Var.M1);
        }
        try {
            yi4Var = new yi4((Object) id5Var2, (byte) 8);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    id5Var = id5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                id5Var = id5Var2;
                vc5Var2 = vc5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                ib5Var = ib5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            id5Var = id5Var2;
            ib5Var = ib5Var3;
            vc5Var2 = vc5Var;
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
                        ib5Var = ib5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        ib5Var = ib5Var3;
                    }
                    try {
                        vc5Var2 = vc5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        nd5Var = this;
                                        id5Var = id5Var2;
                                        try {
                                            nd5Var.s1(id5Var2.L, id5Var2.x, id5Var2.d, id5Var2.e, id5Var2.f, id5Var2.h, id5Var2.n, id5Var2.r, id5Var2.s, id5Var2.w, id5Var2.H, id5Var2.I, id5Var2.J, id5Var2.K, id5Var2.y, id5Var2.E);
                                            id5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                        try {
                                            j48.a(nd5Var.h5, true).b(yi4Var);
                                        } catch (Exception e6) {
                                            e = e6;
                                            ef4.g(e, z2);
                                            id5Var.f();
                                            ArrayList arrayList4 = nd5Var.P2.e;
                                            size = arrayList4.size();
                                            while (i3 < size) {
                                            }
                                            if (view != null) {
                                            }
                                            ArrayList arrayList5 = nd5Var.t2;
                                            arrayList5.clear();
                                            arrayList5.addAll(nd5Var.P2.g);
                                            ArrayList arrayList6 = nd5Var.u2;
                                            arrayList6.clear();
                                            arrayList2 = arrayList;
                                            arrayList6.addAll(arrayList2);
                                            ArrayList arrayList7 = nd5Var.v2;
                                            arrayList7.clear();
                                            arrayList7.addAll(nd5Var.P2.j);
                                            ArrayList arrayList8 = nd5Var.w2;
                                            arrayList8.clear();
                                            arrayList8.addAll(nd5Var.P2.m);
                                            ArrayList arrayList9 = nd5Var.x2;
                                            arrayList9.clear();
                                            arrayList9.addAll(nd5Var.P2.l);
                                            id5 id5Var3 = id5Var;
                                            nd5Var.y2 = id5Var3.G;
                                            i4 = i;
                                            i5 = 0;
                                            while (true) {
                                                vc5Var3 = vc5Var2;
                                                if (i5 < i4) {
                                                }
                                                i5++;
                                                vc5Var2 = vc5Var3;
                                            }
                                            boolean c = ib5Var.c();
                                            ib5Var2 = ib5Var;
                                            if (ib5Var2.b) {
                                            }
                                            z3 = false;
                                            td5 td5Var = nd5Var.d4;
                                            eb5Var = nd5Var.a4;
                                            td5Var.G(eb5Var, z2);
                                            if (eb5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (vc5Var3.getVisibility() == 0) {
                                            }
                                            r0 = nd5Var.O3;
                                            r0.clear();
                                            r0.addAll(nd5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            le2Var = nd5Var.P2;
                                            if (le2Var != null) {
                                            }
                                            le2 le2Var2 = nd5Var.P2;
                                            if (le2Var2 != null) {
                                            }
                                            nd5Var.n5.a(z4, z);
                                            if (z4 == nd5Var.u4) {
                                            }
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        nd5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        id5Var = id5Var2;
                                        ef4.g(e, z2);
                                        id5Var.f();
                                        ArrayList arrayList42 = nd5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = nd5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(nd5Var.P2.g);
                                        ArrayList arrayList62 = nd5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = nd5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(nd5Var.P2.j);
                                        ArrayList arrayList82 = nd5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(nd5Var.P2.m);
                                        ArrayList arrayList92 = nd5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(nd5Var.P2.l);
                                        id5 id5Var32 = id5Var;
                                        nd5Var.y2 = id5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            vc5Var3 = vc5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            vc5Var2 = vc5Var3;
                                        }
                                        boolean c2 = ib5Var.c();
                                        ib5Var2 = ib5Var;
                                        if (ib5Var2.b) {
                                        }
                                        z3 = false;
                                        td5 td5Var2 = nd5Var.d4;
                                        eb5Var = nd5Var.a4;
                                        td5Var2.G(eb5Var, z2);
                                        if (eb5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (vc5Var3.getVisibility() == 0) {
                                        }
                                        r0 = nd5Var.O3;
                                        r0.clear();
                                        r0.addAll(nd5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        le2Var = nd5Var.P2;
                                        if (le2Var != null) {
                                        }
                                        le2 le2Var22 = nd5Var.P2;
                                        if (le2Var22 != null) {
                                        }
                                        nd5Var.n5.a(z4, z);
                                        if (z4 == nd5Var.u4) {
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
                            id5Var = id5Var2;
                            ef4.g(e, z2);
                            id5Var.f();
                            ArrayList arrayList422 = nd5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = nd5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(nd5Var.P2.g);
                            ArrayList arrayList622 = nd5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = nd5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(nd5Var.P2.j);
                            ArrayList arrayList822 = nd5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(nd5Var.P2.m);
                            ArrayList arrayList922 = nd5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(nd5Var.P2.l);
                            id5 id5Var322 = id5Var;
                            nd5Var.y2 = id5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                vc5Var3 = vc5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                vc5Var2 = vc5Var3;
                            }
                            boolean c22 = ib5Var.c();
                            ib5Var2 = ib5Var;
                            if (ib5Var2.b) {
                                if (!arrayList2.isEmpty()) {
                                }
                                td5 td5Var22 = nd5Var.d4;
                                eb5Var = nd5Var.a4;
                                td5Var22.G(eb5Var, z2);
                                if (eb5Var.getVisibility() == 0) {
                                }
                                if (r5) {
                                }
                                if (vc5Var3.getVisibility() == 0) {
                                }
                                r0 = nd5Var.O3;
                                r0.clear();
                                r0.addAll(nd5Var.N3);
                                while (r8 < r0.size()) {
                                }
                                le2Var = nd5Var.P2;
                                if (le2Var != null) {
                                }
                                le2 le2Var222 = nd5Var.P2;
                                if (le2Var222 != null) {
                                }
                                nd5Var.n5.a(z4, z);
                                if (z4 == nd5Var.u4) {
                                }
                            }
                            z3 = false;
                            td5 td5Var222 = nd5Var.d4;
                            eb5Var = nd5Var.a4;
                            td5Var222.G(eb5Var, z2);
                            if (eb5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (vc5Var3.getVisibility() == 0) {
                            }
                            r0 = nd5Var.O3;
                            r0.clear();
                            r0.addAll(nd5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            le2Var = nd5Var.P2;
                            if (le2Var != null) {
                            }
                            le2 le2Var2222 = nd5Var.P2;
                            if (le2Var2222 != null) {
                            }
                            nd5Var.n5.a(z4, z);
                            if (z4 == nd5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        vc5Var2 = vc5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        id5Var = id5Var2;
                        ef4.g(e, z2);
                        id5Var.f();
                        ArrayList arrayList4222 = nd5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = nd5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(nd5Var.P2.g);
                        ArrayList arrayList6222 = nd5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = nd5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(nd5Var.P2.j);
                        ArrayList arrayList8222 = nd5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(nd5Var.P2.m);
                        ArrayList arrayList9222 = nd5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(nd5Var.P2.l);
                        id5 id5Var3222 = id5Var;
                        nd5Var.y2 = id5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            vc5Var3 = vc5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            vc5Var2 = vc5Var3;
                        }
                        boolean c222 = ib5Var.c();
                        ib5Var2 = ib5Var;
                        if (ib5Var2.b) {
                        }
                        z3 = false;
                        td5 td5Var2222 = nd5Var.d4;
                        eb5Var = nd5Var.a4;
                        td5Var2222.G(eb5Var, z2);
                        if (eb5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (vc5Var3.getVisibility() == 0) {
                        }
                        r0 = nd5Var.O3;
                        r0.clear();
                        r0.addAll(nd5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        le2Var = nd5Var.P2;
                        if (le2Var != null) {
                        }
                        le2 le2Var22222 = nd5Var.P2;
                        if (le2Var22222 != null) {
                        }
                        nd5Var.n5.a(z4, z);
                        if (z4 == nd5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    ib5Var = ib5Var3;
                    vc5Var2 = vc5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                id5Var = id5Var2;
                arrayList = arrayList3;
                i2 = i7;
                ib5Var = ib5Var3;
                vc5Var2 = vc5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            id5Var = id5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            ib5Var = ib5Var3;
            vc5Var2 = vc5Var;
            ef4.g(e, z2);
            id5Var.f();
            ArrayList arrayList42222 = nd5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = nd5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(nd5Var.P2.g);
            ArrayList arrayList62222 = nd5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = nd5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(nd5Var.P2.j);
            ArrayList arrayList82222 = nd5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(nd5Var.P2.m);
            ArrayList arrayList92222 = nd5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(nd5Var.P2.l);
            id5 id5Var32222 = id5Var;
            nd5Var.y2 = id5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                vc5Var3 = vc5Var2;
                if (i5 < i4) {
                }
                i5++;
                vc5Var2 = vc5Var3;
            }
            boolean c2222 = ib5Var.c();
            ib5Var2 = ib5Var;
            if (ib5Var2.b) {
            }
            z3 = false;
            td5 td5Var22222 = nd5Var.d4;
            eb5Var = nd5Var.a4;
            td5Var22222.G(eb5Var, z2);
            if (eb5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (vc5Var3.getVisibility() == 0) {
            }
            r0 = nd5Var.O3;
            r0.clear();
            r0.addAll(nd5Var.N3);
            while (r8 < r0.size()) {
            }
            le2Var = nd5Var.P2;
            if (le2Var != null) {
            }
            le2 le2Var222222 = nd5Var.P2;
            if (le2Var222222 != null) {
            }
            nd5Var.n5.a(z4, z);
            if (z4 == nd5Var.u4) {
            }
        }
        ArrayList arrayList422222 = nd5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            nd5Var.N1.g1(i2, view.getTop() - vc5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = nd5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(nd5Var.P2.g);
        ArrayList arrayList622222 = nd5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = nd5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(nd5Var.P2.j);
        ArrayList arrayList822222 = nd5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(nd5Var.P2.m);
        ArrayList arrayList922222 = nd5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(nd5Var.P2.l);
        id5 id5Var322222 = id5Var;
        nd5Var.y2 = id5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            vc5Var3 = vc5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = vc5Var3.getChildAt(i5);
            if (((childAt2 instanceof cg5) || (childAt2 instanceof vd5)) && (H = vc5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof cg5) {
                    ((cg5) childAt2).setDrawDivider(H.b() != id5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((vd5) childAt2).setDrawDivider(H.b() != id5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            vc5Var2 = vc5Var3;
        }
        boolean c22222 = ib5Var.c();
        ib5Var2 = ib5Var;
        if (ib5Var2.b && (me2Var2 = ib5Var2.e) != null && !le2.E(me2Var2.a, me2Var2.b, nd5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                nd5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                nd5Var.Q0((me2) arrayList2.get(0));
            }
            td5 td5Var222222 = nd5Var.d4;
            eb5Var = nd5Var.a4;
            td5Var222222.G(eb5Var, z2);
            if (eb5Var.getVisibility() == 0) {
                pl.X3(eb5Var);
            }
            if (r5) {
                nd5Var.c4.I(nd5Var.b4, z2);
            }
            if (vc5Var3.getVisibility() == 0) {
                pl.X3(vc5Var3);
            }
            r0 = nd5Var.O3;
            r0.clear();
            r0.addAll(nd5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((ne5) r0.get(r8)).j(z2);
            }
            le2Var = nd5Var.P2;
            if (le2Var != null && ib5Var2.b && (me2Var = ib5Var2.e) != null) {
                le2Var.d.f(e97.C1(me2Var.a.peer));
            }
            le2 le2Var2222222 = nd5Var.P2;
            z4 = (le2Var2222222 != null || le2Var2222222.f.isEmpty()) ? z3 : z2;
            nd5Var.n5.a(z4, z);
            if (z4 == nd5Var.u4) {
                nd5Var.u4 = z4;
                if (r5) {
                    nd5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        td5 td5Var2222222 = nd5Var.d4;
        eb5Var = nd5Var.a4;
        td5Var2222222.G(eb5Var, z2);
        if (eb5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (vc5Var3.getVisibility() == 0) {
        }
        r0 = nd5Var.O3;
        r0.clear();
        r0.addAll(nd5Var.N3);
        while (r8 < r0.size()) {
        }
        le2Var = nd5Var.P2;
        if (le2Var != null) {
            le2Var.d.f(e97.C1(me2Var.a.peer));
        }
        le2 le2Var22222222 = nd5Var.P2;
        if (le2Var22222222 != null) {
        }
        nd5Var.n5.a(z4, z);
        if (z4 == nd5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        le2 le2Var = this.P2;
        cuc cucVar = this.q1;
        cuc cucVar2 = this.m1;
        cuc cucVar3 = this.o1;
        cuc cucVar4 = this.l1;
        cuc cucVar5 = this.n1;
        cuc cucVar6 = this.p1;
        cuc cucVar7 = this.r1;
        va5 va5Var = this.k1;
        boolean z7 = false;
        if (le2Var == null || le2Var.k()) {
            va5Var.c(cucVar7, this.K2 > 0.1f, z);
            va5Var.c(cucVar6, this.K2 > 0.1f, z);
            va5Var.c(cucVar3, this.K2 > 0.1f, z);
            va5Var.c(cucVar5, false, z);
            va5Var.c(cucVar4, false, z);
            va5Var.c(cucVar2, false, z);
            va5Var.c(cucVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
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
        va5Var.c(cucVar7, true, z);
        va5Var.c(cucVar6, true, z);
        va5Var.c(cucVar5, z4, z);
        va5Var.c(cucVar4, z7, z);
        va5Var.c(cucVar3, z3, z);
        va5Var.c(cucVar2, z5, z);
        va5Var.c(cucVar, z2, z);
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final void z0(ud5 ud5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (ud5Var.getRenderer() != null) {
                ud5Var.getRenderer().setPrimaryView(null);
                ud5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (ud5Var.getRenderer() == null) {
            ud5Var.setRenderer(ne5.c(this.N3, this.P3, ud5Var, null, null, ud5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        le2 le2Var2 = this.P2;
        s7 s7Var = this.X2;
        s7 s7Var2 = this.Z2;
        if (le2Var2 == null || le2Var2.k()) {
            this.Y2.setVisibility(4);
            s7Var2.setVisibility(8);
            if (this.P2 == null) {
                s7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M0 = kh7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = ne2.y(3, this.O2);
        b8 b8Var = this.a3;
        if (y || (((!ne2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (ne2.t0(this.O2) || ne2.y(3, this.O2))) || (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)))) {
            b8Var.setVisibility(0);
        } else {
            b8Var.setVisibility(8);
        }
        le2 le2Var3 = this.P2;
        b8 b8Var2 = this.p3;
        b8 b8Var3 = this.o3;
        if (le2Var3 == null || (groupCall2 = le2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            b8Var3.setVisibility(8);
            b8Var2.setVisibility(8);
        } else {
            b8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            b8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(e97.C1(this.q2));
        le2 le2Var4 = this.P2;
        b8 b8Var4 = this.d3;
        if (le2Var4 == null || le2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            b8Var4.setVisibility(8);
        } else {
            b8Var4.setVisibility(0);
        }
        b8Var4.setIcon(tla.D0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        b8Var4.setSubtext(ag6.M0(tla.D0 ? 2131742873 : 2131742874, null));
        le2 le2Var5 = this.P2;
        int i = (le2Var5 == null || le2Var5.k() || !DictationAsr.N()) ? 8 : 0;
        b8 b8Var5 = this.e3;
        b8Var5.setVisibility(i);
        boolean a = dd6.a();
        this.f3.a(a, false);
        b8Var5.setSubtext(ag6.M0(a ? 2131744908 : 2131744909, null));
        B1();
        boolean B0 = B0();
        b8 b8Var6 = this.n3;
        b8 b8Var7 = this.b3;
        b8 b8Var8 = this.j3;
        b8 b8Var9 = this.k3;
        if (B0) {
            b8Var6.setVisibility(0);
            b8Var7.setVisibility(0);
            if (d1()) {
                b8Var8.setVisibility(0);
                b8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                b8Var8.setVisibility(8);
                b8Var9.setVisibility(8);
            } else {
                b8Var8.setVisibility(0);
            }
            if (b1()) {
                b8Var8.setVisibility(8);
                b8Var7.setVisibility(8);
            }
            if (!this.P2.c() || this.P2.k()) {
                b8Var9.setVisibility(8);
            } else {
                b8Var9.setVisibility(0);
            }
            s7Var2.setVisibility(8);
            boolean z = this.P2.w;
            jd5 jd5Var = this.S2;
            jd5Var.f = z;
            jd5Var.d = 1.0f;
            jd5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            aa5 aa5Var = this.t3;
            if (z2) {
                if (aa5Var == null) {
                    aa5 aa5Var2 = new aa5(this, (byte) 6);
                    this.t3 = aa5Var2;
                    pl.f3(aa5Var2, 1000L);
                }
                b8Var8.setText(ag6.M0(2131742916, null));
            } else {
                if (aa5Var != null) {
                    pl.r(aa5Var);
                    this.t3 = null;
                }
                b8Var8.setText(ag6.M0(2131742941, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                b8Var9.j(ag6.M0(2131743029, null), R.drawable.msg_screencast, null);
            } else {
                b8Var9.j(ag6.M0(2131743027, null), R.drawable.msg_screencast_off, null);
            }
            D1();
        } else {
            boolean z3 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.P2.c() || z4) || this.P2.k())) {
                s7Var2.setVisibility(8);
                b8Var9.setVisibility(8);
            } else if (z4) {
                s7Var2.setVisibility(8);
                b8Var9.setVisibility(0);
                b8Var9.j(ag6.M0(2131743027, null), R.drawable.msg_screencast_off, null);
                b8Var9.setContentDescription(ag6.M0(2131743027, null));
            } else {
                b8Var9.j(ag6.M0(2131743029, null), R.drawable.msg_screencast, null);
                b8Var9.setContentDescription(ag6.M0(2131743029, null));
                s7Var2.setVisibility(8);
                b8Var9.setVisibility(0);
            }
            b8Var6.setVisibility(8);
            b8Var7.setVisibility(8);
            b8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        b8 b8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            b8Var10.setVisibility(0);
        } else {
            b8Var10.setVisibility(8);
        }
        s7Var.Q(4, (b1() && ((le2Var = this.P2) == null || (groupCall = le2Var.b) == null || !groupCall.creator)) ? false : true);
        this.c3.setVisibility(0);
        int visibility = b8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility == 0 || b8Var10.getVisibility() == 0 || b8Var.getVisibility() == 0 || b8Var9.getVisibility() == 0 || b8Var8.getVisibility() == 0 || b8Var6.getVisibility() == 0) {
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
            long C1 = e97.C1(this.q2);
            boolean D = uh3.D(C1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? kh7.s1(i2).X1(Long.valueOf(C1)) : kh7.s1(i2).M0(Long.valueOf(-C1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || ne2.W(chat3) || !d1() || b8Var.getVisibility() != 8) {
            s7Var.setVisibility(0);
        } else {
            s7Var.setVisibility(8);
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

    @Override // sa4
    public final void J(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
